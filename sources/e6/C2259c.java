package e6;

import A.B2;
import com.android.camera.log.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;
import w7.C3594c;

/* JADX INFO: renamed from: e6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2259c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f21607a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f21608c;
    public int d;
    public float e;

    public static C2259c a(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            boolean z4 = C3594c.f29865k;
            if (length >= (z4 ? 20 : 16)) {
                ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
                float f10 = byteBufferOrder.getFloat();
                float f11 = byteBufferOrder.getFloat();
                float f12 = byteBufferOrder.getFloat();
                int i10 = byteBufferOrder.getInt();
                float f13 = z4 ? byteBufferOrder.getFloat() : 0.0f;
                C2259c c2259c = new C2259c();
                c2259c.f21607a = f10;
                c2259c.b = f11;
                c2259c.f21608c = f12;
                c2259c.d = i10;
                c2259c.e = f13;
                return c2259c;
            }
        }
        Locale locale = Locale.ENGLISH;
        Log.d("AWBFrameControl", B2.e(C3594c.f29865k ? 20 : 16, bArr == null ? 0 : bArr.length, "Expected size should be ", ", but got: "), new Object[0]);
        return null;
    }
}
