package com.miui.extravideo.common;

/* JADX INFO: loaded from: classes4.dex */
class ColorConverterJNI {
    static {
        System.loadLibrary("video_extra_color_converter");
    }

    public static native int convertYuv420pToYvu420sp(int i10, int i11, byte[] bArr, byte[] bArr2);

    public static native int convertYuv420sp32mToYvu420sp(int i10, int i11, byte[] bArr, byte[] bArr2, int i12);

    public static native int convertYuv420sp64x32TileToYvu420sp(int i10, int i11, byte[] bArr, byte[] bArr2);

    public static native int convertYuv420spToYvu420sp(int i10, int i11, byte[] bArr, byte[] bArr2, int i12, int i13, int i14, int i15, boolean z4);
}
