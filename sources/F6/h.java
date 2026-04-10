package F6;

import A.C0542c0;
import A.Q;
import G6.a;
import I6.n;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import okio.Utf8;
import org.apache.xmlbeans.impl.common.NameUtil;
import z6.AbstractC3748i;
import z6.AbstractC3752m;
import z6.C3740a;
import z6.C3746g;
import z6.C3747h;
import z6.EnumC3751l;
import z6.EnumC3755p;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends A6.b {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final AbstractC3752m f2811m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final G6.a f2812n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int[] f2813o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f2814p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f2815q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f2816r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f2817s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public InputStream f2818t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public byte[] f2819u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final boolean f2820v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final int f2807w0 = AbstractC3748i.a.ALLOW_TRAILING_COMMA.b;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final int f2808x0 = AbstractC3748i.a.ALLOW_NUMERIC_LEADING_ZEROS.b;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final int f2809y0 = AbstractC3748i.a.ALLOW_NON_NUMERIC_NUMBERS.b;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final int f2810z0 = AbstractC3748i.a.ALLOW_MISSING_VALUES.b;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final int f2801A0 = AbstractC3748i.a.ALLOW_SINGLE_QUOTES.b;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final int f2802B0 = AbstractC3748i.a.ALLOW_UNQUOTED_FIELD_NAMES.b;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final int f2803C0 = AbstractC3748i.a.ALLOW_COMMENTS.b;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final int f2804D0 = AbstractC3748i.a.ALLOW_YAML_COMMENTS.b;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final int[] f2805E0 = C6.a.f1667f;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final int[] f2806F0 = C6.a.e;

    public h(C6.c cVar, int i10, InputStream inputStream, AbstractC3752m abstractC3752m, G6.a aVar, byte[] bArr, int i11, int i12, int i13, boolean z4) {
        super(cVar, i10);
        this.f2813o0 = new int[16];
        this.f2818t0 = inputStream;
        this.f2811m0 = abstractC3752m;
        this.f2812n0 = aVar;
        this.f2819u0 = bArr;
        this.f875o = i11;
        this.f876p = i12;
        this.f879s = i11 - i13;
        this.f877q = (-i11) + i13;
        this.f2820v0 = z4;
    }

    public static final int h1(int i10, int i11) {
        return i11 == 4 ? i10 : i10 | ((-1) << (i11 << 3));
    }

    @Override // z6.AbstractC3748i
    public final I6.i<EnumC3755p> A() {
        return A6.b.f857l0;
    }

    public final void A1() throws IOException {
        if (this.f875o >= this.f876p) {
            Z0();
        }
        byte[] bArr = this.f2819u0;
        int i10 = this.f875o;
        int i11 = i10 + 1;
        this.f875o = i11;
        byte b = bArr[i10];
        if ((b & 192) == 128) {
            return;
        }
        s1(b & 255, i11);
        throw null;
    }

    public final void B1() throws IOException {
        if (this.f875o >= this.f876p) {
            Z0();
        }
        byte[] bArr = this.f2819u0;
        int i10 = this.f875o;
        int i11 = i10 + 1;
        this.f875o = i11;
        byte b = bArr[i10];
        if ((b & 192) != 128) {
            s1(b & 255, i11);
            throw null;
        }
        if (i11 >= this.f876p) {
            Z0();
        }
        byte[] bArr2 = this.f2819u0;
        int i12 = this.f875o;
        int i13 = i12 + 1;
        this.f875o = i13;
        byte b4 = bArr2[i12];
        if ((b4 & 192) == 128) {
            return;
        }
        s1(b4 & 255, i13);
        throw null;
    }

    @Override // z6.AbstractC3748i
    public final String C() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        EnumC3751l enumC3751l2 = EnumC3751l.VALUE_STRING;
        n nVar = this.f858V;
        if (enumC3751l == enumC3751l2) {
            if (!this.f2814p0) {
                return nVar.g();
            }
            this.f2814p0 = false;
            return T0();
        }
        if (enumC3751l == null) {
            return null;
        }
        int i10 = enumC3751l.d;
        return i10 != 5 ? (i10 == 6 || i10 == 7 || i10 == 8) ? nVar.g() : enumC3751l.f30632a : this.f883x.f2771f;
    }

    @Override // A6.b
    public final void C0() throws IOException {
        byte[] bArr;
        byte[] bArr2;
        this.f858V.m();
        char[] cArr = this.f859W;
        C6.c cVar = this.f873m;
        if (cArr != null) {
            this.f859W = null;
            char[] cArr2 = cVar.f1682j;
            if (cArr != cArr2 && cArr.length < cArr2.length) {
                throw new IllegalArgumentException("Trying to release buffer smaller than original");
            }
            cVar.f1682j = null;
            cVar.e.b.set(3, cArr);
        }
        G6.a aVar = this.f2812n0;
        G6.a aVar2 = aVar.f3033a;
        if (aVar2 != null && !aVar.f3044o) {
            a.C0040a c0040a = new a.C0040a(aVar);
            AtomicReference<a.C0040a> atomicReference = aVar2.b;
            a.C0040a c0040a2 = atomicReference.get();
            int i10 = c0040a2.b;
            int i11 = c0040a.b;
            if (i11 != i10) {
                if (i11 > 6000) {
                    c0040a = new a.C0040a(64, 4, new int[512], new String[128], 448, 512);
                }
                while (!atomicReference.compareAndSet(c0040a2, c0040a) && atomicReference.get() == c0040a2) {
                }
            }
            aVar.f3044o = true;
        }
        if (!this.f2820v0 || (bArr = this.f2819u0) == null || bArr == (bArr2 = A6.c.d)) {
            return;
        }
        this.f2819u0 = bArr2;
        cVar.c(bArr);
    }

    public final void C1() throws IOException {
        if (this.f875o >= this.f876p) {
            Z0();
        }
        byte[] bArr = this.f2819u0;
        int i10 = this.f875o;
        int i11 = i10 + 1;
        this.f875o = i11;
        byte b = bArr[i10];
        if ((b & 192) != 128) {
            s1(b & 255, i11);
            throw null;
        }
        if (i11 >= this.f876p) {
            Z0();
        }
        byte[] bArr2 = this.f2819u0;
        int i12 = this.f875o;
        int i13 = i12 + 1;
        this.f875o = i13;
        byte b4 = bArr2[i12];
        if ((b4 & 192) != 128) {
            s1(b4 & 255, i13);
            throw null;
        }
        if (i13 >= this.f876p) {
            Z0();
        }
        byte[] bArr3 = this.f2819u0;
        int i14 = this.f875o;
        int i15 = i14 + 1;
        this.f875o = i15;
        byte b10 = bArr3[i14];
        if ((b10 & 192) == 128) {
            return;
        }
        s1(b10 & 255, i15);
        throw null;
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
            } else if (this.f2814p0) {
                this.f2814p0 = false;
                U0();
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

    public final int D1() throws IOException {
        while (true) {
            int i10 = this.f875o;
            if (i10 >= this.f876p) {
                return E1();
            }
            byte[] bArr = this.f2819u0;
            int i11 = i10 + 1;
            this.f875o = i11;
            int i12 = bArr[i10] & 255;
            if (i12 > 32) {
                if (i12 != 47 && i12 != 35) {
                    return i12;
                }
                this.f875o = i10;
                return E1();
            }
            if (i12 != 32) {
                if (i12 == 10) {
                    this.f878r++;
                    this.f879s = i11;
                } else if (i12 == 13) {
                    u1();
                } else if (i12 != 9) {
                    n0(i12);
                    throw null;
                }
            }
        }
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
        } else if (this.f2814p0) {
            this.f2814p0 = false;
            U0();
        }
        return this.f858V.o();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int E1() throws IOException {
        while (true) {
            if (this.f875o >= this.f876p && !Y0()) {
                throw new C3747h(this, "Unexpected end-of-input within/between " + this.f883x.h() + " entries");
            }
            byte[] bArr = this.f2819u0;
            int i10 = this.f875o;
            int i11 = i10 + 1;
            this.f875o = i11;
            int i12 = bArr[i10] & 255;
            if (i12 > 32) {
                if (i12 == 47) {
                    x1();
                } else {
                    if (i12 != 35 || (this.f30593a & f2804D0) == 0) {
                        break;
                    }
                    y1();
                }
            } else if (i12 == 32) {
                continue;
            } else if (i12 == 10) {
                this.f878r++;
                this.f879s = i11;
            } else if (i12 == 13) {
                u1();
            } else if (i12 != 9) {
                n0(i12);
                throw null;
            }
        }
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
        } else if (this.f2814p0) {
            this.f2814p0 = false;
            U0();
        }
        int i11 = this.f858V.f3720c;
        if (i11 >= 0) {
            return i11;
        }
        return 0;
    }

    public final int F1() throws IOException {
        if (this.f875o >= this.f876p && !Y0()) {
            e0();
            return -1;
        }
        byte[] bArr = this.f2819u0;
        int i10 = this.f875o;
        int i11 = i10 + 1;
        this.f875o = i11;
        int i12 = bArr[i10] & 255;
        if (i12 > 32) {
            if (i12 != 47 && i12 != 35) {
                return i12;
            }
            this.f875o = i10;
            return G1();
        }
        if (i12 != 32) {
            if (i12 == 10) {
                this.f878r++;
                this.f879s = i11;
            } else if (i12 == 13) {
                u1();
            } else if (i12 != 9) {
                n0(i12);
                throw null;
            }
        }
        while (true) {
            int i13 = this.f875o;
            if (i13 >= this.f876p) {
                return G1();
            }
            byte[] bArr2 = this.f2819u0;
            int i14 = i13 + 1;
            this.f875o = i14;
            int i15 = bArr2[i13] & 255;
            if (i15 > 32) {
                if (i15 != 47 && i15 != 35) {
                    return i15;
                }
                this.f875o = i13;
                return G1();
            }
            if (i15 != 32) {
                if (i15 == 10) {
                    this.f878r++;
                    this.f879s = i14;
                } else if (i15 == 13) {
                    u1();
                } else if (i15 != 9) {
                    n0(i15);
                    throw null;
                }
            }
        }
    }

    @Override // A6.c, z6.AbstractC3748i
    public final C3746g G() {
        if (this.f892c != EnumC3751l.FIELD_NAME) {
            return new C3746g(s0(), this.f880t - 1, -1L, this.f881u, this.f882w);
        }
        return new C3746g(s0(), this.f877q + ((long) (this.f2815q0 - 1)), -1L, this.f2816r0, this.f2817s0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G1() throws IOException {
        while (true) {
            if (this.f875o >= this.f876p && !Y0()) {
                e0();
                return -1;
            }
            byte[] bArr = this.f2819u0;
            int i10 = this.f875o;
            int i11 = i10 + 1;
            this.f875o = i11;
            int i12 = bArr[i10] & 255;
            if (i12 > 32) {
                if (i12 == 47) {
                    x1();
                } else {
                    if (i12 != 35 || (this.f30593a & f2804D0) == 0) {
                        break;
                    }
                    y1();
                }
            } else if (i12 == 32) {
                continue;
            } else if (i12 == 10) {
                this.f878r++;
                this.f879s = i11;
            } else if (i12 == 13) {
                u1();
            } else if (i12 != 9) {
                n0(i12);
                throw null;
            }
        }
    }

    public final void H1() {
        this.f881u = this.f878r;
        int i10 = this.f875o;
        this.f880t = this.f877q + ((long) i10);
        this.f882w = i10 - this.f879s;
    }

    @Override // A6.c, z6.AbstractC3748i
    public final int I() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l != EnumC3751l.VALUE_NUMBER_INT && enumC3751l != EnumC3751l.VALUE_NUMBER_FLOAT) {
            return super.J();
        }
        int i10 = this.f863b0;
        int i11 = i10 & 1;
        if (i11 == 0) {
            if (i10 == 0) {
                return A0();
            }
            if (i11 == 0) {
                G0();
            }
        }
        return this.f864c0;
    }

    public final int I1() throws IOException {
        if (this.f875o >= this.f876p && !Y0()) {
            return 48;
        }
        byte[] bArr = this.f2819u0;
        int i10 = this.f875o;
        int i11 = bArr[i10] & 255;
        if (i11 < 48 || i11 > 57) {
            return 48;
        }
        if ((this.f30593a & f2808x0) == 0) {
            h0("Invalid numeric value: Leading zeroes not allowed");
            throw null;
        }
        this.f875o = i10 + 1;
        if (i11 == 48) {
            do {
                if (this.f875o >= this.f876p && !Y0()) {
                    break;
                }
                byte[] bArr2 = this.f2819u0;
                int i12 = this.f875o;
                i11 = bArr2[i12] & 255;
                if (i11 < 48 || i11 > 57) {
                    return 48;
                }
                this.f875o = i12 + 1;
            } while (i11 == 48);
        }
        return i11;
    }

    @Override // A6.c, z6.AbstractC3748i
    public final int J() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l != EnumC3751l.VALUE_NUMBER_INT && enumC3751l != EnumC3751l.VALUE_NUMBER_FLOAT) {
            return super.J();
        }
        int i10 = this.f863b0;
        int i11 = i10 & 1;
        if (i11 == 0) {
            if (i10 == 0) {
                return A0();
            }
            if (i11 == 0) {
                G0();
            }
        }
        return this.f864c0;
    }

    public final void J1(int i10) throws IOException {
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

    /* JADX WARN: Removed duplicated region for block: B:58:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String K1(int i10, int i11, int[] iArr) throws C3747h {
        int i12;
        int i13;
        char c6;
        int i14;
        char c10;
        int i15;
        int i16;
        int i17;
        int i18 = PsExtractor.VIDEO_STREAM_MASK;
        int i19 = 224;
        boolean z4 = true;
        int i20 = ((i10 << 2) - 4) + i11;
        if (i11 < 4) {
            int i21 = i10 - 1;
            i12 = iArr[i21];
            iArr[i21] = i12 << ((4 - i11) << 3);
        } else {
            i12 = 0;
        }
        n nVar = this.f858V;
        char[] cArrH = nVar.h();
        int i22 = 0;
        int i23 = 0;
        while (i22 < i20) {
            int i24 = iArr[i22 >> 2] >> ((3 - (i22 & 3)) << 3);
            int i25 = i24 & 255;
            int i26 = i22 + 1;
            if (i25 > 127) {
                if ((i24 & 224) == 192) {
                    i15 = i24 & 31;
                    i16 = 1;
                } else if ((i24 & PsExtractor.VIDEO_STREAM_MASK) == i19) {
                    i15 = i24 & 15;
                    i16 = 2;
                } else {
                    if ((i24 & 248) != i18) {
                        q1(i25);
                        throw null;
                    }
                    i15 = i24 & 7;
                    i16 = 3;
                }
                if (i26 + i16 > i20) {
                    EnumC3751l enumC3751l = EnumC3751l.NOT_AVAILABLE;
                    j0(" in field name");
                    throw null;
                }
                int i27 = iArr[i26 >> 2] >> ((3 - (i26 & 3)) << 3);
                i26 = i22 + 2;
                if ((i27 & 192) != 128) {
                    r1(i27);
                    throw null;
                }
                int i28 = (i27 & 63) | (i15 << 6);
                if (i16 > 1) {
                    c6 = 3;
                    int i29 = iArr[i26 >> 2] >> ((3 - (i26 & 3)) << 3);
                    i26 = i22 + 3;
                    if ((i29 & 192) != 128) {
                        r1(i29);
                        throw null;
                    }
                    int i30 = (i28 << 6) | (i29 & 63);
                    if (i16 > 2) {
                        int i31 = iArr[i26 >> 2] >> ((3 - (i26 & 3)) << 3);
                        i26 = i22 + 4;
                        if ((i31 & 192) != 128) {
                            r1(i31 & 255);
                            throw null;
                        }
                        i25 = (i30 << 6) | (i31 & 63);
                        i17 = 2;
                    } else {
                        i25 = i30;
                        i17 = 2;
                    }
                } else {
                    c6 = 3;
                    i25 = i28;
                    i17 = 2;
                }
                if (i16 > i17) {
                    int i32 = i25 - 65536;
                    int i33 = i23;
                    if (i33 >= cArrH.length) {
                        char[] cArr = nVar.f3723h;
                        int length = cArr.length;
                        int i34 = length + (length >> 1);
                        if (i34 > 65536) {
                            i34 = length + (length >> 2);
                        }
                        cArrH = Arrays.copyOf(cArr, i34);
                        nVar.f3723h = cArrH;
                    }
                    cArrH[i33] = (char) ((i32 >> 10) + 55296);
                    i25 = (i32 & 1023) | Utf8.LOG_SURROGATE_HEADER;
                    i14 = i33 + 1;
                    i22 = i26;
                    if (i14 < cArrH.length) {
                        char[] cArr2 = nVar.f3723h;
                        int length2 = cArr2.length;
                        int i35 = (length2 >> 1) + length2;
                        if (i35 > 65536) {
                            c10 = 2;
                            i35 = (length2 >> 2) + length2;
                        } else {
                            c10 = 2;
                        }
                        char[] cArrCopyOf = Arrays.copyOf(cArr2, i35);
                        nVar.f3723h = cArrCopyOf;
                        cArrH = cArrCopyOf;
                    } else {
                        c10 = 2;
                    }
                    i23 = i14 + 1;
                    cArrH[i14] = (char) i25;
                    i18 = PsExtractor.VIDEO_STREAM_MASK;
                    z4 = true;
                    i19 = 224;
                } else {
                    i13 = i23;
                }
            } else {
                i13 = i23;
                c6 = 3;
            }
            i14 = i13;
            i22 = i26;
            if (i14 < cArrH.length) {
            }
            i23 = i14 + 1;
            cArrH[i14] = (char) i25;
            i18 = PsExtractor.VIDEO_STREAM_MASK;
            z4 = true;
            i19 = 224;
        }
        String str = new String(cArrH, 0, i23);
        if (i11 < 4) {
            iArr[i10 - 1] = i12;
        }
        return this.f2812n0.f(i10, str, iArr);
    }

    public final void L0() throws C3747h {
        H1();
        if (!this.f883x.d()) {
            D0('}', 93);
            throw null;
        }
        d dVar = this.f883x;
        dVar.f2772g = null;
        this.f883x = dVar.f2770c;
    }

    public final String L1(int i10, int i11) throws C3747h {
        int iH1 = h1(i10, i11);
        String strJ = this.f2812n0.j(iH1);
        if (strJ != null) {
            return strJ;
        }
        int[] iArr = this.f2813o0;
        iArr[0] = iH1;
        return K1(1, i11, iArr);
    }

    @Override // A6.c, z6.AbstractC3748i
    public final String M() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l != EnumC3751l.VALUE_STRING) {
            return enumC3751l == EnumC3751l.FIELD_NAME ? m() : super.N();
        }
        if (!this.f2814p0) {
            return this.f858V.g();
        }
        this.f2814p0 = false;
        return T0();
    }

    public final void M0() throws C3747h {
        H1();
        if (!this.f883x.e()) {
            D0(']', 125);
            throw null;
        }
        d dVar = this.f883x;
        dVar.f2772g = null;
        this.f883x = dVar.f2770c;
    }

    public final String M1(int i10, int i11, int i12) throws C3747h {
        int iH1 = h1(i11, i12);
        String strK = this.f2812n0.k(i10, iH1);
        if (strK != null) {
            return strK;
        }
        int[] iArr = this.f2813o0;
        iArr[0] = i10;
        iArr[1] = iH1;
        return K1(2, i12, iArr);
    }

    @Override // A6.c, z6.AbstractC3748i
    public final String N() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l != EnumC3751l.VALUE_STRING) {
            return enumC3751l == EnumC3751l.FIELD_NAME ? m() : super.N();
        }
        if (!this.f2814p0) {
            return this.f858V.g();
        }
        this.f2814p0 = false;
        return T0();
    }

    public final byte[] N0(C3740a c3740a) throws IOException {
        I6.c cVarY0 = y0();
        while (true) {
            if (this.f875o >= this.f876p) {
                Z0();
            }
            byte[] bArr = this.f2819u0;
            int i10 = this.f875o;
            this.f875o = i10 + 1;
            int i11 = bArr[i10] & 255;
            if (i11 > 32) {
                int iD = c3740a.d(i11);
                if (iD < 0) {
                    if (i11 == 34) {
                        return cVarY0.f();
                    }
                    iD = u0(c3740a, i11, 0);
                    if (iD < 0) {
                        continue;
                    }
                }
                if (this.f875o >= this.f876p) {
                    Z0();
                }
                byte[] bArr2 = this.f2819u0;
                int i12 = this.f875o;
                this.f875o = i12 + 1;
                int i13 = bArr2[i12] & 255;
                int iD2 = c3740a.d(i13);
                if (iD2 < 0) {
                    iD2 = u0(c3740a, i13, 1);
                }
                int i14 = (iD << 6) | iD2;
                if (this.f875o >= this.f876p) {
                    Z0();
                }
                byte[] bArr3 = this.f2819u0;
                int i15 = this.f875o;
                this.f875o = i15 + 1;
                int i16 = bArr3[i15] & 255;
                int iD3 = c3740a.d(i16);
                boolean z4 = c3740a.f30563g;
                if (iD3 < 0) {
                    if (iD3 != -2) {
                        if (i16 == 34) {
                            cVarY0.b(i14 >> 4);
                            if (!z4) {
                                return cVarY0.f();
                            }
                            this.f875o--;
                            h0(c3740a.h());
                            throw null;
                        }
                        iD3 = u0(c3740a, i16, 2);
                    }
                    if (iD3 == -2) {
                        if (this.f875o >= this.f876p) {
                            Z0();
                        }
                        byte[] bArr4 = this.f2819u0;
                        int i17 = this.f875o;
                        this.f875o = i17 + 1;
                        int i18 = bArr4[i17] & 255;
                        char c6 = c3740a.e;
                        if (i18 != c6 && u0(c3740a, i18, 3) != -2) {
                            throw A6.b.I0(c3740a, i18, 3, "expected padding character '" + c6 + "'");
                        }
                        cVarY0.b(i14 >> 4);
                    }
                }
                int i19 = (i14 << 6) | iD3;
                if (this.f875o >= this.f876p) {
                    Z0();
                }
                byte[] bArr5 = this.f2819u0;
                int i20 = this.f875o;
                this.f875o = i20 + 1;
                int i21 = bArr5[i20] & 255;
                int iD4 = c3740a.d(i21);
                if (iD4 < 0) {
                    if (iD4 != -2) {
                        if (i21 == 34) {
                            cVarY0.d(i19 >> 2);
                            if (!z4) {
                                return cVarY0.f();
                            }
                            this.f875o--;
                            h0(c3740a.h());
                            throw null;
                        }
                        iD4 = u0(c3740a, i21, 3);
                    }
                    if (iD4 == -2) {
                        cVarY0.d(i19 >> 2);
                    }
                }
                cVarY0.c((i19 << 6) | iD4);
            }
        }
    }

    public final String N1(int i10, int i11, int i12, int i13) throws C3747h {
        int iH1 = h1(i12, i13);
        String strL = this.f2812n0.l(i10, i11, iH1);
        if (strL != null) {
            return strL;
        }
        int[] iArr = this.f2813o0;
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = h1(iH1, i13);
        return K1(3, i13, iArr);
    }

    public final int O0(int i10) throws IOException {
        int i11;
        char c6;
        int i12 = i10 & 255;
        if (i12 <= 127) {
            return i12;
        }
        if ((i10 & 224) == 192) {
            i11 = i10 & 31;
            c6 = 1;
        } else if ((i10 & PsExtractor.VIDEO_STREAM_MASK) == 224) {
            i11 = i10 & 15;
            c6 = 2;
        } else {
            if ((i10 & 248) != 240) {
                q1(i10 & 255);
                throw null;
            }
            i11 = i10 & 7;
            c6 = 3;
        }
        int iP1 = P1();
        if ((iP1 & 192) != 128) {
            r1(iP1 & 255);
            throw null;
        }
        int i13 = (i11 << 6) | (iP1 & 63);
        if (c6 > 1) {
            int iP12 = P1();
            if ((iP12 & 192) != 128) {
                r1(iP12 & 255);
                throw null;
            }
            i13 = (i13 << 6) | (iP12 & 63);
            if (c6 > 2) {
                int iP13 = P1();
                if ((iP13 & 192) == 128) {
                    return (i13 << 6) | (iP13 & 63);
                }
                r1(iP13 & 255);
                throw null;
            }
        }
        return i13;
    }

    public final String O1(int[] iArr, int i10, int i11, int i12) throws C3747h {
        if (i10 >= iArr.length) {
            iArr = A6.b.H0(iArr.length, iArr);
            this.f2813o0 = iArr;
        }
        int i13 = i10 + 1;
        iArr[i10] = h1(i11, i12);
        String strM = this.f2812n0.m(i13, iArr);
        return strM == null ? K1(i13, i12, iArr) : strM;
    }

    public final int P0(int i10) throws IOException {
        if (this.f875o >= this.f876p) {
            Z0();
        }
        byte[] bArr = this.f2819u0;
        int i11 = this.f875o;
        int i12 = i11 + 1;
        this.f875o = i12;
        byte b = bArr[i11];
        if ((b & 192) == 128) {
            return ((i10 & 31) << 6) | (b & Utf8.REPLACEMENT_BYTE);
        }
        s1(b & 255, i12);
        throw null;
    }

    public final int P1() throws IOException {
        if (this.f875o >= this.f876p) {
            Z0();
        }
        byte[] bArr = this.f2819u0;
        int i10 = this.f875o;
        this.f875o = i10 + 1;
        return bArr[i10] & 255;
    }

    public final int Q0(int i10) throws IOException {
        if (this.f875o >= this.f876p) {
            Z0();
        }
        int i11 = i10 & 15;
        byte[] bArr = this.f2819u0;
        int i12 = this.f875o;
        int i13 = i12 + 1;
        this.f875o = i13;
        byte b = bArr[i12];
        if ((b & 192) != 128) {
            s1(b & 255, i13);
            throw null;
        }
        int i14 = (i11 << 6) | (b & Utf8.REPLACEMENT_BYTE);
        if (i13 >= this.f876p) {
            Z0();
        }
        byte[] bArr2 = this.f2819u0;
        int i15 = this.f875o;
        int i16 = i15 + 1;
        this.f875o = i16;
        byte b4 = bArr2[i15];
        if ((b4 & 192) == 128) {
            return (i14 << 6) | (b4 & Utf8.REPLACEMENT_BYTE);
        }
        s1(b4 & 255, i16);
        throw null;
    }

    public final String Q1(int i10, int i11, int i12, int i13, int[] iArr) throws IOException {
        int i14;
        int i15;
        while (true) {
            if (f2806F0[i12] != 0) {
                if (i12 == 34) {
                    if (i13 > 0) {
                        if (i10 >= iArr.length) {
                            iArr = A6.b.H0(iArr.length, iArr);
                            this.f2813o0 = iArr;
                        }
                        iArr[i10] = h1(i11, i13);
                        i10 = 1 + i10;
                    }
                    String strM = this.f2812n0.m(i10, iArr);
                    return strM == null ? K1(i10, i13, iArr) : strM;
                }
                if (i12 != 92) {
                    E0(i12, "name");
                } else {
                    i12 = v0();
                }
                if (i12 > 127) {
                    int i16 = 0;
                    if (i13 >= 4) {
                        if (i10 >= iArr.length) {
                            iArr = A6.b.H0(iArr.length, iArr);
                            this.f2813o0 = iArr;
                        }
                        iArr[i10] = i11;
                        i10++;
                        i11 = 0;
                        i13 = 0;
                    }
                    if (i12 < 2048) {
                        i14 = i11 << 8;
                        i15 = (i12 >> 6) | 192;
                    } else {
                        int i17 = (i11 << 8) | (i12 >> 12) | 224;
                        i13++;
                        if (i13 >= 4) {
                            if (i10 >= iArr.length) {
                                iArr = A6.b.H0(iArr.length, iArr);
                                this.f2813o0 = iArr;
                            }
                            iArr[i10] = i17;
                            i10++;
                            i13 = 0;
                        } else {
                            i16 = i17;
                        }
                        i14 = i16 << 8;
                        i15 = ((i12 >> 6) & 63) | 128;
                    }
                    i11 = i14 | i15;
                    i13++;
                    i12 = (i12 & 63) | 128;
                }
            }
            if (i13 < 4) {
                i13++;
                i11 = (i11 << 8) | i12;
            } else {
                if (i10 >= iArr.length) {
                    iArr = A6.b.H0(iArr.length, iArr);
                    this.f2813o0 = iArr;
                }
                iArr[i10] = i11;
                i11 = i12;
                i10++;
                i13 = 1;
            }
            if (this.f875o >= this.f876p && !Y0()) {
                EnumC3751l enumC3751l = EnumC3751l.NOT_AVAILABLE;
                j0(" in field name");
                throw null;
            }
            byte[] bArr = this.f2819u0;
            int i18 = this.f875o;
            this.f875o = i18 + 1;
            i12 = bArr[i18] & 255;
        }
    }

    public final int R0(int i10) throws IOException {
        int i11 = i10 & 15;
        byte[] bArr = this.f2819u0;
        int i12 = this.f875o;
        int i13 = i12 + 1;
        this.f875o = i13;
        byte b = bArr[i12];
        if ((b & 192) != 128) {
            s1(b & 255, i13);
            throw null;
        }
        int i14 = (i11 << 6) | (b & Utf8.REPLACEMENT_BYTE);
        int i15 = i12 + 2;
        this.f875o = i15;
        byte b4 = bArr[i13];
        if ((b4 & 192) == 128) {
            return (i14 << 6) | (b4 & Utf8.REPLACEMENT_BYTE);
        }
        s1(b4 & 255, i15);
        throw null;
    }

    public final String R1(int i10, int i11, int i12, int i13, int i14) throws IOException {
        int[] iArr = this.f2813o0;
        iArr[0] = i10;
        iArr[1] = i11;
        return Q1(2, i12, i13, i14, iArr);
    }

    public final int S0(int i10) throws IOException {
        if (this.f875o >= this.f876p) {
            Z0();
        }
        byte[] bArr = this.f2819u0;
        int i11 = this.f875o;
        int i12 = i11 + 1;
        this.f875o = i12;
        byte b = bArr[i11];
        if ((b & 192) != 128) {
            s1(b & 255, i12);
            throw null;
        }
        int i13 = ((i10 & 7) << 6) | (b & Utf8.REPLACEMENT_BYTE);
        if (i12 >= this.f876p) {
            Z0();
        }
        byte[] bArr2 = this.f2819u0;
        int i14 = this.f875o;
        int i15 = i14 + 1;
        this.f875o = i15;
        byte b4 = bArr2[i14];
        if ((b4 & 192) != 128) {
            s1(b4 & 255, i15);
            throw null;
        }
        int i16 = (i13 << 6) | (b4 & Utf8.REPLACEMENT_BYTE);
        if (i15 >= this.f876p) {
            Z0();
        }
        byte[] bArr3 = this.f2819u0;
        int i17 = this.f875o;
        int i18 = i17 + 1;
        this.f875o = i18;
        byte b10 = bArr3[i17];
        if ((b10 & 192) == 128) {
            return ((i16 << 6) | (b10 & Utf8.REPLACEMENT_BYTE)) - 65536;
        }
        s1(b10 & 255, i18);
        throw null;
    }

    public final String T0() throws IOException {
        int i10 = this.f875o;
        if (i10 >= this.f876p) {
            Z0();
            i10 = this.f875o;
        }
        n nVar = this.f858V;
        char[] cArrH = nVar.h();
        int iMin = Math.min(this.f876p, cArrH.length + i10);
        byte[] bArr = this.f2819u0;
        int i11 = 0;
        while (true) {
            if (i10 >= iMin) {
                break;
            }
            int i12 = bArr[i10] & 255;
            if (f2805E0[i12] == 0) {
                i10++;
                cArrH[i11] = (char) i12;
                i11++;
            } else if (i12 == 34) {
                this.f875o = i10 + 1;
                nVar.f3724i = i11;
                if (nVar.f3722g > 0) {
                    return nVar.g();
                }
                String str = i11 == 0 ? "" : new String(nVar.f3723h, 0, i11);
                nVar.f3725j = str;
                return str;
            }
        }
        this.f875o = i10;
        V0(cArrH, i11);
        return nVar.g();
    }

    public final void U0() throws IOException {
        int i10 = this.f875o;
        if (i10 >= this.f876p) {
            Z0();
            i10 = this.f875o;
        }
        n nVar = this.f858V;
        char[] cArrH = nVar.h();
        int iMin = Math.min(this.f876p, cArrH.length + i10);
        byte[] bArr = this.f2819u0;
        int i11 = 0;
        while (true) {
            if (i10 >= iMin) {
                break;
            }
            int i12 = bArr[i10] & 255;
            if (f2805E0[i12] == 0) {
                i10++;
                cArrH[i11] = (char) i12;
                i11++;
            } else if (i12 == 34) {
                this.f875o = i10 + 1;
                nVar.f3724i = i11;
                return;
            }
        }
        this.f875o = i10;
        V0(cArrH, i11);
    }

    public final void V0(char[] cArr, int i10) throws IOException {
        byte[] bArr = this.f2819u0;
        while (true) {
            int i11 = this.f875o;
            if (i11 >= this.f876p) {
                Z0();
                i11 = this.f875o;
            }
            int length = cArr.length;
            n nVar = this.f858V;
            int i12 = 0;
            if (i10 >= length) {
                cArr = nVar.j();
                i10 = 0;
            }
            int iMin = Math.min(this.f876p, (cArr.length - i10) + i11);
            while (true) {
                if (i11 >= iMin) {
                    this.f875o = i11;
                    break;
                }
                int i13 = i11 + 1;
                int iV0 = bArr[i11] & 255;
                int i14 = f2805E0[iV0];
                if (i14 != 0) {
                    this.f875o = i13;
                    if (iV0 == 34) {
                        nVar.f3724i = i10;
                        return;
                    }
                    if (i14 == 1) {
                        iV0 = v0();
                    } else if (i14 == 2) {
                        iV0 = P0(iV0);
                    } else if (i14 == 3) {
                        iV0 = this.f876p - i13 >= 2 ? R0(iV0) : Q0(iV0);
                    } else if (i14 == 4) {
                        int iS0 = S0(iV0);
                        int i15 = i10 + 1;
                        cArr[i10] = (char) ((iS0 >> 10) | 55296);
                        if (i15 >= cArr.length) {
                            cArr = nVar.j();
                            i10 = 0;
                        } else {
                            i10 = i15;
                        }
                        iV0 = (iS0 & 1023) | Utf8.LOG_SURROGATE_HEADER;
                    } else {
                        if (iV0 >= 32) {
                            p1(iV0);
                            throw null;
                        }
                        E0(iV0, "string value");
                    }
                    if (i10 >= cArr.length) {
                        cArr = nVar.j();
                    } else {
                        i12 = i10;
                    }
                    i10 = i12 + 1;
                    cArr[i12] = (char) iV0;
                } else {
                    cArr[i10] = (char) iV0;
                    i11 = i13;
                    i10++;
                }
            }
        }
    }

    @Override // z6.AbstractC3748i
    public final String W() throws IOException {
        EnumC3751l enumC3751lM1;
        this.f863b0 = 0;
        EnumC3751l enumC3751l = this.f892c;
        EnumC3751l enumC3751l2 = EnumC3751l.FIELD_NAME;
        if (enumC3751l == enumC3751l2) {
            f1();
            return null;
        }
        if (this.f2814p0) {
            z1();
        }
        int iF1 = F1();
        if (iF1 < 0) {
            close();
            this.f892c = null;
            return null;
        }
        this.f862a0 = null;
        if (iF1 == 93) {
            L0();
            this.f892c = EnumC3751l.END_ARRAY;
            return null;
        }
        if (iF1 == 125) {
            M0();
            this.f892c = EnumC3751l.END_OBJECT;
            return null;
        }
        if (this.f883x.k()) {
            if (iF1 != 44) {
                l0(iF1, "was expecting comma to separate " + this.f883x.h() + " entries");
                throw null;
            }
            iF1 = D1();
            if ((this.f30593a & f2807w0) != 0 && (iF1 == 93 || iF1 == 125)) {
                if (iF1 == 125) {
                    M0();
                    this.f892c = EnumC3751l.END_OBJECT;
                } else {
                    L0();
                    this.f892c = EnumC3751l.END_ARRAY;
                }
                return null;
            }
        }
        if (!this.f883x.e()) {
            H1();
            g1(iF1);
            return null;
        }
        this.f2816r0 = this.f878r;
        int i10 = this.f875o;
        this.f2815q0 = i10;
        this.f2817s0 = i10 - this.f879s;
        String strK1 = k1(iF1);
        this.f883x.l(strK1);
        this.f892c = enumC3751l2;
        int iV1 = v1();
        H1();
        if (iV1 == 34) {
            this.f2814p0 = true;
            this.f884y = EnumC3751l.VALUE_STRING;
            return strK1;
        }
        if (iV1 == 43) {
            enumC3751lM1 = e.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.b.a(this.f30593a) ? m1(false) : X0(iV1);
        } else if (iV1 == 91) {
            enumC3751lM1 = EnumC3751l.START_ARRAY;
        } else if (iV1 == 102) {
            a1();
            enumC3751lM1 = EnumC3751l.VALUE_FALSE;
        } else if (iV1 == 110) {
            b1();
            enumC3751lM1 = EnumC3751l.VALUE_NULL;
        } else if (iV1 == 116) {
            e1();
            enumC3751lM1 = EnumC3751l.VALUE_TRUE;
        } else if (iV1 == 123) {
            enumC3751lM1 = EnumC3751l.START_OBJECT;
        } else if (iV1 == 45) {
            enumC3751lM1 = m1(true);
        } else if (iV1 != 46) {
            switch (iV1) {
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
                    enumC3751lM1 = n1(iV1);
                    break;
                default:
                    enumC3751lM1 = X0(iV1);
                    break;
            }
        } else {
            enumC3751lM1 = j1(false);
        }
        this.f884y = enumC3751lM1;
        return strK1;
    }

    public final EnumC3751l W0(int i10, boolean z4, boolean z7) throws IOException {
        String str;
        if (i10 == 73) {
            if (this.f875o >= this.f876p && !Y0()) {
                k0(EnumC3751l.VALUE_NUMBER_FLOAT);
                throw null;
            }
            byte[] bArr = this.f2819u0;
            int i11 = this.f875o;
            this.f875o = i11 + 1;
            i10 = bArr[i11];
            if (i10 == 78) {
                str = z4 ? "-INF" : "+INF";
            } else if (i10 == 110) {
                str = z4 ? "-Infinity" : "+Infinity";
            }
            c1(3, str);
            if ((this.f30593a & f2809y0) != 0) {
                return J0(str, z4 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
            }
            throw new C3747h(this, Q.e("Non-standard token '", str, "': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow"));
        }
        if (e.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.b.a(this.f30593a) || z4) {
            m0(i10, z4 ? "expected digit (0-9) to follow minus sign, for valid numeric value" : "expected digit (0-9) for valid numeric value");
            throw null;
        }
        m0(43, "JSON spec does not allow numbers to have plus signs: enable `JsonReadFeature.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS` to allow");
        throw null;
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
            if (!this.f2814p0) {
                return this.f858V.g();
            }
            this.f2814p0 = false;
            return T0();
        }
        if (enumC3751l == EnumC3751l.START_ARRAY) {
            this.f883x = this.f883x.i(this.f881u, this.f882w);
        } else if (enumC3751l == EnumC3751l.START_OBJECT) {
            this.f883x = this.f883x.j(this.f881u, this.f882w);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001f, code lost:
    
        if (r13 != 44) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004d, code lost:
    
        if (r12.f883x.d() == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
    
        if (r12.f883x.f() != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005e, code lost:
    
        if ((r12.f30593a & F6.h.f2810z0) == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0060, code lost:
    
        r12.f875o--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0067, code lost:
    
        return z6.EnumC3751l.VALUE_NULL;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC3751l X0(int i10) throws IOException {
        int iV0;
        if (i10 != 39) {
            int i11 = f2809y0;
            if (i10 == 73) {
                c1(1, "Infinity");
                if ((this.f30593a & i11) != 0) {
                    return J0("Infinity", Double.POSITIVE_INFINITY);
                }
                h0("Non-standard token 'Infinity': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow");
                throw null;
            }
            if (i10 == 78) {
                c1(1, "NaN");
                if ((this.f30593a & i11) != 0) {
                    return J0("NaN", Double.NaN);
                }
                h0("Non-standard token 'NaN': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow");
                throw null;
            }
            if (i10 != 93) {
                if (i10 != 125) {
                    if (i10 == 43) {
                        if (this.f875o >= this.f876p && !Y0()) {
                            k0(EnumC3751l.VALUE_NUMBER_INT);
                            throw null;
                        }
                        byte[] bArr = this.f2819u0;
                        int i12 = this.f875o;
                        this.f875o = i12 + 1;
                        return W0(bArr[i12] & 255, false, true);
                    }
                }
            }
            l0(i10, "expected a value");
            throw null;
        }
        if ((this.f30593a & f2801A0) != 0) {
            n nVar = this.f858V;
            char[] cArrH = nVar.h();
            byte[] bArr2 = this.f2819u0;
            int i13 = 0;
            while (true) {
                if (this.f875o >= this.f876p) {
                    Z0();
                }
                if (i13 >= cArrH.length) {
                    cArrH = nVar.j();
                    i13 = 0;
                }
                int i14 = this.f876p;
                int length = (cArrH.length - i13) + this.f875o;
                if (length < i14) {
                    i14 = length;
                }
                while (true) {
                    int i15 = this.f875o;
                    if (i15 < i14) {
                        int i16 = i15 + 1;
                        this.f875o = i16;
                        int i17 = bArr2[i15] & 255;
                        if (i17 == 39) {
                            nVar.f3724i = i13;
                            return EnumC3751l.VALUE_STRING;
                        }
                        int i18 = f2805E0[i17];
                        if (i18 == 0 || i17 == 34) {
                            cArrH[i13] = (char) i17;
                            i13++;
                        } else {
                            if (i18 == 1) {
                                iV0 = v0();
                            } else if (i18 == 2) {
                                iV0 = P0(i17);
                            } else if (i18 == 3) {
                                iV0 = this.f876p - i16 >= 2 ? R0(i17) : Q0(i17);
                            } else {
                                if (i18 != 4) {
                                    if (i17 < 32) {
                                        E0(i17, "string value");
                                    }
                                    p1(i17);
                                    throw null;
                                }
                                int iS0 = S0(i17);
                                int i19 = i13 + 1;
                                cArrH[i13] = (char) ((iS0 >> 10) | 55296);
                                if (i19 >= cArrH.length) {
                                    cArrH = nVar.j();
                                    i13 = 0;
                                } else {
                                    i13 = i19;
                                }
                                iV0 = (iS0 & 1023) | Utf8.LOG_SURROGATE_HEADER;
                            }
                            if (i13 >= cArrH.length) {
                                cArrH = nVar.j();
                                i13 = 0;
                            }
                            cArrH[i13] = (char) iV0;
                            i13++;
                        }
                    }
                }
            }
        }
        if (!Character.isJavaIdentifierStart(i10)) {
            l0(i10, "expected a valid value ".concat(F0()));
            throw null;
        }
        t1("" + ((char) i10), F0());
        throw null;
    }

    @Override // z6.AbstractC3748i
    public final EnumC3751l Y() throws IOException {
        EnumC3751l enumC3751lM1;
        EnumC3751l enumC3751l = this.f892c;
        EnumC3751l enumC3751l2 = EnumC3751l.FIELD_NAME;
        if (enumC3751l == enumC3751l2) {
            return f1();
        }
        this.f863b0 = 0;
        if (this.f2814p0) {
            z1();
        }
        int iF1 = F1();
        if (iF1 < 0) {
            close();
            this.f892c = null;
            return null;
        }
        this.f862a0 = null;
        if (iF1 == 93) {
            L0();
            EnumC3751l enumC3751l3 = EnumC3751l.END_ARRAY;
            this.f892c = enumC3751l3;
            return enumC3751l3;
        }
        if (iF1 == 125) {
            M0();
            EnumC3751l enumC3751l4 = EnumC3751l.END_OBJECT;
            this.f892c = enumC3751l4;
            return enumC3751l4;
        }
        if (this.f883x.k()) {
            if (iF1 != 44) {
                l0(iF1, "was expecting comma to separate " + this.f883x.h() + " entries");
                throw null;
            }
            iF1 = D1();
            if ((this.f30593a & f2807w0) != 0 && (iF1 == 93 || iF1 == 125)) {
                if (iF1 == 125) {
                    M0();
                    EnumC3751l enumC3751l5 = EnumC3751l.END_OBJECT;
                    this.f892c = enumC3751l5;
                    return enumC3751l5;
                }
                L0();
                EnumC3751l enumC3751l6 = EnumC3751l.END_ARRAY;
                this.f892c = enumC3751l6;
                return enumC3751l6;
            }
        }
        if (!this.f883x.e()) {
            H1();
            return g1(iF1);
        }
        this.f2816r0 = this.f878r;
        int i10 = this.f875o;
        this.f2815q0 = i10;
        this.f2817s0 = i10 - this.f879s;
        this.f883x.l(k1(iF1));
        this.f892c = enumC3751l2;
        int iV1 = v1();
        H1();
        if (iV1 == 34) {
            this.f2814p0 = true;
            this.f884y = EnumC3751l.VALUE_STRING;
            return this.f892c;
        }
        if (iV1 == 43) {
            enumC3751lM1 = e.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.b.a(this.f30593a) ? m1(false) : X0(iV1);
        } else if (iV1 == 91) {
            enumC3751lM1 = EnumC3751l.START_ARRAY;
        } else if (iV1 == 102) {
            a1();
            enumC3751lM1 = EnumC3751l.VALUE_FALSE;
        } else if (iV1 == 110) {
            b1();
            enumC3751lM1 = EnumC3751l.VALUE_NULL;
        } else if (iV1 == 116) {
            e1();
            enumC3751lM1 = EnumC3751l.VALUE_TRUE;
        } else if (iV1 == 123) {
            enumC3751lM1 = EnumC3751l.START_OBJECT;
        } else if (iV1 == 45) {
            enumC3751lM1 = m1(true);
        } else if (iV1 != 46) {
            switch (iV1) {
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
                    enumC3751lM1 = n1(iV1);
                    break;
                default:
                    enumC3751lM1 = X0(iV1);
                    break;
            }
        } else {
            enumC3751lM1 = j1(false);
        }
        this.f884y = enumC3751lM1;
        return this.f892c;
    }

    public final boolean Y0() throws IOException {
        byte[] bArr;
        int length;
        InputStream inputStream = this.f2818t0;
        if (inputStream == null || (length = (bArr = this.f2819u0).length) == 0) {
            return false;
        }
        int i10 = inputStream.read(bArr, 0, length);
        if (i10 <= 0) {
            r0();
            if (i10 == 0) {
                throw new IOException(C0542c0.k(new StringBuilder("InputStream.read() returned 0 characters when trying to read "), " bytes", this.f2819u0.length));
            }
            return false;
        }
        int i11 = this.f876p;
        this.f877q += (long) i11;
        this.f879s -= i11;
        this.f2815q0 -= i11;
        this.f875o = 0;
        this.f876p = i10;
        return true;
    }

    @Override // z6.AbstractC3748i
    public final int Z(C3740a c3740a, b7.h hVar) throws IOException {
        if (!this.f2814p0 || this.f892c != EnumC3751l.VALUE_STRING) {
            byte[] bArrH = h(c3740a);
            hVar.write(bArrH);
            return bArrH.length;
        }
        C6.c cVar = this.f873m;
        C6.c.a(cVar.f1679g);
        byte[] bArrA = cVar.e.a(3);
        cVar.f1679g = bArrA;
        try {
            return o1(c3740a, hVar, bArrA);
        } finally {
            cVar.b(bArrA);
        }
    }

    public final void Z0() throws IOException {
        if (Y0()) {
            return;
        }
        i0();
        throw null;
    }

    public final void a1() throws IOException {
        int i10;
        int i11 = this.f875o;
        if (i11 + 4 < this.f876p) {
            byte[] bArr = this.f2819u0;
            int i12 = i11 + 1;
            if (bArr[i11] == 97) {
                int i13 = i11 + 2;
                if (bArr[i12] == 108) {
                    int i14 = i11 + 3;
                    if (bArr[i13] == 115) {
                        int i15 = i11 + 4;
                        if (bArr[i14] == 101 && ((i10 = bArr[i15] & 255) < 48 || i10 == 93 || i10 == 125)) {
                            this.f875o = i15;
                            return;
                        }
                    }
                }
            }
        }
        d1(1, "false");
    }

    public final void b1() throws IOException {
        int i10;
        int i11 = this.f875o;
        if (i11 + 3 < this.f876p) {
            byte[] bArr = this.f2819u0;
            int i12 = i11 + 1;
            if (bArr[i11] == 117) {
                int i13 = i11 + 2;
                if (bArr[i12] == 108) {
                    int i14 = i11 + 3;
                    if (bArr[i13] == 108 && ((i10 = bArr[i14] & 255) < 48 || i10 == 93 || i10 == 125)) {
                        this.f875o = i14;
                        return;
                    }
                }
            }
        }
        d1(1, "null");
    }

    public final void c1(int i10, String str) throws IOException {
        int length = str.length();
        if (this.f875o + length >= this.f876p) {
            d1(i10, str);
            return;
        }
        while (this.f2819u0[this.f875o] == str.charAt(i10)) {
            int i11 = this.f875o + 1;
            this.f875o = i11;
            i10++;
            if (i10 >= length) {
                int i12 = this.f2819u0[i11] & 255;
                if (i12 < 48 || i12 == 93 || i12 == 125 || !Character.isJavaIdentifierPart((char) O0(i12))) {
                    return;
                }
                t1(str.substring(0, i10), F0());
                throw null;
            }
        }
        t1(str.substring(0, i10), F0());
        throw null;
    }

    public final void d1(int i10, String str) throws IOException {
        int i11;
        int i12;
        int length = str.length();
        do {
            if ((this.f875o >= this.f876p && !Y0()) || this.f2819u0[this.f875o] != str.charAt(i10)) {
                t1(str.substring(0, i10), F0());
                throw null;
            }
            i11 = this.f875o + 1;
            this.f875o = i11;
            i10++;
        } while (i10 < length);
        if ((i11 < this.f876p || Y0()) && (i12 = this.f2819u0[this.f875o] & 255) >= 48 && i12 != 93 && i12 != 125 && Character.isJavaIdentifierPart((char) O0(i12))) {
            t1(str.substring(0, i10), F0());
            throw null;
        }
    }

    public final void e1() throws IOException {
        int i10;
        int i11 = this.f875o;
        if (i11 + 3 < this.f876p) {
            byte[] bArr = this.f2819u0;
            int i12 = i11 + 1;
            if (bArr[i11] == 114) {
                int i13 = i11 + 2;
                if (bArr[i12] == 117) {
                    int i14 = i11 + 3;
                    if (bArr[i13] == 101 && ((i10 = bArr[i14] & 255) < 48 || i10 == 93 || i10 == 125)) {
                        this.f875o = i14;
                        return;
                    }
                }
            }
        }
        d1(1, com.xiaomi.onetrack.util.a.f20365i);
    }

    public final EnumC3751l f1() {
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

    public final EnumC3751l g1(int i10) throws IOException {
        if (i10 == 34) {
            this.f2814p0 = true;
            EnumC3751l enumC3751l = EnumC3751l.VALUE_STRING;
            this.f892c = enumC3751l;
            return enumC3751l;
        }
        if (i10 == 43) {
            if (e.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.b.a(this.f30593a)) {
                EnumC3751l enumC3751lM1 = m1(false);
                this.f892c = enumC3751lM1;
                return enumC3751lM1;
            }
            EnumC3751l enumC3751lX0 = X0(i10);
            this.f892c = enumC3751lX0;
            return enumC3751lX0;
        }
        if (i10 == 91) {
            this.f883x = this.f883x.i(this.f881u, this.f882w);
            EnumC3751l enumC3751l2 = EnumC3751l.START_ARRAY;
            this.f892c = enumC3751l2;
            return enumC3751l2;
        }
        if (i10 == 102) {
            a1();
            EnumC3751l enumC3751l3 = EnumC3751l.VALUE_FALSE;
            this.f892c = enumC3751l3;
            return enumC3751l3;
        }
        if (i10 == 110) {
            b1();
            EnumC3751l enumC3751l4 = EnumC3751l.VALUE_NULL;
            this.f892c = enumC3751l4;
            return enumC3751l4;
        }
        if (i10 == 116) {
            e1();
            EnumC3751l enumC3751l5 = EnumC3751l.VALUE_TRUE;
            this.f892c = enumC3751l5;
            return enumC3751l5;
        }
        if (i10 == 123) {
            this.f883x = this.f883x.j(this.f881u, this.f882w);
            EnumC3751l enumC3751l6 = EnumC3751l.START_OBJECT;
            this.f892c = enumC3751l6;
            return enumC3751l6;
        }
        if (i10 == 45) {
            EnumC3751l enumC3751lM12 = m1(true);
            this.f892c = enumC3751lM12;
            return enumC3751lM12;
        }
        if (i10 == 46) {
            EnumC3751l enumC3751lJ1 = j1(false);
            this.f892c = enumC3751lJ1;
            return enumC3751lJ1;
        }
        switch (i10) {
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
                EnumC3751l enumC3751lN1 = n1(i10);
                this.f892c = enumC3751lN1;
                return enumC3751lN1;
            default:
                EnumC3751l enumC3751lX02 = X0(i10);
                this.f892c = enumC3751lX02;
                return enumC3751lX02;
        }
    }

    @Override // z6.AbstractC3748i
    public final byte[] h(C3740a c3740a) throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l != EnumC3751l.VALUE_STRING && (enumC3751l != EnumC3751l.VALUE_EMBEDDED_OBJECT || this.f862a0 == null)) {
            h0("Current token (" + this.f892c + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
            throw null;
        }
        if (this.f2814p0) {
            try {
                this.f862a0 = N0(c3740a);
                this.f2814p0 = false;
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

    public final EnumC3751l i1(char[] cArr, int i10, int i11, boolean z4, int i12) throws IOException {
        boolean z7;
        n nVar = this.f858V;
        if (i11 == 46) {
            if (i10 >= cArr.length) {
                cArr = nVar.j();
                i10 = 0;
            }
            cArr[i10] = (char) i11;
            i10++;
            int i13 = 0;
            while (true) {
                if (this.f875o >= this.f876p && !Y0()) {
                    z7 = true;
                    break;
                }
                byte[] bArr = this.f2819u0;
                int i14 = this.f875o;
                this.f875o = i14 + 1;
                i11 = bArr[i14] & 255;
                if (i11 < 48 || i11 > 57) {
                    break;
                }
                i13++;
                if (i10 >= cArr.length) {
                    cArr = nVar.j();
                    i10 = 0;
                }
                cArr[i10] = (char) i11;
                i10++;
            }
            z7 = false;
            if (i13 == 0 && !e.ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS.b.a(this.f30593a)) {
                m0(i11, "Decimal point not followed by a digit");
                throw null;
            }
        } else {
            z7 = false;
        }
        if (i11 == 101 || i11 == 69) {
            if (i10 >= cArr.length) {
                cArr = nVar.j();
                i10 = 0;
            }
            int i15 = i10 + 1;
            cArr[i10] = (char) i11;
            if (this.f875o >= this.f876p) {
                Z0();
            }
            byte[] bArr2 = this.f2819u0;
            int i16 = this.f875o;
            this.f875o = i16 + 1;
            int i17 = bArr2[i16] & 255;
            if (i17 == 45 || i17 == 43) {
                if (i15 >= cArr.length) {
                    cArr = nVar.j();
                    i15 = 0;
                }
                int i18 = i15 + 1;
                cArr[i15] = (char) i17;
                if (this.f875o >= this.f876p) {
                    Z0();
                }
                byte[] bArr3 = this.f2819u0;
                int i19 = this.f875o;
                this.f875o = i19 + 1;
                i17 = bArr3[i19] & 255;
                i15 = i18;
            }
            i11 = i17;
            int i20 = 0;
            while (true) {
                if (i11 >= 48 && i11 <= 57) {
                    i20++;
                    if (i15 >= cArr.length) {
                        cArr = nVar.j();
                        i15 = 0;
                    }
                    int i21 = i15 + 1;
                    cArr[i15] = (char) i11;
                    if (this.f875o >= this.f876p && !Y0()) {
                        z7 = true;
                        i15 = i21;
                        break;
                    }
                    byte[] bArr4 = this.f2819u0;
                    int i22 = this.f875o;
                    this.f875o = i22 + 1;
                    i11 = bArr4[i22] & 255;
                    i15 = i21;
                } else {
                    break;
                }
            }
            if (i20 == 0) {
                m0(i11, "Exponent indicator not followed by a digit");
                throw null;
            }
            i10 = i15;
        }
        if (!z7) {
            this.f875o--;
            if (this.f883x.f()) {
                J1(i11);
            }
        }
        nVar.f3724i = i10;
        this.f871j0 = z4;
        this.f872k0 = i12;
        this.f863b0 = 0;
        return EnumC3751l.VALUE_NUMBER_FLOAT;
    }

    public final EnumC3751l j1(boolean z4) throws IOException {
        if (!e.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.b.a(this.f30593a)) {
            return X0(46);
        }
        char[] cArrH = this.f858V.h();
        int i10 = 0;
        if (z4) {
            cArrH[0] = NameUtil.HYPHEN;
            i10 = 1;
        }
        return i1(cArrH, i10, 46, z4, 0);
    }

    @Override // z6.AbstractC3748i
    public final AbstractC3752m k() {
        return this.f2811m0;
    }

    public final String k1(int i10) throws IOException {
        String strM;
        String strK1;
        int i11 = i10;
        int[] iArr = f2806F0;
        int i12 = 0;
        if (i11 != 34) {
            G6.a aVar = this.f2812n0;
            if (i11 != 39 || (this.f30593a & f2801A0) == 0) {
                if ((this.f30593a & f2802B0) == 0) {
                    l0((char) O0(i10), "was expecting double-quote to start field name");
                    throw null;
                }
                int[] iArr2 = C6.a.f1669h;
                if (iArr2[i11] != 0) {
                    l0(i11, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
                    throw null;
                }
                int[] iArrH0 = this.f2813o0;
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    if (i12 < 4) {
                        i12++;
                        i14 = i11 | (i14 << 8);
                    } else {
                        if (i13 >= iArrH0.length) {
                            iArrH0 = A6.b.H0(iArrH0.length, iArrH0);
                            this.f2813o0 = iArrH0;
                        }
                        iArrH0[i13] = i14;
                        i14 = i11;
                        i13++;
                        i12 = 1;
                    }
                    if (this.f875o >= this.f876p && !Y0()) {
                        EnumC3751l enumC3751l = EnumC3751l.NOT_AVAILABLE;
                        j0(" in field name");
                        throw null;
                    }
                    byte[] bArr = this.f2819u0;
                    int i15 = this.f875o;
                    i11 = bArr[i15] & 255;
                    if (iArr2[i11] != 0) {
                        if (i12 > 0) {
                            if (i13 >= iArrH0.length) {
                                iArrH0 = A6.b.H0(iArrH0.length, iArrH0);
                                this.f2813o0 = iArrH0;
                            }
                            iArrH0[i13] = i14;
                            i13++;
                        }
                        strM = aVar.m(i13, iArrH0);
                        if (strM == null) {
                            strK1 = K1(i13, i12, iArrH0);
                        }
                    } else {
                        this.f875o = i15 + 1;
                    }
                }
                return strM;
            }
            if (this.f875o >= this.f876p && !Y0()) {
                EnumC3751l enumC3751l2 = EnumC3751l.NOT_AVAILABLE;
                j0(": was expecting closing ''' for field name");
                throw null;
            }
            byte[] bArr2 = this.f2819u0;
            int i16 = this.f875o;
            this.f875o = i16 + 1;
            int iV0 = bArr2[i16] & 255;
            if (iV0 == 39) {
                return "";
            }
            int[] iArrH02 = this.f2813o0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            for (int i20 = 39; iV0 != i20; i20 = 39) {
                if (iArr[iV0] != 0 && iV0 != 34) {
                    if (iV0 != 92) {
                        E0(iV0, "name");
                    } else {
                        iV0 = v0();
                    }
                    if (iV0 > 127) {
                        if (i17 >= 4) {
                            if (i18 >= iArrH02.length) {
                                iArrH02 = A6.b.H0(iArrH02.length, iArrH02);
                                this.f2813o0 = iArrH02;
                            }
                            iArrH02[i18] = i19;
                            i19 = 0;
                            i18++;
                            i17 = 0;
                        }
                        if (iV0 < 2048) {
                            i19 = (i19 << 8) | (iV0 >> 6) | 192;
                            i17++;
                        } else {
                            int i21 = (i19 << 8) | (iV0 >> 12) | 224;
                            int i22 = i17 + 1;
                            if (i22 >= 4) {
                                if (i18 >= iArrH02.length) {
                                    iArrH02 = A6.b.H0(iArrH02.length, iArrH02);
                                    this.f2813o0 = iArrH02;
                                }
                                iArrH02[i18] = i21;
                                i21 = 0;
                                i18++;
                                i22 = 0;
                            }
                            i19 = (i21 << 8) | ((iV0 >> 6) & 63) | 128;
                            i17 = i22 + 1;
                        }
                        iV0 = (iV0 & 63) | 128;
                    }
                }
                if (i17 < 4) {
                    i17++;
                    i19 = iV0 | (i19 << 8);
                } else {
                    if (i18 >= iArrH02.length) {
                        iArrH02 = A6.b.H0(iArrH02.length, iArrH02);
                        this.f2813o0 = iArrH02;
                    }
                    iArrH02[i18] = i19;
                    i19 = iV0;
                    i18++;
                    i17 = 1;
                }
                if (this.f875o >= this.f876p && !Y0()) {
                    EnumC3751l enumC3751l3 = EnumC3751l.NOT_AVAILABLE;
                    j0(" in field name");
                    throw null;
                }
                byte[] bArr3 = this.f2819u0;
                int i23 = this.f875o;
                this.f875o = i23 + 1;
                iV0 = bArr3[i23] & 255;
            }
            if (i17 > 0) {
                if (i18 >= iArrH02.length) {
                    iArrH02 = A6.b.H0(iArrH02.length, iArrH02);
                    this.f2813o0 = iArrH02;
                }
                iArrH02[i18] = h1(i19, i17);
                i18++;
            }
            strM = aVar.m(i18, iArrH02);
            if (strM == null) {
                strK1 = K1(i18, i17, iArrH02);
                return strK1;
            }
            return strM;
        }
        int i24 = this.f875o;
        int i25 = i24 + 13;
        int i26 = this.f876p;
        if (i25 > i26) {
            if (i24 >= i26 && !Y0()) {
                EnumC3751l enumC3751l4 = EnumC3751l.NOT_AVAILABLE;
                j0(": was expecting closing '\"' for name");
                throw null;
            }
            byte[] bArr4 = this.f2819u0;
            int i27 = this.f875o;
            this.f875o = i27 + 1;
            int i28 = bArr4[i27] & 255;
            return i28 == 34 ? "" : Q1(0, 0, i28, 0, this.f2813o0);
        }
        byte[] bArr5 = this.f2819u0;
        int i29 = i24 + 1;
        this.f875o = i29;
        int i30 = bArr5[i24] & 255;
        if (iArr[i30] != 0) {
            return i30 == 34 ? "" : Q1(0, 0, i30, 0, this.f2813o0);
        }
        int i31 = i24 + 2;
        this.f875o = i31;
        int i32 = bArr5[i29] & 255;
        if (iArr[i32] != 0) {
            return i32 == 34 ? L1(i30, 1) : Q1(0, i30, i32, 1, this.f2813o0);
        }
        int i33 = i32 | (i30 << 8);
        int i34 = i24 + 3;
        this.f875o = i34;
        int i35 = bArr5[i31] & 255;
        if (iArr[i35] != 0) {
            return i35 == 34 ? L1(i33, 2) : Q1(0, i33, i35, 2, this.f2813o0);
        }
        int i36 = i35 | (i33 << 8);
        int i37 = i24 + 4;
        this.f875o = i37;
        int i38 = bArr5[i34] & 255;
        if (iArr[i38] != 0) {
            return i38 == 34 ? L1(i36, 3) : Q1(0, i36, i38, 3, this.f2813o0);
        }
        int i39 = (i36 << 8) | i38;
        int i40 = i24 + 5;
        this.f875o = i40;
        int i41 = bArr5[i37] & 255;
        if (iArr[i41] != 0) {
            return i41 == 34 ? L1(i39, 4) : Q1(0, i39, i41, 4, this.f2813o0);
        }
        int i42 = i24 + 6;
        this.f875o = i42;
        int i43 = bArr5[i40] & 255;
        if (iArr[i43] != 0) {
            if (i43 == 34) {
                return M1(i39, i41, 1);
            }
            int[] iArr3 = this.f2813o0;
            iArr3[0] = i39;
            return Q1(1, i41, i43, 1, iArr3);
        }
        int i44 = (i41 << 8) | i43;
        int i45 = i24 + 7;
        this.f875o = i45;
        int i46 = bArr5[i42] & 255;
        if (iArr[i46] != 0) {
            if (i46 == 34) {
                return M1(i39, i44, 2);
            }
            int[] iArr4 = this.f2813o0;
            iArr4[0] = i39;
            return Q1(1, i44, i46, 2, iArr4);
        }
        int i47 = (i44 << 8) | i46;
        int i48 = i24 + 8;
        this.f875o = i48;
        int i49 = bArr5[i45] & 255;
        if (iArr[i49] != 0) {
            if (i49 == 34) {
                return M1(i39, i47, 3);
            }
            int[] iArr5 = this.f2813o0;
            iArr5[0] = i39;
            return Q1(1, i47, i49, 3, iArr5);
        }
        int i50 = (i47 << 8) | i49;
        int i51 = i24 + 9;
        this.f875o = i51;
        int i52 = bArr5[i48] & 255;
        if (iArr[i52] != 0) {
            if (i52 == 34) {
                return M1(i39, i50, 4);
            }
            int[] iArr6 = this.f2813o0;
            iArr6[0] = i39;
            return Q1(1, i50, i52, 4, iArr6);
        }
        int i53 = i24 + 10;
        this.f875o = i53;
        int i54 = bArr5[i51] & 255;
        if (iArr[i54] != 0) {
            return i54 == 34 ? N1(i39, i50, i52, 1) : R1(i39, i50, i52, i54, 1);
        }
        int i55 = i54 | (i52 << 8);
        int i56 = i24 + 11;
        this.f875o = i56;
        int i57 = bArr5[i53] & 255;
        if (iArr[i57] != 0) {
            return i57 == 34 ? N1(i39, i50, i55, 2) : R1(i39, i50, i55, i57, 2);
        }
        int i58 = (i55 << 8) | i57;
        int i59 = i24 + 12;
        this.f875o = i59;
        int i60 = bArr5[i56] & 255;
        if (iArr[i60] != 0) {
            return i60 == 34 ? N1(i39, i50, i58, 3) : R1(i39, i50, i58, i60, 3);
        }
        int i61 = (i58 << 8) | i60;
        this.f875o = i25;
        int i62 = bArr5[i59] & 255;
        if (iArr[i62] != 0) {
            return i62 == 34 ? N1(i39, i50, i61, 4) : R1(i39, i50, i61, i62, 4);
        }
        int[] iArr7 = this.f2813o0;
        iArr7[0] = i39;
        iArr7[1] = i50;
        iArr7[2] = i61;
        int i63 = 3;
        while (true) {
            int i64 = this.f875o;
            int i65 = i64 + 4;
            if (i65 > this.f876p) {
                return Q1(i63, 0, i62, 0, this.f2813o0);
            }
            int i66 = i64 + 1;
            this.f875o = i66;
            int i67 = bArr5[i64] & 255;
            if (iArr[i67] != 0) {
                if (i67 == 34) {
                    return O1(this.f2813o0, i63, i62, 1);
                }
                return Q1(i63, i62, i67, 1, this.f2813o0);
            }
            int i68 = (i62 << 8) | i67;
            int i69 = i64 + 2;
            this.f875o = i69;
            int i70 = bArr5[i66] & 255;
            if (iArr[i70] != 0) {
                return i70 == 34 ? O1(this.f2813o0, i63, i68, 2) : Q1(i63, i68, i70, 2, this.f2813o0);
            }
            int i71 = (i68 << 8) | i70;
            int i72 = i64 + 3;
            this.f875o = i72;
            int i73 = bArr5[i69] & 255;
            if (iArr[i73] != 0) {
                return i73 == 34 ? O1(this.f2813o0, i63, i71, 3) : Q1(i63, i71, i73, 3, this.f2813o0);
            }
            int i74 = (i71 << 8) | i73;
            this.f875o = i65;
            int i75 = bArr5[i72] & 255;
            if (iArr[i75] != 0) {
                return i75 == 34 ? O1(this.f2813o0, i63, i74, 4) : Q1(i63, i74, i75, 4, this.f2813o0);
            }
            int[] iArr8 = this.f2813o0;
            if (i63 >= iArr8.length) {
                this.f2813o0 = A6.b.H0(i63, iArr8);
            }
            this.f2813o0[i63] = i74;
            i62 = i75;
            i63++;
        }
    }

    @Override // z6.AbstractC3748i
    public final C3746g l() {
        return new C3746g(s0(), this.f877q + ((long) this.f875o), -1L, this.f878r, (this.f875o - this.f879s) + 1);
    }

    public final EnumC3751l l1(char[] cArr, int i10, boolean z4, int i11) throws IOException {
        n nVar;
        int i12;
        int i13;
        char[] cArrJ = cArr;
        int i14 = i10;
        int i15 = i11;
        while (true) {
            int i16 = this.f875o;
            int i17 = this.f876p;
            nVar = this.f858V;
            if (i16 >= i17 && !Y0()) {
                nVar.f3724i = i14;
                return K0(i15, z4);
            }
            byte[] bArr = this.f2819u0;
            i12 = this.f875o;
            this.f875o = i12 + 1;
            i13 = bArr[i12] & 255;
            if (i13 > 57 || i13 < 48) {
                break;
            }
            if (i14 >= cArrJ.length) {
                i14 = 0;
                cArrJ = nVar.j();
            }
            cArrJ[i14] = (char) i13;
            i15++;
            i14++;
        }
        if (i13 == 46 || i13 == 101 || i13 == 69) {
            return i1(cArrJ, i14, i13, z4, i15);
        }
        this.f875o = i12;
        nVar.f3724i = i14;
        if (this.f883x.f()) {
            J1(this.f2819u0[this.f875o] & 255);
        }
        return K0(i15, z4);
    }

    public final EnumC3751l m1(boolean z4) throws IOException {
        int i10;
        int i11;
        n nVar = this.f858V;
        char[] cArrH = nVar.h();
        int i12 = 0;
        if (z4) {
            cArrH[0] = NameUtil.HYPHEN;
            i12 = 1;
        }
        if (this.f875o >= this.f876p) {
            Z0();
        }
        byte[] bArr = this.f2819u0;
        int i13 = this.f875o;
        this.f875o = i13 + 1;
        int iI1 = bArr[i13] & 255;
        if (iI1 <= 48) {
            if (iI1 != 48) {
                return iI1 == 46 ? j1(z4) : W0(iI1, z4, true);
            }
            iI1 = I1();
        } else if (iI1 > 57) {
            return W0(iI1, z4, true);
        }
        int i14 = i12 + 1;
        cArrH[i12] = (char) iI1;
        int iMin = Math.min(this.f876p, (this.f875o + cArrH.length) - i14);
        int i15 = 1;
        while (true) {
            i10 = this.f875o;
            if (i10 >= iMin) {
                return l1(cArrH, i14, z4, i15);
            }
            byte[] bArr2 = this.f2819u0;
            this.f875o = i10 + 1;
            i11 = bArr2[i10] & 255;
            if (i11 < 48 || i11 > 57) {
                break;
            }
            i15++;
            cArrH[i14] = (char) i11;
            i14++;
        }
        if (i11 == 46 || i11 == 101 || i11 == 69) {
            return i1(cArrH, i14, i11, z4, i15);
        }
        this.f875o = i10;
        nVar.f3724i = i14;
        if (this.f883x.f()) {
            J1(i11);
        }
        return K0(i15, z4);
    }

    public final EnumC3751l n1(int i10) throws IOException {
        int i11;
        int i12;
        n nVar = this.f858V;
        char[] cArrH = nVar.h();
        if (i10 == 48) {
            i10 = I1();
        }
        cArrH[0] = (char) i10;
        int i13 = 1;
        int iMin = Math.min(this.f876p, (this.f875o + cArrH.length) - 1);
        int i14 = 1;
        while (true) {
            i11 = this.f875o;
            if (i11 >= iMin) {
                return l1(cArrH, i13, false, i14);
            }
            byte[] bArr = this.f2819u0;
            this.f875o = i11 + 1;
            i12 = bArr[i11] & 255;
            if (i12 < 48 || i12 > 57) {
                break;
            }
            i14++;
            cArrH[i13] = (char) i12;
            i13++;
        }
        if (i12 == 46 || i12 == 101 || i12 == 69) {
            return i1(cArrH, i13, i12, false, i14);
        }
        this.f875o = i11;
        nVar.f3724i = i13;
        if (this.f883x.f()) {
            J1(i12);
        }
        return K0(i14, false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r18v0, resolved type: b7.h */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int o1(C3740a c3740a, b7.h hVar, byte[] bArr) throws IOException {
        char c6;
        int i10;
        int iD;
        int iD2;
        int iD3;
        ?? r52;
        char c10 = 3;
        int length = bArr.length - 3;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (this.f875o >= this.f876p) {
                Z0();
            }
            byte[] bArr2 = this.f2819u0;
            int i14 = this.f875o;
            this.f875o = i14 + 1;
            int i15 = bArr2[i14] & 255;
            if (i15 > 32) {
                int iD4 = c3740a.d(i15);
                if (iD4 >= 0) {
                    if (i12 > length) {
                        i13 += i12;
                        hVar.write(bArr, i11, i12);
                        i12 = i11;
                    }
                    if (this.f875o >= this.f876p) {
                        Z0();
                    }
                    byte[] bArr3 = this.f2819u0;
                    int i16 = this.f875o;
                    this.f875o = i16 + 1;
                    int i17 = bArr3[i16] & 255;
                    iD = c3740a.d(i17);
                    if (iD < 0) {
                        iD = u0(c3740a, i17, 1);
                    }
                    int i18 = (iD4 << 6) | iD;
                    if (this.f875o >= this.f876p) {
                        Z0();
                    }
                    byte[] bArr4 = this.f2819u0;
                    int i19 = this.f875o;
                    this.f875o = i19 + 1;
                    int i20 = bArr4[i19] & 255;
                    iD2 = c3740a.d(i20);
                    boolean z4 = c3740a.f30563g;
                    if (iD2 < 0) {
                        if (iD2 != -2) {
                            if (i20 == 34) {
                                int i21 = i12 + 1;
                                bArr[i12] = (byte) (i18 >> 4);
                                if (z4) {
                                    this.f875o--;
                                    h0(c3740a.h());
                                    throw null;
                                }
                                i12 = i21;
                            } else {
                                iD2 = u0(c3740a, i20, 2);
                            }
                        }
                        if (iD2 == -2) {
                            if (this.f875o >= this.f876p) {
                                Z0();
                            }
                            byte[] bArr5 = this.f2819u0;
                            int i22 = this.f875o;
                            this.f875o = i22 + 1;
                            int i23 = bArr5[i22] & 255;
                            char c11 = c3740a.e;
                            if (i23 != c11 && u0(c3740a, i23, 3) != -2) {
                                throw A6.b.I0(c3740a, i23, 3, "expected padding character '" + c11 + "'");
                            }
                            bArr[i12] = (byte) (i18 >> 4);
                            i12++;
                            c10 = 3;
                            i11 = 0;
                        }
                    }
                    int i24 = (i18 << 6) | iD2;
                    if (this.f875o >= this.f876p) {
                        Z0();
                    }
                    byte[] bArr6 = this.f2819u0;
                    int i25 = this.f875o;
                    this.f875o = i25 + 1;
                    int i26 = bArr6[i25] & 255;
                    iD3 = c3740a.d(i26);
                    if (iD3 >= 0) {
                        if (iD3 == -2) {
                            i10 = 0;
                            c6 = 3;
                        } else if (i26 == 34) {
                            int i27 = i12 + 1;
                            bArr[i12] = (byte) (i24 >> 10);
                            i12 += 2;
                            bArr[i27] = (byte) (i24 >> 2);
                            if (z4) {
                                this.f875o--;
                                h0(c3740a.h());
                                throw null;
                            }
                        } else {
                            i10 = 0;
                            c6 = 3;
                            iD3 = u0(c3740a, i26, 3);
                        }
                        if (iD3 == -2) {
                            int i28 = i12 + 1;
                            bArr[i12] = (byte) (i24 >> 10);
                            i12 += 2;
                            bArr[i28] = (byte) (i24 >> 2);
                        }
                        i11 = i10;
                        c10 = c6;
                    } else {
                        i10 = 0;
                        c6 = 3;
                    }
                    int i29 = (i24 << 6) | iD3;
                    bArr[i12] = (byte) (i29 >> 16);
                    int i30 = i12 + 2;
                    bArr[i12 + 1] = (byte) (i29 >> 8);
                    i12 += 3;
                    bArr[i30] = (byte) i29;
                    i11 = i10;
                    c10 = c6;
                } else {
                    if (i15 == 34) {
                        r52 = i11;
                        break;
                    }
                    iD4 = u0(c3740a, i15, i11);
                    if (iD4 < 0) {
                    }
                    if (i12 > length) {
                    }
                    if (this.f875o >= this.f876p) {
                    }
                    byte[] bArr32 = this.f2819u0;
                    int i162 = this.f875o;
                    this.f875o = i162 + 1;
                    int i172 = bArr32[i162] & 255;
                    iD = c3740a.d(i172);
                    if (iD < 0) {
                    }
                    int i182 = (iD4 << 6) | iD;
                    if (this.f875o >= this.f876p) {
                    }
                    byte[] bArr42 = this.f2819u0;
                    int i192 = this.f875o;
                    this.f875o = i192 + 1;
                    int i202 = bArr42[i192] & 255;
                    iD2 = c3740a.d(i202);
                    boolean z42 = c3740a.f30563g;
                    if (iD2 < 0) {
                    }
                    int i242 = (i182 << 6) | iD2;
                    if (this.f875o >= this.f876p) {
                    }
                    byte[] bArr62 = this.f2819u0;
                    int i252 = this.f875o;
                    this.f875o = i252 + 1;
                    int i262 = bArr62[i252] & 255;
                    iD3 = c3740a.d(i262);
                    if (iD3 >= 0) {
                    }
                    int i292 = (i242 << 6) | iD3;
                    bArr[i12] = (byte) (i292 >> 16);
                    int i302 = i12 + 2;
                    bArr[i12 + 1] = (byte) (i292 >> 8);
                    i12 += 3;
                    bArr[i302] = (byte) i292;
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
        this.f2814p0 = r52;
        if (i12 <= 0) {
            return i13;
        }
        int i31 = i13 + i12;
        hVar.write(bArr, r52, i12);
        return i31;
    }

    public final void p1(int i10) throws C3747h {
        if (i10 < 32) {
            n0(i10);
            throw null;
        }
        q1(i10);
        throw null;
    }

    public final void q1(int i10) throws C3747h {
        h0("Invalid UTF-8 start byte 0x" + Integer.toHexString(i10));
        throw null;
    }

    @Override // A6.b
    public final void r0() throws IOException {
        if (this.f2818t0 != null) {
            if (this.f873m.d || AbstractC3748i.a.AUTO_CLOSE_SOURCE.a(this.f30593a)) {
                this.f2818t0.close();
            }
            this.f2818t0 = null;
        }
    }

    public final void r1(int i10) throws C3747h {
        h0("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i10));
        throw null;
    }

    public final void s1(int i10, int i11) throws C3747h {
        this.f875o = i11;
        r1(i10);
        throw null;
    }

    public final void t1(String str, String str2) throws IOException {
        StringBuilder sb2 = new StringBuilder(str);
        while (true) {
            if (this.f875o >= this.f876p && !Y0()) {
                break;
            }
            byte[] bArr = this.f2819u0;
            int i10 = this.f875o;
            this.f875o = i10 + 1;
            char cO0 = (char) O0(bArr[i10]);
            if (!Character.isJavaIdentifierPart(cO0)) {
                break;
            }
            sb2.append(cO0);
            if (sb2.length() >= 256) {
                sb2.append("...");
                break;
            }
        }
        throw new C3747h(this, "Unrecognized token '" + ((Object) sb2) + "': was expecting " + str2);
    }

    public final void u1() throws IOException {
        if (this.f875o < this.f876p || Y0()) {
            byte[] bArr = this.f2819u0;
            int i10 = this.f875o;
            if (bArr[i10] == 10) {
                this.f875o = i10 + 1;
            }
        }
        this.f878r++;
        this.f879s = this.f875o;
    }

    @Override // A6.b
    public final char v0() throws IOException {
        if (this.f875o >= this.f876p && !Y0()) {
            EnumC3751l enumC3751l = EnumC3751l.NOT_AVAILABLE;
            j0(" in character escape sequence");
            throw null;
        }
        byte[] bArr = this.f2819u0;
        int i10 = this.f875o;
        this.f875o = i10 + 1;
        byte b = bArr[i10];
        if (b == 34 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            char cO0 = (char) O0(b);
            z0(cO0);
            return cO0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            if (this.f875o >= this.f876p && !Y0()) {
                EnumC3751l enumC3751l2 = EnumC3751l.NOT_AVAILABLE;
                j0(" in character escape sequence");
                throw null;
            }
            byte[] bArr2 = this.f2819u0;
            int i13 = this.f875o;
            this.f875o = i13 + 1;
            int i14 = bArr2[i13] & 255;
            int i15 = C6.a.f1672k[i14];
            if (i15 < 0) {
                l0(i14, "expected a hex-digit for character escape sequence");
                throw null;
            }
            i11 = (i11 << 4) | i15;
        }
        return (char) i11;
    }

    public final int v1() throws IOException {
        int i10 = this.f875o;
        if (i10 + 4 >= this.f876p) {
            return w1(false);
        }
        byte[] bArr = this.f2819u0;
        byte b = bArr[i10];
        if (b == 58) {
            int i11 = i10 + 1;
            this.f875o = i11;
            byte b4 = bArr[i11];
            if (b4 > 32) {
                if (b4 == 47 || b4 == 35) {
                    return w1(true);
                }
                this.f875o = i10 + 2;
                return b4;
            }
            if (b4 == 32 || b4 == 9) {
                int i12 = i10 + 2;
                this.f875o = i12;
                byte b10 = bArr[i12];
                if (b10 > 32) {
                    if (b10 == 47 || b10 == 35) {
                        return w1(true);
                    }
                    this.f875o = i10 + 3;
                    return b10;
                }
            }
            return w1(true);
        }
        if (b == 32 || b == 9) {
            int i13 = i10 + 1;
            this.f875o = i13;
            b = bArr[i13];
        }
        if (b != 58) {
            return w1(false);
        }
        int i14 = this.f875o;
        int i15 = i14 + 1;
        this.f875o = i15;
        byte b11 = bArr[i15];
        if (b11 > 32) {
            if (b11 == 47 || b11 == 35) {
                return w1(true);
            }
            this.f875o = i14 + 2;
            return b11;
        }
        if (b11 == 32 || b11 == 9) {
            int i16 = i14 + 2;
            this.f875o = i16;
            byte b12 = bArr[i16];
            if (b12 > 32) {
                if (b12 == 47 || b12 == 35) {
                    return w1(true);
                }
                this.f875o = i14 + 3;
                return b12;
            }
        }
        return w1(true);
    }

    public final int w1(boolean z4) throws IOException {
        while (true) {
            if (this.f875o >= this.f876p && !Y0()) {
                j0(" within/between " + this.f883x.h() + " entries");
                throw null;
            }
            byte[] bArr = this.f2819u0;
            int i10 = this.f875o;
            int i11 = i10 + 1;
            this.f875o = i11;
            int i12 = bArr[i10] & 255;
            if (i12 > 32) {
                if (i12 == 47) {
                    x1();
                } else if (i12 == 35 && (this.f30593a & f2804D0) != 0) {
                    y1();
                } else {
                    if (z4) {
                        return i12;
                    }
                    if (i12 != 58) {
                        l0(i12, "was expecting a colon to separate field name and value");
                        throw null;
                    }
                    z4 = true;
                }
            } else if (i12 == 32) {
                continue;
            } else if (i12 == 10) {
                this.f878r++;
                this.f879s = i11;
            } else if (i12 == 13) {
                u1();
            } else if (i12 != 9) {
                n0(i12);
                throw null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x006f, code lost:
    
        j0(" in a comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0072, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x1() throws IOException {
        if ((this.f30593a & f2803C0) == 0) {
            l0(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
            throw null;
        }
        if (this.f875o >= this.f876p && !Y0()) {
            j0(" in a comment");
            throw null;
        }
        byte[] bArr = this.f2819u0;
        int i10 = this.f875o;
        this.f875o = i10 + 1;
        int i11 = bArr[i10] & 255;
        if (i11 == 47) {
            y1();
            return;
        }
        if (i11 != 42) {
            l0(i11, "was expecting either '*' or '/' for a comment");
            throw null;
        }
        int[] iArr = C6.a.f1670i;
        while (true) {
            if (this.f875o >= this.f876p && !Y0()) {
                break;
            }
            byte[] bArr2 = this.f2819u0;
            int i12 = this.f875o;
            int i13 = i12 + 1;
            this.f875o = i13;
            int i14 = bArr2[i12] & 255;
            int i15 = iArr[i14];
            if (i15 != 0) {
                if (i15 == 2) {
                    A1();
                } else if (i15 == 3) {
                    B1();
                } else if (i15 == 4) {
                    C1();
                } else if (i15 == 10) {
                    this.f878r++;
                    this.f879s = i13;
                } else if (i15 == 13) {
                    u1();
                } else {
                    if (i15 != 42) {
                        p1(i14);
                        throw null;
                    }
                    if (i13 >= this.f876p && !Y0()) {
                        break;
                    }
                    byte[] bArr3 = this.f2819u0;
                    int i16 = this.f875o;
                    if (bArr3[i16] == 47) {
                        this.f875o = i16 + 1;
                        return;
                    }
                }
            }
        }
    }

    public final void y1() throws IOException {
        int[] iArr = C6.a.f1670i;
        while (true) {
            if (this.f875o >= this.f876p && !Y0()) {
                return;
            }
            byte[] bArr = this.f2819u0;
            int i10 = this.f875o;
            int i11 = i10 + 1;
            this.f875o = i11;
            int i12 = bArr[i10] & 255;
            int i13 = iArr[i12];
            if (i13 != 0) {
                if (i13 == 2) {
                    A1();
                } else if (i13 == 3) {
                    B1();
                } else if (i13 == 4) {
                    C1();
                } else if (i13 == 10) {
                    this.f878r++;
                    this.f879s = i11;
                    return;
                } else if (i13 == 13) {
                    u1();
                    return;
                } else if (i13 != 42 && i13 < 0) {
                    p1(i12);
                    throw null;
                }
            }
        }
    }

    public final void z1() throws IOException {
        this.f2814p0 = false;
        byte[] bArr = this.f2819u0;
        while (true) {
            int i10 = this.f875o;
            int i11 = this.f876p;
            if (i10 >= i11) {
                Z0();
                i10 = this.f875o;
                i11 = this.f876p;
            }
            while (true) {
                if (i10 >= i11) {
                    this.f875o = i10;
                    break;
                }
                int i12 = i10 + 1;
                int i13 = bArr[i10] & 255;
                int i14 = f2805E0[i13];
                if (i14 != 0) {
                    this.f875o = i12;
                    if (i13 == 34) {
                        return;
                    }
                    if (i14 == 1) {
                        v0();
                    } else if (i14 == 2) {
                        A1();
                    } else if (i14 == 3) {
                        B1();
                    } else if (i14 == 4) {
                        C1();
                    } else {
                        if (i13 >= 32) {
                            p1(i13);
                            throw null;
                        }
                        E0(i13, "string value");
                    }
                } else {
                    i10 = i12;
                }
            }
        }
    }
}
