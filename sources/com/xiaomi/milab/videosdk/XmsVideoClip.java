package com.xiaomi.milab.videosdk;

/* JADX INFO: loaded from: classes6.dex */
public class XmsVideoClip extends XmsClip {
    private static final String TAG = "XmsVideoClip";

    public XmsVideoClip(XmsVideoTrack xmsVideoTrack) {
        super(xmsVideoTrack);
    }

    private native long nativeAppendAudioEffect(long j10, String str, String str2);

    private native long nativeAppendVideoEffect(long j10, String str, String str2);

    private native boolean nativeAudioEffectExist(long j10, String str);

    private native long nativeGetAttchTrans(long j10);

    private native String nativeGetId(long j10);

    private native int nativeGetIndex(long j10);

    private native String nativeGetSourcePath(long j10);

    private native long nativeGetStartPos(long j10);

    private native long nativeGetTransIn(long j10);

    private native long nativeGetTransOut(long j10);

    private native int nativeGetVideHeight(long j10);

    private native long nativeGetVideoEffectByName(long j10, String str);

    private native int nativeGetVideoWidth(long j10);

    private native void nativeRemoveAllVideoEffect(long j10);

    private native void nativeRemoveAudioEffect(long j10, long j11);

    private native int nativeRemoveAudioEffectByName(long j10, String str);

    private native void nativeRemoveVideoEffect(long j10, long j11);

    private native int nativeRemoveVideoEffectByName(long j10, String str);

    private native void nativeSetInAndOut(long j10, long j11, long j12);

    private native void nativeSetInAndOutTrans(long j10, long j11, long j12);

    private native void nativeSetInOutSpeed(long j10, double d, double d10);

    private native void nativeSetLoop(long j10, boolean z4);

    private native void nativeSetMute(long j10);

    private native int nativeUpdateSTMatrix(long j10, float[] fArr);

    private native boolean nativeVideoEffectExist(long j10, String str);

    public XmsAudioFilter appendAudioEffect(String str, String str2) {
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

    public XmsVideoFilter appendVideoEffect(String str, String str2) {
        if (isNULL()) {
            return null;
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        long jNativeAppendVideoEffect = nativeAppendVideoEffect(this.mNativePtr, str, str2);
        if (jNativeAppendVideoEffect == 0) {
            return null;
        }
        XmsVideoFilter xmsVideoFilter = new XmsVideoFilter();
        xmsVideoFilter.mNativePtr = jNativeAppendVideoEffect;
        return xmsVideoFilter;
    }

    public boolean audioEffectExist(String str) {
        if (isNULL()) {
            return false;
        }
        return nativeAudioEffectExist(this.mNativePtr, str);
    }

    public XmsVideoTransition getAttchTrans() {
        if (isNULL()) {
            return null;
        }
        long jNativeGetAttchTrans = nativeGetAttchTrans(this.mNativePtr);
        if (jNativeGetAttchTrans == 0) {
            return null;
        }
        return this.mParent.videoTransitionHashMap.get(Long.valueOf(jNativeGetAttchTrans));
    }

    public XmsVideoFilter getEffectByName(String str) {
        long jNativeGetVideoEffectByName = nativeGetVideoEffectByName(this.mNativePtr, str);
        if (jNativeGetVideoEffectByName == 0) {
            return null;
        }
        XmsVideoFilter xmsVideoFilter = new XmsVideoFilter();
        xmsVideoFilter.mNativePtr = jNativeGetVideoEffectByName;
        return xmsVideoFilter;
    }

    public int getHeight() {
        if (isNULL()) {
            return -1;
        }
        return nativeGetVideHeight(this.mNativePtr);
    }

    public String getId() {
        return isNULL() ? "" : nativeGetId(this.mNativePtr);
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

    public long getStartPos() {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetStartPos(this.mNativePtr);
    }

    public long getTransIn() {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetTransIn(this.mNativePtr);
    }

    public long getTransOut() {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetTransOut(this.mNativePtr);
    }

    public int getWidth() {
        if (isNULL()) {
            return -1;
        }
        return nativeGetVideoWidth(this.mNativePtr);
    }

    public void removeAllEffect() {
        if (isNULL()) {
            return;
        }
        nativeRemoveAllVideoEffect(this.mNativePtr);
    }

    public int removeAudioEffectByName(String str) {
        if (isNULL()) {
            return -2;
        }
        if (str == null) {
            return -3;
        }
        return nativeRemoveAudioEffectByName(this.mNativePtr, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void removeEffect(XmsVideoFilter xmsVideoFilter) {
        if (xmsVideoFilter == null || xmsVideoFilter.isNULL()) {
            return;
        }
        nativeRemoveVideoEffect(this.mNativePtr, xmsVideoFilter.mNativePtr);
        xmsVideoFilter.mNativePtr = 0L;
    }

    public int removeVideoEffectByName(String str) {
        if (isNULL()) {
            return -2;
        }
        if (str == null) {
            return -3;
        }
        return nativeRemoveVideoEffectByName(this.mNativePtr, str);
    }

    public void setInAndOut(long j10, long j11) {
        if (isNULL()) {
            return;
        }
        nativeSetInAndOut(this.mNativePtr, j10, j11);
    }

    public void setInAndOutTrans(long j10, long j11) {
        if (isNULL()) {
            return;
        }
        nativeSetInAndOutTrans(this.mNativePtr, j10, j11);
    }

    @Override // com.xiaomi.milab.videosdk.XmsClip
    public void setInOutSpeed(double d, double d10) {
        if (isNULL()) {
            return;
        }
        nativeSetInOutSpeed(this.mNativePtr, d, d10);
    }

    public void setLoop(boolean z4) {
        if (isNULL()) {
            return;
        }
        nativeSetLoop(this.mNativePtr, z4);
    }

    public void setMute() {
        if (isNULL()) {
            return;
        }
        nativeSetMute(this.mNativePtr);
    }

    @Override // com.xiaomi.milab.videosdk.XmsClip
    public void setSpeed(double d) {
        if (isNULL()) {
            return;
        }
        nativeSetInOutSpeed(this.mNativePtr, d, d);
    }

    public int updatePreviewMatrix(float[] fArr) {
        if (isNULL()) {
            return -2;
        }
        if (fArr == null) {
            return -3;
        }
        return nativeUpdateSTMatrix(this.mNativePtr, fArr);
    }

    public boolean videoEffectExist(String str) {
        if (isNULL()) {
            return false;
        }
        return nativeVideoEffectExist(this.mNativePtr, str);
    }

    public void removeEffect(XmsAudioFilter xmsAudioFilter) {
        if (isNULL() || xmsAudioFilter == null || xmsAudioFilter.isNULL()) {
            return;
        }
        nativeRemoveAudioEffect(this.mNativePtr, xmsAudioFilter.mNativePtr);
        xmsAudioFilter.mNativePtr = 0L;
    }
}
