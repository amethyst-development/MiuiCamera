package com.xiaomi.milab.videosdk;

/* JADX INFO: loaded from: classes6.dex */
public class XmsAudioTrack extends XmsTrack {
    private native long nativeAddAudioEffect(long j10, String str, String str2);

    private native long nativeAppendAudioClip(long j10, String str);

    private native long nativeAppendAudioClipInAndOut(long j10, String str, long j11, long j12);

    private native long nativeAppendAudioClipWithFps(long j10, String str, double d);

    private native long nativeAppendPreviewAudioClipWithFps(long j10, String str, double d);

    private native long nativeAppendRecorderClipWithFps(long j10, double d);

    private native long nativeGetAudioClipByIndex(long j10, int i10);

    private native int nativeGetCount(long j10);

    private native long nativeGetFirstAudioClip(long j10);

    private native long nativeGetNextAudioClip(long j10, int i10);

    private native int nativeGetNextClipIndex(long j10, int i10);

    private native void nativeMoveClip(long j10, int i10, int i11);

    private native void nativeRemoveAllAudioEffect(long j10);

    private native void nativeRemoveAllClips(long j10);

    private native int nativeRemoveAudioClip(long j10, long j11);

    private native void nativeRemoveAudioTransition(long j10, long j11);

    private native long nativeSetAudioTransition(long j10, int i10, long j11, String str, String str2);

