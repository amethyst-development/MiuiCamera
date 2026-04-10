package com.xiaomi.milab.videosdk;

import android.graphics.Bitmap;
import android.util.Log;
import android.view.Surface;
import com.xiaomi.milab.videosdk.utils.Device;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class XmsTimeline extends XmsNativeObject {
    private static final String TAG = "XmsVideoClip";
    OnReleaseListener releaseListener = null;
    private HashMap<Long, XmsTrack> trackHashMap = new HashMap<>();

    private XmsTimeline() {
    }

    public static XmsTimeline createTimeline() {
        long jCreatTimeline = XmsContext.getInstance().creatTimeline();
        if (jCreatTimeline == 0) {
            return null;
        }
        XmsTimeline xmsTimeline = new XmsTimeline();
        xmsTimeline.mNativePtr = jCreatTimeline;
        return xmsTimeline;
    }

    private native long nativeAppendAudioTrack(long j10);

    private native long nativeAppendDecorateTrack(long j10);

    private native long nativeAppendVideoTrack(long j10);

    private native void nativeAttachSurface(long j10, Surface surface);

    private static native void nativeCreateRecordConsumer(long j10);

    private native void nativeDebug(long j10);

    private native void nativeExportGif(long j10, int i10, int i11, int i12, String str);

    private static native void nativeFeedPreview(long j10, int i10, int i11, int i12, int i13, int i14, boolean z4, boolean z7);

    private static native void nativeFlushPreview(long j10);

    private native long nativeGetAudioTrackByIndex(long j10, int i10);

    private native int nativeGetAudioTrackCount(long j10);

    private native long nativeGetDecorateTrackByIndex(long j10, int i10);

    private native int nativeGetDecorateTrackCount(long j10);

    private native long nativeGetDuration(long j10);

    private native long nativeGetLength(long j10);

    private native int nativeGetStatus(long j10);

    private native long nativeGetVideoTrackByIndex(long j10, int i10);

    private native int nativeGetVideoTrackCount(long j10);

    private native long nativeMixAudioTrack(long j10, int i10, int i11);

    private native long nativeMixVideoTrack(long j10, int i10, int i11, String str, String str2);

    private native void nativeReconnect(long j10);

    private native void nativeRemoveAudioTrack(long j10, long j11);

    private native void nativeRemoveDecorateTrack(long j10, long j11);

    private native void nativeRemoveVideoMixer(long j10, long j11);

    private native void nativeRemoveVideoTrack(long j10, long j11);

    private native void nativeResetInAndOut(long j10);

    private native void nativeResizeRenderBuffer(long j10, int i10);

    private native void nativeResizeRenderBuffer(long j10, int i10, int i11);

    private native boolean nativeSafeExit(long j10);

    private native void nativeSetForceSync(long j10, boolean z4);

    private native void nativeSetInAndOut(long j10, long j11, long j12, boolean z4);

    private native void nativeSetPreviewProfile(long j10, int i10, int i11, double d);

    private native void nativeSetProfile(long j10, int i10, int i11, double d);

    private static native void nativeStartPreview(long j10);

    private static native void nativeStartRecordPreview(long j10, String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, double d, int i21);

    private native void nativeStop(long j10);

    private static native void nativeStopPreview(long j10);

    private static native void nativeStopRecordPreview(long j10);

    private native void surfaceChanged(long j10, Surface surface, int i10, int i11);

    public XmsAudioTrack appendAudioTrack() {
        if (isNULL()) {
            return null;
        }
        XmsAudioTrack xmsAudioTrack = new XmsAudioTrack();
        long jNativeAppendAudioTrack = nativeAppendAudioTrack(this.mNativePtr);
        xmsAudioTrack.mNativePtr = jNativeAppendAudioTrack;
        this.trackHashMap.put(Long.valueOf(jNativeAppendAudioTrack), xmsAudioTrack);
        return xmsAudioTrack;
    }

    public XmsDecorateTrack appendDecorateTrack() {
        if (isNULL()) {
            return null;
        }
        long jNativeAppendDecorateTrack = nativeAppendDecorateTrack(this.mNativePtr);
        if (jNativeAppendDecorateTrack == 0) {
            return null;
        }
        XmsDecorateTrack xmsDecorateTrack = new XmsDecorateTrack();
        xmsDecorateTrack.mNativePtr = jNativeAppendDecorateTrack;
        this.trackHashMap.put(Long.valueOf(jNativeAppendDecorateTrack), xmsDecorateTrack);
        return xmsDecorateTrack;
    }

    public XmsVideoTrack appendVideoTrack() {
        if (isNULL()) {
            return null;
        }
        long jNativeAppendVideoTrack = nativeAppendVideoTrack(this.mNativePtr);
        if (jNativeAppendVideoTrack == 0) {
            return null;
        }
        XmsVideoTrack xmsVideoTrack = new XmsVideoTrack();
        xmsVideoTrack.mNativePtr = jNativeAppendVideoTrack;
        this.trackHashMap.put(Long.valueOf(jNativeAppendVideoTrack), xmsVideoTrack);
        return xmsVideoTrack;
    }

    public void attachSurface(Surface surface) {
        if (isNULL()) {
            return;
        }
        nativeAttachSurface(this.mNativePtr, surface);
    }

    public void clearMap() {
        Iterator<Map.Entry<Long, XmsTrack>> it = this.trackHashMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().clearMap();
        }
        this.trackHashMap.clear();
    }

    public void createRecordConsumer() {
        if (isNULL()) {
            return;
        }
        nativeCreateRecordConsumer(this.mNativePtr);
    }

    public void debug() {
        synchronized (XmsTimeline.class) {
            nativeDebug(this.mNativePtr);
        }
    }

    public void exportGif(String str, int i10, int i11, int i12) {
        if (isNULL()) {
            return;
        }
        nativeExportGif(this.mNativePtr, i10, i11, i12, str);
    }

    public void exportXml(String str) {
        if (isNULL()) {
            return;
        }
        nativeExportXml(this.mNativePtr, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void feedPreview(int i10, int i11, int i12, int i13, int i14, boolean z4, boolean z7) {
        if (isNULL()) {
            return;
        }
        nativeFeedPreview(this.mNativePtr, i10, i11, i12, i13, i14, z4, z7);
    }

    public void flushPreview() {
        if (isNULL()) {
            return;
        }
        nativeFlushPreview(this.mNativePtr);
    }

    public XmsAudioTrack getAudioTrack(int i10) {
        if (isNULL()) {
            return null;
        }
        long jNativeGetAudioTrackByIndex = nativeGetAudioTrackByIndex(this.mNativePtr, i10);
        if (jNativeGetAudioTrackByIndex == 0) {
            return null;
        }
        return (XmsAudioTrack) this.trackHashMap.get(Long.valueOf(jNativeGetAudioTrackByIndex));
    }

    public int getAudioTrackCount() {
        if (isNULL()) {
            return -1;
        }
        return nativeGetAudioTrackCount(this.mNativePtr);
    }

    public XmsDecorateTrack getDecorateTrack(int i10) {
        if (isNULL()) {
            return null;
        }
        long jNativeGetDecorateTrackByIndex = nativeGetDecorateTrackByIndex(this.mNativePtr, i10);
        if (jNativeGetDecorateTrackByIndex == 0) {
            return null;
        }
        return (XmsDecorateTrack) this.trackHashMap.get(Long.valueOf(jNativeGetDecorateTrackByIndex));
    }

    public int getDecorateTrackCount() {
        if (isNULL()) {
            return -1;
        }
        return nativeGetDecorateTrackCount(this.mNativePtr);
    }

    public long getDuration() {
        synchronized (XmsTimeline.class) {
            try {
                if (isNULL()) {
                    return -1L;
                }
                Log.i(TAG, "nativeGetLength :" + this.mNativePtr);
                return nativeGetDuration(this.mNativePtr);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public long getLength() {
        synchronized (XmsTimeline.class) {
            try {
                if (isNULL()) {
                    return -1L;
                }
                Log.i(TAG, "nativeGetLength :" + this.mNativePtr);
                return nativeGetLength(this.mNativePtr);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int getStatus() {
        if (isNULL()) {
            return -1;
        }
        return nativeGetStatus(this.mNativePtr);
    }

    public XmsVideoTrack getVideoTrack(int i10) {
        if (isNULL()) {
            return null;
        }
        long jNativeGetVideoTrackByIndex = nativeGetVideoTrackByIndex(this.mNativePtr, i10);
        if (jNativeGetVideoTrackByIndex == 0) {
            return null;
        }
        return (XmsVideoTrack) this.trackHashMap.get(Long.valueOf(jNativeGetVideoTrackByIndex));
    }

    public int getVideoTrackCount() {
        if (isNULL()) {
            return -1;
        }
        return nativeGetVideoTrackCount(this.mNativePtr);
    }

    public boolean isSafeExit() {
        if (isNULL()) {
            return true;
        }
        return nativeSafeExit(this.mNativePtr);
    }

    public XmsAudioMixer mixAudioTrack(int i10, int i11) {
        if (isNULL()) {
            return null;
        }
        long jNativeMixAudioTrack = nativeMixAudioTrack(this.mNativePtr, i10, i11);
        XmsAudioMixer xmsAudioMixer = new XmsAudioMixer();
        xmsAudioMixer.mNativePtr = jNativeMixAudioTrack;
        return xmsAudioMixer;
    }

    public XmsVideoMixer mixVideoTrack(int i10, int i11, String str, String str2) {
        if (isNULL()) {
            return null;
        }
        long jNativeMixVideoTrack = nativeMixVideoTrack(this.mNativePtr, i10, i11, str, str2);
        if (jNativeMixVideoTrack == 0) {
            return null;
        }
        XmsVideoMixer xmsVideoMixer = new XmsVideoMixer();
        xmsVideoMixer.mNativePtr = jNativeMixVideoTrack;
        return xmsVideoMixer;
    }

    public native void nativeExportXml(long j10, String str);

    public native void nativeSetCover(long j10, Bitmap bitmap);

    public void reconnect() {
        synchronized (XmsTimeline.class) {
            try {
                if (isNULL()) {
                    return;
                }
                nativeReconnect(this.mNativePtr);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void releaseAction() {
        OnReleaseListener onReleaseListener = this.releaseListener;
        if (onReleaseListener != null) {
            onReleaseListener.onRelease();
        }
    }

    public void removeAudioTrack(XmsAudioTrack xmsAudioTrack) {
        if (isNULL() || xmsAudioTrack == null) {
            return;
        }
        nativeRemoveAudioTrack(this.mNativePtr, xmsAudioTrack.mNativePtr);
        this.trackHashMap.remove(Long.valueOf(xmsAudioTrack.mNativePtr));
        xmsAudioTrack.mNativePtr = 0L;
    }

    public void removeDecorateTrack(XmsDecorateTrack xmsDecorateTrack) {
        if (isNULL() || xmsDecorateTrack == null) {
            return;
        }
        nativeRemoveDecorateTrack(this.mNativePtr, xmsDecorateTrack.mNativePtr);
        this.trackHashMap.remove(Long.valueOf(xmsDecorateTrack.mNativePtr));
        xmsDecorateTrack.mNativePtr = 0L;
    }

    public void removeVideoMixer(XmsVideoMixer xmsVideoMixer) {
        if (isNULL() || xmsVideoMixer == null) {
            return;
        }
        nativeRemoveVideoMixer(this.mNativePtr, xmsVideoMixer.mNativePtr);
        xmsVideoMixer.mNativePtr = 0L;
    }

    public void removeVideoTrack(XmsVideoTrack xmsVideoTrack) {
        if (isNULL() || xmsVideoTrack == null) {
            return;
        }
        nativeRemoveVideoTrack(this.mNativePtr, xmsVideoTrack.mNativePtr);
        this.trackHashMap.remove(Long.valueOf(xmsVideoTrack.mNativePtr));
        xmsVideoTrack.mNativePtr = 0L;
    }

    public void resetInAndOut() {
        if (isNULL()) {
            return;
        }
        nativeResetInAndOut(this.mNativePtr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void resizeRenderBuffer(int i10, int i11) {
        if (isNULL()) {
            return;
        }
        nativeResizeRenderBuffer(this.mNativePtr, i10, i11);
    }

    public void setAutoForceSync() {
        if (!Device.isMTKPlatform()) {
            Log.d(TAG, "qcom platform ignore force sync");
        } else {
            Log.d(TAG, "mtk platform force sync");
            setForceSync(true);
        }
    }

    public void setCover(Bitmap bitmap) {
        if (isNULL()) {
            return;
        }
        nativeSetCover(this.mNativePtr, bitmap);
    }

    public void setForceSync(boolean z4) {
        if (isNULL()) {
            return;
        }
        nativeSetForceSync(this.mNativePtr, z4);
    }

    public void setInAndOut(long j10, long j11, boolean z4) {
        if (isNULL()) {
            return;
        }
        nativeSetInAndOut(this.mNativePtr, j10, j11, z4);
    }

    public void setPreviewProfile(int i10, int i11, double d) {
        if (isNULL()) {
            return;
        }
        nativeSetPreviewProfile(this.mNativePtr, i10, i11, d);
    }

    public void setProfile(int i10, int i11, double d) {
        if (isNULL()) {
            return;
        }
        nativeSetProfile(this.mNativePtr, i10, i11, d);
    }

    public void setReleaseListener(OnReleaseListener onReleaseListener) {
        this.releaseListener = onReleaseListener;
    }

    public void startPreview() {
        if (isNULL()) {
            return;
        }
        nativeStartPreview(this.mNativePtr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void startRecordPreview(String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        if (isNULL()) {
            return;
        }
        nativeStartRecordPreview(this.mNativePtr, str, i10, i11, i12, i13, i14, i15, i16, i17, i18, 0, 1, 1.0d, 0);
    }

    public void stop() {
        synchronized (XmsTimeline.class) {
            try {
                if (isNULL()) {
                    return;
                }
                nativeStop(this.mNativePtr);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void stopPreview() {
        if (isNULL()) {
            return;
        }
        nativeStopPreview(this.mNativePtr);
    }

    public void stopPreviewRecording() {
        if (isNULL()) {
            return;
        }
        nativeStopRecordPreview(this.mNativePtr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void surfaceChanged(Surface surface, int i10, int i11) {
        surfaceChanged(this.mNativePtr, surface, i10, i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void updateRender() {
        updateRender(this.mNativePtr);
    }

    public native void updateRender(long j10);

    public void feedPreview(int i10, int i11, int i12, int i13, int i14, boolean z4) {
        if (isNULL()) {
            return;
        }
        nativeFeedPreview(this.mNativePtr, i10, i11, i12, i13, i14, z4, false);
    }

    public void resizeRenderBuffer(int i10) {
        if (isNULL()) {
            return;
        }
        nativeResizeRenderBuffer(this.mNativePtr, i10);
    }

    public void startRecordPreview(String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, double d, int i21) {
        if (isNULL()) {
            return;
        }
        nativeStartRecordPreview(this.mNativePtr, str, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, d, i21);
    }
}
