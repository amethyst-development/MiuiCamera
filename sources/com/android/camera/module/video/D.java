package com.android.camera.module.video;

import A.C0644w3;
import A.N2;
import A.O;
import A.W;
import A3.H2;
import P5.C0996g;
import P5.C0998h;
import android.content.ContentValues;
import android.location.Location;
import android.text.TextUtils;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.L;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.exoplayer2.util.MimeTypes;
import com.xiaomi.camera.basic.Global;
import j6.C2797b;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f15728a = Wb.f.e("camera.lab.options.video_capture_interval", 2000);
    public static final /* synthetic */ int b = 0;

    public static String a(int i10) {
        return i10 == 2 ? FUMediaConstants.VIDEO_FORMAT_MP4 : ".3gp";
    }

    public static String b(int i10) {
        return i10 == 2 ? MimeTypes.VIDEO_MP4 : MimeTypes.VIDEO_H263;
    }

    public static String c(int i10, String str, long j10) {
        if (i10 > 0) {
            return str;
        }
        return new SimpleDateFormat(Global.getContext().getString(R.string.gvc), Locale.ENGLISH).format(new Date(j10));
    }

    public static void d(String str) {
        Log.v("VideoUtil", "delete invalid video " + str);
        if (str == null || new File(str).delete()) {
            return;
        }
        Log.v("VideoUtil", "fail to delete ".concat(str));
    }

    public static ContentValues e(int i10, int i11, String str) {
        String strG = Xb.t.g(new File(str));
        String strConcat = strG.concat(FUMediaConstants.VIDEO_FORMAT_MP4);
        Log.v("VideoUtil", "genContentValues: path=" + str);
        ContentValues contentValues = new ContentValues(8);
        contentValues.put("title", strG);
        contentValues.put("_display_name", strConcat);
        contentValues.put("mime_type", MimeTypes.VIDEO_MP4);
        contentValues.put("_data", str);
        contentValues.put("resolution", O.c(new StringBuilder(), i10, i11, "x"));
        Location locationC = q3.b.j().f27599a.c();
        if (locationC != null && (locationC.getLatitude() != 0.0d || locationC.getLongitude() != 0.0d)) {
            contentValues.put("latitude", Double.valueOf(locationC.getLatitude()));
            contentValues.put("longitude", Double.valueOf(locationC.getLongitude()));
        }
        contentValues.put("save_cover", Boolean.TRUE);
        if (C2797b.f22994j) {
            contentValues.put("date_modified", Long.valueOf(System.currentTimeMillis() / 1000));
        }
        return contentValues;
    }

    public static ContentValues f(B b4, int i10, int i11, String str, String str2, boolean z4, boolean z7, boolean z10) {
        String strG;
        String path;
        String strG2;
        String str3;
        boolean zL;
        if (i11 > 0) {
            Locale locale = Locale.ENGLISH;
            strG = androidx.concurrent.futures.a.g(str, C0644w3.i("_", i11));
        } else {
            strG = str;
        }
        C0996g c0996gP = F3.f.T().P();
        if (C0998h.D3(c0996gP) && com.android.camera.data.data.h.v0()) {
            strG = androidx.concurrent.futures.a.g(strG, "_HDR10");
        } else if (C0998h.F3(c0996gP) && com.android.camera.data.data.h.t0()) {
            strG = androidx.concurrent.futures.a.g(strG, "_HDR10PLUS");
        } else if (C0998h.G3(c0996gP) && com.android.camera.data.data.h.u0()) {
            strG = androidx.concurrent.futures.a.g(strG, "_HLG");
        } else if (C3593b.C0436b.f29857a.e.h5() && com.android.camera.data.data.h.b1()) {
            strG = androidx.concurrent.futures.a.g(strG, "_DOLBY");
        } else if (z4) {
            strG = androidx.concurrent.futures.a.g(strG, "_8K");
        }
        if (!TextUtils.isEmpty(str2)) {
            str2.getClass();
            switch (str2) {
                case "slow_motion_960_direct":
                    strG = androidx.concurrent.futures.a.g(strG, "_HSR_960");
                    break;
                case "slow_motion_120":
                    strG = androidx.concurrent.futures.a.g(strG, "_HSR_120");
                    break;
                case "slow_motion_240":
                    strG = androidx.concurrent.futures.a.g(strG, "_HSR_240");
                    break;
                case "slow_motion_480_direct":
                    strG = androidx.concurrent.futures.a.g(strG, "_HSR_480");
                    break;
            }
        }
        String strB = b(i10);
        String strA = a(i10);
        if (!TextUtils.isEmpty(str2) && (str2.equals("slow_motion_3840") || str2.equals("slow_motion_1920") || str2.equals("slow_motion_960") || str2.equals("slow_motion_480"))) {
            String str4 = l4.C.f23450a;
            path = W.h(new StringBuilder(), l4.C.f23452f, "/.temp");
            Xb.t.k(new File(W.h(androidx.constraintlayout.core.a.g(path), File.separator, ".nomedia")));
        } else if (z7) {
            path = l4.C.f23452f;
        } else {
            String str5 = l4.C.f23450a;
            File file = new File(W.h(new StringBuilder(), l4.C.f23450a, "/DCIM/Camera"));
            file.mkdirs();
            path = file.exists() ? file.getPath() : l4.C.f23452f;
        }
        int i12 = 0;
        do {
            i12++;
            strG2 = androidx.concurrent.futures.a.g(strG, strA);
            str3 = path + '/' + strG2;
            zL = H2.l(str3);
            if (zL) {
                Log.w("VideoUtil", N2.g("add a suffix caz dup title for exists path: ", str3), new Object[0]);
                strG = strG + "_" + i12;
            }
        } while (zL);
        LogK.i("VideoUtil", "genContentValues: path=" + str3 + " isStartRecorder=" + z7 + " ");
        ContentValues contentValues = new ContentValues(8);
        contentValues.put("title", strG);
        contentValues.put("_display_name", strG2);
        contentValues.put("mime_type", strB);
        contentValues.put("_data", str3);
        contentValues.put("relative_path", "DCIM/Camera/");
        contentValues.put("resolution", b4.f15701c.getWidth() + "x" + b4.f15701c.getHeight());
        Location locationC = q3.b.j().f27599a.c();
        if (locationC != null && (locationC.getLatitude() != 0.0d || locationC.getLongitude() != 0.0d)) {
            contentValues.put("latitude", Double.valueOf(locationC.getLatitude()));
            contentValues.put("longitude", Double.valueOf(locationC.getLongitude()));
        }
        contentValues.put("save_cover", Boolean.valueOf(z10));
        return contentValues;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMimoji", type = 0)
    public static ContentValues g(String str) {
        Log.v("VideoUtil", "genContentValues: path=" + str);
        ContentValues contentValues = new ContentValues(8);
        String strG = Xb.t.g(new File(str));
        contentValues.put("title", strG);
        contentValues.put("_display_name", strG);
        contentValues.put("mime_type", MimeTypes.VIDEO_MP4);
        contentValues.put("_data", str);
        Location locationC = q3.b.j().f27599a.c();
        if (locationC != null && (locationC.getLatitude() != 0.0d || locationC.getLongitude() != 0.0d)) {
            contentValues.put("latitude", Double.valueOf(locationC.getLatitude()));
            contentValues.put("longitude", Double.valueOf(locationC.getLongitude()));
        }
        return contentValues;
    }

    public static String h(String str) {
        return l4.C.c(new SimpleDateFormat(str, Locale.ENGLISH).format(new Date(System.currentTimeMillis())) + FUMediaConstants.VIDEO_FORMAT_MP4);
    }

    public static int i(int i10) {
        String strL = Z.a.a().l(F3.f.f0(i10) ? "pref_camera_hsr_value_key_u" : "pref_camera_hsr_value_key", null);
        if (strL == null || strL.isEmpty() || strL.equals("off")) {
            return 0;
        }
        return Integer.parseInt(strL);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long j(int i10, long j10) {
        long jH = l4.C.h() - 209715200;
        Log.i("VideoUtil", V1.A.c(jH, "getRecorderMaxFileSize init maxFileSize: "), new Object[0]);
        if (i10 > 0) {
            long j11 = i10;
            if (j11 < jH) {
                Log.i("VideoUtil", C0644w3.i("getRecorderMaxFileSize debugSize: ", i10), new Object[0]);
                jH = j11;
            }
        }
        long j12 = 3670016000L;
        if (jH > 3670016000L) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.E2()) {
                Log.i("VideoUtil", "getRecorderMaxFileSize VIDEO_MAX_SINGLE_FILE_SIZE: 3670016000", new Object[0]);
            } else {
                j12 = C.f15723a;
                if (jH < j12) {
                    Log.i("VideoUtil", V1.A.c(j12, "getRecorderMaxFileSize VIDEO_MIN_SINGLE_FILE_SIZE: "), new Object[0]);
                }
            }
            jH = j12;
        }
        if (j10 <= 0 || j10 >= jH) {
            return jH;
        }
        Log.i("VideoUtil", V1.A.c(j10, "getRecorderMaxFileSize intentSize: "), new Object[0]);
        return j10;
    }

    public static long k(long j10, int i10, double d) {
        if (d == 0.0d) {
            return 0L;
        }
        return (long) (((j10 / d) / ((double) i10)) * 1000.0d);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Boolean l() {
        boolean z4;
        if (L.l()) {
            z4 = true;
        } else if (L.g()) {
            boolean z7 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.r0()) {
                if (!L.f()) {
                    z4 = false;
                }
            }
        }
        return Boolean.valueOf(z4);
    }
}
