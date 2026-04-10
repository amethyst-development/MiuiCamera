package com.xiaomi.Video2GifPlayer;

import A3.H2;
import android.util.Log;
import android.view.Surface;
import com.xiaomi.Video2GifPlayer.callback.PlayerCallback;
import com.xiaomi.Video2GifPlayer.datastruct.VideoSize;
import com.xiaomi.Video2GifPlayer.enums.AVErrorState;
import com.xiaomi.Video2GifPlayer.enums.PlayerCacheType;
import com.xiaomi.Video2GifPlayer.enums.PlayerPlaybackState;
import com.xiaomi.Video2GifPlayer.enums.PlayerSeekingMode;
import com.xiaomi.Video2GifPlayer.enums.PlayerWorkingMode;

/* JADX INFO: loaded from: classes4.dex */
public class Player {
    private static String TAG = "Player";
    private long playerInst = 0;
    private String url = "";
    private PlayerCallback pc = null;

    public enum SurfaceGravity {
        SurfaceGravityResizeAspect(0),
        SurfaceGravityResizeAspectFit(1),
        SurfaceGravityResizeAspectFill(2);

        private int code;

        SurfaceGravity(int i10) {
            this.code = i10;
        }

        public int toInt() {
            return this.code;
        }
    }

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

    public static int cancelCompressingMP4File(String str) {
        Log.d(TAG, "cancel compressing MP4 files");
        return cancelCompressingMP4FileJni(str);
    }

    private static native int cancelCompressingMP4FileJni(String str);

    public static int compressMP4File(String str, String str2, long j10) {
        Log.d(TAG, "compress MP4 files");
        return compressMP4FileJni(str, str2, j10);
    }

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

    public static String version() {
        return versionJni();
    }

    private static native String versionJni();

    private native VideoSize videoSizeJni();

    public long GetCurrentStreamPosition() {
        return GetCurrentStreamPositionJni();
    }

    public void addFlashFilter(int i10) {
        addFlashFilterJni(i10);
    }

    public void addGrayscaleFilter() {
        addGrayscaleFilterJni();
    }

    public void addMotionFlowFilter() {
        addMotionFlowFilterJni();
    }

    public void addPngMixFilter(String str, float f10, float f11, float f12, float f13) {
        addPngMixFilterJni(str, f10, f11, f12, f13);
    }

    public void addRecordingSession(long j10) {
        addRecordingSessionJni(j10);
    }

    public void addShakeFilter() {
        addShakeFilterJni();
    }

    public void addSlowDownFilter() {
        addSlowDownFilterJni();
    }

    public void addSobelEdgeDetectionFilter() {
        addSobelEdgeDetectionFilterJni();
    }

    public void addSoulFilter() {
        addSoulFilterJni();
    }

    public void addVideoMapFilter(String str, String str2, String str3) {
        addVideoMapFilterJni(str, str2, str3);
    }

    public long bufferTimeMax() {
        return bufferTimeMaxJni();
    }

    public void constructPlayer(String str, PlayerCallback playerCallback, PlayerWorkingMode playerWorkingMode, long j10) {
        Log.d(TAG, "constructPlayer");
        this.pc = playerCallback;
        this.playerInst = constructPlayerJni(str, playerWorkingMode.ordinal(), j10);
    }

    public long currentPlaybackTime() {
        return currentPlaybackTimeJni();
    }

    public String debugReport() {
        return debugReportJni();
    }

    public void destructPlayer() {
        Log.d(TAG, "destructPlayer");
        setVideoSurface(null);
        destructPlayerJni();
        this.pc = null;
        this.playerInst = 0L;
    }

    public long duration() {
        return durationJni();
    }

    public boolean editorPlayerSetInnerVolume(float f10) {
        return editorPlayerSetVolumeInnerJni(f10);
    }

    public boolean editorPlayerSetMP3Volume(float f10) {
        return editorPlayerSetVolumeExternalMp3Jni(f10);
    }

    public native boolean editorPlayerSetVolumeExternalMp3Jni(float f10);

