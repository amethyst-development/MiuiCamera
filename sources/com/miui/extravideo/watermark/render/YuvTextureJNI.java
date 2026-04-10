package com.miui.extravideo.watermark.render;

/* JADX INFO: loaded from: classes4.dex */
public class YuvTextureJNI {
    static {
        System.loadLibrary("YuvWatermark");
    }

    public static native void merge(int i10, int i11, int i12, int i13);

    public static native void setup(int i10, int i11, int i12, int i13, int i14, int i15);

    public static native void texture(byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17);
}
