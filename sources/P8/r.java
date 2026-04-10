package P8;

import P8.q;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigDecimal;
import javax.annotation.Nullable;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends q {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ByteString f7619m = ByteString.encodeUtf8("'\\");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ByteString f7620n = ByteString.encodeUtf8("\"\\");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ByteString f7621o = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ByteString f7622p = ByteString.encodeUtf8("\n\r");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ByteString f7623q = ByteString.encodeUtf8("*/");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BufferedSource f7624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Buffer f7625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7626i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f7627j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7628k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public String f7629l;

    public r(BufferedSource bufferedSource) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.f7624g = bufferedSource;
        this.f7625h = bufferedSource.getBuffer();
        o(6);
    }

    public final boolean A(int i10) throws IOException {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (i10 != 47 && i10 != 61) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        w();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0026, code lost:
    
        r1.skip(r3);
        r2 = P8.r.f7622p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        if (r6 != 47) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r5.request(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        w();
        r10 = r1.getByte(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
    
        if (r10 == 42) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        if (r10 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
    
        r1.readByte();
        r1.readByte();
        r5 = r5.indexOfElement(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        if (r5 == (-1)) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        r5 = r1.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005e, code lost:
    
        r1.skip(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        r1.readByte();
        r1.readByte();
        r2 = P8.r.f7623q;
        r5 = r5.indexOf(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        if (r5 == (-1)) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0075, code lost:
    
        if (r3 == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        r5 = r5 + ((long) r2.size());
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007e, code lost:
    
        r5 = r1.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0082, code lost:
    
        r1.skip(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0085, code lost:
    
        if (r3 == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0089, code lost:
    
        u("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0092, code lost:
    
        if (r6 != 35) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0094, code lost:
    
        w();
        r5 = r5.indexOfElement(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009d, code lost:
    
        if (r5 == (-1)) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009f, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a1, code lost:
    
        r5 = r1.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a5, code lost:
    
        r1.skip(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00aa, code lost:
    
        return r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int B(boolean z4) throws IOException {
        while (true) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                BufferedSource bufferedSource = this.f7624g;
                if (!bufferedSource.request(i11)) {
                    if (z4) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                long j10 = i10;
                Buffer buffer = this.f7625h;
                byte b = buffer.getByte(j10);
                if (b != 10 && b != 32 && b != 13 && b != 9) {
                    break;
                }
                i10 = i11;
            }
        }
    }

    public final String C(ByteString byteString) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jIndexOfElement = this.f7624g.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                u("Unterminated string");
                throw null;
            }
            Buffer buffer = this.f7625h;
            if (buffer.getByte(jIndexOfElement) != 92) {
                if (sb2 == null) {
                    String utf8 = buffer.readUtf8(jIndexOfElement);
                    buffer.readByte();
                    return utf8;
                }
                sb2.append(buffer.readUtf8(jIndexOfElement));
                buffer.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(buffer.readUtf8(jIndexOfElement));
            buffer.readByte();
            sb2.append(E());
        }
    }

    public final String D() throws IOException {
        long jIndexOfElement = this.f7624g.indexOfElement(f7621o);
        Buffer buffer = this.f7625h;
        return jIndexOfElement != -1 ? buffer.readUtf8(jIndexOfElement) : buffer.readUtf8();
    }

    public final char E() throws IOException {
        int i10;
        BufferedSource bufferedSource = this.f7624g;
        if (!bufferedSource.request(1L)) {
            u("Unterminated escape sequence");
            throw null;
        }
        Buffer buffer = this.f7625h;
        byte b = buffer.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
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
            if (this.e) {
                return (char) b;
            }
            u("Invalid escape sequence: \\" + ((char) b));
            throw null;
        }
        if (!bufferedSource.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c6 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            byte b4 = buffer.getByte(i11);
            char c10 = (char) (c6 << 4);
            if (b4 >= 48 && b4 <= 57) {
                i10 = b4 - 48;
            } else if (b4 >= 97 && b4 <= 102) {
                i10 = b4 - 87;
            } else {
                if (b4 < 65 || b4 > 70) {
                    u("\\u" + buffer.readUtf8(4L));
                    throw null;
                }
                i10 = b4 - 55;
            }
            c6 = (char) (i10 + c10);
        }
        buffer.skip(4L);
        return c6;
    }

    public final void F(ByteString byteString) throws IOException {
        while (true) {
            long jIndexOfElement = this.f7624g.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                u("Unterminated string");
                throw null;
            }
            Buffer buffer = this.f7625h;
            if (buffer.getByte(jIndexOfElement) != 92) {
                buffer.skip(jIndexOfElement + 1);
                return;
            } else {
                buffer.skip(jIndexOfElement + 1);
                E();
            }
        }
    }

    @Override // P8.q
    public final void a() throws IOException {
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 3) {
            o(1);
            this.d[this.f7607a - 1] = 0;
            this.f7626i = 0;
        } else {
            throw new n("Expected BEGIN_ARRAY but was " + m() + " at path " + getPath());
        }
    }

    @Override // P8.q
    public final void b() throws IOException {
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 1) {
            o(3);
            this.f7626i = 0;
        } else {
            throw new n("Expected BEGIN_OBJECT but was " + m() + " at path " + getPath());
        }
    }

    @Override // P8.q
    public final void c() throws IOException {
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        if (iX != 4) {
            throw new n("Expected END_ARRAY but was " + m() + " at path " + getPath());
        }
        int i10 = this.f7607a;
        this.f7607a = i10 - 1;
        int[] iArr = this.d;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f7626i = 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f7626i = 0;
        this.b[0] = 8;
        this.f7607a = 1;
        this.f7625h.clear();
        this.f7624g.close();
    }

    @Override // P8.q
    public final void d() throws IOException {
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        if (iX != 2) {
            throw new n("Expected END_OBJECT but was " + m() + " at path " + getPath());
        }
        int i10 = this.f7607a;
        int i11 = i10 - 1;
        this.f7607a = i11;
        this.f7608c[i11] = null;
        int[] iArr = this.d;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f7626i = 0;
    }

    @Override // P8.q
    public final boolean e() throws IOException {
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        return (iX == 2 || iX == 4 || iX == 18) ? false : true;
    }

    @Override // P8.q
    public final boolean f() throws IOException {
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 5) {
            this.f7626i = 0;
            int[] iArr = this.d;
            int i10 = this.f7607a - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iX == 6) {
            this.f7626i = 0;
            int[] iArr2 = this.d;
            int i11 = this.f7607a - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new n("Expected a boolean but was " + m() + " at path " + getPath());
    }

    @Override // P8.q
    public final double g() throws IOException {
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 16) {
            this.f7626i = 0;
            int[] iArr = this.d;
            int i10 = this.f7607a - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f7627j;
        }
        if (iX == 17) {
            this.f7629l = this.f7625h.readUtf8(this.f7628k);
        } else if (iX == 9) {
            this.f7629l = C(f7620n);
        } else if (iX == 8) {
            this.f7629l = C(f7619m);
        } else if (iX == 10) {
            this.f7629l = D();
        } else if (iX != 11) {
            throw new n("Expected a double but was " + m() + " at path " + getPath());
        }
        this.f7626i = 11;
        try {
            double d = Double.parseDouble(this.f7629l);
            if (!this.e && (Double.isNaN(d) || Double.isInfinite(d))) {
                throw new o("JSON forbids NaN and infinities: " + d + " at path " + getPath());
            }
            this.f7629l = null;
            this.f7626i = 0;
            int[] iArr2 = this.d;
            int i11 = this.f7607a - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return d;
        } catch (NumberFormatException unused) {
            throw new n("Expected a double but was " + this.f7629l + " at path " + getPath());
        }
    }

    @Override // P8.q
    public final int h() throws IOException {
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 16) {
            long j10 = this.f7627j;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f7626i = 0;
                int[] iArr = this.d;
                int i11 = this.f7607a - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new n("Expected an int but was " + this.f7627j + " at path " + getPath());
        }
        if (iX == 17) {
            this.f7629l = this.f7625h.readUtf8(this.f7628k);
        } else if (iX == 9 || iX == 8) {
            String strC = iX == 9 ? C(f7620n) : C(f7619m);
            this.f7629l = strC;
            try {
                int i12 = Integer.parseInt(strC);
                this.f7626i = 0;
                int[] iArr2 = this.d;
                int i13 = this.f7607a - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        } else if (iX != 11) {
            throw new n("Expected an int but was " + m() + " at path " + getPath());
        }
        this.f7626i = 11;
        try {
            double d = Double.parseDouble(this.f7629l);
            int i14 = (int) d;
            if (i14 != d) {
                throw new n("Expected an int but was " + this.f7629l + " at path " + getPath());
            }
            this.f7629l = null;
            this.f7626i = 0;
            int[] iArr3 = this.d;
            int i15 = this.f7607a - 1;
            iArr3[i15] = iArr3[i15] + 1;
            return i14;
        } catch (NumberFormatException unused2) {
            throw new n("Expected an int but was " + this.f7629l + " at path " + getPath());
        }
    }

    @Override // P8.q
    public final long i() throws IOException {
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 16) {
            this.f7626i = 0;
            int[] iArr = this.d;
            int i10 = this.f7607a - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f7627j;
        }
        if (iX == 17) {
            this.f7629l = this.f7625h.readUtf8(this.f7628k);
        } else if (iX == 9 || iX == 8) {
            String strC = iX == 9 ? C(f7620n) : C(f7619m);
            this.f7629l = strC;
            try {
                long j10 = Long.parseLong(strC);
                this.f7626i = 0;
                int[] iArr2 = this.d;
                int i11 = this.f7607a - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return j10;
            } catch (NumberFormatException unused) {
            }
        } else if (iX != 11) {
            throw new n("Expected a long but was " + m() + " at path " + getPath());
        }
        this.f7626i = 11;
        try {
            long jLongValueExact = new BigDecimal(this.f7629l).longValueExact();
            this.f7629l = null;
            this.f7626i = 0;
            int[] iArr3 = this.d;
            int i12 = this.f7607a - 1;
            iArr3[i12] = iArr3[i12] + 1;
            return jLongValueExact;
        } catch (ArithmeticException | NumberFormatException unused2) {
            throw new n("Expected a long but was " + this.f7629l + " at path " + getPath());
        }
    }

    @Override // P8.q
    public final String j() throws IOException {
        String strC;
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 14) {
            strC = D();
        } else if (iX == 13) {
            strC = C(f7620n);
        } else if (iX == 12) {
            strC = C(f7619m);
        } else {
            if (iX != 15) {
                throw new n("Expected a name but was " + m() + " at path " + getPath());
            }
            strC = this.f7629l;
            this.f7629l = null;
        }
        this.f7626i = 0;
        this.f7608c[this.f7607a - 1] = strC;
        return strC;
    }

    @Override // P8.q
    @Nullable
    public final void k() throws IOException {
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 7) {
            this.f7626i = 0;
            int[] iArr = this.d;
            int i10 = this.f7607a - 1;
            iArr[i10] = iArr[i10] + 1;
            return;
        }
        throw new n("Expected null but was " + m() + " at path " + getPath());
    }

    @Override // P8.q
    public final String l() throws IOException {
        String utf8;
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 10) {
            utf8 = D();
        } else if (iX == 9) {
            utf8 = C(f7620n);
        } else if (iX == 8) {
            utf8 = C(f7619m);
        } else if (iX == 11) {
            utf8 = this.f7629l;
            this.f7629l = null;
        } else if (iX == 16) {
            utf8 = Long.toString(this.f7627j);
        } else {
            if (iX != 17) {
                throw new n("Expected a string but was " + m() + " at path " + getPath());
            }
            utf8 = this.f7625h.readUtf8(this.f7628k);
        }
        this.f7626i = 0;
        int[] iArr = this.d;
        int i10 = this.f7607a - 1;
        iArr[i10] = iArr[i10] + 1;
        return utf8;
    }

    @Override // P8.q
    public final q.b m() throws IOException {
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        switch (iX) {
            case 1:
                return q.b.f7612c;
            case 2:
                return q.b.d;
            case 3:
                return q.b.f7611a;
            case 4:
                return q.b.b;
            case 5:
            case 6:
                return q.b.f7615h;
            case 7:
                return q.b.f7616i;
            case 8:
            case 9:
            case 10:
            case 11:
                return q.b.f7613f;
            case 12:
            case 13:
            case 14:
            case 15:
                return q.b.e;
            case 16:
            case 17:
                return q.b.f7614g;
            case 18:
                return q.b.f7617j;
            default:
                throw new AssertionError();
        }
    }

    @Override // P8.q
    public final void n() throws IOException {
        if (e()) {
            this.f7629l = j();
            this.f7626i = 11;
        }
    }

    @Override // P8.q
    public final int q(q.a aVar) throws IOException {
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        if (iX < 12 || iX > 15) {
            return -1;
        }
        if (iX == 15) {
            return y(this.f7629l, aVar);
        }
        int iSelect = this.f7624g.select(aVar.b);
        if (iSelect != -1) {
            this.f7626i = 0;
            this.f7608c[this.f7607a - 1] = aVar.f7610a[iSelect];
            return iSelect;
        }
        String str = this.f7608c[this.f7607a - 1];
        String strJ = j();
        int iY = y(strJ, aVar);
        if (iY == -1) {
            this.f7626i = 15;
            this.f7629l = strJ;
            this.f7608c[this.f7607a - 1] = str;
        }
        return iY;
    }

    @Override // P8.q
    public final int r(q.a aVar) throws IOException {
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        if (iX < 8 || iX > 11) {
            return -1;
        }
        if (iX == 11) {
            return z(this.f7629l, aVar);
        }
        int iSelect = this.f7624g.select(aVar.b);
        if (iSelect != -1) {
            this.f7626i = 0;
            int[] iArr = this.d;
            int i10 = this.f7607a - 1;
            iArr[i10] = iArr[i10] + 1;
            return iSelect;
        }
        String strL = l();
        int iZ = z(strL, aVar);
        if (iZ == -1) {
            this.f7626i = 11;
            this.f7629l = strL;
            this.d[this.f7607a - 1] = r0[r4] - 1;
        }
        return iZ;
    }

    @Override // P8.q
    public final void s() throws IOException {
        if (this.f7609f) {
            q.b bVarM = m();
            j();
            throw new n("Cannot skip unexpected " + bVarM + " at " + getPath());
        }
        int iX = this.f7626i;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 14) {
            long jIndexOfElement = this.f7624g.indexOfElement(f7621o);
            Buffer buffer = this.f7625h;
            if (jIndexOfElement == -1) {
                jIndexOfElement = buffer.size();
            }
            buffer.skip(jIndexOfElement);
        } else if (iX == 13) {
            F(f7620n);
        } else if (iX == 12) {
            F(f7619m);
        } else if (iX != 15) {
            throw new n("Expected a name but was " + m() + " at path " + getPath());
        }
        this.f7626i = 0;
        this.f7608c[this.f7607a - 1] = "null";
    }

    @Override // P8.q
    public final void t() throws IOException {
        if (this.f7609f) {
            throw new n("Cannot skip unexpected " + m() + " at " + getPath());
        }
        int i10 = 0;
        do {
            int iX = this.f7626i;
            if (iX == 0) {
                iX = x();
            }
            if (iX == 3) {
                o(1);
            } else if (iX == 1) {
                o(3);
            } else {
                if (iX == 4) {
                    i10--;
                    if (i10 < 0) {
                        throw new n("Expected a value but was " + m() + " at path " + getPath());
                    }
                    this.f7607a--;
                } else if (iX == 2) {
                    i10--;
                    if (i10 < 0) {
                        throw new n("Expected a value but was " + m() + " at path " + getPath());
                    }
                    this.f7607a--;
                } else {
                    Buffer buffer = this.f7625h;
                    if (iX == 14 || iX == 10) {
                        long jIndexOfElement = this.f7624g.indexOfElement(f7621o);
                        if (jIndexOfElement == -1) {
                            jIndexOfElement = buffer.size();
                        }
                        buffer.skip(jIndexOfElement);
                    } else if (iX == 9 || iX == 13) {
                        F(f7620n);
                    } else if (iX == 8 || iX == 12) {
                        F(f7619m);
                    } else if (iX == 17) {
                        buffer.skip(this.f7628k);
                    } else if (iX == 18) {
                        throw new n("Expected a value but was " + m() + " at path " + getPath());
                    }
                }
                this.f7626i = 0;
            }
            i10++;
            this.f7626i = 0;
        } while (i10 != 0);
        int[] iArr = this.d;
        int i11 = this.f7607a - 1;
        iArr[i11] = iArr[i11] + 1;
        this.f7608c[i11] = "null";
    }

    public final String toString() {
        return "JsonReader(" + this.f7624g + ")";
    }

    public final void w() throws IOException {
        if (this.e) {
            return;
        }
        u("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x01b2, code lost:
    
        if (A(r7) != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x01b5, code lost:
    
        if (r2 != 2) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x01b7, code lost:
    
        if (r5 == 0) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01bd, code lost:
    
        if (r16 != Long.MIN_VALUE) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01bf, code lost:
    
        if (r6 == 0) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x01c4, code lost:
    
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01c8, code lost:
    
        if (r16 != 0) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x01ca, code lost:
    
        if (r6 != 0) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01cc, code lost:
    
        if (r6 == 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x01ce, code lost:
    
        r8 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01d1, code lost:
    
        r8 = -r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x01d4, code lost:
    
        r19.f7627j = r8;
        r11.skip(r4);
        r10 = 16;
        r19.f7626i = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x01df, code lost:
    
        if (r2 == r3) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x01e2, code lost:
    
        if (r2 == 4) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x01e5, code lost:
    
        if (r2 != 7) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x01e7, code lost:
    
        r19.f7628k = r4;
        r10 = 17;
        r19.f7626i = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x013c, code lost:
    
        r3 = 2;
     */
    /* JADX WARN: Removed duplicated region for block: B:181:0x021f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int x() throws IOException {
        int i10;
        int iB;
        int i11;
        int i12;
        String str;
        String str2;
        char c6;
        int i13;
        long j10;
        int i14;
        int[] iArr = this.b;
        int i15 = 1;
        int i16 = this.f7607a - 1;
        int i17 = iArr[i16];
        BufferedSource bufferedSource = this.f7624g;
        Buffer buffer = this.f7625h;
        if (i17 == 1) {
            iArr[i16] = 2;
        } else if (i17 == 2) {
            int iB2 = B(true);
            buffer.readByte();
            if (iB2 != 44) {
                if (iB2 != 59) {
                    if (iB2 == 93) {
                        this.f7626i = 4;
                        return 4;
                    }
                    u("Unterminated array");
                    throw null;
                }
                w();
            }
        } else {
            if (i17 == 3 || i17 == 5) {
                iArr[i16] = 4;
                if (i17 == 5) {
                    int iB3 = B(true);
                    buffer.readByte();
                    if (iB3 != 44) {
                        if (iB3 != 59) {
                            if (iB3 == 125) {
                                this.f7626i = 2;
                                return 2;
                            }
                            u("Unterminated object");
                            throw null;
                        }
                        w();
                    }
                }
                int iB4 = B(true);
                if (iB4 == 34) {
                    buffer.readByte();
                    this.f7626i = 13;
                    return 13;
                }
                if (iB4 == 39) {
                    buffer.readByte();
                    w();
                    this.f7626i = 12;
                    return 12;
                }
                if (iB4 != 125) {
                    w();
                    if (A((char) iB4)) {
                        this.f7626i = 14;
                        return 14;
                    }
                    u("Expected name");
                    throw null;
                }
                if (i17 == 5) {
                    u("Expected name");
                    throw null;
                }
                buffer.readByte();
                this.f7626i = 2;
                return 2;
            }
            if (i17 == 4) {
                iArr[i16] = 5;
                int iB5 = B(true);
                buffer.readByte();
                if (iB5 != 58) {
                    if (iB5 != 61) {
                        u("Expected ':'");
                        throw null;
                    }
                    w();
                    if (bufferedSource.request(1L) && buffer.getByte(0L) == 62) {
                        buffer.readByte();
                    }
                }
            } else {
                if (i17 != 6) {
                    if (i17 == 7) {
                        i10 = 0;
                        if (B(false) == -1) {
                            this.f7626i = 18;
                            return 18;
                        }
                        w();
                    } else {
                        i10 = 0;
                        if (i17 == 9) {
                            throw null;
                        }
                        if (i17 == 8) {
                            throw new IllegalStateException("JsonReader is closed");
                        }
                    }
                    iB = B(true);
                    if (iB != 34) {
                        buffer.readByte();
                        this.f7626i = 9;
                        return 9;
                    }
                    if (iB == 39) {
                        w();
                        buffer.readByte();
                        this.f7626i = 8;
                        return 8;
                    }
                    if (iB == 44 || iB == 59) {
                        i11 = 1;
                    } else {
                        if (iB == 91) {
                            buffer.readByte();
                            this.f7626i = 3;
                            return 3;
                        }
                        if (iB == 93) {
                            i11 = 1;
                            if (i17 == 1) {
                                buffer.readByte();
                                this.f7626i = 4;
                                return 4;
                            }
                        } else {
                            if (iB == 123) {
                                buffer.readByte();
                                this.f7626i = 1;
                                return 1;
                            }
                            byte b = buffer.getByte(0L);
                            if (b == 116 || b == 84) {
                                i12 = 5;
                                str2 = com.xiaomi.onetrack.util.a.f20365i;
                                str = "TRUE";
                            } else if (b == 102 || b == 70) {
                                i12 = 6;
                                str2 = "false";
                                str = "FALSE";
                            } else {
                                if (b == 110 || b == 78) {
                                    i12 = 7;
                                    str2 = "null";
                                    str = "NULL";
                                }
                                i12 = i10;
                                if (i12 == 0) {
                                    return i12;
                                }
                                int i18 = i10;
                                int i19 = i18;
                                int i20 = i19;
                                int i21 = 1;
                                long j11 = 0;
                                while (true) {
                                    int i22 = i19 + 1;
                                    long j12 = j11;
                                    if (!bufferedSource.request(i22)) {
                                        break;
                                    }
                                    byte b4 = buffer.getByte(i19);
                                    if (b4 != 43) {
                                        if (b4 == 69 || b4 == 101) {
                                            if (i18 != 2 && i18 != 4) {
                                                break;
                                            }
                                            j11 = j12;
                                            i18 = 5;
                                            i19 = i22;
                                            i15 = 1;
                                        } else if (b4 == 45) {
                                            j10 = j12;
                                            i14 = 6;
                                            if (i18 == 0) {
                                                j11 = j10;
                                                i18 = 1;
                                                i20 = 1;
                                                i19 = i22;
                                                i15 = 1;
                                            } else {
                                                if (i18 != 5) {
                                                    break;
                                                }
                                                i18 = i14;
                                                j11 = j10;
                                                i19 = i22;
                                                i15 = 1;
                                            }
                                        } else if (b4 == 46) {
                                            if (i18 != 2) {
                                                break;
                                            }
                                            j11 = j12;
                                            i18 = 3;
                                            i19 = i22;
                                            i15 = 1;
                                        } else {
                                            if (b4 < 48 || b4 > 57) {
                                                break;
                                            }
                                            if (i18 == i15 || i18 == 0) {
                                                j11 = -(b4 - 48);
                                                i18 = 2;
                                            } else if (i18 == 2) {
                                                if (j12 == 0) {
                                                    break;
                                                }
                                                j11 = (10 * j12) - ((long) (b4 - 48));
                                                i21 &= (j12 > okio.internal.Buffer.OVERFLOW_ZONE || (j12 == okio.internal.Buffer.OVERFLOW_ZONE && j11 < j12)) ? 1 : i10;
                                            } else if (i18 == 3) {
                                                j11 = j12;
                                                i18 = 4;
                                            } else if (i18 == 5 || i18 == 6) {
                                                j11 = j12;
                                                i18 = 7;
                                            } else {
                                                j11 = j12;
                                            }
                                            i19 = i22;
                                            i15 = 1;
                                        }
                                        if (i13 == 0) {
                                            return i13;
                                        }
                                        if (!A(buffer.getByte(0L))) {
                                            u("Expected value");
                                            throw null;
                                        }
                                        w();
                                        this.f7626i = 10;
                                        return 10;
                                    }
                                    j10 = j12;
                                    i14 = 6;
                                    if (i18 != 5) {
                                        break;
                                    }
                                    i18 = i14;
                                    j11 = j10;
                                    i19 = i22;
                                    i15 = 1;
                                }
                                i13 = i10;
                                if (i13 == 0) {
                                }
                            }
                            int length = str2.length();
                            int i23 = 1;
                            while (true) {
                                if (i23 < length) {
                                    int i24 = i23 + 1;
                                    if (!bufferedSource.request(i24) || ((c6 = buffer.getByte(i23)) != str2.charAt(i23) && c6 != str.charAt(i23))) {
                                        break;
                                    }
                                    i23 = i24;
                                } else if (!bufferedSource.request(length + 1) || !A(buffer.getByte(length))) {
                                    buffer.skip(length);
                                    this.f7626i = i12;
                                }
                            }
                            i12 = i10;
                            if (i12 == 0) {
                            }
                        }
                    }
                    if (i17 != i11 && i17 != 2) {
                        u("Unexpected value");
                        throw null;
                    }
                    w();
                    this.f7626i = 7;
                    return 7;
                }
                iArr[i16] = 7;
            }
        }
        i10 = 0;
        iB = B(true);
        if (iB != 34) {
        }
    }

    public final int y(String str, q.a aVar) {
        int length = aVar.f7610a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f7610a[i10])) {
                this.f7626i = 0;
                this.f7608c[this.f7607a - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    public final int z(String str, q.a aVar) {
        int length = aVar.f7610a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f7610a[i10])) {
                this.f7626i = 0;
                int[] iArr = this.d;
                int i11 = this.f7607a - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
        }
        return -1;
    }
}
