package x;

import androidx.annotation.Nullable;
import com.xiaomi.continuity.channel.g;
import java.io.EOFException;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import x.AbstractC3610b;

/* JADX INFO: renamed from: x.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3611c extends AbstractC3610b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ByteString f29984l = ByteString.encodeUtf8("'\\");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ByteString f29985m = ByteString.encodeUtf8("\"\\");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ByteString f29986n = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BufferedSource f29987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Buffer f29988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f29990i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f29991j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public String f29992k;

    static {
        ByteString.encodeUtf8("\n\r");
        ByteString.encodeUtf8("*/");
    }

    public C3611c(BufferedSource bufferedSource) {
        this.b = new int[32];
        this.f29974c = new String[32];
        this.d = new int[32];
        this.f29989h = 0;
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.f29987f = bufferedSource;
        this.f29988g = bufferedSource.getBuffer();
        k(6);
    }

    @Override // x.AbstractC3610b
    public final void a() throws IOException {
        int iQ = this.f29989h;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 3) {
            k(1);
            this.d[this.f29973a - 1] = 0;
            this.f29989h = 0;
        } else {
            throw new g("Expected BEGIN_ARRAY but was " + j() + " at path " + getPath());
        }
    }

    @Override // x.AbstractC3610b
    public final void b() throws IOException {
        int iQ = this.f29989h;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 1) {
            k(3);
            this.f29989h = 0;
        } else {
            throw new g("Expected BEGIN_OBJECT but was " + j() + " at path " + getPath());
        }
    }

    @Override // x.AbstractC3610b
    public final void c() throws IOException {
        int iQ = this.f29989h;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ != 4) {
            throw new g("Expected END_ARRAY but was " + j() + " at path " + getPath());
        }
        int i10 = this.f29973a;
        this.f29973a = i10 - 1;
        int[] iArr = this.d;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f29989h = 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f29989h = 0;
        this.b[0] = 8;
        this.f29973a = 1;
        this.f29988g.clear();
        this.f29987f.close();
    }

    @Override // x.AbstractC3610b
    public final void d() throws IOException {
        int iQ = this.f29989h;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ != 2) {
            throw new g("Expected END_OBJECT but was " + j() + " at path " + getPath());
        }
        int i10 = this.f29973a;
        int i11 = i10 - 1;
        this.f29973a = i11;
        this.f29974c[i11] = null;
        int[] iArr = this.d;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f29989h = 0;
    }

    @Override // x.AbstractC3610b
    public final boolean e() throws IOException {
        int iQ = this.f29989h;
        if (iQ == 0) {
            iQ = q();
        }
        return (iQ == 2 || iQ == 4 || iQ == 18) ? false : true;
    }

    @Override // x.AbstractC3610b
    public final boolean f() throws IOException {
        int iQ = this.f29989h;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 5) {
            this.f29989h = 0;
            int[] iArr = this.d;
            int i10 = this.f29973a - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iQ == 6) {
            this.f29989h = 0;
            int[] iArr2 = this.d;
            int i11 = this.f29973a - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new g("Expected a boolean but was " + j() + " at path " + getPath());
    }

    @Override // x.AbstractC3610b
    public final double g() throws IOException {
        int iQ = this.f29989h;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 16) {
            this.f29989h = 0;
            int[] iArr = this.d;
            int i10 = this.f29973a - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f29990i;
        }
        if (iQ == 17) {
            this.f29992k = this.f29988g.readUtf8(this.f29991j);
        } else if (iQ == 9) {
            this.f29992k = v(f29985m);
        } else if (iQ == 8) {
            this.f29992k = v(f29984l);
        } else if (iQ == 10) {
            this.f29992k = w();
        } else if (iQ != 11) {
            throw new g("Expected a double but was " + j() + " at path " + getPath());
        }
        this.f29989h = 11;
        try {
            double d = Double.parseDouble(this.f29992k);
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                throw new C3609a("JSON forbids NaN and infinities: " + d + " at path " + getPath());
            }
            this.f29992k = null;
            this.f29989h = 0;
            int[] iArr2 = this.d;
            int i11 = this.f29973a - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return d;
        } catch (NumberFormatException unused) {
            throw new g("Expected a double but was " + this.f29992k + " at path " + getPath());
        }
    }

    @Override // x.AbstractC3610b
    public final int h() throws IOException {
        int iQ = this.f29989h;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 16) {
            long j10 = this.f29990i;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f29989h = 0;
                int[] iArr = this.d;
                int i11 = this.f29973a - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new g("Expected an int but was " + this.f29990i + " at path " + getPath());
        }
        if (iQ == 17) {
            this.f29992k = this.f29988g.readUtf8(this.f29991j);
        } else if (iQ == 9 || iQ == 8) {
            String strV = iQ == 9 ? v(f29985m) : v(f29984l);
            this.f29992k = strV;
            try {
                int i12 = Integer.parseInt(strV);
                this.f29989h = 0;
                int[] iArr2 = this.d;
                int i13 = this.f29973a - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        } else if (iQ != 11) {
            throw new g("Expected an int but was " + j() + " at path " + getPath());
        }
        this.f29989h = 11;
        try {
            double d = Double.parseDouble(this.f29992k);
            int i14 = (int) d;
            if (i14 != d) {
                throw new g("Expected an int but was " + this.f29992k + " at path " + getPath());
            }
            this.f29992k = null;
            this.f29989h = 0;
            int[] iArr3 = this.d;
            int i15 = this.f29973a - 1;
            iArr3[i15] = iArr3[i15] + 1;
            return i14;
        } catch (NumberFormatException unused2) {
            throw new g("Expected an int but was " + this.f29992k + " at path " + getPath());
        }
    }

    @Override // x.AbstractC3610b
    public final String i() throws IOException {
        String utf8;
        int iQ = this.f29989h;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 10) {
            utf8 = w();
        } else if (iQ == 9) {
            utf8 = v(f29985m);
        } else if (iQ == 8) {
            utf8 = v(f29984l);
        } else if (iQ == 11) {
            utf8 = this.f29992k;
            this.f29992k = null;
        } else if (iQ == 16) {
            utf8 = Long.toString(this.f29990i);
        } else {
            if (iQ != 17) {
                throw new g("Expected a string but was " + j() + " at path " + getPath());
            }
            utf8 = this.f29988g.readUtf8(this.f29991j);
        }
        this.f29989h = 0;
        int[] iArr = this.d;
        int i10 = this.f29973a - 1;
        iArr[i10] = iArr[i10] + 1;
        return utf8;
    }

    @Override // x.AbstractC3610b
    public final AbstractC3610b.EnumC0443b j() throws IOException {
        int iQ = this.f29989h;
        if (iQ == 0) {
            iQ = q();
        }
        switch (iQ) {
            case 1:
                return AbstractC3610b.EnumC0443b.f29977c;
            case 2:
                return AbstractC3610b.EnumC0443b.d;
            case 3:
                return AbstractC3610b.EnumC0443b.f29976a;
            case 4:
                return AbstractC3610b.EnumC0443b.b;
            case 5:
            case 6:
                return AbstractC3610b.EnumC0443b.f29980h;
            case 7:
                return AbstractC3610b.EnumC0443b.f29981i;
            case 8:
            case 9:
            case 10:
            case 11:
                return AbstractC3610b.EnumC0443b.f29978f;
            case 12:
            case 13:
            case 14:
            case 15:
                return AbstractC3610b.EnumC0443b.e;
            case 16:
            case 17:
                return AbstractC3610b.EnumC0443b.f29979g;
            case 18:
                return AbstractC3610b.EnumC0443b.f29982j;
            default:
                throw new AssertionError();
        }
    }

    @Override // x.AbstractC3610b
    public final int l(AbstractC3610b.a aVar) throws IOException {
        int iQ = this.f29989h;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ < 12 || iQ > 15) {
            return -1;
        }
        if (iQ == 15) {
            return r(this.f29992k, aVar);
        }
        int iSelect = this.f29987f.select(aVar.b);
        if (iSelect != -1) {
            this.f29989h = 0;
            this.f29974c[this.f29973a - 1] = aVar.f29975a[iSelect];
            return iSelect;
        }
        String str = this.f29974c[this.f29973a - 1];
        String strT = t();
        int iR = r(strT, aVar);
        if (iR == -1) {
            this.f29989h = 15;
            this.f29992k = strT;
            this.f29974c[this.f29973a - 1] = str;
        }
        return iR;
    }

    @Override // x.AbstractC3610b
    public final void m() throws IOException {
        int iQ = this.f29989h;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 14) {
            long jIndexOfElement = this.f29987f.indexOfElement(f29986n);
            Buffer buffer = this.f29988g;
            if (jIndexOfElement == -1) {
                jIndexOfElement = buffer.size();
            }
            buffer.skip(jIndexOfElement);
        } else if (iQ == 13) {
            y(f29985m);
        } else if (iQ == 12) {
            y(f29984l);
        } else if (iQ != 15) {
            throw new g("Expected a name but was " + j() + " at path " + getPath());
        }
        this.f29989h = 0;
        this.f29974c[this.f29973a - 1] = "null";
    }

    @Override // x.AbstractC3610b
    public final void n() throws IOException {
        int i10 = 0;
        do {
            int iQ = this.f29989h;
            if (iQ == 0) {
                iQ = q();
            }
            if (iQ == 3) {
                k(1);
            } else if (iQ == 1) {
                k(3);
            } else {
                if (iQ == 4) {
                    i10--;
                    if (i10 < 0) {
                        throw new g("Expected a value but was " + j() + " at path " + getPath());
                    }
                    this.f29973a--;
                } else if (iQ == 2) {
                    i10--;
                    if (i10 < 0) {
                        throw new g("Expected a value but was " + j() + " at path " + getPath());
                    }
                    this.f29973a--;
                } else {
                    Buffer buffer = this.f29988g;
                    if (iQ == 14 || iQ == 10) {
                        long jIndexOfElement = this.f29987f.indexOfElement(f29986n);
                        if (jIndexOfElement == -1) {
                            jIndexOfElement = buffer.size();
                        }
                        buffer.skip(jIndexOfElement);
                    } else if (iQ == 9 || iQ == 13) {
                        y(f29985m);
                    } else if (iQ == 8 || iQ == 12) {
                        y(f29984l);
                    } else if (iQ == 17) {
                        buffer.skip(this.f29991j);
                    } else if (iQ == 18) {
                        throw new g("Expected a value but was " + j() + " at path " + getPath());
                    }
                }
                this.f29989h = 0;
            }
            i10++;
            this.f29989h = 0;
        } while (i10 != 0);
        int[] iArr = this.d;
        int i11 = this.f29973a - 1;
        iArr[i11] = iArr[i11] + 1;
        this.f29974c[i11] = "null";
    }

    public final void p() throws IOException {
        o("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x0199, code lost:
    
        if (s(r1) != false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x019b, code lost:
    
        if (r4 != 2) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x019d, code lost:
    
        if (r8 == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01a3, code lost:
    
        if (r10 != Long.MIN_VALUE) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x01a5, code lost:
    
        if (r13 == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x01ab, code lost:
    
        if (r10 != 0) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x01ad, code lost:
    
        if (r13 != false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x01af, code lost:
    
        if (r13 == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01b2, code lost:
    
        r10 = -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01b3, code lost:
    
        r21.f29990i = r10;
        r9.skip(r5);
        r1 = 16;
        r21.f29989h = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01bd, code lost:
    
        r16 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x01c0, code lost:
    
        if (r4 == 2) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01c3, code lost:
    
        if (r4 == 4) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01c6, code lost:
    
        if (r4 != 7) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x01c8, code lost:
    
        r21.f29991j = r5;
        r1 = 17;
        r21.f29989h = 17;
     */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01f5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0112 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int q() throws IOException {
        int iU;
        int i10;
        String str;
        String str2;
        char c6;
        int i11;
        char c10;
        int[] iArr = this.b;
        int i12 = this.f29973a - 1;
        int i13 = iArr[i12];
        Buffer buffer = this.f29988g;
        if (i13 == 1) {
            iArr[i12] = 2;
        } else if (i13 == 2) {
            int iU2 = u(true);
            buffer.readByte();
            if (iU2 != 44) {
                if (iU2 == 59) {
                    p();
                    throw null;
                }
                if (iU2 == 93) {
                    this.f29989h = 4;
                    return 4;
                }
                o("Unterminated array");
                throw null;
            }
        } else {
            if (i13 == 3 || i13 == 5) {
                iArr[i12] = 4;
                if (i13 == 5) {
                    int iU3 = u(true);
                    buffer.readByte();
                    if (iU3 != 44) {
                        if (iU3 == 59) {
                            p();
                            throw null;
                        }
                        if (iU3 == 125) {
                            this.f29989h = 2;
                            return 2;
                        }
                        o("Unterminated object");
                        throw null;
                    }
                }
                int iU4 = u(true);
                if (iU4 == 34) {
                    buffer.readByte();
                    this.f29989h = 13;
                    return 13;
                }
                if (iU4 == 39) {
                    buffer.readByte();
                    p();
                    throw null;
                }
                if (iU4 != 125) {
                    p();
                    throw null;
                }
                if (i13 == 5) {
                    o("Expected name");
                    throw null;
                }
                buffer.readByte();
                this.f29989h = 2;
                return 2;
            }
            if (i13 == 4) {
                iArr[i12] = 5;
                int iU5 = u(true);
                buffer.readByte();
                if (iU5 != 58) {
                    if (iU5 != 61) {
                        o("Expected ':'");
                        throw null;
                    }
                    p();
                    throw null;
                }
            } else {
                if (i13 != 6) {
                    if (i13 == 7) {
                        if (u(false) == -1) {
                            this.f29989h = 18;
                            return 18;
                        }
                        p();
                        throw null;
                    }
                    if (i13 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                    iU = u(true);
                    if (iU != 34) {
                        buffer.readByte();
                        this.f29989h = 9;
                        return 9;
                    }
                    if (iU == 39) {
                        p();
                        throw null;
                    }
                    if (iU != 44 && iU != 59) {
                        if (iU == 91) {
                            buffer.readByte();
                            this.f29989h = 3;
                            return 3;
                        }
                        if (iU != 93) {
                            if (iU == 123) {
                                buffer.readByte();
                                this.f29989h = 1;
                                return 1;
                            }
                            byte b = buffer.getByte(0L);
                            BufferedSource bufferedSource = this.f29987f;
                            if (b == 116 || b == 84) {
                                i10 = 5;
                                str2 = com.xiaomi.onetrack.util.a.f20365i;
                                str = "TRUE";
                            } else if (b == 102 || b == 70) {
                                i10 = 6;
                                str2 = "false";
                                str = "FALSE";
                            } else {
                                if (b == 110 || b == 78) {
                                    i10 = 7;
                                    str2 = "null";
                                    str = "NULL";
                                }
                                i10 = 0;
                                if (i10 == 0) {
                                    return i10;
                                }
                                long j10 = 0;
                                boolean z4 = true;
                                char c11 = 0;
                                int i14 = 0;
                                boolean z7 = false;
                                while (true) {
                                    int i15 = i14 + 1;
                                    if (!bufferedSource.request(i15)) {
                                        break;
                                    }
                                    byte b4 = buffer.getByte(i14);
                                    if (b4 != 43) {
                                        if (b4 == 69 || b4 == 101) {
                                            if (c11 != 2 && c11 != 4) {
                                                break;
                                            }
                                            c11 = 5;
                                            i14 = i15;
                                        } else if (b4 == 45) {
                                            c10 = 6;
                                            if (c11 == 0) {
                                                c11 = 1;
                                                z7 = true;
                                                i14 = i15;
                                            } else {
                                                if (c11 != 5) {
                                                    break;
                                                }
                                                c11 = c10;
                                                i14 = i15;
                                            }
                                        } else if (b4 == 46) {
                                            if (c11 != 2) {
                                                break;
                                            }
                                            c11 = 3;
                                            i14 = i15;
                                        } else {
                                            if (b4 < 48 || b4 > 57) {
                                                break;
                                            }
                                            if (c11 == 1 || c11 == 0) {
                                                j10 = -(b4 - 48);
                                                c11 = 2;
                                            } else {
                                                if (c11 == 2) {
                                                    if (j10 == 0) {
                                                        break;
                                                    }
                                                    long j11 = (10 * j10) - ((long) (b4 - 48));
                                                    z4 &= j10 > okio.internal.Buffer.OVERFLOW_ZONE || (j10 == okio.internal.Buffer.OVERFLOW_ZONE && j11 < j10);
                                                    j10 = j11;
                                                } else if (c11 == 3) {
                                                    c11 = 4;
                                                } else if (c11 == 5 || c11 == 6) {
                                                    c11 = 7;
                                                }
                                                i14 = i15;
                                            }
                                            i14 = i15;
                                        }
                                        if (i11 == 0) {
                                            return i11;
                                        }
                                        if (s(buffer.getByte(0L))) {
                                            p();
                                            throw null;
                                        }
                                        o("Expected value");
                                        throw null;
                                    }
                                    c10 = 6;
                                    if (c11 != 5) {
                                        break;
                                    }
                                    c11 = c10;
                                    i14 = i15;
                                }
                                i11 = 0;
                                if (i11 == 0) {
                                }
                            }
                            int length = str2.length();
                            int i16 = 1;
                            while (true) {
                                if (i16 < length) {
                                    int i17 = i16 + 1;
                                    if (!bufferedSource.request(i17) || ((c6 = buffer.getByte(i16)) != str2.charAt(i16) && c6 != str.charAt(i16))) {
                                        break;
                                    }
                                    i16 = i17;
                                } else if (!bufferedSource.request(length + 1) || !s(buffer.getByte(length))) {
                                    buffer.skip(length);
                                    this.f29989h = i10;
                                }
                            }
                            i10 = 0;
                            if (i10 == 0) {
                            }
                        } else if (i13 == 1) {
                            buffer.readByte();
                            this.f29989h = 4;
                            return 4;
                        }
                    }
                    if (i13 == 1 || i13 == 2) {
                        p();
                        throw null;
                    }
                    o("Unexpected value");
                    throw null;
                }
                iArr[i12] = 7;
            }
        }
        iU = u(true);
        if (iU != 34) {
        }
    }

    public final int r(String str, AbstractC3610b.a aVar) {
        int length = aVar.f29975a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f29975a[i10])) {
                this.f29989h = 0;
                this.f29974c[this.f29973a - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    public final boolean s(int i10) throws IOException {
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
        p();
        throw null;
    }

    public final String t() throws IOException {
        String strV;
        int iQ = this.f29989h;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 14) {
            strV = w();
        } else if (iQ == 13) {
            strV = v(f29985m);
        } else if (iQ == 12) {
            strV = v(f29984l);
        } else {
            if (iQ != 15) {
                throw new g("Expected a name but was " + j() + " at path " + getPath());
            }
            strV = this.f29992k;
        }
        this.f29989h = 0;
        this.f29974c[this.f29973a - 1] = strV;
        return strV;
    }

    public final String toString() {
        return "JsonReader(" + this.f29987f + ")";
    }

    public final int u(boolean z4) throws IOException {
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            BufferedSource bufferedSource = this.f29987f;
            if (!bufferedSource.request(i11)) {
                if (z4) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j10 = i10;
            Buffer buffer = this.f29988g;
            byte b = buffer.getByte(j10);
            if (b != 10 && b != 32 && b != 13 && b != 9) {
                buffer.skip(j10);
                if (b == 47) {
                    if (!bufferedSource.request(2L)) {
                        return b;
                    }
                    p();
                    throw null;
                }
                if (b != 35) {
                    return b;
                }
                p();
                throw null;
            }
            i10 = i11;
        }
    }

    public final String v(ByteString byteString) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jIndexOfElement = this.f29987f.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                o("Unterminated string");
                throw null;
            }
            Buffer buffer = this.f29988g;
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
            sb2.append(x());
        }
    }

    public final String w() throws IOException {
        long jIndexOfElement = this.f29987f.indexOfElement(f29986n);
        Buffer buffer = this.f29988g;
        return jIndexOfElement != -1 ? buffer.readUtf8(jIndexOfElement) : buffer.readUtf8();
    }

    public final char x() throws IOException {
        int i10;
        BufferedSource bufferedSource = this.f29987f;
        if (!bufferedSource.request(1L)) {
            o("Unterminated escape sequence");
            throw null;
        }
        Buffer buffer = this.f29988g;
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
            o("Invalid escape sequence: \\" + ((char) b));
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
                    o("\\u" + buffer.readUtf8(4L));
                    throw null;
                }
                i10 = b4 - 55;
            }
            c6 = (char) (i10 + c10);
        }
        buffer.skip(4L);
        return c6;
    }

    public final void y(ByteString byteString) throws IOException {
        while (true) {
            long jIndexOfElement = this.f29987f.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                o("Unterminated string");
                throw null;
            }
            Buffer buffer = this.f29988g;
            if (buffer.getByte(jIndexOfElement) != 92) {
                buffer.skip(jIndexOfElement + 1);
                return;
            } else {
                buffer.skip(jIndexOfElement + 1);
                x();
            }
        }
    }
}
