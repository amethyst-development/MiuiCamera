package I6;

import A.X;
import com.android.camera.module.LongExposureModule;
import java.io.OutputStream;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends OutputStream {
    public static final byte[] e = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList<byte[]> f3703a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f3704c;
    public int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c() {
        this(LongExposureModule.NEXT_UPDATE_DELAY);
    }

    public final void a() {
        int length = this.b + this.f3704c.length;
        if (length < 0) {
            throw new IllegalStateException("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
        }
        this.b = length;
        int iMax = Math.max(length >> 1, 1000);
        if (iMax > 131072) {
            iMax = 131072;
        }
        this.f3703a.add(this.f3704c);
        this.f3704c = new byte[iMax];
        this.d = 0;
    }

    public final void b(int i10) {
        if (this.d >= this.f3704c.length) {
            a();
        }
        byte[] bArr = this.f3704c;
        int i11 = this.d;
        this.d = i11 + 1;
        bArr[i11] = (byte) i10;
    }

    public final void c(int i10) {
        int i11 = this.d;
        int i12 = i11 + 2;
        byte[] bArr = this.f3704c;
        if (i12 >= bArr.length) {
            b(i10 >> 16);
            b(i10 >> 8);
            b(i10);
            return;
        }
        int i13 = i11 + 1;
        this.d = i13;
        bArr[i11] = (byte) (i10 >> 16);
        this.d = i12;
        bArr[i13] = (byte) (i10 >> 8);
        this.d = i11 + 3;
        bArr[i12] = (byte) i10;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final void d(int i10) {
        int i11 = this.d;
        int i12 = i11 + 1;
        byte[] bArr = this.f3704c;
        if (i12 >= bArr.length) {
            b(i10 >> 8);
            b(i10);
        } else {
            this.d = i12;
            bArr[i11] = (byte) (i10 >> 8);
            this.d = i11 + 2;
            bArr[i12] = (byte) i10;
        }
    }

    public final void e() {
        this.b = 0;
        this.d = 0;
        LinkedList<byte[]> linkedList = this.f3703a;
        if (linkedList.isEmpty()) {
            return;
        }
        linkedList.clear();
    }

    public final byte[] f() {
        int i10 = this.b + this.d;
        if (i10 == 0) {
            return e;
        }
        byte[] bArr = new byte[i10];
        LinkedList<byte[]> linkedList = this.f3703a;
        int i11 = 0;
        for (byte[] bArr2 : linkedList) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i11, length);
            i11 += length;
        }
        System.arraycopy(this.f3704c, 0, bArr, i11, this.d);
        int i12 = i11 + this.d;
        if (i12 != i10) {
            throw new RuntimeException(X.g(i10, i12, "Internal error: total len assumed to be ", ", copied ", " bytes"));
        }
        if (!linkedList.isEmpty()) {
            e();
        }
        return bArr;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public c(int i10) {
        this.f3703a = new LinkedList<>();
        this.f3704c = new byte[i10 > 131072 ? 131072 : i10];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        while (true) {
            int iMin = Math.min(this.f3704c.length - this.d, i11);
            if (iMin > 0) {
                System.arraycopy(bArr, i10, this.f3704c, this.d, iMin);
                i10 += iMin;
                this.d += iMin;
                i11 -= iMin;
            }
            if (i11 <= 0) {
                return;
            } else {
                a();
            }
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        b(i10);
    }
}
