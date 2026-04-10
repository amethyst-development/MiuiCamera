package com.android.camera.effect.renders;

import android.graphics.Rect;
import f6.AbstractC2337b;

/* JADX INFO: loaded from: classes.dex */
public final class A extends m {
    @Override // com.android.camera.effect.renders.k
    public final void drawTexture(AbstractC2337b abstractC2337b, Rect rect, boolean z4) {
        a(abstractC2337b.d(), abstractC2337b.a());
        super.drawTexture(abstractC2337b, rect, z4);
    }

    @Override // com.android.camera.effect.renders.r
    public final String getFragShaderString() {
        return "#version 310 es\nprecision mediump float; \nuniform vec2 uStep; \nuniform sampler2D sTexture; \nin vec2 vTexCoord; \nout vec4 outColor; \nuniform float uAlpha; \nvoid main() { \n    vec2 step = vec2(0.0, uStep.y) ; \n    vec2 delta = step; \n    int radius = 10; \n    float factor = 1.0 / (float(radius + 1) * float(radius + 1)); \n    float weight = factor * float(radius + 1); \n    vec3 sum = texture(sTexture, vTexCoord).rgb * weight; \n    for (int i = 1; i <= radius; ++i) { \n        weight -= factor; \n        sum += (texture(sTexture, vTexCoord + delta).rgb + texture(sTexture, vTexCoord - delta).rgb) * weight; \n        delta += step; \n    } \n    outColor = vec4(sum, 1.0)*uAlpha; \n}";
    }
}
