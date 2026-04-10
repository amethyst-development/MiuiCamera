package com.xiaomi.texture.jni;

import A.N2;
import com.android.camera.log.Log;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0087 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/xiaomi/texture/jni/Util;", "", "<init>", "()V", "TAG", "", "dumpYuvImage", "", "pY", "Ljava/nio/ByteBuffer;", "pU", "width", "", "height", "stride", "cropRect", "", "render-engine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Util {
    static {
        new Util();
        try {
            System.loadLibrary("render_engine");
        } catch (Throwable th2) {
            Log.e("Util", N2.g("Util: ", th2.getMessage()), new Object[0]);
        }
    }

    public static final native byte[] dumpYuvImage(ByteBuffer pY, ByteBuffer pU, int width, int height, int stride, int[] cropRect);
}
