package e6;

import A.C0644w3;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.util.ab;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f21623a;
        public int b;

        @JacocoForceIgnore
        public final boolean equals(@Nullable Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return super.equals(obj);
            }
            a aVar = (a) obj;
            return aVar.f21623a == this.f21623a && aVar.b == this.b;
        }

        public final String toString() {
            return this.f21623a + ab.b + this.b;
        }
    }

    public static a a(byte[] bArr) {
        if (bArr == null || bArr.length < 8) {
            Locale locale = Locale.ENGLISH;
            Log.d("MarshalQueryableDxoAsdScene", C0644w3.i("Expected size should be 8, but got: ", bArr == null ? 0 : bArr.length), new Object[0]);
            return null;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        a aVar = new a();
        aVar.f21623a = byteBufferOrder.getFloat();
        aVar.b = byteBufferOrder.getInt();
        return aVar;
    }
}
