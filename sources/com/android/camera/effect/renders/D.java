package com.android.camera.effect.renders;

import A.C0589l2;
import P5.C0996g;
import P5.C0998h;
import Se.b;
import android.opengl.GLES20;
import androidx.work.Data;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import com.xiaomi.renderengine.log.LogRE;
import f6.C2336a;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.Locale;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
@JacocoIgnore(ignore = false, key = "supportXiaomiAmbilight", type = 0)
public final class D extends r {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float[] f12961f = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float[] f12962g = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12963a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12964c;
    public int[] d;
    public int e;

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public final void destroy() {
        int[] iArr = this.d;
        if (iArr != null && iArr.length == 3) {
            MIGL.glDeleteTextures(iArr, "Yuv444ToRgbRender");
            this.d = null;
        }
        super.destroy();
    }

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public final boolean draw(Q0.b bVar) {
        Q0.a aVar;
        Se.b bVar2;
        int[] iArr;
        int i10;
        ByteBuffer byteBuffer;
        int i11;
        int i12;
        if (!isAttriSupported(bVar.f7951a)) {
            Log.w("Yuv444ToRgbRender", "unsupported target " + bVar.f7951a, new Object[0]);
            return false;
        }
        if (!(bVar instanceof Q0.a) || (bVar2 = (aVar = (Q0.a) bVar).e) == null) {
            return true;
        }
        b.a aVar2 = bVar2.f8417c;
        ByteBuffer byteBuffer2 = aVar2.f8418a;
        ByteBuffer byteBuffer3 = aVar2.b;
        ByteBuffer byteBuffer4 = aVar2.f8419c;
        int i13 = bVar2.b;
        int[] iArr2 = this.d;
        int i14 = bVar2.f8416a;
        if (byteBuffer2 == null || byteBuffer3 == null || byteBuffer4 == null) {
            LogRE.e("ShaderUtil", "invalid channel ".concat(byteBuffer2 == null ? "Y" : "UV"));
            return true;
        }
        if (iArr2 == null || iArr2.length < 3) {
            StringBuilder sb2 = new StringBuilder("invalid output texture size ");
            sb2.append(iArr2 != null ? iArr2.length : 0);
            LogRE.e("ShaderUtil", sb2.toString());
            return true;
        }
        if (iArr2[0] == -1) {
            iArr2[0] = MIGL.glGenTextures("ShaderUtilloadYuv444ToTextures0");
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, iArr2[0]);
            byteBuffer = byteBuffer3;
            i11 = 3553;
            iArr = iArr2;
            i10 = i13;
            GLES20.glTexImage2D(3553, 0, 6409, i14, i13, 0, 6409, 5121, byteBuffer2);
        } else {
            iArr = iArr2;
            i10 = i13;
            byteBuffer = byteBuffer3;
            i11 = 3553;
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, iArr[0]);
            GLES20.glTexImage2D(3553, 0, 6409, i14, i10, 0, 6409, 5121, byteBuffer2);
        }
        GLES20.glTexParameterf(i11, Data.MAX_DATA_BYTES, 9729.0f);
        GLES20.glTexParameterf(i11, 10241, 9729.0f);
        GLES20.glTexParameterf(i11, 10242, 33071.0f);
        GLES20.glTexParameterf(i11, 10243, 33071.0f);
        if (iArr[1] == -1) {
            iArr[1] = MIGL.glGenTextures("ShaderUtilloadYuv444ToTextures1");
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(i11, iArr[1]);
            i12 = i11;
            GLES20.glTexImage2D(3553, 0, 6409, i14, i10, 0, 6409, 5121, byteBuffer);
        } else {
            i12 = i11;
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(i12, iArr[1]);
            GLES20.glTexImage2D(3553, 0, 6409, i14, i10, 0, 6409, 5121, byteBuffer);
        }
        GLES20.glTexParameterf(i12, Data.MAX_DATA_BYTES, 9729.0f);
        GLES20.glTexParameterf(i12, 10241, 9729.0f);
        GLES20.glTexParameterf(i12, 10242, 33071.0f);
        GLES20.glTexParameterf(i12, 10243, 33071.0f);
        if (iArr[2] == -1) {
            iArr[2] = MIGL.glGenTextures("ShaderUtilloadYuv444ToTextures2");
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(i12, iArr[2]);
            GLES20.glTexImage2D(3553, 0, 6409, i14, i10, 0, 6409, 5121, byteBuffer4);
        } else {
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(i12, iArr[2]);
            GLES20.glTexImage2D(3553, 0, 6409, i14, i10, 0, 6409, 5121, byteBuffer4);
        }
        GLES20.glTexParameterf(i12, Data.MAX_DATA_BYTES, 9729.0f);
        GLES20.glTexParameterf(i12, 10241, 9729.0f);
        GLES20.glTexParameterf(i12, 10242, 33071.0f);
        GLES20.glTexParameterf(i12, 10243, 33071.0f);
        int[] iArr3 = this.d;
        float f10 = aVar.f7949c;
        float f11 = aVar.d;
        float width = aVar.f7950f.getWidth();
        float height = aVar.f7950f.getHeight();
        float[] fArr = aVar.b;
        GLES20.glUseProgram(this.mProgram);
        updateViewport();
        setBlendEnabled(false);
        ((C2336a) this.mGLCanvas).f21996c.d();
        ((C2336a) this.mGLCanvas).f21996c.g(f10, f11);
        ((C2336a) this.mGLCanvas).f21996c.f(width, height);
        if (iArr3[0] != -1) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(i12, iArr3[0]);
            GLES20.glUniform1i(this.f12963a, 0);
        }
        if (iArr3[1] != -1) {
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(i12, iArr3[1]);
            GLES20.glUniform1i(this.b, 1);
        }
        if (iArr3[2] != -1) {
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(i12, iArr3[2]);
            GLES20.glUniform1i(this.f12964c, 2);
        }
        GLES20.glVertexAttribPointer(this.mAttributePositionH, 2, 5126, false, 8, (Buffer) this.mVertexBuffer);
        GLES20.glVertexAttribPointer(this.mAttributeTexCoorH, 2, 5126, false, 8, (Buffer) this.mTexCoorBuffer);
        GLES20.glEnableVertexAttribArray(this.mAttributePositionH);
        GLES20.glEnableVertexAttribArray(this.mAttributeTexCoorH);
        GLES20.glUniformMatrix4fv(this.mUniformMVPMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.a(), 0);
        if (fArr == null) {
            GLES20.glUniformMatrix4fv(this.mUniformSTMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.e, 0);
        } else {
            GLES20.glUniformMatrix4fv(this.mUniformSTMatrixH, 1, false, fArr, 0);
        }
        C0996g c0996gP = F3.f.T().P();
        int iM0 = c0996gP != null ? C0998h.m0(c0996gP) : -1;
        if (C3594c.f29863i || 2 == iM0) {
            GLES20.glUniform1f(this.e, 1.0f);
        } else {
            GLES20.glUniform1f(this.e, 0.0f);
        }
        GLES20.glDrawArrays(5, 0, 4);
        ((C2336a) this.mGLCanvas).f21996c.c();
        return true;
    }

    @Override // com.android.camera.effect.renders.r
    public final String getFragShaderString() {
        return "#version 310 es\nprecision highp float; \nin vec2 vTexCoord; \nout vec4 outColor; \nuniform sampler2D uYTexture; \nuniform sampler2D uUTexture; \nuniform sampler2D uVTexture; \nuniform float uMtkPlatform; \nvoid main (void){ \nvec4 c = vec4((texture(uYTexture, vTexCoord).r - 16./255.) * 1.164);\nvec4 U = vec4(texture(uUTexture, vTexCoord).r - 128./255.);\nvec4 V = vec4(texture(uVTexture, vTexCoord).r - 128./255.);\nc += V * vec4(1.596, -0.813, 0, 0);\nc += U * vec4(0, -0.392, 2.017, 0);\nc.a = 1.0;\noutColor = c;\n}\n";
    }

    @Override // com.android.camera.effect.renders.r
    public final void initShader() {
        int iK = Bg.l.k(getVertexShaderString(), "#version 310 es\nprecision highp float; \nin vec2 vTexCoord; \nout vec4 outColor; \nuniform sampler2D uYTexture; \nuniform sampler2D uUTexture; \nuniform sampler2D uVTexture; \nuniform float uMtkPlatform; \nvoid main (void){ \nvec4 c = vec4((texture(uYTexture, vTexCoord).r - 16./255.) * 1.164);\nvec4 U = vec4(texture(uUTexture, vTexCoord).r - 128./255.);\nvec4 V = vec4(texture(uVTexture, vTexCoord).r - 128./255.);\nc += V * vec4(1.596, -0.813, 0, 0);\nc += U * vec4(0, -0.392, 2.017, 0);\nc.a = 1.0;\noutColor = c;\n}\n");
        this.mProgram = iK;
        if (iK == 0) {
            throw new IllegalArgumentException(K2.j.h(D.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iK);
        this.mUniformMVPMatrixH = GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix");
        this.mUniformSTMatrixH = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
        this.mAttributePositionH = GLES20.glGetAttribLocation(this.mProgram, "aPosition");
        this.mAttributeTexCoorH = GLES20.glGetAttribLocation(this.mProgram, "aTexCoord");
        this.f12963a = GLES20.glGetUniformLocation(this.mProgram, "uYTexture");
        this.b = GLES20.glGetUniformLocation(this.mProgram, "uUTexture");
        this.f12964c = GLES20.glGetUniformLocation(this.mProgram, "uVTexture");
        this.e = GLES20.glGetUniformLocation(this.mProgram, "uMtkPlatform");
        int[] iArrGlGenTextures = MIGL.glGenTextures(3, "Yuv444ToRgbRender");
        this.d = iArrGlGenTextures;
        Locale locale = Locale.ENGLISH;
        int i10 = iArrGlGenTextures[0];
        int i11 = this.d[1];
        int i12 = this.d[2];
        StringBuilder sbB = C0589l2.b(i10, i11, "genTexture: ", " ", " ");
        sbB.append(i12);
        Log.d("Yuv444ToRgbRender", sbB.toString(), new Object[0]);
    }

    @Override // com.android.camera.effect.renders.r
    public final void initSupportAttriList() {
        this.mAttriSupportedList.add(11);
    }

    @Override // com.android.camera.effect.renders.r
    public final void initVertexData() {
        FloatBuffer floatBufferAsFloatBuffer = r.allocateByteBuffer(32).asFloatBuffer();
        this.mVertexBuffer = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(f12961f);
        this.mVertexBuffer.position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = r.allocateByteBuffer(32).asFloatBuffer();
        this.mTexCoorBuffer = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(f12962g);
        this.mTexCoorBuffer.position(0);
    }
}
