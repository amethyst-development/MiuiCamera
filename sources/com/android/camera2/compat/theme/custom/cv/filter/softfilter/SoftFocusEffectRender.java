package com.android.camera2.compat.theme.custom.cv.filter.softfilter;

import Q0.b;
import Q0.c;
import Q0.g;
import com.android.camera.effect.renders.k;
import com.android.camera2.compat.theme.custom.cv.filter.softfilter.program.BlurProgram;
import com.android.camera2.compat.theme.custom.cv.filter.softfilter.program.FocusFilterColorProgram;
import com.android.camera2.compat.theme.custom.cv.filter.softfilter.program.MixProgram;
import com.android.camera2.compat.theme.custom.cv.filter.softfilter.program.SamplingProgram;
import com.xiaomi.gl.MIGL;
import f6.C2336a;
import f6.InterfaceC2342g;

/* JADX INFO: loaded from: classes2.dex */
public class SoftFocusEffectRender extends k {
    private static final String FRAG = "#version 310 es\nprecision mediump float; \nuniform float uAlpha; \nuniform sampler2D sTexture; \nin vec2 vTexCoord; \nout vec4 outColor; \nvoid main() { \n    outColor = texture(sTexture, vTexCoord)*uAlpha; \n}";
    private static final String TAG = "SoftFocusEffectRender";
    private BlurProgram mBlurProgram;
    private FocusFilterColorProgram mFocusFilterColorProgram;
    private int[] mFrameBufferIds;
    private boolean mIsBasicTexture;
    private MixProgram mMixProgram;
    private SamplingProgram mSamplingProgram;
    private int[] mTextureIds;

    public SoftFocusEffectRender(InterfaceC2342g interfaceC2342g, int i10) {
        super(interfaceC2342g, i10);
        this.mTextureIds = new int[4];
        this.mFrameBufferIds = new int[4];
        this.mSamplingProgram = new SamplingProgram();
        this.mMixProgram = new MixProgram();
        this.mBlurProgram = new BlurProgram();
        this.mFocusFilterColorProgram = new FocusFilterColorProgram();
        this.mSamplingProgram.init(this.mTextureIds, this.mFrameBufferIds);
        this.mMixProgram.init(this.mTextureIds, this.mFrameBufferIds);
        this.mBlurProgram.init(this.mTextureIds, this.mFrameBufferIds);
        this.mFocusFilterColorProgram.init(this.mTextureIds, this.mFrameBufferIds);
    }

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public void destroy() {
        MIGL.glDeleteTextures(this.mTextureIds, TAG);
        MIGL.glDeleteFramebuffers(this.mFrameBufferIds, TAG);
        this.mSamplingProgram.release();
        this.mMixProgram.release();
        this.mBlurProgram.release();
        this.mFocusFilterColorProgram.release();
        this.mSamplingProgram = null;
        this.mMixProgram = null;
        this.mBlurProgram = null;
        this.mFocusFilterColorProgram = null;
        this.mTextureIds = null;
        this.mFrameBufferIds = null;
    }

    @Override // com.android.camera.effect.renders.k, com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public boolean draw(b bVar) {
        if (!isAttriSupported(bVar.f7951a)) {
            return false;
        }
        int i10 = bVar.f7951a;
        if (i10 == 5) {
            this.mIsBasicTexture = true;
            drawBasicTexture((c) bVar);
        } else if (i10 == 6) {
            this.mIsBasicTexture = false;
            drawIntTexture((g) bVar);
        }
        return true;
    }

    public void drawBasicTexture(c cVar) {
        ((C2336a) this.mGLCanvas).f21996c.d();
        this.mMixProgram.mixPass(cVar, this.mIsBasicTexture, this.mGLCanvas, this.mSamplingProgram.getAvgBright(cVar, this.mIsBasicTexture, this.mGLCanvas));
        this.mBlurProgram.blurPass(cVar, this.mIsBasicTexture, this.mGLCanvas);
        MIGL.glBindFramebuffer(cVar.f7954g);
        this.mFocusFilterColorProgram.filterPass(cVar, this.mIsBasicTexture, this.mGLCanvas, this.mTextureIds[1]);
        ((C2336a) this.mGLCanvas).f21996c.c();
    }

    public void drawIntTexture(g gVar) {
        ((C2336a) this.mGLCanvas).f21996c.d();
        this.mMixProgram.mixPass(gVar, this.mIsBasicTexture, this.mGLCanvas, this.mSamplingProgram.getAvgBright(gVar, this.mIsBasicTexture, this.mGLCanvas));
        this.mBlurProgram.blurPass(gVar, this.mIsBasicTexture, this.mGLCanvas);
        MIGL.glBindFramebuffer(gVar.f7962f);
        this.mFocusFilterColorProgram.filterPass(gVar, this.mIsBasicTexture, this.mGLCanvas, this.mTextureIds[1]);
        ((C2336a) this.mGLCanvas).f21996c.c();
    }

    @Override // com.android.camera.effect.renders.r
    public String getFragShaderString() {
        return FRAG;
    }
}
