package org.jcodec.containers.mp4.boxes;

import P8.n;
import com.google.android.exoplayer2.audio.WavUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jcodec.containers.mp4.boxes.ChannelBox;

/* JADX INFO: loaded from: classes7.dex */
public class AudioSampleEntry extends SampleEntry {
    public static final nj.b[] EMPTY;
    private static final List<nj.b> MATRIX_STEREO;
    private static final List<nj.b> MONO = Arrays.asList(nj.b.f26952z);
    private static final List<nj.b> STEREO;
    public static int kAudioFormatFlagIsAlignedHigh = 16;
    public static int kAudioFormatFlagIsBigEndian = 2;
    public static int kAudioFormatFlagIsFloat = 1;
    public static int kAudioFormatFlagIsNonInterleaved = 32;
    public static int kAudioFormatFlagIsNonMixable = 64;
    public static int kAudioFormatFlagIsPacked = 8;
    public static int kAudioFormatFlagIsSignedInteger = 4;
    public static Set<String> pcms;
    private static Map<nj.b, nj.a> translationStereo;
    private static Map<nj.b, nj.a> translationSurround;
    private int bytesPerFrame;
    private int bytesPerPkt;
    private int bytesPerSample;
    private short channelCount;
    private int compressionId;
    private int lpcmFlags;
    private int pktSize;
    private short revision;
    private float sampleRate;
    private short sampleSize;
    private int samplesPerPkt;

    /* JADX INFO: renamed from: vendor, reason: collision with root package name */
    private int f27306vendor;
    private short version;

    static {
        nj.b bVar = nj.b.d;
        nj.b bVar2 = nj.b.e;
        STEREO = Arrays.asList(bVar, bVar2);
        nj.b bVar3 = nj.b.f26950x;
        nj.b bVar4 = nj.b.f26951y;
        MATRIX_STEREO = Arrays.asList(bVar3, bVar4);
        EMPTY = new nj.b[0];
        HashSet hashSet = new HashSet();
        pcms = hashSet;
        hashSet.add("raw ");
        pcms.add("twos");
        pcms.add("sowt");
        pcms.add("fl32");
        pcms.add("fl64");
        pcms.add("in24");
        pcms.add("in32");
        pcms.add("lpcm");
        translationStereo = new HashMap();
        translationSurround = new HashMap();
        Map<nj.b, nj.a> map = translationStereo;
        nj.a aVar = nj.a.b;
        map.put(bVar, aVar);
        Map<nj.b, nj.a> map2 = translationStereo;
        nj.a aVar2 = nj.a.f26909c;
        map2.put(bVar2, aVar2);
        translationStereo.put(nj.b.f26929J, aVar);
        translationStereo.put(nj.b.f26930K, aVar2);
        translationStereo.put(bVar3, aVar);
        translationStereo.put(bVar4, aVar2);
        Map<nj.b, nj.a> map3 = translationStereo;
        nj.b bVar5 = nj.b.f26947u;
        map3.put(bVar5, aVar);
        Map<nj.b, nj.a> map4 = translationStereo;
        nj.b bVar6 = nj.b.f26948v;
        map4.put(bVar6, aVar2);
        translationSurround.put(bVar, nj.a.d);
        translationSurround.put(bVar2, nj.a.e);
        translationSurround.put(nj.b.f26936j, nj.a.f26914j);
        translationSurround.put(nj.b.f26937k, nj.a.f26915k);
        translationSurround.put(nj.b.f26932f, nj.a.f26910f);
        Map<nj.b, nj.a> map5 = translationSurround;
        nj.b bVar7 = nj.b.f26938l;
        nj.a aVar3 = nj.a.f26916l;
        map5.put(bVar7, aVar3);
        translationSurround.put(nj.b.f26920A, aVar3);
        Map<nj.b, nj.a> map6 = translationSurround;
        nj.b bVar8 = nj.b.f26934h;
        nj.a aVar4 = nj.a.f26912h;
        map6.put(bVar8, aVar4);
        translationSurround.put(nj.b.f26939m, aVar4);
        Map<nj.b, nj.a> map7 = translationSurround;
        nj.b bVar9 = nj.b.f26935i;
        nj.a aVar5 = nj.a.f26913i;
        map7.put(bVar9, aVar5);
        translationSurround.put(nj.b.f26940n, aVar5);
        translationSurround.put(nj.b.f26945s, nj.a.f26917m);
        translationSurround.put(nj.b.f26946t, nj.a.f26918n);
        Map<nj.b, nj.a> map8 = translationSurround;
        nj.b bVar10 = nj.b.f26949w;
        nj.a aVar6 = nj.a.f26911g;
        map8.put(bVar10, aVar6);
        translationSurround.put(nj.b.f26933g, aVar6);
        translationSurround.put(bVar3, aVar);
        translationSurround.put(bVar4, aVar2);
        translationSurround.put(bVar5, aVar);
        translationSurround.put(bVar6, aVar2);
    }

