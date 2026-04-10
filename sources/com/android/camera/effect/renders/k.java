package com.android.camera.effect.renders;

import android.graphics.Rect;
import android.opengl.GLES20;
import com.android.camera.log.Log;
import f6.AbstractC2337b;
import f6.C2336a;
import f6.InterfaceC2342g;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends r {
    private static final String TAG = "PixelEffectRender";
    private static final float[] VERTICES = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    private static final float[] TEXTURES = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public k(InterfaceC2342g interfaceC2342g) {
        super(interfaceC2342g);
    }

    public void bindExtraTexture() {
    }

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public boolean draw(Q0.b bVar) {
        if (!isAttriSupported(bVar.f7951a)) {
            return false;
        }
        int i10 = bVar.f7951a;
        if (i10 == 5) {
            Q0.c cVar = (Q0.c) bVar;
            drawTexture(cVar.f7952c, cVar.b, cVar.d);
            return true;
        }
        if (i10 != 6) {
            return true;
        }
        Q0.g gVar = (Q0.g) bVar;
        drawTexture(gVar.f7961c, gVar.b, gVar.d);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void drawTexture(AbstractC2337b abstractC2337b, Rect rect, boolean z4) {
        GLES20.glUseProgram(this.mProgram);
        if (!abstractC2337b.f(this.mGLCanvas)) {
            Log.e(TAG, "drawTexture: fail bind texture " + abstractC2337b.b(), new Object[0]);
        } else if (bindTexture(abstractC2337b, 33984)) {
            bindExtraTexture();
            updateViewport();
            setBlendEnabled(false);
            ((C2336a) this.mGLCanvas).f21996c.d();
            ((C2336a) this.mGLCanvas).f21996c.g(rect.left, rect.top);
            ((C2336a) this.mGLCanvas).f21996c.f(rect.width(), rect.height());
            initShaderValue(z4);
            GLES20.glDrawArrays(5, 0, 4);
            ((C2336a) this.mGLCanvas).f21996c.c();
        }
    }

    @Override // com.android.camera.effect.renders.r
    public void initShader() {
        int iK = Bg.l.k(getVertexShaderString(), getFragShaderString());
        this.mProgram = iK;
        if (iK == 0) {
            throw new IllegalArgumentException(getClass() + ": mProgram = 0");
        }
        GLES20.glUseProgram(iK);
        this.mUniformMVPMatrixH = GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix");
        this.mUniformSTMatrixH = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
        this.mUniformTextureH = GLES20.glGetUniformLocation(this.mProgram, "sTexture");
        this.mAttributePositionH = GLES20.glGetAttribLocation(this.mProgram, "aPosition");
        this.mAttributeTexCoorH = GLES20.glGetAttribLocation(this.mProgram, "aTexCoord");
        this.mUniformAlphaH = GLES20.glGetUniformLocation(this.mProgram, "uAlpha");
    }

    public void initShaderValue(boolean z4) {
        GLES20.glVertexAttribPointer(this.mAttributePositionH, 2, 5126, false, 8, (Buffer) this.mVertexBuffer);
        GLES20.glVertexAttribPointer(this.mAttributeTexCoorH, 2, 5126, false, 8, (Buffer) this.mTexCoorBuffer);
        GLES20.glEnableVertexAttribArray(this.mAttributePositionH);
        GLES20.glEnableVertexAttribArray(this.mAttributeTexCoorH);
        GLES20.glUniformMatrix4fv(this.mUniformMVPMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.a(), 0);
        GLES20.glUniformMatrix4fv(this.mUniformSTMatrixH, 1, false, ((C2336a) this.mGLCanvas).f21996c.e, 0);
        GLES20.glUniform1i(this.mUniformTextureH, 0);
        GLES20.glUniform1f(this.mUniformAlphaH, z4 ? 1.0f : ((C2336a) this.mGLCanvas).f21996c.f6492g);
    }

    @Override // com.android.camera.effect.renders.r
    public void initSupportAttriList() {
        this.mAttriSupportedList.add(5);
        this.mAttriSupportedList.add(6);
    }

    @Override // com.android.camera.effect.renders.r
    public void initVertexData() {
        float[] fArr = VERTICES;
        FloatBuffer floatBufferAsFloatBuffer = r.allocateByteBuffer((fArr.length * 32) / 8).asFloatBuffer();
        this.mVertexBuffer = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(fArr);
        this.mVertexBuffer.position(0);
        float[] fArr2 = TEXTURES;
        FloatBuffer floatBufferAsFloatBuffer2 = r.allocateByteBuffer((fArr2.length * 32) / 8).asFloatBuffer();
        this.mTexCoorBuffer = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(fArr2);
        this.mTexCoorBuffer.position(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public k(InterfaceC2342g interfaceC2342g, int i10) {
        super(interfaceC2342g, i10);
    }

    public void drawTexture(int i10, Rect rect, boolean z4) {
        GLES20.glUseProgram(this.mProgram);
        bindTexture(i10, 33984);
        bindExtraTexture();
        updateViewport();
        setBlendEnabled(false);
        ((C2336a) this.mGLCanvas).f21996c.d();
        ((C2336a) this.mGLCanvas).f21996c.g(rect.left, rect.top);
        ((C2336a) this.mGLCanvas).f21996c.f(rect.width(), rect.height());
        initShaderValue(z4);
        GLES20.glDrawArrays(5, 0, 4);
        ((C2336a) this.mGLCanvas).f21996c.c();
    }
}