    public native boolean editorPlayerSetVolumeInnerJni(float f10);

    public boolean editorPlayerStart(String str, String str2, long j10, long j11) {
        this.url = str;
        return editorPlayerStartJni(str, str2, j10, j11);
    }

    public native boolean editorPlayerStartJni(String str, String str2, long j10, long j11);

    public void enableEqWithMode(boolean z4, int i10) {
        enableEqWithModeJni(z4, i10);
    }

    public native void enableEqWithModeJni(boolean z4, int i10);

    public void enableExtremeLargeVolume(boolean z4) {
        enableExtremeLargeVolumeJni(z4);
    }

    public native void enableExtremeLargeVolumeJni(boolean z4);

    public void enableFixedVolume(boolean z4) {
        enableFixedVolumeJni(z4);
    }

    public native void enableFixedVolumeJni(boolean z4);

    public void enableVideoFilter(boolean z4) {
        enableVideoFilterJni(z4);
    }

    public long getAudioTransfer() {
        Log.d(TAG, "get audio transfer");
        return getAudioTransferJni();
    }

    public long getCurrentAudioTimestamp() {
        return getCurrentAudioTimestampJni();
    }

    public long getCurrentCachePosition() {
        return getCurrentCachePositionJni();
    }

    public long getStreamId() {
        Log.d(TAG, "get stream ID");
        return getStreamIdJni();
    }

    public long getTimestampOfCurrentVideoFrame() {
        return getTimestampOfCurrentVideoFrameJni();
    }

    public boolean isPaused() {
        return isPausedJni();
    }

    public void muteAudio() {
        muteAudioJni();
    }

    public void onAudioRenderingStart() {
        Log.d(TAG, "callback:onAudioRenderingStart");
        this.pc.onAudioRenderingStart();
    }

    public void onFirstPacketRecved() {
        Log.d(TAG, "callback:onFirstPacketRecved");
        this.pc.onFirstPacketRecved();
    }

    public void onOpenStreamFailed(int i10) {
        H2.m(i10, "callback:onOpenStreamFailed", TAG);
        this.pc.onOpenStreamFailed(AVErrorState.int2enum(i10));
    }

    public void onPlayerPaused() {
        Log.d(TAG, "callback:onPlayerPaused");
        this.pc.onPlayerPaused();
    }

    public void onPlayerResumed() {
        Log.d(TAG, "callback:onPlayerResumed");
        this.pc.onPlayerResumed();
    }

    public void onPlayerStarted() {
        Log.d(TAG, "callback:onPlayerStarted");
        this.pc.onPlayerStarted();
    }

    public void onPlayerStoped() {
        Log.d(TAG, "callback:onPlayerStoped");
        this.pc.onPlayerStoped();
    }

    public void onSeekCompleted() {
        Log.d(TAG, "callback:onSeekCompleted");
        this.pc.onSeekCompleted();
    }

    public void onStartBuffering() {
        Log.d(TAG, "callback:onStartBuffering");
        this.pc.onStartBuffering();
    }

    public void onStartPlaying() {
        Log.d(TAG, "callback:onStartPlaying");
        this.pc.onStartPlaying();
    }

    public void onStartWithTimeInvalid(long j10) {
        Log.d(TAG, "debug::onStartWithTimeInvalid, the file duration is " + j10 + "ms");
        this.pc.onStartWithTimeInvalid(j10);
    }

    public void onStreamEOF() {
        Log.d(TAG, "callback:onStreamEOF");
        this.pc.onStreamEOF();
    }

    public void onVideoRenderingStart() {
        Log.d(TAG, "callback:onVideoRenderingStart");
        this.pc.onVideoRenderingStart();
    }

    public void onVideoSizeChanged(int i10, int i11) {
        Log.d(TAG, "callback:onVideoSizeChanged");
        VideoSize videoSize = new VideoSize(0.0f, 0.0f);
        videoSize.video_width = i10;
        videoSize.video_height = i11;
        this.pc.onVideoSizeChanged(videoSize);
    }

    public void pause() {
        pauseJni();
    }

