package com.xiaomi.milab.videosdk;

/* JADX INFO: loaded from: classes6.dex */
public class XmsAudioClip extends XmsClip {
    private static final String TAG = "XmsVideoClip";

    public XmsAudioClip(XmsAudioTrack xmsAudioTrack) {
        super(xmsAudioTrack);
    }

    private native long nativeAppendAudioEffect(long j10, String str, String str2);

    private native int nativeGetIndex(long j10);

    private native String nativeGetSourcePath(long j10);

    private native int nativeRemoveEffectByName(long j10, String str);

    private native void nativeSetInAndOut(long j10, long j11, long j12);

    public XmsAudioFilter appendEffect(String str, String str2) {
        if (isNULL()) {
            return null;
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        long jNativeAppendAudioEffect = nativeAppendAudioEffect(this.mNativePtr, str, str2);
        if (jNativeAppendAudioEffect == 0) {
            return null;
        }
        XmsAudioFilter xmsAudioFilter = new XmsAudioFilter();
        xmsAudioFilter.mNativePtr = jNativeAppendAudioEffect;
        return xmsAudioFilter;
    }

    public int getIndex() {
        if (isNULL()) {
            return -1;
        }
        return nativeGetIndex(this.mNativePtr);
    }

    public String getSourcePath() {
        return isNULL() ? "" : nativeGetSourcePath(this.mNativePtr);
    }

    public int removeEffectByName(String str) {
        if (isNULL()) {
            return -2;
        }
        if (str == null) {
            return -3;
        }
        return nativeRemoveEffectByName(this.mNativePtr, str);
    }

    public void setInAndOut(long j10, long j11) {
        if (isNULL()) {
            return;
        }
        nativeSetInAndOut(this.mNativePtr, j10, j11);
    }
}
