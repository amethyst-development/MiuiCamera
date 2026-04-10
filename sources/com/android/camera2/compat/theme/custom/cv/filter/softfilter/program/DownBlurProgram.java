package com.android.camera2.compat.theme.custom.cv.filter.softfilter.program;

import Q0.b;
import Q0.c;
import Q0.g;
import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import f6.C2336a;
import f6.InterfaceC2342g;
import java.nio.Buffer;

/* JADX INFO: loaded from: classes2.dex */
public class DownBlurProgram extends BaseProgram {
    private static final String TAG = "DownBlurProgram";

    public void downBlurPass(b bVar, boolean z4, InterfaceC2342g interfaceC2342g) {
        int iD = z4 ? ((c) bVar).f7952c.d() : ((g) bVar).b.width();
        int iA = z4 ? ((c) bVar).f7952c.a() : ((g) bVar).b.height();
        pass(bVar, z4, interfaceC2342g, 0.5f, iD / 2, iA / 2, 1, this.mTextureIds[0]);
        pass(bVar, z4, interfaceC2342g, 0.25f, iD / 4, iA / 4, 2, this.mTextureIds[1]);
        pass(bVar, z4, interfaceC2342g, 0.125f, iD / 8, iA / 8, 3, this.mTextureIds[2]);
        pass(bVar, z4, interfaceC2342g, 0.0625f, iD / 16, iA / 16, 4, this.mTextureIds[3]);
        pass(bVar, z4, interfaceC2342g, 0.03125f, iD / 32, iA / 32, 5, this.mTextureIds[4]);
    }

    @Override // com.android.camera2.compat.theme.custom.cv.filter.softfilter.program.BaseProgram
    public void initShader() throws Throwable {
        int iA = ShaderManager.a(26);
        this.mProgram = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(getClass() + "DownBlurProgram: mProgram = 0");
        }
        GLES20.glUseProgram(iA);
        this.mUniformMVPMatrix = GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix");
        this.mUniformSTMatrix = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
        this.mUniformTexture = GLES20.glGetUniformLocation(this.mProgram, "sTexture");
        this.mAttributePosition = GLES20.glGetAttribLocation(this.mProgram, "aPosition");
        this.mAttributeTexCoor = GLES20.glGetAttribLocation(this.mProgram, "aTexCoord");
        this.mUniformWidth = GLES20.glGetUniformLocation(this.mProgram, "width");
        this.mUniformHeight = GLES20.glGetUniformLocation(this.mProgram, "height");
        this.mUniformRadius = GLES20.glGetUniformLocation(this.mProgram, "radius");
        this.mUniformScale = GLES20.glGetUniformLocation(this.mProgram, "scale");
    }

    public void initShaderValue(InterfaceC2342g interfaceC2342g, float f10, int i10, int i11, int i12) {
        GLES20.glEnableVertexAttribArray(this.mAttributePosition);
        GLES20.glEnableVertexAttribArray(this.mAttributeTexCoor);
        GLES20.glVertexAttribPointer(this.mAttributePosition, 2, 5126, false, 8, (Buffer) this.mVertexBuffer);
        GLES20.glVertexAttribPointer(this.mAttributeTexCoor, 2, 5126, false, 8, (Buffer) this.mTexCoorBuffer);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i12);
        GLES20.glUniform1i(this.mUniformTexture, 0);
        GLES20.glUniformMatrix4fv(this.mUniformMVPMatrix, 1, false, ((C2336a) interfaceC2342g).f21996c.a(), 0);
        GLES20.glUniformMatrix4fv(this.mUniformSTMatrix, 1, false, ((C2336a) interfaceC2342g).f21996c.e, 0);
        GLES20.glUniform1f(this.mUniformScale, f10);
        GLES20.glUniform1f(this.mUniformWidth, i10);
        GLES20.glUniform1f(this.mUniformHeight, i11);
        GLES20.glUniform1f(this.mUniformRadius, 4.0f);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.mAttributePosition);
        GLES20.glDisableVertexAttribArray(this.mAttributeTexCoor);
    }

    public void pass(b bVar, boolean z4, InterfaceC2342g interfaceC2342g, float f10, int i10, int i11, int i12, int i13) {
        int iD = z4 ? ((c) bVar).f7952c.d() : ((g) bVar).b.width();
        int iA = z4 ? ((c) bVar).f7952c.a() : ((g) bVar).b.height();
        bindFrameBuffer(i10, i11, i12);
        super.drawTexture(bVar, z4, interfaceC2342g, i10, i11);
        initShaderValue(interfaceC2342g, f10, iD, iA, i13);
        MIGL.glBindFramebuffer(0);
    }

    public void release() {
        MIGL.glDeleteProgram(this.mProgram, TAG);
    }
}
