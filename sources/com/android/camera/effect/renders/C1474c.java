package com.android.camera.effect.renders;

import java.nio.FloatBuffer;

/* JADX INFO: renamed from: com.android.camera.effect.renders.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1474c extends k {
    @Override // com.android.camera.effect.renders.r
    public final String getFragShaderString() {
        return "#version 310 es\nprecision mediump float; \nuniform float uAlpha; \nuniform sampler2D sTexture; \nin vec2 vTexCoord; \nout vec4 outColor; \nvoid main() { \n    outColor = texture(sTexture, vTexCoord)*uAlpha; \n}";
    }

    @Override // com.android.camera.effect.renders.k, com.android.camera.effect.renders.r
    public final void initVertexData() {
        FloatBuffer floatBufferAsFloatBuffer = r.allocateByteBuffer(32).asFloatBuffer();
        this.mVertexBuffer = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(new float[]{0.128f, 1.0f, 0.872f, 1.0f, 0.128f, 0.0f, 0.872f, 0.0f});
        this.mVertexBuffer.position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = r.allocateByteBuffer(32).asFloatBuffer();
        this.mTexCoorBuffer = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(new float[]{0.128f, 1.0f, 0.872f, 1.0f, 0.128f, 0.0f, 0.872f, 0.0f});
        this.mTexCoorBuffer.position(0);
    }
}
