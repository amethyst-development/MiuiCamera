package com.miui.extravideoxmalgo.xaiomiAlogMedia;

import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes4.dex */
class ColorConverterJNI {
    private static final String TAG = "ColorConverterJNI";

    static {
        try {
            System.loadLibrary("slow_video_color_converter");
        } catch (UnsatisfiedLinkError unused) {
            Log.d(TAG, "slow_video_color_converter not found", new Object[0]);
        }
    }

    public static native int convertYuv420pToYvu420sp(int i10, int i11, byte[] bArr, byte[] bArr2);

    public static native int convertYuv420spToYvu420sp(int i10, int i11, byte[] bArr, byte[] bArr2, int i12, int i13, int i14, int i15, boolean z4);
}
