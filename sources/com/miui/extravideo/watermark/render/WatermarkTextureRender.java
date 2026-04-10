package com.miui.extravideo.watermark.render;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.android.material.internal.ViewUtils;
import com.miui.extravideo.watermark.gles.ShaderProgram;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class WatermarkTextureRender {
    private static final String FRAGMENT_SHADER = "#version 310 es\nprecision highp float;\nuniform sampler2D sTexture;\nin vec2 vTextureCoord;\nout vec4 outColor;\nvoid main() {\noutColor = texture(sTexture, vTextureCoord);\n}";
    private static final String VERTEXT_SHADER = "#version 310 es\nuniform mat4 uOrientationM;\nuniform mat4 uTransformM;\nlayout (location = 0) in vec2 aPosition;\nout vec2 vTextureCoord;\nvoid main() {\ngl_Position = vec4(aPosition, 0.0, 1.0);\nvTextureCoord = (uTransformM * ((uOrientationM * gl_Position + 1.0) * 0.5)).xy;}";
    private final byte[] FULL_QUAD_COORDINATES;
    private ByteBuffer fullQuadVertices;
    private final float[] orientationMatrix;
    private ShaderProgram shader;
    private final float[] transformMatrix;

    public WatermarkTextureRender() {
        byte[] bArr = {-1, 1, -1, -1, 1, 1, 1, -1};
        this.FULL_QUAD_COORDINATES = bArr;
        float[] fArr = new float[16];
        this.orientationMatrix = fArr;
        float[] fArr2 = new float[16];
        this.transformMatrix = fArr2;
        if (this.shader != null) {
            this.shader = null;
        }
        ShaderProgram shaderProgram = new ShaderProgram();
        this.shader = shaderProgram;
        shaderProgram.create(VERTEXT_SHADER, FRAGMENT_SHADER);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(8);
        this.fullQuadVertices = byteBufferAllocateDirect;
        byteBufferAllocateDirect.put(bArr).position(0);
        Matrix.setRotateM(fArr, 0, 0.0f, 0.0f, 0.0f, 1.0f);
        Matrix.setIdentityM(fArr2, 0);
    }

    private void renderQuad(int i10) {
        GLES20.glVertexAttribPointer(i10, 2, 5120, false, 0, (Buffer) this.fullQuadVertices);
        GLES20.glEnableVertexAttribArray(i10);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(ViewUtils.EDGE_TO_EDGE_FLAGS, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB32_A8R8G8B8);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisable(3042);
    }

    public void draw(int i10, int i11) {
        this.shader.use();
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i10);
        int attributeLocation = this.shader.getAttributeLocation("uOrientationM");
        int attributeLocation2 = this.shader.getAttributeLocation("uTransformM");
        Matrix.setRotateM(this.orientationMatrix, 0, i11, 0.0f, 0.0f, 1.0f);
        GLES20.glUniformMatrix4fv(attributeLocation, 1, false, this.orientationMatrix, 0);
        GLES20.glUniformMatrix4fv(attributeLocation2, 1, false, this.transformMatrix, 0);
        renderQuad(this.shader.getAttributeLocation("aPosition"));
        this.shader.unUse();
    }

    public void release() {
        this.shader = null;
        this.fullQuadVertices = null;
    }
}
