package y9;

import A.C0644w3;
import android.annotation.SuppressLint;
import android.app.Application;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import defpackage.C0479;
import defpackage.C0491;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import w7.C3593b;

/* JADX INFO: loaded from: classes4.dex */
public final class i {
    @JacocoForceIgnore
    public static String a(int i10) {
        return i10 != -10000 ? i10 != -1004 ? i10 != -110 ? i10 != 100 ? C0644w3.i("unknown error_", i10) : "MEDIA_ERROR_SERVER_DIED" : "MEDIA_ERROR_TIMED_OUT" : "MEDIA_ERROR_IO" : "read frame error";
    }

    @SuppressLint({"WrongConstant"})
    public static void b(Application application, int i10) {
        boolean z4 = C3593b.f29847h;
        C0491 c0491 = C3593b.C0436b.f29857a.e;
        c0491.getClass();
        if (c0491 instanceof C0479) {
            Log.d("Utils", "setLatencyLevel", new Object[0]);
            try {
                Object systemService = application.getSystemService("MiuiWifiService");
                Method method = Class.forName("android.net.wifi.MiuiWifiManager").getMethod("setLatencyLevel", Integer.TYPE);
                if (systemService != null) {
                    method.invoke(systemService, Integer.valueOf(i10));
                } else {
                    Log.d("Utils", "setLatencyLevel: service is null", new Object[0]);
                }
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                Log.e("Utils", "setLatencyLevel: " + e, new Object[0]);
            }
        }
    }
}
