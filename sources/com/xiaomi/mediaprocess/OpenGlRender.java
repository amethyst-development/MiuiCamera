package com.xiaomi.mediaprocess;

import A3.H2;
import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class OpenGlRender {
    public OpenGlRender() {
        Log.d("OpenGlRender", "construction");
    }

    private static native void FrameAvailableJni();

    private static native void RenderFrameJni();

    private static native void SetCurrentGLContextJni(int i10);

    private static native void SetOpengGlRenderParamsJni(int i10, int i11, int i12, int i13, int i14, byte[] bArr, byte[] bArr2);

    private native void SetWindowSizeJni(int i10, int i11, int i12, int i13);

    public static void a() {
        RenderFrameJni();
    }

    public static void b(int i10) {
        H2.m(i10, "SetCurrentGLContext, surface texture: ", "OpenGlRender");
        SetCurrentGLContextJni(i10);
    }

    public static void c(int i10, int i11, int i12, int i13, int i14, byte[] bArr, byte[] bArr2) {
        Log.d("OpenGlRender", "SetOpengGlRenderParams");
        SetOpengGlRenderParamsJni(i10, i11, i12, i13, i14, bArr, bArr2);
    }

    public final void d(int i10, int i11, int i12, int i13) {
        SetWindowSizeJni(i10, i11, i12, i13);
    }
}
