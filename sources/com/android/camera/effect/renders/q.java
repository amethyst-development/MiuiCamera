package com.android.camera.effect.renders;

import A.C0594m2;
import P5.C0996g;
import P5.C0998h;
import android.opengl.GLES20;
import com.android.camera.log.Log;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class q extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13024a;
    public int b;

    @Override // com.android.camera.effect.renders.k, com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public final boolean draw(Q0.b bVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zDraw = super.draw(bVar);
        Log.d("RgbToYuvRender", C0594m2.d(jCurrentTimeMillis, new StringBuilder("drawTime=")), new Object[0]);
        return zDraw;
    }

    @Override // com.android.camera.effect.renders.r
    public final String getFragShaderString() {
        return "#version 310 es\nprecision highp float; \nuniform sampler2D sTexture; \nuniform vec2 uSize; \nin vec2 vTexCoord; \nout vec4 outColor; \nuniform float uAlpha; \nuniform float uMtkPlatform; \nfloat getY(float x, float y) { \n    vec3 pix = texture(sTexture, vec2(x, y)).rgb; \n    return 0.299 * pix.r + 0.587 * pix.g + 0.114 * pix.b; \n} \nfloat getU(float x, float y) { \n    vec3 pix = texture(sTexture, vec2(x, y)).rgb; \n    return clamp(-0.16874 * pix.r - 0.33126 * pix.g + 0.5 * pix.b + 0.5, 0.0, 1.0); \n} \nfloat getV(float x, float y) { \n    vec3 pix = texture(sTexture, vec2(x, y)).rgb; \n    return clamp(0.5 * pix.r - 0.41869 * pix.g - 0.08131 * pix.b + 0.5, 0.0, 1.0); \n} \nvoid main() { \n    float x, y; \n    if (vTexCoord.y < 0.5) { \n        if (vTexCoord.x < 0.25) { \n            x = (vTexCoord.x - 0.5 / uSize.x) * 4.0 + 0.5 / uSize.x; \n            y = (vTexCoord.y -  0.5 / uSize.y) * 2.0 + 0.5 / uSize.y; \n        } else if (vTexCoord.x < 0.5) { \n            x = (vTexCoord.x -  0.5 / uSize.x ) * 4.0 + 0.5 / uSize.x - 1.0; \n            y = (vTexCoord.y -  0.5 / uSize.y )* 2.0 + 0.5 / uSize.y + 1.0 / uSize.y; \n        } \n        vec4 yyyy; \n        yyyy.x = getY(x + 0.0 / uSize.x, y); \n        yyyy.y = getY(x + 1.0 / uSize.x, y); \n        yyyy.z = getY(x + 2.0 / uSize.x, y); \n        yyyy.w = getY(x + 3.0 / uSize.x, y); \n        outColor = yyyy; \n    } else if (vTexCoord.y < 0.75 + 0.6 / uSize.y) { \n        if (vTexCoord.x < 0.25) { \n            x = (vTexCoord.x -  0.5 / uSize.x) * 4.0 + 0.5 / uSize.x ; \n            y = (vTexCoord.y -  0.5 / uSize.y) * 4.0 + 0.5 / uSize.y - 2.0 ; \n        } else if (vTexCoord.x < 0.5) { \n            x = (vTexCoord.x - 0.5 / uSize.x )* 4.0 + 0.5 / uSize.x - 1.0 ; \n            y = (vTexCoord.y - 0.5 / uSize.y) * 4.0 + 0.5 /uSize.y - 2.0  + 2.0 / uSize.y; \n        } \n        vec4 uvuv; \n        uvuv.x = getU(x + 0.0 / uSize.x, y); \n        uvuv.y = getV(x + 0.0 / uSize.x, y); \n        uvuv.z = getU(x + 2.0 / uSize.x, y); \n        uvuv.w = getV(x + 2.0 / uSize.x, y); \n        vec4 reformatuvuv = uMtkPlatform > 0.5 ? vec4(uvuv.y,uvuv.x,uvuv.w,uvuv.z) : uvuv;\n        outColor = reformatuvuv; \n    } \n}";
    }

    @Override // com.android.camera.effect.renders.k, com.android.camera.effect.renders.r
    public final void initShader() {
        super.initShader();
        this.f13024a = GLES20.glGetUniformLocation(this.mProgram, "uSize");
        this.b = GLES20.glGetUniformLocation(this.mProgram, "uMtkPlatform");
    }

    @Override // com.android.camera.effect.renders.k
    public final void initShaderValue(boolean z4) {
        super.initShaderValue(z4);
        GLES20.glUniform2f(this.f13024a, this.mViewportWidth, this.mViewportHeight);
        C0996g c0996gP = F3.f.T().P();
        int iM0 = c0996gP != null ? C0998h.m0(c0996gP) : -1;
        if (C3594c.f29863i || 2 == iM0) {
            GLES20.glUniform1f(this.b, 1.0f);
        } else {
            GLES20.glUniform1f(this.b, 0.0f);
        }
    }
}
