package n6;

import A.B2;
import We.s;
import android.util.Log;
import f8.C2347b;
import f8.C2348c;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: n6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2998a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteArrayInputStream f26663a;

    /* JADX INFO: renamed from: n6.a$a, reason: collision with other inner class name */
    public static final class C0355a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f26664a;
        public final InputStream b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final FileDescriptor f26665c;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public C0355a() {
            this(false, null, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0355a)) {
                return false;
            }
            C0355a c0355a = (C0355a) obj;
            return this.f26664a == c0355a.f26664a && l.a(this.b, c0355a.b) && l.a(this.f26665c, c0355a.f26665c);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        public final int hashCode() {
            boolean z4 = this.f26664a;
            ?? r02 = z4;
            if (z4) {
                r02 = 1;
            }
            int i10 = r02 * 31;
            InputStream inputStream = this.b;
            int iHashCode = (i10 + (inputStream == null ? 0 : inputStream.hashCode())) * 31;
            FileDescriptor fileDescriptor = this.f26665c;
            return iHashCode + (fileDescriptor != null ? fileDescriptor.hashCode() : 0);
        }

        public final String toString() {
            return "ResetData(needClose=" + this.f26664a + ", tempInputStream=" + this.b + ", newFileDescriptor=" + this.f26665c + ')';
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public C0355a(boolean z4, InputStream inputStream, FileDescriptor fileDescriptor) {
            this.f26664a = z4;
            this.b = inputStream;
            this.f26665c = fileDescriptor;
        }
    }

    public C2998a(ByteArrayInputStream byteArrayInputStream) {
        this.f26663a = byteArrayInputStream;
    }

    public final void a(lf.l<? super C2347b.C0301b, s> lVar) {
        FileDescriptor fileDescriptor = null;
        try {
            try {
                C0355a c0355aC = c();
                InputStream inputStream = c0355aC.b;
                fileDescriptor = c0355aC.f26665c;
                lVar.invoke(new C2347b.C0301b(inputStream));
            } catch (IOException e) {
                Log.d("ByteInputStreamWrapper", "Encountered exception while getting buffer", e);
                throw e;
            }
        } finally {
            if (fileDescriptor != null) {
                C2348c.a(fileDescriptor);
            }
        }
    }

    public final void b(ByteArrayOutputStream byteArrayOutputStream, int i10, int i11) throws IOException {
        if (i11 < 0 || i10 < 0) {
            throw new IOException(B2.e(i11, i10, "readBuffer error length = ", "  offset = "));
        }
        a(new C3000c(i10, this, byteArrayOutputStream, i11));
    }

    public final C0355a c() throws IOException {
        ByteArrayInputStream byteArrayInputStream = this.f26663a;
        if (!byteArrayInputStream.markSupported()) {
            throw new IOException("Cannot read data from inputstream without mark/reset support");
        }
        byteArrayInputStream.reset();
        return new C0355a(false, byteArrayInputStream, null);
    }
}
