package C6;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.firebase.crashlytics.internal.common.IdManager;
import org.apache.poi.ss.util.IEEEDouble;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f1687a = String.valueOf(Integer.MIN_VALUE);
    public static final String b = String.valueOf(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f1688c = new int[1000];
    public static final String[] d;
    public static final String[] e;

    static {
        int i10 = 0;
        for (int i11 = 0; i11 < 10; i11++) {
            for (int i12 = 0; i12 < 10; i12++) {
                int i13 = 0;
                while (i13 < 10) {
                    f1688c[i10] = ((i11 + 48) << 16) | ((i12 + 48) << 8) | (i13 + 48);
                    i13++;
                    i10++;
                }
            }
        }
        d = new String[]{SessionDescription.SUPPORTED_SDP_VERSION, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, ExifInterface.GPS_MEASUREMENT_2D, ExifInterface.GPS_MEASUREMENT_3D, "4", "5", "6", "7", "8", "9", "10"};
        e = new String[]{"-1", "-2", "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};
    }

    public static int a(char[] cArr, int i10, int i11) {
        int i12 = f1688c[i10];
        cArr[i11] = (char) (i12 >> 16);
        int i13 = i11 + 2;
        cArr[i11 + 1] = (char) ((i12 >> 8) & 127);
        int i14 = i11 + 3;
        cArr[i13] = (char) (i12 & 127);
        return i14;
    }

    public static int b(char[] cArr, int i10, int i11) {
        int i12 = f1688c[i10];
        if (i10 > 9) {
            if (i10 > 99) {
                cArr[i11] = (char) (i12 >> 16);
                i11++;
            }
            cArr[i11] = (char) ((i12 >> 8) & 127);
            i11++;
        }
        int i13 = i11 + 1;
        cArr[i11] = (char) (i12 & 127);
        return i13;
    }

    public static int c(char[] cArr, int i10, int i11) {
        int i12 = i10 / 1000;
        int i13 = i10 - (i12 * 1000);
        int i14 = i12 / 1000;
        int[] iArr = f1688c;
        int i15 = iArr[i14];
        cArr[i11] = (char) (i15 >> 16);
        cArr[i11 + 1] = (char) ((i15 >> 8) & 127);
        cArr[i11 + 2] = (char) (i15 & 127);
        int i16 = iArr[i12 - (i14 * 1000)];
        cArr[i11 + 3] = (char) (i16 >> 16);
        cArr[i11 + 4] = (char) ((i16 >> 8) & 127);
        cArr[i11 + 5] = (char) (i16 & 127);
        int i17 = iArr[i13];
        cArr[i11 + 6] = (char) (i17 >> 16);
        int i18 = i11 + 8;
        cArr[i11 + 7] = (char) ((i17 >> 8) & 127);
        int i19 = i11 + 9;
        cArr[i18] = (char) (i17 & 127);
        return i19;
    }

    public static int d(char[] cArr, int i10, int i11) {
        int i12;
        if (i10 < 0) {
            if (i10 == Integer.MIN_VALUE) {
                String str = f1687a;
                int length = str.length();
                str.getChars(0, length, cArr, i11);
                return length + i11;
            }
            cArr[i11] = NameUtil.HYPHEN;
            i10 = -i10;
            i11++;
        }
        if (i10 < 1000000) {
            if (i10 >= 1000) {
                int i13 = i10 / 1000;
                return a(cArr, i10 - (i13 * 1000), b(cArr, i13, i11));
            }
            if (i10 >= 10) {
                return b(cArr, i10, i11);
            }
            cArr[i11] = (char) (i10 + 48);
            return i11 + 1;
        }
        if (i10 < 1000000000) {
            int i14 = i10 / 1000;
            int i15 = i14 / 1000;
            return a(cArr, i10 - (i14 * 1000), a(cArr, i14 - (i15 * 1000), b(cArr, i15, i11)));
        }
        int i16 = i10 - 1000000000;
        if (i16 >= 1000000000) {
            i16 = i10 - 2000000000;
            i12 = i11 + 1;
            cArr[i11] = '2';
        } else {
            i12 = i11 + 1;
            cArr[i11] = '1';
        }
        return c(cArr, i16, i12);
    }

    public static int e(long j10, char[] cArr, int i10) {
        int iC;
        if (j10 < 0) {
            if (j10 > -2147483648L) {
                return d(cArr, (int) j10, i10);
            }
            if (j10 == Long.MIN_VALUE) {
                String str = b;
                int length = str.length();
                str.getChars(0, length, cArr, i10);
                return length + i10;
            }
            cArr[i10] = NameUtil.HYPHEN;
            j10 = -j10;
            i10++;
        } else if (j10 <= 2147483647L) {
            return d(cArr, (int) j10, i10);
        }
        long j11 = j10 / 1000000000;
        long j12 = j10 - (j11 * 1000000000);
        if (j11 < 1000000000) {
            int i11 = (int) j11;
            int[] iArr = f1688c;
            if (i11 >= 1000000) {
                int i12 = i11 / 1000;
                int i13 = i11 - (i12 * 1000);
                int i14 = i12 / 1000;
                int iB = b(cArr, i14, i10);
                int i15 = iArr[i12 - (i14 * 1000)];
                cArr[iB] = (char) (i15 >> 16);
                cArr[iB + 1] = (char) ((i15 >> 8) & 127);
                cArr[iB + 2] = (char) (i15 & 127);
                int i16 = iArr[i13];
                cArr[iB + 3] = (char) (i16 >> 16);
                int i17 = iB + 5;
                cArr[iB + 4] = (char) ((i16 >> 8) & 127);
                iC = iB + 6;
                cArr[i17] = (char) (i16 & 127);
            } else if (i11 < 1000) {
                iC = b(cArr, i11, i10);
            } else {
                int i18 = i11 / 1000;
                int i19 = i11 - (i18 * 1000);
                int i20 = iArr[i18];
                if (i18 > 9) {
                    if (i18 > 99) {
                        cArr[i10] = (char) (i20 >> 16);
                        i10++;
                    }
                    cArr[i10] = (char) ((i20 >> 8) & 127);
                    i10++;
                }
                cArr[i10] = (char) (i20 & 127);
                int i21 = iArr[i19];
                cArr[i10 + 1] = (char) (i21 >> 16);
                int i22 = i10 + 3;
                cArr[i10 + 2] = (char) ((i21 >> 8) & 127);
                iC = i10 + 4;
                cArr[i22] = (char) (i21 & 127);
            }
        } else {
            long j13 = j11 / 1000000000;
            int iB2 = b(cArr, (int) j13, i10);
            iC = c(cArr, (int) (j11 - (1000000000 * j13)), iB2);
        }
        return c(cArr, (int) j12, iC);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String f(double d10, boolean z4) {
        char c6;
        if (!z4) {
            return Double.toString(d10);
        }
        E6.b bVar = E6.b.f2201c.get();
        bVar.getClass();
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d10);
        long j10 = IEEEDouble.FRAC_MASK & jDoubleToRawLongBits;
        int i10 = ((int) (jDoubleToRawLongBits >>> 52)) & IEEEDouble.BIASED_EXPONENT_SPECIAL_VALUE;
        if (i10 < 2047) {
            bVar.b = -1;
            if (jDoubleToRawLongBits < 0) {
                bVar.a(45);
            }
            if (i10 != 0) {
                int i11 = 1075 - i10;
                long j11 = j10 | IEEEDouble.FRAC_ASSUMED_HIGH_BIT;
                if ((i11 > 0) & (i11 < 53)) {
                    long j12 = j11 >> i11;
                    if ((j12 << i11) == j11) {
                        bVar.f(0, j12);
                    } else {
                        bVar.g(-i11, 0, j11);
                    }
                }
            } else if (j10 == 0) {
                c6 = jDoubleToRawLongBits == 0 ? (char) 1 : (char) 2;
            } else if (j10 < 3) {
                bVar.g(-1074, -1, j10 * 10);
            } else {
                bVar.g(-1074, 0, j10);
            }
            c6 = 0;
        } else {
            c6 = j10 != 0 ? (char) 5 : jDoubleToRawLongBits > 0 ? (char) 3 : (char) 4;
        }
        if (c6 != 0) {
            return c6 != 1 ? c6 != 2 ? c6 != 3 ? c6 != 4 ? "NaN" : "-Infinity" : "Infinity" : "-0.0" : IdManager.DEFAULT_VERSION_NAME;
        }
        return new String(bVar.f2202a, 0, 0, bVar.b + 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String g(float f10, boolean z4) {
        char c6;
        if (!z4) {
            return Float.toString(f10);
        }
        E6.d dVar = E6.d.f2204c.get();
        dVar.getClass();
        int iFloatToRawIntBits = Float.floatToRawIntBits(f10);
        int i10 = 8388607 & iFloatToRawIntBits;
        int i11 = (iFloatToRawIntBits >>> 23) & 255;
        if (i11 < 255) {
            dVar.b = -1;
            if (iFloatToRawIntBits < 0) {
                dVar.a(45);
            }
            if (i11 != 0) {
                int i12 = 150 - i11;
                int i13 = i10 | 8388608;
                if ((i12 > 0) & (i12 < 24)) {
                    int i14 = i13 >> i12;
                    if ((i14 << i12) == i13) {
                        dVar.f(i14, 0);
                    } else {
                        dVar.g(-i12, i13, 0);
                    }
                }
            } else if (i10 == 0) {
                c6 = iFloatToRawIntBits == 0 ? (char) 1 : (char) 2;
            } else if (i10 < 8) {
                dVar.g(-149, i10 * 10, -1);
            } else {
                dVar.g(-149, i10, 0);
            }
            c6 = 0;
        } else {
            c6 = i10 != 0 ? (char) 5 : iFloatToRawIntBits > 0 ? (char) 3 : (char) 4;
        }
        if (c6 != 0) {
            return c6 != 1 ? c6 != 2 ? c6 != 3 ? c6 != 4 ? "NaN" : "-Infinity" : "Infinity" : "-0.0" : IdManager.DEFAULT_VERSION_NAME;
        }
        return new String(dVar.f2205a, 0, 0, dVar.b + 1);
    }
}
