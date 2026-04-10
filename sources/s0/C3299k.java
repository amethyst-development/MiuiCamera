package s0;

import A.O;
import A.W;
import Q1.d;
import Q1.f;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.provider.Settings;
import android.view.Surface;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import fa.AbstractBinderC2585b;
import j6.C2799d;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import w7.C3594c;

/* JADX INFO: renamed from: s0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3299k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f28124a = Wb.f.e("persist.sys.multi_display_type", 1) & 255;
    public static final boolean b;

    static {
        boolean z4 = true;
        try {
            Surface.class.getDeclaredMethod("setInverseDisplayEnable", Boolean.TYPE);
        } catch (NoSuchMethodException unused) {
            z4 = false;
        }
        b = z4;
    }

    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public static boolean a() {
        return Q1.e.c().b() == f.a.d;
    }

    public static boolean b() {
        return Q1.e.c().b() == f.a.e;
    }

    public static boolean c() {
        return f28124a == 6;
    }

    public static Rect d(Rect rect, Rect rect2, int i10) {
        Point point = new Point(rect2.centerX(), rect2.centerY());
        Point point2 = new Point(point);
        if (C3290b.d || C3294f.z()) {
            if (i10 == 0) {
                point2.offset(rect.left, rect.top);
            } else if (i10 == 90) {
                point2.x = rect.left + point.y;
                point2.y = rect.bottom - point.x;
            } else if (i10 == 180) {
                point2.x = rect.right - point.x;
                point2.y = rect.bottom - point.y;
            } else if (i10 == 270) {
                point2.x = rect.right - point.y;
                point2.y = rect.top + point.x;
            }
        }
        int iWidth = rect2.width();
        int iHeight = rect2.height();
        int i11 = point2.x;
        int i12 = iWidth / 2;
        int i13 = point2.y;
        int i14 = iHeight / 2;
        return new Rect(i11 - i12, i13 - i14, (i11 + iWidth) - i12, (i13 + iHeight) - i14);
    }

    public static Point e(Rect rect, Point point, int i10) {
        Point point2 = new Point(point);
        if (i10 == 0) {
            point2.offset(-rect.left, -rect.top);
        } else if (i10 == 90) {
            point2.x = rect.bottom - point.y;
            point2.y = point.x - rect.left;
        } else if (i10 == 180) {
            point2.x = rect.right - point.x;
            point2.y = rect.bottom - point.y;
        } else if (i10 == 270) {
            point2.x = point.y - rect.top;
            point2.y = rect.right - point.x;
        }
        return point2;
    }

    public static boolean f() {
        return !g() && C3294f.f28108n;
    }

    public static boolean g() {
        if (C3594c.c()) {
            return false;
        }
        return b;
    }

    @JacocoIgnore(ignore = false, key = "isSupportPresentationDisplay", type = 0)
    public static void h(boolean z4) {
        int i10;
        boolean z7 = true;
        if (f28124a == 2) {
            Log.d("MultiDisplay", O.b("E: NormalDisplay--switchPresentationDisplay ", z4), new Object[0]);
            IBinder service = ServiceManager.getService("power");
            if (service == null) {
                Log.d("MultiDisplay", "NormalDisplay--multi display manager service no found! ", new Object[0]);
                return;
            }
            int i11 = AbstractBinderC2585b.f22142a;
            AbstractBinderC2585b.a aVar = new AbstractBinderC2585b.a();
            aVar.f22143a = service;
            if (z4) {
                i10 = 16777210;
            } else {
                try {
                    if (Settings.System.getInt(C3290b.f28093c.getContentResolver(), "subscreen_switch", 0) != 1) {
                        z7 = false;
                    }
                    i10 = z7 ? 16777208 : 16777211;
                    Log.d("MultiDisplay", "X: NormalDisplay--SubDisplay isSubscreenOn " + z7, new Object[0]);
                } catch (RemoteException unused) {
                    Log.d("MultiDisplay", "NormalDisplay--display manager service connect fail!", new Object[0]);
                    return;
                }
            }
            aVar.u0(i10);
            Log.d("MultiDisplay", "X: NormalDisplay--SubDisplay turnOnOrOFFSubDisplay success!", new Object[0]);
            return;
        }
        if (C3594c.d() || C3594c.c()) {
            Q1.e.c().f7980a.getClass();
            try {
                if (z4) {
                    d.c.b(Q1.d.a(5), new androidx.profileinstaller.b(), Proxy.newProxyInstance(Q1.d.class.getClassLoader(), new Class[]{Class.forName("android.hardware.devicestate.DeviceStateRequest$Callback")}, new d.e()));
                } else {
                    try {
                        Class.forName("android.hardware.devicestate.DeviceStateManager").getDeclaredMethod("cancelStateRequest", null).invoke(C3290b.f28093c.getSystemService("device_state"), null);
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                        Log.w("FoldState", e);
                    }
                }
                return;
            } catch (ClassNotFoundException e2) {
                Log.w("FoldState", e2);
                return;
            }
        }
        if (c()) {
            Log.d("MultiDisplay", O.b("E: NormalDisplay--switchPresentationDisplay ", z4), new Object[0]);
            try {
                if (z4) {
                    Settings.System.putInt(C3290b.f28093c.getContentResolver(), "subscreen_display_time", Integer.MAX_VALUE);
                    C2799d.c(C3290b.f28093c);
                    Log.d("MultiDisplay", "E: NormalDisplay--switchPresentationDisplay turnOn success", new Object[0]);
                } else {
                    Settings.System.putInt(C3290b.f28093c.getContentResolver(), "subscreen_display_time", 10000);
                    C2799d.b(C3290b.f28093c, C2799d.a());
                    Log.d("MultiDisplay", "E: NormalDisplay--switchPresentationDisplay turnOff success", new Object[0]);
                }
            } catch (Exception e4) {
                Log.e("MultiDisplay", W.d(e4, "reflect exception: "), new Object[0]);
            }
        }
    }
}
