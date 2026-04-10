package com.faceunity.toolbox.program;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.faceunity.toolbox.program.core.FUDrawable2d;
import com.faceunity.toolbox.program.core.FUProgram;
import com.faceunity.toolbox.utils.FUGLUtils;
import java.nio.Buffer;

/* JADX INFO: loaded from: classes2.dex */
public class FUProgramLandmarks extends FUProgram {
    private static final float[] POINT_COLOR = {1.0f, 0.0f, 0.0f, 1.0f};
    private static final float POINT_SIZE = 6.0f;
    private static final String fragmentShaderCode = "precision mediump float;uniform vec4 vColor;void main() {  gl_FragColor = vColor;}";
    private static final String vertexShaderCode = "uniform mat4 uMVPMatrix;attribute vec4 vPosition;uniform float uPointSize;void main() {  gl_Position = uMVPMatrix * vPosition;  gl_PointSize = uPointSize;}";
    private int mCameraHeight;
    private int mCameraOrientation;
    private int mCameraType;
    private int mCameraWidth;
    private int mColorHandle;
    private int mMVPMatrixHandle;
    private final float[] mMvpMatrix;
    private int mPointSizeHandle;
    private int mPositionHandle;

    public FUProgramLandmarks() {
        super(vertexShaderCode, fragmentShaderCode);
        this.mMvpMatrix = new float[16];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.faceunity.toolbox.program.core.FUProgram
    public void drawFrame(int i10, float[] fArr, float[] fArr2) {
        GLES20.glUseProgram(this.mProgramHandle);
        GLES20.glEnableVertexAttribArray(this.mPositionHandle);
        GLES20.glVertexAttribPointer(this.mPositionHandle, 2, 5126, false, 8, (Buffer) this.mDrawable2d.vertexArray());
        GLES20.glUniform4fv(this.mColorHandle, 1, POINT_COLOR, 0);
        GLES20.glUniformMatrix4fv(this.mMVPMatrixHandle, 1, false, fArr2, 0);
        GLES20.glUniform1f(this.mPointSizeHandle, POINT_SIZE);
        GLES20.glDrawArrays(0, 0, this.mDrawable2d.vertexCount());
        GLES20.glDisableVertexAttribArray(this.mPositionHandle);
        GLES20.glUseProgram(0);
    }

    @Override // com.faceunity.toolbox.program.core.FUProgram
    public FUDrawable2d getDrawable2d() {
        return new FUDrawable2d(new float[150]);
    }

    @Override // com.faceunity.toolbox.program.core.FUProgram
    public void getLocations() {
        this.mPositionHandle = GLES20.glGetAttribLocation(this.mProgramHandle, "vPosition");
        FUGLUtils.checkGlError("vPosition");
        this.mColorHandle = GLES20.glGetUniformLocation(this.mProgramHandle, "vColor");
        FUGLUtils.checkGlError("vColor");
        this.mMVPMatrixHandle = GLES20.glGetUniformLocation(this.mProgramHandle, "uMVPMatrix");
        FUGLUtils.checkGlError("glGetUniformLocation");
        this.mPointSizeHandle = GLES20.glGetUniformLocation(this.mProgramHandle, "uPointSize");
        FUGLUtils.checkGlError("uPointSize");
    }

    public void refresh(float[] fArr, int i10, int i11, int i12, int i13, float[] fArr2) {
        if (this.mCameraWidth != i10 || this.mCameraHeight != i11 || this.mCameraOrientation != i12 || this.mCameraType != i13) {
            float[] fArr3 = new float[16];
            Matrix.orthoM(fArr3, 0, 0.0f, i10, 0.0f, i11, -1.0f, 1.0f);
            float[] fArr4 = new float[16];
            Matrix.setRotateM(fArr4, 0, 360 - i12, 0.0f, 0.0f, 1.0f);
            if (i13 == 0) {
                Matrix.rotateM(fArr4, 0, 180.0f, 1.0f, 0.0f, 0.0f);
            }
            float[] fArr5 = new float[16];
            Matrix.multiplyMM(fArr5, 0, fArr4, 0, fArr3, 0);
            Matrix.multiplyMM(this.mMvpMatrix, 0, fArr2, 0, fArr5, 0);
            this.mCameraWidth = i10;
            this.mCameraHeight = i11;
            this.mCameraOrientation = i12;
            this.mCameraType = i13;
        }
        updateVertexArray(fArr);
    }

    public void drawFrame(int i10, int i11, int i12, int i13) {
        drawFrame(0, null, this.mMvpMatrix, i10, i11, i12, i13);
    }
}
