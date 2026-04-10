package com.faceunity.toolbox.program.core;

import android.content.Context;
import android.opengl.GLES20;
import com.faceunity.toolbox.utils.FUGLUtils;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FUProgram {
    private static final String TAG = "KIT_FUGLUtils";
    protected FUDrawable2d mDrawable2d;
    private int[] mOriginViewport;
    protected int mProgramHandle;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FUProgram(String str, String str2) {
        this.mOriginViewport = new int[4];
        this.mProgramHandle = FUGLUtils.createProgram(str, str2);
        this.mDrawable2d = getDrawable2d();
        getLocations();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void drawFrame(int i10, float[] fArr) {
        drawFrame(i10, fArr, FUGLUtils.IDENTITY_MATRIX);
    }

    public abstract void drawFrame(int i10, float[] fArr, float[] fArr2);

    public abstract FUDrawable2d getDrawable2d();

    public abstract void getLocations();

    public void release() {
        GLES20.glDeleteProgram(this.mProgramHandle);
        this.mProgramHandle = -1;
    }

    public void updateTexCoordArray(float[] fArr) {
        this.mDrawable2d.updateTexCoordArray(fArr);
    }

    public void updateVertexArray(float[] fArr) {
        this.mDrawable2d.updateVertexArray(fArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void drawFrame(int i10, float[] fArr, float[] fArr2, int i11, int i12, int i13, int i14) {
        GLES20.glGetIntegerv(2978, this.mOriginViewport, 0);
        GLES20.glViewport(i11, i12, i13, i14);
        drawFrame(i10, fArr, fArr2);
        int[] iArr = this.mOriginViewport;
        GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
    }

    public FUProgram(Context context, int i10, int i11) {
        this(FUExtensions.readTextFileFromResource(context, i10), FUExtensions.readTextFileFromResource(context, i11));
    }
}
