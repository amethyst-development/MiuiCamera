package h9;

import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import org.apache.poi.hslf.model.PPFont;
import org.apache.poi.hssf.record.PaletteRecord;
import org.apache.poi.ss.formula.ptg.AreaErrPtg;
import org.apache.poi.ss.formula.ptg.DeletedArea3DPtg;

/* JADX INFO: renamed from: h9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2692a {

    /* JADX INFO: renamed from: h9.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0308a {
    }

    /* JADX INFO: renamed from: h9.a$b */
    public static class b extends AbstractC0308a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int[] f22385a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        public static final int[] b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    }

    /* JADX INFO: renamed from: h9.a$c */
    public static class c extends AbstractC0308a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final byte[] f22386a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, PPFont.FF_DECORATIVE, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, PPFont.FF_MODERN, 49, 50, 51, 52, 53, 54, 55, PaletteRecord.STANDARD_PALETTE_SIZE, 57, AreaErrPtg.sid, 47};
        public static final byte[] b = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, PPFont.FF_DECORATIVE, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, PPFont.FF_MODERN, 49, 50, 51, 52, 53, 54, 55, PaletteRecord.STANDARD_PALETTE_SIZE, 57, 45, 95};
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e3, code lost:
    
        if (r6 != 4) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(int i10, byte[] bArr) {
        int length = bArr.length;
        int i11 = (length * 3) / 4;
        byte[] bArr2 = new byte[i11];
        int[] iArr = (i10 & 8) == 0 ? b.f22385a : b.b;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i12 < length) {
            if (i13 == 0) {
                while (true) {
                    int i16 = i12 + 4;
                    if (i16 > length || (i14 = (iArr[bArr[i12] & 255] << 18) | (iArr[bArr[i12 + 1] & 255] << 12) | (iArr[bArr[i12 + 2] & 255] << 6) | iArr[bArr[i12 + 3] & 255]) < 0) {
                        break;
                    }
                    bArr2[i15 + 2] = (byte) i14;
                    bArr2[i15 + 1] = (byte) (i14 >> 8);
                    bArr2[i15] = (byte) (i14 >> 16);
                    i15 += 3;
                    i12 = i16;
                }
                if (i12 >= length) {
                    break;
                }
            }
            int i17 = i12 + 1;
            int i18 = iArr[bArr[i12] & 255];
            if (i13 != 0) {
                if (i13 == 1) {
                    if (i18 < 0) {
                        if (i18 != -1) {
                            break;
                        }
                        i12 = i17;
                    }
                    i18 |= i14 << 6;
                } else if (i13 == 2) {
                    if (i18 < 0) {
                        if (i18 != -2) {
                            if (i18 != -1) {
                                break;
                            }
                        } else {
                            bArr2[i15] = (byte) (i14 >> 4);
                            i13 = 4;
                            i15++;
                        }
                        i12 = i17;
                    }
                    i18 |= i14 << 6;
                } else if (i13 != 3) {
                    if (i13 == 4) {
                        if (i18 != -2) {
                            if (i18 != -1) {
                                break;
                            }
                        } else {
                            i13++;
                        }
                        i12 = i17;
                    } else {
                        if (i13 == 5 && i18 != -1) {
                            break;
                        }
                        i12 = i17;
                    }
                } else if (i18 >= 0) {
                    i18 |= i14 << 6;
                    bArr2[i15 + 2] = (byte) i18;
                    bArr2[i15 + 1] = (byte) (i18 >> 8);
                    bArr2[i15] = (byte) (i18 >> 16);
                    i15 += 3;
                    i13 = 0;
                } else {
                    if (i18 != -2) {
                        if (i18 != -1) {
                            break;
                        }
                    } else {
                        bArr2[i15 + 1] = (byte) (i14 >> 2);
                        bArr2[i15] = (byte) (i14 >> 10);
                        i15 += 2;
                        i13 = 5;
                    }
                    i12 = i17;
                }
                i13++;
            } else {
                if (i18 < 0) {
                    if (i18 != -1) {
                        break;
                    }
                    i12 = i17;
                }
                i13++;
            }
            i14 = i18;
            i12 = i17;
        }
        if (i13 != 1) {
            if (i13 == 2) {
                bArr2[i15] = (byte) (i14 >> 4);
                i15++;
            } else if (i13 == 3) {
                int i19 = i15 + 1;
                bArr2[i15] = (byte) (i14 >> 10);
                i15 += 2;
                bArr2[i19] = (byte) (i14 >> 2);
            }
            if (i15 == i11) {
                return bArr2;
            }
            byte[] bArr3 = new byte[i15];
            System.arraycopy(bArr2, 0, bArr3, 0, i15);
            return bArr3;
        }
        throw new IllegalArgumentException("bad base-64");
    }

    public static String b(int i10, byte[] bArr) {
        try {
            return new String(c(i10, bArr), C.ASCII_NAME);
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public static byte[] c(int i10, byte[] bArr) {
        int length = bArr.length;
        int i11 = 0;
        boolean z4 = (i10 & 1) == 0;
        boolean z7 = (i10 & 2) == 0;
        byte[] bArr2 = (i10 & 8) == 0 ? c.f22386a : c.b;
        int i12 = z7 ? 19 : -1;
        int i13 = (length / 3) * 4;
        int i14 = length % 3;
        if (z4) {
            if (i14 > 0) {
                i13 += 4;
            }
        } else if (i14 == 1) {
            i13 += 2;
        } else if (i14 == 2) {
            i13 += 3;
        }
        if (z7 && length > 0) {
            i13 += ((length - 1) / 57) + 1;
        }
        byte[] bArr3 = new byte[i13];
        int i15 = i12;
        int i16 = 0;
        while (true) {
            int i17 = i11 + 3;
            if (i17 > length) {
                break;
            }
            int i18 = (bArr[i11 + 2] & 255) | ((bArr[i11] & 255) << 16) | ((bArr[i11 + 1] & 255) << 8);
            bArr3[i16] = bArr2[(i18 >> 18) & 63];
            bArr3[i16 + 1] = bArr2[(i18 >> 12) & 63];
            bArr3[i16 + 2] = bArr2[(i18 >> 6) & 63];
            bArr3[i16 + 3] = bArr2[i18 & 63];
            int i19 = i16 + 4;
            i15--;
            if (i15 == 0) {
                i16 += 5;
                bArr3[i19] = 10;
                i15 = 19;
            } else {
                i16 = i19;
            }
            i11 = i17;
        }
        if (i11 == length - 1) {
            int i20 = (bArr[i11] & 255) << 4;
            bArr3[i16] = bArr2[(i20 >> 6) & 63];
            int i21 = i16 + 2;
            bArr3[i16 + 1] = bArr2[i20 & 63];
            if (z4) {
                bArr3[i21] = DeletedArea3DPtg.sid;
                i21 = i16 + 4;
                bArr3[i16 + 3] = DeletedArea3DPtg.sid;
            }
            if (z7) {
                bArr3[i21] = 10;
            }
        } else if (i11 == length - 2) {
            int i22 = ((bArr[i11 + 1] & 255) << 2) | ((bArr[i11] & 255) << 10);
            bArr3[i16] = bArr2[(i22 >> 12) & 63];
            bArr3[i16 + 1] = bArr2[(i22 >> 6) & 63];
            int i23 = i16 + 3;
            bArr3[i16 + 2] = bArr2[i22 & 63];
            if (z4) {
                bArr3[i23] = DeletedArea3DPtg.sid;
                i23 = i16 + 4;
            }
            if (z7) {
                bArr3[i23] = 10;
            }
        } else if (z7 && i16 > 0 && i15 != 19) {
            bArr3[i16] = 10;
        }
        return bArr3;
    }
}
