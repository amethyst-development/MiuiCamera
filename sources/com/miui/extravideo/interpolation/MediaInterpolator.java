package com.miui.extravideo.interpolation;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
class MediaInterpolator {
    private final int mHeight;
    private InterpolatorJNI mInterpolatorJNI;
    private byte[] mSrc;
    private final int mWidth;
    private ByteBuffer[][] mBuffers = (ByteBuffer[][]) Array.newInstance((Class<?>) ByteBuffer.class, 3, 2);
    private final int[] mResultImageIndex = new int[2];
    private int mInterpolationSize = 1;
    private int mCurrentInterpolationTimes = 0;

    public MediaInterpolator(int i10, int i11, int i12) {
        this.mWidth = i10;
        this.mHeight = i11;
        InterpolatorJNI interpolatorJNI = new InterpolatorJNI();
        this.mInterpolatorJNI = interpolatorJNI;
        interpolatorJNI.initialize(i10, i11, i10, i11, i12);
        this.mInterpolatorJNI.start();
        int i13 = 0;
        while (true) {
            ByteBuffer[][] byteBufferArr = this.mBuffers;
            if (i13 >= byteBufferArr.length) {
                return;
            }
            byteBufferArr[i13][0] = this.mInterpolatorJNI.getImageBuffer(i13, 0);
            this.mBuffers[i13][1] = this.mInterpolatorJNI.getImageBuffer(i13, 1);
            i13++;
        }
    }

    public void configInterpolationSize(int i10, byte[] bArr) {
        this.mInterpolationSize = i10;
        this.mCurrentInterpolationTimes = 0;
        this.mSrc = bArr;
    }

    public boolean hasNext() {
        return this.mCurrentInterpolationTimes < this.mInterpolationSize;
    }

    public void nextByteBuffer(byte[] bArr) {
        InterpolatorJNI interpolatorJNI = this.mInterpolatorJNI;
        int i10 = this.mCurrentInterpolationTimes;
        interpolatorJNI.process(i10 == 0 ? this.mSrc : null, i10, this.mInterpolationSize, false);
        this.mInterpolatorJNI.getImageIndex(this.mResultImageIndex);
        this.mBuffers[this.mResultImageIndex[1]][1].position(0);
        this.mBuffers[this.mResultImageIndex[1]][1].get(bArr);
        this.mCurrentInterpolationTimes++;
    }

    public void release() {
        this.mSrc = null;
        this.mBuffers = null;
        this.mInterpolatorJNI.finish();
    }
}
