package bg;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: renamed from: bg.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1379d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11506c;
    public final InputStream e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11507f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11510i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11509h = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f11505a = new byte[4096];
    public int b = 0;
    public int d = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11508g = 0;

    public C1379d(InputStream inputStream) {
        this.e = inputStream;
    }

    public final void a(int i10) throws C1385j {
        if (this.f11507f != i10) {
            throw new C1385j("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final int b() {
        int i10 = this.f11509h;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - (this.f11508g + this.d);
    }

    public final void c(int i10) {
        this.f11509h = i10;
        o();
    }

    public final int d(int i10) throws C1385j {
        if (i10 < 0) {
            throw new C1385j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = this.f11508g + this.d + i10;
        int i12 = this.f11509h;
        if (i11 > i12) {
            throw C1385j.a();
        }
        this.f11509h = i11;
        o();
        return i12;
    }

    public final C1390o e() throws IOException {
        int iK = k();
        int i10 = this.b;
        int i11 = this.d;
        if (iK > i10 - i11 || iK <= 0) {
            return iK == 0 ? AbstractC1378c.f11501a : new C1390o(h(iK));
        }
        C1390o c1390o = AbstractC1378c.f11501a;
        byte[] bArr = new byte[iK];
        System.arraycopy(this.f11505a, i11, bArr, 0, iK);
        C1390o c1390o2 = new C1390o(bArr);
        this.d += iK;
        return c1390o2;
    }

    public final int f() throws IOException {
        return k();
    }

    public final <T extends InterfaceC1391p> T g(InterfaceC1393r<T> interfaceC1393r, C1381f c1381f) throws IOException {
        int iK = k();
        if (this.f11510i >= 64) {
            throw new C1385j("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iD = d(iK);
        this.f11510i++;
        T tA = interfaceC1393r.a(this, c1381f);
        a(0);
        this.f11510i--;
        c(iD);
        return tA;
    }

    public final byte[] h(int i10) throws IOException {
        if (i10 <= 0) {
            if (i10 == 0) {
                return C1384i.f11525a;
            }
            throw new C1385j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = this.f11508g;
        int i12 = this.d;
        int i13 = i11 + i12 + i10;
        int i14 = this.f11509h;
        if (i13 > i14) {
            r((i14 - i11) - i12);
            throw C1385j.a();
        }
        byte[] bArr = this.f11505a;
        if (i10 < 4096) {
            byte[] bArr2 = new byte[i10];
            int i15 = this.b - i12;
            System.arraycopy(bArr, i12, bArr2, 0, i15);
            this.d = this.b;
            int i16 = i10 - i15;
            if (i16 > 0) {
                p(i16);
            }
            System.arraycopy(bArr, 0, bArr2, i15, i16);
            this.d = i16;
            return bArr2;
        }
        int i17 = this.b;
        this.f11508g = i11 + i17;
        this.d = 0;
        this.b = 0;
        int length = i17 - i12;
        int i18 = i10 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i18 > 0) {
            int iMin = Math.min(i18, 4096);
            byte[] bArr3 = new byte[iMin];
            int i19 = 0;
            while (i19 < iMin) {
                InputStream inputStream = this.e;
                int i20 = inputStream == null ? -1 : inputStream.read(bArr3, i19, iMin - i19);
                if (i20 == -1) {
                    throw C1385j.a();
                }
                this.f11508g += i20;
                i19 += i20;
            }
            i18 -= iMin;
            arrayList.add(bArr3);
        }
        byte[] bArr4 = new byte[i10];
        System.arraycopy(bArr, i12, bArr4, 0, length);
        for (byte[] bArr5 : arrayList) {
            System.arraycopy(bArr5, 0, bArr4, length, bArr5.length);
            length += bArr5.length;
        }
        return bArr4;
    }

    public final int i() throws IOException {
        int i10 = this.d;
        if (this.b - i10 < 4) {
            p(4);
            i10 = this.d;
        }
        this.d = i10 + 4;
        byte[] bArr = this.f11505a;
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public final long j() throws IOException {
        int i10 = this.d;
        if (this.b - i10 < 8) {
            p(8);
            i10 = this.d;
        }
        this.d = i10 + 8;
        byte[] bArr = this.f11505a;
        return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }

    public final int k() throws IOException {
        int i10;
        int i11 = this.d;
        int i12 = this.b;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f11505a;
            byte b = bArr[i11];
            if (b >= 0) {
                this.d = i13;
                return b;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                int i15 = (bArr[i13] << 7) ^ b;
                long j10 = i15;
                if (j10 < 0) {
                    i10 = (int) ((-128) ^ j10);
                } else {
                    int i16 = i11 + 3;
                    int i17 = (bArr[i14] << 14) ^ i15;
                    long j11 = i17;
                    if (j11 >= 0) {
                        i10 = (int) (16256 ^ j11);
                    } else {
                        int i18 = i11 + 4;
                        int i19 = i17 ^ (bArr[i16] << 21);
                        long j12 = i19;
                        if (j12 < 0) {
                            i10 = (int) ((-2080896) ^ j12);
                        } else {
                            i16 = i11 + 5;
                            byte b4 = bArr[i18];
                            int i20 = (int) (((long) (i19 ^ (b4 << Ascii.FS))) ^ 266354560);
                            if (b4 < 0) {
                                i18 = i11 + 6;
                                if (bArr[i16] < 0) {
                                    i16 = i11 + 7;
                                    if (bArr[i18] < 0) {
                                        i18 = i11 + 8;
                                        if (bArr[i16] < 0) {
                                            i16 = i11 + 9;
                                            if (bArr[i18] < 0) {
                                                int i21 = i11 + 10;
                                                if (bArr[i16] >= 0) {
                                                    i14 = i21;
                                                    i10 = i20;
                                                }
                                            }
                                        }
                                    }
                                }
                                i10 = i20;
                            }
                            i10 = i20;
                        }
                        i14 = i18;
                    }
                    i14 = i16;
                }
                this.d = i14;
                return i10;
            }
        }
        return (int) m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b6, code lost:
    
        if (r3[r2] < 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long l() throws IOException {
        long j10;
        long j11;
        long j12;
        int i10 = this.d;
        int i11 = this.b;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f11505a;
            byte b = bArr[i10];
            if (b >= 0) {
                this.d = i12;
                return b;
            }
            if (i11 - i12 >= 9) {
                int i13 = i10 + 2;
                long j13 = (bArr[i12] << 7) ^ b;
                if (j13 >= 0) {
                    int i14 = i10 + 3;
                    long j14 = j13 ^ ((long) (bArr[i13] << 14));
                    if (j14 >= 0) {
                        j12 = 16256;
                    } else {
                        i13 = i10 + 4;
                        j13 = j14 ^ ((long) (bArr[i14] << 21));
                        if (j13 < 0) {
                            j11 = -2080896;
                        } else {
                            i14 = i10 + 5;
                            j14 = j13 ^ (((long) bArr[i13]) << 28);
                            if (j14 >= 0) {
                                j12 = 266354560;
                            } else {
                                i13 = i10 + 6;
                                j13 = j14 ^ (((long) bArr[i14]) << 35);
                                if (j13 < 0) {
                                    j11 = -34093383808L;
                                } else {
                                    i14 = i10 + 7;
                                    j14 = j13 ^ (((long) bArr[i13]) << 42);
                                    if (j14 >= 0) {
                                        j12 = 4363953127296L;
                                    } else {
                                        i13 = i10 + 8;
                                        j13 = j14 ^ (((long) bArr[i14]) << 49);
                                        if (j13 >= 0) {
                                            int i15 = i10 + 9;
                                            long j15 = (j13 ^ (((long) bArr[i13]) << 56)) ^ 71499008037633920L;
                                            i13 = j15 < 0 ? i10 + 10 : i15;
                                            j10 = j15;
                                            this.d = i13;
                                            return j10;
                                        }
                                        j11 = -558586000294016L;
                                    }
                                }
                            }
                        }
                    }
                    i13 = i14;
                    j10 = j12 ^ j14;
                    this.d = i13;
                    return j10;
                }
                j11 = -128;
                j10 = j11 ^ j13;
                this.d = i13;
                return j10;
            }
        }
        return m();
    }

    public final long m() throws IOException {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            if (this.d == this.b) {
                p(1);
            }
            int i11 = this.d;
            this.d = i11 + 1;
            byte b = this.f11505a[i11];
            j10 |= ((long) (b & Ascii.DEL)) << i10;
            if ((b & UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
                return j10;
            }
        }
        throw new C1385j("CodedInputStream encountered a malformed varint.");
    }

    public final int n() throws IOException {
        if (this.d == this.b && !s(1)) {
            this.f11507f = 0;
            return 0;
        }
        int iK = k();
        this.f11507f = iK;
        if ((iK >>> 3) != 0) {
            return iK;
        }
        throw new C1385j("Protocol message contained an invalid tag (zero).");
    }

    public final void o() {
        int i10 = this.b + this.f11506c;
        this.b = i10;
        int i11 = this.f11508g + i10;
        int i12 = this.f11509h;
        if (i11 <= i12) {
            this.f11506c = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f11506c = i13;
        this.b = i10 - i13;
    }

    public final void p(int i10) throws IOException {
        if (!s(i10)) {
            throw C1385j.a();
        }
    }

    public final boolean q(int i10, C1380e c1380e) throws IOException {
        int iN;
        int i11 = i10 & 7;
        if (i11 == 0) {
            long jL = l();
            c1380e.v(i10);
            c1380e.w(jL);
            return true;
        }
        if (i11 == 1) {
            long j10 = j();
            c1380e.v(i10);
            c1380e.u(j10);
            return true;
        }
        if (i11 == 2) {
            C1390o c1390oE = e();
            c1380e.v(i10);
            c1380e.v(c1390oE.size());
            c1380e.r(c1390oE);
            return true;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw new C1385j("Protocol message tag had invalid wire type.");
            }
            int i12 = i();
            c1380e.v(i10);
            c1380e.t(i12);
            return true;
        }
        c1380e.v(i10);
        do {
            iN = n();
            if (iN == 0) {
                break;
            }
        } while (q(iN, c1380e));
        int i13 = ((i10 >>> 3) << 3) | 4;
        a(i13);
        c1380e.v(i13);
        return true;
    }

    public final void r(int i10) throws IOException {
        int i11 = this.b;
        int i12 = this.d;
        int i13 = i11 - i12;
        if (i10 <= i13 && i10 >= 0) {
            this.d = i12 + i10;
            return;
        }
        if (i10 < 0) {
            throw new C1385j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i14 = this.f11508g;
        int i15 = i14 + i12 + i10;
        int i16 = this.f11509h;
        if (i15 > i16) {
            r((i16 - i14) - i12);
            throw C1385j.a();
        }
        this.d = i11;
        p(1);
        while (true) {
            int i17 = i10 - i13;
            int i18 = this.b;
            if (i17 <= i18) {
                this.d = i17;
                return;
            } else {
                i13 += i18;
                this.d = i18;
                p(1);
            }
        }
    }

    public final boolean s(int i10) throws IOException {
        InputStream inputStream;
        int i11 = this.d;
        int i12 = i11 + i10;
        int i13 = this.b;
        if (i12 <= i13) {
            StringBuilder sb2 = new StringBuilder(77);
            sb2.append("refillBuffer() called when ");
            sb2.append(i10);
            sb2.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb2.toString());
        }
        if (this.f11508g + i11 + i10 <= this.f11509h && (inputStream = this.e) != null) {
            byte[] bArr = this.f11505a;
            if (i11 > 0) {
                if (i13 > i11) {
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f11508g += i11;
                this.b -= i11;
                this.d = 0;
            }
            int i14 = this.b;
            int i15 = inputStream.read(bArr, i14, bArr.length - i14);
            if (i15 == 0 || i15 < -1 || i15 > bArr.length) {
                StringBuilder sb3 = new StringBuilder(102);
                sb3.append("InputStream#read(byte[]) returned invalid result: ");
                sb3.append(i15);
                sb3.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb3.toString());
            }
            if (i15 > 0) {
                this.b += i15;
                if ((this.f11508g + i10) - 67108864 > 0) {
                    throw new C1385j("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
                }
                o();
                if (this.b >= i10) {
                    return true;
                }
                return s(i10);
            }
        }
        return false;
    }
}
