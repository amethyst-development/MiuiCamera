package com.xiaomi.milab.videosdk;

import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class XmsTrack extends XmsNativeObject {
    protected HashMap<Long, XmsClip> clipHashMap = new HashMap<>();
    protected HashMap<Long, XmsVideoTransition> videoTransitionHashMap = new HashMap<>();
    protected HashMap<Long, XmsAudioTransition> audioTransitionHashMap = new HashMap<>();

    private native long nativeGetClipStartPos(long j10, int i10);

    private native long nativeGetDuration(long j10);

    private native long nativeGetLength(long j10);

    private native int nativeGetTrackIndex(long j10);

    private native void nativeSetDuration(long j10, long j11);

    public void clearMap() {
        this.clipHashMap.clear();
        this.videoTransitionHashMap.clear();
        this.audioTransitionHashMap.clear();
    }

    public long getClipStartPos(int i10) {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetClipStartPos(this.mNativePtr, i10);
    }

    public long getDuration() {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetDuration(this.mNativePtr);
    }

    public long getLength() {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetLength(this.mNativePtr);
    }

    public int getTrackIndex() {
        if (isNULL()) {
            return -1;
        }
        return nativeGetTrackIndex(this.mNativePtr);
    }

    public void setDurtion(long j10) {
        if (isNULL()) {
            return;
        }
        nativeSetDuration(this.mNativePtr, j10);
    }
}
