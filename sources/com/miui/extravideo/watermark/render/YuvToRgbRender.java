package com.miui.extravideo.watermark.render;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.miui.extravideo.watermark.gles.OpenGlUtils;
import com.miui.extravideo.watermark.gles.ShaderProgram;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class YuvToRgbRender {
    private static final String FRAGMENT_SHADER = "#version 310 es\nprecision highp float; \nin vec2 vTexCoord; \nout vec4 outColor; \nuniform sampler2D uYTexture;\nuniform sampler2D uUvTexture;\nvoid main (void){ \n   float r, g, b, y, u, v; \n   y = texture(uYTexture, vTexCoord).r; \n   v = texture(uUvTexture, vTexCoord).a - 0.5; \n   u = texture(uUvTexture, vTexCoord).r - 0.5; \n   r = y + 1.402 * v;\n   g = y - 0.34414 * u - 0.71414 * v;\n   b = y + 1.772 * u;\n   outColor = vec4(r , g , b ,1.0);\n} \n";
    private static final String VERTEXT_SHADER = "#version 310 es\nuniform mat4 uOrientationM;\nuniform mat4 uTransformM;\nlayout (location = 0) in vec2 aPosition;\nout vec2 vTexCoord;\nvoid main() {\ngl_Position = vec4(aPosition, 0.0, 1.0);\nvTexCoord = (uTransformM * ((uOrientationM * gl_Position + 1.0) * 0.5)).xy;}";
    private final byte[] FULL_QUAD_COORDINATES;
    private ByteBuffer fullQuadVertices;
    private int mTextureUV;
    private int mTextureY;
    private final float[] orientationMatrix;
    private ShaderProgram shader;
    private final float[] transformMatrix;

    public YuvToRgbRender() {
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
        this.mTextureY = OpenGlUtils.genTexture();
        this.mTextureUV = OpenGlUtils.genTexture();
    }

    private void renderQuad(int i10) {
        GLES20.glVertexAttribPointer(i10, 2, 5120, false, 0, (Buffer) this.fullQuadVertices);
        GLES20.glEnableVertexAttribArray(i10);
        GLES20.glDrawArrays(5, 0, 4);
    }

    public void draw(byte[] bArr, int i10, int i11, int[] iArr) {
        this.shader.use();
        int attributeLocation = this.shader.getAttributeLocation("uYTexture");
        int attributeLocation2 = this.shader.getAttributeLocation("uUvTexture");
        int attributeLocation3 = this.shader.getAttributeLocation("uOrientationM");
        int attributeLocation4 = this.shader.getAttributeLocation("uTransformM");
        GLES20.glUniformMatrix4fv(attributeLocation3, 1, false, this.orientationMatrix, 0);
        GLES20.glUniformMatrix4fv(attributeLocation4, 1, false, this.transformMatrix, 0);
        YuvTextureJNI.setup(i10, i11, 1, 2, i10, i10);
        int i12 = iArr[1];
        int i13 = iArr[0];
        YuvTextureJNI.texture(bArr, (i12 * i10) + i13, ((i12 >> 1) * i10) + i13, iArr[2], iArr[3], this.mTextureY, this.mTextureUV, attributeLocation, attributeLocation2);
        renderQuad(this.shader.getAttributeLocation("aPosition"));
        this.shader.unUse();
    }

    public void release() {
        this.shader = null;
        this.fullQuadVertices = null;
    }
}
