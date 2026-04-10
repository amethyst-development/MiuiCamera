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
public class BlackFilterColorProgram extends BaseProgram {
    private static final String TAG = "BlackFilterColorProgram";

    public void filterPass(b bVar, boolean z4, InterfaceC2342g interfaceC2342g, int i10) {
        super.drawTexture(bVar, z4, interfaceC2342g, z4 ? ((c) bVar).f7952c.d() : ((g) bVar).b.width(), z4 ? ((c) bVar).f7952c.a() : ((g) bVar).b.height());
        initShaderValue(bVar, z4, interfaceC2342g, i10);
    }

    @Override // com.android.camera2.compat.theme.custom.cv.filter.softfilter.program.BaseProgram
    public void initShader() throws Throwable {
        int iA = ShaderManager.a(28);
        this.mProgram = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(getClass() + "BlackFilterColorProgram: mProgram = 0");
        }
        GLES20.glUseProgram(iA);
        this.mUniformMVPMatrix = GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix");
        this.mUniformSTMatrix = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
        this.mUniformTexture = GLES20.glGetUniformLocation(this.mProgram, "sTexture");
        this.mUniformOrgTexture = GLES20.glGetUniformLocation(this.mProgram, "sTexture2");
        this.mAttributePosition = GLES20.glGetAttribLocation(this.mProgram, "aPosition");
        this.mAttributeTexCoor = GLES20.glGetAttribLocation(this.mProgram, "aTexCoord");
        this.mUniformMixRatio = GLES20.glGetUniformLocation(this.mProgram, "mixRatio");
        this.mUniformBlurScale = GLES20.glGetUniformLocation(this.mProgram, "blurScale");
    }

    public void initShaderValue(b bVar, boolean z4, InterfaceC2342g interfaceC2342g, int i10) {
        GLES20.glEnableVertexAttribArray(this.mAttributePosition);
        GLES20.glEnableVertexAttribArray(this.mAttributeTexCoor);
        GLES20.glVertexAttribPointer(this.mAttributePosition, 2, 5126, false, 8, (Buffer) this.mVertexBuffer);
        GLES20.glVertexAttribPointer(this.mAttributeTexCoor, 2, 5126, false, 8, (Buffer) this.mTexCoorBuffer);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, z4 ? ((c) bVar).f7952c.b() : ((g) bVar).f7961c);
        GLES20.glUniform1i(this.mUniformTexture, 0);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, i10);
        GLES20.glUniform1i(this.mUniformOrgTexture, 1);
        GLES20.glUniform1f(this.mUniformMixRatio, 0.2f);
        GLES20.glUniform1f(this.mUniformBlurScale, 2.0f);
        GLES20.glUniformMatrix4fv(this.mUniformMVPMatrix, 1, false, ((C2336a) interfaceC2342g).f21996c.a(), 0);
        GLES20.glUniformMatrix4fv(this.mUniformSTMatrix, 1, false, ((C2336a) interfaceC2342g).f21996c.e, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.mAttributePosition);
        GLES20.glDisableVertexAttribArray(this.mAttributeTexCoor);
    }

    public void release() {
        MIGL.glDeleteProgram(this.mProgram, TAG);
    }
}
