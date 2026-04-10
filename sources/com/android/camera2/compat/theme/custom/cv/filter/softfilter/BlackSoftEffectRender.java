package com.android.camera2.compat.theme.custom.cv.filter.softfilter;

import Q0.b;
import Q0.c;
import Q0.g;
import com.android.camera.effect.renders.k;
import com.android.camera2.compat.theme.custom.cv.filter.softfilter.program.BlackFilterColorProgram;
import com.android.camera2.compat.theme.custom.cv.filter.softfilter.program.BlackHighLightProgram;
import com.android.camera2.compat.theme.custom.cv.filter.softfilter.program.DownBlurProgram;
import com.android.camera2.compat.theme.custom.cv.filter.softfilter.program.SamplingProgram;
import com.android.camera2.compat.theme.custom.cv.filter.softfilter.program.UpBlurProgram;
import com.xiaomi.gl.MIGL;
import f6.C2336a;
import f6.InterfaceC2342g;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class BlackSoftEffectRender extends k {
    private static final String FRAG = "#version 310 es\nprecision mediump float; \nuniform float uAlpha; \nuniform sampler2D sTexture; \nin vec2 vTexCoord; \nout vec4 outColor; \nvoid main() { \n    outColor = texture(sTexture, vTexCoord)*uAlpha; \n}";
    private static final String TAG = "BlackSoftEffectRender";
    private BlackFilterColorProgram mBlackFilterColorProgram;
    private BlackHighLightProgram mBlackHighLightProgram;
    private DownBlurProgram mDownBlurProgram;
    private int[] mFrameBufferIds;
    private boolean mIsBasicTexture;
    private SamplingProgram mSamplingProgram;
    private int[] mTextureIds;
    private UpBlurProgram mUpBlurProgram;

    public BlackSoftEffectRender(InterfaceC2342g interfaceC2342g, int i10) {
        super(interfaceC2342g, i10);
        this.mTextureIds = new int[7];
        this.mFrameBufferIds = new int[7];
        this.mSamplingProgram = new SamplingProgram();
        this.mBlackHighLightProgram = new BlackHighLightProgram();
        this.mDownBlurProgram = new DownBlurProgram();
        this.mUpBlurProgram = new UpBlurProgram();
        this.mBlackFilterColorProgram = new BlackFilterColorProgram();
        this.mSamplingProgram.init(this.mTextureIds, this.mFrameBufferIds);
        this.mBlackHighLightProgram.init(this.mTextureIds, this.mFrameBufferIds);
        this.mDownBlurProgram.init(this.mTextureIds, this.mFrameBufferIds);
        this.mUpBlurProgram.init(this.mTextureIds, this.mFrameBufferIds);
        this.mBlackFilterColorProgram.init(this.mTextureIds, this.mFrameBufferIds);
    }

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public void destroy() {
        MIGL.glDeleteTextures(this.mTextureIds, TAG);
        MIGL.glDeleteFramebuffers(this.mFrameBufferIds, TAG);
        Arrays.fill(this.mTextureIds, 0);
        Arrays.fill(this.mFrameBufferIds, 0);
        this.mSamplingProgram.release();
        this.mBlackHighLightProgram.release();
        this.mDownBlurProgram.release();
        this.mUpBlurProgram.release();
        this.mBlackFilterColorProgram.release();
        this.mSamplingProgram = null;
        this.mBlackHighLightProgram = null;
        this.mDownBlurProgram = null;
        this.mUpBlurProgram = null;
        this.mBlackFilterColorProgram = null;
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
        this.mBlackHighLightProgram.highLightPass(cVar, this.mIsBasicTexture, this.mGLCanvas, this.mSamplingProgram.getAvgBright(cVar, this.mIsBasicTexture, this.mGLCanvas), 1, 0.5f);
        this.mDownBlurProgram.downBlurPass(cVar, this.mIsBasicTexture, this.mGLCanvas);
        this.mUpBlurProgram.upBlurPass(cVar, this.mIsBasicTexture, this.mGLCanvas);
        MIGL.glBindFramebuffer(cVar.f7954g);
        this.mBlackFilterColorProgram.filterPass(cVar, this.mIsBasicTexture, this.mGLCanvas, this.mTextureIds[6]);
        ((C2336a) this.mGLCanvas).f21996c.c();
    }

    public void drawIntTexture(g gVar) {
        ((C2336a) this.mGLCanvas).f21996c.d();
        this.mBlackHighLightProgram.highLightPass(gVar, this.mIsBasicTexture, this.mGLCanvas, this.mSamplingProgram.getAvgBright(gVar, this.mIsBasicTexture, this.mGLCanvas), 1, 0.5f);
        this.mDownBlurProgram.downBlurPass(gVar, this.mIsBasicTexture, this.mGLCanvas);
        this.mUpBlurProgram.upBlurPass(gVar, this.mIsBasicTexture, this.mGLCanvas);
        MIGL.glBindFramebuffer(gVar.f7962f);
        this.mBlackFilterColorProgram.filterPass(gVar, this.mIsBasicTexture, this.mGLCanvas, this.mTextureIds[6]);
        ((C2336a) this.mGLCanvas).f21996c.c();
    }

    @Override // com.android.camera.effect.renders.r
    public String getFragShaderString() {
        return FRAG;
    }
}
