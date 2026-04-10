package C6;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1684a;
    public final InputStream b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f1685c;
    public int d;
    public final int e;

    public f(c cVar, InputStream inputStream, byte[] bArr, int i10, int i11) {
        this.f1684a = cVar;
        this.b = inputStream;
        this.f1685c = bArr;
        this.d = i10;
        this.e = i11;
    }

    public final void a() {
        byte[] bArr = this.f1685c;
        if (bArr != null) {
            this.f1685c = null;
            c cVar = this.f1684a;
            if (cVar != null) {
                cVar.c(bArr);
            }
        }
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return this.f1685c != null ? this.e - this.d : this.b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        a();
        this.b.close();
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i10) {
        if (this.f1685c == null) {
            this.b.mark(i10);
        }
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f1685c == null && this.b.markSupported();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] bArr = this.f1685c;
        if (bArr == null) {
            return this.b.read();
        }
        int i10 = this.d;
        int i11 = i10 + 1;
        this.d = i11;
        int i12 = bArr[i10] & 255;
        if (i11 >= this.e) {
            a();
        }
        return i12;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() throws IOException {
        if (this.f1685c == null) {
            this.b.reset();
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j10) throws IOException {
        long j11;
        if (this.f1685c != null) {
            int i10 = this.d;
            j11 = this.e - i10;
            if (j11 > j10) {
                this.d = i10 + ((int) j10);
                return j10;
            }
            a();
            j10 -= j11;
        } else {
            j11 = 0;
        }
        return j10 > 0 ? j11 + this.b.skip(j10) : j11;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        byte[] bArr2 = this.f1685c;
        if (bArr2 != null) {
            int i12 = this.d;
            int i13 = this.e;
            int i14 = i13 - i12;
            if (i11 > i14) {
                i11 = i14;
            }
            System.arraycopy(bArr2, i12, bArr, i10, i11);
            int i15 = this.d + i11;
            this.d = i15;
            if (i15 >= i13) {
                a();
            }
            return i11;
        }
        return this.b.read(bArr, i10, i11);
    }
}
