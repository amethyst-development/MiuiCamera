package com.miui.extravideo.watermark.render;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.miui.extravideo.watermark.gles.ShaderProgram;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class WatermarkTextureRenderExt {
    private static final String FRAGMENT_SHADER = "#version 310 es\nprecision highp float;\nuniform sampler2D sTexture;\nuniform vec2 uResolution;\nin vec2 vTextureCoord;\nout vec4 outColor;\nvec4 blur(vec4 color) {\n    vec2 step = uResolution;\n    vec4 sum = vec4(0.0, 0.0, 0.0,0.0);\n    sum += color * 3.0;\n    sum += texture(sTexture, vTextureCoord + vec2( step.x,-step.y)) ;\n    sum += texture(sTexture, vTextureCoord + vec2( step.x, step.y)) ;\n    sum += texture(sTexture, vTextureCoord + vec2( -step.x, -step.y));\n    sum += texture(sTexture, vTextureCoord + vec2( -step.x,  step.y));\n    sum += texture(sTexture, vTextureCoord + vec2(0, -step.y));\n    sum += texture(sTexture, vTextureCoord + vec2(0,  step.y));\n    sum += texture(sTexture, vTextureCoord + vec2( step.x, 0));\n    sum += texture(sTexture, vTextureCoord + vec2( -step.x,  0));\n    return sum / 11.0;\n}void main() {\n   vec4 inputColor = texture(sTexture, vTextureCoord);\n   vec4 ret = blur(inputColor);\n   outColor = ret * 1.2;}";
    private static final String VERTEXT_SHADER = "#version 310 es\nlayout (location = 0) in vec2 aPosition;\nuniform mat4 uOrientationM;\nlayout (location = 1) in vec2 aTexCoord;\nout vec2 vTextureCoord;\nvoid main() {\n    vTextureCoord =  aTexCoord;\n    gl_Position = uOrientationM * vec4(aPosition, 0.0, 1.0);\n}";
    private final byte[] TEX_COORDINATES;
    private ByteBuffer fullQuadTexcoord;
    private FloatBuffer fullQuadVertices;
    private int mHeight;
    private final float[] mOrientationMatrix = new float[16];
    private int mWidth;
    private ShaderProgram shader;

    public WatermarkTextureRenderExt(int i10, int i11, int[] iArr) {
        byte[] bArr = {0, 1, 0, 0, 1, 1, 1, 0};
        this.TEX_COORDINATES = bArr;
        if (this.shader != null) {
            this.shader = null;
        }
        ShaderProgram shaderProgram = new ShaderProgram();
        this.shader = shaderProgram;
        shaderProgram.create(VERTEXT_SHADER, FRAGMENT_SHADER);
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.fullQuadVertices = floatBufferAsFloatBuffer;
        int i12 = iArr[2];
        float f10 = i10;
        int i13 = iArr[3];
        float f11 = i11;
        this.mWidth = i12;
        this.mHeight = i13;
        float f12 = ((iArr[0] / f10) * 2.0f) - 1.0f;
        float f13 = ((((i11 - i13) - iArr[1]) / f11) * 2.0f) - 1.0f;
        float f14 = ((i13 / f11) * 2.0f) + f13;
        float f15 = ((i12 / f10) * 2.0f) + f12;
        floatBufferAsFloatBuffer.put(new float[]{f12, f14, f12, f13, f15, f14, f15, f13}).position(0);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(8);
        this.fullQuadTexcoord = byteBufferAllocateDirect;
        byteBufferAllocateDirect.put(bArr).position(0);
    }

    private void renderQuad(int i10, int i11) {
        GLES20.glUniform2f(this.shader.getAttributeLocation("uResolution"), 0.5f / this.mWidth, 0.5f / this.mHeight);
        GLES20.glVertexAttribPointer(i10, 2, 5126, false, 0, (Buffer) this.fullQuadVertices);
        GLES20.glEnableVertexAttribArray(i10);
        GLES20.glVertexAttribPointer(i11, 2, 5120, false, 0, (Buffer) this.fullQuadTexcoord);
        GLES20.glEnableVertexAttribArray(i11);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(i10);
        GLES20.glDisableVertexAttribArray(i11);
        GLES20.glDisable(3042);
    }

    public void draw(int i10, int i11) {
        this.shader.use();
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i10);
        int attributeLocation = this.shader.getAttributeLocation("uOrientationM");
        Matrix.setRotateM(this.mOrientationMatrix, 0, -i11, 0.0f, 0.0f, 1.0f);
        GLES20.glUniformMatrix4fv(attributeLocation, 1, false, this.mOrientationMatrix, 0);
        renderQuad(this.shader.getAttributeLocation("aPosition"), this.shader.getAttributeLocation("aTexCoord"));
        this.shader.unUse();
    }

    public void release() {
        this.shader = null;
        this.fullQuadVertices = null;
    }
}
