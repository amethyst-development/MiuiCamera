package com.xiaomi.milab.videosdk;

import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class XmsClip extends XmsNativeObject {
    protected XmsTrack mParent;

    public XmsClip(XmsTrack xmsTrack) {
        this.mParent = xmsTrack;
    }

    private native long nativeGetDuration(long j10);

    private native long nativeGetIn(long j10);

    private native double nativeGetInSpeed(long j10);

    private native long nativeGetLength(long j10);

    private native long nativeGetOut(long j10);

    private native double nativeGetOutSpeed(long j10);

    private native long nativeGetSourceDuration(long j10);

    private native long nativeGetSourceLength(long j10);

    private native void nativeSetDecorationInAndOut(long j10, long j11, long j12);

    private native void nativeSetInAndOutLength(long j10, double d, double d10);

    private native void nativeSetInOutSpeed(long j10, double d, double d10);

    public void debugSetInAndOutLength(double d, double d10) {
        if (isNULL()) {
            return;
        }
        nativeSetInAndOutLength(this.mNativePtr, d, d10);
    }

    public long getDuration() {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetDuration(this.mNativePtr);
    }

    public long getIn() {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetIn(this.mNativePtr);
    }

    public double getInSpeed() {
        if (isNULL()) {
            return -1.0d;
        }
        return nativeGetInSpeed(this.mNativePtr);
    }

    public long getLength() {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetLength(this.mNativePtr);
    }

    public long getOut() {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetOut(this.mNativePtr);
    }

    public double getOutSpeed() {
        if (isNULL()) {
            return -1.0d;
        }
        return nativeGetOutSpeed(this.mNativePtr);
    }

    public long getSouceLength() {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetSourceLength(this.mNativePtr);
    }

    public double getSpeed() {
        if (isNULL()) {
            return -1.0d;
        }
        return (nativeGetInSpeed(this.mNativePtr) + nativeGetOutSpeed(this.mNativePtr)) * 0.5d;
    }

    public long getsourceDuration() {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetSourceDuration(this.mNativePtr);
    }

    @Override // com.xiaomi.milab.videosdk.XmsNativeObject
    public boolean isNULL() {
        long j10 = this.mNativePtr;
        if (j10 != 0 && this.mParent.clipHashMap.get(Long.valueOf(j10)) != null) {
            return false;
        }
        Log.i("debug__", "debug__ NULL NULL NULL");
        return true;
    }

    public void setDecorationInAndOut(long j10, long j11) {
        if (isNULL()) {
            return;
        }
        nativeSetDecorationInAndOut(this.mNativePtr, j10, j11);
    }

    public void setInOutSpeed(double d, double d10) {
        if (isNULL()) {
            return;
        }
        nativeSetInOutSpeed(this.mNativePtr, d, d10);
    }

    public void setSpeed(double d) {
        if (isNULL()) {
            return;
        }
        nativeSetInOutSpeed(this.mNativePtr, d, d);
    }
}