    public XmsAudioFilter addAudioEffect(String str, String str2) {
        if (isNULL()) {
            return null;
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        long jNativeAddAudioEffect = nativeAddAudioEffect(this.mNativePtr, str, str2);
        if (jNativeAddAudioEffect == 0) {
            return null;
        }
        XmsAudioFilter xmsAudioFilter = new XmsAudioFilter();
        xmsAudioFilter.mNativePtr = jNativeAddAudioEffect;
        return xmsAudioFilter;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XmsAudioClip appendAudioClip(String str) {
        if (isNULL() || str == null || str.isEmpty()) {
            return null;
        }
        long jNativeAppendAudioClip = nativeAppendAudioClip(this.mNativePtr, str);
        if (jNativeAppendAudioClip == 0) {
            return null;
        }
        XmsAudioClip xmsAudioClip = new XmsAudioClip(this);
        xmsAudioClip.mNativePtr = jNativeAppendAudioClip;
        this.clipHashMap.put(Long.valueOf(jNativeAppendAudioClip), xmsAudioClip);
        return xmsAudioClip;
    }

    public XmsAudioClip appendAudioClipWithFps(String str, double d) {
        if (isNULL() || str == null || str.isEmpty()) {
            return null;
        }
        long jNativeAppendAudioClipWithFps = nativeAppendAudioClipWithFps(this.mNativePtr, str, d);
        if (jNativeAppendAudioClipWithFps == 0) {
            return null;
        }
        XmsAudioClip xmsAudioClip = new XmsAudioClip(this);
        xmsAudioClip.mNativePtr = jNativeAppendAudioClipWithFps;
        this.clipHashMap.put(Long.valueOf(jNativeAppendAudioClipWithFps), xmsAudioClip);
        return xmsAudioClip;
    }

    public XmsAudioClip appendPreviewAudioClipWithFps(String str, double d) {
        if (isNULL() || str == null || str.isEmpty()) {
            return null;
        }
        long jNativeAppendPreviewAudioClipWithFps = nativeAppendPreviewAudioClipWithFps(this.mNativePtr, str, d);
        if (jNativeAppendPreviewAudioClipWithFps == 0) {
            return null;
        }
        XmsAudioClip xmsAudioClip = new XmsAudioClip(this);
        xmsAudioClip.mNativePtr = jNativeAppendPreviewAudioClipWithFps;
        this.clipHashMap.put(Long.valueOf(jNativeAppendPreviewAudioClipWithFps), xmsAudioClip);
        return xmsAudioClip;
    }

    public XmsAudioClip appendRecorderClipWithFps(double d) {
        if (isNULL()) {
            return null;
        }
        long jNativeAppendRecorderClipWithFps = nativeAppendRecorderClipWithFps(this.mNativePtr, d);
        if (jNativeAppendRecorderClipWithFps == 0) {
            return null;
        }
        XmsAudioClip xmsAudioClip = new XmsAudioClip(this);
        xmsAudioClip.mNativePtr = jNativeAppendRecorderClipWithFps;
        this.clipHashMap.put(Long.valueOf(jNativeAppendRecorderClipWithFps), xmsAudioClip);
        return xmsAudioClip;
    }

    public XmsAudioClip getAudioClip(int i10) {
        if (isNULL()) {
            return null;
        }
        long jNativeGetAudioClipByIndex = nativeGetAudioClipByIndex(this.mNativePtr, i10);
        if (jNativeGetAudioClipByIndex == 0) {
            return null;
        }
        XmsAudioClip xmsAudioClip = (XmsAudioClip) this.clipHashMap.get(Long.valueOf(jNativeGetAudioClipByIndex));
        if (xmsAudioClip != null) {
            return xmsAudioClip;
        }
        XmsAudioClip xmsAudioClip2 = new XmsAudioClip(this);
        xmsAudioClip2.mNativePtr = jNativeGetAudioClipByIndex;
        this.clipHashMap.put(Long.valueOf(jNativeGetAudioClipByIndex), xmsAudioClip2);
        return xmsAudioClip2;
    }

    public int getCount() {
        if (isNULL()) {
            return -1;
        }
        return nativeGetCount(this.mNativePtr);
    }

    public XmsAudioClip getFirstAudioClip() {
        if (isNULL()) {
            return null;
        }
        long jNativeGetFirstAudioClip = nativeGetFirstAudioClip(this.mNativePtr);
        if (jNativeGetFirstAudioClip == 0) {
            return null;
        }
        return (XmsAudioClip) this.clipHashMap.get(Long.valueOf(jNativeGetFirstAudioClip));
    }

    public XmsAudioClip getNextAudioClip(int i10) {
        if (isNULL()) {
            return null;
        }
        long jNativeGetNextAudioClip = nativeGetNextAudioClip(this.mNativePtr, i10);
        if (jNativeGetNextAudioClip == 0) {
            return null;
        }
        return (XmsAudioClip) this.clipHashMap.get(Long.valueOf(jNativeGetNextAudioClip));
    }

    public int getNextClipIndex(int i10) {
        if (isNULL()) {
            return -1;
        }
        return nativeGetNextClipIndex(this.mNativePtr, i10);
    }

    public void moveClip(int i10, int i11) {
        if (isNULL()) {
            return;
        }
        nativeMoveClip(this.mNativePtr, i10, i11);
    }

    public void removeAllAudioEffect() {
        if (isNULL()) {
            return;
        }
        nativeRemoveAllAudioEffect(this.mNativePtr);
    }

    public void removeAllClips() {
        if (isNULL()) {
            return;
        }
        nativeRemoveAllClips(this.mNativePtr);
        this.clipHashMap.clear();
    }

    public int removeAudioClip(XmsAudioClip xmsAudioClip) {
        if (isNULL() || xmsAudioClip == null || xmsAudioClip.isNULL()) {
            return -6;
        }
        int iNativeRemoveAudioClip = nativeRemoveAudioClip(this.mNativePtr, xmsAudioClip.mNativePtr);
        if (iNativeRemoveAudioClip == 0) {
            this.clipHashMap.remove(Long.valueOf(xmsAudioClip.mNativePtr));
            xmsAudioClip.mNativePtr = 0L;
        }
        return iNativeRemoveAudioClip;
    }

    public void removeAudioTransition(XmsAudioTransition xmsAudioTransition) {
        if (isNULL() || xmsAudioTransition == null || xmsAudioTransition.isNULL()) {
            return;
        }
        nativeRemoveAudioTransition(this.mNativePtr, xmsAudioTransition.mNativePtr);
        this.audioTransitionHashMap.remove(Long.valueOf(xmsAudioTransition.mNativePtr));
        xmsAudioTransition.mNativePtr = 0L;
    }

    public XmsAudioTransition setAudioTransition(int i10, long j10, String str, String str2) {
        if (isNULL()) {
            return null;
        }
        long jNativeSetAudioTransition = nativeSetAudioTransition(this.mNativePtr, i10, j10, str == null ? "" : str, str2 == null ? "" : str2);
        if (jNativeSetAudioTransition == 0) {
            return null;
        }
        XmsAudioTransition xmsAudioTransition = new XmsAudioTransition(this);
        xmsAudioTransition.mNativePtr = jNativeSetAudioTransition;
        this.audioTransitionHashMap.put(Long.valueOf(jNativeSetAudioTransition), xmsAudioTransition);
        return xmsAudioTransition;
    }

    public XmsAudioClip appendAudioClip(String str, long j10, long j11) {
        if (isNULL() || str == null || str.isEmpty()) {
            return null;
        }
        long jNativeAppendAudioClipInAndOut = nativeAppendAudioClipInAndOut(this.mNativePtr, str, j10, j11);
        if (jNativeAppendAudioClipInAndOut == 0) {
            return null;
        }
        XmsAudioClip xmsAudioClip = new XmsAudioClip(this);
        xmsAudioClip.mNativePtr = jNativeAppendAudioClipInAndOut;
        this.clipHashMap.put(Long.valueOf(jNativeAppendAudioClipInAndOut), xmsAudioClip);
        return xmsAudioClip;
    }
}
