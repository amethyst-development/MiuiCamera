package com.camera.heif;

/* JADX INFO: loaded from: classes2.dex */
public class HeifNative {
    static {
        System.loadLibrary("c++_shared");
        System.loadLibrary("cameraheif");
        System.loadLibrary("heif_jni");
    }

    public static native void addExif(String str, String str2, byte[] bArr);

    public static native long createHeifContext();

    public static native byte[] decodeHeif2RGBA(HeifSize heifSize, String str);

    public static native int encodeBitmap(byte[] bArr, int i10, int i11, String str);

    public static native int encodeYUV(byte[] bArr, int i10, int i11, String str);
}
