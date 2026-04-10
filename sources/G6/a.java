package G6;

import A.B2;
import A.C0542c0;
import I6.g;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3033a;
    public final AtomicReference<C0040a> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3034c;
    public final boolean d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f3035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3036g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3037h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3038i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3039j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3040k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String[] f3041l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3042m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3043n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3044o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public a(int i10) {
        this.f3033a = null;
        this.f3040k = 0;
        this.f3044o = true;
        this.f3034c = i10;
        this.d = false;
        this.e = true;
        this.b = new AtomicReference<>(new C0040a(64, 4, new int[512], new String[128], 448, 512));
    }

    public final int a(int i10) {
        return ((this.f3036g - 1) & i10) << 2;
    }

    public final int b(int i10) {
        int iA = a(i10);
        int[] iArr = this.f3035f;
        if (iArr[iA + 3] == 0) {
            return iA;
        }
        if (this.f3040k > (this.f3036g >> 1)) {
            int iD = (this.f3042m - d()) >> 2;
            int i11 = this.f3040k;
            if (iD > ((i11 + 1) >> 7) || i11 > ((double) this.f3036g) * 0.8d) {
                return c(i10);
            }
        }
        int i12 = this.f3037h + ((iA >> 3) << 2);
        if (iArr[i12 + 3] == 0) {
            return i12;
        }
        int i13 = this.f3038i;
        int i14 = this.f3039j;
        int i15 = i13 + ((iA >> (i14 + 2)) << i14);
        int i16 = (1 << i14) + i15;
        while (i15 < i16) {
            if (iArr[i15 + 3] == 0) {
                return i15;
            }
            i15 += 4;
        }
        int i17 = this.f3042m;
        int i18 = i17 + 4;
        this.f3042m = i18;
        int i19 = this.f3036g;
        if (i18 < (i19 << 3)) {
            return i17;
        }
        if (!this.e || i19 <= 1024) {
            return c(i10);
        }
        StringBuilder sb2 = new StringBuilder("Spill-over slots in symbol table with ");
        sb2.append(this.f3040k);
        sb2.append(" entries, hash area of ");
        sb2.append(this.f3036g);
        sb2.append(" slots is now full (all ");
        throw new IllegalStateException(C0542c0.k(sb2, " slots -- suspect a DoS attack based on hash collisions. You can disable the check via `JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW`", this.f3036g >> 3));
    }

    public final int c(int i10) {
        this.f3044o = false;
        int[] iArr = this.f3035f;
        String[] strArr = this.f3041l;
        int i11 = this.f3036g;
        int i12 = this.f3040k;
        int i13 = i11 + i11;
        int i14 = this.f3042m;
        if (i13 > 65536) {
            n(true);
        } else {
            this.f3035f = new int[iArr.length + (i11 << 3)];
            this.f3036g = i13;
            int i15 = i13 << 2;
            this.f3037h = i15;
            this.f3038i = i15 + (i15 >> 1);
            int i16 = i13 >> 2;
            this.f3039j = i16 < 64 ? 4 : i16 <= 256 ? 5 : i16 <= 1024 ? 6 : 7;
            this.f3041l = new String[strArr.length << 1];
            n(false);
            int[] iArr2 = new int[16];
            int i17 = 0;
            for (int i18 = 0; i18 < i14; i18 += 4) {
                int i19 = iArr[i18 + 3];
                if (i19 != 0) {
                    i17++;
                    String str = strArr[i18 >> 2];
                    if (i19 == 1) {
                        iArr2[0] = iArr[i18];
                        f(1, str, iArr2);
                    } else if (i19 == 2) {
                        iArr2[0] = iArr[i18];
                        iArr2[1] = iArr[i18 + 1];
                        f(2, str, iArr2);
                    } else if (i19 != 3) {
                        if (i19 > iArr2.length) {
                            iArr2 = new int[i19];
                        }
                        System.arraycopy(iArr, iArr[i18 + 1], iArr2, 0, i19);
                        f(i19, str, iArr2);
                    } else {
                        iArr2[0] = iArr[i18];
                        iArr2[1] = iArr[i18 + 1];
                        iArr2[2] = iArr[i18 + 2];
                        f(3, str, iArr2);
                    }
                }
            }
            if (i17 != i12) {
                throw new IllegalStateException(B2.e(i12, i17, "Failed rehash(): old count=", ", copyCount="));
            }
        }
        int iA = a(i10);
        int[] iArr3 = this.f3035f;
        if (iArr3[iA + 3] == 0) {
            return iA;
        }
        int i20 = this.f3037h + ((iA >> 3) << 2);
        if (iArr3[i20 + 3] == 0) {
            return i20;
        }
        int i21 = this.f3038i;
        int i22 = this.f3039j;
        int i23 = i21 + ((iA >> (i22 + 2)) << i22);
        int i24 = (1 << i22) + i23;
        while (i23 < i24) {
            if (iArr3[i23 + 3] == 0) {
                return i23;
            }
            i23 += 4;
        }
        int i25 = this.f3042m;
        this.f3042m = i25 + 4;
        return i25;
    }

    public final int d() {
        int i10 = this.f3036g;
        return (i10 << 3) - i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(int i10, int i11, int[] iArr) {
        int i12;
        int i13;
        int i14;
        int i15;
        int[] iArr2 = this.f3035f;
        switch (i10) {
            case 4:
                i12 = 0;
                int i16 = i12 + 1;
                int i17 = i11 + 1;
                if (iArr[i12] != iArr2[i11]) {
                    int i18 = i12 + 2;
                    int i19 = i11 + 2;
                    if (iArr[i16] == iArr2[i17]) {
                        int i20 = i12 + 3;
                        int i21 = i11 + 3;
                        if (iArr[i18] == iArr2[i19] && iArr[i20] == iArr2[i21]) {
                        }
                    }
                }
                break;
            case 5:
                i13 = 0;
                i12 = i13 + 1;
                int i22 = i11 + 1;
                if (iArr[i13] != iArr2[i11]) {
                    i11 = i22;
                    int i162 = i12 + 1;
                    int i172 = i11 + 1;
                    if (iArr[i12] != iArr2[i11]) {
                    }
                }
                break;
            case 6:
                i14 = 0;
                i13 = i14 + 1;
                int i23 = i11 + 1;
                if (iArr[i14] != iArr2[i11]) {
                    i11 = i23;
                    i12 = i13 + 1;
                    int i222 = i11 + 1;
                    if (iArr[i13] != iArr2[i11]) {
                    }
                }
                break;
            case 7:
                i15 = 0;
                i14 = i15 + 1;
                int i24 = i11 + 1;
                if (iArr[i15] != iArr2[i11]) {
                    i11 = i24;
                    i13 = i14 + 1;
                    int i232 = i11 + 1;
                    if (iArr[i14] != iArr2[i11]) {
                    }
                }
                break;
            case 8:
                int i25 = i11 + 1;
                if (iArr[0] == iArr2[i11]) {
                    i11 = i25;
                    i15 = 1;
                    i14 = i15 + 1;
                    int i242 = i11 + 1;
                    if (iArr[i15] != iArr2[i11]) {
                    }
                }
                break;
            default:
                int i26 = 0;
                while (true) {
                    int i27 = i26 + 1;
                    int i28 = i11 + 1;
                    if (iArr[i26] == this.f3035f[i11]) {
                        if (i27 < i10) {
                            i26 = i27;
                            i11 = i28;
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public final String f(int i10, String str, int[] iArr) {
        int iB;
        if (this.f3044o) {
            if (this.f3033a == null) {
                if (this.f3040k == 0) {
                    throw new IllegalStateException("Cannot add names to Root symbol table");
                }
                throw new IllegalStateException("Cannot add names to Placeholder symbol table");
            }
            int[] iArr2 = this.f3035f;
            this.f3035f = Arrays.copyOf(iArr2, iArr2.length);
            String[] strArr = this.f3041l;
            this.f3041l = (String[]) Arrays.copyOf(strArr, strArr.length);
            this.f3044o = false;
        }
        if (this.d) {
            str = g.b.a(str);
        }
        if (i10 == 1) {
            int i11 = iArr[0] ^ this.f3034c;
            int i12 = i11 + (i11 >>> 16);
            int i13 = i12 ^ (i12 << 3);
            iB = b(i13 + (i13 >>> 12));
            int[] iArr3 = this.f3035f;
            iArr3[iB] = iArr[0];
            iArr3[iB + 3] = 1;
        } else if (i10 == 2) {
            iB = b(g(iArr[0], iArr[1]));
            int[] iArr4 = this.f3035f;
            iArr4[iB] = iArr[0];
            iArr4[iB + 1] = iArr[1];
            iArr4[iB + 3] = 2;
        } else if (i10 != 3) {
            int i14 = i(i10, iArr);
            iB = b(i14);
            int[] iArr5 = this.f3035f;
            iArr5[iB] = i14;
            int i15 = this.f3043n;
            int i16 = i15 + i10;
            if (i16 > iArr5.length) {
                this.f3035f = Arrays.copyOf(this.f3035f, Math.max(i16 - iArr5.length, Math.min(4096, this.f3036g)) + this.f3035f.length);
            }
            System.arraycopy(iArr, 0, this.f3035f, i15, i10);
            this.f3043n += i10;
            int[] iArr6 = this.f3035f;
            iArr6[iB + 1] = i15;
            iArr6[iB + 3] = i10;
        } else {
            iB = b(h(iArr[0], iArr[1], iArr[2]));
            int[] iArr7 = this.f3035f;
            iArr7[iB] = iArr[0];
            iArr7[iB + 1] = iArr[1];
            iArr7[iB + 2] = iArr[2];
            iArr7[iB + 3] = 3;
        }
        this.f3041l[iB >> 2] = str;
        this.f3040k++;
        return str;
    }

    public final int g(int i10, int i11) {
        int i12 = i10 + (i10 >>> 15);
        int i13 = this.f3034c;
        int i14 = i13 ^ ((i11 * 33) + (i12 ^ (i12 >>> 9)));
        int i15 = i14 + (i14 >>> 16);
        int i16 = i15 ^ (i15 >>> 4);
        return i16 + (i16 << 3);
    }

    public final int h(int i10, int i11, int i12) {
        int i13 = this.f3034c ^ i10;
        int i14 = (((i13 + (i13 >>> 9)) * 31) + i11) * 33;
        int i15 = (i14 + (i14 >>> 15)) ^ i12;
        int i16 = i15 + (i15 >>> 4);
        int i17 = i16 + (i16 >>> 15);
        return i17 ^ (i17 << 9);
    }

    public final int i(int i10, int[] iArr) {
        if (i10 < 4) {
            throw new IllegalArgumentException();
        }
        int i11 = this.f3034c ^ iArr[0];
        int i12 = i11 + (i11 >>> 9) + iArr[1];
        int i13 = ((i12 + (i12 >>> 15)) * 33) ^ iArr[2];
        int i14 = i13 + (i13 >>> 4);
        for (int i15 = 3; i15 < i10; i15++) {
            int i16 = iArr[i15];
            i14 += i16 ^ (i16 >> 21);
        }
        int i17 = i14 * 65599;
        int i18 = i17 + (i17 >>> 19);
        return i18 ^ (i18 << 5);
    }

    public final String j(int i10) {
        int i11 = this.f3034c ^ i10;
        int i12 = i11 + (i11 >>> 16);
        int i13 = i12 ^ (i12 << 3);
        int iA = a(i13 + (i13 >>> 12));
        int[] iArr = this.f3035f;
        int i14 = iArr[iA + 3];
        if (i14 == 1) {
            if (iArr[iA] == i10) {
                return this.f3041l[iA >> 2];
            }
        } else if (i14 == 0) {
            return null;
        }
        int i15 = this.f3037h + ((iA >> 3) << 2);
        int i16 = iArr[i15 + 3];
        if (i16 == 1) {
            if (iArr[i15] == i10) {
                return this.f3041l[i15 >> 2];
            }
        } else if (i16 == 0) {
            return null;
        }
        int i17 = this.f3038i;
        int i18 = this.f3039j;
        int i19 = i17 + ((iA >> (i18 + 2)) << i18);
        int i20 = (1 << i18) + i19;
        while (i19 < i20) {
            int i21 = iArr[i19 + 3];
            if (i10 == iArr[i19] && 1 == i21) {
                return this.f3041l[i19 >> 2];
            }
            if (i21 == 0) {
                return null;
            }
            i19 += 4;
        }
        for (int iD = d(); iD < this.f3042m; iD += 4) {
            if (i10 == iArr[iD] && 1 == iArr[iD + 3]) {
                return this.f3041l[iD >> 2];
            }
        }
        return null;
    }

    public final String k(int i10, int i11) {
        int iA = a(g(i10, i11));
        int[] iArr = this.f3035f;
        int i12 = iArr[iA + 3];
        if (i12 == 2) {
            if (i10 == iArr[iA] && i11 == iArr[iA + 1]) {
                return this.f3041l[iA >> 2];
            }
        } else if (i12 == 0) {
            return null;
        }
        int i13 = this.f3037h + ((iA >> 3) << 2);
        int i14 = iArr[i13 + 3];
        if (i14 == 2) {
            if (i10 == iArr[i13] && i11 == iArr[i13 + 1]) {
                return this.f3041l[i13 >> 2];
            }
        } else if (i14 == 0) {
            return null;
        }
        int i15 = this.f3038i;
        int i16 = this.f3039j;
        int i17 = i15 + ((iA >> (i16 + 2)) << i16);
        int i18 = (1 << i16) + i17;
        while (i17 < i18) {
            int i19 = iArr[i17 + 3];
            if (i10 == iArr[i17] && i11 == iArr[i17 + 1] && 2 == i19) {
                return this.f3041l[i17 >> 2];
            }
            if (i19 == 0) {
                return null;
            }
            i17 += 4;
        }
        for (int iD = d(); iD < this.f3042m; iD += 4) {
            if (i10 == iArr[iD] && i11 == iArr[iD + 1] && 2 == iArr[iD + 3]) {
                return this.f3041l[iD >> 2];
            }
        }
        return null;
    }

    public final String l(int i10, int i11, int i12) {
        int iA = a(h(i10, i11, i12));
        int[] iArr = this.f3035f;
        int i13 = iArr[iA + 3];
        if (i13 == 3) {
            if (i10 == iArr[iA] && iArr[iA + 1] == i11 && iArr[iA + 2] == i12) {
                return this.f3041l[iA >> 2];
            }
        } else if (i13 == 0) {
            return null;
        }
        int i14 = this.f3037h + ((iA >> 3) << 2);
        int i15 = iArr[i14 + 3];
        if (i15 == 3) {
            if (i10 == iArr[i14] && iArr[i14 + 1] == i11 && iArr[i14 + 2] == i12) {
                return this.f3041l[i14 >> 2];
            }
        } else if (i15 == 0) {
            return null;
        }
        int i16 = this.f3038i;
        int i17 = this.f3039j;
        int i18 = i16 + ((iA >> (i17 + 2)) << i17);
        int i19 = (1 << i17) + i18;
        while (i18 < i19) {
            int i20 = iArr[i18 + 3];
            if (i10 == iArr[i18] && i11 == iArr[i18 + 1] && i12 == iArr[i18 + 2] && 3 == i20) {
                return this.f3041l[i18 >> 2];
            }
            if (i20 == 0) {
                return null;
            }
            i18 += 4;
        }
        for (int iD = d(); iD < this.f3042m; iD += 4) {
            if (i10 == iArr[iD] && i11 == iArr[iD + 1] && i12 == iArr[iD + 2] && 3 == iArr[iD + 3]) {
                return this.f3041l[iD >> 2];
            }
        }
        return null;
    }

    public final String m(int i10, int[] iArr) {
        if (i10 < 4) {
            return i10 != 1 ? i10 != 2 ? i10 != 3 ? "" : l(iArr[0], iArr[1], iArr[2]) : k(iArr[0], iArr[1]) : j(iArr[0]);
        }
        int i11 = i(i10, iArr);
        int iA = a(i11);
        int[] iArr2 = this.f3035f;
        int i12 = iArr2[iA + 3];
        if (i11 == iArr2[iA] && i12 == i10 && e(i10, iArr2[iA + 1], iArr)) {
            return this.f3041l[iA >> 2];
        }
        if (i12 == 0) {
            return null;
        }
        int i13 = this.f3037h + ((iA >> 3) << 2);
        int i14 = iArr2[i13 + 3];
        if (i11 == iArr2[i13] && i14 == i10 && e(i10, iArr2[i13 + 1], iArr)) {
            return this.f3041l[i13 >> 2];
        }
        int i15 = this.f3038i;
        int i16 = this.f3039j;
        int i17 = i15 + ((iA >> (i16 + 2)) << i16);
        int[] iArr3 = this.f3035f;
        int i18 = (1 << i16) + i17;
        while (i17 < i18) {
            int i19 = iArr3[i17 + 3];
            if (i11 == iArr3[i17] && i10 == i19 && e(i10, iArr3[i17 + 1], iArr)) {
                return this.f3041l[i17 >> 2];
            }
            if (i19 == 0) {
                return null;
            }
            i17 += 4;
        }
        for (int iD = d(); iD < this.f3042m; iD += 4) {
            if (i11 == iArr3[iD] && i10 == iArr3[iD + 3] && e(i10, iArr3[iD + 1], iArr)) {
                return this.f3041l[iD >> 2];
            }
        }
        return null;
    }

    public final void n(boolean z4) {
        this.f3040k = 0;
        this.f3042m = d();
        this.f3043n = this.f3036g << 3;
        if (z4) {
            Arrays.fill(this.f3035f, 0);
            Arrays.fill(this.f3041l, (Object) null);
        }
    }

    public final String toString() {
        int i10 = this.f3037h;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 3; i13 < i10; i13 += 4) {
            if (this.f3035f[i13] != 0) {
                i12++;
            }
        }
        int i14 = this.f3038i;
        int i15 = 0;
        for (int i16 = this.f3037h + 3; i16 < i14; i16 += 4) {
            if (this.f3035f[i16] != 0) {
                i15++;
            }
        }
        int i17 = this.f3038i + 3;
        int i18 = this.f3036g + i17;
        int i19 = 0;
        while (i17 < i18) {
            if (this.f3035f[i17] != 0) {
                i19++;
            }
            i17 += 4;
        }
        int iD = (this.f3042m - d()) >> 2;
        int i20 = this.f3036g << 3;
        for (int i21 = 3; i21 < i20; i21 += 4) {
            if (this.f3035f[i21] != 0) {
                i11++;
            }
        }
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", a.class.getName(), Integer.valueOf(this.f3040k), Integer.valueOf(this.f3036g), Integer.valueOf(i12), Integer.valueOf(i15), Integer.valueOf(i19), Integer.valueOf(iD), Integer.valueOf(i12 + i15 + i19 + iD), Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: G6.a$a, reason: collision with other inner class name */
    public static final class C0040a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3045a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3046c;
        public final int[] d;
        public final String[] e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f3047f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f3048g;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public C0040a(int i10, int i11, int[] iArr, String[] strArr, int i12, int i13) {
            this.f3045a = i10;
            this.b = 0;
            this.f3046c = i11;
            this.d = iArr;
            this.e = strArr;
            this.f3047f = i12;
            this.f3048g = i13;
        }

        public C0040a(a aVar) {
            this.f3045a = aVar.f3036g;
            this.b = aVar.f3040k;
            this.f3046c = aVar.f3039j;
            this.d = aVar.f3035f;
            this.e = aVar.f3041l;
            this.f3047f = aVar.f3042m;
            this.f3048g = aVar.f3043n;
        }
    }

    public a(a aVar, int i10, C0040a c0040a, boolean z4, boolean z7) {
        this.f3033a = aVar;
        this.f3034c = i10;
        this.d = z4;
        this.e = z7;
        this.b = null;
        this.f3040k = c0040a.b;
        int i11 = c0040a.f3045a;
        this.f3036g = i11;
        int i12 = i11 << 2;
        this.f3037h = i12;
        this.f3038i = i12 + (i12 >> 1);
        this.f3039j = c0040a.f3046c;
        this.f3035f = c0040a.d;
        this.f3041l = c0040a.e;
        this.f3042m = c0040a.f3047f;
        this.f3043n = c0040a.f3048g;
        this.f3044o = true;
    }
}
