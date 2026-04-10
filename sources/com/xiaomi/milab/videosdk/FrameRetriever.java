package com.xiaomi.milab.videosdk;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes6.dex */
public class FrameRetriever {
    private int mHeight;
    private int mWidth;
    private long m_C_Handler;

    public FrameRetriever() {
        this.m_C_Handler = 0L;
        this.m_C_Handler = nativeCreate();
    }

    public long getBitrate() {
        return nativeGetBitrate(this.m_C_Handler);
    }

    public String getDataSource() {
        return nativeGetDataSource(this.m_C_Handler);
    }

    public long getDuration() {
        return nativeGetDuration(this.m_C_Handler);
    }

    public float getFPS() {
        return nativeGetFPS(this.m_C_Handler);
    }

    public int getHeight() {
        return nativeGetHeight(this.m_C_Handler);
    }

    public Bitmap getNextFrame() {
        int[] iArrNativeGetNextFrame = nativeGetNextFrame(this.m_C_Handler);
        int i10 = this.mWidth;
        return Bitmap.createBitmap(iArrNativeGetNextFrame, 0, i10, i10, this.mHeight, Bitmap.Config.ARGB_8888);
    }

    public int getWidth() {
        return nativeGetWidth(this.m_C_Handler);
    }

    public native long nativeCreate();

    public native void nativeDestroy(long j10);

    public native long nativeGetBitrate(long j10);

    public native String nativeGetDataSource(long j10);

    public native long nativeGetDuration(long j10);

    public native float nativeGetFPS(long j10);

    public native int nativeGetHeight(long j10);

    public native int[] nativeGetNextFrame(long j10);

    public native int nativeGetWidth(long j10);

    public native void nativeRelease(long j10);

    public native void nativeSetAccurate(long j10, boolean z4);

    public native int nativeSetDataSource(long j10, String str);

    public native boolean nativeSetFrameAtTime(long j10, long j11);

    public native void nativeSetSize(long j10, int i10, int i11);

    public void release() {
        long j10 = this.m_C_Handler;
        if (j10 != 0) {
            nativeRelease(j10);
            nativeDestroy(this.m_C_Handler);
            this.m_C_Handler = 0L;
        }
    }

    public void setAccurate(boolean z4) {
        nativeSetAccurate(this.m_C_Handler, z4);
    }

    public int setDataSource(String str) {
        return nativeSetDataSource(this.m_C_Handler, str);
    }

    public boolean setFrameAtTime(long j10) {
        return nativeSetFrameAtTime(this.m_C_Handler, j10);
    }

    public void setSize(int i10, int i11) {
        this.mWidth = i10;
        this.mHeight = i11;
        nativeSetSize(this.m_C_Handler, i10, i11);
    }

    public native void test(long j10);
}
