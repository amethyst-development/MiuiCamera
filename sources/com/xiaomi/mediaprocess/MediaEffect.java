package com.xiaomi.mediaprocess;

/* JADX INFO: loaded from: classes6.dex */
public class MediaEffect {
    public static native long CreateEffectJni(int i10);

    public static native void DestoryEffectJni(long j10);

    public static native void SetCoverCallbackJni(long j10, EffectCoverNotifier effectCoverNotifier);

    public static native boolean SetParamsForAudioTrackJni(long j10, String[] strArr);

    public static native boolean SetParamsForEffectJni(int i10, long j10, String[] strArr);
}
