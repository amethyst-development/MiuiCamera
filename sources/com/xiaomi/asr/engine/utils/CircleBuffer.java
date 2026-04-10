package com.xiaomi.asr.engine.utils;

/* JADX INFO: loaded from: classes4.dex */
public class CircleBuffer {
    public static final int DEFAULT_SIZE = 4096;
    private byte[] mCacheData;
    private int mCacheSize;
    private int mIndex = 0;
    private boolean isFull = false;
    private boolean isWrite = false;

    public CircleBuffer(int i10) {
        this.mCacheSize = 0;
        this.mCacheData = new byte[i10];
        this.mCacheSize = i10;
    }

    public int capacity() {
        return this.mCacheSize;
    }

    public boolean isFull() {
        return this.isFull;
    }

    public boolean isHasData() {
        return this.isWrite;
    }

    public byte[] readBuffer() {
        if (!this.isFull) {
            int i10 = this.mIndex;
            byte[] bArr = new byte[i10];
            System.arraycopy(this.mCacheData, 0, bArr, 0, i10);
            return bArr;
        }
        int i11 = this.mCacheSize;
        byte[] bArr2 = new byte[i11];
        byte[] bArr3 = this.mCacheData;
        int i12 = this.mIndex;
        System.arraycopy(bArr3, i12, bArr2, 0, i11 - i12);
        byte[] bArr4 = this.mCacheData;
        int i13 = this.mCacheSize;
        int i14 = this.mIndex;
        System.arraycopy(bArr4, 0, bArr2, i13 - i14, i14);
        return bArr2;
    }

    public void reset() {
        this.isFull = false;
        this.isWrite = false;
        this.mIndex = 0;
    }

    public int size() {
        return this.isFull ? this.mCacheSize : this.mIndex;
    }

    public void writeBuffer(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        for (byte b : bArr) {
            byte[] bArr2 = this.mCacheData;
            int i10 = this.mIndex;
            bArr2[i10] = b;
            int i11 = i10 + 1;
            this.mIndex = i11;
            if (i11 >= this.mCacheSize) {
                this.mIndex = 0;
                this.isFull = true;
            }
        }
        this.isWrite = true;
    }
}
