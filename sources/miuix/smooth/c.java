package miuix.smooth;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import miuix.core.util.SystemProperties;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f26496a;
    public static Boolean b;

    static {
        boolean z4 = Boolean.parseBoolean(SystemProperties.get("persist.sys.support_view_smoothcorner", "false"));
        f26496a = z4;
        if (z4) {
            return;
        }
        Log.d("SmoothCornerHelper", "this device is not support system smooth corner");
    }

    public static boolean a(Context context) {
        if (b == null) {
            try {
                Boolean bool = (Boolean) Ci.a.f(ApplicationInfo.class, context.getApplicationInfo(), "getGlobalSmoothCornerEnabled", new Class[0], new Object[0]);
                b = bool;
                if (bool == null) {
                    b = Boolean.FALSE;
                }
            } catch (Exception e) {
                b = Boolean.FALSE;
                Log.d("SmoothCornerHelper", "isEnableAppSmoothCorner fail " + e);
            }
        }
        return b.booleanValue();
    }

    public static void b(ViewGroup viewGroup, boolean z4) {
        if (f26496a && !a(viewGroup.getContext())) {
            try {
                Ci.a.e(View.class, viewGroup, "setSmoothCornerEnabled", new Class[]{Boolean.TYPE}, Boolean.valueOf(z4));
            } catch (Exception e) {
                Log.d("SmoothCornerHelper", "setViewSmoothCornerEnable fail " + e);
            }
        }
    }
}
