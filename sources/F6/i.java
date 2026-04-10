package F6;

import C6.a;
import C6.j;
import I6.p;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import org.apache.xmlbeans.impl.common.NameUtil;
import z6.AbstractC3745f;
import z6.AbstractC3752m;
import z6.C3740a;
import z6.InterfaceC3753n;
import z6.InterfaceC3754o;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends c {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final char[] f2821u = C6.a.a(true);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final char[] f2822w = C6.a.a(false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Writer f2823n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final char f2824o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public char[] f2825p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2826q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2827r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f2828s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public char[] f2829t;

    public i(C6.c cVar, int i10, AbstractC3752m abstractC3752m, Writer writer, char c6) {
        super(cVar, i10, abstractC3752m);
        this.f2823n = writer;
        C6.c.a(cVar.f1681i);
        char[] cArrB = cVar.e.b(1, 0);
        cVar.f1681i = cArrB;
        this.f2825p = cArrB;
        this.f2828s = cArrB.length;
        this.f2824o = c6;
        if (c6 != '\"') {
            int[] iArrCopyOf = C6.a.f1671j;
            if (c6 != '\"') {
                int[][] iArr = a.C0014a.b.f1673a;
                int[] iArr2 = iArr[c6];
                if (iArr2 == null) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, 128);
                    if (iArrCopyOf[c6] == 0) {
                        iArrCopyOf[c6] = -1;
                    }
                    iArr[c6] = iArrCopyOf;
                } else {
                    iArrCopyOf = iArr2;
                }
            }
            this.f2765h = iArrCopyOf;
        }
    }

    public static int b0(b7.g gVar, byte[] bArr, int i10, int i11, int i12) throws IOException {
        int i13 = 0;
        while (i10 < i11) {
            bArr[i13] = bArr[i10];
            i13++;
            i10++;
        }
        int iMin = Math.min(i12, bArr.length);
        do {
            int i14 = iMin - i13;
            if (i14 == 0) {
                break;
            }
            int i15 = gVar.read(bArr, i13, i14);
            if (i15 < 0) {
                return i13;
            }
            i13 += i15;
        } while (i13 < 3);
        return i13;
    }

    @Override // z6.AbstractC3745f
    public final void A(BigInteger bigInteger) throws IOException {
        U("write a number");
        if (bigInteger == null) {
            e0();
        } else if (this.d) {
            f0(bigInteger.toString());
        } else {
            E(bigInteger.toString());
        }
    }

    @Override // z6.AbstractC3745f
    public final void B(short s9) throws IOException {
        U("write a number");
        boolean z4 = this.d;
        int i10 = this.f2828s;
        if (!z4) {
            if (this.f2827r + 6 >= i10) {
                Y();
            }
            this.f2827r = C6.h.d(this.f2825p, s9, this.f2827r);
            return;
        }
        if (this.f2827r + 8 >= i10) {
            Y();
        }
        char[] cArr = this.f2825p;
        int i11 = this.f2827r;
        int i12 = i11 + 1;
        this.f2827r = i12;
        char c6 = this.f2824o;
        cArr[i11] = c6;
        int iD = C6.h.d(cArr, s9, i12);
        char[] cArr2 = this.f2825p;
        this.f2827r = iD + 1;
        cArr2[iD] = c6;
    }

    @Override // z6.AbstractC3745f
    public final void E(String str) throws IOException {
        int length = str.length();
        int i10 = this.f2827r;
        int i11 = this.f2828s;
        int i12 = i11 - i10;
        if (i12 == 0) {
            Y();
            i12 = i11 - this.f2827r;
        }
        if (i12 >= length) {
            str.getChars(0, length, this.f2825p, this.f2827r);
            this.f2827r += length;
            return;
        }
        int i13 = this.f2827r;
        int i14 = i11 - i13;
        str.getChars(0, i14, this.f2825p, i13);
        this.f2827r += i14;
        Y();
        int length2 = str.length() - i14;
        while (length2 > i11) {
            int i15 = i14 + i11;
            str.getChars(i14, i15, this.f2825p, 0);
            this.f2826q = 0;
            this.f2827r = i11;
            Y();
            length2 -= i11;
            i14 = i15;
        }
        str.getChars(i14, i14 + length2, this.f2825p, 0);
        this.f2826q = 0;
        this.f2827r = length2;
    }

    @Override // z6.AbstractC3745f
    public final void F(InterfaceC3754o interfaceC3754o) throws IOException {
        int iB = interfaceC3754o.b(this.f2825p, this.f2827r);
        if (iB < 0) {
            E(interfaceC3754o.getValue());
        } else {
            this.f2827r += iB;
        }
    }

    @Override // z6.AbstractC3745f
    public final void I() throws IOException {
        U("start an array");
        f fVar = this.e;
        f fVar2 = fVar.e;
        if (fVar2 == null) {
            b bVar = fVar.d;
            fVar2 = new f(1, fVar, bVar != null ? bVar.a() : null);
            fVar.e = fVar2;
        } else {
            fVar2.f30617a = 1;
            fVar2.b = -1;
            fVar2.f2779f = null;
            fVar2.f2781h = false;
            fVar2.f2780g = null;
            b bVar2 = fVar2.d;
            if (bVar2 != null) {
                bVar2.b = null;
                bVar2.f2762c = null;
                bVar2.d = null;
            }
        }
        this.e = fVar2;
        InterfaceC3753n interfaceC3753n = this.f30577a;
        if (interfaceC3753n != null) {
            interfaceC3753n.c(this);
            return;
        }
        if (this.f2827r >= this.f2828s) {
            Y();
        }
        char[] cArr = this.f2825p;
        int i10 = this.f2827r;
        this.f2827r = i10 + 1;
        cArr[i10] = '[';
    }

    @Override // z6.AbstractC3745f
    public final void J(Object obj) throws IOException {
        U("start an array");
        this.e = this.e.i(obj);
        InterfaceC3753n interfaceC3753n = this.f30577a;
        if (interfaceC3753n != null) {
            interfaceC3753n.c(this);
            return;
        }
        if (this.f2827r >= this.f2828s) {
            Y();
        }
        char[] cArr = this.f2825p;
        int i10 = this.f2827r;
        this.f2827r = i10 + 1;
        cArr[i10] = '[';
    }

    @Override // z6.AbstractC3745f
    public final void K(Object obj) throws IOException {
        U("start an array");
        this.e = this.e.i(obj);
        InterfaceC3753n interfaceC3753n = this.f30577a;
        if (interfaceC3753n != null) {
            interfaceC3753n.c(this);
            return;
        }
        if (this.f2827r >= this.f2828s) {
            Y();
        }
        char[] cArr = this.f2825p;
        int i10 = this.f2827r;
        this.f2827r = i10 + 1;
        cArr[i10] = '[';
    }

    @Override // z6.AbstractC3745f
    public final void L() throws IOException {
        U("start an object");
        f fVar = this.e;
        f fVar2 = fVar.e;
        if (fVar2 == null) {
            b bVar = fVar.d;
            fVar2 = new f(2, fVar, bVar != null ? bVar.a() : null);
            fVar.e = fVar2;
        } else {
            fVar2.f30617a = 2;
            fVar2.b = -1;
            fVar2.f2779f = null;
            fVar2.f2781h = false;
            fVar2.f2780g = null;
            b bVar2 = fVar2.d;
            if (bVar2 != null) {
                bVar2.b = null;
                bVar2.f2762c = null;
                bVar2.d = null;
            }
        }
        this.e = fVar2;
        InterfaceC3753n interfaceC3753n = this.f30577a;
        if (interfaceC3753n != null) {
            interfaceC3753n.g(this);
            return;
        }
        if (this.f2827r >= this.f2828s) {
            Y();
        }
        char[] cArr = this.f2825p;
        int i10 = this.f2827r;
        this.f2827r = i10 + 1;
        cArr[i10] = '{';
    }

    @Override // z6.AbstractC3745f
    public final void M(Object obj) throws IOException {
        U("start an object");
        this.e = this.e.j(obj);
        InterfaceC3753n interfaceC3753n = this.f30577a;
        if (interfaceC3753n != null) {
            interfaceC3753n.g(this);
            return;
        }
        if (this.f2827r >= this.f2828s) {
            Y();
        }
        char[] cArr = this.f2825p;
        int i10 = this.f2827r;
        this.f2827r = i10 + 1;
        cArr[i10] = '{';
    }

    @Override // z6.AbstractC3745f
    public final void N(Object obj) throws IOException {
        M(obj);
    }

    @Override // z6.AbstractC3745f
    public final void O(String str) throws IOException {
        U("write a string");
        if (str == null) {
            e0();
            return;
        }
        int i10 = this.f2827r;
        int i11 = this.f2828s;
        if (i10 >= i11) {
            Y();
        }
        char[] cArr = this.f2825p;
        int i12 = this.f2827r;
        this.f2827r = i12 + 1;
        char c6 = this.f2824o;
        cArr[i12] = c6;
        g0(str);
        if (this.f2827r >= i11) {
            Y();
        }
        char[] cArr2 = this.f2825p;
        int i13 = this.f2827r;
        this.f2827r = i13 + 1;
        cArr2[i13] = c6;
    }

    @Override // z6.AbstractC3745f
    public final void P(InterfaceC3754o interfaceC3754o) throws IOException {
        U("write a string");
        int i10 = this.f2827r;
        int i11 = this.f2828s;
        if (i10 >= i11) {
            Y();
        }
        char[] cArr = this.f2825p;
        int i12 = this.f2827r;
        int i13 = i12 + 1;
        this.f2827r = i13;
        char c6 = this.f2824o;
        cArr[i12] = c6;
        int iC = interfaceC3754o.c(cArr, i13);
        if (iC >= 0) {
            int i14 = this.f2827r + iC;
            this.f2827r = i14;
            if (i14 >= i11) {
                Y();
            }
            char[] cArr2 = this.f2825p;
            int i15 = this.f2827r;
            this.f2827r = i15 + 1;
            cArr2[i15] = c6;
            return;
        }
        char[] cArrA = interfaceC3754o.a();
        int length = cArrA.length;
        if (length < 32) {
            if (length > i11 - this.f2827r) {
                Y();
            }
            System.arraycopy(cArrA, 0, this.f2825p, this.f2827r, length);
            this.f2827r += length;
        } else {
            Y();
            this.f2823n.write(cArrA, 0, length);
        }
        if (this.f2827r >= i11) {
            Y();
        }
        char[] cArr3 = this.f2825p;
        int i16 = this.f2827r;
        this.f2827r = i16 + 1;
        cArr3[i16] = c6;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[PHI: r11
      0x0045: PHI (r11v6 int) = (r11v3 int), (r11v7 int) binds: [B:15:0x0041, B:13:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // z6.AbstractC3745f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q(char[] cArr, int i10, int i11) throws IOException {
        char c6;
        U("write a string");
        int i12 = this.f2827r;
        int i13 = this.f2828s;
        if (i12 >= i13) {
            Y();
        }
        char[] cArr2 = this.f2825p;
        int i14 = this.f2827r;
        this.f2827r = i14 + 1;
        char c10 = this.f2824o;
        cArr2[i14] = c10;
        int i15 = this.f2766i;
        Writer writer = this.f2823n;
        int i16 = 32;
        if (i15 != 0) {
            int i17 = i11 + i10;
            int[] iArr = this.f2765h;
            int iMin = Math.min(iArr.length, i15 + 1);
            int i18 = 0;
            int i19 = i10;
            while (i19 < i17) {
                int i20 = i19;
                while (true) {
                    c6 = cArr[i20];
                    if (c6 < iMin) {
                        i18 = iArr[c6];
                        if (i18 != 0) {
                            break;
                        }
                        i20++;
                        if (i20 >= i17) {
                            break;
                        }
                    } else if (c6 > i15) {
                        i18 = -1;
                        break;
                    }
                }
                int i21 = i20 - i19;
                if (i21 < i16) {
                    if (this.f2827r + i21 > i13) {
                        Y();
                    }
                    if (i21 > 0) {
                        System.arraycopy(cArr, i19, this.f2825p, this.f2827r, i21);
                        this.f2827r += i21;
                    }
                } else {
                    Y();
                    writer.write(cArr, i19, i21);
                }
                if (i20 >= i17) {
                    break;
                }
                i19 = i20 + 1;
                X(c6, i18);
                i16 = 32;
            }
        } else {
            int i22 = i11 + i10;
            int[] iArr2 = this.f2765h;
            int length = iArr2.length;
            int i23 = i10;
            while (i23 < i22) {
                int i24 = i23;
                do {
                    char c11 = cArr[i24];
                    if (c11 < length && iArr2[c11] != 0) {
                        break;
                    } else {
                        i24++;
                    }
                } while (i24 < i22);
                int i25 = i24 - i23;
                if (i25 < 32) {
                    if (this.f2827r + i25 > i13) {
                        Y();
                    }
                    if (i25 > 0) {
                        System.arraycopy(cArr, i23, this.f2825p, this.f2827r, i25);
                        this.f2827r += i25;
                    }
                } else {
                    Y();
                    writer.write(cArr, i23, i25);
                }
                if (i24 >= i22) {
                    break;
                }
                i23 = i24 + 1;
                char c12 = cArr[i24];
                X(c12, iArr2[c12]);
            }
        }
        if (this.f2827r >= i13) {
            Y();
        }
        char[] cArr3 = this.f2825p;
        int i26 = this.f2827r;
        this.f2827r = i26 + 1;
        cArr3[i26] = c10;
    }

    @Override // A6.a
    public final void U(String str) throws IOException {
        char c6;
        int iL = this.e.l();
        InterfaceC3753n interfaceC3753n = this.f30577a;
        if (interfaceC3753n == null) {
            if (iL == 1) {
                c6 = ',';
            } else {
                if (iL != 2) {
                    if (iL != 3) {
                        if (iL != 5) {
                            return;
                        }
                        V(str);
                        throw null;
                    }
                    j jVar = this.f2767j;
                    if (jVar != null) {
                        E(jVar.f1691a);
                        return;
                    }
                    return;
                }
                c6 = NameUtil.COLON;
            }
            if (this.f2827r >= this.f2828s) {
                Y();
            }
            char[] cArr = this.f2825p;
            int i10 = this.f2827r;
            this.f2827r = i10 + 1;
            cArr[i10] = c6;
            return;
        }
        if (iL == 0) {
            if (this.e.d()) {
                this.f30577a.a(this);
                return;
            } else {
                if (this.e.e()) {
                    this.f30577a.k(this);
                    return;
                }
                return;
            }
        }
        if (iL == 1) {
            interfaceC3753n.h(this);
            return;
        }
        if (iL == 2) {
            interfaceC3753n.f(this);
            return;
        }
        if (iL == 3) {
            interfaceC3753n.j(this);
        } else {
            if (iL != 5) {
                p.c();
                throw null;
            }
            V(str);
            throw null;
        }
    }

    public final char[] W() {
        char[] cArr = {'\\', 0, '\\', 'u', '0', '0', 0, 0, '\\', 'u', 0, 0, 0, 0};
        this.f2829t = cArr;
        return cArr;
    }

    public final void X(char c6, int i10) throws IOException {
        int i11;
        int i12 = this.f2828s;
        if (i10 >= 0) {
            if (this.f2827r + 2 > i12) {
                Y();
            }
            char[] cArr = this.f2825p;
            int i13 = this.f2827r;
            int i14 = i13 + 1;
            this.f2827r = i14;
            cArr[i13] = '\\';
            this.f2827r = i13 + 2;
            cArr[i14] = (char) i10;
            return;
        }
        if (i10 == -2) {
            throw null;
        }
        if (this.f2827r + 5 >= i12) {
            Y();
        }
        int i15 = this.f2827r;
        char[] cArr2 = this.f2825p;
        char[] cArr3 = this.f2769l ? f2821u : f2822w;
        cArr2[i15] = '\\';
        int i16 = i15 + 2;
        cArr2[i15 + 1] = 'u';
        if (c6 > 255) {
            int i17 = c6 >> '\b';
            int i18 = i15 + 3;
            cArr2[i16] = cArr3[(i17 & 255) >> 4];
            i11 = i15 + 4;
            cArr2[i18] = cArr3[i17 & 15];
            c6 = (char) (c6 & 255);
        } else {
            int i19 = i15 + 3;
            cArr2[i16] = '0';
            i11 = i15 + 4;
            cArr2[i19] = '0';
        }
        cArr2[i11] = cArr3[c6 >> 4];
        cArr2[i11 + 1] = cArr3[c6 & 15];
        this.f2827r = i11 + 2;
    }

    public final void Y() throws IOException {
        int i10 = this.f2827r;
        int i11 = this.f2826q;
        int i12 = i10 - i11;
        if (i12 > 0) {
            this.f2826q = 0;
            this.f2827r = 0;
            this.f2823n.write(this.f2825p, i11, i12);
        }
    }

    public final int Z(char[] cArr, int i10, int i11, char c6, int i12) throws IOException {
        int i13;
        Writer writer = this.f2823n;
        if (i12 >= 0) {
            if (i10 > 1 && i10 < i11) {
                int i14 = i10 - 2;
                cArr[i14] = '\\';
                cArr[i10 - 1] = (char) i12;
                return i14;
            }
            char[] cArrW = this.f2829t;
            if (cArrW == null) {
                cArrW = W();
            }
            cArrW[1] = (char) i12;
            writer.write(cArrW, 0, 2);
            return i10;
        }
        if (i12 == -2) {
            throw null;
        }
        char[] cArr2 = this.f2769l ? f2821u : f2822w;
        if (i10 <= 5 || i10 >= i11) {
            char[] cArrW2 = this.f2829t;
            if (cArrW2 == null) {
                cArrW2 = W();
            }
            this.f2826q = this.f2827r;
            if (c6 <= 255) {
                cArrW2[6] = cArr2[c6 >> 4];
                cArrW2[7] = cArr2[c6 & 15];
                writer.write(cArrW2, 2, 6);
                return i10;
            }
            int i15 = c6 >> '\b';
            cArrW2[10] = cArr2[(i15 & 255) >> 4];
            cArrW2[11] = cArr2[i15 & 15];
            cArrW2[12] = cArr2[(c6 & 255) >> 4];
            cArrW2[13] = cArr2[c6 & 15];
            writer.write(cArrW2, 8, 6);
            return i10;
        }
        cArr[i10 - 6] = '\\';
        int i16 = i10 - 4;
        cArr[i10 - 5] = 'u';
        if (c6 > 255) {
            int i17 = c6 >> '\b';
            int i18 = i10 - 3;
            cArr[i16] = cArr2[(i17 & 255) >> 4];
            i13 = i10 - 2;
            cArr[i18] = cArr2[i17 & 15];
            c6 = (char) (c6 & 255);
        } else {
            int i19 = i10 - 3;
            cArr[i16] = '0';
            i13 = i10 - 2;
            cArr[i19] = '0';
        }
        cArr[i13] = cArr2[c6 >> 4];
        cArr[i13 + 1] = cArr2[c6 & 15];
        return i13 - 4;
    }

    public final void a0(char c6, int i10) throws IOException {
        int i11;
        Writer writer = this.f2823n;
        if (i10 >= 0) {
            int i12 = this.f2827r;
            if (i12 >= 2) {
                int i13 = i12 - 2;
                this.f2826q = i13;
                char[] cArr = this.f2825p;
                cArr[i13] = '\\';
                cArr[i12 - 1] = (char) i10;
                return;
            }
            char[] cArrW = this.f2829t;
            if (cArrW == null) {
                cArrW = W();
            }
            this.f2826q = this.f2827r;
            cArrW[1] = (char) i10;
            writer.write(cArrW, 0, 2);
            return;
        }
        if (i10 == -2) {
            throw null;
        }
        char[] cArr2 = this.f2769l ? f2821u : f2822w;
        int i14 = this.f2827r;
        if (i14 < 6) {
            char[] cArrW2 = this.f2829t;
            if (cArrW2 == null) {
                cArrW2 = W();
            }
            this.f2826q = this.f2827r;
            if (c6 <= 255) {
                cArrW2[6] = cArr2[c6 >> 4];
                cArrW2[7] = cArr2[c6 & 15];
                writer.write(cArrW2, 2, 6);
                return;
            } else {
                int i15 = c6 >> '\b';
                cArrW2[10] = cArr2[(i15 & 255) >> 4];
                cArrW2[11] = cArr2[i15 & 15];
                cArrW2[12] = cArr2[(c6 & 255) >> 4];
                cArrW2[13] = cArr2[c6 & 15];
                writer.write(cArrW2, 8, 6);
                return;
            }
        }
        char[] cArr3 = this.f2825p;
        int i16 = i14 - 6;
        this.f2826q = i16;
        cArr3[i16] = '\\';
        cArr3[i14 - 5] = 'u';
        if (c6 > 255) {
            int i17 = c6 >> '\b';
            cArr3[i14 - 4] = cArr2[(i17 & 255) >> 4];
            i11 = i14 - 3;
            cArr3[i11] = cArr2[i17 & 15];
            c6 = (char) (c6 & 255);
        } else {
            cArr3[i14 - 4] = '0';
            i11 = i14 - 3;
            cArr3[i11] = '0';
        }
        cArr3[i11 + 1] = cArr2[c6 >> 4];
        cArr3[i11 + 2] = cArr2[c6 & 15];
    }

    public final int c0(C3740a c3740a, b7.g gVar, byte[] bArr) throws IOException {
        int i10 = this.f2828s - 6;
        int i11 = 2;
        int i12 = c3740a.f30562f >> 2;
        int i13 = -3;
        int i14 = 0;
        int iB0 = 0;
        int i15 = 0;
        while (true) {
            if (i14 > i13) {
                iB0 = b0(gVar, bArr, i14, iB0, bArr.length);
                if (iB0 < 3) {
                    break;
                }
                i13 = iB0 - 3;
                i14 = 0;
            }
            if (this.f2827r > i10) {
                Y();
            }
            int i16 = i14 + 2;
            int i17 = ((bArr[i14 + 1] & 255) | (bArr[i14] << 8)) << 8;
            i14 += 3;
            i15 += 3;
            int iF = c3740a.f(this.f2825p, (bArr[i16] & 255) | i17, this.f2827r);
            this.f2827r = iF;
            i12--;
            if (i12 <= 0) {
                char[] cArr = this.f2825p;
                int i18 = iF + 1;
                this.f2827r = i18;
                cArr[iF] = '\\';
                this.f2827r = iF + 2;
                cArr[i18] = 'n';
                i12 = c3740a.f30562f >> 2;
            }
        }
        if (iB0 <= 0) {
            return i15;
        }
        if (this.f2827r > i10) {
            Y();
        }
        int i19 = bArr[0] << 16;
        if (1 < iB0) {
            i19 |= (bArr[1] & 255) << 8;
        } else {
            i11 = 1;
        }
        int i20 = i15 + i11;
        this.f2827r = c3740a.g(i19, this.f2825p, i11, this.f2827r);
        return i20;
    }

    @Override // z6.AbstractC3745f, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        try {
            if (this.f2825p != null && h(AbstractC3745f.a.AUTO_CLOSE_JSON_CONTENT)) {
                while (true) {
                    f fVar = this.e;
                    if (!fVar.d()) {
                        if (!fVar.e()) {
                            break;
                        } else {
                            q();
                        }
                    } else {
                        p();
                    }
                }
            }
            Y();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        this.f2826q = 0;
        this.f2827r = 0;
        C6.c cVar = this.f2764g;
        Writer writer = this.f2823n;
        if (writer != null) {
            try {
                if (cVar.d || h(AbstractC3745f.a.AUTO_CLOSE_TARGET)) {
                    writer.close();
                } else if (h(AbstractC3745f.a.FLUSH_PASSED_TO_STREAM)) {
                    writer.flush();
                }
            } catch (IOException | RuntimeException e2) {
                if (e != null) {
                    e2.addSuppressed(e);
                }
                throw e2;
            }
        }
        char[] cArr = this.f2825p;
        if (cArr != null) {
            this.f2825p = null;
            char[] cArr2 = cVar.f1681i;
            if (cArr != cArr2 && cArr.length < cArr2.length) {
                throw new IllegalArgumentException("Trying to release buffer smaller than original");
            }
            cVar.f1681i = null;
            cVar.e.b.set(1, cArr);
        }
        if (e != null) {
            throw e;
        }
    }

    public final int d0(C3740a c3740a, b7.g gVar, byte[] bArr, int i10) throws IOException {
        int iB0;
        int i11 = this.f2828s - 6;
        int i12 = 2;
        int i13 = c3740a.f30562f >> 2;
        int i14 = -3;
        int i15 = 0;
        int iB02 = 0;
        while (true) {
            if (i10 <= 2) {
                break;
            }
            if (i15 > i14) {
                iB02 = b0(gVar, bArr, i15, iB02, i10);
                if (iB02 < 3) {
                    i15 = 0;
                    break;
                }
                i14 = iB02 - 3;
                i15 = 0;
            }
            if (this.f2827r > i11) {
                Y();
            }
            int i16 = i15 + 2;
            int i17 = ((bArr[i15 + 1] & 255) | (bArr[i15] << 8)) << 8;
            i15 += 3;
            i10 -= 3;
            int iF = c3740a.f(this.f2825p, (bArr[i16] & 255) | i17, this.f2827r);
            this.f2827r = iF;
            i13--;
            if (i13 <= 0) {
                char[] cArr = this.f2825p;
                int i18 = iF + 1;
                this.f2827r = i18;
                cArr[iF] = '\\';
                this.f2827r = iF + 2;
                cArr[i18] = 'n';
                i13 = c3740a.f30562f >> 2;
            }
        }
        if (i10 <= 0 || (iB0 = b0(gVar, bArr, i15, iB02, i10)) <= 0) {
            return i10;
        }
        if (this.f2827r > i11) {
            Y();
        }
        int i19 = bArr[0] << 16;
        if (1 < iB0) {
            i19 |= (bArr[1] & 255) << 8;
        } else {
            i12 = 1;
        }
        this.f2827r = c3740a.g(i19, this.f2825p, i12, this.f2827r);
        return i10 - i12;
    }

    public final void e0() throws IOException {
        if (this.f2827r + 4 >= this.f2828s) {
            Y();
        }
        int i10 = this.f2827r;
        char[] cArr = this.f2825p;
        cArr[i10] = 'n';
        cArr[i10 + 1] = 'u';
        cArr[i10 + 2] = 'l';
        cArr[i10 + 3] = 'l';
        this.f2827r = i10 + 4;
    }

    public final void f0(String str) throws IOException {
        int i10 = this.f2827r;
        int i11 = this.f2828s;
        if (i10 >= i11) {
            Y();
        }
        char[] cArr = this.f2825p;
        int i12 = this.f2827r;
        this.f2827r = i12 + 1;
        char c6 = this.f2824o;
        cArr[i12] = c6;
        E(str);
        if (this.f2827r >= i11) {
            Y();
        }
        char[] cArr2 = this.f2825p;
        int i13 = this.f2827r;
        this.f2827r = i13 + 1;
        cArr2[i13] = c6;
    }

    @Override // z6.AbstractC3745f, java.io.Flushable
    public final void flush() throws IOException {
        Y();
        Writer writer = this.f2823n;
        if (writer == null || !h(AbstractC3745f.a.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        writer.flush();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0(String str) throws IOException {
        int i10;
        int i11;
        int i12;
        int i13;
        char[] cArr;
        char c6;
        char[] cArr2;
        char c10;
        int i14;
        int length = str.length();
        Writer writer = this.f2823n;
        int i15 = this.f2828s;
        if (length <= i15) {
            if (this.f2827r + length > i15) {
                Y();
            }
            str.getChars(0, length, this.f2825p, this.f2827r);
            int i16 = this.f2766i;
            if (i16 == 0) {
                int i17 = this.f2827r + length;
                int[] iArr = this.f2765h;
                int length2 = iArr.length;
                while (this.f2827r < i17) {
                    do {
                        char[] cArr3 = this.f2825p;
                        int i18 = this.f2827r;
                        char c11 = cArr3[i18];
                        if (c11 >= length2 || iArr[c11] == 0) {
                            i10 = i18 + 1;
                            this.f2827r = i10;
                        } else {
                            int i19 = this.f2826q;
                            int i20 = i18 - i19;
                            if (i20 > 0) {
                                writer.write(cArr3, i19, i20);
                            }
                            char[] cArr4 = this.f2825p;
                            int i21 = this.f2827r;
                            this.f2827r = i21 + 1;
                            char c12 = cArr4[i21];
                            a0(c12, iArr[c12]);
                        }
                    } while (i10 < i17);
                    return;
                }
                return;
            }
            int i22 = this.f2827r + length;
            int[] iArr2 = this.f2765h;
            int iMin = Math.min(iArr2.length, i16 + 1);
            while (this.f2827r < i22) {
                do {
                    char[] cArr5 = this.f2825p;
                    int i23 = this.f2827r;
                    char c13 = cArr5[i23];
                    if (c13 < iMin) {
                        i11 = iArr2[c13];
                        if (i11 != 0) {
                            int i24 = this.f2826q;
                            i12 = i23 - i24;
                            if (i12 <= 0) {
                                writer.write(cArr5, i24, i12);
                            }
                            this.f2827r++;
                            a0(c13, i11);
                        }
                        i13 = i23 + 1;
                        this.f2827r = i13;
                    } else {
                        if (c13 > i16) {
                            i11 = -1;
                            int i242 = this.f2826q;
                            i12 = i23 - i242;
                            if (i12 <= 0) {
                            }
                            this.f2827r++;
                            a0(c13, i11);
                        }
                        i13 = i23 + 1;
                        this.f2827r = i13;
                    }
                } while (i13 < i22);
                return;
            }
            return;
        }
        Y();
        int length3 = str.length();
        int i25 = 0;
        while (true) {
            int i26 = i25 + i15 > length3 ? length3 - i25 : i15;
            int i27 = i25 + i26;
            str.getChars(i25, i27, this.f2825p, 0);
            int i28 = this.f2766i;
            if (i28 != 0) {
                int[] iArr3 = this.f2765h;
                int iMin2 = Math.min(iArr3.length, i28 + 1);
                int i29 = 0;
                int iZ = 0;
                int i30 = 0;
                while (i29 < i26) {
                    do {
                        cArr2 = this.f2825p;
                        c10 = cArr2[i29];
                        if (c10 >= iMin2) {
                            if (c10 > i28) {
                                i14 = -1;
                                break;
                            }
                        } else {
                            i30 = iArr3[c10];
                            if (i30 == 0) {
                                break;
                                break;
                            }
                            break;
                        }
                        i29++;
                    } while (i29 < i26);
                    i14 = i30;
                    int i31 = i29 - iZ;
                    if (i31 > 0) {
                        writer.write(cArr2, iZ, i31);
                        if (i29 >= i26) {
                            break;
                        }
                    }
                    int i32 = i29 + 1;
                    iZ = Z(this.f2825p, i32, i26, c10, i14);
                    iArr3 = iArr3;
                    i30 = i14;
                    i29 = i32;
                    iMin2 = iMin2;
                }
            } else {
                int[] iArr4 = this.f2765h;
                int length4 = iArr4.length;
                int i33 = 0;
                int iZ2 = 0;
                while (i33 < i26) {
                    do {
                        cArr = this.f2825p;
                        c6 = cArr[i33];
                        if (c6 < length4 && iArr4[c6] != 0) {
                            break;
                        } else {
                            i33++;
                        }
                    } while (i33 < i26);
                    int i34 = i33 - iZ2;
                    if (i34 > 0) {
                        writer.write(cArr, iZ2, i34);
                        if (i33 >= i26) {
                            break;
                        }
                    }
                    int i35 = i33 + 1;
                    iZ2 = Z(this.f2825p, i35, i26, c6, iArr4[c6]);
                    i33 = i35;
                }
            }
            if (i27 >= length3) {
                return;
            } else {
                i25 = i27;
            }
        }
    }

    public final void h0(char c6) throws IOException {
        if (this.f2827r >= this.f2828s) {
            Y();
        }
        char[] cArr = this.f2825p;
        int i10 = this.f2827r;
        this.f2827r = i10 + 1;
        cArr[i10] = c6;
    }

    public final void i0(char[] cArr, int i10) throws IOException {
        int length = cArr.length;
        if (((length - i10) | i10) < 0) {
            a(String.format("Invalid 'offset' (%d) and/or 'len' (%d) arguments for `char[]` of length %d", 0, Integer.valueOf(i10), Integer.valueOf(length)));
            throw null;
        }
        if (i10 >= 32) {
            Y();
            this.f2823n.write(cArr, 0, i10);
        } else {
            if (i10 > this.f2828s - this.f2827r) {
                Y();
            }
            System.arraycopy(cArr, 0, this.f2825p, this.f2827r, i10);
            this.f2827r += i10;
        }
    }

    @Override // z6.AbstractC3745f
    public final int l(C3740a c3740a, b7.g gVar, int i10) throws IOException {
        U("write a binary value");
        int i11 = this.f2827r;
        int i12 = this.f2828s;
        if (i11 >= i12) {
            Y();
        }
        char[] cArr = this.f2825p;
        int i13 = this.f2827r;
        this.f2827r = i13 + 1;
        char c6 = this.f2824o;
        cArr[i13] = c6;
        C6.c cVar = this.f2764g;
        C6.c.a(cVar.f1679g);
        byte[] bArrA = cVar.e.a(3);
        cVar.f1679g = bArrA;
        try {
            if (i10 < 0) {
                i10 = c0(c3740a, gVar, bArrA);
            } else {
                int iD0 = d0(c3740a, gVar, bArrA, i10);
                if (iD0 > 0) {
                    a("Too few bytes available: missing " + iD0 + " bytes (out of " + i10 + ")");
                    throw null;
                }
            }
            cVar.b(bArrA);
            if (this.f2827r >= i12) {
                Y();
            }
            char[] cArr2 = this.f2825p;
            int i14 = this.f2827r;
            this.f2827r = i14 + 1;
            cArr2[i14] = c6;
            return i10;
        } catch (Throwable th2) {
            cVar.b(bArrA);
            throw th2;
        }
    }

    @Override // z6.AbstractC3745f
    public final void m(C3740a c3740a, byte[] bArr, int i10, int i11) throws IOException {
        int iF;
        if (bArr == null) {
            a("Invalid `byte[]` argument: `null`");
            throw null;
        }
        int length = bArr.length;
        int i12 = i10 + i11;
        if ((i10 | i11 | i12 | (length - i12)) < 0) {
            a(String.format("Invalid 'offset' (%d) and/or 'len' (%d) arguments for `byte[]` of length %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(length)));
            throw null;
        }
        U("write a binary value");
        int i13 = this.f2827r;
        int i14 = this.f2828s;
        if (i13 >= i14) {
            Y();
        }
        char[] cArr = this.f2825p;
        int i15 = this.f2827r;
        this.f2827r = i15 + 1;
        char c6 = this.f2824o;
        cArr[i15] = c6;
        int i16 = i12 - 3;
        int i17 = i14 - 6;
        int i18 = c3740a.f30562f;
        loop0: while (true) {
            int i19 = i18 >> 2;
            while (i10 <= i16) {
                if (this.f2827r > i17) {
                    Y();
                }
                int i20 = i10 + 2;
                int i21 = ((bArr[i10 + 1] & 255) | (bArr[i10] << 8)) << 8;
                i10 += 3;
                iF = c3740a.f(this.f2825p, i21 | (bArr[i20] & 255), this.f2827r);
                this.f2827r = iF;
                i19--;
                if (i19 <= 0) {
                    break;
                }
            }
            char[] cArr2 = this.f2825p;
            int i22 = iF + 1;
            this.f2827r = i22;
            cArr2[iF] = '\\';
            this.f2827r = iF + 2;
            cArr2[i22] = 'n';
            i18 = c3740a.f30562f;
        }
        int i23 = i12 - i10;
        if (i23 > 0) {
            if (this.f2827r > i17) {
                Y();
            }
            int i24 = i10 + 1;
            int i25 = bArr[i10] << 16;
            if (i23 == 2) {
                i25 |= (bArr[i24] & 255) << 8;
            }
            this.f2827r = c3740a.g(i25, this.f2825p, i23, this.f2827r);
        }
        if (this.f2827r >= i14) {
            Y();
        }
        char[] cArr3 = this.f2825p;
        int i26 = this.f2827r;
        this.f2827r = i26 + 1;
        cArr3[i26] = c6;
    }

    @Override // z6.AbstractC3745f
    public final void n(boolean z4) throws IOException {
        int i10;
        U("write a boolean value");
        if (this.f2827r + 5 >= this.f2828s) {
            Y();
        }
        int i11 = this.f2827r;
        char[] cArr = this.f2825p;
        if (z4) {
            cArr[i11] = 't';
            cArr[i11 + 1] = 'r';
            cArr[i11 + 2] = 'u';
            i10 = i11 + 3;
            cArr[i10] = 'e';
        } else {
            cArr[i11] = 'f';
            cArr[i11 + 1] = 'a';
            cArr[i11 + 2] = 'l';
            cArr[i11 + 3] = 's';
            i10 = i11 + 4;
            cArr[i10] = 'e';
        }
        this.f2827r = i10 + 1;
    }

    @Override // z6.AbstractC3745f
    public final void p() throws IOException {
        if (!this.e.d()) {
            a("Current context not Array but ".concat(this.e.h()));
            throw null;
        }
        InterfaceC3753n interfaceC3753n = this.f30577a;
        if (interfaceC3753n != null) {
            interfaceC3753n.e(this, this.e.b + 1);
        } else {
            if (this.f2827r >= this.f2828s) {
                Y();
            }
            char[] cArr = this.f2825p;
            int i10 = this.f2827r;
            this.f2827r = i10 + 1;
            cArr[i10] = ']';
        }
        f fVar = this.e;
        fVar.f2780g = null;
        this.e = fVar.f2778c;
    }

    @Override // z6.AbstractC3745f
    public final void q() throws IOException {
        if (!this.e.e()) {
            a("Current context not Object but ".concat(this.e.h()));
            throw null;
        }
        InterfaceC3753n interfaceC3753n = this.f30577a;
        if (interfaceC3753n != null) {
            interfaceC3753n.d(this, this.e.b + 1);
        } else {
            if (this.f2827r >= this.f2828s) {
                Y();
            }
            char[] cArr = this.f2825p;
            int i10 = this.f2827r;
            this.f2827r = i10 + 1;
            cArr[i10] = '}';
        }
        f fVar = this.e;
        fVar.f2780g = null;
        this.e = fVar.f2778c;
    }

    @Override // z6.AbstractC3745f
    public final void r(String str) throws IOException {
        int iK = this.e.k(str);
        if (iK == 4) {
            a("Can not write a field name, expecting a value");
            throw null;
        }
        boolean z4 = iK == 1;
        InterfaceC3753n interfaceC3753n = this.f30577a;
        char c6 = this.f2824o;
        int i10 = this.f2828s;
        if (interfaceC3753n != null) {
            if (z4) {
                interfaceC3753n.b(this);
            } else {
                interfaceC3753n.k(this);
            }
            if (this.f2768k) {
                g0(str);
                return;
            }
            if (this.f2827r >= i10) {
                Y();
            }
            char[] cArr = this.f2825p;
            int i11 = this.f2827r;
            this.f2827r = i11 + 1;
            cArr[i11] = c6;
            g0(str);
            if (this.f2827r >= i10) {
                Y();
            }
            char[] cArr2 = this.f2825p;
            int i12 = this.f2827r;
            this.f2827r = i12 + 1;
            cArr2[i12] = c6;
            return;
        }
        if (this.f2827r + 1 >= i10) {
            Y();
        }
        if (z4) {
            char[] cArr3 = this.f2825p;
            int i13 = this.f2827r;
            this.f2827r = i13 + 1;
            cArr3[i13] = ',';
        }
        if (this.f2768k) {
            g0(str);
            return;
        }
        char[] cArr4 = this.f2825p;
        int i14 = this.f2827r;
        this.f2827r = i14 + 1;
        cArr4[i14] = c6;
        g0(str);
        if (this.f2827r >= i10) {
            Y();
        }
        char[] cArr5 = this.f2825p;
        int i15 = this.f2827r;
        this.f2827r = i15 + 1;
        cArr5[i15] = c6;
    }

    @Override // z6.AbstractC3745f
    public final void s(InterfaceC3754o interfaceC3754o) throws IOException {
        int iK = this.e.k(interfaceC3754o.getValue());
        if (iK == 4) {
            a("Can not write a field name, expecting a value");
            throw null;
        }
        boolean z4 = iK == 1;
        InterfaceC3753n interfaceC3753n = this.f30577a;
        char c6 = this.f2824o;
        int i10 = this.f2828s;
        if (interfaceC3753n != null) {
            if (z4) {
                interfaceC3753n.b(this);
            } else {
                interfaceC3753n.k(this);
            }
            char[] cArrA = interfaceC3754o.a();
            if (this.f2768k) {
                i0(cArrA, cArrA.length);
                return;
            }
            if (this.f2827r >= i10) {
                Y();
            }
            char[] cArr = this.f2825p;
            int i11 = this.f2827r;
            this.f2827r = i11 + 1;
            cArr[i11] = c6;
            i0(cArrA, cArrA.length);
            if (this.f2827r >= i10) {
                Y();
            }
            char[] cArr2 = this.f2825p;
            int i12 = this.f2827r;
            this.f2827r = i12 + 1;
            cArr2[i12] = c6;
            return;
        }
        if (this.f2827r + 1 >= i10) {
            Y();
        }
        if (z4) {
            char[] cArr3 = this.f2825p;
            int i13 = this.f2827r;
            this.f2827r = i13 + 1;
            cArr3[i13] = ',';
        }
        if (this.f2768k) {
            char[] cArrA2 = interfaceC3754o.a();
            i0(cArrA2, cArrA2.length);
            return;
        }
        char[] cArr4 = this.f2825p;
        int i14 = this.f2827r;
        int i15 = i14 + 1;
        this.f2827r = i15;
        cArr4[i14] = c6;
        int iC = interfaceC3754o.c(cArr4, i15);
        if (iC < 0) {
            char[] cArrA3 = interfaceC3754o.a();
            i0(cArrA3, cArrA3.length);
            if (this.f2827r >= i10) {
                Y();
            }
            char[] cArr5 = this.f2825p;
            int i16 = this.f2827r;
            this.f2827r = i16 + 1;
            cArr5[i16] = c6;
            return;
        }
        int i17 = this.f2827r + iC;
        this.f2827r = i17;
        if (i17 >= i10) {
            Y();
        }
        char[] cArr6 = this.f2825p;
        int i18 = this.f2827r;
        this.f2827r = i18 + 1;
        cArr6[i18] = c6;
    }

    @Override // z6.AbstractC3745f
    public final void t() throws IOException {
        U("write a null");
        e0();
    }

    @Override // z6.AbstractC3745f
    public final void u(double d) throws IOException {
        if (!this.d) {
            String str = C6.h.f1687a;
            if ((!Double.isNaN(d) && !Double.isInfinite(d)) || !h(AbstractC3745f.a.QUOTE_NON_NUMERIC_NUMBERS)) {
                U("write a number");
                E(C6.h.f(d, h(AbstractC3745f.a.USE_FAST_DOUBLE_WRITER)));
                return;
            }
        }
        O(C6.h.f(d, h(AbstractC3745f.a.USE_FAST_DOUBLE_WRITER)));
    }

    @Override // z6.AbstractC3745f
    public final void v(float f10) throws IOException {
        if (!this.d) {
            String str = C6.h.f1687a;
            if ((!Float.isNaN(f10) && !Float.isInfinite(f10)) || !h(AbstractC3745f.a.QUOTE_NON_NUMERIC_NUMBERS)) {
                U("write a number");
                E(C6.h.g(f10, h(AbstractC3745f.a.USE_FAST_DOUBLE_WRITER)));
                return;
            }
        }
        O(C6.h.g(f10, h(AbstractC3745f.a.USE_FAST_DOUBLE_WRITER)));
    }

    @Override // z6.AbstractC3745f
    public final void w(int i10) throws IOException {
        U("write a number");
        boolean z4 = this.d;
        int i11 = this.f2828s;
        if (!z4) {
            if (this.f2827r + 11 >= i11) {
                Y();
            }
            this.f2827r = C6.h.d(this.f2825p, i10, this.f2827r);
            return;
        }
        if (this.f2827r + 13 >= i11) {
            Y();
        }
        char[] cArr = this.f2825p;
        int i12 = this.f2827r;
        int i13 = i12 + 1;
        this.f2827r = i13;
        char c6 = this.f2824o;
        cArr[i12] = c6;
        int iD = C6.h.d(cArr, i10, i13);
        char[] cArr2 = this.f2825p;
        this.f2827r = iD + 1;
        cArr2[iD] = c6;
    }

    @Override // z6.AbstractC3745f
    public final void x(long j10) throws IOException {
        U("write a number");
        boolean z4 = this.d;
        int i10 = this.f2828s;
        if (!z4) {
            if (this.f2827r + 21 >= i10) {
                Y();
            }
            this.f2827r = C6.h.e(j10, this.f2825p, this.f2827r);
            return;
        }
        if (this.f2827r + 23 >= i10) {
            Y();
        }
        char[] cArr = this.f2825p;
        int i11 = this.f2827r;
        int i12 = i11 + 1;
        this.f2827r = i12;
        char c6 = this.f2824o;
        cArr[i11] = c6;
        int iE = C6.h.e(j10, cArr, i12);
        char[] cArr2 = this.f2825p;
        this.f2827r = iE + 1;
        cArr2[iE] = c6;
    }

    @Override // z6.AbstractC3745f
    public final void y(String str) throws IOException {
        U("write a number");
        if (str == null) {
            e0();
        } else if (this.d) {
            f0(str);
        } else {
            E(str);
        }
    }

    @Override // z6.AbstractC3745f
    public final void z(BigDecimal bigDecimal) throws IOException {
        U("write a number");
        if (bigDecimal == null) {
            e0();
        } else if (this.d) {
            f0(S(bigDecimal));
        } else {
            E(S(bigDecimal));
        }
    }
}
