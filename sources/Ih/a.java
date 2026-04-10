package Ih;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.core.view.InputDeviceCompat;
import androidx.fragment.app.FragmentTransaction;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static miuix.view.d b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Point f3786a = new Point(-1, -1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap<Integer, n> f3787c = new ConcurrentHashMap<>();
    public static final Object d = new Object();
    public static final Object e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f3788f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile Boolean f3789g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile int f3790h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile int f3791i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile int f3792j = -1;

    public static n a(Context context) {
        int iHashCode = context.getResources().hashCode();
        ConcurrentHashMap<Integer, n> concurrentHashMap = f3787c;
        n nVar = concurrentHashMap.get(Integer.valueOf(iHashCode));
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = new n();
        concurrentHashMap.put(Integer.valueOf(iHashCode), nVar2);
        return nVar2;
    }

    public static Point b(Context context) {
        Point point = f3786a;
        if (point.x == -1 && point.y == -1) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            synchronized (point) {
                o.c(windowManager, context, point);
            }
        }
        return point;
    }

    public static int c(Context context) {
        if (f3790h == -1) {
            synchronized (e) {
                try {
                    if (f3790h == -1) {
                        f3790h = k.g(context);
                        int i10 = context.getResources().getConfiguration().densityDpi;
                    }
                } finally {
                }
            }
        }
        return f3790h;
    }

    public static n d(Context context, @Nullable Configuration configuration) {
        n nVarA = a(context);
        k(context, nVarA, configuration, false);
        return nVarA;
    }

    public static Point e(Context context) {
        n nVarA = a(context);
        if (nVarA.f3834a) {
            m(context, nVarA);
        }
        return nVarA.f3835c;
    }

    public static boolean f(Context context) {
        return (a(context).f3837g & 8192) != 0;
    }

    public static boolean g(Context context) {
        if (f3789g == null) {
            synchronized (d) {
                try {
                    if (f3789g == null) {
                        f3789g = Boolean.valueOf(k.i(context));
                    }
                } finally {
                }
            }
        }
        return f3789g.booleanValue();
    }

    public static void h() {
        Point point = f3786a;
        synchronized (point) {
            if (point.x != -1 || point.y != -1) {
                point.x = -1;
                point.y = -1;
            }
        }
        synchronized (d) {
            f3789g = null;
        }
        synchronized (f3788f) {
            f3791i = -1;
            f3792j = -1;
        }
        synchronized (e) {
            f3790h = -1;
        }
    }

    public static synchronized void i(Context context) {
        n nVarA = a(context);
        nVarA.b = true;
        nVarA.f3834a = true;
    }

    public static void j(Context context) {
        f3787c.remove(Integer.valueOf(context.getResources().hashCode()));
    }

    public static void k(Context context, n nVar, @Nullable Configuration configuration, boolean z4) {
        Window window;
        boolean z7;
        if (nVar == null) {
            return;
        }
        if (nVar.f3834a || z4) {
            if (configuration != null) {
                n(configuration, nVar);
            } else {
                m(context, nVar);
            }
            if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null) {
                int i10 = window.getAttributes().width;
                Point point = nVar.f3835c;
                boolean z10 = true;
                if (i10 < 0 || point.x == window.getAttributes().width) {
                    z7 = false;
                } else {
                    point.x = window.getAttributes().width;
                    z7 = true;
                }
                if (window.getAttributes().height < 0 || point.y == window.getAttributes().height) {
                    z10 = z7;
                } else {
                    point.y = window.getAttributes().height;
                }
                if (z10) {
                    if (configuration == null) {
                        configuration = context.getResources().getConfiguration();
                    }
                    float f10 = configuration.densityDpi / 160.0f;
                    Point point2 = nVar.d;
                    point2.set(k.p(f10, point.x), k.p(f10, point.y));
                    nVar.f3836f = Di.a.a(point2.x, point2.y);
                }
            }
        }
        if (nVar.b || z4) {
            l(context, nVar);
        }
    }

    public static void l(Context context, n nVar) {
        float f10;
        if (nVar.f3834a) {
            m(context, nVar);
        }
        Point pointB = b(context);
        Configuration configuration = context.getResources().getConfiguration();
        Point point = nVar.f3835c;
        float f11 = (point.x + 0.0f) / pointB.x;
        float f12 = (point.y + 0.0f) / pointB.y;
        if (!configuration.toString().contains("mWindowingMode=freeform") || (f11 > 0.9f && f12 > 0.9f)) {
            nVar.f3837g &= -8193;
        } else {
            int i10 = point.x;
            float f13 = i10 != 0 ? (point.y * 1.0f) / i10 : 0.0f;
            if (f13 <= 0.0f) {
                nVar.f3837g = 0;
            } else if (f13 >= 0.74f && f13 < 0.76f) {
                nVar.f3837g = 8195;
            } else if (f13 >= 1.32f && f13 < 1.34f) {
                nVar.f3837g = 8194;
            } else if (f13 < 1.76f || f13 >= 1.79f) {
                nVar.f3837g = 8196;
            } else {
                nVar.f3837g = 8193;
            }
        }
        if ((nVar.f3837g & 8192) == 0) {
            int i11 = pointB.x;
            int i12 = pointB.y;
            if (i11 > i12) {
                f10 = point.x / (i11 + 0.0f);
            } else {
                float f14 = point.x / (i11 + 0.0f);
                f10 = f14 >= 0.95f ? point.y / (i12 + 0.0f) : f14;
            }
            if (f10 >= 0.0f && f10 < 0.4f) {
                nVar.f3837g = FragmentTransaction.TRANSIT_FRAGMENT_OPEN;
            } else if (f10 >= 0.4f && f10 < 0.6f) {
                nVar.f3837g = InputDeviceCompat.SOURCE_TOUCHSCREEN;
            } else if (f10 < 0.6f || f10 >= 0.8f) {
                nVar.f3837g = 0;
            } else {
                nVar.f3837g = FragmentTransaction.TRANSIT_FRAGMENT_FADE;
            }
        }
        nVar.b = false;
    }

    public static void m(Context context, n nVar) {
        o.d(context, nVar.f3835c);
        float f10 = context.getResources().getConfiguration().densityDpi / 160.0f;
        nVar.e = f10;
        Point point = nVar.d;
        Point point2 = nVar.f3835c;
        point.set(k.p(f10, point2.x), k.p(f10, point2.y));
        nVar.f3836f = Di.a.a(point.x, point.y);
        nVar.f3834a = false;
    }

    public static void n(Configuration configuration, n nVar) {
        if (b == null) {
            b = new miuix.view.d(configuration);
        }
        float f10 = configuration.densityDpi;
        float f11 = f10 / 160.0f;
        float f12 = (b.d * 1.0f) / f10;
        nVar.e = f11;
        float f13 = f11 * f12;
        nVar.f3835c.set(k.b(f13, configuration.screenWidthDp), k.b(f13, configuration.screenHeightDp));
        Point point = nVar.d;
        point.set(Math.round(configuration.screenWidthDp * f12), Math.round(configuration.screenHeightDp * f12));
        nVar.f3836f = Di.a.a(point.x, point.y);
        nVar.f3834a = false;
    }
}
