package Ih;

import android.view.View;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Method f3793a;
    public static final float[] b = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};

    public static boolean a(@NonNull View view) {
        return b(view, b);
    }

    public static boolean b(@NonNull View view, float[] fArr) {
        if (!d.f3794a.booleanValue()) {
            return false;
        }
        try {
            if (f3793a == null) {
                f3793a = View.class.getMethod("setMiBloomStroke", float[].class);
            }
            f3793a.invoke(view, fArr);
            return true;
        } catch (Exception unused) {
            f3793a = null;
            return false;
        }
    }
}
