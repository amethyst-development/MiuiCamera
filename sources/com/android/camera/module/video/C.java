package com.android.camera.module.video;

import A.N2;
import A.O;
import P5.C0996g;
import P5.C0998h;
import android.media.CamcorderProfile;
import android.os.Build;
import android.util.Size;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f15723a = Math.min(8388608L, 209715200L);
    public static final Size b = new Size(1280, 720);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Size f15724c = new Size(1920, 1080);
    public static final Size d = new Size(3840, 2160);
    public static final Map<String, Map<String, String>> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Map<String, Map<String, String>> f15725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f15726g;

    public class a extends HashMap<String, Integer> {
    }

    @JacocoForceIgnore
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f15727a;

        static {
            f15727a = Build.VERSION.SDK_INT >= 33 ? 7 : 6;
        }
    }

    static {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        e = c3593b.e.h0();
        f15725f = c3593b.e.i0();
        a aVar = new a();
        aVar.put("1280x720:30", 15000000);
        aVar.put("1280x720:60", 25000000);
        aVar.put("1920x1080:30", 35000000);
        aVar.put("1920x1080:60", 55000000);
        aVar.put("3840x2160:30", 80000000);
        aVar.put("3840x2160:60", 80000000);
        f15726g = aVar;
    }

    public static int a(CamcorderProfile camcorderProfile, int i10) {
        Locale locale = Locale.ENGLISH;
        String str = camcorderProfile.quality + ":" + i10 + ":5:";
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP != null && C0998h.E3(c0996gP) && (com.android.camera.data.data.h.v0() || com.android.camera.data.data.h.t0())) {
            Map<String, Map<String, String>> map = e;
            if (map.containsKey(str)) {
                Log.d("VideoConfig", "HEVC: no pre-defined bitrate for ".concat(str), new Object[0]);
                Map<String, String> map2 = map.get(str);
                return (map2 == null || !map2.containsKey("videoBitRate")) ? camcorderProfile.videoBitRate : Integer.parseInt(map2.get("videoBitRate"));
            }
        }
        Map<String, Map<String, String>> map3 = f15725f;
        if (!map3.containsKey(str)) {
            Log.d("VideoConfig", "HEVC: no pre-defined bitrate for ".concat(str), new Object[0]);
            return camcorderProfile.videoBitRate;
        }
        Map<String, String> map4 = map3.get(str);
        int i11 = (map4 == null || !map4.containsKey("videoBitRate")) ? camcorderProfile.videoBitRate : Integer.parseInt(map4.get("videoBitRate"));
        if (map4 != null && map4.containsKey("sampleRate")) {
            camcorderProfile.audioSampleRate = Integer.parseInt(map4.get("sampleRate"));
        }
        return i11;
    }

    @JacocoForceIgnore
    public static int b(CamcorderProfile camcorderProfile, int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(camcorderProfile.videoFrameWidth);
        sb2.append("x");
        String strC = O.c(sb2, camcorderProfile.videoFrameHeight, i10, ":");
        a aVar = f15726g;
        if (aVar.containsKey(strC)) {
            return aVar.get(strC).intValue();
        }
        Log.d("VideoConfig", N2.g("TRUECOLOUR: no pre-defined bitrate for ", strC), new Object[0]);
        return camcorderProfile.videoBitRate;
    }
}
