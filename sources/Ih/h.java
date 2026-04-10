package Ih;

import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.annotation.ColorInt;
import miuix.core.util.SystemProperties;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f3821a;

    static {
        boolean z4 = Boolean.parseBoolean(SystemProperties.get("persist.sys.mi_shadow_supported", "false"));
        f3821a = z4;
        if (z4) {
            return;
        }
        Log.d("MiShadowHelper", "This device does not support mi shadow!");
    }

    public static void a(View view, @ColorInt int i10, float f10, float f11, float f12, float f13) {
        if (f3821a) {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Ci.a.e(View.class, view, "setMiShadow", new Class[]{cls, cls2, cls2, cls2, cls2}, Integer.valueOf(i10), Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13));
            } catch (Exception e) {
                Log.e("MiShadowHelper", "Failed to call setMiShadow", e);
            }
        }
    }

    public static void b(View view, @ColorInt int i10, float f10, float f11, float f12, float f13, boolean z4) {
        if (f3821a) {
            if (Build.VERSION.SDK_INT <= 34) {
                a(view, i10, f10, f11, f12, f13);
                return;
            }
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Ci.a.e(View.class, view, "setMiShadow", new Class[]{cls, cls2, cls2, cls2, cls2, Boolean.TYPE}, Integer.valueOf(i10), Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13), Boolean.valueOf(z4));
            } catch (Exception e) {
                Log.e("MiShadowHelper", "Failed to call setMiShadow", e);
            }
        }
    }
}
