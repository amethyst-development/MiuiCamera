package com.xiaomi.gl.texture;

import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes5.dex */
public class CameraNativeTool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f18696a = 0;

    static {
        try {
            System.loadLibrary("CameraToolJNI");
        } catch (Exception e) {
            Log.e("ShaderNativeUtil", "CameraToolJNI load CameraToolJNI.so failed.", e);
        }
    }

    public static native HardwareBuffer bitmapToHardwareBuffer(Bitmap bitmap);

    public static native byte[] compressHardwareBuffer(HardwareBuffer hardwareBuffer, int[] iArr, boolean z4, int i10, boolean z7);

    public static native void drawMiMovieBlackBridge(HardwareBuffer hardwareBuffer, float f10);

    public static native void hardwareBufferToBitmap(HardwareBuffer hardwareBuffer, Bitmap bitmap);

    public static native boolean isNv21(HardwareBuffer hardwareBuffer);

    public static native HardwareBuffer jpegToHardwareBuffer(byte[] bArr, boolean z4);

    public static native byte[] readHardWareBuffer(HardwareBuffer hardwareBuffer);
}
