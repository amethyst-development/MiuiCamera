package G6;

import A.C0542c0;
import A.C0644w3;
import I6.g;
import java.util.Arrays;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3049a;
    public final AtomicReference<C0041b> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3050c;
    public final int d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String[] f3051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a[] f3052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3054i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3055j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3056k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3057l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public BitSet f3058m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3059a;
        public final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3060c;

        public a(String str, a aVar) {
            this.f3059a = str;
            this.b = aVar;
            this.f3060c = aVar != null ? 1 + aVar.f3060c : 1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(int i10) {
        this.f3049a = null;
        this.f3050c = i10;
        this.e = true;
        this.d = -1;
        this.f3057l = false;
        this.f3056k = 0;
        this.b = new AtomicReference<>(new C0041b(new String[64], new a[32]));
    }

    public final int a(int i10) {
        int i11 = i10 + (i10 >>> 15);
        int i12 = i11 ^ (i11 << 7);
        return this.f3055j & (i12 + (i12 >>> 3));
    }

    public final int b(String str) {
        int length = str.length();
        int iCharAt = this.f3050c;
        for (int i10 = 0; i10 < length; i10++) {
            iCharAt = (iCharAt * 33) + str.charAt(i10);
        }
        if (iCharAt == 0) {
            return 1;
        }
        return iCharAt;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0085 A[EDGE_INSN: B:113:0x0085->B:48:0x0085 BREAK  A[LOOP:1: B:34:0x0062->B:46:0x0081], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081 A[LOOP:1: B:34:0x0062->B:46:0x0081, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String c(int i10, char[] cArr, int i11, int i12) {
        String str;
        if (i11 < 1) {
            return "";
        }
        if (!this.e) {
            return new String(cArr, i10, i11);
        }
        int iA = a(i12);
        String str2 = this.f3051f[iA];
        if (str2 != null) {
            if (str2.length() == i11) {
                int i13 = 0;
                while (str2.charAt(i13) == cArr[i10 + i13]) {
                    i13++;
                    if (i13 == i11) {
                        return str2;
                    }
                }
            }
            a aVar = this.f3052g[iA >> 1];
            if (aVar != null) {
                String str3 = aVar.f3059a;
                if (str3.length() != i11) {
                    str3 = null;
                    if (str3 == null) {
                        return str3;
                    }
                    a aVar2 = aVar.b;
                    while (true) {
                        if (aVar2 == null) {
                            str = null;
                            break;
                        }
                        str = aVar2.f3059a;
                        if (str.length() != i11) {
                            str = null;
                            if (str == null) {
                                break;
                            }
                            aVar2 = aVar2.b;
                        } else {
                            int i14 = 0;
                            while (str.charAt(i14) == cArr[i10 + i14]) {
                                i14++;
                                if (i14 >= i11) {
                                    break;
                                }
                            }
                            str = null;
                            if (str == null) {
                            }
                        }
                    }
                    if (str != null) {
                        return str;
                    }
                } else {
                    int i15 = 0;
                    while (str3.charAt(i15) == cArr[i10 + i15]) {
                        i15++;
                        if (i15 >= i11) {
                            break;
                        }
                    }
                    str3 = null;
                    if (str3 == null) {
                    }
                }
            }
        }
        if (this.f3057l) {
            String[] strArr = this.f3051f;
            this.f3051f = (String[]) Arrays.copyOf(strArr, strArr.length);
            a[] aVarArr = this.f3052g;
            this.f3052g = (a[]) Arrays.copyOf(aVarArr, aVarArr.length);
            this.f3057l = false;
        } else if (this.f3053h >= this.f3054i) {
            String[] strArr2 = this.f3051f;
            int length = strArr2.length;
            int i16 = length + length;
            if (i16 > 65536) {
                this.f3053h = 0;
                this.e = false;
                this.f3051f = new String[64];
                this.f3052g = new a[32];
                this.f3055j = 63;
                this.f3057l = false;
            } else {
                a[] aVarArr2 = this.f3052g;
                this.f3051f = new String[i16];
                this.f3052g = new a[i16 >> 1];
                this.f3055j = i16 - 1;
                this.f3054i = i16 - (i16 >> 2);
                int i17 = 0;
                int iMax = 0;
                for (String str4 : strArr2) {
                    if (str4 != null) {
                        i17++;
                        int iA2 = a(b(str4));
                        String[] strArr3 = this.f3051f;
                        if (strArr3[iA2] == null) {
                            strArr3[iA2] = str4;
                        } else {
                            int i18 = iA2 >> 1;
                            a[] aVarArr3 = this.f3052g;
                            a aVar3 = new a(str4, aVarArr3[i18]);
                            aVarArr3[i18] = aVar3;
                            iMax = Math.max(iMax, aVar3.f3060c);
                        }
                    }
                }
                int i19 = length >> 1;
                for (int i20 = 0; i20 < i19; i20++) {
                    for (a aVar4 = aVarArr2[i20]; aVar4 != null; aVar4 = aVar4.b) {
                        i17++;
                        String str5 = aVar4.f3059a;
                        int iA3 = a(b(str5));
                        String[] strArr4 = this.f3051f;
                        if (strArr4[iA3] == null) {
                            strArr4[iA3] = str5;
                        } else {
                            int i21 = iA3 >> 1;
                            a[] aVarArr4 = this.f3052g;
                            a aVar5 = new a(str5, aVarArr4[i21]);
                            aVarArr4[i21] = aVar5;
                            iMax = Math.max(iMax, aVar5.f3060c);
                        }
                    }
                }
                this.f3056k = iMax;
                this.f3058m = null;
                if (i17 != this.f3053h) {
                    throw new IllegalStateException(String.format("Internal error on SymbolTable.rehash(): had %d entries; now have %d", Integer.valueOf(this.f3053h), Integer.valueOf(i17)));
                }
            }
            int i22 = i10 + i11;
            int i23 = this.f3050c;
            for (int i24 = i10; i24 < i22; i24++) {
                i23 = (i23 * 33) + cArr[i24];
            }
            if (i23 == 0) {
                i23 = 1;
            }
            iA = a(i23);
        }
        String str6 = new String(cArr, i10, i11);
        int i25 = this.d;
        if (C0644w3.b(1, i25)) {
            str6 = g.b.a(str6);
        }
        this.f3053h++;
        String[] strArr5 = this.f3051f;
        if (strArr5[iA] == null) {
            strArr5[iA] = str6;
        } else {
            int i26 = iA >> 1;
            a[] aVarArr5 = this.f3052g;
            a aVar6 = new a(str6, aVarArr5[i26]);
            int i27 = aVar6.f3060c;
            if (i27 > 150) {
                BitSet bitSet = this.f3058m;
                if (bitSet == null) {
                    BitSet bitSet2 = new BitSet();
                    this.f3058m = bitSet2;
                    bitSet2.set(i26);
                } else if (!bitSet.get(i26)) {
                    this.f3058m.set(i26);
                } else {
                    if (C0644w3.b(3, i25)) {
                        throw new IllegalStateException(C0542c0.k(new StringBuilder("Longest collision chain in symbol table (of size "), ") now exceeds maximum, 150 -- suspect a DoS attack based on hash collisions", this.f3053h));
                    }
                    this.e = false;
                }
                this.f3051f[iA] = str6;
                this.f3052g[i26] = null;
                this.f3053h -= i27;
                this.f3056k = -1;
            } else {
                aVarArr5[i26] = aVar6;
                this.f3056k = Math.max(i27, this.f3056k);
            }
        }
        return str6;
    }

    /* JADX INFO: renamed from: G6.b$b, reason: collision with other inner class name */
    public static final class C0041b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3061a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String[] f3062c;
        public final a[] d;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public C0041b(String[] strArr, a[] aVarArr) {
            this.f3061a = 0;
            this.b = 0;
            this.f3062c = strArr;
            this.d = aVarArr;
        }

        public C0041b(b bVar) {
            this.f3061a = bVar.f3053h;
            this.b = bVar.f3056k;
            this.f3062c = bVar.f3051f;
            this.d = bVar.f3052g;
        }
    }

    public b(b bVar, int i10, int i11, C0041b c0041b) {
        this.f3049a = bVar;
        this.f3050c = i11;
        this.b = null;
        this.d = i10;
        this.e = C0644w3.b(2, i10);
        String[] strArr = c0041b.f3062c;
        this.f3051f = strArr;
        this.f3052g = c0041b.d;
        this.f3053h = c0041b.f3061a;
        this.f3056k = c0041b.b;
        int length = strArr.length;
        this.f3054i = length - (length >> 2);
        this.f3055j = length - 1;
        this.f3057l = true;
    }
}
