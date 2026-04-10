package com.android.camera.effect.renders;

import Xb.C1113c;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import f6.AbstractC2337b;
import f6.C2336a;
import f6.C2343h;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import p9.C3148b;

/* JADX INFO: renamed from: com.android.camera.effect.renders.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1473b extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float[] f12981c = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f};
    public static final float[] d = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12982a;
    public int b;

    public final void a() {
        GLES20.glVertexAttribPointer(this.mAttributePositionH, 2, 5126, false, 8, (Buffer) this.mVertexBuffer);
        GLES20.glVertexAttribPointer(this.mAttributeTexCoorH, 2, 5126, false, 8, (Buffer) this.mTexCoorBuffer);
        GLES20.glEnableVertexAttribArray(this.mAttributePositionH);
        GLES20.glEnableVertexAttribArray(this.mAttributeTexCoorH);
    }

    public final void b(int i10, boolean z4) {
        float fAlpha = Color.alpha(i10) * 0.003921569f;
        setBlendEnabled(this.mBlendEnabled && (fAlpha < 0.95f || ((C2336a) this.mGLCanvas).f21996c.f6492g < 0.95f), z4);
        GLES20.glUniform4f(this.b, Color.red(i10) * 0.003921569f, Color.green(i10) * 0.003921569f, Color.blue(i10) * 0.003921569f, fAlpha);
    }

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public final boolean draw(Q0.b bVar) {
        boolean zIsPremultiplied;
        if (!isAttriSupported(bVar.f7951a)) {
            return false;
        }
        int i10 = bVar.f7951a;
        if (i10 == 0) {
            GLES20.glUseProgram(this.mProgram);
            a();
            updateViewport();
            throw null;
        }
        if (i10 == 1) {
            Q0.l lVar = (Q0.l) bVar;
            float f10 = lVar.b;
            float f11 = lVar.f7966c;
            float f12 = lVar.d;
            float f13 = lVar.e;
            C2343h c2343h = lVar.f7967f;
            GLES20.glUseProgram(this.mProgram);
            a();
            updateViewport();
            b(c2343h.b, false);
            GLES20.glLineWidth(c2343h.f22023a);
            ((C2336a) this.mGLCanvas).f21996c.d();
            ((C2336a) this.mGLCanvas).f21996c.g(f10, f11);
            ((C2336a) this.mGLCanvas).f21996c.f(f12, f13);
            GLES20.glUniformMatrix4fv(this.mUniformMVPMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.a(), 0);
            GLES20.glUniformMatrix4fv(this.mUniformSTMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.e, 0);
            GLES20.glUniform1f(this.mUniformAlphaH, ((C2336a) this.mGLCanvas).f21996c.f6492g);
            GLES20.glUniform1f(this.mUniformPointSize, c2343h.f22023a);
            GLES20.glUniform1f(this.mUniformBlendAlphaH, ((C2336a) this.mGLCanvas).f21996c.f6493h);
            GLES20.glUniform4f(this.f12982a, 0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glDrawArrays(2, 6, 4);
            GLES20.glDrawArrays(0, 6, 4);
            ((C2336a) this.mGLCanvas).f21996c.c();
        } else if (i10 == 2) {
            GLES20.glUseProgram(this.mProgram);
            if (bindTexture((AbstractC2337b) null, 33984)) {
                setBlendEnabled(this.mBlendEnabled && ((C2336a) this.mGLCanvas).f21996c.f6492g < 0.95f);
                GLES20.glBindBuffer(34962, 0);
                GLES20.glVertexAttribPointer(this.mAttributePositionH, 2, 5126, false, 0, 0);
                GLES20.glEnableVertexAttribArray(this.mAttributePositionH);
                GLES20.glBindBuffer(34962, 0);
                GLES20.glVertexAttribPointer(this.mAttributeTexCoorH, 2, 5126, false, 0, 0);
                GLES20.glEnableVertexAttribArray(this.mAttributeTexCoorH);
                ((C2336a) this.mGLCanvas).f21996c.d();
                ((C2336a) this.mGLCanvas).f21996c.g(0.0f, 0.0f);
                GLES20.glUniformMatrix4fv(this.mUniformMVPMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.a(), 0);
                GLES20.glUniformMatrix4fv(this.mUniformSTMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.e, 0);
                GLES20.glUniform1f(this.mUniformAlphaH, ((C2336a) this.mGLCanvas).f21996c.f6492g);
                GLES20.glUniform1f(this.mUniformBlendAlphaH, ((C2336a) this.mGLCanvas).f21996c.f6493h);
                GLES20.glUniform4f(this.f12982a, 1.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glUniform1i(this.mUniformTextureH, 0);
                GLES20.glBindBuffer(34963, 0);
                GLES20.glDrawElements(5, 0, 5121, 0);
                GLES20.glBindBuffer(34963, 0);
                GLES20.glBindBuffer(34962, 0);
                ((C2336a) this.mGLCanvas).f21996c.c();
            }
        } else if (i10 == 3) {
            GLES20.glUseProgram(this.mProgram);
            if (bindTexture((AbstractC2337b) null, 33984)) {
                a();
                b(0, false);
                updateViewport();
                if (this.mBlendEnabled) {
                    throw null;
                }
                setBlendEnabled(false);
                ((C2336a) this.mGLCanvas).f21996c.d();
                ((C2336a) this.mGLCanvas).f21996c.g(0.0f, 0.0f);
                ((C2336a) this.mGLCanvas).f21996c.f(0.0f, 0.0f);
                GLES20.glUniformMatrix4fv(this.mUniformMVPMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.a(), 0);
                GLES20.glUniformMatrix4fv(this.mUniformSTMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.e, 0);
                GLES20.glUniform1f(this.mUniformAlphaH, ((C2336a) this.mGLCanvas).f21996c.f6492g);
                GLES20.glUniform4f(this.f12982a, 1.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glUniform1i(this.mUniformTextureH, 0);
                GLES20.glUniform1f(this.mUniformBlendAlphaH, ((C2336a) this.mGLCanvas).f21996c.f6493h);
                GLES20.glDrawArrays(5, 0, 4);
                ((C2336a) this.mGLCanvas).f21996c.c();
            }
        } else if (i10 == 4) {
            Q0.f fVar = (Q0.f) bVar;
            Rect rect = fVar.b;
            GLES20.glUseProgram(this.mProgram);
            a();
            updateViewport();
            b(fVar.f7960c, false);
            ((C2336a) this.mGLCanvas).f21996c.d();
            ((C2336a) this.mGLCanvas).f21996c.g(rect.left, rect.top);
            ((C2336a) this.mGLCanvas).f21996c.f(rect.width(), rect.height());
            GLES20.glUniformMatrix4fv(this.mUniformMVPMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.a(), 0);
            GLES20.glUniformMatrix4fv(this.mUniformSTMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.e, 0);
            GLES20.glUniform1f(this.mUniformAlphaH, ((C2336a) this.mGLCanvas).f21996c.f6492g);
            GLES20.glUniform1f(this.mUniformBlendAlphaH, ((C2336a) this.mGLCanvas).f21996c.f6493h);
            GLES20.glUniform4f(this.f12982a, 0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glDrawArrays(5, 0, 4);
            ((C2336a) this.mGLCanvas).f21996c.c();
        } else if (i10 == 5) {
            Q0.c cVar = (Q0.c) bVar;
            AbstractC2337b abstractC2337b = cVar.f7952c;
            Rect rect2 = cVar.b;
            ((C2336a) this.mGLCanvas).f21996c.d();
            RectF rectF = new RectF(rect2);
            float[] fArr = cVar.e;
            if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                GLES20.glUseProgram(this.mProgram);
                MIGL.checkGlError("glUseProgram");
                if (bindTexture(abstractC2337b, 33984)) {
                    MIGL.checkGlError("bindTexture");
                    GLES20.glUniform4f(this.f12982a, 1.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glUniform1i(this.mUniformTextureH, 0);
                    a();
                    updateViewport();
                    P0.g gVar = ((C2336a) this.mGLCanvas).f21996c;
                    float f14 = gVar.f6492g;
                    float f15 = gVar.f6493h;
                    if (abstractC2337b instanceof f6.n) {
                        f6.n nVar = (f6.n) abstractC2337b;
                        Bitmap bitmap = nVar.f22037j;
                        zIsPremultiplied = bitmap != null ? bitmap.isPremultiplied() : nVar.f22036i;
                    } else {
                        zIsPremultiplied = false;
                    }
                    setBlendEnabled(this.mBlendEnabled && (!abstractC2337b.isOpaque() || f14 < 0.95f || f15 >= 0.0f), zIsPremultiplied);
                    ((C2336a) this.mGLCanvas).f21996c.g(rectF.left, rectF.top);
                    ((C2336a) this.mGLCanvas).f21996c.f(rectF.width(), rectF.height());
                    GLES20.glUniformMatrix4fv(this.mUniformMVPMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.a(), 0);
                    if (fArr == null) {
                        GLES20.glUniformMatrix4fv(this.mUniformSTMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.e, 0);
                    } else {
                        GLES20.glUniformMatrix4fv(this.mUniformSTMatrixH, 1, false, fArr, 0);
                    }
                    GLES20.glUniform1f(this.mUniformAlphaH, f14);
                    GLES20.glUniform1f(this.mUniformBlendAlphaH, f15);
                    GLES20.glDrawArrays(5, 0, 4);
                }
            }
            ((C2336a) this.mGLCanvas).f21996c.c();
        } else {
            if (i10 == 7) {
                throw null;
            }
            if (i10 == 12) {
                Rect rect3 = ((Q0.o) bVar).b;
                GLES20.glUseProgram(this.mProgram);
                GLES20.glVertexAttribPointer(this.mAttributePositionH, 2, 5126, false, 8, (Buffer) null);
                GLES20.glEnableVertexAttribArray(this.mAttributePositionH);
                updateViewport();
                b(0, false);
                ((C2336a) this.mGLCanvas).f21996c.d();
                ((C2336a) this.mGLCanvas).f21996c.g(rect3.left, rect3.top);
                ((C2336a) this.mGLCanvas).f21996c.f(rect3.width(), rect3.height());
                GLES20.glUniformMatrix4fv(this.mUniformMVPMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.a(), 0);
                GLES20.glUniformMatrix4fv(this.mUniformSTMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.e, 0);
                GLES20.glUniform1f(this.mUniformAlphaH, ((C2336a) this.mGLCanvas).f21996c.f6492g);
                GLES20.glUniform1f(this.mUniformBlendAlphaH, ((C2336a) this.mGLCanvas).f21996c.f6493h);
                GLES20.glUniform4f(this.f12982a, 0.0f, 0.0f, 0.0f, 1.0f);
                throw null;
            }
        }
        return true;
    }

    @Override // com.android.camera.effect.renders.r
    public final String getFragShaderString() {
        return C1113c.k(C3148b.f27472a, "shading_script/frag_normal.txt");
    }

    @Override // com.android.camera.effect.renders.r
    public final void initShader() {
        int iK = Bg.l.k(getVertexShaderString(), getFragShaderString());
        this.mProgram = iK;
        if (iK == 0) {
            throw new IllegalArgumentException(K2.j.h(C1473b.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iK);
        this.mUniformMVPMatrixH = GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix");
        this.mUniformSTMatrixH = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
        this.mUniformTextureH = GLES20.glGetUniformLocation(this.mProgram, "sTexture");
        this.mUniformAlphaH = GLES20.glGetUniformLocation(this.mProgram, "uAlpha");
        this.mUniformPointSize = GLES20.glGetUniformLocation(this.mProgram, "u_PointSize");
        this.mUniformBlendAlphaH = GLES20.glGetUniformLocation(this.mProgram, "uMixAlpha");
        this.f12982a = GLES20.glGetUniformLocation(this.mProgram, "uBlendFactor");
        this.b = GLES20.glGetUniformLocation(this.mProgram, "uPaintColor");
        this.mAttributePositionH = GLES20.glGetAttribLocation(this.mProgram, "aPosition");
        this.mAttributeTexCoorH = GLES20.glGetAttribLocation(this.mProgram, "aTexCoord");
    }

    @Override // com.android.camera.effect.renders.r
    public final void initSupportAttriList() {
        this.mAttriSupportedList.add(0);
        this.mAttriSupportedList.add(1);
        this.mAttriSupportedList.add(2);
        this.mAttriSupportedList.add(3);
        this.mAttriSupportedList.add(4);
        this.mAttriSupportedList.add(12);
        this.mAttriSupportedList.add(5);
        this.mAttriSupportedList.add(7);
    }

    @Override // com.android.camera.effect.renders.r
    public final void initVertexData() {
        FloatBuffer floatBufferAsFloatBuffer = r.allocateByteBuffer(80).asFloatBuffer();
        this.mVertexBuffer = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(f12981c);
        this.mVertexBuffer.position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = r.allocateByteBuffer(80).asFloatBuffer();
        this.mTexCoorBuffer = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(d);
        this.mTexCoorBuffer.position(0);
    }
}
