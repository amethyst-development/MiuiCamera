package com.xiaomi.milab.videosdk;

/* JADX INFO: loaded from: classes6.dex */
public class XmsAudioFilter extends XmsFilter {
    private native double nativeGetDoubleValue(long j10, String str);

    private native int nativeGetIntValue(long j10, String str);

    private native void nativeSetDoubleParam(long j10, String str, double d);

    private native void nativeSetIntParam(long j10, String str, int i10);

    private native void nativeSetStringParam(long j10, String str, String str2);

    public double getDoubleValue(String str) {
        return nativeGetDoubleValue(this.mNativePtr, str);
    }

    public int getIntValue(String str) {
        return nativeGetIntValue(this.mNativePtr, str);
    }

    public void setDoubleParam(String str, double d) {
        if (str == null || str.isEmpty()) {
            return;
        }
        nativeSetDoubleParam(this.mNativePtr, str, d);
    }

    public void setIntParam(String str, int i10) {
        if (str == null || str.isEmpty()) {
            return;
        }
        nativeSetIntParam(this.mNativePtr, str, i10);
    }

    public void setStringParam(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        nativeSetStringParam(this.mNativePtr, str, str2);
    }
}
