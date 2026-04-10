package com.android.camera.effect.renders;

import android.graphics.Color;
import android.opengl.GLES20;
import f6.InterfaceC2342g;

/* JADX INFO: loaded from: classes.dex */
public final class E extends AbstractC1475d {
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12968i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12969j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12970k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f12971l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f12972m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f12973n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f12974o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f12975p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f12976q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f12977r;

    public E(InterfaceC2342g interfaceC2342g, int i10) {
        super(interfaceC2342g, i10);
        this.f12971l = 0.99f;
        this.f12972m = 0.01f;
        this.f12973n = 13458528;
        this.f12974o = 7189236;
        this.f12975p = 8.0f;
        this.f12976q = 10.0f;
        this.f12977r = 2.0f;
    }

    @Override // com.android.camera.effect.renders.k, com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public final boolean draw(Q0.b bVar) {
        this.f12977r += 1.0f;
        return super.draw(bVar);
    }

    @Override // com.android.camera.effect.renders.r
    public final String getFragShaderString() {
        return "#version 310 es\nprecision highp float; \nuniform sampler2D sTexture; \nin vec2 vTexCoord; \nout vec4 outColor; \nuniform vec2 uSize; \nuniform vec2 uStep; \nuniform float uWidth; \nuniform float uGap; \nuniform float uOffset; \nuniform float uAlpha; \nuniform vec3 uOverColor; \nuniform vec3 uUnderColor; \nuniform float uOverExposure; \nuniform float uUnderExposure; \nfloat smoothstep_pulse(float e0, float e1, float e2, float e3, float x) {\n    return smoothstep(e0,e1,x) - smoothstep(e2,e3,x);\n}\nvoid main() { \n    vec3 color = texture(sTexture, vTexCoord).rgb; \n    vec3 factor = vec3(0.2125, 0.7154, 0.0721); \n    float Y = dot(color, factor); \n    vec2 coord = vTexCoord * uSize; // convert to world coordinate \n    float x = coord.x + uOffset; \n    float y = coord.y; \n    float diff; \n    if (y > x) { \n        diff = y - x; \n    } else { \n        diff = x - y + uWidth; \n    } \n    float smoothWidth = uWidth * 0.25; \n    float eachWidth = mod(diff, uGap + uWidth);\n    if (eachWidth < uWidth) { \n        if (Y >= uOverExposure) { \n            vec4 overlay = vec4(uOverColor, Y)*uAlpha; \n            vec3 mixed = mix(color,overlay.rgb,smoothstep_pulse(0.0,0.25,0.75,1.0,eachWidth/uWidth)); \n            outColor = vec4(mixed,1.0); \n        } else if (Y < uUnderExposure) { \n            vec4 overlay = vec4(uUnderColor, Y)*uAlpha; \n            vec3 mixed = mix(color,overlay.rgb,smoothstep_pulse(0.0,0.25,0.75,1.0,eachWidth/uWidth)); \n            outColor = vec4(mixed,1.0); \n        } else { \n            outColor = vec4(color, 1)*uAlpha; \n        } \n    } else { \n        outColor = vec4(color, 1)*uAlpha; \n    } \n}";
    }

    @Override // com.android.camera.effect.renders.AbstractC1475d, com.android.camera.effect.renders.k, com.android.camera.effect.renders.r
    public final void initShader() {
        super.initShader();
        this.f12970k = GLES20.glGetUniformLocation(this.mProgram, "uSize");
        this.d = GLES20.glGetUniformLocation(this.mProgram, "uOverExposure");
        this.e = GLES20.glGetUniformLocation(this.mProgram, "uUnderExposure");
        this.f12965f = GLES20.glGetUniformLocation(this.mProgram, "uOverColor");
        this.f12966g = GLES20.glGetUniformLocation(this.mProgram, "uUnderColor");
        this.f12968i = GLES20.glGetUniformLocation(this.mProgram, "uWidth");
        this.f12969j = GLES20.glGetUniformLocation(this.mProgram, "uGap");
        this.f12967h = GLES20.glGetUniformLocation(this.mProgram, "uOffset");
    }

    @Override // com.android.camera.effect.renders.AbstractC1475d, com.android.camera.effect.renders.k
    public final void initShaderValue(boolean z4) {
        super.initShaderValue(z4);
        GLES20.glUniform2f(this.f12970k, this.mPreviewWidth, this.mPreviewHeight);
        GLES20.glUniform1f(this.d, this.f12971l);
        GLES20.glUniform1f(this.e, this.f12972m);
        int i10 = this.f12965f;
        int i11 = this.f12973n;
        GLES20.glUniform3f(i10, Color.red(i11) / 255.0f, Color.green(i11) / 255.0f, Color.blue(i11) / 255.0f);
        int i12 = this.f12966g;
        int i13 = this.f12974o;
        GLES20.glUniform3f(i12, Color.red(i13) / 255.0f, Color.green(i13) / 255.0f, Color.blue(i13) / 255.0f);
        GLES20.glUniform1f(this.f12968i, this.f12975p);
        GLES20.glUniform1f(this.f12969j, this.f12976q);
        GLES20.glUniform1f(this.f12967h, this.f12977r);
    }
}
