package com.android.camera2.compat.theme.custom.cv.filter;

import Q0.b;
import Q0.c;
import Q0.g;
import Xb.C1113c;
import android.graphics.RectF;
import android.opengl.GLES20;
import com.android.camera.effect.renders.k;
import com.android.camera.log.Log;
import f6.InterfaceC2342g;
import p9.C3148b;

/* JADX INFO: loaded from: classes2.dex */
public class CvShadingRender extends k {
    private static final String TAG = "CvShader";
    private boolean mIsSnapshot;
    private int mLightTexture;
    private RectF mRenderBlock;
    private int mSourceTexture;
    private int mUniformBlockCount;
    private int mUniformBlockOffset;
    private int mUniformSourceTexture;

    public CvShadingRender(InterfaceC2342g interfaceC2342g, int i10) {
        super(interfaceC2342g, i10);
        this.mSourceTexture = 0;
        this.mLightTexture = 0;
        this.mIsSnapshot = false;
        this.mRenderBlock = null;
    }

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public void destroy() {
        Log.i(TAG, "destroy hash: " + hashCode(), new Object[0]);
        super.destroy();
    }

    @Override // com.android.camera.effect.renders.k, com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public boolean draw(b bVar) {
        if (!isAttriSupported(bVar.f7951a)) {
            return false;
        }
        int i10 = bVar.f7951a;
        if (i10 == 5) {
            c cVar = (c) bVar;
            this.mSourceTexture = cVar.f7952c.b();
            this.mIsSnapshot = cVar.d;
        } else if (i10 != 6) {
            Log.w(TAG, "attr unsupported, target:" + bVar.f7951a, new Object[0]);
        } else {
            g gVar = (g) bVar;
            this.mSourceTexture = gVar.f7961c;
            this.mIsSnapshot = gVar.d;
        }
        return super.draw(bVar);
    }

    @Override // com.android.camera.effect.renders.r
    public String getFragShaderString() {
        return C1113c.k(C3148b.f27472a, "shading_script/cv_style.c");
    }

    @Override // com.android.camera.effect.renders.k, com.android.camera.effect.renders.r
    public void initShader() {
        super.initShader();
        this.mUniformSourceTexture = GLES20.glGetUniformLocation(this.mProgram, "text_source");
        this.mUniformBlockCount = GLES20.glGetUniformLocation(this.mProgram, "blockCount");
        this.mUniformBlockOffset = GLES20.glGetUniformLocation(this.mProgram, "blockOffset");
    }

    @Override // com.android.camera.effect.renders.k
    public void initShaderValue(boolean z4) {
        RectF rectF;
        super.initShaderValue(z4);
        int i10 = this.mSourceTexture;
        if (i10 != 0) {
            bindTexture(i10, 33985);
            GLES20.glUniform1i(this.mUniformSourceTexture, 1);
        }
        if (!z4 || (rectF = this.mRenderBlock) == null) {
            return;
        }
        float fHeight = 1.0f / rectF.height();
        float f10 = this.mRenderBlock.top * fHeight;
        GLES20.glUniform1f(this.mUniformBlockCount, fHeight);
        GLES20.glUniform1f(this.mUniformBlockOffset, f10);
    }

    @Override // com.android.camera.effect.renders.n
    public void setRenderBlock(RectF rectF) {
        this.mRenderBlock = rectF;
        Log.d(TAG, "setRenderBlock rect:" + this.mRenderBlock, new Object[0]);
    }
}
