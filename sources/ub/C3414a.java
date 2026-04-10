package ub;

import Y9.d;
import android.content.Intent;
import android.os.SystemClock;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.LogP;
import com.xiaomi.camera.basic.Global;

/* JADX INFO: renamed from: ub.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3414a {
    @JacocoForceIgnore
    public static boolean a(boolean z4) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (Math.abs(jElapsedRealtime - ((Long) d.b().a(0L, "pref_broadcast_kill_service_key")).longValue()) <= 60000) {
            return false;
        }
        d.b().b("pref_broadcast_kill_service_key", Long.valueOf(jElapsedRealtime));
        LogP.i("RebootCameraServiceUtil", "camera service maybe occur deadlock, kill camera provider !!! " + DumpTrace.getCallers(5));
        Intent intent = new Intent("com.android.camera.action.KILL_CAMERA_SERVICE");
        intent.putExtra("time", jElapsedRealtime + 2000);
        intent.putExtra("dump_backtrace", z4);
        intent.putExtra("process_name", new String[]{"android.hardware.camera.provider@2.4-service", "android.hardware.camera.provider@2.4-service_64", "vendor.qti.camera.provider@2.7-service_64", "vendor.qti.camera.provider-service_64"});
        Global.getApplication().sendBroadcast(intent);
        return true;
    }
}
