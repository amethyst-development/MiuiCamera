package Jh;

import Ci.b;
import android.view.View;
import android.view.Window;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f4126a;

    static {
        try {
            Class cls = Integer.TYPE;
            f4126a = b.b(Window.class, "setExtraFlags", cls, cls);
        } catch (Exception unused) {
            f4126a = null;
        }
    }

    public static boolean a(Window window, int i10) {
        boolean z4 = false;
        Method method = f4126a;
        if (method == null) {
            return false;
        }
        if (i10 == 0) {
            window.clearFlags(Integer.MIN_VALUE);
        } else {
            window.addFlags(Integer.MIN_VALUE);
            View decorView = window.getDecorView();
            if (i10 == 1) {
                decorView.setSystemUiVisibility(8208);
            } else {
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8209));
            }
        }
        if (i10 == 0) {
            window.clearFlags(67108864);
        } else {
            window.setFlags(67108864, 67108864);
        }
        try {
            if (i10 == 0) {
                method.invoke(window, 0, 17);
            } else {
                method.invoke(window, Integer.valueOf(i10 == 1 ? 17 : 1), 17);
            }
            z4 = true;
            return true;
        } catch (Exception unused) {
            return z4;
        }
    }
}
