package com.faceunity.pta_helper.gif;

import android.opengl.GLES20;
import com.faceunity.pta_helper.gles.ProgramTexture2d;

/* JADX INFO: loaded from: classes2.dex */
public class GifHardEncoder {
    private int cropX;
    private int cropY;
    private int[] fboId;
    private int height;
    private int mFrameId;
    private ProgramTexture2d mProgramTexture2d;
    private int textureHeight;
    private int textureWidth;
    private int width;
    private long instance = 0;
    private int threadCount = 1;
    private int[] viewport_bk = new int[4];

    static {
        System.loadLibrary("FUP2AHelper");
    }

    private native void cancel(long j10);

    private native void nativeClose(long j10);

    private native boolean nativeEncodeFrame(long j10, long j11, int i10);

    private native int nativeGetTexture(long j10);

    private native long nativeInit(int i10, int i11, String str, int i12, int i13, int i14);

    private native boolean nativeReadTextureToBytes(long j10, byte[] bArr, boolean z4);

    private native void nativeSetDither(long j10, boolean z4);

    private native void nativeSetThreadCount(long j10, int i10);

    private native long nativeTextureToBytes(long j10);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void cancel() {
        cancel(this.instance);
        int[] iArr = this.fboId;
        if (iArr != null) {
            GLES20.glDeleteFramebuffers(1, iArr, 0);
        }
        this.instance = 0L;
        this.mFrameId = 0;
        ProgramTexture2d programTexture2d = this.mProgramTexture2d;
        if (programTexture2d != null) {
            programTexture2d.release();
        }
    }

    public void close() {
        nativeClose(this.instance);
        int[] iArr = this.fboId;
        if (iArr != null) {
            GLES20.glDeleteFramebuffers(1, iArr, 0);
        }
        this.instance = 0L;
        this.mFrameId = 0;
        ProgramTexture2d programTexture2d = this.mProgramTexture2d;
        if (programTexture2d != null) {
            programTexture2d.release();
        }
    }

    public boolean encodeFrame(long j10, int i10) {
        long j11 = this.instance;
        if (0 == j11) {
            return false;
        }
        nativeEncodeFrame(j11, j10, i10);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void init(int i10, int i11, String str) {
        init(i10, i11, 0, 0, i10, i11, str, EncodingType.ENCODING_TYPE_NORMAL_LOW_MEMORY, 10);
    }

    public native void nativeSetImageSizeToComputeColorTable(long j10, int i10, int i11);

    public byte[] readBuffer(int i10, byte[] bArr, float[] fArr, float[] fArr2) {
        if (0 == this.instance) {
            return null;
        }
        if (this.mProgramTexture2d == null) {
            this.mProgramTexture2d = new ProgramTexture2d();
        }
        if (this.mFrameId == 0) {
            int iNativeGetTexture = nativeGetTexture(this.instance);
            int[] iArr = new int[1];
            this.fboId = iArr;
            GLES20.glGenFramebuffers(1, iArr, 0);
            GLES20.glBindFramebuffer(36160, this.fboId[0]);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, iNativeGetTexture, 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, 0);
            this.mFrameId = this.fboId[0];
        }
        GLES20.glBindFramebuffer(36160, this.mFrameId);
        int[] iArr2 = new int[4];
        GLES20.glGetIntegerv(2978, iArr2, 0);
        GLES20.glViewport(0, 0, this.width, this.height);
        GLES20.glClearColor(1.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        this.mProgramTexture2d.drawFrame(i10, fArr, fArr2);
        GLES20.glFinish();
        nativeReadTextureToBytes(this.instance, bArr, false);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
        return bArr;
    }

    public void readBufferV2(byte[] bArr) {
        nativeReadTextureToBytes(this.instance, bArr, true);
    }

    public void setDither(boolean z4) {
        long j10 = this.instance;
        if (0 == j10) {
            return;
        }
        nativeSetDither(j10, z4);
    }

    public void setImageSizeToComputeColorTable(int i10, int i11) {
        long j10 = this.instance;
        if (0 == j10) {
            return;
        }
        nativeSetImageSizeToComputeColorTable(j10, i10, i11);
    }

    public void setThreadCount(int i10) {
        this.threadCount = i10;
        long j10 = this.instance;
        if (0 == j10) {
            return;
        }
        nativeSetThreadCount(j10, i10);
    }

    public void unUseFBO() {
        GLES20.glBindFramebuffer(36160, 0);
        int[] iArr = this.viewport_bk;
        GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
    }

    public long updateTexture(int i10, float[] fArr, float[] fArr2) {
        if (0 == this.instance) {
            return 0L;
        }
        if (this.mProgramTexture2d == null) {
            this.mProgramTexture2d = new ProgramTexture2d();
        }
        if (this.mFrameId == 0) {
            int iNativeGetTexture = nativeGetTexture(this.instance);
            int[] iArr = new int[1];
            this.fboId = iArr;
            GLES20.glGenFramebuffers(1, iArr, 0);
            GLES20.glBindFramebuffer(36160, this.fboId[0]);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, iNativeGetTexture, 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, 0);
            this.mFrameId = this.fboId[0];
        }
        GLES20.glBindFramebuffer(36160, this.mFrameId);
        int[] iArr2 = new int[4];
        GLES20.glGetIntegerv(2978, iArr2, 0);
        GLES20.glViewport(this.cropX, this.cropY, this.textureWidth, this.textureHeight);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        this.mProgramTexture2d.drawFrame(i10, fArr, fArr2);
        long jNativeTextureToBytes = nativeTextureToBytes(this.instance);
        GLES20.glFinish();
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
        return jNativeTextureToBytes;
    }

    public boolean useFBO() {
        if (0 == this.instance) {
            return false;
        }
        if (this.mProgramTexture2d == null) {
            this.mProgramTexture2d = new ProgramTexture2d();
        }
        if (this.mFrameId == 0) {
            int iNativeGetTexture = nativeGetTexture(this.instance);
            int[] iArr = new int[1];
            this.fboId = iArr;
            GLES20.glGenFramebuffers(1, iArr, 0);
            GLES20.glBindFramebuffer(36160, this.fboId[0]);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, iNativeGetTexture, 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, 0);
            this.mFrameId = this.fboId[0];
        }
        GLES20.glBindFramebuffer(36160, this.mFrameId);
        GLES20.glGetIntegerv(2978, this.viewport_bk, 0);
        GLES20.glViewport(0, 0, this.width, this.height);
        GLES20.glClearColor(1.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void init(int i10, int i11, String str, EncodingType encodingType) {
        init(i10, i11, 0, 0, i10, i11, str, encodingType, 10);
    }

    public void init(int i10, int i11, String str, EncodingType encodingType, int i12) {
        init(i10, i11, 0, 0, i10, i11, str, encodingType, i12);
    }

    public void init(int i10, int i11, int i12, int i13, int i14, int i15, String str, EncodingType encodingType, int i16) {
        if (0 != this.instance) {
            close();
        }
        this.width = i10;
        this.height = i11;
        this.cropX = i12;
        this.cropY = i13;
        this.textureWidth = i14;
        this.textureHeight = i15;
        long jNativeInit = nativeInit(i10, i11, str, encodingType.encodingTypeId, this.threadCount, i16);
        this.instance = jNativeInit;
        if (0 == jNativeInit) {
            throw new RuntimeException("FileNotFoundException or Authentication failure");
        }
    }
}
