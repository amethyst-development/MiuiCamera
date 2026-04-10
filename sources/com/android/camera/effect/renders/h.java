package com.android.camera.effect.renders;

/* JADX INFO: loaded from: classes.dex */
public final class h extends k {
    @Override // com.android.camera.effect.renders.r
    public final String getFragShaderString() {
        return "#version 310 es\nprecision mediump float; \nuniform float uAlpha; \nuniform sampler2D sTexture; \nin vec2 vTexCoord; \nout vec4 outColor; \nvoid main() { \n    outColor = texture(sTexture, vTexCoord)*uAlpha; \n}";
    }
}
