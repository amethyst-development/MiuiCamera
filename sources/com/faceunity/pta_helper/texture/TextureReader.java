package com.faceunity.pta_helper.texture;

import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import com.faceunity.pta_helper.gles.ProgramTexture2d;

/* JADX INFO: loaded from: classes2.dex */
public class TextureReader {
    private static final String TAG = "FaceUnity-helper";
    private ProgramTexture2d mProgramTexture2d;
    private long eglBufferCvt = 0;
    private int width = 0;
    private int height = 0;
    private int mFboId = 0;
    private int[] viewport_bk = new int[4];

    static {
        System.loadLibrary("FUP2AHelper");
    }

    private boolean copyTextureToEglBufferCvt(int i10, float[] fArr, float[] fArr2) {
        if (i10 <= 0) {
            Log.e(TAG, "texture id error: " + i10);
            return false;
        }
        if (!useFBO()) {
            return false;
        }
        this.mProgramTexture2d.drawFrame(i10, fArr, fArr2);
        GLES20.glFinish();
        unUseFBO();
        return true;
    }

    private native long createEglBufferCvt(int i10, int i11);

    private native int getEglBufferCvtTexture(long j10);

    private boolean initGL() {
        if (this.mFboId > 0) {
            return true;
        }
        int eglBufferCvtTexture = getEglBufferCvtTexture(this.eglBufferCvt);
        if (eglBufferCvtTexture == 0) {
            Log.e(TAG, "no EGLBufferConverter texture");
            return false;
        }
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, eglBufferCvtTexture, 0);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        this.mFboId = iArr[0];
        this.mProgramTexture2d = new ProgramTexture2d();
        return true;
    }

    private native long readEglBufferCvtTexture(long j10, boolean z4);

    private native boolean readEglBufferCvtTexture(long j10, byte[] bArr, boolean z4);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void releaseEglBufferCvt() {
        long j10 = this.eglBufferCvt;
        if (j10 != 0) {
            releaseEglBufferCvt(j10);
            this.eglBufferCvt = 0L;
        }
    }

    private native void releaseEglBufferCvt(long j10);

    private void releaseGL() {
        int i10 = this.mFboId;
        if (i10 > 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i10}, 0);
            this.mFboId = 0;
        }
        ProgramTexture2d programTexture2d = this.mProgramTexture2d;
        if (programTexture2d != null) {
            programTexture2d.release();
            this.mProgramTexture2d = null;
        }
    }

    private native void releaseReadResult(long j10);

    public float[] getCropMatrix(int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = i11 - i15;
        float[] fArr = new float[16];
        float f10 = i10;
        float f11 = (i11 - i14) - i16;
        float f12 = i11;
        float[] fArr2 = new float[16];
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        Matrix.setIdentityM(fArr, 0);
        Matrix.scaleM(fArr2, 0, (i13 - i12) / f10, f11 / f12, 1.0f);
        Matrix.translateM(fArr3, 0, i12 / f10, i16 / f12, 0.0f);
        Matrix.multiplyMM(fArr, 0, fArr3, 0, fArr2, 0);
        return fArr;
    }

    public boolean init(int i10, int i11) {
        this.width = i10;
        this.height = i11;
        releaseEglBufferCvt();
        this.eglBufferCvt = createEglBufferCvt(i10, i11);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public long readBuffer(boolean z4) {
        return readEglBufferCvtTexture(this.eglBufferCvt, z4);
    }

    public void release() {
        releaseGL();
        releaseEglBufferCvt();
    }

    public void releaseReadBuffer(long j10) {
        releaseReadResult(j10);
    }

    public void unUseFBO() {
        GLES20.glBindFramebuffer(36160, 0);
        int[] iArr = this.viewport_bk;
        GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
    }

    public boolean useFBO() {
        if (!initGL()) {
            return false;
        }
        GLES20.glBindFramebuffer(36160, this.mFboId);
        GLES20.glGetIntegerv(2978, this.viewport_bk, 0);
        GLES20.glViewport(0, 0, this.width, this.height);
        GLES20.glClearColor(1.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public long readBuffer(int i10, float[] fArr, float[] fArr2, boolean z4) {
        if (copyTextureToEglBufferCvt(i10, fArr, fArr2)) {
            return readBuffer(z4);
        }
        return 0L;
    }

    public void readBuffer(byte[] bArr, boolean z4) {
        readEglBufferCvtTexture(this.eglBufferCvt, bArr, z4);
    }

    public void readBuffer(byte[] bArr, int i10, float[] fArr, float[] fArr2, boolean z4) {
        if (copyTextureToEglBufferCvt(i10, fArr, fArr2)) {
            readBuffer(bArr, z4);
        }
    }
}
