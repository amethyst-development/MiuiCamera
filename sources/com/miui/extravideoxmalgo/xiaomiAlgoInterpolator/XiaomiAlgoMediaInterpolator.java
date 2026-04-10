package com.miui.extravideoxmalgo.xiaomiAlgoInterpolator;

import android.os.SystemClock;
import com.android.camera.log.Log;
import com.miui.extravideoxmalgo.xaiomiAlogMedia.MediaParamsHolder;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class XiaomiAlgoMediaInterpolator {
    private static final String TAG = "XiaomiAlgoMediaInterpolator";
    private int mHeight;
    private long mNativeContext;
    private int mWidth;
    private final Object mWorkHandlerLock = new Object();
    private XiaomiAlgoInterpolatorJNI mInterpolatorJNI = new XiaomiAlgoInterpolatorJNI();

    public XiaomiAlgoMediaInterpolator(int i10, int i11, int i12) {
        this.mWidth = i10;
        this.mHeight = i11;
    }

    public void init() {
        this.mInterpolatorJNI = new XiaomiAlgoInterpolatorJNI();
        synchronized (this.mWorkHandlerLock) {
            try {
                if (this.mInterpolatorJNI != null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    Log.d(TAG, "end mCurrentInterpolationTimes=  init:  E", new Object[0]);
                    this.mNativeContext = this.mInterpolatorJNI.initializeAlgo(4, this.mHeight, this.mWidth, 4);
                    Log.d(TAG, "end mCurrentInterpolationTimes =  " + (SystemClock.uptimeMillis() - jUptimeMillis) + "   init:  X", new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void interpolatorFrame(byte[] bArr, byte[] bArr2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4, MediaParamsHolder mediaParamsHolder) {
        synchronized (this.mWorkHandlerLock) {
            try {
                if (this.mInterpolatorJNI.isAlgoHandlerNull()) {
                    Log.d(TAG, " reinit ", new Object[0]);
                    init();
                }
                this.mInterpolatorJNI.Process(this.mNativeContext, bArr, bArr2, byteBuffer, byteBuffer2, byteBuffer3, byteBuffer4, mediaParamsHolder.videoWidth, mediaParamsHolder.videoHeight, mediaParamsHolder.stride);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void unInit() {
        synchronized (this.mWorkHandlerLock) {
            try {
                XiaomiAlgoInterpolatorJNI xiaomiAlgoInterpolatorJNI = this.mInterpolatorJNI;
                if (xiaomiAlgoInterpolatorJNI != null) {
                    xiaomiAlgoInterpolatorJNI.UnInit();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