    public AudioSampleEntry(b bVar) {
        super(bVar);
    }

    public static void _setLabels(TrakBox trakBox, nj.b[] bVarArr) {
        ChannelBox channelBoxCreateChannelBox = (ChannelBox) NodeBox.findFirstPath(trakBox, ChannelBox.class, new String[]{"mdia", "minf", "stbl", "stsd", null, "chan"});
        if (channelBoxCreateChannelBox == null) {
            channelBoxCreateChannelBox = ChannelBox.createChannelBox();
            ((SampleEntry) NodeBox.findFirstPath(trakBox, SampleEntry.class, new String[]{"mdia", "minf", "stbl", "stsd", null})).add(channelBoxCreateChannelBox);
        }
        setLabels(bVarArr, channelBoxCreateChannelBox);
    }

    public static AudioSampleEntry audioSampleEntry(String str, int i10, int i11, int i12, int i13, ByteOrder byteOrder) {
        AudioSampleEntry audioSampleEntryCreateAudioSampleEntry = createAudioSampleEntry(b.a(0L, str), (short) i10, (short) i12, (short) 16, i13, (short) 0, 0, 65535, 0, 1, i11, i12 * i11, i11, (short) 1);
        NodeBox nodeBox = new NodeBox(new b("wave"));
        audioSampleEntryCreateAudioSampleEntry.add(nodeBox);
        nodeBox.add(FormatBox.createFormatBox(str));
        nodeBox.add(EndianBox.createEndianBox(byteOrder));
        nodeBox.add(Box.terminatorAtom());
        return audioSampleEntryCreateAudioSampleEntry;
    }

