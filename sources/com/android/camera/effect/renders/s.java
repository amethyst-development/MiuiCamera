package com.android.camera.effect.renders;

import android.graphics.Rect;
import android.opengl.GLES20;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import f6.C2336a;
import f6.C2341f;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class s extends r {
    public static final float[] b = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float[] f13025c = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13026a;

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public final boolean draw(Q0.b bVar) {
        MIGL.checkGlError("draw start");
        if (!isAttriSupported(bVar.f7951a)) {
            return false;
        }
        Q0.e eVar = (Q0.e) bVar;
        C2341f c2341f = eVar.d;
        if (c2341f == null) {
            Log.e("SurfaceTextureRender", "drawTexture: texture is null", new Object[0]);
            return true;
        }
        float[] fArr = eVar.f7955c;
        Rect rect = eVar.b;
        GLES20.glUseProgram(0);
        GLES20.glUseProgram(this.mProgram);
        MIGL.checkGlError("glUseProgram");
        if (!bindTexture(c2341f, 33984)) {
            Log.e("SurfaceTextureRender", "fail bind texture " + c2341f.b(), new Object[0]);
            return true;
        }
        GLES20.glVertexAttribPointer(this.mAttributePositionH, 2, 5126, false, 8, (Buffer) this.mVertexBuffer);
        GLES20.glVertexAttribPointer(this.mAttributeTexCoorH, 2, 5126, false, 8, (Buffer) this.mTexCoorBuffer);
        GLES20.glEnableVertexAttribArray(this.mAttributePositionH);
        GLES20.glEnableVertexAttribArray(this.mAttributeTexCoorH);
        updateViewport();
        P0.g gVar = ((C2336a) this.mGLCanvas).f21996c;
        float f10 = gVar.f6492g;
        float f11 = gVar.f6493h;
        setBlendEnabled(this.mBlendEnabled && (f10 < 0.95f || f11 >= 0.0f));
        ((C2336a) this.mGLCanvas).f21996c.d();
        ((C2336a) this.mGLCanvas).f21996c.g(rect.left, rect.top);
        ((C2336a) this.mGLCanvas).f21996c.f(rect.width(), rect.height());
        GLES20.glUniformMatrix4fv(this.mUniformMVPMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.a(), 0);
        GLES20.glUniformMatrix4fv(this.mUniformSTMatrixH, 1, false, fArr, 0);
        GLES20.glUniform1i(this.mUniformTextureH, 0);
        GLES20.glUniform1f(this.mUniformAlphaH, ((C2336a) this.mGLCanvas).f21996c.f6492g);
        GLES20.glUniform1f(this.mUniformBlendAlphaH, f11);
        if (eVar.f7956f == Ge.a.b) {
            if (eVar.f7957g == Ge.a.f3097a) {
                GLES20.glUniform1f(this.f13026a, 1.0f);
            } else {
                GLES20.glUniform1f(this.f13026a, 0.0f);
            }
        }
        GLES20.glDrawArrays(5, 0, 4);
        ((C2336a) this.mGLCanvas).f21996c.c();
        MIGL.checkGlError("draw end");
        return true;
    }

    @Override // com.android.camera.effect.renders.r
    public final String getFragShaderString() {
        return "#version 310 es\n#extension GL_OES_EGL_image_external_essl3 : enable\nprecision mediump float;\nuniform float uDisplayP3ToSrgb;\nuniform float uAlpha;\nuniform float uMixAlpha;\nuniform samplerExternalOES sTexture;\nin vec2 vTexCoord; \nout vec4 outColor; \nconst mat3 CSC_XYZ_TO_SRGB = mat3(\n     3.240969941904521, -0.9692436362808798,  0.05563007969699361,\n    -1.537383177570093,  1.87596750150772,   -0.2039769588889765,\n    -0.4986107602930033, 0.04155505740717561, 1.056971514242878\n);\nconst mat3 CSC_DISPLAY_P3_TO_XYZ = mat3(\n    0.4865709486482162, 0.2289745640697488, 0.0,\n    0.2656676931690929, 0.6917385218365062, 0.04511338185890257,\n    0.1982172852343625, 0.079286914093745,  1.04394436890097500\n);\nconst mat3 CSC_XYZ_TO_BT2020 = mat3(\n     1.716651187971267, -0.666684351832489,   0.01763985744531091,\n    -0.3556707837763924, 1.616481236634939,  -0.04277061325780865,\n    -0.2533662813736598, 0.01576854581391113, 0.942103121235474\n);\nfloat oetf_inverse_SMPTE_170M(float rgb) {\n    return rgb < 0.081 ? rgb / 4.5 : pow((rgb + 0.099) / 1.099, 1.0 / 0.45);\n}\nfloat oetf_SMPTE_170M(float linear) {\n    return linear < 0.018 ? 4.5 * linear : 1.099 * pow(linear, 0.45) - 0.099;\n}\nfloat oetf_inverse_sRGB(float rgb) {\n    return rgb <= 0.04045 ? rgb / 12.92 : pow((rgb + 0.055) / 1.055, 2.4);\n}\nfloat oetf_sRGB(float linear) {\n    return linear <= 0.0031308 ? 12.92 * linear : 1.055 * pow(linear, 1.0 / 2.4) - 0.055;\n}\nvoid main() {\n    vec4 color = texture(sTexture, vTexCoord);\n    if (uDisplayP3ToSrgb > 0.5) {\n        color.r = oetf_inverse_sRGB(color.r);\n        color.g = oetf_inverse_sRGB(color.g);\n        color.b = oetf_inverse_sRGB(color.b);\n        vec3 xyz = CSC_DISPLAY_P3_TO_XYZ * color.rgb;\n        vec3 rgb = CSC_XYZ_TO_SRGB * xyz;\n        color.r = oetf_sRGB(rgb.r);\n        color.g = oetf_sRGB(rgb.g);\n        color.b = oetf_sRGB(rgb.b);\n    }\n    outColor = color*uAlpha; \n    if (uMixAlpha >= 0.0) {\n        outColor.a = uMixAlpha;\n    }\n}";
    }

    @Override // com.android.camera.effect.renders.r
    public final void initShader() {
        int iK = Bg.l.k(getVertexShaderString(), "#version 310 es\n#extension GL_OES_EGL_image_external_essl3 : enable\nprecision mediump float;\nuniform float uDisplayP3ToSrgb;\nuniform float uAlpha;\nuniform float uMixAlpha;\nuniform samplerExternalOES sTexture;\nin vec2 vTexCoord; \nout vec4 outColor; \nconst mat3 CSC_XYZ_TO_SRGB = mat3(\n     3.240969941904521, -0.9692436362808798,  0.05563007969699361,\n    -1.537383177570093,  1.87596750150772,   -0.2039769588889765,\n    -0.4986107602930033, 0.04155505740717561, 1.056971514242878\n);\nconst mat3 CSC_DISPLAY_P3_TO_XYZ = mat3(\n    0.4865709486482162, 0.2289745640697488, 0.0,\n    0.2656676931690929, 0.6917385218365062, 0.04511338185890257,\n    0.1982172852343625, 0.079286914093745,  1.04394436890097500\n);\nconst mat3 CSC_XYZ_TO_BT2020 = mat3(\n     1.716651187971267, -0.666684351832489,   0.01763985744531091,\n    -0.3556707837763924, 1.616481236634939,  -0.04277061325780865,\n    -0.2533662813736598, 0.01576854581391113, 0.942103121235474\n);\nfloat oetf_inverse_SMPTE_170M(float rgb) {\n    return rgb < 0.081 ? rgb / 4.5 : pow((rgb + 0.099) / 1.099, 1.0 / 0.45);\n}\nfloat oetf_SMPTE_170M(float linear) {\n    return linear < 0.018 ? 4.5 * linear : 1.099 * pow(linear, 0.45) - 0.099;\n}\nfloat oetf_inverse_sRGB(float rgb) {\n    return rgb <= 0.04045 ? rgb / 12.92 : pow((rgb + 0.055) / 1.055, 2.4);\n}\nfloat oetf_sRGB(float linear) {\n    return linear <= 0.0031308 ? 12.92 * linear : 1.055 * pow(linear, 1.0 / 2.4) - 0.055;\n}\nvoid main() {\n    vec4 color = texture(sTexture, vTexCoord);\n    if (uDisplayP3ToSrgb > 0.5) {\n        color.r = oetf_inverse_sRGB(color.r);\n        color.g = oetf_inverse_sRGB(color.g);\n        color.b = oetf_inverse_sRGB(color.b);\n        vec3 xyz = CSC_DISPLAY_P3_TO_XYZ * color.rgb;\n        vec3 rgb = CSC_XYZ_TO_SRGB * xyz;\n        color.r = oetf_sRGB(rgb.r);\n        color.g = oetf_sRGB(rgb.g);\n        color.b = oetf_sRGB(rgb.b);\n    }\n    outColor = color*uAlpha; \n    if (uMixAlpha >= 0.0) {\n        outColor.a = uMixAlpha;\n    }\n}");
        this.mProgram = iK;
        if (iK == 0) {
            throw new IllegalArgumentException(K2.j.h(s.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iK);
        this.mUniformMVPMatrixH = GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix");
        this.mUniformSTMatrixH = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
        this.mUniformTextureH = GLES20.glGetUniformLocation(this.mProgram, "sTexture");
        this.mUniformAlphaH = GLES20.glGetUniformLocation(this.mProgram, "uAlpha");
        this.f13026a = GLES20.glGetUniformLocation(this.mProgram, "uDisplayP3ToSrgb");
        this.mUniformBlendAlphaH = GLES20.glGetUniformLocation(this.mProgram, "uMixAlpha");
        this.mAttributePositionH = GLES20.glGetAttribLocation(this.mProgram, "aPosition");
        this.mAttributeTexCoorH = GLES20.glGetAttribLocation(this.mProgram, "aTexCoord");
    }

    @Override // com.android.camera.effect.renders.r
    public final void initSupportAttriList() {
        this.mAttriSupportedList.add(8);
    }

    @Override // com.android.camera.effect.renders.r
    public final void initVertexData() {
        FloatBuffer floatBufferAsFloatBuffer = r.allocateByteBuffer(32).asFloatBuffer();
        this.mVertexBuffer = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(b);
        this.mVertexBuffer.position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = r.allocateByteBuffer(32).asFloatBuffer();
        this.mTexCoorBuffer = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(f13025c);
        this.mTexCoorBuffer.position(0);
    }
}
