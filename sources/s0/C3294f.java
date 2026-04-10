package s0;

import A.C0594m2;
import A.J;
import A.W;
import A3.C0714o0;
import A3.H;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.provider.MiuiSettings;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.CameraAppImpl;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.faceunity.core.camera.FUCameraConstants;
import h2.C2675b;
import j6.C2799d;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Optional;
import w7.C3594c;

/* JADX INFO: renamed from: s0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3294f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f28098a = -1;
    public static int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f28099c = null;
    public static Boolean d = null;
    public static Boolean e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f28100f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f28101g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f28102h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f28103i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f28104j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f28105k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static float f28106l = 1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Boolean f28107m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f28108n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f28109o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static float f28110p = 1.0f;

    public static int A(float f10) {
        float f11 = f28106l;
        if (f11 != 3.5f) {
            f10 = (f10 / 3.5f) * f11;
        }
        return Math.round(f10);
    }

    public static Rect B(int i10, Rect rect, Size size) {
        Rect rect2 = new Rect();
        if (i10 == 0) {
            rect2.set(rect);
        } else if (i10 == 90) {
            rect2.set(rect.top, size.getWidth() - rect.right, rect.bottom, size.getWidth() - rect.left);
        } else if (i10 == 180) {
            rect2.set(size.getWidth() - rect.right, size.getHeight() - rect.bottom, size.getWidth() - rect.left, size.getHeight() - rect.top);
        } else if (i10 == 270) {
            rect2.set(size.getHeight() - rect.bottom, rect.left, size.getHeight() - rect.top, rect.right);
        }
        return rect2;
    }

    public static C3295g a(Context context, int i10, int i11, k3.g gVar) {
        C3295g c3295g = new C3295g();
        c3295g.f28111a = i10;
        c3295g.b = i11;
        c3295g.f28112c = Math.max(i10, i11);
        c3295g.d = Math.min(i10, i11);
        c3295g.e = r();
        c3295g.f28113f = m();
        c3295g.f28115h = gVar;
        if (gVar == null) {
            c3295g.f28114g = c3295g.f28112c * 9 <= c3295g.d * 16 ? k3.k.f23204c : k3.k.b;
        } else {
            c3295g.f28114g = gVar.s();
        }
        if (context != null) {
            c3295g.f28116i = new WeakReference<>(context.getResources());
        }
        return c3295g;
    }

    public static int b(float f10) {
        return Math.round(f28106l * f10);
    }

    public static int c(int i10, int i11, boolean z4) {
        int i12;
        int i13;
        int i14;
        int i15;
        if (i10 < i11) {
            i13 = i10;
            i12 = i11;
        } else {
            i12 = i10;
            i13 = i11;
        }
        double d10 = ((double) i12) / ((double) i13);
        double d11 = d10 - 1.7777777777777777d;
        if ((Math.abs(d10 - 1.3333333333333333d) > Math.abs(d11) || Math.abs(d10 - 1.5d) < 0.02d) && Math.abs(d11) <= Math.abs(d10 - 2.0d)) {
            return 1;
        }
        if (i10 < i11) {
            i15 = i10;
            i14 = i11;
        } else {
            i14 = i10;
            i15 = i11;
        }
        double d12 = ((double) i14) / ((double) i15);
        double d13 = d12 - 1.7777777777777777d;
        if ((Math.abs(d12 - 1.3333333333333333d) > Math.abs(d13) || Math.abs(d12 - 1.5d) < 0.02d) && Math.abs(d13) > Math.abs(d12 - 2.0d)) {
            return 3;
        }
        return (z4 && i10 == i11) ? 4 : 0;
    }

    public static Rect d(Display display) {
        return (Rect) Optional.ofNullable(display).map(new H(29)).map(new C3292d(0)).orElse(null);
    }

    public static int e() {
        if (C3594c.c()) {
            return 7;
        }
        return (C3594c.f29859c || C3594c.d()) ? 4 : 1;
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public static int f(@Nullable Activity activity) {
        int iIntValue = z() ? ((Integer) Optional.ofNullable(activity).map(new C0714o0(26)).map(new J(23)).map(new C2675b(5)).orElse(0)).intValue() : 0;
        if (t()) {
            iIntValue = iIntValue != 0 ? 2 : 0;
        }
        return g(iIntValue);
    }

    public static int g(int i10) {
        if (i10 == 1) {
            return 90;
        }
        if (i10 == 2) {
            return 180;
        }
        if (i10 != 3) {
            return 0;
        }
        return FUCameraConstants.FRONT_CAMERA_ORIENTATION;
    }

    public static Rect h(int i10) {
        Rect rectG = C3290b.g(5);
        Rect rectP = C3290b.p(i10);
        rectP.offset(-rectG.left, -rectG.top);
        return rectP;
    }

    public static int i() {
        Resources resources;
        int identifier;
        if (b == -1) {
            CameraAppImpl cameraAppImpl = C3290b.f28093c;
            int dimensionPixelSize = 0;
            if (Ih.k.a(cameraAppImpl) && (identifier = (resources = cameraAppImpl.getResources()).getIdentifier("navigation_bar_height", "dimen", "android")) > 0) {
                dimensionPixelSize = resources.getDimensionPixelSize(identifier);
            }
            b = dimensionPixelSize;
            Log.v("DisplayHelper", "navBarHeight=" + b);
        }
        return b;
    }

    public static Size j() {
        return new Size(f28103i, f28102h);
    }

    public static int k(int i10) {
        return (360 - i10) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
    }

    public static int l(int i10, int i11) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 90) {
            return 0;
        }
        if (i10 == 180) {
            return 9;
        }
        if (i10 != 270) {
            return i11;
        }
        return 8;
    }

    public static int m() {
        if (f28098a == -1) {
            int iG = Ih.k.g(C3290b.f28093c);
            C0594m2.k(iG, "StatusBarHeight=", "DisplayHelper");
            f28098a = iG;
        }
        return f28098a;
    }

    @JacocoForceIgnore
    public static int n(int i10, int i11) {
        double d10 = ((double) i10) / ((double) i11);
        if (Math.abs((((double) f28100f) / ((double) f28101g)) - d10) >= 0.02d) {
            double d11 = d10 - 1.7777777777777777d;
            if (Math.abs(d10 - 1.3333333333333333d) > Math.abs(d11) || Math.abs(d10 - 1.5d) < 0.02d) {
                return Math.abs(d11) > Math.abs(d10 - 2.0d) ? 3 : 1;
            }
            if (d10 == 1.0d) {
                return 4;
            }
            if (Math.abs(d10 - 2.390000104904175d) < 0.02d) {
                return 5;
            }
        } else {
            if (!C3290b.b()) {
                return 3;
            }
            if (!C3594c.d() && !C3594c.f29859c) {
                return 3;
            }
        }
        return 0;
    }

    @JacocoIgnore(ignore = false, key = "isPad", type = 0)
    public static boolean o(Context context) {
        try {
            return Settings.System.getInt(context.getContentResolver(), "miui_dkt_mode") != 0;
        } catch (Exception e2) {
            Log.w("DisplayHelper", W.d(e2, "Failed to read MIUI_DKT_MODE settings "), new Object[0]);
            return false;
        }
    }

    public static void p(@NonNull Context context) {
        b = -1;
        f28098a = -1;
        f28099c = null;
        d = null;
        e = null;
        if (context == null) {
            return;
        }
        boolean z4 = context instanceof Activity;
        Display display = z4 ? context.getDisplay() : ((DisplayManager) context.getSystemService("display")).getDisplay(0);
        if (display == null) {
            Log.w("DisplayHelper", "initialize: default display is null", new Object[0]);
            return;
        }
        Point point = new Point();
        display.getRealSize(point);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getRealMetrics(displayMetrics);
        if (C3299k.c() && display.getDisplayId() == C2799d.a()) {
            f28104j = Math.max(point.x, point.y);
            f28105k = Math.min(point.x, point.y);
        } else {
            f28104j = Math.min(point.x, point.y);
            f28105k = Math.max(point.x, point.y);
        }
        f28106l = displayMetrics.density;
        Rect bounds = ((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics().getBounds();
        f28100f = bounds.height();
        int iWidth = bounds.width();
        f28101g = iWidth;
        f28102h = Math.max(iWidth, f28100f);
        int iMin = Math.min(f28101g, f28100f);
        f28103i = iMin;
        if (f28102h / iMin >= 1.7777778f) {
            Log.w("DisplayHelper", "invalid app bound size( w > h ).", new Object[0]);
            f28101g = f28103i;
            f28100f = f28102h;
        }
        if (!Boolean.TRUE.equals(f28107m)) {
            Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        boolean z7 = context.getResources().getConfiguration().smallestScreenWidthDp >= 600 && f28104j * 16 > f28105k * 9;
        f28107m = Boolean.valueOf(z7);
        f28108n = z7 && context.getResources().getConfiguration().orientation == 2;
        f28109o = z4 && (C3594c.d() || C3594c.c()) && ((Activity) context).isInMultiWindowMode() && context.getResources().getConfiguration().smallestScreenWidthDp < 600 && Q1.a.b() != 1;
        Log.i("DisplayHelper", String.format(Locale.ENGLISH, "windowSize=%dx%d boundSize=%dx%d density=%.4f ori=%b mw=%b sl=%b", Integer.valueOf(f28104j), Integer.valueOf(f28105k), Integer.valueOf(f28101g), Integer.valueOf(f28100f), Float.valueOf(f28106l), Boolean.valueOf(f28108n), Boolean.valueOf(f28109o), f28107m), new Object[0]);
    }

    public static boolean q(int i10, int i11) {
        if (i10 < i11) {
            i11 = i10;
            i10 = i11;
        }
        return Math.abs((((double) i10) / ((double) i11)) - 1.3333333333333333d) < 0.02d;
    }

    public static boolean r() {
        if (f28099c == null) {
            f28099c = Boolean.valueOf(Wb.f.e("ro.miui.notch", 0) == 1);
        }
        return f28099c.booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public static boolean s() {
        return u() || t();
    }

    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public static boolean t() {
        return C3594c.c() && ((float) f28105k) / ((float) f28104j) <= 1.7777778f;
    }

    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public static boolean u() {
        return C3594c.d() && ((float) f28105k) / ((float) f28104j) >= 1.7777778f;
    }

    public static boolean v() {
        boolean z4;
        if (e == null) {
            try {
                z4 = MiuiSettings.Global.getBoolean(C3290b.f28093c.getContentResolver(), "force_fsg_nav_bar");
            } catch (Throwable unused) {
                z4 = false;
            }
            e = Boolean.valueOf(z4);
        }
        return e.booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public static boolean w() {
        return ((float) f28105k) / ((float) f28104j) <= 1.0f;
    }

    @JacocoForceIgnore
    public static boolean x() {
        if (d == null) {
            try {
                d = Boolean.valueOf(Settings.Global.getInt(C3290b.f28093c.getContentResolver(), "force_black_v2", 0) == 1);
            } catch (Exception e2) {
                Log.w("DisplayHelper", "Settings Global getInt error", e2);
            }
        }
        Boolean bool = d;
        return bool != null && bool.booleanValue();
    }

    public static boolean y() {
        DisplayCutout cutout = ((WindowManager) C3290b.f28093c.getSystemService("window")).getDefaultDisplay().getCutout();
        if (cutout != null) {
            Rect boundingRectLeft = cutout.getBoundingRectLeft();
            Rect boundingRectRight = cutout.getBoundingRectRight();
            Rect boundingRectTop = cutout.getBoundingRectTop();
            Rect boundingRectBottom = cutout.getBoundingRectBottom();
            i = boundingRectLeft.isEmpty() ? -1 : 0;
            if (!boundingRectTop.isEmpty()) {
                i = 1;
            }
            if (!boundingRectRight.isEmpty()) {
                i = 2;
            }
            if (!boundingRectBottom.isEmpty()) {
                i = 3;
            }
            Log.d("DisplayHelper", "getCutoutInfo:" + i + ",displayCutout:" + cutout, new Object[0]);
        }
        return 2 == i;
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public static boolean z() {
        if (t()) {
            return true;
        }
        Boolean bool = f28107m;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!C3594c.d() && !C3594c.f29859c) {
            return false;
        }
        Log.w("DisplayHelper", "supportLandscape invalid.", new Object[0]);
        Rect bounds = ((WindowManager) C3290b.f28093c.getSystemService("window")).getCurrentWindowMetrics().getBounds();
        return Math.max(bounds.width(), bounds.height()) * 9 < Math.min(bounds.width(), bounds.height()) * 16;
    }
}
