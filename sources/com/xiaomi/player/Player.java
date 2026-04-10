package com.xiaomi.player;

import android.view.Surface;
import com.xiaomi.player.datastruct.VideoSize;

/* JADX INFO: loaded from: classes6.dex */
public class Player {
    private native long GetCurrentStreamPositionJni();

    private native void addFlashFilterJni(int i10);

    private native void addGrayscaleFilterJni();

    private native void addMotionFlowFilterJni();

    private native void addPngMixFilterJni(String str, float f10, float f11, float f12, float f13);

    private native void addRecordingSessionJni(long j10);

    private native void addShakeFilterJni();

    private native void addSlowDownFilterJni();

    private native void addSobelEdgeDetectionFilterJni();

    private native void addSoulFilterJni();

    private native void addVideoMapFilterJni(String str, String str2, String str3);

    private native long bufferTimeMaxJni();

    private static native int cancelCompressingMP4FileJni(String str);

    private static native int compressMP4FileJni(String str, String str2, long j10);

    private native long constructPlayerJni(String str, int i10, long j10);

    private native long currentPlaybackTimeJni();

    private native String debugReportJni();

    private native void destructPlayerJni();

    private native long durationJni();

    private native void enableVideoFilterJni(boolean z4);

    private native long getAudioTransferJni();

    private native long getCurrentAudioTimestampJni();

    private native long getCurrentCachePositionJni();

    private native long getStreamIdJni();

    private native long getTimestampOfCurrentVideoFrameJni();

    private native boolean isPausedJni();

    private native void muteAudioJni();

    private native void pauseCacheThreadOtherJni(String str);

    private native void pauseCacheThreadUriAllJni();

    private native void pauseCacheThreadUriJni(String str);

    private native void pauseJni();

    private native int playbackStateJni();

    private native void redrawJni();

    private native boolean reloadJni(String str, boolean z4);

    private native void removeRecordingSessionJni(long j10);

    private native boolean resumeJni();

    private native boolean seekToJni(long j10, int i10);

    private native void setAllFileSizeJni(long j10);

    private native void setBufferTimeMaxJni(long j10);

    private native void setCachePathJni(String str);

    private native void setCacheSizeJni(long j10);

    private native void setCacheSpeedJni(long j10);

    private native void setEnableCacheTypeJni(int i10);

    private native void setFrameLoopJni(boolean z4);

    private native void setGravityJni(int i10, int i11, int i12);

    private native void setIpListJni(String[] strArr);

    private native void setLocalCacheJni(String str, long j10);

    private native void setResolveDnsJni(boolean z4);

    private native void setSpeakerJni(boolean z4);

    private native void setSpeakerVolumeJni(float f10);

    private native boolean setSpeedRatioJni(double d);

    private native void setUserIdandClienIpJni(String str, String str2);

    private native void setVideoFilterIntensityJni(float f10);

    private native void setVideoFilterJni(String str);

    private native void setVideoSurfaceJni(Surface surface);

    private native void setWifiStatusJni(boolean z4);

    private native void shiftUpJni(float f10, float f11, float f12, float f13, float f14);

    private native void startCacheUriAllJni();

    private native void startCacheUriJni(String str);

    private native void startCacheUriOtherJni(String str);

    private native boolean startJni(String str, String str2, boolean z4);

    private native void startRecordingJni();

    private native boolean startWithTimeJni(String str, String str2, boolean z4, long j10);

    private native void stopJni();

    private native void stopRecordingJni();

    private native void unMuteAudioJni();

    private native void updateCacheUriJni(String[] strArr);

    private static native String versionJni();

    private native VideoSize videoSizeJni();

    public native boolean editorPlayerSetVolumeExternalMp3Jni(float f10);

    public native boolean editorPlayerSetVolumeInnerJni(float f10);

    public native boolean editorPlayerStartJni(String str, String str2, long j10, long j11);

    public native void enableEqWithModeJni(boolean z4, int i10);

    public native void enableExtremeLargeVolumeJni(boolean z4);

    public native void enableFixedVolumeJni(boolean z4);

    public native void setMaxDownloadBufferTimeJni(long j10);

    public native void setSpeedUpThresholdJni(long j10);
}
