package com.xiaomi.texture.jni;

import A.N2;
import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import com.android.camera.log.Log;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0087 J#\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0087 J\u0011\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0087 J\u0013\u0010\u0015\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0087 J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0087 J\u0019\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001bH\u0087 J\u0013\u0010\u001c\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0087 J\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0087 JQ\u0010\u001e\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010\u001f2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0087 J\u001d\u0010%\u001a\u00020\u00132\b\u0010&\u001a\u0004\u0018\u00010\u00072\b\u0010'\u001a\u0004\u0018\u00010\u0007H\u0087 J3\u0010(\u001a\u00020\u00132\b\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0087 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/xiaomi/texture/jni/JniGraphicBuffer;", "", "<init>", "()V", "TAG", "", "createBuffer", "Landroid/hardware/HardwareBuffer;", IjkMediaMeta.IJKM_KEY_FORMAT, "", "width", "height", "usage", "", "bindTexId", "buffer", "texId", "type", "releaseEglImageKHR", "", "imageHandle", "release", "getYUVData", "", "mHardwareBuffer", "getYUVDataWithoutPadding", "isNV21", "", "getRGBDataWithoutPadding", "getStride", "processYUVBufferFromImage", "Ljava/nio/ByteBuffer;", "bufferY", "bufferU", "bufferV", "stride", "rowStride", "copyHWBufferRGBAToYUV", "rgbHardwareBuffer", "yuvHardwareBuffer", "loadTextureArray", "bitmap", "Landroid/graphics/Bitmap;", "textureId", "numLayers", "render-engine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JniGraphicBuffer {
    static {
        new JniGraphicBuffer();
        try {
            System.loadLibrary("render_engine");
        } catch (Throwable th2) {
            Log.e("JniGraphicBuffer", N2.g("JniGraphicBuffer: ", th2.getMessage()), new Object[0]);
        }
    }

    public static final native long bindTexId(HardwareBuffer buffer, int texId, int type);

    public static final native void copyHWBufferRGBAToYUV(HardwareBuffer rgbHardwareBuffer, HardwareBuffer yuvHardwareBuffer);

    public static final native HardwareBuffer createBuffer(int format, int width, int height, long usage);

    public static final native byte[] getRGBDataWithoutPadding(HardwareBuffer mHardwareBuffer);

    public static final native int getStride(HardwareBuffer mHardwareBuffer);

    public static final native byte[] getYUVData(HardwareBuffer mHardwareBuffer);

    public static final native byte[] getYUVDataWithoutPadding(HardwareBuffer mHardwareBuffer, boolean isNV21);

    public static final native void loadTextureArray(Bitmap bitmap, int textureId, int numLayers, int width, int height);

    public static final native void processYUVBufferFromImage(ByteBuffer buffer, ByteBuffer bufferY, ByteBuffer bufferU, ByteBuffer bufferV, int stride, int rowStride, int width, int height);

    public static final native void release(HardwareBuffer buffer);

    public static final native void releaseEglImageKHR(long imageHandle);
}