    public void pauseCacheThreadOther(String str) {
        pauseCacheThreadOtherJni(str);
    }

    public void pauseCacheThreadUri(String str) {
        pauseCacheThreadUriJni(str);
    }

    public void pauseCacheThreadUriAll() {
        pauseCacheThreadUriAllJni();
    }

    public PlayerPlaybackState playbackState() {
        return PlayerPlaybackState.int2enum(playbackStateJni());
    }

    public void redraw() {
        redrawJni();
    }

    public boolean reload(String str, boolean z4) {
        this.url = str;
        return reloadJni(str, z4);
    }

    public void removeRecordingSession(long j10) {
        removeRecordingSessionJni(j10);
    }

    public boolean resume() {
        return resumeJni();
    }

    public boolean seekTo(long j10, PlayerSeekingMode playerSeekingMode) {
        return seekToJni(j10, playerSeekingMode.ordinal());
    }

    public void setAllFileSize(long j10) {
        setAllFileSizeJni(j10);
    }

    public void setBufferTimeMax(long j10) {
        if (j10 < 120) {
            return;
        }
        setBufferTimeMaxJni(j10);
    }

    public void setCachePath(String str) {
        setCachePathJni(str);
    }

    public void setCacheSize(long j10) {
        setCacheSizeJni(j10);
    }

    public void setCacheSpeed(long j10) {
        setCacheSpeedJni(j10);
    }

    public void setEnableCacheType(PlayerCacheType playerCacheType) {
        setEnableCacheTypeJni(playerCacheType.ordinal());
    }

    public void setFrameLoop(boolean z4) {
        setFrameLoopJni(z4);
    }

    public void setGravity(SurfaceGravity surfaceGravity, int i10, int i11) {
        setGravityJni(surfaceGravity.toInt(), i10, i11);
    }

    public void setIpList(String[] strArr, String[] strArr2) {
        setIpListJni(strArr);
    }

    public void setMaxDownloadBufferTime(long j10) {
        setMaxDownloadBufferTimeJni(j10);
    }

    public native void setMaxDownloadBufferTimeJni(long j10);

    public void setResolveDns(boolean z4) {
        setResolveDnsJni(z4);
    }

    public void setSpeaker(boolean z4) {
        setSpeakerJni(z4);
    }

    public void setSpeakerVolume(float f10) {
        setSpeakerVolumeJni(f10);
    }

    public boolean setSpeedRatio(double d) {
        return setSpeedRatioJni(d);
    }

    public void setSpeedUpThreshold(long j10) {
        setSpeedUpThresholdJni(j10);
    }

    public native void setSpeedUpThresholdJni(long j10);

    public void setUserIdandClienIp(String str, String str2) {
        setUserIdandClienIpJni(str, str2);
    }

    public void setVideoFilter(String str) {
        setVideoFilterJni(str);
    }

    public void setVideoFilterIntensity(float f10) {
        setVideoFilterIntensityJni(f10);
    }

    public void setVideoSurface(Surface surface) {
        setVideoSurfaceJni(surface);
    }

    public void setWifiStatus(boolean z4) {
        setWifiStatusJni(z4);
    }

    public void shiftUp(float f10, float f11, float f12, float f13, float f14) {
        shiftUpJni(f10, f11, f12, f13, f14);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean start(String str, String str2, boolean z4) {
        this.url = str;
        return startJni(str, str2, z4);
    }

    public void startCacheUri(String str) {
        startCacheUriJni(str);
    }

    public void startCacheUriAll() {
        startCacheUriAllJni();
    }

    public void startCacheUriOther(String str) {
        startCacheUriOtherJni(str);
    }

    public void stop() {
        stopJni();
    }

    public void unMuteAudio() {
        unMuteAudioJni();
    }

    public void updateCacheUri(String[] strArr) {
        updateCacheUriJni(strArr);
    }

    public VideoSize videoSize() {
        return videoSizeJni();
    }

    public boolean start(String str, String str2, boolean z4, long j10) {
        this.url = str;
        return startWithTimeJni(str, str2, z4, j10);
    }
}
