package Wh;

import A.C0589l2;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: Wh.a$a, reason: collision with other inner class name */
    public static class C0134a extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final StringBuilder f9935a;

        public C0134a(StringBuilder sb2) {
            this.f9935a = sb2;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() throws IOException {
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i10, int i11) throws IOException {
            int length = cArr.length;
            if ((i10 | i11) < 0 || i10 > length || length - i10 < i11) {
                StringBuilder sbB = C0589l2.b(length, i10, "length=", "; regionStart=", "; regionLength=");
                sbB.append(i11);
                throw new ArrayIndexOutOfBoundsException(sbB.toString());
            }
            if (i11 == 0) {
                return;
            }
            this.f9935a.append(cArr, i10, i11);
        }
    }

    public static void a(StringBuilder sb2, int i10, int i11) {
        if (i11 == 2) {
            if (i10 < 10) {
                sb2.append('0');
            }
            sb2.append(i10);
        } else {
            if (i11 != 3) {
                sb2.append(i10);
                return;
            }
            if (i10 < 10) {
                sb2.append("00");
            } else if (i10 < 100) {
                sb2.append('0');
            }
            sb2.append(i10);
        }
    }
}
