package e6;

import com.android.camera.jacoco.JacocoForceIgnore;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f21624a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f21625c;
        public float d;
        public float e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f21626f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f21627g = -1.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f21628h;

        @JacocoForceIgnore
        public final String toString() {
            return "luxIndex:" + this.f21624a + ",light:" + this.b + ",darkRatio:" + this.f21625c + ",middleRatio:" + this.d + ",brightRatio:" + this.e + ",result:" + this.f21626f + ",luxThreshold:" + this.f21627g;
        }
    }

    public static a a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return new a();
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        a aVar = new a();
        aVar.f21624a = byteBufferOrder.getFloat();
        aVar.b = byteBufferOrder.getFloat();
        aVar.f21625c = byteBufferOrder.getFloat();
        aVar.d = byteBufferOrder.getFloat();
        aVar.e = byteBufferOrder.getFloat();
        if (byteBufferOrder.capacity() >= 24) {
            aVar.f21627g = byteBufferOrder.getFloat();
        }
        return aVar;
    }
}
