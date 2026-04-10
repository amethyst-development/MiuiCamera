package com.xiaomi.milab.videosdk;

import android.graphics.Bitmap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class XmsVideoTrack extends XmsTrack {
    private native long nativeAddAudioEffect(long j10, String str, String str2);

    private native long nativeAddVideoEffect(long j10, String str, String str2);

    private native long nativeAppendPreviewClip(long j10, int i10, int i11, float[] fArr);

    private native long nativeAppendSeqFrameClip(long j10, String str);

    private native long nativeAppendVideoClip(long j10, String str);

    private native long nativeAppendVideoClipByAndroidBitmap(long j10, Bitmap bitmap);

    private native long nativeAppendVideoClipInAndOut(long j10, String str, long j11, long j12);

    private native long nativeAppendVideoClipInAndOutWithSpeed(long j10, String str, double d, long j11, long j12);

    private native ClipInfo nativeDebugVideoClipInfo(long j10, int i10);

    private native int nativeDecorationRemoveClip(long j10, long j11);

    private native long nativeGetClipStartPos(long j10, int i10);

    private native int nativeGetCount(long j10);

    private native long nativeGetCurrentClip(long j10, long j11);

    private native long nativeGetFirstVideoClip(long j10);

    private native int nativeGetNextClipIndex(long j10, int i10);

    private native long nativeGetNextVideoClip(long j10, int i10);

    private native long nativeGetPreVideoClip(long j10, int i10);

    private native long nativeGetVideoClipByIndex(long j10, int i10);

    private native ClipInfo nativeGetVideoClipInfo(long j10, int i10);

    private native long nativeGetVideoTrackDuration(long j10);

    private native long nativeGetVideoTrackLength(long j10);

    private native long nativeInsertDecorationClip(long j10, String str, long j11, long j12);

    private native long nativeInsertDecorationClipByAndroidBitmap(long j10, Bitmap bitmap, long j11, long j12);

    private native long nativeInsertSeqFrameClip(long j10, String str, long j11, long j12);

    private native long nativeInsertVideoClip(long j10, int i10, String str);

    private native int nativeMoveClip(long j10, int i10, int i11);

    private native void nativeRemoveAllAudioEffect(long j10);

    private native void nativeRemoveAllAudioTransition(long j10);

    private native void nativeRemoveAllClips(long j10);

    private native void nativeRemoveAllVideoEffect(long j10);

    private native void nativeRemoveAllVideoTransition(long j10);

    private native void nativeRemoveAudioTransition(long j10, long j11);

    private native int nativeRemoveClip(long j10, long j11);

    private native int nativeRemoveVideoEffectByName(long j10, String str);

    private native void nativeRemoveVideoTransition(long j10, long j11);

    private native long nativeSetAudioTransition(long j10, int i10, long j11, String str, String str2);

    private native long nativeSetVideoTransition(long j10, int i10, long j11, String str, String str2);

    private native int nativeSplitClip(long j10, int i10, long j11);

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

    public XmsVideoFilter addVideoEffect(String str, String str2) {
        if (isNULL()) {
            return null;
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        long jNativeAddVideoEffect = nativeAddVideoEffect(this.mNativePtr, str, str2);
        if (jNativeAddVideoEffect == 0) {
            return null;
        }
        XmsVideoFilter xmsVideoFilter = new XmsVideoFilter();
        xmsVideoFilter.mNativePtr = jNativeAddVideoEffect;
        return xmsVideoFilter;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XmsVideoClip appendPreviewClip(int i10, float[] fArr) {
        return appendPreviewClip(i10, true, fArr);
    }

    public XmsVideoClip appendSeqFrameClip(String str) {
        if (isNULL() || str == null || str.isEmpty()) {
            return null;
        }
        long jNativeAppendSeqFrameClip = nativeAppendSeqFrameClip(this.mNativePtr, str);
        if (jNativeAppendSeqFrameClip == 0) {
            return null;
        }
        XmsVideoClip xmsVideoClip = new XmsVideoClip(this);
        xmsVideoClip.mNativePtr = jNativeAppendSeqFrameClip;
        this.clipHashMap.put(Long.valueOf(jNativeAppendSeqFrameClip), xmsVideoClip);
        return xmsVideoClip;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XmsVideoClip appendVideoClip(String str) {
        if (isNULL() || str == null || str.isEmpty()) {
            return null;
        }
        synchronized (XmsVideoTrack.class) {
            try {
                long jNativeAppendVideoClip = nativeAppendVideoClip(this.mNativePtr, str);
                if (jNativeAppendVideoClip == 0) {
                    return null;
                }
                XmsVideoClip xmsVideoClip = new XmsVideoClip(this);
                xmsVideoClip.mNativePtr = jNativeAppendVideoClip;
                this.clipHashMap.put(Long.valueOf(jNativeAppendVideoClip), xmsVideoClip);
                return xmsVideoClip;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public XmsVideoClip appendVideoClipWithSpeed(String str, double d, long j10, long j11) {
        if (isNULL() || str == null || str.isEmpty()) {
            return null;
        }
        long jNativeAppendVideoClipInAndOutWithSpeed = nativeAppendVideoClipInAndOutWithSpeed(this.mNativePtr, str, d, j10, j11);
        if (jNativeAppendVideoClipInAndOutWithSpeed == 0) {
            return null;
        }
        XmsVideoClip xmsVideoClip = new XmsVideoClip(this);
        xmsVideoClip.mNativePtr = jNativeAppendVideoClipInAndOutWithSpeed;
        this.clipHashMap.put(Long.valueOf(jNativeAppendVideoClipInAndOutWithSpeed), xmsVideoClip);
        return xmsVideoClip;
    }

    public ClipInfo debugClipInfo(int i10) {
        if (isNULL()) {
            return null;
        }
        return nativeDebugVideoClipInfo(this.mNativePtr, i10);
    }

    @Override // com.xiaomi.milab.videosdk.XmsTrack
    public long getClipStartPos(int i10) {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetClipStartPos(this.mNativePtr, i10);
    }

    public int getCount() {
        if (isNULL()) {
            return -1;
        }
        return nativeGetCount(this.mNativePtr);
    }

    public XmsVideoClip getCurrentClip(long j10) {
        if (isNULL()) {
            return null;
        }
        long jNativeGetCurrentClip = nativeGetCurrentClip(this.mNativePtr, j10);
        XmsVideoClip xmsVideoClip = (XmsVideoClip) this.clipHashMap.get(Long.valueOf(jNativeGetCurrentClip));
        if (xmsVideoClip != null) {
            return xmsVideoClip;
        }
        XmsVideoClip xmsVideoClip2 = new XmsVideoClip(this);
        xmsVideoClip2.mNativePtr = jNativeGetCurrentClip;
        this.clipHashMap.put(Long.valueOf(jNativeGetCurrentClip), xmsVideoClip2);
        return xmsVideoClip2;
    }

    @Override // com.xiaomi.milab.videosdk.XmsTrack
    public long getDuration() {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetVideoTrackDuration(this.mNativePtr);
    }

    public XmsVideoClip getFirstVideoClip() {
        if (isNULL()) {
            return null;
        }
        long jNativeGetFirstVideoClip = nativeGetFirstVideoClip(this.mNativePtr);
        if (jNativeGetFirstVideoClip == 0) {
            return null;
        }
        XmsVideoClip xmsVideoClip = (XmsVideoClip) this.clipHashMap.get(Long.valueOf(jNativeGetFirstVideoClip));
        if (xmsVideoClip != null) {
            return xmsVideoClip;
        }
        XmsVideoClip xmsVideoClip2 = new XmsVideoClip(this);
        xmsVideoClip2.mNativePtr = jNativeGetFirstVideoClip;
        this.clipHashMap.put(Long.valueOf(jNativeGetFirstVideoClip), xmsVideoClip2);
        return xmsVideoClip2;
    }

    @Override // com.xiaomi.milab.videosdk.XmsTrack
    public long getLength() {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetVideoTrackLength(this.mNativePtr);
    }

    public int getNextClipIndex(int i10) {
        if (isNULL()) {
            return -1;
        }
        return nativeGetNextClipIndex(this.mNativePtr, i10);
    }

    public XmsVideoClip getNextVideoClip(int i10) {
        if (isNULL()) {
            return null;
        }
        long jNativeGetNextVideoClip = nativeGetNextVideoClip(this.mNativePtr, i10);
        if (jNativeGetNextVideoClip == 0) {
            return null;
        }
        XmsVideoClip xmsVideoClip = (XmsVideoClip) this.clipHashMap.get(Long.valueOf(jNativeGetNextVideoClip));
        if (xmsVideoClip != null) {
            return xmsVideoClip;
        }
        XmsVideoClip xmsVideoClip2 = new XmsVideoClip(this);
        xmsVideoClip2.mNativePtr = jNativeGetNextVideoClip;
        this.clipHashMap.put(Long.valueOf(jNativeGetNextVideoClip), xmsVideoClip2);
        return xmsVideoClip2;
    }

    public XmsVideoClip getPreVideoClip(int i10) {
        if (isNULL()) {
            return null;
        }
        long jNativeGetPreVideoClip = nativeGetPreVideoClip(this.mNativePtr, i10);
        if (jNativeGetPreVideoClip == 0) {
            return null;
        }
        XmsVideoClip xmsVideoClip = (XmsVideoClip) this.clipHashMap.get(Long.valueOf(jNativeGetPreVideoClip));
        if (xmsVideoClip != null) {
            return xmsVideoClip;
        }
        XmsVideoClip xmsVideoClip2 = new XmsVideoClip(this);
        xmsVideoClip2.mNativePtr = jNativeGetPreVideoClip;
        this.clipHashMap.put(Long.valueOf(jNativeGetPreVideoClip), xmsVideoClip2);
        return xmsVideoClip2;
    }

    public XmsVideoClip getVideoClip(int i10) {
        if (isNULL()) {
            return null;
        }
        long jNativeGetVideoClipByIndex = nativeGetVideoClipByIndex(this.mNativePtr, i10);
        if (jNativeGetVideoClipByIndex == 0) {
            return null;
        }
        XmsVideoClip xmsVideoClip = (XmsVideoClip) this.clipHashMap.get(Long.valueOf(jNativeGetVideoClipByIndex));
        if (xmsVideoClip != null) {
            return xmsVideoClip;
        }
        XmsVideoClip xmsVideoClip2 = new XmsVideoClip(this);
        xmsVideoClip2.mNativePtr = jNativeGetVideoClipByIndex;
        this.clipHashMap.put(Long.valueOf(jNativeGetVideoClipByIndex), xmsVideoClip2);
        return xmsVideoClip2;
    }

    public ClipInfo getVideoClipInfo(int i10) {
        if (isNULL()) {
            return null;
        }
        return nativeGetVideoClipInfo(this.mNativePtr, i10);
    }

    public XmsVideoClip insertClip(int i10, String str) {
        if (isNULL() || str == null || str.isEmpty()) {
            return null;
        }
        long jNativeInsertVideoClip = nativeInsertVideoClip(this.mNativePtr, i10, str);
        if (jNativeInsertVideoClip == 0) {
            return null;
        }
        XmsVideoClip xmsVideoClip = new XmsVideoClip(this);
        xmsVideoClip.mNativePtr = jNativeInsertVideoClip;
        this.clipHashMap.put(Long.valueOf(jNativeInsertVideoClip), xmsVideoClip);
        return xmsVideoClip;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XmsVideoClip insertDecorationClip(Bitmap bitmap, long j10, long j11) {
        if (isNULL() || bitmap == null) {
            return null;
        }
        long jNativeInsertDecorationClipByAndroidBitmap = nativeInsertDecorationClipByAndroidBitmap(this.mNativePtr, bitmap, j10, j11);
        if (jNativeInsertDecorationClipByAndroidBitmap == 0) {
            return null;
        }
        XmsVideoClip xmsVideoClip = new XmsVideoClip(this);
        xmsVideoClip.mNativePtr = jNativeInsertDecorationClipByAndroidBitmap;
        this.clipHashMap.put(Long.valueOf(jNativeInsertDecorationClipByAndroidBitmap), xmsVideoClip);
        return xmsVideoClip;
    }

    public XmsVideoClip insertSeqframeClip(String str, long j10, long j11) {
        if (isNULL() || str == null || str.isEmpty()) {
            return null;
        }
        long jNativeInsertSeqFrameClip = nativeInsertSeqFrameClip(this.mNativePtr, str, j10, j11);
        if (jNativeInsertSeqFrameClip == 0) {
            return null;
        }
        XmsVideoClip xmsVideoClip = new XmsVideoClip(this);
        xmsVideoClip.mNativePtr = jNativeInsertSeqFrameClip;
        this.clipHashMap.put(Long.valueOf(jNativeInsertSeqFrameClip), xmsVideoClip);
        return xmsVideoClip;
    }

    public int moveClip(int i10, int i11) {
        if (isNULL()) {
            return -6;
        }
        return nativeMoveClip(this.mNativePtr, i10, i11);
    }

    public void removeAllAudioEffect() {
        if (isNULL()) {
            return;
        }
        nativeRemoveAllAudioEffect(this.mNativePtr);
    }

    public void removeAllAudioTransition() {
        if (isNULL()) {
            return;
        }
        nativeRemoveAllAudioTransition(this.mNativePtr);
        this.audioTransitionHashMap.clear();
    }

    public void removeAllClips() {
        if (isNULL()) {
            return;
        }
        nativeRemoveAllClips(this.mNativePtr);
        for (Map.Entry<Long, XmsClip> entry : this.clipHashMap.entrySet()) {
        }
        this.clipHashMap.clear();
    }

    public void removeAllVideoEffect() {
        if (isNULL()) {
            return;
        }
        nativeRemoveAllVideoEffect(this.mNativePtr);
    }

    public void removeAllVideoTransition() {
        if (isNULL()) {
            return;
        }
        nativeRemoveAllVideoTransition(this.mNativePtr);
        this.videoTransitionHashMap.clear();
    }

    public void removeAudioTransition(XmsAudioTransition xmsAudioTransition) {
        if (isNULL() || xmsAudioTransition == null || xmsAudioTransition.isNULL()) {
            return;
        }
        nativeRemoveAudioTransition(this.mNativePtr, xmsAudioTransition.mNativePtr);
        this.audioTransitionHashMap.remove(Long.valueOf(xmsAudioTransition.mNativePtr), xmsAudioTransition);
        xmsAudioTransition.mNativePtr = 0L;
    }

    public int removeClip(XmsVideoClip xmsVideoClip) {
        if (isNULL() || xmsVideoClip == null || xmsVideoClip.isNULL()) {
            return -6;
        }
        int iNativeRemoveClip = nativeRemoveClip(this.mNativePtr, xmsVideoClip.mNativePtr);
        if (iNativeRemoveClip == 0) {
            this.clipHashMap.remove(Long.valueOf(xmsVideoClip.mNativePtr));
            xmsVideoClip.mNativePtr = 0L;
        }
        return iNativeRemoveClip;
    }

    public int removeDecorationClip(XmsVideoClip xmsVideoClip) {
        if (isNULL() || xmsVideoClip == null || xmsVideoClip.isNULL()) {
            return -6;
        }
        int iNativeDecorationRemoveClip = nativeDecorationRemoveClip(this.mNativePtr, xmsVideoClip.mNativePtr);
        if (iNativeDecorationRemoveClip == 0) {
            this.clipHashMap.remove(Long.valueOf(xmsVideoClip.mNativePtr));
            xmsVideoClip.mNativePtr = 0L;
        }
        return iNativeDecorationRemoveClip;
    }

    public void removeVideoEffectByName(String str) {
        if (isNULL()) {
            return;
        }
        nativeRemoveVideoEffectByName(this.mNativePtr, str);
    }

    public void removeVideoTransition(XmsVideoTransition xmsVideoTransition) {
        if (isNULL() || xmsVideoTransition == null || xmsVideoTransition.isNULL()) {
            return;
        }
        nativeRemoveVideoTransition(this.mNativePtr, xmsVideoTransition.mNativePtr);
        this.videoTransitionHashMap.remove(Long.valueOf(xmsVideoTransition.mNativePtr));
        xmsVideoTransition.mNativePtr = 0L;
    }

    public XmsAudioTransition setAudioTransition(int i10, long j10, String str, String str2) {
        if (isNULL()) {
            return null;
        }
        long jNativeSetAudioTransition = nativeSetAudioTransition(this.mNativePtr, i10, j10, str, str2);
        if (jNativeSetAudioTransition == 0) {
            return null;
        }
        XmsAudioTransition xmsAudioTransition = new XmsAudioTransition(this);
        xmsAudioTransition.mNativePtr = jNativeSetAudioTransition;
        this.audioTransitionHashMap.put(Long.valueOf(jNativeSetAudioTransition), xmsAudioTransition);
        return xmsAudioTransition;
    }

    public XmsVideoTransition setVideoTransition(int i10, long j10, String str, String str2) {
        String str3;
        String str4;
        if (isNULL()) {
            return null;
        }
        if (str == null || str2 == null) {
            str3 = "";
            str4 = str3;
        } else {
            str3 = str;
            str4 = str2;
        }
        long jNativeSetVideoTransition = nativeSetVideoTransition(this.mNativePtr, i10, j10, str3, str4);
        if (jNativeSetVideoTransition == 0) {
            return null;
        }
        XmsVideoTransition xmsVideoTransition = new XmsVideoTransition(this);
        xmsVideoTransition.mNativePtr = jNativeSetVideoTransition;
        this.videoTransitionHashMap.put(Long.valueOf(jNativeSetVideoTransition), xmsVideoTransition);
        return xmsVideoTransition;
    }

    public int splitClip(int i10, long j10) {
        if (isNULL()) {
            return -6;
        }
        return nativeSplitClip(this.mNativePtr, i10, j10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XmsVideoClip appendPreviewClip(int i10, boolean z4, float[] fArr) {
        if (isNULL()) {
            return null;
        }
        long jNativeAppendPreviewClip = nativeAppendPreviewClip(this.mNativePtr, i10, z4 ? 1 : 0, fArr);
        XmsVideoClip xmsVideoClip = new XmsVideoClip(this);
        xmsVideoClip.mNativePtr = jNativeAppendPreviewClip;
        this.clipHashMap.put(Long.valueOf(jNativeAppendPreviewClip), xmsVideoClip);
        return xmsVideoClip;
    }

    public XmsVideoClip insertDecorationClip(String str, long j10, long j11) {
        if (isNULL() || str == null || str.isEmpty()) {
            return null;
        }
        long jNativeInsertDecorationClip = nativeInsertDecorationClip(this.mNativePtr, str, j10, j11);
        if (jNativeInsertDecorationClip == 0) {
            return null;
        }
        XmsVideoClip xmsVideoClip = new XmsVideoClip(this);
        xmsVideoClip.mNativePtr = jNativeInsertDecorationClip;
        this.clipHashMap.put(Long.valueOf(jNativeInsertDecorationClip), xmsVideoClip);
        return xmsVideoClip;
    }

    public XmsVideoClip appendVideoClip(String str, long j10, long j11) {
        if (isNULL() || str == null || str.isEmpty()) {
            return null;
        }
        long jNativeAppendVideoClipInAndOut = nativeAppendVideoClipInAndOut(this.mNativePtr, str, j10, j11);
        if (jNativeAppendVideoClipInAndOut == 0) {
            return null;
        }
        XmsVideoClip xmsVideoClip = new XmsVideoClip(this);
        xmsVideoClip.mNativePtr = jNativeAppendVideoClipInAndOut;
        this.clipHashMap.put(Long.valueOf(jNativeAppendVideoClipInAndOut), xmsVideoClip);
        return xmsVideoClip;
    }

    public XmsVideoClip appendVideoClip(Bitmap bitmap) {
        if (isNULL() || bitmap == null) {
            return null;
        }
        long jNativeAppendVideoClipByAndroidBitmap = nativeAppendVideoClipByAndroidBitmap(this.mNativePtr, bitmap);
        if (jNativeAppendVideoClipByAndroidBitmap == 0) {
            return null;
        }
        XmsVideoClip xmsVideoClip = new XmsVideoClip(this);
        xmsVideoClip.mNativePtr = jNativeAppendVideoClipByAndroidBitmap;
        this.clipHashMap.put(Long.valueOf(jNativeAppendVideoClipByAndroidBitmap), xmsVideoClip);
        return xmsVideoClip;
    }
}
