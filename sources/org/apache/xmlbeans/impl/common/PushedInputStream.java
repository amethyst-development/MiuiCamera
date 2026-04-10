package org.apache.xmlbeans.impl.common;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public abstract class PushedInputStream extends InputStream {
    private static int defaultBufferSize = 2048;
    protected byte[] buf;
    protected int marklimit;
    protected int markpos;
    protected OutputStream outputStream;
    protected int readpos;
    protected int writepos;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PushedInputStream() {
        this(defaultBufferSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void shift(int i10) {
        int i11 = this.readpos;
        int i12 = this.markpos;
        if (i12 > 0) {
            if (i11 - i12 > this.marklimit) {
                this.markpos = -1;
            } else {
                i11 = i12;
            }
        }
        int i13 = this.writepos - i11;
        if (i11 > 0) {
            byte[] bArr = this.buf;
            if (bArr.length - i13 < i10 || i13 > i10) {
                byte[] bArr2 = new byte[Math.max(this.buf.length << 1, i10 + i13)];
                System.arraycopy(this.buf, i11, bArr2, 0, i13);
                this.buf = bArr2;
            } else {
                System.arraycopy(bArr, i11, bArr, 0, i13);
            }
        }
        if (i11 > 0) {
            this.readpos -= i11;
            int i14 = this.markpos;
            if (i14 > 0) {
                this.markpos = i14 - i11;
            }
            this.writepos -= i11;
        }
    }

    @Override // java.io.InputStream
    public synchronized int available() {
        return this.writepos - this.readpos;
    }

    public abstract void fill(int i10) throws IOException;

    public final OutputStream getOutputStream() {
        return this.outputStream;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i10) {
        this.marklimit = i10;
        this.markpos = this.readpos;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.InputStream
    public synchronized int read() throws IOException {
        if (this.readpos >= this.writepos) {
            fill(1);
            if (this.readpos >= this.writepos) {
                return -1;
            }
        }
        byte[] bArr = this.buf;
        int i10 = this.readpos;
        this.readpos = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        int i10 = this.markpos;
        if (i10 < 0) {
            throw new IOException("Resetting to invalid mark");
        }
        this.readpos = i10;
    }

    @Override // java.io.InputStream
    public synchronized long skip(long j10) throws IOException {
        if (j10 <= 0) {
            return 0L;
        }
        long j11 = this.writepos - this.readpos;
        if (j11 < j10) {
            long j12 = j10 - j11;
            if (j12 > 2147483647L) {
                j12 = 2147483647L;
            }
            fill((int) j12);
            j11 = this.writepos - this.readpos;
            if (j11 <= 0) {
                return 0L;
            }
        }
        if (j11 < j10) {
            j10 = j11;
        }
        this.readpos = (int) (((long) this.readpos) + j10);
        return j10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public PushedInputStream(int i10) {
        this.markpos = -1;
        this.outputStream = new InternalOutputStream();
        if (i10 < 0) {
            throw new IllegalArgumentException("Negative initial buffer size");
        }
        this.buf = new byte[i10];
    }

    public class InternalOutputStream extends OutputStream {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private InternalOutputStream() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.io.OutputStream
        public synchronized void write(int i10) throws IOException {
            try {
                PushedInputStream pushedInputStream = PushedInputStream.this;
                if (pushedInputStream.writepos + 1 > pushedInputStream.buf.length) {
                    pushedInputStream.shift(1);
                }
                PushedInputStream pushedInputStream2 = PushedInputStream.this;
                byte[] bArr = pushedInputStream2.buf;
                int i11 = pushedInputStream2.writepos;
                bArr[i11] = (byte) i10;
                pushedInputStream2.writepos = i11 + 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i10, int i11) {
            int i12;
            if (i10 >= 0) {
                try {
                    if (i10 <= bArr.length && i11 >= 0 && (i12 = i10 + i11) <= bArr.length && i12 >= 0) {
                        if (i11 == 0) {
                            return;
                        }
                        PushedInputStream pushedInputStream = PushedInputStream.this;
                        if (pushedInputStream.writepos + i11 > pushedInputStream.buf.length) {
                            pushedInputStream.shift(i11);
                        }
                        PushedInputStream pushedInputStream2 = PushedInputStream.this;
                        System.arraycopy(bArr, i10, pushedInputStream2.buf, pushedInputStream2.writepos, i11);
                        PushedInputStream.this.writepos += i11;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.writepos - this.readpos;
        if (i12 < i11) {
            fill(i11 - i12);
            i12 = this.writepos - this.readpos;
            if (i12 <= 0) {
                return -1;
            }
        }
        if (i12 < i11) {
            i11 = i12;
        }
        System.arraycopy(this.buf, this.readpos, bArr, i10, i11);
        this.readpos += i11;
        return i11;
    }
}
