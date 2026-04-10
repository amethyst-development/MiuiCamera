package com.android.camera.effect.renders;

import android.graphics.Color;
import android.opengl.GLES20;
import f6.InterfaceC2342g;

/* JADX INFO: renamed from: com.android.camera.effect.renders.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1476e extends AbstractC1475d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f12985h = Wb.f.e("camera_peaking_mf_threshold", 130) / 100.0f;
    public final float d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12987g;

    public C1476e(InterfaceC2342g interfaceC2342g, int i10) {
        super(interfaceC2342g, i10);
        this.d = f12985h;
        this.f12986f = 16331023;
    }

    @Override // com.android.camera.effect.renders.r
    public final String getFragShaderString() {
        return "#version 310 es\nprecision mediump float; \nuniform float uThreshold; \nuniform vec3 uPeakColor; \nuniform vec2 uStep; \nuniform sampler2D sTexture; \nin vec2 vTexCoord; \nout vec4 outColor;\nfloat laplacian_filter() { \n    vec2 step = uStep; \n    float tl = texture(sTexture, vTexCoord + vec2(-step.x, step.y)).r; \n    float tm = texture(sTexture, vTexCoord + vec2(0.0,     step.y)).r; \n    float tr = texture(sTexture, vTexCoord + vec2(step.x,  step.y)).r; \n    float ml = texture(sTexture, vTexCoord + vec2(-step.x,    0.0)).r; \n    float mr = texture(sTexture, vTexCoord + vec2(step.x,     0.0)).r; \n    float bl = texture(sTexture, vTexCoord + vec2(-step.x,    -step.y)).r; \n    float bm = texture(sTexture, vTexCoord + vec2(0.0,    -step.y)).r; \n    float br = texture(sTexture, vTexCoord + vec2(step.x,    -step.y)).r; \n    float GradX = -tl + tr - 2.0 * ml + 2.0 * mr - bl + br; \n    float GradY = tl +  2.0 * tm + tr - bl - 2.0 * bm - br; \n    return length(vec2(GradX,GradY)); \n} \nvoid main() { \n    float gray = laplacian_filter(); \n    if (gray > uThreshold) { \n        outColor.rgb = uPeakColor; \n        outColor.a = 1.0; \n    } else { \n        outColor = texture(sTexture, vTexCoord); \n    } \n}";
    }

    @Override // com.android.camera.effect.renders.AbstractC1475d, com.android.camera.effect.renders.k, com.android.camera.effect.renders.r
    public final void initShader() {
        super.initShader();
        this.e = GLES20.glGetUniformLocation(this.mProgram, "uThreshold");
        this.f12987g = GLES20.glGetUniformLocation(this.mProgram, "uPeakColor");
    }

    @Override // com.android.camera.effect.renders.AbstractC1475d, com.android.camera.effect.renders.k
    public final void initShaderValue(boolean z4) {
        super.initShaderValue(z4);
        GLES20.glUniform1f(this.e, this.d);
        int i10 = this.f12987g;
        int i11 = this.f12986f;
        GLES20.glUniform3f(i10, Color.red(i11) / 255.0f, Color.green(i11) / 255.0f, Color.blue(i11) / 255.0f);
    }
}
