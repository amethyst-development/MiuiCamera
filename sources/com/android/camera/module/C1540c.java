package com.android.camera.module;

import android.media.AudioManager;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;

/* JADX INFO: renamed from: com.android.camera.module.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1540c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15643a = -1;

    public static void a() {
        Log.d("AudioController", "restoreAudio: ", new Object[0]);
        ((AudioManager) Global.getContext().getSystemService("audio")).abandonAudioFocus(null);
    }

    public static void b() {
        Log.d("AudioController", "silenceAudio: ", new Object[0]);
        ((AudioManager) Global.getContext().getSystemService("audio")).requestAudioFocus(null, 3, 2);
    }

    public static void c() {
        Log.d("AudioController", "stopAudio: ", new Object[0]);
        ((AudioManager) Global.getContext().getSystemService("audio")).requestAudioFocus(null, 3, 1);
    }
}
