package com.android.camera.data.data;

import A.O;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    @JacocoIgnore(ignore = false, key = "isSupportMiLiveModule", type = 0)
    public static String[] a() {
        return new String[]{Z.a.g().l("pref_live_music_path_key", ""), Z.a.g().l("pref_live_music_hint_key", ""), Z.a.g().l("pref_live_music_duration_key", SessionDescription.SUPPORTED_SDP_VERSION)};
    }

    public static String b() {
        return Z.a.g().l("pref_live_speed_key", ExifInterface.GPS_MEASUREMENT_2D);
    }

    public static int c() {
        return Integer.valueOf(((d0.f) Z.a.g().v(d0.f.class)).getComponentValue(160)).intValue();
    }

    public static int d() {
        return Integer.valueOf(((d0.e) Z.a.g().v(d0.e.class)).getComponentValue(160)).intValue() * 10;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiLiveModule", type = 0)
    public static void e(long j10, String str, String str2) {
        d0.j jVarG = Z.a.g();
        jVarG.f();
        jVarG.q("pref_live_music_path_key", str);
        jVarG.b();
        d0.j jVarG2 = Z.a.g();
        jVarG2.f();
        jVarG2.q("pref_live_music_hint_key", str2);
        jVarG2.b();
        d0.j jVarG3 = Z.a.g();
        jVarG3.f();
        jVarG3.q("pref_live_music_duration_key", String.valueOf(j10));
        jVarG3.b();
    }

    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public static void f(boolean z4) {
        Log.d("LiveUtil", O.b("setFlipModeSwitched ", z4), new Object[0]);
        Z.a.g().f20613p = z4;
    }

    public static void g(long j10) {
        d0.j jVarG = Z.a.g();
        jVarG.f();
        jVarG.p(j10, "pref_mimoji_download_time");
        jVarG.b();
    }

    public static void h(int i10) {
        ((d0.f) Z.a.g().v(d0.f.class)).setComponentValue(160, String.valueOf(i10));
    }

    public static void i(int i10) {
        ((d0.e) Z.a.g().v(d0.e.class)).setComponentValue(160, String.valueOf(i10));
    }
}
