package Xb;

import android.annotation.SuppressLint;
import android.util.Size;
import android.view.Surface;
import com.android.camera.jacoco.JacocoIgnore;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"PrivateApi"})
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f10111a;
    public static final Method b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f10112c;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("android.hardware.camera2.utils.SurfaceUtils");
        } catch (Exception unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                f10111a = cls.getMethod("getSurfaceSize", Surface.class);
            } catch (Exception unused2) {
                f10111a = null;
            }
            try {
                b = cls.getMethod("getSurfaceFormat", Surface.class);
            } catch (Exception unused3) {
                b = null;
            }
            try {
                f10112c = cls.getMethod("isSurfaceForHwVideoEncoder", Surface.class);
            } catch (Exception unused4) {
                f10112c = null;
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public static String a(Surface surface) {
        if (surface == null) {
            return "null";
        }
        return b(surface) + "_" + d(surface);
    }

    public static int b(Surface surface) {
        Method method = b;
        if (method == null) {
            return -1;
        }
        try {
            return ((Integer) method.invoke(null, surface)).intValue();
        } catch (Exception unused) {
            return -1;
        }
    }

    public static String c(Surface surface) {
        if (surface == null) {
            return "null";
        }
        return surface + "|" + surface.isValid() + "|" + d(surface) + "|" + b(surface) + "|" + e(surface);
    }

    public static Size d(Surface surface) {
        Method method = f10111a;
        if (method != null) {
            try {
                return (Size) method.invoke(null, surface);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static boolean e(Surface surface) {
        Method method = f10112c;
        if (method == null) {
            return false;
        }
        try {
            return ((Boolean) method.invoke(null, surface)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }
}
