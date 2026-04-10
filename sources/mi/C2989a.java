package mi;

import A.B2;
import A.C0589l2;
import A.C0644w3;
import A.M;
import A.O;
import A.X;
import Ih.l;
import android.content.Context;
import com.google.common.base.Ascii;
import com.xiaomi.onetrack.util.ae;
import java.io.Serializable;
import java.util.Locale;
import java.util.TimeZone;
import li.C2928a;
import miuix.preference.flexible.RadioButtonPreferenceTemplate;
import ni.C3064a;
import org.apache.poi.hslf.record.RecordTypes;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: renamed from: mi.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2989a implements Serializable, Cloneable, Comparable<C2989a> {
    public static final byte[] e = {31, Ascii.FS, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f24170f = {0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334, 365};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f24171g = {"ERA", "YEAR", "CHINESE_YEAR", "CHINESE_YEAR_SYMBOL_ANIMAL", "CHINESE_ERA_YEAR", "MONTH", "CHINESE_MONTH", "CHINESE_ERA_MONTH", "CHINESE_MONTH_IS_LEAP", "DAY_OF_MONTH", "DAY_OF_CHINESE_MONTH", "CHINESE_ERA_DAY", "DAY_OF_YEAR", "DAY_OF_CHINESE_YEAR", "DAY_OF_WEEK", "SOLAR_TERM", "DETAIL_AM_PM", "AM_PM", "HOUR", "CHINESE_ERA_HOUR", "MINUTE", "SECOND", "MILLISECOND", "ZONE_OFFSET", "DST_OFFSET"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f24172h = {3, -1, -1, 12, 14, 26, 0, 18, 19, -1, 18, 5, 5, 7, -1, -1, -1, -1, 22, -1, -1, -1, 26, -1, 4, 25, -1, -1, -1, -1, -1, -1, 16, -1, 14, 9, 7, -1, -1, 18, -1, -1, 18, -1, 20, -1, -1, -1, -1, -1, 21, 15, -1, -1, 26, -1, 1, 25};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f24173i = {0, 384, 738, 1093, 1476, 1830, 2185, 2569, 2923, 3278, 3662, 4016, 4400, 4754, 5108, 5492, 5846, 6201, 6585, 6940, 7324, 7678, 8032, 8416, 8770, 9124, 9509, 9863, 10218, 10602, 10956, 11339, 11693, 12048, 12432, 12787, 13141, 13525, 13879, 14263, 14617, 14971, 15355, 15710, 16064, 16449, 16803, 17157, 17541, 17895, 18279, 18633, 18988, 19372, 19726, 20081, 20465, 20819, 21202, 21557, 21911, 22295, 22650, 23004, 23388, 23743, 24096, 24480, 24835, 25219, 25573, 25928, 26312, 26666, 27020, 27404, 27758, 28142, 28496, 28851, 29235, 29590, 29944, 30328, 30682, 31066, 31420, 31774, 32158, 32513, 32868, 33252, 33606, 33960, 34343, 34698, 35082, 35436, 35791, 36175, 36529, 36883, 37267, 37621, 37976, 38360, 38714, 39099, 39453, 39807, 40191, 40545, 40899, 41283, 41638, 42022, 42376, 42731, 43115, 43469, 43823, 44207, 44561, 44916, 45300, 45654, 46038, 46392, 46746, 47130, 47485, 47839, 48223, 48578, 48962, 49316, 49670, 50054, 50408, 50762, 51146, 51501, 51856, 52240, 52594, 52978, 53332, 53686, 54070, 54424, 54779, 55163, 55518, 55902, 56256, 56610, 56993, 57348, 57702, 58086, 58441, 58795, 59179, 59533, 59917, 60271, 60626, 61010, 61364, RecordTypes.EscherBlip_END, 62103, 62457, 62841, 63195, 63549, 63933, 64288, 64642, 65026, 65381, 65735, 66119, 66473, 66857, 67211, 67566, 67950, 68304, 68659, 69042, 69396, 69780, 70134, 70489, 70873, 71228, 71582, 71966, 72320, 72674, 73058, 73412};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f24174j = {19416, 19168, 42352, 21717, 53856, 55632, 21844, 22191, 39632, 21970, 19168, 42422, 42192, 53840, 53909, 46415, 54944, 44450, 38320, 18807, 18815, 42160, 46261, 27216, 27968, 43860, 11119, 38256, 21234, 18800, 25958, 54432, 59984, 27285, 23263, 11104, 34531, 37615, 51415, 51551, 54432, 55462, 46431, 22176, 42420, 9695, 37584, 53938, 43344, 46423, 27808, 46416, 21333, 19887, 42416, 17779, 21183, 43432, 59728, 27296, 44710, 43856, 19296, 43748, 42352, 21088, 62051, 55632, 23383, 22176, 38608, 19925, 19152, 42192, 54484, 53840, 54616, 46400, 46752, 38310, 38335, 18864, 43380, 42160, 45690, 27216, 27968, 44870, 43872, 38256, 19189, 18800, 25776, 29859, 59984, 27480, 23232, 43872, 38613, 37600, 51552, 55636, 54432, 55888, 30034, 22176, 43959, 9680, 37584, 51893, 43344, 46240, 47780, 44368, 21977, 19360, 42416, 20854, 21183, 43312, 31060, 27296, 44368, 23378, 19296, 42726, 42208, 53856, RadioButtonPreferenceTemplate.LEVEL_LARGE_RADIO_BUTTON_SUMMARY_ONLY, 54576, 23200, 30371, 38608, 19195, 19152, 42192, 53430, 53855, 54560, 56645, 46496, 22224, 21938, 18864, 42359, 42160, 43600, 45653, 27951, 44448, 19299, 37759, 18936, 18800, 25776, 26790, 59999, 27424, 42692, 43759, 37600, 53987, 51552, 54615, 54432, 55888, 23893, 22176, 42704, 21972, 21200, 43448, 43344, 46240, 46758, 44368, 21920, 43940, 42416, 21168, 45683, 26928, 29495, 27296, 44368, 19285, 19311, 42352, 21732, 53856, 59752, 54560, 55968, 27302, 22239, 19168, 43476, 42192, 53584, 62034, 54560};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f24175k = {4, 19, 3, 18, 4, 19, 4, 19, 4, 20, 4, 20, 6, 22, 6, 22, 6, 22, 7, 22, 6, 21, 6, 21};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final byte[] f24176l = "0123415341536789:;<9:=<>:=1>?012@015@015@015AB78CDE8CD=1FD01GH01GH01IH01IJ0KLMN;LMBEOPDQRST0RUH0RVH0RWH0RWM0XYMNZ[MB\\]PT^_ST`_WH`_WH`_WM`_WM`aYMbc[Mde]Sfe]gfh_gih_Wih_WjhaWjka[jkl[jmn]ope]qph_qrh_sth_W".getBytes();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final byte[] f24177m = "211122112122112121222211221122122222212222222221222122222232222222222222222233223232223232222222322222112122112121222211222122222222222222222222322222112122112121222111211122122222212221222221221122122222222222222222222223222232222232222222222222112122112121122111211122122122212221222221221122122222222222222221211122112122212221222211222122222232222232222222222222112122112121111111222222112121112121111111222222111121112121111111211122112122112121122111222212111121111121111111111122112122112121122111211122112122212221222221222211111121111121111111222111111121111111111111111122112121112121111111222111111111111111111111111122111121112121111111221122122222212221222221222111011111111111111111111122111121111121111111211122112122112121122211221111011111101111111111111112111121111121111111211122112122112221222211221111011111101111111110111111111121111111111111111122112121112121122111111011111121111111111111111011111111112111111111111011111111111111111111221111011111101110111110111011011111111111111111221111011011101110111110111011011111101111111111211111001011101110111110110011011111101111111111211111001011001010111110110011011111101111111110211111001011001010111100110011011011101110111110211111001011001010011100110011001011101110111110211111001010001010011000100011001011001010111110111111001010001010011000111111111111111111111111100011001011001010111100111111001010001010000000111111000010000010000000100011001011001010011100110011001011001110111110100011001010001010011000110011001011001010111110111100000010000000000000000011001010001010011000111100000000000000000000000011001010001010000000111000000000000000000000000011001010000010000000".getBytes();
    public TimeZone b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f24179c = new int[25];
    public final transient int d = 13;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f24178a = System.currentTimeMillis();

    public C2989a() {
        TimeZone timeZone = TimeZone.getDefault();
        TimeZone timeZone2 = this.b;
        if (timeZone2 == null || !timeZone2.getID().equals(timeZone.getID())) {
            this.b = timeZone;
            k();
        }
    }

    public static int A(int i10) {
        int i11 = f24174j[i10 - 1900] & 15;
        if (i11 == 15) {
            return -1;
        }
        return i11 - 1;
    }

    public static int B(int i10) {
        if (A(i10) >= 0) {
            return (f24174j[i10 + (-1899)] & 15) == 15 ? 30 : 29;
        }
        return 0;
    }

    public static int C(long j10, int i10) {
        int i11 = (int) (j10 % ((long) i10));
        return (j10 >= 0 || i11 >= 0) ? i11 : i11 + i10;
    }

    public static int K(int i10, int i11) {
        if (i10 > 2100) {
            return 0;
        }
        int i12 = i11 * 2;
        int i13 = ((f24176l[i10 - 1900] - 48) * 24) + i12;
        int i14 = i13 + 1;
        int i15 = f24177m[i13] - 48;
        int[] iArr = f24175k;
        return ((i15 + iArr[i12]) << 8) + (r1[i14] - 48) + iArr[i12 + 1];
    }

    public static void e(StringBuilder sb2, int i10, int i11) {
        sb2.append(C3064a.a(i10, i11));
    }

    public static int r(int i10, int i11) {
        return (f24174j[i10 + (-1900)] & (65536 >> (i11 + 1))) != 0 ? 30 : 29;
    }

    public static int s(int i10) {
        int[] iArr = f24173i;
        return iArr[i10 - 1899] - iArr[i10 - 1900];
    }

    public static int t(int i10, boolean z4) {
        byte[] bArr = e;
        return (z4 && i10 == 1) ? bArr[i10] + 1 : bArr[i10];
    }

    public final void D() {
        int[] iArr;
        int i10;
        int iB;
        long jR = ((long) f24173i[this.f24179c[2] - 1900]) - 25537;
        int i11 = 0;
        while (true) {
            iArr = this.f24179c;
            i10 = iArr[6];
            if (i11 >= i10) {
                break;
            }
            jR += (long) r(iArr[2], i11);
            i11++;
        }
        if (iArr[8] != 1) {
            int iA = A(iArr[2]);
            if (iA >= 0) {
                int[] iArr2 = this.f24179c;
                if (iA < iArr2[6]) {
                    iB = B(iArr2[2]);
                }
            }
            n(jR + ((long) (this.f24179c[10] - 1)), 0L);
            E();
        }
        iB = r(iArr[2], i10);
        jR += (long) iB;
        n(jR + ((long) (this.f24179c[10] - 1)), 0L);
        E();
    }

    public final void E() {
        int[] iArr = this.f24179c;
        int i10 = iArr[1];
        int i11 = iArr[5];
        int i12 = iArr[9];
        long jQ = q(i10);
        boolean z4 = z(i10);
        int[] iArr2 = f24170f;
        long j10 = jQ + ((long) ((((!z4 || i11 <= 1) ? iArr2[i11] : iArr2[i11] + 1) + i12) - 1));
        this.f24179c[14] = C(j10 - 3, 7) + 1;
        int[] iArr3 = this.f24179c;
        long j11 = (j10 * DateUtil.DAY_MILLISECONDS) + ((long) ((iArr3[21] * 1000) + (iArr3[20] * 60000) + (iArr3[18] * ae.d) + iArr3[22]));
        this.f24178a = j11;
        long offset = this.b.getOffset(j11);
        long j12 = this.f24178a;
        if (i10 <= 0) {
            offset = 0;
        }
        this.f24178a = j12 - offset;
        k();
    }

    public final boolean F() {
        long j10 = this.f24178a;
        int[] iArr = this.f24179c;
        int i10 = iArr[23];
        int i11 = iArr[24];
        return j10 < ((-2206396800000L) - ((long) i10)) - ((long) i11) || j10 >= (4136400000000L - ((long) i10)) - ((long) i11);
    }

    public final void G(int i10, int i11) {
        if (i10 != 6) {
            if (i11 >= y(i10) || i11 <= x(i10)) {
                try {
                    a(i10, i11 - this.f24179c[i10]);
                    return;
                } catch (IllegalArgumentException unused) {
                    throw new IllegalArgumentException("unsupported set field:" + f24171g[i10]);
                }
            }
            StringBuilder sb2 = new StringBuilder("value is out of date range [");
            sb2.append(y(i10));
            sb2.append("-");
            sb2.append(x(i10));
            throw new IllegalArgumentException(M.g(sb2, "]: ", i11));
        }
        if (i11 < 0) {
            i11 = -i11;
            if (i11 != A(this.f24179c[2])) {
                throw new IllegalArgumentException(O.c(new StringBuilder("year "), this.f24179c[2], i11, " has no such leap month:"));
            }
            this.f24179c[8] = 1;
        } else {
            if (i11 < y(i10) && i11 > x(i10)) {
                StringBuilder sb3 = new StringBuilder("value is out of date range [");
                sb3.append(y(i10));
                sb3.append("-");
                sb3.append(x(i10));
                throw new IllegalArgumentException(M.g(sb3, "]: ", i11));
            }
            this.f24179c[8] = 0;
        }
        int[] iArr = this.f24179c;
        iArr[6] = i11;
        int iB = iArr[8] == 1 ? B(iArr[2]) : r(iArr[2], i11);
        int[] iArr2 = this.f24179c;
        if (iArr2[10] > iB) {
            iArr2[10] = iB;
        }
        D();
    }

    public final void H(int i10, int i11, int i12) {
        if (i11 < 0 || i11 > 11) {
            throw new IllegalArgumentException(B2.e(i10, i11, "Year ", " has no month "));
        }
        if (i12 <= 0 || i12 > t(i11, z(i10))) {
            StringBuilder sbB = C0589l2.b(i10, i11, "Year ", " month ", " has no day ");
            sbB.append(i12);
            throw new IllegalArgumentException(sbB.toString());
        }
        int[] iArr = this.f24179c;
        iArr[1] = i10;
        iArr[5] = i11;
        iArr[9] = i12;
        iArr[18] = 12;
        iArr[20] = 0;
        iArr[21] = 0;
        iArr[22] = 0;
        E();
    }

    public final void I(int i10, int i11) {
        if (i10 < 1900 || i10 > 2100) {
            throw new IllegalArgumentException(C0644w3.i("Date out of range [1900 - 2100] expected, but year is ", i10));
        }
        if (i11 <= 0 || i11 > r(i10, 0)) {
            throw new IllegalArgumentException(B2.e(i10, i11, "Year ", " month 0 has no day "));
        }
        int[] iArr = this.f24179c;
        iArr[2] = i10;
        iArr[6] = 0;
        iArr[10] = i11;
        iArr[8] = 0;
        iArr[18] = 12;
        iArr[20] = 0;
        iArr[21] = 0;
        iArr[22] = 0;
        D();
    }

    public final void J(long j10, boolean z4) {
        if (!z4) {
            this.f24178a = j10;
            k();
            return;
        }
        this.f24178a = j10;
        long jO = o();
        if (jO > 47550) {
            I(2100, 30);
            jO = 47550;
        }
        if (jO < -25537) {
            I(1900, 1);
            jO = -25537;
        }
        if (F()) {
            return;
        }
        l(jO);
        p();
        m(jO);
    }

    public final void a(int i10, int i11) {
        if (i10 < 0 || i10 >= 25) {
            throw new IllegalArgumentException(C0644w3.i("Field out of range [0-25]: ", i10));
        }
        if (i10 == 0) {
            if (i11 != 0) {
                int[] iArr = this.f24179c;
                int i12 = iArr[0];
                if (i12 == (i11 + i12) % 2 || i12 != 0) {
                    return;
                }
                iArr[1] = (-1) - iArr[1];
                E();
                return;
            }
            return;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                int[] iArr2 = this.f24179c;
                if (iArr2[0] == 0) {
                    iArr2[1] = (-1) - iArr2[1];
                }
                int i13 = iArr2[1] + i11;
                iArr2[1] = i13;
                int iT = t(this.f24179c[5], z(i13));
                int[] iArr3 = this.f24179c;
                if (iArr3[9] > iT) {
                    iArr3[9] = iT;
                }
                E();
                return;
            }
            return;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                int i14 = i11 + this.f24179c[2];
                if (F() || i14 < 1900 || i14 > 2100) {
                    throw new IllegalArgumentException("out of range of Chinese Lunar Year");
                }
                int[] iArr4 = this.f24179c;
                iArr4[2] = i14;
                if (iArr4[8] == 1 && iArr4[6] == A(i14)) {
                    this.f24179c[8] = 0;
                }
                int[] iArr5 = this.f24179c;
                int iB = iArr5[8] == 1 ? B(iArr5[2]) : r(iArr5[2], iArr5[6]);
                int[] iArr6 = this.f24179c;
                if (iArr6[10] > iB) {
                    iArr6[10] = iB;
                }
                D();
                return;
            }
            return;
        }
        if (i10 == 5) {
            if (i11 != 0) {
                int[] iArr7 = this.f24179c;
                int i15 = i11 + iArr7[5];
                int i16 = i15 / 12;
                int i17 = i15 % 12;
                if (i17 < 0) {
                    i17 += 12;
                    i16--;
                }
                iArr7[5] = i17;
                if (i16 != 0) {
                    a(1, i16);
                    return;
                }
                if (iArr7[0] == 0) {
                    iArr7[1] = (-1) - iArr7[1];
                }
                int iT2 = t(this.f24179c[5], z(iArr7[1]));
                int[] iArr8 = this.f24179c;
                if (iArr8[9] > iT2) {
                    iArr8[9] = iT2;
                }
                E();
                return;
            }
            return;
        }
        if (i10 == 6) {
            if (i11 != 0) {
                if (F()) {
                    throw new IllegalArgumentException("out of range of Chinese Lunar Year");
                }
                int iA = A(this.f24179c[2]);
                while (i11 > 0) {
                    int[] iArr9 = this.f24179c;
                    int i18 = iArr9[6];
                    if (i18 == iA && iArr9[8] == 0) {
                        iArr9[8] = 1;
                    } else {
                        int i19 = i18 + 1;
                        iArr9[6] = i19;
                        iArr9[8] = 0;
                        if (i19 > 11) {
                            iArr9[6] = 0;
                            int i20 = iArr9[2] + 1;
                            iArr9[2] = i20;
                            if (i20 > 2100) {
                                throw new IllegalArgumentException("out of range of Chinese Lunar Year");
                            }
                            iA = A(i20);
                        } else {
                            continue;
                        }
                    }
                    i11--;
                }
                while (i11 < 0) {
                    int[] iArr10 = this.f24179c;
                    int i21 = iArr10[6];
                    if (i21 == iA && iArr10[8] == 1) {
                        iArr10[8] = 0;
                    } else {
                        int i22 = i21 - 1;
                        iArr10[6] = i22;
                        if (i22 < 0) {
                            iArr10[6] = 11;
                            iArr10[6] = 10;
                            if (iArr10[2] < 1900) {
                                throw new IllegalArgumentException("out of range of Chinese Lunar Year");
                            }
                            iA = A(iArr10[1]);
                        }
                        int[] iArr11 = this.f24179c;
                        if (iArr11[6] == iA) {
                            iArr11[8] = 1;
                        }
                    }
                    i11++;
                }
                int[] iArr12 = this.f24179c;
                int iB2 = iArr12[8] == 1 ? B(iArr12[2]) : r(iArr12[2], iArr12[6]);
                int[] iArr13 = this.f24179c;
                if (iArr13[10] > iB2) {
                    iArr13[10] = iB2;
                }
                D();
                return;
            }
            return;
        }
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13) {
            if (i11 != 0) {
                long j10 = this.f24178a;
                long j11 = (((long) i11) * DateUtil.DAY_MILLISECONDS) + j10;
                if ((i11 > 0) != (j11 > j10)) {
                    throw new IllegalArgumentException("out of range");
                }
                this.f24178a = j11;
                k();
                return;
            }
            return;
        }
        if (i10 == 18) {
            if (i11 != 0) {
                long j12 = this.f24178a;
                long j13 = (((long) i11) * 3600000) + j12;
                if ((i11 > 0) != (j13 > j12)) {
                    throw new IllegalArgumentException("out of range");
                }
                this.f24178a = j13;
                k();
                return;
            }
            return;
        }
        switch (i10) {
            case 20:
                if (i11 != 0) {
                    long j14 = this.f24178a;
                    long j15 = (((long) i11) * 60000) + j14;
                    if ((i11 > 0) != (j15 > j14)) {
                        throw new IllegalArgumentException("out of range");
                    }
                    this.f24178a = j15;
                    k();
                    return;
                }
                return;
            case 21:
                if (i11 != 0) {
                    long j16 = this.f24178a;
                    long j17 = (((long) i11) * 1000) + j16;
                    if ((i11 > 0) != (j17 > j16)) {
                        throw new IllegalArgumentException("out of range");
                    }
                    this.f24178a = j17;
                    k();
                    return;
                }
                return;
            case 22:
                if (i11 != 0) {
                    long j18 = this.f24178a;
                    long j19 = ((long) i11) + j18;
                    if ((i11 > 0) != (j19 > j18)) {
                        throw new IllegalArgumentException("out of range");
                    }
                    this.f24178a = j19;
                    k();
                    return;
                }
                return;
            default:
                throw new IllegalArgumentException("unsupported set field:" + f24171g[i10]);
        }
    }

    public final void b(StringBuilder sb2, boolean z4, boolean z7) {
        char c6;
        int iW = w(24) + w(23);
        if (iW < 0) {
            iW = -iW;
            c6 = NameUtil.HYPHEN;
        } else {
            c6 = '+';
        }
        if (z4) {
            sb2.append("GMT");
        }
        sb2.append(c6);
        e(sb2, 2, iW / ae.d);
        if (z7) {
            sb2.append(NameUtil.COLON);
        }
        e(sb2, 2, (iW % ae.d) / 60000);
    }

    public final Object clone() {
        try {
            C2989a c2989a = (C2989a) super.clone();
            c2989a.f24179c = (int[]) this.f24179c.clone();
            c2989a.b = (TimeZone) this.b.clone();
            return c2989a;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(C2989a c2989a) {
        long j10 = this.f24178a;
        long j11 = c2989a.f24178a;
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof C2989a) && this.f24178a == ((C2989a) obj).f24178a);
    }

    public final int hashCode() {
        long j10 = this.f24178a;
        return (int) (j10 ^ (j10 >>> 32));
    }

    public final void k() {
        long jO = o();
        if (F()) {
            return;
        }
        l(jO);
        p();
        m(jO);
    }

    public final void l(long j10) {
        int i10 = (int) (j10 - (-25537));
        int i11 = this.f24179c[1];
        int i12 = i11 < 2100 ? i11 + 1 : 2100;
        int iS = i10 - f24173i[i12 - 1900];
        if (iS < 0) {
            i12--;
            iS += s(i12);
        }
        if (iS < 0) {
            i12--;
            iS += s(i12);
        }
        int[] iArr = this.f24179c;
        iArr[2] = i12;
        iArr[13] = iS + 1;
        int iA = A(i12);
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int iR = 0;
        while (i14 < 12 && iS > 0) {
            if (iA >= 0 && i14 == iA + 1 && i15 == 0) {
                i14--;
                iR = B(i12);
                i15 = 1;
            } else {
                iR = r(i12, i14);
            }
            if (i15 != 0 && i14 == iA + 1) {
                i15 = 0;
            }
            iS -= iR;
            i14++;
        }
        if (iS != 0 || iA <= 0 || i14 != iA + 1) {
            i13 = i15;
        } else if (i15 == 0) {
            i14--;
            i13 = 1;
        }
        if (iS < 0) {
            iS += iR;
            i14--;
        }
        int[] iArr2 = this.f24179c;
        iArr2[8] = i13;
        iArr2[6] = i14;
        iArr2[10] = iS + 1;
    }

    public final void m(long j10) {
        int[] iArr = this.f24179c;
        int i10 = iArr[2];
        iArr[3] = C(i10 - 1888, 12);
        this.f24179c[4] = C(i10 - 1864, 60);
        int[] iArr2 = this.f24179c;
        int iK = K(iArr2[1], iArr2[5]) >> 8;
        int[] iArr3 = this.f24179c;
        int i11 = ((iArr3[1] - 1900) * 12) + iArr3[5];
        if (iArr3[9] >= iK) {
            i11++;
        }
        iArr3[7] = C(i11 + 12, 60);
        int i12 = (int) (j10 - (-25537));
        this.f24179c[11] = C(i12 + 40, 60);
        this.f24179c[19] = C((((r8[18] + 1) % 24) / 2) + (i12 * 12), 60);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0019 -> B:5:0x000e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(long j10, long j11) {
        long jU;
        int i10;
        int i11 = 1970;
        if (j11 < -12219292800000L) {
            long jQ = this.d;
            jU = j10 - jQ;
            i10 = (int) (jU / 365);
            if (i10 != 0) {
                i11 += i10;
                jQ = q(i11);
                jU = j10 - jQ;
                i10 = (int) (jU / 365);
                if (i10 != 0) {
                    if (jU < 0) {
                        i11--;
                        jU += (long) u(i11);
                    }
                    int[] iArr = this.f24179c;
                    iArr[1] = i11;
                    int i12 = (int) jU;
                    int i13 = i12 + 1;
                    iArr[12] = i13;
                    if (i11 == 1582 && -12219292800000L <= j11) {
                        i13 = i12 + 11;
                    }
                    int i14 = i13 / 32;
                    boolean z4 = z(i11);
                    int[] iArr2 = f24170f;
                    int iT = i13 - ((!z4 || i14 <= 1) ? iArr2[i14] : iArr2[i14] + 1);
                    if (iT > t(i14, z4)) {
                        iT -= t(i14, z4);
                        i14++;
                    }
                    int[] iArr3 = this.f24179c;
                    iArr3[5] = i14;
                    iArr3[9] = iT;
                    iArr3[14] = C(j10 - 3, 7) + 1;
                }
            }
        } else {
            jU = j10;
            i10 = (int) (jU / 365);
            if (i10 != 0) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final long o() {
        long j10;
        this.f24179c[23] = this.b.getRawOffset();
        long j11 = this.f24178a;
        long j12 = j11 / DateUtil.DAY_MILLISECONDS;
        int i10 = (int) (j11 % DateUtil.DAY_MILLISECONDS);
        if (i10 < 0) {
            i10 += ae.b;
            j12--;
        }
        int i11 = i10 + this.f24179c[23];
        while (i11 < 0) {
            i11 += ae.b;
            j12--;
        }
        while (i11 >= 86400000) {
            i11 -= ae.b;
            j12++;
        }
        int i12 = this.f24179c[23];
        long j13 = this.f24178a;
        long j14 = ((long) i12) + j13;
        if (j13 > 0 && j14 < 0 && i12 > 0) {
            j14 = Long.MAX_VALUE;
        } else if (j13 < 0 && j14 > 0 && i12 < 0) {
            j14 = Long.MIN_VALUE;
        }
        n(j12, j14);
        int[] iArr = this.f24179c;
        int i13 = iArr[1];
        int offset = i13 <= 0 ? 0 : this.b.getOffset(1, i13, iArr[5], iArr[9], iArr[14], i11);
        int[] iArr2 = this.f24179c;
        int i14 = iArr2[1] > 0 ? offset - iArr2[23] : 0;
        iArr2[24] = i14;
        if (i14 != 0) {
            i11 += i14;
            if (i11 < 0) {
                i11 += ae.b;
                j10 = j12 - 1;
            } else if (i11 >= 86400000) {
                i11 -= ae.b;
                j10 = 1 + j12;
            } else {
                j10 = j12;
            }
            if (j12 != j10) {
                int i15 = i14 - iArr2[23];
                long j15 = this.f24178a;
                long j16 = ((long) i15) + j15;
                if (j15 > 0 && j16 < 0 && i15 > 0) {
                    j16 = Long.MAX_VALUE;
                } else if (j15 < 0 && j16 > 0 && i15 < 0) {
                    j16 = Long.MIN_VALUE;
                }
                n(j10, j16);
            }
            j12 = j10;
        }
        int[] iArr3 = this.f24179c;
        int i16 = iArr3[1];
        if (i16 <= 0) {
            iArr3[0] = 0;
            iArr3[1] = 1 - i16;
        } else {
            iArr3[0] = 1;
        }
        iArr3[22] = i11 % 1000;
        int i17 = i11 / 1000;
        iArr3[21] = i17 % 60;
        int i18 = i17 / 60;
        iArr3[20] = i18 % 60;
        int i19 = (i18 / 60) % 24;
        iArr3[18] = i19;
        iArr3[17] = i19 > 11 ? 1 : 0;
        switch (i19) {
            case 0:
                iArr3[16] = 0;
                return j12;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                iArr3[16] = 1;
                return j12;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                iArr3[16] = 2;
                return j12;
            case 12:
                iArr3[16] = 3;
                return j12;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                iArr3[16] = 4;
                return j12;
            case 18:
                iArr3[16] = 5;
                return j12;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                iArr3[16] = 6;
                return j12;
            default:
                return j12;
        }
    }

    public final void p() {
        int[] iArr = this.f24179c;
        int iK = K(iArr[1], iArr[5]);
        int[] iArr2 = this.f24179c;
        int i10 = iArr2[9];
        if (i10 == (iK >> 8)) {
            iArr2[15] = (iArr2[5] * 2) + 1;
        } else if (i10 == (iK & 255)) {
            iArr2[15] = (iArr2[5] * 2) + 2;
        } else {
            iArr2[15] = 0;
        }
    }

    public final long q(long j10) {
        long j11;
        int i10;
        int i11 = this.d;
        if (j10 < 1970) {
            if (j10 <= 1582) {
                return ((j10 - 1972) / 4) + ((j10 - 1970) * 365) + ((long) i11);
            }
            long j12 = j10 - 2000;
            return (j12 / 400) + ((((j10 - 1972) / 4) + ((j10 - 1970) * 365)) - (j12 / 100));
        }
        long j13 = ((j10 - 1969) / 4) + ((j10 - 1970) * 365);
        long j14 = 1582;
        if (j10 > j14) {
            return j13 - (((j10 - 1901) / 100) - ((j10 - 1601) / 400));
        }
        if (j10 == j14) {
            i10 = 10;
        } else {
            if (j10 != 1581) {
                j11 = i11;
                return j13 + j11;
            }
            i10 = 0;
        }
        j11 = i10;
        return j13 + j11;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        StringBuilder sb2 = (StringBuilder) l.b.a();
        X.m(C2989a.class, sb2, "[time");
        sb2.append(this.f24178a);
        sb2.append(",zone=");
        sb2.append(this.b.getID());
        for (int i10 = 0; i10 < 25; i10++) {
            sb2.append(',');
            sb2.append(f24171g[i10]);
            sb2.append('=');
            sb2.append(this.f24179c[i10]);
        }
        sb2.append(']');
        String string = sb2.toString();
        l.b.b(sb2);
        return string;
    }

    public final int u(int i10) {
        int i11 = z(i10) ? 366 : 365;
        return i10 == 1582 ? i11 - 10 : i11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:63:0x00a5. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(Context context, StringBuilder sb2, CharSequence charSequence) {
        int i10;
        b bVarA = b.a(context);
        int length = charSequence.length();
        int i11 = 0;
        boolean z4 = false;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (z4) {
                if (cCharAt == '\'') {
                    i10 = i11 + 1;
                    if (i10 >= length || charSequence.charAt(i10) != cCharAt) {
                        z4 = false;
                    } else {
                        sb2.append(cCharAt);
                        i11 = i10;
                    }
                } else {
                    sb2.append(cCharAt);
                }
            } else if (cCharAt == '\'') {
                i10 = i11 + 1;
                if (i10 >= length || charSequence.charAt(i10) != cCharAt) {
                    z4 = true;
                } else {
                    sb2.append(cCharAt);
                    i11 = i10;
                }
            } else if (cCharAt < 'A' || cCharAt > 'z') {
                sb2.append(cCharAt);
            } else {
                int[] iArr = f24172h;
                int i12 = cCharAt - 'A';
                if (iArr[i12] >= 0) {
                    int i13 = 1;
                    while (true) {
                        int i14 = i11 + 1;
                        if (i14 < length && charSequence.charAt(i14) == cCharAt) {
                            i13++;
                            i11 = i14;
                        }
                    }
                    int i15 = iArr[i12];
                    if (cCharAt == 'A') {
                        sb2.append(bVarA.f24180a.getStringArray(C2928a.chinese_symbol_animals)[this.f24179c[3]]);
                    } else if (cCharAt == 'S') {
                        e(sb2, i13, this.f24179c[i15]);
                        continue;
                    } else if (cCharAt != 'a') {
                        if (cCharAt == 'h') {
                            int i16 = this.f24179c[18] % 12;
                            if (i16 == 0) {
                                i16 = 12;
                            }
                            e(sb2, i13, i16);
                        } else if (cCharAt == 'k') {
                            e(sb2, i13, this.f24179c[18]);
                        } else if (cCharAt != 'm' && cCharAt != 'D') {
                            if (cCharAt == 'E') {
                                if (i13 == 4) {
                                    sb2.append(bVarA.f24180a.getStringArray(C2928a.week_days)[this.f24179c[14] - 1]);
                                    continue;
                                } else if (i13 == 5) {
                                    sb2.append(bVarA.f24180a.getStringArray(C2928a.week_days_shortest)[this.f24179c[14] - 1]);
                                } else {
                                    sb2.append(bVarA.f24180a.getStringArray(C2928a.week_days_short)[this.f24179c[14] - 1]);
                                }
                            } else if (cCharAt != 'Y') {
                                if (cCharAt != 'Z') {
                                    if (cCharAt != 's') {
                                        if (cCharAt == 't') {
                                            sb2.append(bVarA.f24180a.getStringArray(C2928a.solar_terms)[this.f24179c[15]]);
                                        } else if (cCharAt != 'y') {
                                            if (cCharAt != 'z') {
                                                switch (cCharAt) {
                                                    case 'G':
                                                        sb2.append(bVarA.f24180a.getStringArray(C2928a.eras)[this.f24179c[0]]);
                                                        break;
                                                    case 'H':
                                                        break;
                                                    case 'I':
                                                        if (i13 == 2) {
                                                            sb2.append(bVarA.f24180a.getStringArray(C2928a.heavenly_stems)[this.f24179c[19] % 10]);
                                                        }
                                                        sb2.append(bVarA.f24180a.getStringArray(C2928a.earthly_branches)[this.f24179c[19] % 12]);
                                                        break;
                                                    default:
                                                        switch (cCharAt) {
                                                            case 'K':
                                                                e(sb2, i13, this.f24179c[18] % 12);
                                                                break;
                                                            case 'L':
                                                            case 'M':
                                                                if (i13 < 3) {
                                                                    e(sb2, i13, this.f24179c[5] + 1);
                                                                } else if (i13 == 4) {
                                                                    sb2.append(bVarA.f24180a.getStringArray(C2928a.months)[this.f24179c[5]]);
                                                                } else if (i13 != 5) {
                                                                    sb2.append(bVarA.f24180a.getStringArray(C2928a.months_short)[this.f24179c[5]]);
                                                                } else {
                                                                    sb2.append(bVarA.f24180a.getStringArray(C2928a.months_shortest)[this.f24179c[5]]);
                                                                }
                                                                break;
                                                            case 'N':
                                                                if (i13 == 2) {
                                                                    sb2.append(bVarA.f24180a.getStringArray(C2928a.heavenly_stems)[this.f24179c[7] % 10]);
                                                                    sb2.append(bVarA.f24180a.getStringArray(C2928a.earthly_branches)[this.f24179c[7] % 12]);
                                                                } else {
                                                                    sb2.append(bVarA.f24180a.getStringArray(C2928a.chinese_leap_months)[this.f24179c[8]]);
                                                                    sb2.append(bVarA.f24180a.getStringArray(C2928a.chinese_months)[this.f24179c[6]]);
                                                                }
                                                                break;
                                                            default:
                                                                switch (cCharAt) {
                                                                    case 'e':
                                                                        if (i13 == 2) {
                                                                            sb2.append(bVarA.f24180a.getStringArray(C2928a.heavenly_stems)[this.f24179c[11] % 10]);
                                                                            sb2.append(bVarA.f24180a.getStringArray(C2928a.earthly_branches)[this.f24179c[11] % 12]);
                                                                        } else {
                                                                            sb2.append(bVarA.f24180a.getStringArray(C2928a.chinese_days)[this.f24179c[10] - 1]);
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                            } else {
                                                String displayName = this.b.getDisplayName(this.f24179c[24] != 0, i13 != 4 ? 0 : 1, Locale.getDefault());
                                                if (displayName != null) {
                                                    sb2.append(displayName);
                                                } else {
                                                    b(sb2, false, false);
                                                }
                                            }
                                        } else if (i13 == 2) {
                                            e(sb2, i13, this.f24179c[1] % 100);
                                        } else {
                                            e(sb2, i13, this.f24179c[1]);
                                        }
                                    }
                                    e(sb2, i13, this.f24179c[i15]);
                                    continue;
                                } else if (i13 == 4) {
                                    b(sb2, true, true);
                                } else if (i13 == 5) {
                                    b(sb2, false, true);
                                } else {
                                    b(sb2, false, false);
                                }
                            } else if (i13 != 2) {
                                String[] stringArray = bVarA.f24180a.getStringArray(C2928a.chinese_digits);
                                int i17 = this.f24179c[2];
                                int length2 = sb2.length();
                                while (i17 > 0) {
                                    int i18 = i17 % 10;
                                    i17 /= 10;
                                    sb2.insert(length2, stringArray[i18]);
                                }
                            } else {
                                sb2.append(bVarA.f24180a.getStringArray(C2928a.heavenly_stems)[this.f24179c[4] % 10]);
                                sb2.append(bVarA.f24180a.getStringArray(C2928a.earthly_branches)[this.f24179c[4] % 12]);
                            }
                        }
                    } else if (i13 != 2) {
                        sb2.append(bVarA.f24180a.getStringArray(C2928a.am_pms)[this.f24179c[17]]);
                    } else {
                        sb2.append(bVarA.f24180a.getStringArray(C2928a.detailed_am_pms)[this.f24179c[16]]);
                    }
                }
            }
            i11++;
        }
    }

    public final int w(int i10) {
        if (i10 < 0 || i10 >= 25) {
            throw new IllegalArgumentException(C0644w3.i("Field out of range [0-25]: ", i10));
        }
        return this.f24179c[i10];
    }

    public final int x(int i10) {
        if (i10 < 0 || i10 >= 25) {
            throw new IllegalArgumentException(C0644w3.i("Field out of range [0-25]: ", i10));
        }
        switch (i10) {
            case 0:
                return 1;
            case 1:
                return this.f24179c[0] == 1 ? 292278994 : 292269055;
            case 2:
                return 2100;
            case 3:
                return 11;
            case 4:
            case 7:
            case 11:
            case 19:
                return 59;
            case 5:
            case 6:
                return 11;
            case 8:
                return 1;
            case 9:
                return t(this.f24179c[5], z(this.f24179c[1]));
            case 10:
                if (F()) {
                    return 0;
                }
                int[] iArr = this.f24179c;
                return iArr[8] == 1 ? B(iArr[2]) : r(iArr[2], iArr[6]);
            case 12:
                return u(this.f24179c[1]);
            case 13:
                if (F()) {
                    return 0;
                }
                return s(this.f24179c[2]);
            case 14:
                return 7;
            case 15:
                return 24;
            case 16:
                return 6;
            case 17:
                return 1;
            case 18:
                return 23;
            case 20:
            case 21:
                return 59;
            case 22:
                return 999;
            default:
                throw new IllegalArgumentException("unsupported field: " + f24171g[i10]);
        }
    }

    public final int y(int i10) {
        if (i10 < 0 || i10 >= 25) {
            throw new IllegalArgumentException(C0644w3.i("Field out of range [0-25]: ", i10));
        }
        switch (i10) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 1900;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 19:
                return 0;
            case 9:
                return 1;
            case 10:
                return !F() ? 1 : 0;
            case 12:
                return 1;
            case 13:
                return !F() ? 1 : 0;
            case 14:
                return 1;
            case 15:
            case 16:
            case 17:
            case 18:
            case 20:
            case 21:
            case 22:
                return 0;
            default:
                throw new IllegalArgumentException("unsupported field: " + f24171g[i10]);
        }
    }

    public final boolean z(int i10) {
        if (i10 <= 1582) {
            return i10 % 4 == 0;
        }
        if (i10 % 4 == 0) {
            return i10 % 100 != 0 || i10 % 400 == 0;
        }
        return false;
    }
}
