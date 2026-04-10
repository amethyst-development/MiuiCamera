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
public class BlackHighLightProgram extends BaseProgram {
    private static final String TAG = "BlackHighLightProgram";

    public void highLightPass(b bVar, boolean z4, InterfaceC2342g interfaceC2342g, float f10, int i10, float f11) {
        int iD = z4 ? ((c) bVar).f7952c.d() : ((g) bVar).b.width();
        int iA = z4 ? ((c) bVar).f7952c.a() : ((g) bVar).b.height();
        bindFrameBuffer(iD, iA, 0);
        super.drawTexture(bVar, z4, interfaceC2342g, iD, iA);
        initShaderValue(interfaceC2342g, z4 ? ((c) bVar).f7952c.b() : ((g) bVar).f7961c, f10, i10, f11);
        MIGL.glBindFramebuffer(0);
    }

    @Override // com.android.camera2.compat.theme.custom.cv.filter.softfilter.program.BaseProgram
    public void initShader() throws Throwable {
        int iA = ShaderManager.a(25);
        this.mProgram = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(getClass() + "BlackHighLightProgram: mProgram = 0");
        }
        GLES20.glUseProgram(iA);
        this.mUniformMVPMatrix = GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix");
        this.mUniformSTMatrix = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
        this.mUniformTexture = GLES20.glGetUniformLocation(this.mProgram, "sTexture");
        this.mAttributePosition = GLES20.glGetAttribLocation(this.mProgram, "aPosition");
        this.mAttributeTexCoor = GLES20.glGetAttribLocation(this.mProgram, "aTexCoord");
        this.mUniformAvg = GLES20.glGetUniformLocation(this.mProgram, "avg");
        this.mUniformLumThresh = GLES20.glGetUniformLocation(this.mProgram, "lumThresh");
        this.mUniformExcludeMaxLumArea = GLES20.glGetUniformLocation(this.mProgram, "excludeMaxLumArea");
    }

    public void initShaderValue(InterfaceC2342g interfaceC2342g, int i10, float f10, int i11, float f11) {
        GLES20.glEnableVertexAttribArray(this.mAttributePosition);
        GLES20.glEnableVertexAttribArray(this.mAttributeTexCoor);
        GLES20.glVertexAttribPointer(this.mAttributePosition, 2, 5126, false, 8, (Buffer) this.mVertexBuffer);
        GLES20.glVertexAttribPointer(this.mAttributeTexCoor, 2, 5126, false, 8, (Buffer) this.mTexCoorBuffer);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i10);
        GLES20.glUniform1i(this.mUniformTexture, 0);
        GLES20.glUniformMatrix4fv(this.mUniformMVPMatrix, 1, false, ((C2336a) interfaceC2342g).f21996c.a(), 0);
        GLES20.glUniformMatrix4fv(this.mUniformSTMatrix, 1, false, ((C2336a) interfaceC2342g).f21996c.e, 0);
        GLES20.glUniform1f(this.mUniformAvg, f10);
        GLES20.glUniform1f(this.mUniformLumThresh, f11);
        GLES20.glUniform1i(this.mUniformExcludeMaxLumArea, i11);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.mAttributePosition);
        GLES20.glDisableVertexAttribArray(this.mAttributeTexCoor);
    }

    public void release() {
        MIGL.glDeleteProgram(this.mProgram, TAG);
    }
}
