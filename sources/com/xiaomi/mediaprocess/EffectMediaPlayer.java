package com.xiaomi.mediaprocess;

import android.util.Log;
import android.view.Surface;
import t.i;

/* JADX INFO: loaded from: classes6.dex */
public class EffectMediaPlayer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaEffectGraph f18739a;

    public EffectMediaPlayer(MediaEffectGraph mediaEffectGraph) {
        this.f18739a = mediaEffectGraph;
    }

    private static native boolean ConstructMediaPlayerJni(long j10);

    private static native void DestructMediaPlayerJni();

    private static native void FlushEffectGraphJni(long j10);

    private static native long GetCurrentPlayingPositionJni();

    private static native int GetPreViewStatusJni();

    private static native long GetStreamDurationJni(boolean z4);

    private static native void PausePreViewJni();

    private static native boolean ResumePreViewJni();

    private static native boolean SeekToJni(long j10, int i10);

    private static native void SetGraphLoopJni(boolean z4);

    private static native void SetGravityJni(int i10, int i11, int i12);

    private static native void SetPlayLoopJni(boolean z4);

    private static native void SetPlayerNotifyJni(EffectNotifier effectNotifier);

    private static native void SetRenderResolutionJni(int i10, int i11);

    private static native void SetViewSurfaceJni(Surface surface);

    private static native void StartPreViewJni();

    private static native void StartPreViewSourceidJni(long j10);

    private static native void StopPreViewJni();

    public static void b() {
        Log.d("EffectMediaPlayer", "desctruct EffectPlayer");
        DestructMediaPlayerJni();
    }

    public static void c() {
        Log.d("EffectMediaPlayer", "pause preview ");
        PausePreViewJni();
    }

    public static void d() {
        Log.d("EffectMediaPlayer", "resume preview " + ResumePreViewJni());
    }

    public static void e() {
        SetGraphLoopJni(true);
    }

    public static void f() {
        SetPlayLoopJni(true);
    }

    public static void g(EffectNotifier effectNotifier) {
        Log.d("EffectMediaPlayer", "SetPlayerNotify " + effectNotifier);
        SetPlayerNotifyJni(effectNotifier);
    }

    public static void h(Surface surface) {
        Log.d("EffectMediaPlayer", "set view surface ");
        SetViewSurfaceJni(surface);
    }

    public static void i() {
        Log.d("EffectMediaPlayer", "start preview ");
        StartPreViewJni();
    }

    public static void j() {
        Log.d("EffectMediaPlayer", "stop preview ");
        StopPreViewJni();
    }

    public static void k() {
        SetGravityJni(i.a(2), 1920, 1080);
    }

    public final void a() {
        MediaEffectGraph mediaEffectGraph = this.f18739a;
        if (mediaEffectGraph == null) {
            Log.e("EffectMediaPlayer", "effect graph is null, failed!");
        } else {
            ConstructMediaPlayerJni(mediaEffectGraph.f18742a);
            Log.d("EffectMediaPlayer", "construct EffectPlayer");
        }
    }
}
