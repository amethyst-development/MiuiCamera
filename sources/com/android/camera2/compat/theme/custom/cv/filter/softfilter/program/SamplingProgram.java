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
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class SamplingProgram extends BaseProgram {
    private static final int SAMPLING_HEIGHT = 16;
    private static final int SAMPLING_WIDTH = 16;
    private static final String TAG = "SamplingProgram";
    private ByteBuffer mPixelBuffer = ByteBuffer.allocate(1024);
    private byte[] mPixels = new byte[1024];

    public void draw(b bVar, boolean z4, InterfaceC2342g interfaceC2342g, int i10, int i11) {
        super.drawTexture(bVar, z4, interfaceC2342g, i10, i11);
        initShaderValue(interfaceC2342g, z4 ? ((c) bVar).f7952c.b() : ((g) bVar).f7961c);
    }

    public float getAvgBright(b bVar, boolean z4, InterfaceC2342g interfaceC2342g) {
        draw(bVar, z4, interfaceC2342g, 16, 16);
        this.mPixelBuffer.rewind();
        GLES20.glReadPixels(0, 0, 16, 16, 6408, 5121, this.mPixelBuffer);
        this.mPixelBuffer.get(this.mPixels);
        float f10 = 0.0f;
        for (int i10 = 0; i10 < 256; i10++) {
            float f11 = r10[r0 + 1] * 0.7152f;
            f10 += (r10[r0 + 2] * 0.0722f) + f11 + (this.mPixels[i10 * 4] * 0.2126f);
        }
        return (f10 / 256.0f) / 255.0f;
    }

    @Override // com.android.camera2.compat.theme.custom.cv.filter.softfilter.program.BaseProgram
    public void initShader() throws Throwable {
        int iA = ShaderManager.a(19);
        this.mProgram = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(getClass() + "SamplingProgram: mProgram = 0");
        }
        GLES20.glUseProgram(iA);
        this.mUniformMVPMatrix = GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix");
        this.mUniformSTMatrix = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
        this.mUniformTexture = GLES20.glGetUniformLocation(this.mProgram, "sTexture");
        this.mAttributePosition = GLES20.glGetAttribLocation(this.mProgram, "aPosition");
        this.mAttributeTexCoor = GLES20.glGetAttribLocation(this.mProgram, "aTexCoord");
    }

    public void initShaderValue(InterfaceC2342g interfaceC2342g, int i10) {
        GLES20.glEnableVertexAttribArray(this.mAttributePosition);
        GLES20.glEnableVertexAttribArray(this.mAttributeTexCoor);
        GLES20.glVertexAttribPointer(this.mAttributePosition, 2, 5126, false, 8, (Buffer) this.mVertexBuffer);
        GLES20.glVertexAttribPointer(this.mAttributeTexCoor, 2, 5126, false, 8, (Buffer) this.mTexCoorBuffer);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i10);
        GLES20.glUniform1i(this.mUniformTexture, 0);
        GLES20.glUniformMatrix4fv(this.mUniformMVPMatrix, 1, false, ((C2336a) interfaceC2342g).f21996c.a(), 0);
        GLES20.glUniformMatrix4fv(this.mUniformSTMatrix, 1, false, ((C2336a) interfaceC2342g).f21996c.e, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.mAttributePosition);
        GLES20.glDisableVertexAttribArray(this.mAttributeTexCoor);
    }

    public void release() {
        MIGL.glDeleteProgram(this.mProgram, TAG);
        this.mPixelBuffer = null;
        this.mPixels = null;
    }
}