    public static AudioSampleEntry audioSampleEntryPCM(lj.a aVar) {
        return audioSampleEntry(lookupFourcc(aVar), 1, aVar.b >> 3, aVar.f23899c, aVar.f23898a, aVar.d ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
    }

    public static AudioSampleEntry compressedAudioSampleEntry(String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        return createAudioSampleEntry(b.a(0L, str), (short) i10, (short) i12, (short) 16, i13, (short) 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, 0, i14, i15, i16, 2, (short) 0);
    }

    public static AudioSampleEntry createAudioSampleEntry(b bVar, short s9, short s10, short s11, int i10, short s12, int i11, int i12, int i13, int i14, int i15, int i16, int i17, short s13) {
        AudioSampleEntry audioSampleEntry = new AudioSampleEntry(bVar);
        audioSampleEntry.drefInd = s9;
        audioSampleEntry.channelCount = s10;
        audioSampleEntry.sampleSize = s11;
        audioSampleEntry.sampleRate = i10;
        audioSampleEntry.revision = s12;
        audioSampleEntry.f27306vendor = i11;
        audioSampleEntry.compressionId = i12;
        audioSampleEntry.pktSize = i13;
        audioSampleEntry.samplesPerPkt = i14;
        audioSampleEntry.bytesPerPkt = i15;
        audioSampleEntry.bytesPerFrame = i16;
        audioSampleEntry.bytesPerSample = i17;
        audioSampleEntry.version = s13;
        return audioSampleEntry;
    }

    public static nj.b[] extractLabels(ChannelBox.a[] aVarArr) {
        nj.b bVar;
        nj.b[] bVarArr = new nj.b[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            int i11 = aVarArr[i10].f27307a;
            nj.b[] bVarArr2 = (nj.b[]) nj.b.f26931c.toArray(new nj.b[0]);
            int i12 = 0;
            while (true) {
                if (i12 >= bVarArr2.length) {
                    bVar = nj.b.f26952z;
                    break;
                }
                bVar = bVarArr2[i12];
                if (bVar.f26953a == i11) {
                    break;
                }
                i12++;
            }
            bVarArr[i10] = bVar;
        }
        return bVarArr;
    }

    public static nj.b[] getLabelsByBitmap(long j10) {
        ArrayList arrayList = new ArrayList();
        for (nj.b bVar : (nj.b[]) nj.b.f26931c.toArray(new nj.b[0])) {
            if ((bVar.b & j10) != 0) {
                arrayList.add(bVar);
            }
        }
        return (nj.b[]) arrayList.toArray(new nj.b[0]);
    }

    public static nj.b[] getLabelsFromChan(ChannelBox channelBox) {
        nj.b bVar;
        long channelLayout = channelBox.getChannelLayout();
        if ((channelLayout >> 16) != 147) {
            pj.a[] aVarArr = (pj.a[]) pj.a.f27588c.toArray(new pj.a[0]);
            for (int i10 = 0; i10 < aVarArr.length; i10++) {
                pj.a aVar = aVarArr[i10];
                if (aVar.f27589a == channelLayout) {
                    return aVar == pj.a.d ? extractLabels(channelBox.getDescriptions()) : aVar == pj.a.e ? getLabelsByBitmap(channelBox.getChannelBitmap()) : aVar.b;
                }
            }
            return EMPTY;
        }
        int i11 = ((int) channelLayout) & 65535;
        nj.b[] bVarArr = new nj.b[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = 65536 | i12;
            nj.b[] bVarArr2 = (nj.b[]) nj.b.f26931c.toArray(new nj.b[0]);
            int i14 = 0;
            while (true) {
                if (i14 >= bVarArr2.length) {
                    bVar = nj.b.f26952z;
                    break;
                }
                bVar = bVarArr2[i14];
                if (bVar.f26953a == i13) {
                    break;
                }
                i14++;
            }
            bVarArr[i12] = bVar;
        }
        return bVarArr;
    }

    public static nj.b[] getLabelsFromSampleEntry(AudioSampleEntry audioSampleEntry) {
        ChannelBox channelBox = (ChannelBox) NodeBox.findFirst(audioSampleEntry, ChannelBox.class, "chan");
        if (channelBox != null) {
            return getLabelsFromChan(channelBox);
        }
        int channelCount = audioSampleEntry.getChannelCount();
        switch (channelCount) {
            case 1:
                return new nj.b[]{nj.b.f26952z};
            case 2:
                return new nj.b[]{nj.b.d, nj.b.e};
            case 3:
                return new nj.b[]{nj.b.d, nj.b.e, nj.b.f26932f};
            case 4:
                return new nj.b[]{nj.b.d, nj.b.e, nj.b.f26934h, nj.b.f26935i};
            case 5:
                return new nj.b[]{nj.b.d, nj.b.e, nj.b.f26932f, nj.b.f26934h, nj.b.f26935i};
            case 6:
                return new nj.b[]{nj.b.d, nj.b.e, nj.b.f26932f, nj.b.f26933g, nj.b.f26934h, nj.b.f26935i};
            default:
                nj.b[] bVarArr = new nj.b[channelCount];
                Arrays.fill(bVarArr, nj.b.f26952z);
                return bVarArr;
        }
    }

    public static nj.b[] getLabelsFromTrack(TrakBox trakBox) {
        return getLabelsFromSampleEntry((AudioSampleEntry) trakBox.getSampleEntries()[0]);
    }

    public static String lookupFourcc(lj.a aVar) {
        int i10 = aVar.b;
        if (i10 == 16 && !aVar.d) {
            return "sowt";
        }
        if (i10 == 24) {
            return "in24";
        }
        throw new n("Audio format " + aVar + " is not supported.");
    }

    public static void setLabel(TrakBox trakBox, int i10, nj.b bVar) {
        nj.b[] labelsFromTrack = getLabelsFromTrack(trakBox);
        labelsFromTrack[i10] = bVar;
        _setLabels(trakBox, labelsFromTrack);
    }

    public static void setLabels(nj.b[] bVarArr, ChannelBox channelBox) {
        channelBox.setChannelLayout(pj.a.d.f27589a);
        ChannelBox.a[] aVarArr = new ChannelBox.a[bVarArr.length];
        for (int i10 = 0; i10 < bVarArr.length; i10++) {
            aVarArr[i10] = new ChannelBox.a(bVarArr[i10].f26953a, 0, new float[]{0.0f, 0.0f, 0.0f});
        }
        channelBox.setDescriptions(aVarArr);
    }

    private nj.a[] translate(Map<nj.b, nj.a> map, nj.b[] bVarArr) {
        nj.a[] aVarArr = new nj.a[bVarArr.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < bVarArr.length) {
            aVarArr[i11] = map.get(bVarArr[i10]);
            i10++;
            i11++;
        }
        return aVarArr;
    }

    public int calcFrameSize() {
        int i10;
        return (this.version == 0 || (i10 = this.bytesPerFrame) == 0) ? (this.sampleSize >> 3) * this.channelCount : i10;
    }

    public int calcSampleSize() {
        return calcFrameSize() / this.channelCount;
    }

    @Override // org.jcodec.containers.mp4.boxes.SampleEntry, org.jcodec.containers.mp4.boxes.NodeBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putShort(this.version);
        byteBuffer.putShort(this.revision);
        byteBuffer.putInt(this.f27306vendor);
        short s9 = this.version;
        if (s9 < 2) {
            byteBuffer.putShort(this.channelCount);
            if (this.version == 0) {
                byteBuffer.putShort(this.sampleSize);
            } else {
                byteBuffer.putShort((short) 16);
            }
            byteBuffer.putShort((short) this.compressionId);
            byteBuffer.putShort((short) this.pktSize);
            byteBuffer.putInt((int) Math.round(((double) this.sampleRate) * 65536.0d));
            if (this.version == 1) {
                byteBuffer.putInt(this.samplesPerPkt);
                byteBuffer.putInt(this.bytesPerPkt);
                byteBuffer.putInt(this.bytesPerFrame);
                byteBuffer.putInt(this.bytesPerSample);
            }
        } else if (s9 == 2) {
            byteBuffer.putShort((short) 3);
            byteBuffer.putShort((short) 16);
            byteBuffer.putShort((short) -2);
            byteBuffer.putShort((short) 0);
            byteBuffer.putInt(65536);
            byteBuffer.putInt(72);
            byteBuffer.putLong(Double.doubleToLongBits(this.sampleRate));
            byteBuffer.putInt(this.channelCount);
            byteBuffer.putInt(2130706432);
            byteBuffer.putInt(this.sampleSize);
            byteBuffer.putInt(this.lpcmFlags);
            byteBuffer.putInt(this.bytesPerFrame);
            byteBuffer.putInt(this.samplesPerPkt);
        }
        writeExtensions(byteBuffer);
    }

