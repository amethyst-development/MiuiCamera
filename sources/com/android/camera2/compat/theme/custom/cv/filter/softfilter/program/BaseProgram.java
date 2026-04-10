package com.android.camera2.compat.theme.custom.cv.filter.softfilter.program;

import A.C0589l2;
import Ge.i;
import Q0.b;
import Q0.c;
import Q0.g;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.work.Data;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import f6.C2336a;
import f6.InterfaceC2342g;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseProgram {
    private static final String TAG = "BaseProgram";
    protected int mAttributePosition;
    protected int mAttributeTexCoor;
    protected int[] mFrameBufferIds;
    protected int mProgram = 0;
    protected FloatBuffer mTexCoorBuffer;
    protected int[] mTextureIds;
    protected int mUniformAvg;
    protected int mUniformBlurScale;
    protected int mUniformExcludeMaxLumArea;
    protected int mUniformHeight;
    protected int mUniformLumThresh;
    protected int mUniformMVPMatrix;
    protected int mUniformMixRatio;
    protected int mUniformOrgTexture;
    protected int mUniformRadius;
    protected int mUniformSTMatrix;
    protected int mUniformScale;
    protected int mUniformTexture;
    protected int mUniformWidth;
    protected FloatBuffer mVertexBuffer;

    public void bindFrameBuffer(int i10, int i11, int i12) {
        int[] iArr = this.mTextureIds;
        if (iArr[i12] == 0 || this.mFrameBufferIds[i12] == 0) {
            iArr[i12] = glTexture(i10, i11);
            if (!GLES20.glIsTexture(this.mTextureIds[i12])) {
                Log.e(TAG, "texture is not available, id:" + this.mTextureIds[i12], new Object[0]);
            }
            this.mFrameBufferIds[i12] = MIGL.glGenFramebuffers(TAG);
            MIGL.glBindFramebuffer(this.mFrameBufferIds[i12]);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mTextureIds[i12], 0);
        }
        MIGL.glBindFramebuffer(this.mFrameBufferIds[i12]);
    }

    public void drawTexture(b bVar, boolean z4, InterfaceC2342g interfaceC2342g, int i10, int i11) {
        int iD = z4 ? ((c) bVar).f7952c.d() : ((g) bVar).b.width();
        int iA = z4 ? ((c) bVar).f7952c.a() : ((g) bVar).b.height();
        C2336a c2336a = (C2336a) interfaceC2342g;
        c2336a.f21996c.b();
        if (!GLES20.glIsProgram(this.mProgram)) {
            throw new RuntimeException("Invalid shader program. shaderProgram:" + this.mProgram);
        }
        GLES20.glUseProgram(this.mProgram);
        GLES20.glViewport(0, 0, i10, i11);
        float f10 = iD;
        float f11 = iA;
        P0.g gVar = c2336a.f21996c;
        Matrix.orthoM(gVar.d, 0, 0.0f, f10, 0.0f, f11, -1.0f, 1.0f);
        gVar.f(f10, f11);
    }

    public final int glTexture(int i10, int i11) {
        int iGlGenTextures = MIGL.glGenTextures(TAG);
        GLES20.glBindTexture(3553, iGlGenTextures);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9729.0f);
        GLES20.glTexImage2D(3553, 0, 6408, i10, i11, 0, 6408, 5121, null);
        StringBuilder sbB = C0589l2.b(i10, i11, "glTexture textureSize=", "x", " id=");
        sbB.append(iGlGenTextures);
        Log.v(TAG, sbB.toString());
        return iGlGenTextures;
    }

    public void init(int[] iArr, int[] iArr2) {
        initShader();
        initAttributePointer();
        this.mTextureIds = iArr;
        this.mFrameBufferIds = iArr2;
    }

    public void initAttributePointer() {
        if (this.mVertexBuffer == null) {
            this.mVertexBuffer = i.b(i.b);
        }
        if (this.mTexCoorBuffer == null) {
            this.mTexCoorBuffer = i.b(i.d);
        }
    }

    public abstract void initShader();
}
