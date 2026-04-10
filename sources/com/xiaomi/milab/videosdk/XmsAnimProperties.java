package com.xiaomi.milab.videosdk;

/* JADX INFO: loaded from: classes6.dex */
public class XmsAnimProperties extends XmsNativeObject {
    private static final String TAG = "XmsAnimProperties";

    public XmsAnimProperties(double d) {
        this.mNativePtr = nativeCreateAnimationProperties(d);
    }

    private static native double nativeAnimGetDouble(long j10, String str, int i10, int i11);

    private static native int nativeAnimGetInt(long j10, String str, int i10, int i11);

    private static native long nativeCreateAnimationProperties(double d);

    private static native double nativeGetDouble(long j10, String str);

    private static native int nativeGetInt(long j10, String str);

    private static native long nativeGetInt64(long j10, String str);

    private static native String nativeGetString(long j10, String str);

    private static native void nativeReleaseAnimationProperties(long j10);

    private static native void nativeSetDouble(long j10, String str, double d);

    private static native void nativeSetInt(long j10, String str, int i10);

    private static native void nativeSetInt64(long j10, String str, long j11);

    private static native void nativeSetString(long j10, String str, String str2);

    public double AnimGetDouble(String str, int i10, int i11) {
        return nativeAnimGetDouble(this.mNativePtr, str, i10, i11);
    }

    public int AnimGetInt(String str, int i10, int i11) {
        return nativeAnimGetInt(this.mNativePtr, str, i10, i11);
    }

    public double getDouble(String str) {
        return nativeGetDouble(this.mNativePtr, str);
    }

    public int getInt(String str) {
        return nativeGetInt(this.mNativePtr, str);
    }

    public long getInt64(String str) {
        return nativeGetInt64(this.mNativePtr, str);
    }

    public String getString(String str) {
        return nativeGetString(this.mNativePtr, str);
    }

    public void release() {
        nativeReleaseAnimationProperties(this.mNativePtr);
    }

    public void setDouble(String str, double d) {
        nativeSetDouble(this.mNativePtr, str, d);
    }

    public void setInt(String str, int i10) {
        nativeSetInt(this.mNativePtr, str, i10);
    }

    public void setInt64(String str, long j10) {
        nativeSetInt64(this.mNativePtr, str, j10);
    }

    public void setString(String str, String str2) {
        if (str2 == null) {
            return;
        }
        nativeSetString(this.mNativePtr, str, str2);
    }
}
