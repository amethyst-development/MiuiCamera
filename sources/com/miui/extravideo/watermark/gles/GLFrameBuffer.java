package com.miui.extravideo.watermark.gles;

import K2.j;
import android.opengl.GLES20;
import androidx.work.Data;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;

/* JADX INFO: loaded from: classes4.dex */
public class GLFrameBuffer {
    private static final String TAG = "GLFrameBuffer";
    private int mFbo;
    private int mHeight;
    private int mTex;
    private int mWidth;

    public GLFrameBuffer(int i10, int i11) {
        initFramebuffer(i10, i11);
    }

    public int getFrameBufferId() {
        return this.mFbo;
    }

    public int getFrameBufferTextureId() {
        return this.mTex;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void initFramebuffer(int i10, int i11) {
        this.mWidth = i10;
        this.mHeight = i11;
        int iGlGenTextures = MIGL.glGenTextures(TAG);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iGlGenTextures);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexImage2D(3553, 0, 6408, i10, i11, 0, 6408, 5121, null);
        this.mTex = iGlGenTextures;
        int iGlGenFramebuffers = MIGL.glGenFramebuffers(TAG);
        MIGL.glBindFramebuffer(iGlGenFramebuffers);
        this.mFbo = iGlGenFramebuffers;
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mTex, 0);
        MIGL.glBindFramebuffer(0);
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (iGlCheckFramebufferStatus != 36053) {
            Log.e(TAG, j.g(iGlCheckFramebufferStatus, "framebuffer is not ready(", ")"), new Object[0]);
        }
    }

    public void release() {
        MIGL.glDeleteTexture(this.mTex, TAG);
        MIGL.glDeleteFramebuffer(this.mFbo, TAG);
        this.mTex = 0;
        this.mFbo = 0;
    }
}
