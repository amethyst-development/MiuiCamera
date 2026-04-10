package com.google.android.exoplayer2.extractor.mp4;

import A.W;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.faceunity.core.camera.FUCameraConstants;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.mp4.FixedSampleSizeRechunker;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.exoplayer2.video.DolbyVisionConfig;
import com.google.android.exoplayer2.video.HevcConfig;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class AtomParsers {
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 4;
    private static final String TAG = "AtomParsers";
    private static final int TYPE_clcp = 1668047728;
    private static final int TYPE_mdta = 1835299937;
    private static final int TYPE_meta = 1835365473;
    private static final int TYPE_nclc = 1852009571;
    private static final int TYPE_nclx = 1852009592;
    private static final int TYPE_sbtl = 1935832172;
    private static final int TYPE_soun = 1936684398;
    private static final int TYPE_subt = 1937072756;
    private static final int TYPE_text = 1952807028;
    private static final int TYPE_vide = 1986618469;
    private static final byte[] opusMagic = Util.getUtf8Bytes("OpusHead");

    public static final class ChunkIterator {
        private final ParsableByteArray chunkOffsets;
        private final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        private int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        private int remainingSamplesPerChunkChanges;
        private final ParsableByteArray stsc;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z4) throws ParserException {
            this.stsc = parsableByteArray;
            this.chunkOffsets = parsableByteArray2;
            this.chunkOffsetsAreLongs = z4;
            parsableByteArray2.setPosition(12);
            this.length = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.remainingSamplesPerChunkChanges = parsableByteArray.readUnsignedIntToInt();
            ExtractorUtil.checkContainerInput(parsableByteArray.readInt() == 1, "first_chunk must be 1");
            this.index = -1;
        }

        public boolean moveNext() {
            int i10 = this.index + 1;
            this.index = i10;
            if (i10 == this.length) {
                return false;
            }
            this.offset = this.chunkOffsetsAreLongs ? this.chunkOffsets.readUnsignedLongToLong() : this.chunkOffsets.readUnsignedInt();
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                this.numSamples = this.stsc.readUnsignedIntToInt();
                this.stsc.skipBytes(4);
                int i11 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i11;
                this.nextSamplesPerChunkChangeIndex = i11 > 0 ? this.stsc.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    public static final class EsdsData {
        private final int bitrate;
        private final byte[] initializationData;
        private final String mimeType;
        private final int peakBitrate;

        public EsdsData(String str, byte[] bArr, int i10, int i11) {
            this.mimeType = str;
            this.initializationData = bArr;
            this.bitrate = i10;
            this.peakBitrate = i11;
        }
    }

    public interface SampleSizeBox {
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
    }

    public static final class StsdData {
        public static final int STSD_HEADER_SIZE = 8;

        @Nullable
        public Format format;
        public int nalUnitLengthFieldLength;
        public int requiredSampleTransformation = 0;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int i10) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[i10];
        }
    }

    public static final class StszSampleSizeBox implements SampleSizeBox {
        private final ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        public StszSampleSizeBox(Atom.LeafAtom leafAtom, Format format) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            if (MimeTypes.AUDIO_RAW.equals(format.sampleMimeType)) {
                int pcmFrameSize = Util.getPcmFrameSize(format.pcmEncoding, format.channelCount);
                if (unsignedIntToInt == 0 || unsignedIntToInt % pcmFrameSize != 0) {
                    Log.w(AtomParsers.TAG, "Audio sample size mismatch. stsd sample size: " + pcmFrameSize + ", stsz sample size: " + unsignedIntToInt);
                    unsignedIntToInt = pcmFrameSize;
                }
            }
            this.fixedSampleSize = unsignedIntToInt == 0 ? -1 : unsignedIntToInt;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getFixedSampleSize() {
            return this.fixedSampleSize;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i10 = this.fixedSampleSize;
            return i10 == -1 ? this.data.readUnsignedIntToInt() : i10;
        }
    }

    public static final class Stz2SampleSizeBox implements SampleSizeBox {
        private int currentByte;
        private final ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        public Stz2SampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fieldSize = parsableByteArray.readUnsignedIntToInt() & 255;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getFixedSampleSize() {
            return -1;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i10 = this.fieldSize;
            if (i10 == 8) {
                return this.data.readUnsignedByte();
            }
            if (i10 == 16) {
                return this.data.readUnsignedShort();
            }
            int i11 = this.sampleIndex;
            this.sampleIndex = i11 + 1;
            if (i11 % 2 != 0) {
                return this.currentByte & 15;
            }
            int unsignedByte = this.data.readUnsignedByte();
            this.currentByte = unsignedByte;
            return (unsignedByte & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        }
    }

    public static final class TkhdData {
        private final long duration;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final int f17663id;
        private final int rotationDegrees;

        public TkhdData(int i10, long j10, int i11) {
            this.f17663id = i10;
            this.duration = j10;
            this.rotationDegrees = i11;
        }
    }

    private AtomParsers() {
    }

    private static ByteBuffer allocateHdrStaticInfo() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean canApplyEditWithGaplessInfo(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length - 1;
        return jArr[0] <= j11 && j11 < jArr[Util.constrainValue(4, 0, length)] && jArr[Util.constrainValue(jArr.length - 4, 0, length)] < j12 && j12 <= j10;
    }

    private static int findBoxPosition(ParsableByteArray parsableByteArray, int i10, int i11, int i12) throws ParserException {
        int position = parsableByteArray.getPosition();
        ExtractorUtil.checkContainerInput(position >= i11, null);
        while (position - i11 < i12) {
            parsableByteArray.setPosition(position);
            int i13 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i13 > 0, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == i10) {
                return position;
            }
            position += i13;
        }
        return -1;
    }

    private static int getTrackTypeForHdlr(int i10) {
        if (i10 == TYPE_soun) {
            return 1;
        }
        if (i10 == TYPE_vide) {
            return 2;
        }
        if (i10 == TYPE_text || i10 == TYPE_sbtl || i10 == TYPE_subt || i10 == TYPE_clcp) {
            return 3;
        }
        return i10 == 1835365473 ? 5 : -1;
    }

    public static void maybeSkipRemainingMetaAtomHeaderBytes(ParsableByteArray parsableByteArray) {
        int position = parsableByteArray.getPosition();
        parsableByteArray.skipBytes(4);
        if (parsableByteArray.readInt() != 1751411826) {
            position += 4;
        }
        parsableByteArray.setPosition(position);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void parseAudioSampleEntry(ParsableByteArray parsableByteArray, int i10, int i11, int i12, int i13, String str, boolean z4, @Nullable DrmInitData drmInitData, StsdData stsdData, int i14) throws ParserException {
        int unsignedShort;
        int unsignedFixedPoint1616;
        int i15;
        int unsignedIntToInt;
        String str2;
        String str3;
        int i16;
        char c6;
        int i17 = i11;
        int i18 = i12;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i17 + 16);
        if (z4) {
            unsignedShort = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
        } else {
            parsableByteArray.skipBytes(8);
            unsignedShort = 0;
        }
        if (unsignedShort == 0 || unsignedShort == 1) {
            int unsignedShort2 = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
            unsignedFixedPoint1616 = parsableByteArray.readUnsignedFixedPoint1616();
            parsableByteArray.setPosition(parsableByteArray.getPosition() - 4);
            i15 = parsableByteArray.readInt();
            if (unsignedShort == 1) {
                parsableByteArray.skipBytes(16);
            }
            unsignedIntToInt = unsignedShort2;
        } else {
            if (unsignedShort != 2) {
                return;
            }
            parsableByteArray.skipBytes(16);
            unsignedFixedPoint1616 = (int) Math.round(parsableByteArray.readDouble());
            unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            parsableByteArray.skipBytes(20);
            i15 = 0;
        }
        int position = parsableByteArray.getPosition();
        int iIntValue = i10;
        if (iIntValue == 1701733217) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i17, i18);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i14] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        if (iIntValue == 1633889587) {
            str2 = MimeTypes.AUDIO_AC3;
        } else if (iIntValue == 1700998451) {
            str2 = MimeTypes.AUDIO_E_AC3;
        } else if (iIntValue == 1633889588) {
            str2 = MimeTypes.AUDIO_AC4;
        } else if (iIntValue == 1685353315) {
            str2 = MimeTypes.AUDIO_DTS;
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = MimeTypes.AUDIO_DTS_HD;
        } else if (iIntValue == 1685353317) {
            str2 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (iIntValue == 1685353336) {
            str2 = MimeTypes.AUDIO_DTS_X;
        } else if (iIntValue == 1935764850) {
            str2 = MimeTypes.AUDIO_AMR_NB;
        } else {
            if (iIntValue != 1935767394) {
                str3 = MimeTypes.AUDIO_RAW;
                if (iIntValue == 1819304813 || iIntValue == 1936684916) {
                    i16 = 2;
                } else if (iIntValue == 1953984371) {
                    i16 = 268435456;
                } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                    str2 = MimeTypes.AUDIO_MPEG;
                } else if (iIntValue == 1835557169) {
                    str2 = MimeTypes.AUDIO_MPEGH_MHA1;
                } else if (iIntValue == 1835560241) {
                    str2 = MimeTypes.AUDIO_MPEGH_MHM1;
                } else if (iIntValue == 1634492771) {
                    str2 = MimeTypes.AUDIO_ALAC;
                } else if (iIntValue == 1634492791) {
                    str2 = MimeTypes.AUDIO_ALAW;
                } else if (iIntValue == 1970037111) {
                    str2 = MimeTypes.AUDIO_MLAW;
                } else if (iIntValue == 1332770163) {
                    str2 = MimeTypes.AUDIO_OPUS;
                } else if (iIntValue == 1716281667) {
                    str2 = MimeTypes.AUDIO_FLAC;
                } else if (iIntValue == 1835823201) {
                    str2 = MimeTypes.AUDIO_TRUEHD;
                } else {
                    i16 = -1;
                    str3 = null;
                }
                String str4 = str3;
                EsdsData esdsFromParent = null;
                String str5 = null;
                List<byte[]> listOf = null;
                while (position - i17 < i18) {
                    parsableByteArray.setPosition(position);
                    int i19 = parsableByteArray.readInt();
                    ExtractorUtil.checkContainerInput(i19 > 0, "childAtomSize must be positive");
                    int i20 = parsableByteArray.readInt();
                    if (i20 == 1835557187) {
                        int i21 = i19 - 13;
                        byte[] bArr = new byte[i21];
                        parsableByteArray.setPosition(position + 13);
                        parsableByteArray.readBytes(bArr, 0, i21);
                        listOf = ImmutableList.of(bArr);
                    } else {
                        if (i20 == 1702061171 || (z4 && i20 == 2002876005)) {
                            c6 = 24931;
                            int iFindBoxPosition = i20 == 1702061171 ? position : findBoxPosition(parsableByteArray, Atom.TYPE_esds, position, i19);
                            if (iFindBoxPosition != -1) {
                                esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindBoxPosition);
                                str4 = esdsFromParent.mimeType;
                                byte[] bArr2 = esdsFromParent.initializationData;
                                if (bArr2 != null) {
                                    if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                        AacUtil.Config audioSpecificConfig = AacUtil.parseAudioSpecificConfig(bArr2);
                                        unsignedFixedPoint1616 = audioSpecificConfig.sampleRateHz;
                                        unsignedIntToInt = audioSpecificConfig.channelCount;
                                        str5 = audioSpecificConfig.codecs;
                                    }
                                    listOf = ImmutableList.of(bArr2);
                                }
                            }
                        } else {
                            if (i20 == 1684103987) {
                                parsableByteArray.setPosition(position + 8);
                                stsdData.format = Ac3Util.parseAc3AnnexFFormat(parsableByteArray, Integer.toString(i13), str, drmInitDataCopyWithSchemeType);
                            } else if (i20 == 1684366131) {
                                parsableByteArray.setPosition(position + 8);
                                stsdData.format = Ac3Util.parseEAc3AnnexFFormat(parsableByteArray, Integer.toString(i13), str, drmInitDataCopyWithSchemeType);
                            } else if (i20 == 1684103988) {
                                parsableByteArray.setPosition(position + 8);
                                stsdData.format = Ac4Util.parseAc4AnnexEFormat(parsableByteArray, Integer.toString(i13), str, drmInitDataCopyWithSchemeType);
                            } else if (i20 == 1684892784) {
                                if (i15 <= 0) {
                                    throw ParserException.createForMalformedContainer("Invalid sample rate for Dolby TrueHD MLP stream: " + i15, null);
                                }
                                unsignedFixedPoint1616 = i15;
                                unsignedIntToInt = 2;
                                c6 = 24931;
                            } else if (i20 == 1684305011) {
                                stsdData.format = new Format.Builder().setId(i13).setSampleMimeType(str4).setChannelCount(unsignedIntToInt).setSampleRate(unsignedFixedPoint1616).setDrmInitData(drmInitDataCopyWithSchemeType).setLanguage(str).build();
                            } else if (i20 == 1682927731) {
                                int i22 = i19 - 8;
                                byte[] bArr3 = opusMagic;
                                byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i22);
                                parsableByteArray.setPosition(position + 8);
                                parsableByteArray.readBytes(bArrCopyOf, bArr3.length, i22);
                                listOf = OpusUtil.buildInitializationData(bArrCopyOf);
                            } else if (i20 == 1684425825) {
                                byte[] bArr4 = new byte[i19 - 8];
                                bArr4[0] = 102;
                                bArr4[1] = 76;
                                bArr4[2] = 97;
                                bArr4[3] = 67;
                                parsableByteArray.setPosition(position + 12);
                                parsableByteArray.readBytes(bArr4, 4, i19 - 12);
                                listOf = ImmutableList.of(bArr4);
                                c6 = 24931;
                            } else if (i20 == 1634492771) {
                                int i23 = i19 - 12;
                                byte[] bArr5 = new byte[i23];
                                parsableByteArray.setPosition(position + 12);
                                parsableByteArray.readBytes(bArr5, 0, i23);
                                Pair<Integer, Integer> alacAudioSpecificConfig = CodecSpecificDataUtil.parseAlacAudioSpecificConfig(bArr5);
                                int iIntValue2 = ((Integer) alacAudioSpecificConfig.first).intValue();
                                int iIntValue3 = ((Integer) alacAudioSpecificConfig.second).intValue();
                                listOf = ImmutableList.of(bArr5);
                                c6 = 24931;
                                unsignedIntToInt = iIntValue3;
                                unsignedFixedPoint1616 = iIntValue2;
                            } else {
                                c6 = 24931;
                            }
                            c6 = 24931;
                        }
                        position += i19;
                        i17 = i11;
                        i18 = i12;
                    }
                    c6 = 24931;
                    position += i19;
                    i17 = i11;
                    i18 = i12;
                }
                if (stsdData.format == null || str4 == null) {
                }
                Format.Builder language = new Format.Builder().setId(i13).setSampleMimeType(str4).setCodecs(str5).setChannelCount(unsignedIntToInt).setSampleRate(unsignedFixedPoint1616).setPcmEncoding(i16).setInitializationData(listOf).setDrmInitData(drmInitDataCopyWithSchemeType).setLanguage(str);
                if (esdsFromParent != null) {
                    language.setAverageBitrate(esdsFromParent.bitrate).setPeakBitrate(esdsFromParent.peakBitrate);
                }
                stsdData.format = language.build();
                return;
            }
            str2 = MimeTypes.AUDIO_AMR_WB;
        }
        str3 = str2;
        i16 = -1;
        String str42 = str3;
        EsdsData esdsFromParent2 = null;
        String str52 = null;
        List<byte[]> listOf2 = null;
        while (position - i17 < i18) {
        }
        if (stsdData.format == null) {
        }
    }

    @Nullable
    public static Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent(ParsableByteArray parsableByteArray, int i10, int i11) throws ParserException {
        int i12 = i10 + 8;
        int i13 = -1;
        int i14 = 0;
        String string = null;
        Integer numValueOf = null;
        while (i12 - i10 < i11) {
            parsableByteArray.setPosition(i12);
            int i15 = parsableByteArray.readInt();
            int i16 = parsableByteArray.readInt();
            if (i16 == 1718775137) {
                numValueOf = Integer.valueOf(parsableByteArray.readInt());
            } else if (i16 == 1935894637) {
                parsableByteArray.skipBytes(4);
                string = parsableByteArray.readString(4);
            } else if (i16 == 1935894633) {
                i13 = i12;
                i14 = i15;
            }
            i12 += i15;
        }
        if (!C.CENC_TYPE_cenc.equals(string) && !C.CENC_TYPE_cbc1.equals(string) && !C.CENC_TYPE_cens.equals(string) && !C.CENC_TYPE_cbcs.equals(string)) {
            return null;
        }
        ExtractorUtil.checkContainerInput(numValueOf != null, "frma atom is mandatory");
        ExtractorUtil.checkContainerInput(i13 != -1, "schi atom is mandatory");
        TrackEncryptionBox schiFromParent = parseSchiFromParent(parsableByteArray, i13, i14, string);
        ExtractorUtil.checkContainerInput(schiFromParent != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (TrackEncryptionBox) Util.castNonNull(schiFromParent));
    }

    @Nullable
    private static Pair<long[], long[]> parseEdts(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_elst);
        if (leafAtomOfType == null) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType.data;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i10 = 0; i10 < unsignedIntToInt; i10++) {
            jArr[i10] = fullAtomVersion == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            jArr2[i10] = fullAtomVersion == 1 ? parsableByteArray.readLong() : parsableByteArray.readInt();
            if (parsableByteArray.readShort() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            parsableByteArray.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static EsdsData parseEsdsFromParent(ParsableByteArray parsableByteArray, int i10) {
        parsableByteArray.setPosition(i10 + 12);
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int unsignedByte = parsableByteArray.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedShort());
        }
        if ((unsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if (MimeTypes.AUDIO_MPEG.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS_HD.equals(mimeTypeFromMp4ObjectType)) {
            return new EsdsData(mimeTypeFromMp4ObjectType, null, -1, -1);
        }
        parsableByteArray.skipBytes(4);
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        int unsignedIntToInt2 = parsableByteArray.readUnsignedIntToInt();
        parsableByteArray.skipBytes(1);
        int expandableClassSize = parseExpandableClassSize(parsableByteArray);
        byte[] bArr = new byte[expandableClassSize];
        parsableByteArray.readBytes(bArr, 0, expandableClassSize);
        if (unsignedIntToInt2 <= 0) {
            unsignedIntToInt2 = -1;
        }
        return new EsdsData(mimeTypeFromMp4ObjectType, bArr, unsignedIntToInt2, unsignedIntToInt > 0 ? unsignedIntToInt : -1);
    }

    private static int parseExpandableClassSize(ParsableByteArray parsableByteArray) {
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i10 = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = parsableByteArray.readUnsignedByte();
            i10 = (i10 << 7) | (unsignedByte & 127);
        }
        return i10;
    }

    private static int parseHdlr(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(16);
        return parsableByteArray.readInt();
    }

    @Nullable
    private static Metadata parseIlst(ParsableByteArray parsableByteArray, int i10) {
        parsableByteArray.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.getPosition() < i10) {
            Metadata.Entry ilstElement = MetadataUtil.parseIlstElement(parsableByteArray);
            if (ilstElement != null) {
                arrayList.add(ilstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Pair<Long, String> parseMdhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 4 : 8);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        return Pair.create(Long.valueOf(unsignedInt), "" + ((char) (((unsignedShort >> 10) & 31) + 96)) + ((char) (((unsignedShort >> 5) & 31) + 96)) + ((char) ((unsignedShort & 31) + 96)));
    }

    @Nullable
    public static Metadata parseMdtaFromMeta(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_hdlr);
        Atom.LeafAtom leafAtomOfType2 = containerAtom.getLeafAtomOfType(Atom.TYPE_keys);
        Atom.LeafAtom leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_ilst);
        if (leafAtomOfType == null || leafAtomOfType2 == null || leafAtomOfType3 == null || parseHdlr(leafAtomOfType.data) != TYPE_mdta) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType2.data;
        parsableByteArray.setPosition(12);
        int i10 = parsableByteArray.readInt();
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = parsableByteArray.readInt();
            parsableByteArray.skipBytes(4);
            strArr[i11] = parsableByteArray.readString(i12 - 8);
        }
        ParsableByteArray parsableByteArray2 = leafAtomOfType3.data;
        parsableByteArray2.setPosition(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray2.bytesLeft() > 8) {
            int position = parsableByteArray2.getPosition();
            int i13 = parsableByteArray2.readInt();
            int i14 = parsableByteArray2.readInt() - 1;
            if (i14 < 0 || i14 >= i10) {
                W.i(i14, "Skipped metadata with unknown key index: ", TAG);
            } else {
                MdtaMetadataEntry mdtaMetadataEntryFromIlst = MetadataUtil.parseMdtaMetadataEntryFromIlst(parsableByteArray2, position + i13, strArr[i14]);
                if (mdtaMetadataEntryFromIlst != null) {
                    arrayList.add(mdtaMetadataEntryFromIlst);
                }
            }
            parsableByteArray2.setPosition(position + i13);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static void parseMetaDataSampleEntry(ParsableByteArray parsableByteArray, int i10, int i11, int i12, StsdData stsdData) {
        parsableByteArray.setPosition(i11 + 16);
        if (i10 == 1835365492) {
            parsableByteArray.readNullTerminatedString();
            String nullTerminatedString = parsableByteArray.readNullTerminatedString();
            if (nullTerminatedString != null) {
                stsdData.format = new Format.Builder().setId(i12).setSampleMimeType(nullTerminatedString).build();
            }
        }
    }

    private static long parseMvhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        parsableByteArray.skipBytes(Atom.parseFullAtomVersion(parsableByteArray.readInt()) != 0 ? 16 : 8);
        return parsableByteArray.readUnsignedInt();
    }

    private static float parsePaspFromParent(ParsableByteArray parsableByteArray, int i10) {
        parsableByteArray.setPosition(i10 + 8);
        return parsableByteArray.readUnsignedIntToInt() / parsableByteArray.readUnsignedIntToInt();
    }

    @Nullable
    private static byte[] parseProjFromParent(ParsableByteArray parsableByteArray, int i10, int i11) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            parsableByteArray.setPosition(i12);
            int i13 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1886547818) {
                return Arrays.copyOfRange(parsableByteArray.getData(), i12, i13 + i12);
            }
            i12 += i13;
        }
        return null;
    }

    @Nullable
    private static Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData(ParsableByteArray parsableByteArray, int i10, int i11) throws ParserException {
        Pair<Integer, TrackEncryptionBox> commonEncryptionSinfFromParent;
        int position = parsableByteArray.getPosition();
        while (position - i10 < i11) {
            parsableByteArray.setPosition(position);
            int i12 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i12 > 0, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == 1936289382 && (commonEncryptionSinfFromParent = parseCommonEncryptionSinfFromParent(parsableByteArray, position, i12)) != null) {
                return commonEncryptionSinfFromParent;
            }
            position += i12;
        }
        return null;
    }

    @Nullable
    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parsableByteArray, int i10, int i11, String str) {
        int i12;
        int i13;
        int i14 = i10 + 8;
        while (true) {
            byte[] bArr = null;
            if (i14 - i10 >= i11) {
                return null;
            }
            parsableByteArray.setPosition(i14);
            int i15 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1952804451) {
                int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
                parsableByteArray.skipBytes(1);
                if (fullAtomVersion == 0) {
                    parsableByteArray.skipBytes(1);
                    i13 = 0;
                    i12 = 0;
                } else {
                    int unsignedByte = parsableByteArray.readUnsignedByte();
                    i12 = unsignedByte & 15;
                    i13 = (unsignedByte & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                }
                boolean z4 = parsableByteArray.readUnsignedByte() == 1;
                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                parsableByteArray.readBytes(bArr2, 0, 16);
                if (z4 && unsignedByte2 == 0) {
                    int unsignedByte3 = parsableByteArray.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    parsableByteArray.readBytes(bArr, 0, unsignedByte3);
                }
                return new TrackEncryptionBox(z4, str, unsignedByte2, bArr2, i13, i12, bArr);
            }
            i14 += i15;
        }
    }

    @Nullable
    private static Metadata parseSmta(ParsableByteArray parsableByteArray, int i10) {
        parsableByteArray.skipBytes(12);
        while (parsableByteArray.getPosition() < i10) {
            int position = parsableByteArray.getPosition();
            int i11 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1935766900) {
                if (i11 < 14) {
                    return null;
                }
                parsableByteArray.skipBytes(5);
                int unsignedByte = parsableByteArray.readUnsignedByte();
                if (unsignedByte != 12 && unsignedByte != 13) {
                    return null;
                }
                float f10 = unsignedByte == 12 ? 240.0f : 120.0f;
                parsableByteArray.skipBytes(1);
                return new Metadata(new SmtaMetadataEntry(f10, parsableByteArray.readUnsignedByte()));
            }
            parsableByteArray.setPosition(position + i11);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x041e A[EDGE_INSN: B:211:0x041e->B:170:0x041e BREAK  A[LOOP:2: B:153:0x03bd->B:169:0x0417], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static TrackSampleTable parseStbl(Track track, Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        SampleSizeBox stz2SampleSizeBox;
        boolean z4;
        int unsignedIntToInt;
        int unsignedIntToInt2;
        int unsignedIntToInt3;
        int i10;
        boolean z7;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z10;
        int i15;
        Track track2;
        int i16;
        long[] jArr;
        int[] iArr;
        int i17;
        int i18;
        long[] jArr2;
        long j10;
        long[] jArr3;
        int[] iArr2;
        int i19;
        int i20;
        int i21;
        int i22;
        long[] jArr4;
        int i23;
        boolean z11;
        int i24;
        long[] jArr5;
        int i25;
        long[] jArr6;
        int[] iArr3;
        int i26;
        boolean z12;
        int i27;
        int i28;
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_stsz);
        if (leafAtomOfType != null) {
            stz2SampleSizeBox = new StszSampleSizeBox(leafAtomOfType, track.format);
        } else {
            Atom.LeafAtom leafAtomOfType2 = containerAtom.getLeafAtomOfType(Atom.TYPE_stz2);
            if (leafAtomOfType2 == null) {
                throw ParserException.createForMalformedContainer("Track has no sample table size information", null);
            }
            stz2SampleSizeBox = new Stz2SampleSizeBox(leafAtomOfType2);
        }
        int sampleCount = stz2SampleSizeBox.getSampleCount();
        if (sampleCount == 0) {
            return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        Atom.LeafAtom leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_stco);
        if (leafAtomOfType3 == null) {
            leafAtomOfType3 = (Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_co64));
            z4 = true;
        } else {
            z4 = false;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType3.data;
        ParsableByteArray parsableByteArray2 = ((Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_stsc))).data;
        ParsableByteArray parsableByteArray3 = ((Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_stts))).data;
        Atom.LeafAtom leafAtomOfType4 = containerAtom.getLeafAtomOfType(Atom.TYPE_stss);
        ParsableByteArray parsableByteArray4 = leafAtomOfType4 != null ? leafAtomOfType4.data : null;
        Atom.LeafAtom leafAtomOfType5 = containerAtom.getLeafAtomOfType(Atom.TYPE_ctts);
        ParsableByteArray parsableByteArray5 = leafAtomOfType5 != null ? leafAtomOfType5.data : null;
        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray2, parsableByteArray, z4);
        parsableByteArray3.setPosition(12);
        int unsignedIntToInt4 = parsableByteArray3.readUnsignedIntToInt() - 1;
        int unsignedIntToInt5 = parsableByteArray3.readUnsignedIntToInt();
        int unsignedIntToInt6 = parsableByteArray3.readUnsignedIntToInt();
        if (parsableByteArray5 != null) {
            parsableByteArray5.setPosition(12);
            unsignedIntToInt = parsableByteArray5.readUnsignedIntToInt();
        } else {
            unsignedIntToInt = 0;
        }
        if (parsableByteArray4 != null) {
            parsableByteArray4.setPosition(12);
            unsignedIntToInt3 = parsableByteArray4.readUnsignedIntToInt();
            if (unsignedIntToInt3 > 0) {
                unsignedIntToInt2 = parsableByteArray4.readUnsignedIntToInt() - 1;
            } else {
                unsignedIntToInt2 = -1;
                parsableByteArray4 = null;
            }
        } else {
            unsignedIntToInt2 = -1;
            unsignedIntToInt3 = 0;
        }
        int fixedSampleSize = stz2SampleSizeBox.getFixedSampleSize();
        String str = track.format.sampleMimeType;
        if (fixedSampleSize == -1 || !((MimeTypes.AUDIO_RAW.equals(str) || MimeTypes.AUDIO_MLAW.equals(str) || MimeTypes.AUDIO_ALAW.equals(str)) && unsignedIntToInt4 == 0 && unsignedIntToInt == 0 && unsignedIntToInt3 == 0)) {
            i10 = unsignedIntToInt3;
            z7 = false;
        } else {
            i10 = unsignedIntToInt3;
            z7 = true;
        }
        if (z7) {
            int i29 = chunkIterator.length;
            long[] jArr7 = new long[i29];
            int[] iArr4 = new int[i29];
            while (chunkIterator.moveNext()) {
                int i30 = chunkIterator.index;
                jArr7[i30] = chunkIterator.offset;
                iArr4[i30] = chunkIterator.numSamples;
            }
            FixedSampleSizeRechunker.Results resultsRechunk = FixedSampleSizeRechunker.rechunk(fixedSampleSize, jArr7, iArr4, unsignedIntToInt6);
            long[] jArr8 = resultsRechunk.offsets;
            int[] iArr5 = resultsRechunk.sizes;
            int i31 = resultsRechunk.maximumSize;
            long[] jArr9 = resultsRechunk.timestamps;
            int[] iArr6 = resultsRechunk.flags;
            long j11 = resultsRechunk.duration;
            track2 = track;
            i18 = sampleCount;
            jArr2 = jArr8;
            iArr = iArr5;
            i17 = i31;
            iArr2 = iArr6;
            j10 = j11;
            jArr3 = jArr9;
        } else {
            long[] jArrCopyOf = new long[sampleCount];
            int[] iArrCopyOf = new int[sampleCount];
            long[] jArrCopyOf2 = new long[sampleCount];
            int[] iArrCopyOf2 = new int[sampleCount];
            int unsignedIntToInt7 = unsignedIntToInt2;
            int i32 = 0;
            int i33 = 0;
            int i34 = 0;
            int i35 = 0;
            int unsignedIntToInt8 = 0;
            long j12 = 0;
            long j13 = 0;
            int i36 = unsignedIntToInt;
            int i37 = unsignedIntToInt6;
            int i38 = unsignedIntToInt5;
            int i39 = unsignedIntToInt4;
            int i40 = i10;
            while (true) {
                i11 = i39;
                if (i32 >= sampleCount) {
                    i12 = i38;
                    i13 = i34;
                    i14 = i35;
                    break;
                }
                long j14 = j13;
                int i41 = i35;
                boolean zMoveNext = true;
                while (i41 == 0) {
                    zMoveNext = chunkIterator.moveNext();
                    if (!zMoveNext) {
                        break;
                    }
                    int i42 = i38;
                    long j15 = chunkIterator.offset;
                    i41 = chunkIterator.numSamples;
                    j14 = j15;
                    i38 = i42;
                    i37 = i37;
                    sampleCount = sampleCount;
                }
                int i43 = sampleCount;
                i12 = i38;
                int i44 = i37;
                if (!zMoveNext) {
                    Log.w(TAG, "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i32);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i32);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i32);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i32);
                    sampleCount = i32;
                    i13 = i34;
                    i14 = i41;
                    break;
                }
                if (parsableByteArray5 != null) {
                    while (unsignedIntToInt8 == 0 && i36 > 0) {
                        unsignedIntToInt8 = parsableByteArray5.readUnsignedIntToInt();
                        i34 = parsableByteArray5.readInt();
                        i36--;
                    }
                    unsignedIntToInt8--;
                }
                int i45 = i34;
                jArrCopyOf[i32] = j14;
                int nextSampleSize = stz2SampleSizeBox.readNextSampleSize();
                iArrCopyOf[i32] = nextSampleSize;
                if (nextSampleSize > i33) {
                    i33 = nextSampleSize;
                }
                jArrCopyOf2[i32] = j12 + ((long) i45);
                iArrCopyOf2[i32] = parsableByteArray4 == null ? 1 : 0;
                if (i32 == unsignedIntToInt7) {
                    iArrCopyOf2[i32] = 1;
                    i40--;
                    if (i40 > 0) {
                        unsignedIntToInt7 = ((ParsableByteArray) Assertions.checkNotNull(parsableByteArray4)).readUnsignedIntToInt() - 1;
                    }
                }
                int i46 = unsignedIntToInt7;
                j12 += (long) i44;
                int unsignedIntToInt9 = i12 - 1;
                if (unsignedIntToInt9 != 0 || i11 <= 0) {
                    i19 = i44;
                    i20 = i11;
                } else {
                    unsignedIntToInt9 = parsableByteArray3.readUnsignedIntToInt();
                    i19 = parsableByteArray3.readInt();
                    i20 = i11 - 1;
                }
                int i47 = unsignedIntToInt9;
                long j16 = j14 + ((long) iArrCopyOf[i32]);
                i35 = i41 - 1;
                i32++;
                j13 = j16;
                unsignedIntToInt7 = i46;
                i37 = i19;
                sampleCount = i43;
                i34 = i45;
                i39 = i20;
                i38 = i47;
            }
            long j17 = j12 + ((long) i13);
            if (parsableByteArray5 != null) {
                while (i36 > 0) {
                    if (parsableByteArray5.readUnsignedIntToInt() != 0) {
                        z10 = false;
                        break;
                    }
                    parsableByteArray5.readInt();
                    i36--;
                }
                z10 = true;
                if (i40 != 0 && i12 == 0 && i14 == 0 && i11 == 0) {
                    i15 = unsignedIntToInt8;
                    if (i15 == 0 && z10) {
                        track2 = track;
                        i16 = sampleCount;
                        jArr = jArrCopyOf;
                    }
                    iArr = iArrCopyOf;
                    i17 = i33;
                    i18 = i16;
                    jArr2 = jArr;
                    j10 = j17;
                    jArr3 = jArrCopyOf2;
                    iArr2 = iArrCopyOf2;
                } else {
                    i15 = unsignedIntToInt8;
                }
                StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                track2 = track;
                i16 = sampleCount;
                jArr = jArrCopyOf;
                androidx.concurrent.futures.a.h(sb2, track2.f17664id, ": remainingSynchronizationSamples ", i40, ", remainingSamplesAtTimestampDelta ");
                androidx.concurrent.futures.a.h(sb2, i12, ", remainingSamplesInChunk ", i14, ", remainingTimestampDeltaChanges ");
                sb2.append(i11);
                sb2.append(", remainingSamplesAtTimestampOffset ");
                sb2.append(i15);
                sb2.append(z10 ? ", ctts invalid" : "");
                Log.w(TAG, sb2.toString());
                iArr = iArrCopyOf;
                i17 = i33;
                i18 = i16;
                jArr2 = jArr;
                j10 = j17;
                jArr3 = jArrCopyOf2;
                iArr2 = iArrCopyOf2;
            } else {
                z10 = true;
                if (i40 != 0) {
                    i15 = unsignedIntToInt8;
                    StringBuilder sb22 = new StringBuilder("Inconsistent stbl box for track ");
                    track2 = track;
                    i16 = sampleCount;
                    jArr = jArrCopyOf;
                    androidx.concurrent.futures.a.h(sb22, track2.f17664id, ": remainingSynchronizationSamples ", i40, ", remainingSamplesAtTimestampDelta ");
                    androidx.concurrent.futures.a.h(sb22, i12, ", remainingSamplesInChunk ", i14, ", remainingTimestampDeltaChanges ");
                    sb22.append(i11);
                    sb22.append(", remainingSamplesAtTimestampOffset ");
                    sb22.append(i15);
                    sb22.append(z10 ? ", ctts invalid" : "");
                    Log.w(TAG, sb22.toString());
                    iArr = iArrCopyOf;
                    i17 = i33;
                    i18 = i16;
                    jArr2 = jArr;
                    j10 = j17;
                    jArr3 = jArrCopyOf2;
                    iArr2 = iArrCopyOf2;
                }
            }
        }
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(j10, 1000000L, track2.timescale);
        long[] jArr10 = track2.editListDurations;
        if (jArr10 == null) {
            Util.scaleLargeTimestampsInPlace(jArr3, 1000000L, track2.timescale);
            return new TrackSampleTable(track, jArr2, iArr, i17, jArr3, iArr2, jScaleLargeTimestamp);
        }
        if (jArr10.length == 1 && track2.type == 1 && jArr3.length >= 2) {
            long j18 = ((long[]) Assertions.checkNotNull(track2.editListMediaTimes))[0];
            long jScaleLargeTimestamp2 = j18 + Util.scaleLargeTimestamp(track2.editListDurations[0], track2.timescale, track2.movieTimescale);
            i21 = i18;
            if (canApplyEditWithGaplessInfo(jArr3, j10, j18, jScaleLargeTimestamp2)) {
                long jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(j18 - jArr3[0], track2.format.sampleRate, track2.timescale);
                i22 = i17;
                long jScaleLargeTimestamp4 = Util.scaleLargeTimestamp(j10 - jScaleLargeTimestamp2, track2.format.sampleRate, track2.timescale);
                if ((jScaleLargeTimestamp3 != 0 || jScaleLargeTimestamp4 != 0) && jScaleLargeTimestamp3 <= 2147483647L && jScaleLargeTimestamp4 <= 2147483647L) {
                    gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                    gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                    Util.scaleLargeTimestampsInPlace(jArr3, 1000000L, track2.timescale);
                    return new TrackSampleTable(track, jArr2, iArr, i22, jArr3, iArr2, Util.scaleLargeTimestamp(track2.editListDurations[0], 1000000L, track2.movieTimescale));
                }
            }
            jArr4 = track2.editListDurations;
            if (jArr4.length != 1 && jArr4[0] == 0) {
                long j19 = ((long[]) Assertions.checkNotNull(track2.editListMediaTimes))[0];
                for (int i48 = 0; i48 < jArr3.length; i48++) {
                    jArr3[i48] = Util.scaleLargeTimestamp(jArr3[i48] - j19, 1000000L, track2.timescale);
                }
                return new TrackSampleTable(track, jArr2, iArr, i22, jArr3, iArr2, Util.scaleLargeTimestamp(j10 - j19, 1000000L, track2.timescale));
            }
            boolean z13 = track2.type != 1;
            int[] iArr7 = new int[jArr4.length];
            int[] iArr8 = new int[jArr4.length];
            long[] jArr11 = (long[]) Assertions.checkNotNull(track2.editListMediaTimes);
            i23 = 0;
            z11 = false;
            int i49 = 0;
            i24 = 0;
            while (true) {
                jArr5 = track2.editListDurations;
                if (i23 < jArr5.length) {
                    break;
                }
                long[] jArr12 = jArr2;
                int[] iArr9 = iArr;
                long j20 = jArr11[i23];
                if (j20 != -1) {
                    int i50 = i24;
                    boolean z14 = z11;
                    int i51 = i49;
                    long jScaleLargeTimestamp5 = Util.scaleLargeTimestamp(jArr5[i23], track2.timescale, track2.movieTimescale);
                    iArr7[i23] = Util.binarySearchFloor(jArr3, j20, true, true);
                    iArr8[i23] = Util.binarySearchCeil(jArr3, j20 + jScaleLargeTimestamp5, z13, false);
                    while (true) {
                        i28 = iArr7[i23];
                        i27 = iArr8[i23];
                        if (i28 >= i27 || (iArr2[i28] & 1) != 0) {
                            break;
                        }
                        iArr7[i23] = i28 + 1;
                    }
                    i49 = (i27 - i28) + i51;
                    z12 = z14 | (i50 != i28);
                } else {
                    z12 = z11;
                    i27 = i24;
                }
                i23++;
                z11 = z12;
                i24 = i27;
                jArr2 = jArr12;
                iArr = iArr9;
            }
            long[] jArr13 = jArr2;
            int[] iArr10 = iArr;
            boolean z15 = z11;
            i25 = 0;
            boolean z16 = z15 | (i49 != i21);
            long[] jArr14 = !z16 ? new long[i49] : jArr13;
            int[] iArr11 = !z16 ? new int[i49] : iArr10;
            int i52 = !z16 ? 0 : i22;
            int[] iArr12 = !z16 ? new int[i49] : iArr2;
            long[] jArr15 = new long[i49];
            int i53 = i52;
            int[] iArr13 = iArr10;
            long j21 = 0;
            int i54 = 0;
            while (i25 < track2.editListDurations.length) {
                long j22 = track2.editListMediaTimes[i25];
                int i55 = iArr7[i25];
                int[] iArr14 = iArr7;
                int i56 = iArr8[i25];
                int[] iArr15 = iArr8;
                if (z16) {
                    int i57 = i56 - i55;
                    System.arraycopy(jArr13, i55, jArr14, i54, i57);
                    jArr6 = jArr13;
                    iArr3 = iArr13;
                    System.arraycopy(iArr3, i55, iArr11, i54, i57);
                    System.arraycopy(iArr2, i55, iArr12, i54, i57);
                } else {
                    jArr6 = jArr13;
                    iArr3 = iArr13;
                }
                int i58 = i53;
                while (i55 < i56) {
                    int i59 = i58;
                    int i60 = i56;
                    long[] jArr16 = jArr3;
                    int[] iArr16 = iArr2;
                    int[] iArr17 = iArr12;
                    long j23 = j21;
                    jArr15[i54] = Util.scaleLargeTimestamp(j21, 1000000L, track2.movieTimescale) + Util.scaleLargeTimestamp(Math.max(0L, jArr3[i55] - j22), 1000000L, track2.timescale);
                    if (z16) {
                        i26 = i59;
                        if (iArr11[i54] > i26) {
                            i58 = iArr3[i55];
                        }
                        i54++;
                        i55++;
                        i56 = i60;
                        j21 = j23;
                        jArr3 = jArr16;
                        iArr2 = iArr16;
                        iArr12 = iArr17;
                    } else {
                        i26 = i59;
                    }
                    i58 = i26;
                    i54++;
                    i55++;
                    i56 = i60;
                    j21 = j23;
                    jArr3 = jArr16;
                    iArr2 = iArr16;
                    iArr12 = iArr17;
                }
                long[] jArr17 = jArr3;
                long j24 = j21 + track2.editListDurations[i25];
                i25++;
                i53 = i58;
                iArr13 = iArr3;
                j21 = j24;
                iArr7 = iArr14;
                jArr3 = jArr17;
                iArr2 = iArr2;
                iArr8 = iArr15;
                jArr13 = jArr6;
                iArr12 = iArr12;
            }
            return new TrackSampleTable(track, jArr14, iArr11, i53, jArr15, iArr12, Util.scaleLargeTimestamp(j21, 1000000L, track2.movieTimescale));
        }
        i21 = i18;
        i22 = i17;
        jArr4 = track2.editListDurations;
        if (jArr4.length != 1) {
        }
        if (track2.type != 1) {
        }
        int[] iArr72 = new int[jArr4.length];
        int[] iArr82 = new int[jArr4.length];
        long[] jArr112 = (long[]) Assertions.checkNotNull(track2.editListMediaTimes);
        i23 = 0;
        z11 = false;
        int i492 = 0;
        i24 = 0;
        while (true) {
            jArr5 = track2.editListDurations;
            if (i23 < jArr5.length) {
            }
            i23++;
            z11 = z12;
            i24 = i27;
            jArr2 = jArr12;
            iArr = iArr9;
        }
        long[] jArr132 = jArr2;
        int[] iArr102 = iArr;
        boolean z152 = z11;
        i25 = 0;
        boolean z162 = z152 | (i492 != i21);
        if (!z162) {
        }
        if (!z162) {
        }
        if (!z162) {
        }
        if (!z162) {
        }
        long[] jArr152 = new long[i492];
        int i532 = i52;
        int[] iArr132 = iArr102;
        long j212 = 0;
        int i542 = 0;
        while (i25 < track2.editListDurations.length) {
        }
        return new TrackSampleTable(track, jArr14, iArr11, i532, jArr152, iArr12, Util.scaleLargeTimestamp(j212, 1000000L, track2.movieTimescale));
    }

    private static StsdData parseStsd(ParsableByteArray parsableByteArray, int i10, int i11, String str, @Nullable DrmInitData drmInitData, boolean z4) throws ParserException {
        int i12;
        parsableByteArray.setPosition(12);
        int i13 = parsableByteArray.readInt();
        StsdData stsdData = new StsdData(i13);
        for (int i14 = 0; i14 < i13; i14++) {
            int position = parsableByteArray.getPosition();
            int i15 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i15 > 0, "childAtomSize must be positive");
            int i16 = parsableByteArray.readInt();
            if (i16 == 1635148593 || i16 == 1635148595 || i16 == 1701733238 || i16 == 1831958048 || i16 == 1836070006 || i16 == 1752589105 || i16 == 1751479857 || i16 == 1932670515 || i16 == 1211250227 || i16 == 1987063864 || i16 == 1987063865 || i16 == 1635135537 || i16 == 1685479798 || i16 == 1685479729 || i16 == 1685481573 || i16 == 1685481521) {
                i12 = position;
                parseVideoSampleEntry(parsableByteArray, i16, i12, i15, i10, i11, drmInitData, stsdData, i14);
            } else if (i16 == 1836069985 || i16 == 1701733217 || i16 == 1633889587 || i16 == 1700998451 || i16 == 1633889588 || i16 == 1835823201 || i16 == 1685353315 || i16 == 1685353317 || i16 == 1685353320 || i16 == 1685353324 || i16 == 1685353336 || i16 == 1935764850 || i16 == 1935767394 || i16 == 1819304813 || i16 == 1936684916 || i16 == 1953984371 || i16 == 778924082 || i16 == 778924083 || i16 == 1835557169 || i16 == 1835560241 || i16 == 1634492771 || i16 == 1634492791 || i16 == 1970037111 || i16 == 1332770163 || i16 == 1716281667) {
                i12 = position;
                parseAudioSampleEntry(parsableByteArray, i16, position, i15, i10, str, z4, drmInitData, stsdData, i14);
            } else {
                if (i16 == 1414810956 || i16 == 1954034535 || i16 == 2004251764 || i16 == 1937010800 || i16 == 1664495672) {
                    parseTextSampleEntry(parsableByteArray, i16, position, i15, i10, str, stsdData);
                } else if (i16 == 1835365492) {
                    parseMetaDataSampleEntry(parsableByteArray, i16, position, i10, stsdData);
                } else if (i16 == 1667329389) {
                    stsdData.format = new Format.Builder().setId(i10).setSampleMimeType(MimeTypes.APPLICATION_CAMERA_MOTION).build();
                }
                i12 = position;
            }
            parsableByteArray.setPosition(i12 + i15);
        }
        return stsdData;
    }

    private static void parseTextSampleEntry(ParsableByteArray parsableByteArray, int i10, int i11, int i12, int i13, String str, StsdData stsdData) {
        parsableByteArray.setPosition(i11 + 16);
        String str2 = MimeTypes.APPLICATION_TTML;
        ImmutableList immutableListOf = null;
        long j10 = Long.MAX_VALUE;
        if (i10 != 1414810956) {
            if (i10 == 1954034535) {
                int i14 = i12 - 16;
                byte[] bArr = new byte[i14];
                parsableByteArray.readBytes(bArr, 0, i14);
                immutableListOf = ImmutableList.of(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i10 == 2004251764) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i10 == 1937010800) {
                j10 = 0;
            } else {
                if (i10 != 1664495672) {
                    throw new IllegalStateException();
                }
                stsdData.requiredSampleTransformation = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            }
        }
        stsdData.format = new Format.Builder().setId(i13).setSampleMimeType(str2).setLanguage(str).setSubsampleOffsetUs(j10).setInitializationData(immutableListOf).build();
    }

    private static TkhdData parseTkhd(ParsableByteArray parsableByteArray) {
        long j10;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        int i10 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int position = parsableByteArray.getPosition();
        int i11 = fullAtomVersion == 0 ? 4 : 8;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            j10 = C.TIME_UNSET;
            if (i13 >= i11) {
                parsableByteArray.skipBytes(i11);
                break;
            }
            if (parsableByteArray.getData()[position + i13] != -1) {
                long unsignedInt = fullAtomVersion == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
                if (unsignedInt != 0) {
                    j10 = unsignedInt;
                }
            } else {
                i13++;
            }
        }
        parsableByteArray.skipBytes(16);
        int i14 = parsableByteArray.readInt();
        int i15 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int i16 = parsableByteArray.readInt();
        int i17 = parsableByteArray.readInt();
        if (i14 == 0 && i15 == 65536 && i16 == -65536 && i17 == 0) {
            i12 = 90;
        } else if (i14 == 0 && i15 == -65536 && i16 == 65536 && i17 == 0) {
            i12 = FUCameraConstants.FRONT_CAMERA_ORIENTATION;
        } else if (i14 == -65536 && i15 == 0 && i16 == 0 && i17 == -65536) {
            i12 = 180;
        }
        return new TkhdData(i10, j10, i12);
    }

    @Nullable
    private static Track parseTrak(Atom.ContainerAtom containerAtom, Atom.LeafAtom leafAtom, long j10, @Nullable DrmInitData drmInitData, boolean z4, boolean z7) throws ParserException {
        Atom.LeafAtom leafAtom2;
        long j11;
        long[] jArr;
        long[] jArr2;
        Atom.ContainerAtom containerAtomOfType;
        Pair<long[], long[]> edts;
        Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom) Assertions.checkNotNull(containerAtom.getContainerAtomOfType(Atom.TYPE_mdia));
        int trackTypeForHdlr = getTrackTypeForHdlr(parseHdlr(((Atom.LeafAtom) Assertions.checkNotNull(containerAtom2.getLeafAtomOfType(Atom.TYPE_hdlr))).data));
        if (trackTypeForHdlr == -1) {
            return null;
        }
        TkhdData tkhd = parseTkhd(((Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_tkhd))).data);
        long jScaleLargeTimestamp = C.TIME_UNSET;
        if (j10 == C.TIME_UNSET) {
            leafAtom2 = leafAtom;
            j11 = tkhd.duration;
        } else {
            leafAtom2 = leafAtom;
            j11 = j10;
        }
        long mvhd = parseMvhd(leafAtom2.data);
        if (j11 != C.TIME_UNSET) {
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j11, 1000000L, mvhd);
        }
        long j12 = jScaleLargeTimestamp;
        Atom.ContainerAtom containerAtom3 = (Atom.ContainerAtom) Assertions.checkNotNull(((Atom.ContainerAtom) Assertions.checkNotNull(containerAtom2.getContainerAtomOfType(Atom.TYPE_minf))).getContainerAtomOfType(Atom.TYPE_stbl));
        Pair<Long, String> mdhd = parseMdhd(((Atom.LeafAtom) Assertions.checkNotNull(containerAtom2.getLeafAtomOfType(Atom.TYPE_mdhd))).data);
        StsdData stsd = parseStsd(((Atom.LeafAtom) Assertions.checkNotNull(containerAtom3.getLeafAtomOfType(Atom.TYPE_stsd))).data, tkhd.f17663id, tkhd.rotationDegrees, (String) mdhd.second, drmInitData, z7);
        if (z4 || (containerAtomOfType = containerAtom.getContainerAtomOfType(Atom.TYPE_edts)) == null || (edts = parseEdts(containerAtomOfType)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) edts.first;
            jArr2 = (long[]) edts.second;
            jArr = jArr3;
        }
        if (stsd.format == null) {
            return null;
        }
        return new Track(tkhd.f17663id, trackTypeForHdlr, ((Long) mdhd.first).longValue(), mvhd, j12, stsd.format, stsd.requiredSampleTransformation, stsd.trackEncryptionBoxes, stsd.nalUnitLengthFieldLength, jArr, jArr2);
    }

    public static List<TrackSampleTable> parseTraks(Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder, long j10, @Nullable DrmInitData drmInitData, boolean z4, boolean z7, Function<Track, Track> function) throws ParserException {
        Track trackApply;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < containerAtom.containerChildren.size(); i10++) {
            Atom.ContainerAtom containerAtom2 = containerAtom.containerChildren.get(i10);
            if (containerAtom2.type == 1953653099 && (trackApply = function.apply(parseTrak(containerAtom2, (Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_mvhd)), j10, drmInitData, z4, z7))) != null) {
                arrayList.add(parseStbl(trackApply, (Atom.ContainerAtom) Assertions.checkNotNull(((Atom.ContainerAtom) Assertions.checkNotNull(((Atom.ContainerAtom) Assertions.checkNotNull(containerAtom2.getContainerAtomOfType(Atom.TYPE_mdia))).getContainerAtomOfType(Atom.TYPE_minf))).getContainerAtomOfType(Atom.TYPE_stbl)), gaplessInfoHolder));
            }
        }
        return arrayList;
    }

    public static Pair<Metadata, Metadata> parseUdta(Atom.LeafAtom leafAtom) {
        ParsableByteArray parsableByteArray = leafAtom.data;
        parsableByteArray.setPosition(8);
        Metadata udtaMeta = null;
        Metadata smta = null;
        while (parsableByteArray.bytesLeft() >= 8) {
            int position = parsableByteArray.getPosition();
            int i10 = parsableByteArray.readInt();
            int i11 = parsableByteArray.readInt();
            if (i11 == 1835365473) {
                parsableByteArray.setPosition(position);
                udtaMeta = parseUdtaMeta(parsableByteArray, position + i10);
            } else if (i11 == 1936553057) {
                parsableByteArray.setPosition(position);
                smta = parseSmta(parsableByteArray, position + i10);
            }
            parsableByteArray.setPosition(position + i10);
        }
        return Pair.create(udtaMeta, smta);
    }

    @Nullable
    private static Metadata parseUdtaMeta(ParsableByteArray parsableByteArray, int i10) {
        parsableByteArray.skipBytes(8);
        maybeSkipRemainingMetaAtomHeaderBytes(parsableByteArray);
        while (parsableByteArray.getPosition() < i10) {
            int position = parsableByteArray.getPosition();
            int i11 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1768715124) {
                parsableByteArray.setPosition(position);
                return parseIlst(parsableByteArray, position + i11);
            }
            parsableByteArray.setPosition(position + i11);
        }
        return null;
    }

    private static void parseVideoSampleEntry(ParsableByteArray parsableByteArray, int i10, int i11, int i12, int i13, int i14, @Nullable DrmInitData drmInitData, StsdData stsdData, int i15) throws ParserException {
        DrmInitData drmInitData2;
        int i16;
        int i17;
        byte[] bArr;
        float f10;
        List<byte[]> list;
        String str;
        int i18 = i11;
        int i19 = i12;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        StsdData stsdData2 = stsdData;
        parsableByteArray.setPosition(i18 + 16);
        parsableByteArray.skipBytes(16);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(50);
        int position = parsableByteArray.getPosition();
        int iIntValue = i10;
        if (iIntValue == 1701733238) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i18, i19);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData2.trackEncryptionBoxes[i15] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        String str2 = MimeTypes.VIDEO_H263;
        String str3 = iIntValue == 1831958048 ? MimeTypes.VIDEO_MPEG : iIntValue == 1211250227 ? MimeTypes.VIDEO_H263 : null;
        float paspFromParent = 1.0f;
        byte[] projFromParent = null;
        String str4 = null;
        List<byte[]> listOf = null;
        int i20 = -1;
        int iIsoColorPrimariesToColorSpace = -1;
        int i21 = -1;
        int iIsoTransferCharacteristicsToColorTransfer = -1;
        ByteBuffer byteBufferAllocateHdrStaticInfo = null;
        EsdsData esdsFromParent = null;
        boolean z4 = false;
        while (true) {
            if (position - i18 >= i19) {
                drmInitData2 = drmInitDataCopyWithSchemeType;
                break;
            }
            parsableByteArray.setPosition(position);
            int position2 = parsableByteArray.getPosition();
            String str5 = str2;
            int i22 = parsableByteArray.readInt();
            if (i22 == 0) {
                drmInitData2 = drmInitDataCopyWithSchemeType;
                if (parsableByteArray.getPosition() - i18 == i19) {
                    break;
                }
            } else {
                drmInitData2 = drmInitDataCopyWithSchemeType;
            }
            ExtractorUtil.checkContainerInput(i22 > 0, "childAtomSize must be positive");
            int i23 = parsableByteArray.readInt();
            if (i23 == 1635148611) {
                ExtractorUtil.checkContainerInput(str3 == null, null);
                parsableByteArray.setPosition(position2 + 8);
                AvcConfig avcConfig = AvcConfig.parse(parsableByteArray);
                listOf = avcConfig.initializationData;
                stsdData2.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                if (!z4) {
                    paspFromParent = avcConfig.pixelWidthHeightRatio;
                }
                str4 = avcConfig.codecs;
                str = MimeTypes.VIDEO_H264;
            } else if (i23 == 1752589123) {
                ExtractorUtil.checkContainerInput(str3 == null, null);
                parsableByteArray.setPosition(position2 + 8);
                HevcConfig hevcConfig = HevcConfig.parse(parsableByteArray);
                listOf = hevcConfig.initializationData;
                stsdData2.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                if (!z4) {
                    paspFromParent = hevcConfig.pixelWidthHeightRatio;
                }
                str4 = hevcConfig.codecs;
                str = MimeTypes.VIDEO_H265;
            } else {
                if (i23 == 1685480259 || i23 == 1685485123) {
                    i16 = unsignedShort2;
                    i17 = iIntValue;
                    bArr = projFromParent;
                    f10 = paspFromParent;
                    list = listOf;
                    DolbyVisionConfig dolbyVisionConfig = DolbyVisionConfig.parse(parsableByteArray);
                    if (dolbyVisionConfig != null) {
                        str4 = dolbyVisionConfig.codecs;
                        str3 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                } else if (i23 == 1987076931) {
                    ExtractorUtil.checkContainerInput(str3 == null, null);
                    str = iIntValue == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                } else if (i23 == 1635135811) {
                    ExtractorUtil.checkContainerInput(str3 == null, null);
                    str = MimeTypes.VIDEO_AV1;
                } else if (i23 == 1668050025) {
                    if (byteBufferAllocateHdrStaticInfo == null) {
                        byteBufferAllocateHdrStaticInfo = allocateHdrStaticInfo();
                    }
                    ByteBuffer byteBuffer = byteBufferAllocateHdrStaticInfo;
                    byteBuffer.position(21);
                    byteBuffer.putShort(parsableByteArray.readShort());
                    byteBuffer.putShort(parsableByteArray.readShort());
                    byteBufferAllocateHdrStaticInfo = byteBuffer;
                    i16 = unsignedShort2;
                    i17 = iIntValue;
                    position += i22;
                    i18 = i11;
                    i19 = i12;
                    stsdData2 = stsdData;
                    str2 = str5;
                    drmInitDataCopyWithSchemeType = drmInitData2;
                    iIntValue = i17;
                    unsignedShort2 = i16;
                } else if (i23 == 1835295606) {
                    if (byteBufferAllocateHdrStaticInfo == null) {
                        byteBufferAllocateHdrStaticInfo = allocateHdrStaticInfo();
                    }
                    ByteBuffer byteBuffer2 = byteBufferAllocateHdrStaticInfo;
                    short s9 = parsableByteArray.readShort();
                    short s10 = parsableByteArray.readShort();
                    short s11 = parsableByteArray.readShort();
                    i17 = iIntValue;
                    short s12 = parsableByteArray.readShort();
                    short s13 = parsableByteArray.readShort();
                    List<byte[]> list2 = listOf;
                    short s14 = parsableByteArray.readShort();
                    byte[] bArr2 = projFromParent;
                    short s15 = parsableByteArray.readShort();
                    float f11 = paspFromParent;
                    short s16 = parsableByteArray.readShort();
                    long unsignedInt = parsableByteArray.readUnsignedInt();
                    long unsignedInt2 = parsableByteArray.readUnsignedInt();
                    i16 = unsignedShort2;
                    byteBuffer2.position(1);
                    byteBuffer2.putShort(s13);
                    byteBuffer2.putShort(s14);
                    byteBuffer2.putShort(s9);
                    byteBuffer2.putShort(s10);
                    byteBuffer2.putShort(s11);
                    byteBuffer2.putShort(s12);
                    byteBuffer2.putShort(s15);
                    byteBuffer2.putShort(s16);
                    byteBuffer2.putShort((short) (unsignedInt / WorkRequest.MIN_BACKOFF_MILLIS));
                    byteBuffer2.putShort((short) (unsignedInt2 / WorkRequest.MIN_BACKOFF_MILLIS));
                    byteBufferAllocateHdrStaticInfo = byteBuffer2;
                    listOf = list2;
                    projFromParent = bArr2;
                    paspFromParent = f11;
                    position += i22;
                    i18 = i11;
                    i19 = i12;
                    stsdData2 = stsdData;
                    str2 = str5;
                    drmInitDataCopyWithSchemeType = drmInitData2;
                    iIntValue = i17;
                    unsignedShort2 = i16;
                } else {
                    i16 = unsignedShort2;
                    i17 = iIntValue;
                    bArr = projFromParent;
                    f10 = paspFromParent;
                    list = listOf;
                    if (i23 == 1681012275) {
                        ExtractorUtil.checkContainerInput(str3 == null, null);
                        str3 = str5;
                    } else if (i23 == 1702061171) {
                        ExtractorUtil.checkContainerInput(str3 == null, null);
                        esdsFromParent = parseEsdsFromParent(parsableByteArray, position2);
                        String str6 = esdsFromParent.mimeType;
                        byte[] bArr3 = esdsFromParent.initializationData;
                        listOf = bArr3 != null ? ImmutableList.of(bArr3) : list;
                        str3 = str6;
                        projFromParent = bArr;
                        paspFromParent = f10;
                        position += i22;
                        i18 = i11;
                        i19 = i12;
                        stsdData2 = stsdData;
                        str2 = str5;
                        drmInitDataCopyWithSchemeType = drmInitData2;
                        iIntValue = i17;
                        unsignedShort2 = i16;
                    } else if (i23 == 1885434736) {
                        paspFromParent = parsePaspFromParent(parsableByteArray, position2);
                        listOf = list;
                        projFromParent = bArr;
                        z4 = true;
                        position += i22;
                        i18 = i11;
                        i19 = i12;
                        stsdData2 = stsdData;
                        str2 = str5;
                        drmInitDataCopyWithSchemeType = drmInitData2;
                        iIntValue = i17;
                        unsignedShort2 = i16;
                    } else if (i23 == 1937126244) {
                        projFromParent = parseProjFromParent(parsableByteArray, position2, i22);
                        listOf = list;
                        paspFromParent = f10;
                        position += i22;
                        i18 = i11;
                        i19 = i12;
                        stsdData2 = stsdData;
                        str2 = str5;
                        drmInitDataCopyWithSchemeType = drmInitData2;
                        iIntValue = i17;
                        unsignedShort2 = i16;
                    } else if (i23 == 1936995172) {
                        int unsignedByte = parsableByteArray.readUnsignedByte();
                        parsableByteArray.skipBytes(3);
                        if (unsignedByte == 0) {
                            int unsignedByte2 = parsableByteArray.readUnsignedByte();
                            if (unsignedByte2 == 0) {
                                i20 = 0;
                            } else if (unsignedByte2 == 1) {
                                i20 = 1;
                            } else if (unsignedByte2 == 2) {
                                i20 = 2;
                            } else if (unsignedByte2 == 3) {
                                i20 = 3;
                            }
                        }
                    } else if (i23 == 1668246642) {
                        int i24 = parsableByteArray.readInt();
                        if (i24 == TYPE_nclx || i24 == TYPE_nclc) {
                            int unsignedShort3 = parsableByteArray.readUnsignedShort();
                            int unsignedShort4 = parsableByteArray.readUnsignedShort();
                            parsableByteArray.skipBytes(2);
                            boolean z7 = i22 == 19 && (parsableByteArray.readUnsignedByte() & 128) != 0;
                            iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(unsignedShort3);
                            i21 = z7 ? 1 : 2;
                            iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(unsignedShort4);
                        } else {
                            Log.w(TAG, "Unsupported color type: " + Atom.getAtomTypeString(i24));
                        }
                    }
                }
                listOf = list;
                projFromParent = bArr;
                paspFromParent = f10;
                position += i22;
                i18 = i11;
                i19 = i12;
                stsdData2 = stsdData;
                str2 = str5;
                drmInitDataCopyWithSchemeType = drmInitData2;
                iIntValue = i17;
                unsignedShort2 = i16;
            }
            str3 = str;
            i16 = unsignedShort2;
            i17 = iIntValue;
            position += i22;
            i18 = i11;
            i19 = i12;
            stsdData2 = stsdData;
            str2 = str5;
            drmInitDataCopyWithSchemeType = drmInitData2;
            iIntValue = i17;
            unsignedShort2 = i16;
        }
        int i25 = unsignedShort2;
        byte[] bArr4 = projFromParent;
        float f12 = paspFromParent;
        List<byte[]> list3 = listOf;
        if (str3 == null) {
            return;
        }
        Format.Builder drmInitData3 = new Format.Builder().setId(i13).setSampleMimeType(str3).setCodecs(str4).setWidth(unsignedShort).setHeight(i25).setPixelWidthHeightRatio(f12).setRotationDegrees(i14).setProjectionData(bArr4).setStereoMode(i20).setInitializationData(list3).setDrmInitData(drmInitData2);
        int i26 = iIsoColorPrimariesToColorSpace;
        int i27 = i21;
        int i28 = iIsoTransferCharacteristicsToColorTransfer;
        if (i26 != -1 || i27 != -1 || i28 != -1 || byteBufferAllocateHdrStaticInfo != null) {
            drmInitData3.setColorInfo(new ColorInfo(i26, i27, i28, byteBufferAllocateHdrStaticInfo != null ? byteBufferAllocateHdrStaticInfo.array() : null));
        }
        if (esdsFromParent != null) {
            drmInitData3.setAverageBitrate(esdsFromParent.bitrate).setPeakBitrate(esdsFromParent.peakBitrate);
        }
        stsdData.format = drmInitData3.build();
    }
}
