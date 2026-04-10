package Q1;

import A.O;
import A.S;
import android.provider.Settings;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import java.lang.reflect.Method;
import miuix.appcompat.app.AppCompatActivity;
import s0.C3290b;
import s0.C3294f;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f7969a = C3294f.e();

    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public static void a(AppCompatActivity appCompatActivity, boolean z4) {
        if (C3594c.d() || C3594c.f29859c) {
            Log.d("FoldHelper", O.b("enableRequestedOrientation: + ", z4), new Object[0]);
            int i10 = !z4 ? 1 : 0;
            try {
                Method method = appCompatActivity.getClass().getMethod("setOrientationOptions", Integer.TYPE);
                method.setAccessible(true);
                method.invoke(appCompatActivity, Integer.valueOf(i10));
            } catch (Exception e) {
                Log.e("FoldHelper", S.h(e, new StringBuilder("enableRequestedOrientation: ")), new Object[0]);
            }
            Log.d("FoldHelper", O.b("enableRequestedOrientation: - ", z4), new Object[0]);
        }
    }

    public static int b() {
        if (!C3594c.d() && !C3594c.c()) {
            return 0;
        }
        try {
            return Settings.Global.getInt(C3290b.f28093c.getContentResolver(), "device_posture");
        } catch (Settings.SettingNotFoundException e) {
            Log.e("FoldHelper", "getDevicePosture: " + e.getMessage(), new Object[0]);
            return 0;
        }
    }
}
