package com.faceunity.pta_helper.gif;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public class GifDecoder {
    private int frameNum;
    private int width = 0;
    private int height = 0;
    private Bitmap[] bitmaps = new Bitmap[0];
    private int[] delays = new int[0];
    private boolean hasUnclosedIterator = false;

    static {
        System.loadLibrary("FUP2AHelper");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean nativeBitmapIteratorHasNext(long j10);

    /* JADX INFO: Access modifiers changed from: private */
    public native GifImage nativeBitmapIteratornext(long j10, long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeClose(long j10);

    private native int nativeGetDelay(long j10, int i10);

    private native Bitmap nativeGetFrame(long j10, int i10);

    private native int nativeGetFrameCount(long j10);

    private native int nativeGetHeight(long j10);

    private native int nativeGetWidth(long j10);

    private native long nativeInit();

    private native boolean nativeLoad(long j10, String str);

    private native long nativeLoadUsingIterator(long j10, String str);

    public int delay(int i10) {
        int i11 = this.frameNum;
        if (i11 == 0) {
            return 0;
        }
        return this.delays[i10 % i11];
    }

    public Bitmap frame(int i10) {
        int i11 = this.frameNum;
        if (i11 == 0) {
            return null;
        }
        return this.bitmaps[i10 % i11];
    }

    public int frameNum() {
        return this.frameNum;
    }

    public int height() {
        return this.height;
    }

    public boolean load(String str) {
        long jNativeInit = nativeInit();
        if (!nativeLoad(jNativeInit, str)) {
            nativeClose(jNativeInit);
            return false;
        }
        this.width = nativeGetWidth(jNativeInit);
        this.height = nativeGetHeight(jNativeInit);
        int iNativeGetFrameCount = nativeGetFrameCount(jNativeInit);
        this.frameNum = iNativeGetFrameCount;
        this.bitmaps = new Bitmap[iNativeGetFrameCount];
        this.delays = new int[iNativeGetFrameCount];
        for (int i10 = 0; i10 < this.frameNum; i10++) {
            this.bitmaps[i10] = nativeGetFrame(jNativeInit, i10);
            this.delays[i10] = nativeGetDelay(jNativeInit, i10);
        }
        nativeClose(jNativeInit);
        return true;
    }

    public GifImageIterator loadUsingIterator(String str) {
        if (this.hasUnclosedIterator) {
            return null;
        }
        final long jNativeInit = nativeInit();
        final long jNativeLoadUsingIterator = nativeLoadUsingIterator(jNativeInit, str);
        if (0 == jNativeLoadUsingIterator) {
            nativeClose(jNativeInit);
            return null;
        }
        this.width = nativeGetWidth(jNativeInit);
        this.height = nativeGetHeight(jNativeInit);
        this.hasUnclosedIterator = true;
        return new GifImageIterator() { // from class: com.faceunity.pta_helper.gif.GifDecoder.1
            boolean isClosed = false;

            @Override // com.faceunity.pta_helper.gif.GifImageIterator
            public void close() {
                if (this.isClosed) {
                    return;
                }
                GifDecoder.this.nativeClose(jNativeInit);
                GifDecoder.this.hasUnclosedIterator = false;
                this.isClosed = true;
            }

            @Override // com.faceunity.pta_helper.gif.GifImageIterator, java.util.Iterator
            public boolean hasNext() {
                return GifDecoder.this.nativeBitmapIteratorHasNext(jNativeLoadUsingIterator);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: next()Ljava/lang/Object; */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.faceunity.pta_helper.gif.GifImageIterator, java.util.Iterator
            public GifImage next() {
                return GifDecoder.this.nativeBitmapIteratornext(jNativeInit, jNativeLoadUsingIterator);
            }
        };
    }

    public int width() {
        return this.width;
    }
}
