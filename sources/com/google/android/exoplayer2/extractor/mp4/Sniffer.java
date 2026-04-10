package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
final class Sniffer {
    public static final int BRAND_HEIC = 1751476579;
    public static final int BRAND_QUICKTIME = 1903435808;
    private static final int[] COMPATIBLE_BRANDS = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Atom.TYPE_avc1, Atom.TYPE_hvc1, Atom.TYPE_hev1, Atom.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};
    private static final int SEARCH_LENGTH = 4096;

    private Sniffer() {
    }

    private static boolean isCompatibleBrand(int i10, boolean z4) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        if (i10 == 1751476579 && z4) {
            return true;
        }
        for (int i11 : COMPATIBLE_BRANDS) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public static boolean sniffFragmented(ExtractorInput extractorInput) throws IOException {
        return sniffInternal(extractorInput, true, false);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:85:0x0085 */
    private static boolean sniffInternal(ExtractorInput extractorInput, boolean z4, boolean z7) throws IOException {
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        boolean z13;
        boolean z14;
        long length = extractorInput.getLength();
        long j10 = -1;
        int i11 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j11 = IjkMediaMeta.AV_CH_TOP_FRONT_LEFT;
        if (i11 != 0 && length <= IjkMediaMeta.AV_CH_TOP_FRONT_LEFT) {
            j11 = length;
        }
        int i12 = (int) j11;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        boolean z15 = false;
        int i13 = 0;
        boolean z16 = false;
        while (i13 < i12) {
            parsableByteArray.reset(8);
            if (!extractorInput.peekFully(parsableByteArray.getData(), z15 ? 1 : 0, 8, true)) {
                break;
            }
            long unsignedInt = parsableByteArray.readUnsignedInt();
            int i14 = parsableByteArray.readInt();
            if (unsignedInt == 1) {
                extractorInput.peekFully(parsableByteArray.getData(), 8, 8);
                parsableByteArray.setLimit(16);
                i10 = 16;
                unsignedInt = parsableByteArray.readLong();
            } else {
                if (unsignedInt == 0) {
                    long length2 = extractorInput.getLength();
                    if (length2 != j10) {
                        unsignedInt = (length2 - extractorInput.getPeekPosition()) + ((long) 8);
                    }
                }
                i10 = 8;
            }
            long j12 = i10;
            if (unsignedInt < j12) {
                return z15;
            }
            i13 += i10;
            if (i14 == 1836019574) {
                i12 += (int) unsignedInt;
                if (i11 != 0 && i12 > length) {
                    i12 = (int) length;
                }
            } else {
                if (i14 == 1836019558 || i14 == 1836475768) {
                    z10 = z15 ? 1 : 0;
                    z11 = true;
                    z12 = true;
                    break;
                }
                int i15 = i11;
                if ((((long) i13) + unsignedInt) - j12 >= i12) {
                    z10 = false;
                    z11 = true;
                    break;
                }
                int i16 = (int) (unsignedInt - j12);
                i13 += i16;
                if (i14 != 1718909296) {
                    z13 = false;
                    z16 = z16;
                    if (i16 != 0) {
                        extractorInput.advancePeekPosition(i16);
                        z16 = z16;
                    }
                } else {
                    if (i16 < 8) {
                        return false;
                    }
                    parsableByteArray.reset(i16);
                    extractorInput.peekFully(parsableByteArray.getData(), 0, i16);
                    int i17 = i16 / 4;
                    int i18 = 0;
                    while (true) {
                        if (i18 >= i17) {
                            z14 = z16;
                            break;
                        }
                        if (i18 == 1) {
                            parsableByteArray.skipBytes(4);
                        } else if (isCompatibleBrand(parsableByteArray.readInt(), z7)) {
                            z14 = true;
                            break;
                        }
                        i18++;
                    }
                    if (!z14) {
                        return false;
                    }
                    z13 = false;
                    z16 = z14;
                }
                z15 = z13;
                i11 = i15;
            }
            j10 = -1;
            z16 = z16;
        }
        z10 = z15 ? 1 : 0;
        z11 = true;
        z12 = z10 ? 1 : 0;
        return (z16 && z4 == z12) ? z11 : z10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean sniffUnfragmented(ExtractorInput extractorInput) throws IOException {
        return sniffInternal(extractorInput, false, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static boolean sniffUnfragmented(ExtractorInput extractorInput, boolean z4) throws IOException {
        return sniffInternal(extractorInput, false, z4);
    }
}
