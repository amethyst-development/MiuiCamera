package com.xiaomi.gl.texture;

import A.C0589l2;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes5.dex */
public class Jpeg {
    static {
        try {
            System.loadLibrary("CameraToolJNI");
        } catch (Throwable th2) {
            Log.e("Jpeg", "Jpeg load CameraToolJNI.so failed.", th2);
        }
    }

    public static byte[] a(byte[] bArr, int i10, int i11, int i12) {
        if (bArr.length * 2 != i10 * i11 * 3) {
            StringBuilder sbB = C0589l2.b(i10, i11, "nv21CompressToJpeg: size error, expected: ", " x ", " dataLen: ");
            sbB.append(bArr.length);
            Log.d("Jpeg", sbB.toString(), new Object[0]);
        }
        return nv21ToJpeg(bArr, i10, i11, i12);
    }

    public static native byte[] decodeJpegToRGBA(byte[] bArr);

    public static native byte[] decodeJpegToYuv420sp(byte[] bArr);

    public static native byte[] dumpFboJpegPicture(int i10, int i11, int i12, int i13, int i14);

    public static native byte[] i420CompressToJpeg(byte[] bArr, int i10, int i11, int i12);

    public static native int[] loadJpegToTexture(byte[] bArr, int i10, int i11);

    public static native byte[] nv21ToJpeg(byte[] bArr, int i10, int i11, int i12);

    public static native byte[] rgba2yuv420sp(byte[] bArr, int i10, int i11);

    public static native byte[] turboI420ToJpeg(byte[] bArr, int i10, int i11, int i12);

    public static native byte[] yuv420sp2rgba(byte[] bArr, int i10, int i11);
}
