package com.xiaomi.Video2GifEditer;

import A.C0542c0;
import android.util.Log;
import android.view.Surface;
import com.xiaomi.Video2GifPlayer.enums.PlayerSeekingMode;
import com.xiaomi.Video2GifPlayer.enums.PlayerWorkingMode;

/* JADX INFO: loaded from: classes4.dex */
public class EffectMediaPlayer {
    private static String TAG = "EffectMediaPlayer";
    private MediaEffectGraph mMediaEffectGraph;
    private long mPlayer;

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

    public EffectMediaPlayer(MediaEffectGraph mediaEffectGraph) {
        this.mMediaEffectGraph = mediaEffectGraph;
    }

    private static native boolean ConstructMediaPlayerJni(long j10, int i10);

    private static native void DestructMediaPlayerJni();

    private static native void FlushEffectGraphJni(long j10);

    private static native long GetCurrentPlayingPositionJni();

    private static native int GetPreViewStatusJni();

    private static native long GetStreamDurationJni(boolean z4);

    private static native void PausePreViewJni();

    private static native void ResetJni();

    private static native boolean ResumePreViewJni();

    private static native boolean SeekToJni(long j10, int i10);

    private static native void SetAudioMuteJni(boolean z4);

    private static native void SetGraphLoopJni(boolean z4);

    private static native void SetGravityJni(int i10, int i11, int i12);

    private static native void SetPlayLoopJni(boolean z4);

    private static native void SetPlayerNotifyJni(EffectNotifier effectNotifier);

    private static native void SetViewSurfaceJni(Surface surface);

    private static native void StartPreViewJni();

    private static native void StartPreViewSourceidJni(long j10);

    private static native void StopPreViewJni();

    public boolean ConstructMediaPlayer(PlayerWorkingMode playerWorkingMode) {
        MediaEffectGraph mediaEffectGraph = this.mMediaEffectGraph;
        if (mediaEffectGraph == null) {
            Log.e(TAG, "effect graph is null, failed!");
            return false;
        }
        ConstructMediaPlayerJni(mediaEffectGraph.GetGraphLine(), playerWorkingMode.ordinal());
        Log.d(TAG, "construct EffectPlayer");
        return true;
    }

    public void DestructMediaPlayer() {
        Log.d(TAG, "desctruct EffectPlayer");
        DestructMediaPlayerJni();
    }

    public long GetCurrentPlayingPosition() {
        return GetCurrentPlayingPositionJni();
    }

    public PreViewStatus GetPreViewStatus() {
        Log.d(TAG, "GetPreViewStatus ");
        return PreViewStatus.int2enum(GetPreViewStatusJni());
    }

    public long GetStreamDuration(boolean z4) {
        return GetStreamDurationJni(z4);
    }

    public void PausePreView() {
        Log.d(TAG, "pause preview ");
        PausePreViewJni();
    }

    public void Reset() {
        Log.d(TAG, "Reset: ");
        ResetJni();
    }

    public boolean ResumePreView() {
        boolean zResumePreViewJni = ResumePreViewJni();
        Log.d(TAG, "resume preview " + zResumePreViewJni);
        return zResumePreViewJni;
    }

    public boolean SeekTo(long j10, PlayerSeekingMode playerSeekingMode) {
        return SeekToJni(j10, playerSeekingMode.ordinal());
    }

    public void SetAudioMute(boolean z4) {
        Log.d(TAG, "SetAudioMute: " + z4);
        SetAudioMuteJni(z4);
    }

    public void SetGraphLoop(boolean z4) {
        SetGraphLoopJni(z4);
    }

    public void SetMediaEffectGraph(MediaEffectGraph mediaEffectGraph) {
        this.mMediaEffectGraph = mediaEffectGraph;
        FlushEffectGraphJni(mediaEffectGraph.GetGraphLine());
    }

    public void SetPlayLoop(boolean z4) {
        SetPlayLoopJni(z4);
    }

    public void SetPlayerNotify(EffectNotifier effectNotifier) {
        Log.d(TAG, "SetPlayerNotify " + effectNotifier);
        SetPlayerNotifyJni(effectNotifier);
    }

    public void SetViewSurface(Surface surface) {
        Log.d(TAG, "set view surface ");
        SetViewSurfaceJni(surface);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void StartPreView() {
        Log.d(TAG, "start preview ");
        StartPreViewJni();
    }

    public void StopPreView() {
        Log.d(TAG, "stop preview ");
        StopPreViewJni();
    }

    public void setGravity(SurfaceGravity surfaceGravity, int i10, int i11) {
        SetGravityJni(surfaceGravity.toInt(), i10, i11);
    }

    public void StartPreView(long j10) {
        C0542c0.o(j10, "start preview ", TAG);
        StartPreViewSourceidJni(j10);
    }
}
