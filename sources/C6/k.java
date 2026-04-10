package C6;

import A.C0542c0;
import A.C0589l2;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import okio.Utf8;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends Reader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1692a;
    public InputStream b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f1693c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public char f1695g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1696h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1697i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1698j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public char[] f1699k;

    public k(c cVar, InputStream inputStream, byte[] bArr, int i10, int i11, boolean z4) {
        this.f1692a = cVar;
        this.b = inputStream;
        this.f1693c = bArr;
        this.d = i10;
        this.e = i11;
        this.f1694f = z4;
        this.f1698j = inputStream != null;
    }

    public final void a(int i10) throws IOException {
        throw new CharConversionException(C0542c0.k(C0589l2.b(i10, this.f1696h, "Unexpected EOF in the middle of a 4-byte UTF-32 char: got ", ", needed 4, at char #", ", byte #"), ")", this.f1697i + i10));
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        InputStream inputStream = this.b;
        if (inputStream != null) {
            this.b = null;
            byte[] bArr = this.f1693c;
            if (bArr != null) {
                this.f1693c = null;
                c cVar = this.f1692a;
                if (cVar != null) {
                    cVar.c(bArr);
                }
            }
            inputStream.close();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Reader
    public final int read() throws IOException {
        if (this.f1699k == null) {
            this.f1699k = new char[1];
        }
        if (read(this.f1699k, 0, 1) < 1) {
            return -1;
        }
        return this.f1699k[0];
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i10, int i11) throws IOException {
        int i12;
        int i13;
        byte[] bArr;
        byte[] bArr2;
        int i14;
        int i15;
        byte[] bArr3 = this.f1693c;
        if (bArr3 == null) {
            return -1;
        }
        if (i11 < 1) {
            return i11;
        }
        if (i10 >= 0 && (i12 = i10 + i11) <= cArr.length) {
            char c6 = this.f1695g;
            if (c6 != 0) {
                i13 = i10 + 1;
                cArr[i10] = c6;
                this.f1695g = (char) 0;
            } else {
                int i16 = this.e;
                int i17 = this.d;
                int i18 = i16 - i17;
                if (i18 < 4) {
                    InputStream inputStream = this.b;
                    if (inputStream != null) {
                        this.f1697i = (i16 - i18) + this.f1697i;
                        c cVar = this.f1692a;
                        boolean z4 = this.f1698j;
                        if (i18 > 0) {
                            if (i17 > 0) {
                                System.arraycopy(bArr3, i17, bArr3, 0, i18);
                                this.d = 0;
                            }
                            this.e = i18;
                        } else {
                            this.d = 0;
                            int i19 = inputStream.read(bArr3);
                            if (i19 < 1) {
                                this.e = 0;
                                if (i19 >= 0) {
                                    throw new IOException("Strange I/O stream, returned 0 bytes on read");
                                }
                                if (z4 && (bArr = this.f1693c) != null) {
                                    this.f1693c = null;
                                    if (cVar != null) {
                                        cVar.c(bArr);
                                    }
                                }
                            } else {
                                this.e = i19;
                            }
                        }
                        while (true) {
                            int i20 = this.e;
                            if (i20 >= 4) {
                                break;
                            }
                            InputStream inputStream2 = this.b;
                            byte[] bArr4 = this.f1693c;
                            int i21 = inputStream2.read(bArr4, i20, bArr4.length - i20);
                            if (i21 < 1) {
                                if (i21 < 0) {
                                    if (z4 && (bArr2 = this.f1693c) != null) {
                                        this.f1693c = null;
                                        if (cVar != null) {
                                            cVar.c(bArr2);
                                        }
                                    }
                                    a(this.e);
                                    throw null;
                                }
                                throw new IOException("Strange I/O stream, returned 0 bytes on read");
                            }
                            this.e += i21;
                        }
                    }
                    if (i18 == 0) {
                        return -1;
                    }
                    a(this.e - this.d);
                    throw null;
                }
                i13 = i10;
            }
            int i22 = this.e - 4;
            while (true) {
                if (i13 >= i12) {
                    break;
                }
                int i23 = this.d;
                if (i23 > i22) {
                    break;
                }
                if (this.f1694f) {
                    byte[] bArr5 = this.f1693c;
                    i14 = (bArr5[i23] << 8) | (bArr5[i23 + 1] & 255);
                    i15 = (bArr5[i23 + 3] & 255) | ((bArr5[i23 + 2] & 255) << 8);
                } else {
                    byte[] bArr6 = this.f1693c;
                    int i24 = (bArr6[i23] & 255) | ((bArr6[i23 + 1] & 255) << 8);
                    i14 = (bArr6[i23 + 3] << 8) | (bArr6[i23 + 2] & 255);
                    i15 = i24;
                }
                this.d = i23 + 4;
                if (i14 != 0) {
                    int i25 = 65535 & i14;
                    int i26 = i15 | ((i25 - 1) << 16);
                    if (i25 <= 16) {
                        int i27 = i13 + 1;
                        cArr[i13] = (char) ((i26 >> 10) + 55296);
                        int i28 = (i26 & 1023) | Utf8.LOG_SURROGATE_HEADER;
                        if (i27 >= i12) {
                            this.f1695g = (char) i26;
                            i13 = i27;
                            break;
                        }
                        i15 = i28;
                        i13 = i27;
                    } else {
                        throw new CharConversionException("Invalid UTF-32 character 0x" + Integer.toHexString(i26) + String.format(" (above 0x%08x)", 1114111) + " at char #" + (this.f1696h + (i13 - i10)) + ", byte #" + ((this.f1697i + this.d) - 1) + ")");
                    }
                }
                cArr[i13] = (char) i15;
                i13++;
            }
            int i29 = i13 - i10;
            this.f1696h += i29;
            return i29;
        }
        throw new ArrayIndexOutOfBoundsException(String.format("read(buf,%d,%d), cbuf[%d]", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(cArr.length)));
    }
}
