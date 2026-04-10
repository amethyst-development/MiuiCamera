package com.xiaomi.mediaprocess;

import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class MediaEffectGraph {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f18742a;

    public MediaEffectGraph() {
        Log.d("MediaEffectGraph", " ");
        this.f18742a = 0L;
    }

    private static native long AddAudioTrackJni(String str, boolean z4);

    private static native boolean AddEffectJni(long j10, long j11);

    private static native void AddSourceAndEffectByTemplateJni(String[] strArr, String str, boolean z4);

    private static native boolean AddTransitionEffectJni(long j10, long j11, long j12);

    private static native boolean AddVideoBackGroudJni(String str);

    private static native long AddVideoSourceJni(String str);

    private static native long ConstructMediaEffectGraphJni();

    private static native void DestructMediaEffectGraphJni();

    private static native boolean RemoveAudioTrackJni(long j10);

    private static native boolean RemoveEffectJni(long j10, long j11);

    private static native boolean RemoveTransitionEffectJni(long j10, long j11, long j12);

    private static native boolean RemoveVideoBackGroudJni();

    private static native boolean RemoveVideoSourceJni(long j10);

    private static native void SetAudioMuteJni(boolean z4);

    private static native void SetCurrentSourceJni(long j10);

    private static native boolean SetParamsForVideoSourceJni(long j10, String[] strArr);

    private static native boolean SwapVideoSourceJni(long j10, long j11);

    public static void b(String[] strArr, String str) {
        AddSourceAndEffectByTemplateJni(strArr, str, false);
    }

    public static void e() {
        Log.d("MediaEffectGraph", "SetAudioMute: true");
        SetAudioMuteJni(true);
    }

    public final void a(String str) {
        Log.d("MediaEffectGraph", "add video source: " + str + " play loop: false");
        if (this.f18742a == 0) {
            Log.e("MediaEffectGraph", "GraphLine is null, failed add audio source: " + str);
        } else {
            Log.d("MediaEffectGraph", "add audio source: " + AddAudioTrackJni(str, false) + "--" + str);
        }
    }

    public final void c() {
        this.f18742a = ConstructMediaEffectGraphJni();
        Log.d("MediaEffectGraph", "Construct: ");
    }

    public final void d() {
        Log.d("MediaEffectGraph", "Destruct");
        this.f18742a = 0L;
        DestructMediaEffectGraphJni();
    }
}
