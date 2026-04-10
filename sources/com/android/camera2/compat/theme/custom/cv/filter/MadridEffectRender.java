package com.android.camera2.compat.theme.custom.cv.filter;

import Q0.b;
import Q0.c;
import Q0.g;
import Xb.C1113c;
import android.graphics.RectF;
import android.opengl.GLES20;
import com.android.camera.effect.EffectController;
import com.android.camera.effect.renders.k;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import f6.InterfaceC2342g;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class MadridEffectRender extends k {
    private static final String TAG = "MadridEffectRender";
    private final AtomicLong mFrameNumberCount;
    private boolean mIsSnapshot;
    private boolean mNeedDark;
    private boolean mNeedNoise;
    private boolean mNeedUpdateTexture;
    private RectF mRenderBlock;
    private int mSourceTexture;
    private int mUniformBlockCount;
    private int mUniformBlockOffset;
    private int mUniformFrameCount;
    private int mUniformNeedDark;
    private int mUniformNeedNoise;
    private int mUniformNoiseDensity;
    private int mUniformSourceTexture;

    public MadridEffectRender(InterfaceC2342g interfaceC2342g, int i10) {
        super(interfaceC2342g, i10);
        this.mNeedNoise = false;
        this.mNeedDark = false;
        this.mSourceTexture = 0;
        this.mIsSnapshot = false;
        this.mNeedUpdateTexture = true;
        this.mRenderBlock = null;
        this.mFrameNumberCount = new AtomicLong();
    }

    private float getNoiseDensity() {
        int i10 = this.mSnapshotOriginHeight;
        if (i10 <= 0) {
            i10 = this.mPreviewHeight;
        }
        return (float) ((((double) i10) * 0.4d) / ((double) this.mPreviewHeight));
    }

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public void destroy() {
        Log.i(TAG, "destroy hash: " + hashCode(), new Object[0]);
        if (this.mFrameNumberCount.get() != 0) {
            this.mFrameNumberCount.set(0L);
        }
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
        } else if (i10 == 6) {
            g gVar = (g) bVar;
            this.mSourceTexture = gVar.f7961c;
            this.mIsSnapshot = gVar.d;
        }
        return super.draw(bVar);
    }

    @Override // com.android.camera.effect.renders.r
    public String getFragShaderString() {
        return C1113c.k(Global.getContext(), "shading_script/frag_madrid.c");
    }

    @Override // com.android.camera.effect.renders.k, com.android.camera.effect.renders.r
    public void initShader() {
        super.initShader();
        this.mUniformSourceTexture = GLES20.glGetUniformLocation(this.mProgram, "text_source");
        this.mUniformNeedDark = GLES20.glGetUniformLocation(this.mProgram, "needDark");
        this.mUniformNeedNoise = GLES20.glGetUniformLocation(this.mProgram, "needNoise");
        this.mUniformFrameCount = GLES20.glGetUniformLocation(this.mProgram, "frameNumberCount");
        this.mUniformNoiseDensity = GLES20.glGetUniformLocation(this.mProgram, "noiseDensity");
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
        if (EffectController.A(EffectController.q().d)) {
            this.mNeedNoise = true;
        } else {
            this.mNeedNoise = false;
        }
        if (this.mIsSnapshot) {
            GLES20.glUniform1i(this.mUniformNeedDark, this.mNeedDark ? 1 : 0);
        } else {
            boolean z7 = EffectController.z(EffectController.q().d);
            this.mNeedDark = z7;
            GLES20.glUniform1i(this.mUniformNeedDark, z7 ? 1 : 0);
        }
        GLES20.glUniform1i(this.mUniformNeedNoise, this.mNeedNoise ? 1 : 0);
        this.mFrameNumberCount.getAndIncrement();
        GLES20.glUniform1f(this.mUniformFrameCount, this.mFrameNumberCount.get());
        GLES20.glUniform1f(this.mUniformNoiseDensity, getNoiseDensity());
        if (!z4 || (rectF = this.mRenderBlock) == null) {
            return;
        }
        float fHeight = 1.0f / rectF.height();
        float f10 = this.mRenderBlock.top * fHeight;
        GLES20.glUniform1f(this.mUniformBlockCount, fHeight);
        GLES20.glUniform1f(this.mUniformBlockOffset, f10);
    }

    @Override // com.android.camera.effect.renders.n
    @JacocoIgnore(ignore = false, key = "isSupportRenderEngineV2", type = 0)
    public void setDarkEffectEnable(boolean z4) {
        this.mNeedDark = z4;
    }

    @Override // com.android.camera.effect.renders.n
    @JacocoIgnore(ignore = false, key = "isSupportRenderEngineV2", type = 0)
    public void setRenderBlock(RectF rectF) {
        this.mRenderBlock = rectF;
        Log.d(TAG, "setRenderBlock rect:" + this.mRenderBlock, new Object[0]);
    }
}
