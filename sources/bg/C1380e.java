package bg;

import A.C0542c0;
import com.iqiyi.android.qigsaw.core.common.SplitElfFile;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: bg.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1380e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f11511a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11512c = 0;
    public final OutputStream d;

    /* JADX INFO: renamed from: bg.e$a */
    public static class a extends IOException {
    }

    public C1380e(OutputStream outputStream, byte[] bArr) {
        this.d = outputStream;
        this.f11511a = bArr;
        this.b = bArr.length;
    }

    public static int a(int i10, int i11) {
        return c(i11) + h(i10);
    }

    public static int b(int i10, int i11) {
        return c(i11) + h(i10);
    }

    public static int c(int i10) {
        if (i10 >= 0) {
            return f(i10);
        }
        return 10;
    }

    public static int d(int i10, InterfaceC1391p interfaceC1391p) {
        return e(interfaceC1391p) + h(i10);
    }

    public static int e(InterfaceC1391p interfaceC1391p) {
        int serializedSize = interfaceC1391p.getSerializedSize();
        return f(serializedSize) + serializedSize;
    }

    public static int f(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & SplitElfFile.SectionHeader.SHF_MASKPROC) == 0 ? 4 : 5;
    }

    public static int g(long j10) {
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (((-16384) & j10) == 0) {
            return 2;
        }
        if (((-2097152) & j10) == 0) {
            return 3;
        }
        if (((-268435456) & j10) == 0) {
            return 4;
        }
        if (((-34359738368L) & j10) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j10) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j10) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j10) == 0) {
            return 8;
        }
        return (j10 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int h(int i10) {
        return f(i10 << 3);
    }

    public static C1380e j(OutputStream outputStream, int i10) {
        return new C1380e(outputStream, new byte[i10]);
    }

    public final void i() throws IOException {
        if (this.d != null) {
            k();
        }
    }

    public final void k() throws IOException {
        OutputStream outputStream = this.d;
        if (outputStream == null) {
            throw new a("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
        outputStream.write(this.f11511a, 0, this.f11512c);
        this.f11512c = 0;
    }

    public final void l(int i10, int i11) throws IOException {
        x(i10, 0);
        n(i11);
    }

    public final void m(int i10, int i11) throws IOException {
        x(i10, 0);
        n(i11);
    }

    public final void n(int i10) throws IOException {
        if (i10 >= 0) {
            v(i10);
        } else {
            w(i10);
        }
    }

    public final void o(int i10, InterfaceC1391p interfaceC1391p) throws IOException {
        x(i10, 2);
        p(interfaceC1391p);
    }

    public final void p(InterfaceC1391p interfaceC1391p) throws IOException {
        v(interfaceC1391p.getSerializedSize());
        interfaceC1391p.a(this);
    }

    public final void q(int i10) throws IOException {
        byte b = (byte) i10;
        if (this.f11512c == this.b) {
            k();
        }
        int i11 = this.f11512c;
        this.f11512c = i11 + 1;
        this.f11511a[i11] = b;
    }

    public final void r(AbstractC1378c abstractC1378c) throws IOException {
        int size = abstractC1378c.size();
        int i10 = this.f11512c;
        int i11 = this.b;
        int i12 = i11 - i10;
        byte[] bArr = this.f11511a;
        if (i12 >= size) {
            abstractC1378c.d(bArr, 0, i10, size);
            this.f11512c += size;
            return;
        }
        abstractC1378c.d(bArr, 0, i10, i12);
        int i13 = size - i12;
        this.f11512c = i11;
        k();
        if (i13 <= i11) {
            abstractC1378c.d(bArr, i12, 0, i13);
            this.f11512c = i13;
        } else {
            if (i12 < 0) {
                throw new IndexOutOfBoundsException(C0542c0.i(30, "Source offset < 0: ", i12));
            }
            if (i13 < 0) {
                throw new IndexOutOfBoundsException(C0542c0.i(23, "Length < 0: ", i13));
            }
            int i14 = i12 + i13;
            if (i14 > abstractC1378c.size()) {
                throw new IndexOutOfBoundsException(C0542c0.i(39, "Source end offset exceeded: ", i14));
            }
            if (i13 > 0) {
                abstractC1378c.r(this.d, i12, i13);
            }
        }
    }

    public final void s(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i10 = this.f11512c;
        int i11 = this.b;
        int i12 = i11 - i10;
        byte[] bArr2 = this.f11511a;
        if (i12 >= length) {
            System.arraycopy(bArr, 0, bArr2, i10, length);
            this.f11512c += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i10, i12);
        int i13 = length - i12;
        this.f11512c = i11;
        k();
        if (i13 > i11) {
            this.d.write(bArr, i12, i13);
        } else {
            System.arraycopy(bArr, i12, bArr2, 0, i13);
            this.f11512c = i13;
        }
    }

    public final void t(int i10) throws IOException {
        q(i10 & 255);
        q((i10 >> 8) & 255);
        q((i10 >> 16) & 255);
        q((i10 >> 24) & 255);
    }

    public final void u(long j10) throws IOException {
        q(((int) j10) & 255);
        q(((int) (j10 >> 8)) & 255);
        q(((int) (j10 >> 16)) & 255);
        q(((int) (j10 >> 24)) & 255);
        q(((int) (j10 >> 32)) & 255);
        q(((int) (j10 >> 40)) & 255);
        q(((int) (j10 >> 48)) & 255);
        q(((int) (j10 >> 56)) & 255);
    }

    public final void v(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            q((i10 & 127) | 128);
            i10 >>>= 7;
        }
        q(i10);
    }

    public final void w(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            q((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        q((int) j10);
    }

    public final void x(int i10, int i11) throws IOException {
        v((i10 << 3) | i11);
    }
}
