package ci;

import android.util.Log;
import com.xiaomi.mimotion.MimotionUtils;
import miuix.core.util.SystemProperties;

/* JADX INFO: renamed from: ci.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1470b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f11936a;
    public static final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C1470b f11937c;
    public static final boolean d;

    static {
        Class<?> cls;
        boolean z4 = Boolean.parseBoolean(SystemProperties.get("ro.display.mimotion", "false"));
        f11936a = z4;
        if (z4) {
            b = Boolean.parseBoolean(SystemProperties.get("persist.mimotion.debug", "false"));
            try {
                cls = Class.forName("com.xiaomi.mimotion.MimotionUtils");
            } catch (Exception e) {
                Log.e("ReflectUtil", "Cant find class ".concat("com.xiaomi.mimotion.MimotionUtils"), e);
                cls = null;
            }
            if (cls == null) {
                return;
            }
            d = true;
        }
    }

    public static C1470b a() {
        if (f11937c == null) {
            f11937c = new C1470b();
        }
        return f11937c;
    }

    public static boolean b() {
        if (!d) {
            return false;
        }
        boolean zIsEnabled = MimotionUtils.isEnabled();
        if (b) {
            Log.i("MiMotionHelper", "MimotionHelper isEnabled: " + zIsEnabled);
        }
        return zIsEnabled;
    }

    public static void c(int i10, Object obj) {
        if (d) {
            if (b) {
                Log.i("MiMotionHelper", "setPreferredRefreshRate: " + i10);
            }
            MimotionUtils.setPreferredRefreshRate(obj, i10);
        }
    }
}
