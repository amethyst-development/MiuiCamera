package com.faceunity.pta_helper.gif;

import A.C0589l2;
import A.C0644w3;
import android.graphics.Bitmap;
import com.xiaomi.onetrack.util.ab;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class GifEncoder {
    private int height;
    private long instance = 0;
    private int threadCount = 1;
    private int width;

    static {
        System.loadLibrary("FUP2AHelper");
    }

    private native void nativeClose(long j10);

    private native boolean nativeEncodeFrame(long j10, Bitmap bitmap, int i10);

    private native long nativeInit(int i10, int i11, String str, int i12, int i13);

    private native void nativeSetDither(long j10, boolean z4);

    private native void nativeSetThreadCount(long j10, int i10);

    public void close() {
        nativeClose(this.instance);
        this.instance = 0L;
    }

    public boolean encodeFrame(Bitmap bitmap, int i10) {
        if (0 == this.instance) {
            return false;
        }
        if (bitmap.getWidth() == this.width && bitmap.getHeight() == this.height) {
            nativeEncodeFrame(this.instance, bitmap, i10);
            return true;
        }
        Locale locale = Locale.ENGLISH;
        int i11 = this.width;
        int i12 = this.height;
        throw new RuntimeException(C0644w3.k(C0589l2.b(i11, i12, "The size specified at initialization differs from the size of the image.\n expected:(", ", ", ") actual:("), bitmap.getWidth(), ab.b, bitmap.getHeight(), ")"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void init(int i10, int i11, String str) {
        init(i10, i11, str, EncodingType.ENCODING_TYPE_NORMAL_LOW_MEMORY);
    }

    public void setDither(boolean z4) {
        long j10 = this.instance;
        if (0 == j10) {
            return;
        }
        nativeSetDither(j10, z4);
    }

    public void setThreadCount(int i10) {
        this.threadCount = i10;
        long j10 = this.instance;
        if (0 == j10) {
            return;
        }
        nativeSetThreadCount(j10, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void init(int i10, int i11, String str, EncodingType encodingType) {
        if (0 != this.instance) {
            close();
        }
        this.width = i10;
        this.height = i11;
        long jNativeInit = nativeInit(i10, i11, str, encodingType.encodingTypeId, this.threadCount);
        this.instance = jNativeInit;
        if (0 == jNativeInit) {
            throw new RuntimeException("FileNotFoundException or Authentication failure");
        }
    }
}
