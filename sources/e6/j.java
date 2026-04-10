package e6;

import A.C0644w3;
import A.N;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21621a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21622c;
        public final int d;

        public a(int i10, int i11, int i12, int i13) {
            this.f21621a = i10;
            this.b = i11;
            this.f21622c = i12;
            this.d = i13;
        }

        @JacocoForceIgnore
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ChiRect{left=");
            sb2.append(this.f21621a);
            sb2.append(", top=");
            sb2.append(this.b);
            sb2.append(", width=");
            sb2.append(this.f21622c);
            sb2.append(", height=");
            return N.h(sb2, this.d, '}');
        }
    }

    public static a a(byte[] bArr) {
        if (bArr != null && bArr.length >= 16) {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
            return new a(byteBufferOrder.getInt(), byteBufferOrder.getInt(), byteBufferOrder.getInt(), byteBufferOrder.getInt());
        }
        Locale locale = Locale.ENGLISH;
        Log.d("MarshalQueryableChiRect", C0644w3.i("Expected size should be 16, but got: ", bArr == null ? 0 : bArr.length), new Object[0]);
        return null;
    }
}
