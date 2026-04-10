package com.faceunity.toolbox.program;

import A.C0589l2;
import android.opengl.GLES20;
import com.faceunity.toolbox.program.core.FUDrawable2d;
import com.faceunity.toolbox.program.core.FUProgram;
import com.faceunity.toolbox.utils.FUGLUtils;
import com.faceunity.toolbox.utils.FULogger;
import java.nio.Buffer;

/* JADX INFO: loaded from: classes2.dex */
public class FUProgramCircle extends FUProgram {
    private static final String FRAGMENT_SHADER_2D = "precision mediump float;\nvarying vec2 vTextureCoord;\nvarying vec3 vPosition;\nuniform sampler2D sTexture;\nvoid main() {\n    float distance=sqrt(pow((vPosition.x-0.0),2.0)+pow((vPosition.y/vPosition.z-0.0),2.0));\n    if(vPosition.y>=0.0||distance<=1.0){\n       gl_FragColor = texture2D(sTexture, vTextureCoord);\n    }else{\n       gl_FragColor = texture2D(sTexture, vTextureCoord).rgba * vec4(0.0, 0.0, 0.0, 0.0);\n    }\n}\n";
    private static final String VERTEX_SHADER = "uniform mat4 uMVPMatrix;\nuniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nattribute float ratio;\nvarying vec2 vTextureCoord;\nvarying vec3 vPosition;\nuniform sampler2D sTexture;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n    vPosition = vec3(gl_Position.xy,ratio);\n}\n";
    private int maPositionLoc;
    private int maTextureCoordLoc;
    private int muMVPMatrixLoc;
    private int muTexMatrixLoc;
    private int ratio;
    private float whRadio;

    public FUProgramCircle(int i10, int i11) {
        super(VERTEX_SHADER, FRAGMENT_SHADER_2D);
        this.whRadio = (i10 * 1.0f) / (i11 * 1.0f);
        StringBuilder sbB = C0589l2.b(i10, i11, "width:", " height:", " whRadio:");
        sbB.append(this.whRadio);
        FULogger.d("ProgramCircle", sbB.toString());
    }

    @Override // com.faceunity.toolbox.program.core.FUProgram
    public void drawFrame(int i10, float[] fArr, float[] fArr2) {
        FUGLUtils.checkGlError("draw start");
        GLES20.glUseProgram(this.mProgramHandle);
        FUGLUtils.checkGlError("glUseProgram");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i10);
        GLES20.glUniformMatrix4fv(this.muMVPMatrixLoc, 1, false, fArr2, 0);
        FUGLUtils.checkGlError("glUniformMatrix4fv");
        GLES20.glUniformMatrix4fv(this.muTexMatrixLoc, 1, false, fArr, 0);
        FUGLUtils.checkGlError("glUniformMatrix4fv");
        GLES20.glVertexAttrib1f(this.ratio, this.whRadio);
        FUGLUtils.checkGlError("radio");
        GLES20.glEnableVertexAttribArray(this.maPositionLoc);
        FUGLUtils.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.maPositionLoc, 2, 5126, false, 8, (Buffer) this.mDrawable2d.vertexArray());
        FUGLUtils.checkGlError("glVertexAttribPointer");
        GLES20.glEnableVertexAttribArray(this.maTextureCoordLoc);
        FUGLUtils.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.maTextureCoordLoc, 2, 5126, false, 8, (Buffer) this.mDrawable2d.texCoordArray());
        FUGLUtils.checkGlError("glVertexAttribPointer");
        GLES20.glDrawArrays(5, 0, this.mDrawable2d.vertexCount());
        FUGLUtils.checkGlError("glDrawArrays");
        GLES20.glDisableVertexAttribArray(this.maPositionLoc);
        GLES20.glDisableVertexAttribArray(this.maTextureCoordLoc);
        GLES20.glBindTexture(3553, 0);
        GLES20.glUseProgram(0);
    }

    @Override // com.faceunity.toolbox.program.core.FUProgram
    public FUDrawable2d getDrawable2d() {
        return new FUDrawable2dFull();
    }

    @Override // com.faceunity.toolbox.program.core.FUProgram
    public void getLocations() {
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.mProgramHandle, "aPosition");
        this.maPositionLoc = iGlGetAttribLocation;
        FUGLUtils.checkLocation(iGlGetAttribLocation, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.mProgramHandle, "aTextureCoord");
        this.maTextureCoordLoc = iGlGetAttribLocation2;
        FUGLUtils.checkLocation(iGlGetAttribLocation2, "aTextureCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.mProgramHandle, "uMVPMatrix");
        this.muMVPMatrixLoc = iGlGetUniformLocation;
        FUGLUtils.checkLocation(iGlGetUniformLocation, "uMVPMatrix");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.mProgramHandle, "uTexMatrix");
        this.muTexMatrixLoc = iGlGetUniformLocation2;
        FUGLUtils.checkLocation(iGlGetUniformLocation2, "uTexMatrix");
        int iGlGetAttribLocation3 = GLES20.glGetAttribLocation(this.mProgramHandle, "ratio");
        this.ratio = iGlGetAttribLocation3;
        FUGLUtils.checkLocation(iGlGetAttribLocation3, "ratio");
    }
}
