package bg;

import bg.InterfaceC1391p;
import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: renamed from: bg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC1376a implements InterfaceC1391p {

    /* JADX INFO: renamed from: bg.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0190a<BuilderType extends AbstractC0190a> implements InterfaceC1391p.a {
        /* JADX DEBUG: Method merged with bridge method: h(Lbg/d;Lbg/f;)Lbg/p$a; */
        @Override // bg.InterfaceC1391p.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public abstract BuilderType h(C1379d c1379d, C1381f c1381f) throws IOException;

        /* JADX INFO: renamed from: bg.a$a$a, reason: collision with other inner class name */
        public static final class C0191a extends FilterInputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f11500a;

            public C0191a(ByteArrayInputStream byteArrayInputStream, int i10) {
                super(byteArrayInputStream);
                this.f11500a = i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int available() throws IOException {
                return Math.min(super.available(), this.f11500a);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read() throws IOException {
                if (this.f11500a <= 0) {
                    return -1;
                }
                int i10 = super.read();
                if (i10 >= 0) {
                    this.f11500a--;
                }
                return i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final long skip(long j10) throws IOException {
                long jSkip = super.skip(Math.min(j10, this.f11500a));
                if (jSkip >= 0) {
                    this.f11500a = (int) (((long) this.f11500a) - jSkip);
                }
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.f11500a;
                if (i12 <= 0) {
                    return -1;
                }
                int i13 = super.read(bArr, i10, Math.min(i11, i12));
                if (i13 >= 0) {
                    this.f11500a -= i13;
                }
                return i13;
            }
        }
    }
}