    public int getBytesPerFrame() {
        return this.bytesPerFrame;
    }

    public int getBytesPerSample() {
        return this.bytesPerSample;
    }

    public short getChannelCount() {
        return this.channelCount;
    }

    public ByteOrder getEndian() {
        EndianBox endianBox = (EndianBox) NodeBox.findFirstPath(this, EndianBox.class, new String[]{WaveExtension.fourcc(), EndianBox.fourcc()});
        return endianBox == null ? "twos".equals(this.header.f27322a) ? ByteOrder.BIG_ENDIAN : "lpcm".equals(this.header.f27322a) ? (this.lpcmFlags & kAudioFormatFlagIsBigEndian) != 0 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN : "sowt".equals(this.header.f27322a) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN : endianBox.getEndian();
    }

    public lj.a getFormat() {
        int i10 = (int) this.sampleRate;
        int iCalcSampleSize = calcSampleSize() << 3;
        short s9 = this.channelCount;
        boolean z4 = getEndian() == ByteOrder.BIG_ENDIAN;
        lj.a aVar = new lj.a();
        aVar.f23898a = i10;
        aVar.b = iCalcSampleSize;
        aVar.f23899c = s9;
        aVar.d = z4;
        return aVar;
    }

    public nj.a[] getLabels() {
        ChannelBox channelBox = (ChannelBox) NodeBox.findFirst(this, ChannelBox.class, "chan");
        if (channelBox != null) {
            nj.b[] labelsFromChan = getLabelsFromChan(channelBox);
            return this.channelCount == 2 ? translate(translationStereo, labelsFromChan) : translate(translationSurround, labelsFromChan);
        }
        int i10 = this.channelCount;
        nj.a aVar = nj.a.f26908a;
        if (i10 == 1) {
            return new nj.a[]{aVar};
        }
        if (i10 == 2) {
            return new nj.a[]{nj.a.b, nj.a.f26909c};
        }
        if (i10 == 6) {
            return new nj.a[]{nj.a.d, nj.a.e, nj.a.f26910f, nj.a.f26911g, nj.a.f26912h, nj.a.f26913i};
        }
        nj.a[] aVarArr = new nj.a[i10];
        Arrays.fill(aVarArr, aVar);
        return aVarArr;
    }

