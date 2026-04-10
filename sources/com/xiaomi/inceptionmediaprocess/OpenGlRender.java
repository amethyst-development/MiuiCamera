package com.xiaomi.inceptionmediaprocess;

import A3.H2;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class OpenGlRender {
    private static String TAG = "OpenGlRender";

    public OpenGlRender() {
        Log.d(TAG, "construction");
    }

    private static native void FrameAvailableJni();

    private static native void RenderFrameJni();

    private static native void SetCurrentGLContextJni(int i10);

    private static native void SetOpengGlRenderParamsJni(int i10, int i11, int i12, int i13, int i14, byte[] bArr, byte[] bArr2);

    private native void SetWindowSizeJni(int i10, int i11, int i12, int i13);

    public void RenderFrame() {
        RenderFrameJni();
    }

    public void SetCurrentGLContext(int i10) {
        H2.m(i10, "SetCurrentGLContext, surface texture: ", TAG);
        SetCurrentGLContextJni(i10);
    }

    public void SetOpengGlRenderParams(int i10, int i11, int i12, int i13, int i14, byte[] bArr, byte[] bArr2) {
        Log.d(TAG, "SetOpengGlRenderParams");
        SetOpengGlRenderParamsJni(i10, i11, i12, i13, i14, bArr, bArr2);
    }

    public void SetWindowSize(int i10, int i11, int i12, int i13) {
        SetWindowSizeJni(i10, i11, i12, i13);
    }

    public void onFrameAvailable() {
        FrameAvailableJni();
    }
}
