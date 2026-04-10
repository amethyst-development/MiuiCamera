package Ih;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Method f3822a;
    public static Method b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f3823c;
    public static Method d;
    public static Method e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Method f3824f;

    @Deprecated
    public static boolean a(int i10, @NonNull View view, int i11) {
        if (view == null || !d.f3794a.booleanValue()) {
            return false;
        }
        try {
            if (f3823c == null) {
                Class cls = Integer.TYPE;
                f3823c = View.class.getMethod("addMiBackgroundBlendColor", cls, cls);
            }
            f3823c.invoke(view, Integer.valueOf(i10), Integer.valueOf(i11));
            return true;
        } catch (Exception unused) {
            f3823c = null;
            return false;
        }
    }

    public static void b(View view) {
        if (d.f3794a.booleanValue()) {
            try {
                if (e == null) {
                    e = View.class.getMethod("clearMiBackgroundBlendColor", null);
                }
                e.invoke(view, null);
            } catch (Exception unused) {
                e = null;
            }
        }
    }

    @Deprecated
    public static synchronized boolean c(Context context) {
        if (!d.f3794a.booleanValue()) {
            return false;
        }
        return d.a(context);
    }

    public static boolean d(int i10, @NonNull View view, int i11) {
        if (view == null || !d.f3794a.booleanValue() || !d.a(view.getContext())) {
            return false;
        }
        if (i10 > 400) {
            i10 = 400;
        }
        try {
            if (f3822a == null) {
                f3822a = View.class.getMethod("setMiBackgroundBlurMode", Integer.TYPE);
            }
            f3822a.invoke(view, 1);
            if (i10 >= 0) {
                if (b == null) {
                    b = View.class.getMethod("setMiBackgroundBlurRadius", Integer.TYPE);
                }
                b.invoke(view, Integer.valueOf(i10));
            }
            return f(i11, view);
        } catch (Exception unused) {
            f3822a = null;
            b = null;
            return false;
        }
    }

    public static boolean e(int i10, View view) {
        if (!d.f3794a.booleanValue()) {
            return false;
        }
        try {
            if (f3822a == null) {
                f3822a = View.class.getMethod("setMiBackgroundBlurMode", Integer.TYPE);
            }
            f3822a.invoke(view, Integer.valueOf(i10));
            return true;
        } catch (Exception unused) {
            f3822a = null;
            return false;
        }
    }

    public static boolean f(int i10, @NonNull View view) {
        if (view == null || !d.f3794a.booleanValue()) {
            return false;
        }
        try {
            if (f3824f == null) {
                f3824f = View.class.getMethod("setMiViewBlurMode", Integer.TYPE);
            }
            f3824f.invoke(view, Integer.valueOf(i10));
            return true;
        } catch (Exception unused) {
            f3824f = null;
            return false;
        }
    }
}
