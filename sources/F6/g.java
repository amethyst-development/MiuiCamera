package F6;

import G6.b;
import I6.n;
import java.io.IOException;
import java.io.Reader;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.xmlbeans.impl.common.NameUtil;
import z6.AbstractC3748i;
import z6.AbstractC3752m;
import z6.C3740a;
import z6.C3746g;
import z6.C3747h;
import z6.EnumC3751l;
import z6.EnumC3755p;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends A6.b {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public Reader f2791m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public char[] f2792n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final boolean f2793o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final AbstractC3752m f2794p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final G6.b f2795q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final int f2796r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f2797s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public long f2798t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f2799u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f2800v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final int f2787w0 = AbstractC3748i.a.ALLOW_TRAILING_COMMA.b;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final int f2788x0 = AbstractC3748i.a.ALLOW_NUMERIC_LEADING_ZEROS.b;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final int f2789y0 = AbstractC3748i.a.ALLOW_NON_NUMERIC_NUMBERS.b;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final int f2790z0 = AbstractC3748i.a.ALLOW_MISSING_VALUES.b;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final int f2782A0 = AbstractC3748i.a.ALLOW_SINGLE_QUOTES.b;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final int f2783B0 = AbstractC3748i.a.ALLOW_UNQUOTED_FIELD_NAMES.b;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final int f2784C0 = AbstractC3748i.a.ALLOW_COMMENTS.b;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final int f2785D0 = AbstractC3748i.a.ALLOW_YAML_COMMENTS.b;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final int[] f2786E0 = C6.a.e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(C6.c cVar, int i10, AbstractC3752m abstractC3752m, G6.b bVar, char[] cArr, int i11, int i12, boolean z4) {
        super(cVar, i10);
        this.f2791m0 = null;
        this.f2794p0 = abstractC3752m;
        this.f2792n0 = cArr;
        this.f875o = i11;
        this.f876p = i12;
        this.f879s = i11;
        this.f877q = -i11;
        this.f2795q0 = bVar;
        this.f2796r0 = bVar.f3050c;
        this.f2793o0 = z4;
    }

    @Override // z6.AbstractC3748i
    public final I6.i<EnumC3755p> A() {
        return A6.b.f857l0;
    }

    @Override // z6.AbstractC3748i
    public final String C() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        EnumC3751l enumC3751l2 = EnumC3751l.VALUE_STRING;
        n nVar = this.f858V;
        if (enumC3751l == enumC3751l2) {
            if (this.f2797s0) {
                this.f2797s0 = false;
                N0();
            }
            return nVar.g();
        }
        if (enumC3751l == null) {
            return null;
        }
        int i10 = enumC3751l.d;
        return i10 != 5 ? (i10 == 6 || i10 == 7 || i10 == 8) ? nVar.g() : enumC3751l.f30632a : this.f883x.f2771f;
    }

    @Override // A6.b
    public final void C0() throws IOException {
        char[] cArr;
        G6.b bVar;
        this.f858V.m();
        char[] cArr2 = this.f859W;
        C6.c cVar = this.f873m;
        if (cArr2 != null) {
            this.f859W = null;
            char[] cArr3 = cVar.f1682j;
            if (cArr2 != cArr3 && cArr2.length < cArr3.length) {
                throw new IllegalArgumentException("Trying to release buffer smaller than original");
            }
            cVar.f1682j = null;
            cVar.e.b.set(3, cArr2);
        }
        G6.b bVar2 = this.f2795q0;
        if (!bVar2.f3057l && (bVar = bVar2.f3049a) != null && bVar2.e) {
            b.C0041b c0041b = new b.C0041b(bVar2);
            AtomicReference<b.C0041b> atomicReference = bVar.b;
            b.C0041b c0041b2 = atomicReference.get();
            int i10 = c0041b2.f3061a;
            int i11 = c0041b.f3061a;
            if (i11 != i10) {
                if (i11 > 12000) {
                    c0041b = new b.C0041b(new String[64], new b.a[32]);
                }
                while (!atomicReference.compareAndSet(c0041b2, c0041b) && atomicReference.get() == c0041b2) {
                }
            }
            bVar2.f3057l = true;
        }
        if (!this.f2793o0 || (cArr = this.f2792n0) == null) {
            return;
        }
        this.f2792n0 = null;
        char[] cArr4 = cVar.f1680h;
        if (cArr != cArr4 && cArr.length < cArr4.length) {
            throw new IllegalArgumentException("Trying to release buffer smaller than original");
        }
        cVar.f1680h = null;
        cVar.e.b.set(0, cArr);
    }

    @Override // z6.AbstractC3748i
    public final char[] D() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l == null) {
            return null;
        }
        int i10 = enumC3751l.d;
        if (i10 != 5) {
            if (i10 != 6) {
                if (i10 != 7 && i10 != 8) {
                    return enumC3751l.b;
                }
            } else if (this.f2797s0) {
                this.f2797s0 = false;
                N0();
            }
            return this.f858V.l();
        }
        if (!this.f860Y) {
            String str = this.f883x.f2771f;
            int length = str.length();
            char[] cArr = this.f859W;
            if (cArr == null) {
                C6.c cVar = this.f873m;
                C6.c.a(cVar.f1682j);
                char[] cArrB = cVar.e.b(3, length);
                cVar.f1682j = cArrB;
                this.f859W = cArrB;
            } else if (cArr.length < length) {
                this.f859W = new char[length];
            }
            str.getChars(0, length, this.f859W, 0);
            this.f860Y = true;
        }
        return this.f859W;
    }

    @Override // z6.AbstractC3748i
    public final int E() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l == null) {
            return 0;
        }
        int i10 = enumC3751l.d;
        if (i10 == 5) {
            return this.f883x.f2771f.length();
        }
        if (i10 != 6) {
            if (i10 != 7 && i10 != 8) {
                return enumC3751l.b.length;
            }
        } else if (this.f2797s0) {
            this.f2797s0 = false;
            N0();
        }
        return this.f858V.o();
    }

    @Override // z6.AbstractC3748i
    public final int F() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l == null) {
            return 0;
        }
        int i10 = enumC3751l.d;
        if (i10 != 6) {
            if (i10 != 7 && i10 != 8) {
                return 0;
            }
        } else if (this.f2797s0) {
            this.f2797s0 = false;
            N0();
        }
        int i11 = this.f858V.f3720c;
        if (i11 >= 0) {
            return i11;
        }
        return 0;
    }

    @Override // A6.c, z6.AbstractC3748i
    public final C3746g G() {
        if (this.f892c != EnumC3751l.FIELD_NAME) {
            return new C3746g(s0(), -1L, this.f880t - 1, this.f881u, this.f882w);
        }
        return new C3746g(s0(), -1L, (this.f2798t0 - 1) + this.f877q, this.f2799u0, this.f2800v0);
    }

    public final void L0(int i10) throws C3747h {
        if (i10 == 93) {
            r1();
            if (!this.f883x.d()) {
                D0('}', i10);
                throw null;
            }
            d dVar = this.f883x;
            dVar.f2772g = null;
            this.f883x = dVar.f2770c;
            this.f892c = EnumC3751l.END_ARRAY;
        }
        if (i10 == 125) {
            r1();
            if (!this.f883x.e()) {
                D0(']', i10);
                throw null;
            }
            d dVar2 = this.f883x;
            dVar2.f2772g = null;
            this.f883x = dVar2.f2770c;
            this.f892c = EnumC3751l.END_OBJECT;
        }
    }

    @Override // A6.c, z6.AbstractC3748i
    public final String M() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l != EnumC3751l.VALUE_STRING) {
            return enumC3751l == EnumC3751l.FIELD_NAME ? m() : super.N();
        }
        if (this.f2797s0) {
            this.f2797s0 = false;
            N0();
        }
        return this.f858V.g();
    }

    public final byte[] M0(C3740a c3740a) throws IOException {
        I6.c cVarY0 = y0();
        while (true) {
            if (this.f875o >= this.f876p) {
                S0();
            }
            char[] cArr = this.f2792n0;
            int i10 = this.f875o;
            this.f875o = i10 + 1;
            char c6 = cArr[i10];
            if (c6 > ' ') {
                int iC = c3740a.c(c6);
                if (iC < 0) {
                    if (c6 == '\"') {
                        return cVarY0.f();
                    }
                    iC = t0(c3740a, c6, 0);
                    if (iC < 0) {
                        continue;
                    }
                }
                if (this.f875o >= this.f876p) {
                    S0();
                }
                char[] cArr2 = this.f2792n0;
                int i11 = this.f875o;
                this.f875o = i11 + 1;
                char c10 = cArr2[i11];
                int iC2 = c3740a.c(c10);
                if (iC2 < 0) {
                    iC2 = t0(c3740a, c10, 1);
                }
                int i12 = (iC << 6) | iC2;
                if (this.f875o >= this.f876p) {
                    S0();
                }
                char[] cArr3 = this.f2792n0;
                int i13 = this.f875o;
                this.f875o = i13 + 1;
                char c11 = cArr3[i13];
                int iC3 = c3740a.c(c11);
                boolean z4 = c3740a.f30563g;
                if (iC3 < 0) {
                    if (iC3 != -2) {
                        if (c11 == '\"') {
                            cVarY0.b(i12 >> 4);
                            if (!z4) {
                                return cVarY0.f();
                            }
                            this.f875o--;
                            h0(c3740a.h());
                            throw null;
                        }
                        iC3 = t0(c3740a, c11, 2);
                    }
                    if (iC3 == -2) {
                        if (this.f875o >= this.f876p) {
                            S0();
                        }
                        char[] cArr4 = this.f2792n0;
                        int i14 = this.f875o;
                        this.f875o = i14 + 1;
                        char c12 = cArr4[i14];
                        char c13 = c3740a.e;
                        if (c12 != c13 && t0(c3740a, c12, 3) != -2) {
                            throw A6.b.I0(c3740a, c12, 3, "expected padding character '" + c13 + "'");
                        }
                        cVarY0.b(i12 >> 4);
                    }
                }
                int i15 = (i12 << 6) | iC3;
                if (this.f875o >= this.f876p) {
                    S0();
                }
                char[] cArr5 = this.f2792n0;
                int i16 = this.f875o;
                this.f875o = i16 + 1;
                char c14 = cArr5[i16];
                int iC4 = c3740a.c(c14);
                if (iC4 < 0) {
                    if (iC4 != -2) {
                        if (c14 == '\"') {
                            cVarY0.d(i15 >> 2);
                            if (!z4) {
                                return cVarY0.f();
                            }
                            this.f875o--;
                            h0(c3740a.h());
                            throw null;
                        }
                        iC4 = t0(c3740a, c14, 3);
                    }
                    if (iC4 == -2) {
                        cVarY0.d(i15 >> 2);
                    }
                }
                cVarY0.c((i15 << 6) | iC4);
            }
        }
    }

    @Override // A6.c, z6.AbstractC3748i
    public final String N() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l != EnumC3751l.VALUE_STRING) {
            return enumC3751l == EnumC3751l.FIELD_NAME ? m() : super.N();
        }
        if (this.f2797s0) {
            this.f2797s0 = false;
            N0();
        }
        return this.f858V.g();
    }

    public final void N0() throws IOException {
        int i10 = this.f875o;
        int i11 = this.f876p;
        n nVar = this.f858V;
        int[] iArr = f2786E0;
        if (i10 < i11) {
            int length = iArr.length;
            while (true) {
                char[] cArr = this.f2792n0;
                char c6 = cArr[i10];
                if (c6 >= length || iArr[c6] == 0) {
                    i10++;
                    if (i10 >= i11) {
                        break;
                    }
                } else if (c6 == '\"') {
                    int i12 = this.f875o;
                    nVar.n(cArr, i12, i10 - i12);
                    this.f875o = i10 + 1;
                    return;
                }
            }
        }
        char[] cArr2 = this.f2792n0;
        int i13 = this.f875o;
        int i14 = i10 - i13;
        nVar.b = null;
        nVar.f3720c = -1;
        nVar.d = 0;
        nVar.f3725j = null;
        nVar.f3726k = null;
        if (nVar.f3721f) {
            nVar.d();
        } else if (nVar.f3723h == null) {
            nVar.f3723h = nVar.c(i14);
        }
        nVar.f3722g = 0;
        nVar.f3724i = 0;
        nVar.b(cArr2, i13, i14);
        this.f875o = i10;
        char[] cArrK = nVar.k();
        int i15 = nVar.f3724i;
        int length2 = iArr.length;
        while (true) {
            if (this.f875o >= this.f876p && !R0()) {
                EnumC3751l enumC3751l = EnumC3751l.NOT_AVAILABLE;
                j0(": was expecting closing quote for a string value");
                throw null;
            }
            char[] cArr3 = this.f2792n0;
            int i16 = this.f875o;
            this.f875o = i16 + 1;
            char cV0 = cArr3[i16];
            if (cV0 < length2 && iArr[cV0] != 0) {
                if (cV0 == '\"') {
                    nVar.f3724i = i15;
                    return;
                } else if (cV0 == '\\') {
                    cV0 = v0();
                } else if (cV0 < ' ') {
                    E0(cV0, "string value");
                }
            }
            if (i15 >= cArrK.length) {
                cArrK = nVar.j();
                i15 = 0;
            }
            cArrK[i15] = cV0;
            i15++;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r11v0 ??, r11v1 ??, r11v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public final z6.EnumC3751l O0(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r11v0 ??, r11v1 ??, r11v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:407)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    /* JADX WARN: Removed duplicated region for block: B:81:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ec A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String P0(int i10) throws IOException {
        int i11;
        int i12 = this.f2796r0;
        G6.b bVar = this.f2795q0;
        if (i10 == 39 && (this.f30593a & f2782A0) != 0) {
            int i13 = this.f875o;
            int i14 = this.f876p;
            if (i13 < i14) {
                int[] iArr = f2786E0;
                int length = iArr.length;
                do {
                    char[] cArr = this.f2792n0;
                    char c6 = cArr[i13];
                    if (c6 != '\'') {
                        if (c6 < length && iArr[c6] != 0) {
                            break;
                        }
                        i12 = (i12 * 33) + c6;
                        i13++;
                    } else {
                        int i15 = this.f875o;
                        this.f875o = i13 + 1;
                        return bVar.c(i15, cArr, i13 - i15, i12);
                    }
                } while (i13 < i14);
            }
            int i16 = this.f875o;
            this.f875o = i13;
            return b1(i16, i12, 39);
        }
        if ((this.f30593a & f2783B0) == 0) {
            l0(i10, "was expecting double-quote to start field name");
            throw null;
        }
        int[] iArr2 = C6.a.f1668g;
        int length2 = iArr2.length;
        if (!(i10 < length2 ? iArr2[i10] == 0 : Character.isJavaIdentifierPart((char) i10))) {
            l0(i10, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
            throw null;
        }
        int i17 = this.f875o;
        int i18 = this.f876p;
        if (i17 < i18) {
            do {
                char[] cArr2 = this.f2792n0;
                char c10 = cArr2[i17];
                if (c10 < length2) {
                    if (iArr2[c10] != 0) {
                        int i19 = this.f875o - 1;
                        this.f875o = i17;
                        return bVar.c(i19, cArr2, i17 - i19, i12);
                    }
                } else if (!Character.isJavaIdentifierPart(c10)) {
                    int i20 = this.f875o - 1;
                    this.f875o = i17;
                    return bVar.c(i20, this.f2792n0, i17 - i20, i12);
                }
                i12 = (i12 * 33) + c10;
                i17++;
            } while (i17 < i18);
        }
        int i21 = this.f875o - 1;
        this.f875o = i17;
        n nVar = this.f858V;
        nVar.n(this.f2792n0, i21, i17 - i21);
        char[] cArrK = nVar.k();
        int i22 = nVar.f3724i;
        int length3 = iArr2.length;
        while (true) {
            if (this.f875o >= this.f876p && !R0()) {
                break;
            }
            char c11 = this.f2792n0[this.f875o];
            if (c11 < length3) {
                if (iArr2[c11] != 0) {
                    break;
                }
                this.f875o++;
                i12 = (i12 * 33) + c11;
                i11 = i22 + 1;
                cArrK[i22] = c11;
                if (i11 < cArrK.length) {
                    cArrK = nVar.j();
                    i22 = 0;
                } else {
                    i22 = i11;
                }
            } else {
                if (!Character.isJavaIdentifierPart(c11)) {
                    break;
                }
                this.f875o++;
                i12 = (i12 * 33) + c11;
                i11 = i22 + 1;
                cArrK[i22] = c11;
                if (i11 < cArrK.length) {
                }
            }
        }
        nVar.f3724i = i22;
        char[] cArrL = nVar.l();
        int i23 = nVar.f3720c;
        return bVar.c(i23 >= 0 ? i23 : 0, cArrL, nVar.o(), i12);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC3751l Q0(int i10) throws IOException {
        if (i10 != 39) {
            int i11 = f2789y0;
            if (i10 == 73) {
                V0(1, "Infinity");
                if ((this.f30593a & i11) != 0) {
                    return J0("Infinity", Double.POSITIVE_INFINITY);
                }
                h0("Non-standard token 'Infinity': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow");
                throw null;
            }
            if (i10 == 78) {
                V0(1, "NaN");
                if ((this.f30593a & i11) != 0) {
                    return J0("NaN", Double.NaN);
                }
                h0("Non-standard token 'NaN': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow");
                throw null;
            }
            if (i10 != 93) {
                if (i10 == 43) {
                    if (this.f875o >= this.f876p && !R0()) {
                        k0(EnumC3751l.VALUE_NUMBER_INT);
                        throw null;
                    }
                    char[] cArr = this.f2792n0;
                    int i12 = this.f875o;
                    this.f875o = i12 + 1;
                    return O0(cArr[i12], false, true);
                }
                if (i10 == 44) {
                    if (!this.f883x.f() && (this.f30593a & f2790z0) != 0) {
                        this.f875o--;
                        return EnumC3751l.VALUE_NULL;
                    }
                }
            } else if (this.f883x.d()) {
            }
        } else if ((this.f30593a & f2782A0) != 0) {
            n nVar = this.f858V;
            char[] cArrH = nVar.h();
            int i13 = nVar.f3724i;
            while (true) {
                if (this.f875o >= this.f876p && !R0()) {
                    EnumC3751l enumC3751l = EnumC3751l.NOT_AVAILABLE;
                    j0(": was expecting closing quote for a string value");
                    throw null;
                }
                char[] cArr2 = this.f2792n0;
                int i14 = this.f875o;
                this.f875o = i14 + 1;
                char cV0 = cArr2[i14];
                if (cV0 <= '\\') {
                    if (cV0 == '\\') {
                        cV0 = v0();
                    } else if (cV0 <= '\'') {
                        if (cV0 == '\'') {
                            nVar.f3724i = i13;
                            return EnumC3751l.VALUE_STRING;
                        }
                        if (cV0 < ' ') {
                            E0(cV0, "string value");
                        }
                    }
                }
                if (i13 >= cArrH.length) {
                    cArrH = nVar.j();
                    i13 = 0;
                }
                cArrH[i13] = cV0;
                i13++;
            }
        }
        if (!Character.isJavaIdentifierStart(i10)) {
            l0(i10, "expected a valid value ".concat(F0()));
            throw null;
        }
        g1("" + ((char) i10), F0());
        throw null;
    }

    public final boolean R0() throws IOException {
        Reader reader = this.f2791m0;
        if (reader != null) {
            char[] cArr = this.f2792n0;
            int i10 = reader.read(cArr, 0, cArr.length);
            if (i10 > 0) {
                int i11 = this.f876p;
                long j10 = i11;
                this.f877q += j10;
                this.f879s -= i11;
                this.f2798t0 -= j10;
                this.f875o = 0;
                this.f876p = i10;
                return true;
            }
            r0();
            if (i10 == 0) {
                throw new IOException("Reader returned 0 characters when trying to read " + this.f876p);
            }
        }
        return false;
    }

    public final void S0() throws IOException {
        if (R0()) {
            return;
        }
        i0();
        throw null;
    }

    public final void T0() throws IOException {
        int i10;
        char c6;
        int i11 = this.f875o;
        if (i11 + 4 < this.f876p) {
            char[] cArr = this.f2792n0;
            if (cArr[i11] == 'a' && cArr[i11 + 1] == 'l' && cArr[i11 + 2] == 's' && cArr[i11 + 3] == 'e' && ((c6 = cArr[(i10 = i11 + 4)]) < '0' || c6 == ']' || c6 == '}')) {
                this.f875o = i10;
                return;
            }
        }
        V0(1, "false");
    }

    public final void U0() throws IOException {
        int i10;
        char c6;
        int i11 = this.f875o;
        if (i11 + 3 < this.f876p) {
            char[] cArr = this.f2792n0;
            if (cArr[i11] == 'u' && cArr[i11 + 1] == 'l' && cArr[i11 + 2] == 'l' && ((c6 = cArr[(i10 = i11 + 3)]) < '0' || c6 == ']' || c6 == '}')) {
                this.f875o = i10;
                return;
            }
        }
        V0(1, "null");
    }

    public final void V0(int i10, String str) throws IOException {
        int i11;
        char c6;
        int length = str.length();
        if (this.f875o + length < this.f876p) {
            while (this.f2792n0[this.f875o] == str.charAt(i10)) {
                int i12 = this.f875o + 1;
                this.f875o = i12;
                i10++;
                if (i10 >= length) {
                    char c10 = this.f2792n0[i12];
                    if (c10 < '0' || c10 == ']' || c10 == '}' || !Character.isJavaIdentifierPart(c10)) {
                        return;
                    }
                    g1(str.substring(0, i10), F0());
                    throw null;
                }
            }
            g1(str.substring(0, i10), F0());
            throw null;
        }
        int length2 = str.length();
        do {
            if ((this.f875o >= this.f876p && !R0()) || this.f2792n0[this.f875o] != str.charAt(i10)) {
                g1(str.substring(0, i10), F0());
                throw null;
            }
            i11 = this.f875o + 1;
            this.f875o = i11;
            i10++;
        } while (i10 < length2);
        if ((i11 < this.f876p || R0()) && (c6 = this.f2792n0[this.f875o]) >= '0' && c6 != ']' && c6 != '}' && Character.isJavaIdentifierPart(c6)) {
            g1(str.substring(0, i10), F0());
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00aa  */
    @Override // z6.AbstractC3748i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String W() throws IOException {
        EnumC3751l enumC3751lD1;
        this.f863b0 = 0;
        EnumC3751l enumC3751l = this.f892c;
        EnumC3751l enumC3751l2 = EnumC3751l.FIELD_NAME;
        if (enumC3751l == enumC3751l2) {
            X0();
            return null;
        }
        if (this.f2797s0) {
            o1();
        }
        int iP1 = p1();
        if (iP1 < 0) {
            close();
            this.f892c = null;
            return null;
        }
        this.f862a0 = null;
        if (iP1 == 93 || iP1 == 125) {
            L0(iP1);
            return null;
        }
        if (this.f883x.k()) {
            iP1 = l1(iP1);
            if ((this.f30593a & f2787w0) != 0 && (iP1 == 93 || iP1 == 125)) {
                L0(iP1);
                return null;
            }
        }
        if (!this.f883x.e()) {
            r1();
            if (iP1 == 34) {
                this.f2797s0 = true;
                this.f892c = EnumC3751l.VALUE_STRING;
            } else if (iP1 == 91) {
                this.f883x = this.f883x.i(this.f881u, this.f882w);
                this.f892c = EnumC3751l.START_ARRAY;
            } else if (iP1 == 102) {
                V0(1, "false");
                this.f892c = EnumC3751l.VALUE_FALSE;
            } else if (iP1 == 110) {
                V0(1, "null");
                this.f892c = EnumC3751l.VALUE_NULL;
            } else if (iP1 == 116) {
                V0(1, com.xiaomi.onetrack.util.a.f20365i);
                this.f892c = EnumC3751l.VALUE_TRUE;
            } else if (iP1 != 123) {
                switch (iP1) {
                    case 44:
                        if (this.f883x.f() || (this.f30593a & f2790z0) == 0) {
                            this.f892c = Q0(iP1);
                        } else {
                            this.f875o--;
                            this.f892c = EnumC3751l.VALUE_NULL;
                        }
                        break;
                    case 45:
                        this.f892c = d1(true);
                        break;
                    case 46:
                        this.f892c = Z0(false);
                        break;
                    default:
                        switch (iP1) {
                            case 48:
                            case 49:
                            case 50:
                            case 51:
                            case 52:
                            case 53:
                            case 54:
                            case 55:
                            case 56:
                            case 57:
                                this.f892c = e1(iP1);
                                break;
                        }
                        break;
                }
            } else {
                this.f883x = this.f883x.j(this.f881u, this.f882w);
                this.f892c = EnumC3751l.START_OBJECT;
            }
            return null;
        }
        int i10 = this.f875o;
        this.f2798t0 = i10;
        this.f2799u0 = this.f878r;
        this.f2800v0 = i10 - this.f879s;
        String strA1 = iP1 == 34 ? a1() : P0(iP1);
        this.f883x.l(strA1);
        this.f892c = enumC3751l2;
        int iJ1 = j1();
        r1();
        if (iJ1 == 34) {
            this.f2797s0 = true;
            this.f884y = EnumC3751l.VALUE_STRING;
            return strA1;
        }
        if (iJ1 == 43) {
            enumC3751lD1 = e.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.b.a(this.f30593a) ? d1(false) : Q0(iJ1);
        } else if (iJ1 == 91) {
            enumC3751lD1 = EnumC3751l.START_ARRAY;
        } else if (iJ1 == 102) {
            T0();
            enumC3751lD1 = EnumC3751l.VALUE_FALSE;
        } else if (iJ1 == 110) {
            U0();
            enumC3751lD1 = EnumC3751l.VALUE_NULL;
        } else if (iJ1 == 116) {
            W0();
            enumC3751lD1 = EnumC3751l.VALUE_TRUE;
        } else if (iJ1 == 123) {
            enumC3751lD1 = EnumC3751l.START_OBJECT;
        } else if (iJ1 == 45) {
            enumC3751lD1 = d1(true);
        } else if (iJ1 != 46) {
            switch (iJ1) {
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    enumC3751lD1 = e1(iJ1);
                    break;
                default:
                    enumC3751lD1 = Q0(iJ1);
                    break;
            }
        } else {
            enumC3751lD1 = Z0(false);
        }
        this.f884y = enumC3751lD1;
        return strA1;
    }

    public final void W0() throws IOException {
        int i10;
        char c6;
        int i11 = this.f875o;
        if (i11 + 3 < this.f876p) {
            char[] cArr = this.f2792n0;
            if (cArr[i11] == 'r' && cArr[i11 + 1] == 'u' && cArr[i11 + 2] == 'e' && ((c6 = cArr[(i10 = i11 + 3)]) < '0' || c6 == ']' || c6 == '}')) {
                this.f875o = i10;
                return;
            }
        }
        V0(1, com.xiaomi.onetrack.util.a.f20365i);
    }

    @Override // z6.AbstractC3748i
    public final String X() throws IOException {
        if (this.f892c != EnumC3751l.FIELD_NAME) {
            if (Y() == EnumC3751l.VALUE_STRING) {
                return C();
            }
            return null;
        }
        this.f860Y = false;
        EnumC3751l enumC3751l = this.f884y;
        this.f884y = null;
        this.f892c = enumC3751l;
        if (enumC3751l == EnumC3751l.VALUE_STRING) {
            if (this.f2797s0) {
                this.f2797s0 = false;
                N0();
            }
            return this.f858V.g();
        }
        if (enumC3751l == EnumC3751l.START_ARRAY) {
            this.f883x = this.f883x.i(this.f881u, this.f882w);
        } else if (enumC3751l == EnumC3751l.START_OBJECT) {
            this.f883x = this.f883x.j(this.f881u, this.f882w);
        }
        return null;
    }

    public final EnumC3751l X0() {
        this.f860Y = false;
        EnumC3751l enumC3751l = this.f884y;
        this.f884y = null;
        if (enumC3751l == EnumC3751l.START_ARRAY) {
            this.f883x = this.f883x.i(this.f881u, this.f882w);
        } else if (enumC3751l == EnumC3751l.START_OBJECT) {
            this.f883x = this.f883x.j(this.f881u, this.f882w);
        }
        this.f892c = enumC3751l;
        return enumC3751l;
    }

    @Override // z6.AbstractC3748i
    public final EnumC3751l Y() throws IOException {
        EnumC3751l enumC3751lD1;
        EnumC3751l enumC3751l = this.f892c;
        EnumC3751l enumC3751l2 = EnumC3751l.FIELD_NAME;
        if (enumC3751l == enumC3751l2) {
            return X0();
        }
        this.f863b0 = 0;
        if (this.f2797s0) {
            o1();
        }
        int iP1 = p1();
        if (iP1 < 0) {
            close();
            this.f892c = null;
            return null;
        }
        this.f862a0 = null;
        if (iP1 == 93 || iP1 == 125) {
            L0(iP1);
            return this.f892c;
        }
        if (this.f883x.k()) {
            iP1 = l1(iP1);
            if ((this.f30593a & f2787w0) != 0 && (iP1 == 93 || iP1 == 125)) {
                L0(iP1);
                return this.f892c;
            }
        }
        boolean zE = this.f883x.e();
        if (zE) {
            int i10 = this.f875o;
            this.f2798t0 = i10;
            this.f2799u0 = this.f878r;
            this.f2800v0 = i10 - this.f879s;
            this.f883x.l(iP1 == 34 ? a1() : P0(iP1));
            this.f892c = enumC3751l2;
            iP1 = j1();
        }
        r1();
        if (iP1 == 34) {
            this.f2797s0 = true;
            enumC3751lD1 = EnumC3751l.VALUE_STRING;
        } else if (iP1 == 43) {
            enumC3751lD1 = e.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.b.a(this.f30593a) ? d1(false) : Q0(iP1);
        } else if (iP1 == 91) {
            if (!zE) {
                this.f883x = this.f883x.i(this.f881u, this.f882w);
            }
            enumC3751lD1 = EnumC3751l.START_ARRAY;
        } else if (iP1 == 102) {
            T0();
            enumC3751lD1 = EnumC3751l.VALUE_FALSE;
        } else if (iP1 == 110) {
            U0();
            enumC3751lD1 = EnumC3751l.VALUE_NULL;
        } else if (iP1 == 116) {
            W0();
            enumC3751lD1 = EnumC3751l.VALUE_TRUE;
        } else if (iP1 == 123) {
            if (!zE) {
                this.f883x = this.f883x.j(this.f881u, this.f882w);
            }
            enumC3751lD1 = EnumC3751l.START_OBJECT;
        } else {
            if (iP1 == 125) {
                l0(iP1, "expected a value");
                throw null;
            }
            if (iP1 == 45) {
                enumC3751lD1 = d1(true);
            } else if (iP1 != 46) {
                switch (iP1) {
                    case 48:
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                        enumC3751lD1 = e1(iP1);
                        break;
                    default:
                        enumC3751lD1 = Q0(iP1);
                        break;
                }
            } else {
                enumC3751lD1 = Z0(false);
            }
        }
        if (zE) {
            this.f884y = enumC3751lD1;
            return this.f892c;
        }
        this.f892c = enumC3751lD1;
        return enumC3751lD1;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r9v0 ??, r9v1 ??, r9v13 ??, r9v9 ??, r9v5 ??, r9v4 ??, r9v3 ??, r9v8 ??, r9v7 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public final z6.EnumC3751l Y0(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r9v0 ??, r9v1 ??, r9v13 ??, r9v9 ??, r9v5 ??, r9v4 ??, r9v3 ??, r9v8 ??, r9v7 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:407)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    @Override // z6.AbstractC3748i
    public final int Z(C3740a c3740a, b7.h hVar) throws IOException {
        if (!this.f2797s0 || this.f892c != EnumC3751l.VALUE_STRING) {
            byte[] bArrH = h(c3740a);
            hVar.write(bArrH);
            return bArrH.length;
        }
        C6.c cVar = this.f873m;
        C6.c.a(cVar.f1679g);
        byte[] bArrA = cVar.e.a(3);
        cVar.f1679g = bArrA;
        try {
            return f1(c3740a, hVar, bArrA);
        } finally {
            cVar.b(bArrA);
        }
    }

    public final EnumC3751l Z0(boolean z4) throws IOException {
        if (!e.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.b.a(this.f30593a)) {
            return Q0(46);
        }
        int i10 = this.f875o;
        int i11 = i10 - 1;
        if (z4) {
            i11 = i10 - 2;
        }
        return Y0(46, i11, i10, 0, z4);
    }

    public final String a1() throws IOException {
        int i10 = this.f875o;
        int i11 = this.f2796r0;
        while (true) {
            if (i10 >= this.f876p) {
                break;
            }
            char[] cArr = this.f2792n0;
            char c6 = cArr[i10];
            int[] iArr = f2786E0;
            if (c6 >= iArr.length || iArr[c6] == 0) {
                i11 = (i11 * 33) + c6;
                i10++;
            } else if (c6 == '\"') {
                int i12 = this.f875o;
                this.f875o = i10 + 1;
                return this.f2795q0.c(i12, cArr, i10 - i12, i11);
            }
        }
        int i13 = this.f875o;
        this.f875o = i10;
        return b1(i13, i11, 34);
    }

    public final String b1(int i10, int i11, int i12) throws IOException {
        char[] cArr = this.f2792n0;
        int i13 = this.f875o - i10;
        n nVar = this.f858V;
        nVar.n(cArr, i10, i13);
        char[] cArrK = nVar.k();
        int i14 = nVar.f3724i;
        while (true) {
            if (this.f875o >= this.f876p && !R0()) {
                EnumC3751l enumC3751l = EnumC3751l.NOT_AVAILABLE;
                j0(" in field name");
                throw null;
            }
            char[] cArr2 = this.f2792n0;
            int i15 = this.f875o;
            this.f875o = i15 + 1;
            char cV0 = cArr2[i15];
            if (cV0 <= '\\') {
                if (cV0 == '\\') {
                    cV0 = v0();
                } else if (cV0 <= i12) {
                    if (cV0 == i12) {
                        nVar.f3724i = i14;
                        char[] cArrL = nVar.l();
                        int i16 = nVar.f3720c;
                        return this.f2795q0.c(i16 >= 0 ? i16 : 0, cArrL, nVar.o(), i11);
                    }
                    if (cV0 < ' ') {
                        E0(cV0, "name");
                    }
                }
            }
            i11 = (i11 * 33) + cV0;
            int i17 = i14 + 1;
            cArrK[i14] = cV0;
            if (i17 >= cArrK.length) {
                cArrK = nVar.j();
                i14 = 0;
            } else {
                i14 = i17;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0053 A[EDGE_INSN: B:25:0x0053->B:47:0x008f BREAK  A[LOOP:0: B:34:0x006c->B:149:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC3751l c1(int i10, boolean z4) throws IOException {
        int i11;
        char cT1;
        boolean z7;
        int i12;
        char cT12;
        char cT13;
        int i13;
        char c6;
        this.f875o = z4 ? i10 + 1 : i10;
        n nVar = this.f858V;
        char[] cArrH = nVar.h();
        if (z4) {
            cArrH[0] = NameUtil.HYPHEN;
            i11 = 1;
        } else {
            i11 = 0;
        }
        int i14 = this.f875o;
        if (i14 < this.f876p) {
            char[] cArr = this.f2792n0;
            this.f875o = i14 + 1;
            cT1 = cArr[i14];
        } else {
            EnumC3751l enumC3751l = EnumC3751l.NOT_AVAILABLE;
            cT1 = t1("No digit following minus sign");
        }
        if (cT1 == '0') {
            int i15 = this.f875o;
            int i16 = this.f876p;
            if ((i15 >= i16 || ((c6 = this.f2792n0[i15]) >= '0' && c6 <= '9')) && (i15 < i16 || R0())) {
                char[] cArr2 = this.f2792n0;
                int i17 = this.f875o;
                cT1 = cArr2[i17];
                if (cT1 < '0' || cT1 > '9') {
                    cT1 = '0';
                    break;
                }
                if ((this.f30593a & f2788x0) == 0) {
                    h0("Invalid numeric value: Leading zeroes not allowed");
                    throw null;
                }
                this.f875o = i17 + 1;
                if (cT1 == '0') {
                    do {
                        if (this.f875o >= this.f876p && !R0()) {
                            break;
                        }
                        char[] cArr3 = this.f2792n0;
                        int i18 = this.f875o;
                        cT1 = cArr3[i18];
                        if (cT1 < '0' || cT1 > '9') {
                            cT1 = '0';
                            break;
                        }
                        this.f875o = i18 + 1;
                    } while (cT1 == '0');
                }
            }
        }
        int i19 = 0;
        while (cT1 >= '0' && cT1 <= '9') {
            i19++;
            if (i11 >= cArrH.length) {
                cArrH = nVar.j();
                i11 = 0;
            }
            int i20 = i11 + 1;
            cArrH[i11] = cT1;
            if (this.f875o >= this.f876p && !R0()) {
                cT1 = 0;
                i11 = i20;
                z7 = true;
                break;
            }
            char[] cArr4 = this.f2792n0;
            int i21 = this.f875o;
            this.f875o = i21 + 1;
            cT1 = cArr4[i21];
            i11 = i20;
        }
        z7 = false;
        if (i19 == 0 && !e.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.b.a(this.f30593a)) {
            return O0(cT1, z4, false);
        }
        if (cT1 == '.') {
            if (i11 >= cArrH.length) {
                cArrH = nVar.j();
                i11 = 0;
            }
            cArrH[i11] = cT1;
            i11++;
            i12 = 0;
            while (true) {
                if (this.f875o >= this.f876p && !R0()) {
                    z7 = true;
                    break;
                }
                char[] cArr5 = this.f2792n0;
                int i22 = this.f875o;
                this.f875o = i22 + 1;
                cT1 = cArr5[i22];
                if (cT1 < '0' || cT1 > '9') {
                    break;
                }
                i12++;
                if (i11 >= cArrH.length) {
                    cArrH = nVar.j();
                    i11 = 0;
                }
                cArrH[i11] = cT1;
                i11++;
            }
            if (i12 == 0 && !e.ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS.b.a(this.f30593a)) {
                m0(cT1, "Decimal point not followed by a digit");
                throw null;
            }
        } else {
            i12 = -1;
        }
        if (cT1 == 'e' || cT1 == 'E') {
            if (i11 >= cArrH.length) {
                cArrH = nVar.j();
                i11 = 0;
            }
            int i23 = i11 + 1;
            cArrH[i11] = cT1;
            int i24 = this.f875o;
            if (i24 < this.f876p) {
                char[] cArr6 = this.f2792n0;
                this.f875o = i24 + 1;
                cT12 = cArr6[i24];
            } else {
                EnumC3751l enumC3751l2 = EnumC3751l.NOT_AVAILABLE;
                cT12 = t1("expected a digit for number exponent");
            }
            if (cT12 == '-' || cT12 == '+') {
                if (i23 >= cArrH.length) {
                    cArrH = nVar.j();
                    i23 = 0;
                }
                int i25 = i23 + 1;
                cArrH[i23] = cT12;
                int i26 = this.f875o;
                if (i26 < this.f876p) {
                    char[] cArr7 = this.f2792n0;
                    this.f875o = i26 + 1;
                    cT13 = cArr7[i26];
                } else {
                    EnumC3751l enumC3751l3 = EnumC3751l.NOT_AVAILABLE;
                    cT13 = t1("expected a digit for number exponent");
                }
                cT1 = cT13;
                i23 = i25;
            } else {
                cT1 = cT12;
            }
            int i27 = 0;
            while (cT1 <= '9' && cT1 >= '0') {
                i27++;
                if (i23 >= cArrH.length) {
                    cArrH = nVar.j();
                    i23 = 0;
                }
                i11 = i23 + 1;
                cArrH[i23] = cT1;
                if (this.f875o >= this.f876p && !R0()) {
                    z7 = true;
                    break;
                }
                char[] cArr8 = this.f2792n0;
                int i28 = this.f875o;
                this.f875o = i28 + 1;
                cT1 = cArr8[i28];
                i23 = i11;
            }
            i11 = i23;
            i13 = i27;
            if (i13 == 0) {
                m0(cT1, "Exponent indicator not followed by a digit");
                throw null;
            }
        } else {
            i13 = -1;
        }
        if (!z7) {
            this.f875o--;
            if (this.f883x.f()) {
                s1(cT1);
            }
        }
        nVar.f3724i = i11;
        if (i12 < 0 && i13 < 0) {
            return K0(i19, z4);
        }
        this.f871j0 = z4;
        this.f872k0 = i19;
        this.f863b0 = 0;
        return EnumC3751l.VALUE_NUMBER_FLOAT;
    }

    public final EnumC3751l d1(boolean z4) throws IOException {
        int i10 = this.f875o;
        int i11 = z4 ? i10 - 1 : i10;
        int i12 = this.f876p;
        if (i10 >= i12) {
            return c1(i11, z4);
        }
        int i13 = i10 + 1;
        char c6 = this.f2792n0[i10];
        if (c6 > '9' || c6 < '0') {
            this.f875o = i13;
            return c6 == '.' ? Z0(z4) : O0(c6, z4, true);
        }
        if (c6 == '0') {
            return c1(i11, z4);
        }
        int i14 = 1;
        while (i13 < i12) {
            int i15 = i13 + 1;
            char c10 = this.f2792n0[i13];
            if (c10 < '0' || c10 > '9') {
                if (c10 == '.' || c10 == 'e' || c10 == 'E') {
                    this.f875o = i15;
                    return Y0(c10, i11, i15, i14, z4);
                }
                this.f875o = i13;
                if (this.f883x.f()) {
                    s1(c10);
                }
                this.f858V.n(this.f2792n0, i11, i13 - i11);
                return K0(i14, z4);
            }
            i14++;
            i13 = i15;
        }
        return c1(i11, z4);
    }

    public final EnumC3751l e1(int i10) throws IOException {
        int i11 = this.f875o;
        int i12 = i11 - 1;
        int i13 = this.f876p;
        if (i10 == 48) {
            return c1(i12, false);
        }
        int i14 = 1;
        while (i11 < i13) {
            int i15 = i11 + 1;
            char c6 = this.f2792n0[i11];
            if (c6 < '0' || c6 > '9') {
                if (c6 == '.' || c6 == 'e' || c6 == 'E') {
                    this.f875o = i15;
                    return Y0(c6, i12, i15, i14, false);
                }
                this.f875o = i11;
                if (this.f883x.f()) {
                    s1(c6);
                }
                this.f858V.n(this.f2792n0, i12, i11 - i12);
                return K0(i14, false);
            }
            i14++;
            i11 = i15;
        }
        this.f875o = i12;
        return c1(i12, false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r18v0, resolved type: b7.h */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f1(C3740a c3740a, b7.h hVar, byte[] bArr) throws IOException {
        char c6;
        int i10;
        int iC;
        int iC2;
        int iC3;
        ?? r52;
        char c10 = 3;
        int length = bArr.length - 3;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (this.f875o >= this.f876p) {
                S0();
            }
            char[] cArr = this.f2792n0;
            int i14 = this.f875o;
            this.f875o = i14 + 1;
            char c11 = cArr[i14];
            if (c11 > ' ') {
                int iC4 = c3740a.c(c11);
                if (iC4 >= 0) {
                    if (i12 > length) {
                        i13 += i12;
                        hVar.write(bArr, i11, i12);
                        i12 = i11;
                    }
                    if (this.f875o >= this.f876p) {
                        S0();
                    }
                    char[] cArr2 = this.f2792n0;
                    int i15 = this.f875o;
                    this.f875o = i15 + 1;
                    char c12 = cArr2[i15];
                    iC = c3740a.c(c12);
                    if (iC < 0) {
                        iC = t0(c3740a, c12, 1);
                    }
                    int i16 = (iC4 << 6) | iC;
                    if (this.f875o >= this.f876p) {
                        S0();
                    }
                    char[] cArr3 = this.f2792n0;
                    int i17 = this.f875o;
                    this.f875o = i17 + 1;
                    char c13 = cArr3[i17];
                    iC2 = c3740a.c(c13);
                    boolean z4 = c3740a.f30563g;
                    if (iC2 < 0) {
                        if (iC2 != -2) {
                            if (c13 == '\"') {
                                int i18 = i12 + 1;
                                bArr[i12] = (byte) (i16 >> 4);
                                if (z4) {
                                    this.f875o--;
                                    h0(c3740a.h());
                                    throw null;
                                }
                                i12 = i18;
                            } else {
                                iC2 = t0(c3740a, c13, 2);
                            }
                        }
                        if (iC2 == -2) {
                            if (this.f875o >= this.f876p) {
                                S0();
                            }
                            char[] cArr4 = this.f2792n0;
                            int i19 = this.f875o;
                            this.f875o = i19 + 1;
                            char c14 = cArr4[i19];
                            char c15 = c3740a.e;
                            if (c14 != c15 && t0(c3740a, c14, 3) != -2) {
                                throw A6.b.I0(c3740a, c14, 3, "expected padding character '" + c15 + "'");
                            }
                            bArr[i12] = (byte) (i16 >> 4);
                            i12++;
                            c10 = 3;
                            i11 = 0;
                        }
                    }
                    int i20 = (i16 << 6) | iC2;
                    if (this.f875o >= this.f876p) {
                        S0();
                    }
                    char[] cArr5 = this.f2792n0;
                    int i21 = this.f875o;
                    this.f875o = i21 + 1;
                    char c16 = cArr5[i21];
                    iC3 = c3740a.c(c16);
                    if (iC3 >= 0) {
                        if (iC3 == -2) {
                            i10 = 0;
                            c6 = 3;
                        } else if (c16 == '\"') {
                            int i22 = i12 + 1;
                            bArr[i12] = (byte) (i20 >> 10);
                            i12 += 2;
                            bArr[i22] = (byte) (i20 >> 2);
                            if (z4) {
                                this.f875o--;
                                h0(c3740a.h());
                                throw null;
                            }
                        } else {
                            i10 = 0;
                            c6 = 3;
                            iC3 = t0(c3740a, c16, 3);
                        }
                        if (iC3 == -2) {
                            int i23 = i12 + 1;
                            bArr[i12] = (byte) (i20 >> 10);
                            i12 += 2;
                            bArr[i23] = (byte) (i20 >> 2);
                        }
                        i11 = i10;
                        c10 = c6;
                    } else {
                        i10 = 0;
                        c6 = 3;
                    }
                    int i24 = (i20 << 6) | iC3;
                    bArr[i12] = (byte) (i24 >> 16);
                    int i25 = i12 + 2;
                    bArr[i12 + 1] = (byte) (i24 >> 8);
                    i12 += 3;
                    bArr[i25] = (byte) i24;
                    i11 = i10;
                    c10 = c6;
                } else {
                    if (c11 == '\"') {
                        r52 = i11;
                        break;
                    }
                    iC4 = t0(c3740a, c11, i11);
                    if (iC4 < 0) {
                    }
                    if (i12 > length) {
                    }
                    if (this.f875o >= this.f876p) {
                    }
                    char[] cArr22 = this.f2792n0;
                    int i152 = this.f875o;
                    this.f875o = i152 + 1;
                    char c122 = cArr22[i152];
                    iC = c3740a.c(c122);
                    if (iC < 0) {
                    }
                    int i162 = (iC4 << 6) | iC;
                    if (this.f875o >= this.f876p) {
                    }
                    char[] cArr32 = this.f2792n0;
                    int i172 = this.f875o;
                    this.f875o = i172 + 1;
                    char c132 = cArr32[i172];
                    iC2 = c3740a.c(c132);
                    boolean z42 = c3740a.f30563g;
                    if (iC2 < 0) {
                    }
                    int i202 = (i162 << 6) | iC2;
                    if (this.f875o >= this.f876p) {
                    }
                    char[] cArr52 = this.f2792n0;
                    int i212 = this.f875o;
                    this.f875o = i212 + 1;
                    char c162 = cArr52[i212];
                    iC3 = c3740a.c(c162);
                    if (iC3 >= 0) {
                    }
                    int i242 = (i202 << 6) | iC3;
                    bArr[i12] = (byte) (i242 >> 16);
                    int i252 = i12 + 2;
                    bArr[i12 + 1] = (byte) (i242 >> 8);
                    i12 += 3;
                    bArr[i252] = (byte) i242;
                    i11 = i10;
                    c10 = c6;
                }
            }
            c6 = c10;
            i10 = i11;
            i11 = i10;
            c10 = c6;
        }
        r52 = 0;
        this.f2797s0 = r52;
        if (i12 <= 0) {
            return i13;
        }
        int i26 = i13 + i12;
        hVar.write(bArr, r52, i12);
        return i26;
    }

    public final void g1(String str, String str2) throws IOException {
        StringBuilder sb2 = new StringBuilder(str);
        while (true) {
            if (this.f875o >= this.f876p && !R0()) {
                break;
            }
            char c6 = this.f2792n0[this.f875o];
            if (!Character.isJavaIdentifierPart(c6)) {
                break;
            }
            this.f875o++;
            sb2.append(c6);
            if (sb2.length() >= 256) {
                sb2.append("...");
                break;
            }
        }
        throw new C3747h(this, "Unrecognized token '" + ((Object) sb2) + "': was expecting " + str2);
    }

    @Override // z6.AbstractC3748i
    public final byte[] h(C3740a c3740a) throws IOException {
        byte[] bArr;
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l == EnumC3751l.VALUE_EMBEDDED_OBJECT && (bArr = this.f862a0) != null) {
            return bArr;
        }
        if (enumC3751l != EnumC3751l.VALUE_STRING) {
            h0("Current token (" + this.f892c + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
            throw null;
        }
        if (this.f2797s0) {
            try {
                this.f862a0 = M0(c3740a);
                this.f2797s0 = false;
            } catch (IllegalArgumentException e) {
                throw new C3747h(this, "Failed to decode VALUE_STRING as base64 (" + c3740a + "): " + e.getMessage());
            }
        } else if (this.f862a0 == null) {
            I6.c cVarY0 = y0();
            try {
                c3740a.b(C(), cVarY0);
                this.f862a0 = cVarY0.f();
            } catch (IllegalArgumentException e2) {
                h0(e2.getMessage());
                throw null;
            }
        }
        return this.f862a0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h1() throws IOException {
        while (true) {
            if (this.f875o >= this.f876p && !R0()) {
                throw new C3747h(this, "Unexpected end-of-input within/between " + this.f883x.h() + " entries");
            }
            char[] cArr = this.f2792n0;
            int i10 = this.f875o;
            int i11 = i10 + 1;
            this.f875o = i11;
            char c6 = cArr[i10];
            if (c6 > ' ') {
                if (c6 == '/') {
                    m1();
                } else {
                    if (c6 != '#' || (this.f30593a & f2785D0) == 0) {
                        break;
                    }
                    n1();
                }
            } else if (c6 >= ' ') {
                continue;
            } else if (c6 == '\n') {
                this.f878r++;
                this.f879s = i11;
            } else if (c6 == '\r') {
                i1();
            } else if (c6 != '\t') {
                n0(c6);
                throw null;
            }
        }
    }

    public final void i1() throws IOException {
        if (this.f875o < this.f876p || R0()) {
            char[] cArr = this.f2792n0;
            int i10 = this.f875o;
            if (cArr[i10] == '\n') {
                this.f875o = i10 + 1;
            }
        }
        this.f878r++;
        this.f879s = this.f875o;
    }

    public final int j1() throws IOException {
        int i10 = this.f875o;
        if (i10 + 4 >= this.f876p) {
            return k1(false);
        }
        char[] cArr = this.f2792n0;
        char c6 = cArr[i10];
        if (c6 == ':') {
            int i11 = i10 + 1;
            this.f875o = i11;
            char c10 = cArr[i11];
            if (c10 > ' ') {
                if (c10 == '/' || c10 == '#') {
                    return k1(true);
                }
                this.f875o = i10 + 2;
                return c10;
            }
            if (c10 == ' ' || c10 == '\t') {
                int i12 = i10 + 2;
                this.f875o = i12;
                char c11 = cArr[i12];
                if (c11 > ' ') {
                    if (c11 == '/' || c11 == '#') {
                        return k1(true);
                    }
                    this.f875o = i10 + 3;
                    return c11;
                }
            }
            return k1(true);
        }
        if (c6 == ' ' || c6 == '\t') {
            int i13 = i10 + 1;
            this.f875o = i13;
            c6 = cArr[i13];
        }
        if (c6 != ':') {
            return k1(false);
        }
        int i14 = this.f875o;
        int i15 = i14 + 1;
        this.f875o = i15;
        char c12 = cArr[i15];
        if (c12 > ' ') {
            if (c12 == '/' || c12 == '#') {
                return k1(true);
            }
            this.f875o = i14 + 2;
            return c12;
        }
        if (c12 == ' ' || c12 == '\t') {
            int i16 = i14 + 2;
            this.f875o = i16;
            char c13 = cArr[i16];
            if (c13 > ' ') {
                if (c13 == '/' || c13 == '#') {
                    return k1(true);
                }
                this.f875o = i14 + 3;
                return c13;
            }
        }
        return k1(true);
    }

    @Override // z6.AbstractC3748i
    public final AbstractC3752m k() {
        return this.f2794p0;
    }

    public final int k1(boolean z4) throws IOException {
        while (true) {
            if (this.f875o >= this.f876p && !R0()) {
                j0(" within/between " + this.f883x.h() + " entries");
                throw null;
            }
            char[] cArr = this.f2792n0;
            int i10 = this.f875o;
            int i11 = i10 + 1;
            this.f875o = i11;
            char c6 = cArr[i10];
            if (c6 > ' ') {
                if (c6 == '/') {
                    m1();
                } else if (c6 == '#' && (this.f30593a & f2785D0) != 0) {
                    n1();
                } else {
                    if (z4) {
                        return c6;
                    }
                    if (c6 != ':') {
                        l0(c6, "was expecting a colon to separate field name and value");
                        throw null;
                    }
                    z4 = true;
                }
            } else if (c6 >= ' ') {
                continue;
            } else if (c6 == '\n') {
                this.f878r++;
                this.f879s = i11;
            } else if (c6 == '\r') {
                i1();
            } else if (c6 != '\t') {
                n0(c6);
                throw null;
            }
        }
    }

    @Override // z6.AbstractC3748i
    public final C3746g l() {
        int i10 = (this.f875o - this.f879s) + 1;
        return new C3746g(s0(), -1L, ((long) this.f875o) + this.f877q, this.f878r, i10);
    }

    public final int l1(int i10) throws IOException {
        if (i10 != 44) {
            l0(i10, "was expecting comma to separate " + this.f883x.h() + " entries");
            throw null;
        }
        while (true) {
            int i11 = this.f875o;
            if (i11 >= this.f876p) {
                return h1();
            }
            char[] cArr = this.f2792n0;
            int i12 = i11 + 1;
            this.f875o = i12;
            char c6 = cArr[i11];
            if (c6 > ' ') {
                if (c6 != '/' && c6 != '#') {
                    return c6;
                }
                this.f875o = i11;
                return h1();
            }
            if (c6 < ' ') {
                if (c6 == '\n') {
                    this.f878r++;
                    this.f879s = i12;
                } else if (c6 == '\r') {
                    i1();
                } else if (c6 != '\t') {
                    n0(c6);
                    throw null;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
    
        j0(" in a comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0059, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1() throws IOException {
        if ((this.f30593a & f2784C0) == 0) {
            l0(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
            throw null;
        }
        if (this.f875o >= this.f876p && !R0()) {
            j0(" in a comment");
            throw null;
        }
        char[] cArr = this.f2792n0;
        int i10 = this.f875o;
        this.f875o = i10 + 1;
        char c6 = cArr[i10];
        if (c6 == '/') {
            n1();
            return;
        }
        if (c6 != '*') {
            l0(c6, "was expecting either '*' or '/' for a comment");
            throw null;
        }
        while (true) {
            if (this.f875o >= this.f876p && !R0()) {
                break;
            }
            char[] cArr2 = this.f2792n0;
            int i11 = this.f875o;
            int i12 = i11 + 1;
            this.f875o = i12;
            char c10 = cArr2[i11];
            if (c10 <= '*') {
                if (c10 == '*') {
                    if (i12 >= this.f876p && !R0()) {
                        break;
                    }
                    char[] cArr3 = this.f2792n0;
                    int i13 = this.f875o;
                    if (cArr3[i13] == '/') {
                        this.f875o = i13 + 1;
                        return;
                    }
                } else if (c10 >= ' ') {
                    continue;
                } else if (c10 == '\n') {
                    this.f878r++;
                    this.f879s = i12;
                } else if (c10 == '\r') {
                    i1();
                } else if (c10 != '\t') {
                    n0(c10);
                    throw null;
                }
            }
        }
    }

    public final void n1() throws IOException {
        while (true) {
            if (this.f875o >= this.f876p && !R0()) {
                return;
            }
            char[] cArr = this.f2792n0;
            int i10 = this.f875o;
            int i11 = i10 + 1;
            this.f875o = i11;
            char c6 = cArr[i10];
            if (c6 < ' ') {
                if (c6 == '\n') {
                    this.f878r++;
                    this.f879s = i11;
                    return;
                } else if (c6 == '\r') {
                    i1();
                    return;
                } else if (c6 != '\t') {
                    n0(c6);
                    throw null;
                }
            }
        }
    }

    public final void o1() throws IOException {
        this.f2797s0 = false;
        int i10 = this.f875o;
        int i11 = this.f876p;
        char[] cArr = this.f2792n0;
        while (true) {
            if (i10 >= i11) {
                this.f875o = i10;
                if (!R0()) {
                    EnumC3751l enumC3751l = EnumC3751l.NOT_AVAILABLE;
                    j0(": was expecting closing quote for a string value");
                    throw null;
                }
                i10 = this.f875o;
                i11 = this.f876p;
            }
            int i12 = i10 + 1;
            char c6 = cArr[i10];
            if (c6 <= '\\') {
                if (c6 == '\\') {
                    this.f875o = i12;
                    v0();
                    i10 = this.f875o;
                    i11 = this.f876p;
                } else if (c6 <= '\"') {
                    if (c6 == '\"') {
                        this.f875o = i12;
                        return;
                    } else if (c6 < ' ') {
                        this.f875o = i12;
                        E0(c6, "string value");
                    }
                }
            }
            i10 = i12;
        }
    }

    public final int p1() throws IOException {
        if (this.f875o >= this.f876p && !R0()) {
            e0();
            return -1;
        }
        char[] cArr = this.f2792n0;
        int i10 = this.f875o;
        int i11 = i10 + 1;
        this.f875o = i11;
        char c6 = cArr[i10];
        if (c6 > ' ') {
            if (c6 != '/' && c6 != '#') {
                return c6;
            }
            this.f875o = i10;
            return q1();
        }
        if (c6 != ' ') {
            if (c6 == '\n') {
                this.f878r++;
                this.f879s = i11;
            } else if (c6 == '\r') {
                i1();
            } else if (c6 != '\t') {
                n0(c6);
                throw null;
            }
        }
        while (true) {
            int i12 = this.f875o;
            if (i12 >= this.f876p) {
                return q1();
            }
            char[] cArr2 = this.f2792n0;
            int i13 = i12 + 1;
            this.f875o = i13;
            char c10 = cArr2[i12];
            if (c10 > ' ') {
                if (c10 != '/' && c10 != '#') {
                    return c10;
                }
                this.f875o = i12;
                return q1();
            }
            if (c10 != ' ') {
                if (c10 == '\n') {
                    this.f878r++;
                    this.f879s = i13;
                } else if (c10 == '\r') {
                    i1();
                } else if (c10 != '\t') {
                    n0(c10);
                    throw null;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int q1() throws IOException {
        while (true) {
            if (this.f875o >= this.f876p && !R0()) {
                e0();
                return -1;
            }
            char[] cArr = this.f2792n0;
            int i10 = this.f875o;
            int i11 = i10 + 1;
            this.f875o = i11;
            char c6 = cArr[i10];
            if (c6 > ' ') {
                if (c6 == '/') {
                    m1();
                } else {
                    if (c6 != '#' || (this.f30593a & f2785D0) == 0) {
                        break;
                    }
                    n1();
                }
            } else if (c6 == ' ') {
                continue;
            } else if (c6 == '\n') {
                this.f878r++;
                this.f879s = i11;
            } else if (c6 == '\r') {
                i1();
            } else if (c6 != '\t') {
                n0(c6);
                throw null;
            }
        }
    }

    @Override // A6.b
    public final void r0() throws IOException {
        if (this.f2791m0 != null) {
            if (this.f873m.d || AbstractC3748i.a.AUTO_CLOSE_SOURCE.a(this.f30593a)) {
                this.f2791m0.close();
            }
            this.f2791m0 = null;
        }
    }

    public final void r1() {
        int i10 = this.f875o;
        this.f880t = this.f877q + ((long) i10);
        this.f881u = this.f878r;
        this.f882w = i10 - this.f879s;
    }

    public final void s1(int i10) throws IOException {
        int i11 = this.f875o;
        int i12 = i11 + 1;
        this.f875o = i12;
        if (i10 != 9) {
            if (i10 == 10) {
                this.f878r++;
                this.f879s = i12;
            } else if (i10 == 13) {
                this.f875o = i11;
            } else {
                if (i10 == 32) {
                    return;
                }
                l0(i10, "Expected space separating root-level values");
                throw null;
            }
        }
    }

    public final char t1(String str) throws IOException {
        if (this.f875o >= this.f876p && !R0()) {
            j0(str);
            throw null;
        }
        char[] cArr = this.f2792n0;
        int i10 = this.f875o;
        this.f875o = i10 + 1;
        return cArr[i10];
    }

    @Override // A6.b
    public final char v0() throws IOException {
        if (this.f875o >= this.f876p && !R0()) {
            EnumC3751l enumC3751l = EnumC3751l.NOT_AVAILABLE;
            j0(" in character escape sequence");
            throw null;
        }
        char[] cArr = this.f2792n0;
        int i10 = this.f875o;
        this.f875o = i10 + 1;
        char c6 = cArr[i10];
        if (c6 == '\"' || c6 == '/' || c6 == '\\') {
            return c6;
        }
        if (c6 == 'b') {
            return '\b';
        }
        if (c6 == 'f') {
            return '\f';
        }
        if (c6 == 'n') {
            return '\n';
        }
        if (c6 == 'r') {
            return '\r';
        }
        if (c6 == 't') {
            return '\t';
        }
        if (c6 != 'u') {
            z0(c6);
            return c6;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            if (this.f875o >= this.f876p && !R0()) {
                EnumC3751l enumC3751l2 = EnumC3751l.NOT_AVAILABLE;
                j0(" in character escape sequence");
                throw null;
            }
            char[] cArr2 = this.f2792n0;
            int i13 = this.f875o;
            this.f875o = i13 + 1;
            char c10 = cArr2[i13];
            int i14 = C6.a.f1672k[c10 & 255];
            if (i14 < 0) {
                l0(c10, "expected a hex-digit for character escape sequence");
                throw null;
            }
            i11 = (i11 << 4) | i14;
        }
        return (char) i11;
    }

    public g(C6.c cVar, int i10, Reader reader, AbstractC3752m abstractC3752m, G6.b bVar) {
        super(cVar, i10);
        this.f2791m0 = reader;
        C6.c.a(cVar.f1680h);
        char[] cArrB = cVar.e.b(0, 0);
        cVar.f1680h = cArrB;
        this.f2792n0 = cArrB;
        this.f875o = 0;
        this.f876p = 0;
        this.f2794p0 = abstractC3752m;
        this.f2795q0 = bVar;
        this.f2796r0 = bVar.f3050c;
        this.f2793o0 = true;
    }
}
