package com.xiaomi.Video2GifEditer;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class OpenGlRender {
    private static String TAG = "OpenGlRender";
    private int mAttribtexture;
    private int mAttribvertex;
    private int mTextureUniformU;
    private int mTextureUniformV;
    private int mTextureUniformY;
    private byte[] mTextureVertices_buffer;
    private int mTexture_u;
    private int mTexture_v;
    private int mTexture_y;
    private byte[] mVertexVertices_buffer;

    public OpenGlRender() {
        Log.d(TAG, "construction");
    }

    private static native void RenderFrameJni();

    private static native void SetCurrentGLContextJni();

    private static native void SetOpengGlRenderParamsJni(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, byte[] bArr, byte[] bArr2);

    public void RenderFrame() {
        RenderFrameJni();
    }

    public void SetOpengGlRenderParams(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, byte[] bArr, byte[] bArr2) {
        Log.d(TAG, "SetOpengGlRenderParams");
        SetOpengGlRenderParamsJni(i10, i11, i12, i13, i14, i15, i16, i17, bArr, bArr2);
    }
}