    public float getSampleRate() {
        return this.sampleRate;
    }

    public short getSampleSize() {
        return this.sampleSize;
    }

    public short getVersion() {
        return this.version;
    }

    public boolean isFloat() {
        return "fl32".equals(this.header.f27322a) || "fl64".equals(this.header.f27322a) || ("lpcm".equals(this.header.f27322a) && (this.lpcmFlags & kAudioFormatFlagIsFloat) != 0);
    }

    public boolean isPCM() {
        return pcms.contains(this.header.f27322a);
    }

    @Override // org.jcodec.containers.mp4.boxes.SampleEntry, org.jcodec.containers.mp4.boxes.NodeBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        this.version = byteBuffer.getShort();
        this.revision = byteBuffer.getShort();
        this.f27306vendor = byteBuffer.getInt();
        this.channelCount = byteBuffer.getShort();
        this.sampleSize = byteBuffer.getShort();
        this.compressionId = byteBuffer.getShort();
        this.pktSize = byteBuffer.getShort();
        int i10 = byteBuffer.getInt();
        HashMap map = sj.a.f28378a;
        this.sampleRate = (((long) i10) & 4294967295L) / 65536.0f;
        short s9 = this.version;
        if (s9 == 1) {
            this.samplesPerPkt = byteBuffer.getInt();
            this.bytesPerPkt = byteBuffer.getInt();
            this.bytesPerFrame = byteBuffer.getInt();
            this.bytesPerSample = byteBuffer.getInt();
        } else if (s9 == 2) {
            byteBuffer.getInt();
            this.sampleRate = (float) Double.longBitsToDouble(byteBuffer.getLong());
            this.channelCount = (short) byteBuffer.getInt();
            byteBuffer.getInt();
            this.sampleSize = (short) byteBuffer.getInt();
            this.lpcmFlags = byteBuffer.getInt();
            this.bytesPerFrame = byteBuffer.getInt();
            this.samplesPerPkt = byteBuffer.getInt();
        }
        parseExtensions(byteBuffer);
    }
}
