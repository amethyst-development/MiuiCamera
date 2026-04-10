package miuix.autodensity;

import A.M2;
import A3.H2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.market.sdk.utils.Constants$Properties;
import com.xiaomi.onetrack.util.ab;
import ii.C2780a;
import ii.C2781b;
import miuix.core.util.SystemProperties;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25602a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f25603c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public DisplayMetrics f25611m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public d f25612n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final d f25613o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f25616r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f25617s;
    public boolean d = false;

    @Deprecated
    public boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25604f = 160;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25605g = 160;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25606h = 160;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f25607i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f25608j = 0.0d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f25609k = 0.0d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f25610l = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Point f25614p = new Point();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Point f25615q = new Point();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f25618t = true;

    public h(@NonNull Context context, @NonNull Display display) {
        boolean z4 = false;
        this.f25611m = null;
        int displayId = display.getDisplayId();
        this.f25602a = displayId;
        this.b = display.getName();
        int i10 = C2781b.f22804a;
        if (C2780a.f22803i && display.getDisplayId() == C2781b.f22804a) {
            z4 = true;
        }
        this.f25603c = z4;
        if (z4) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            this.f25611m = displayMetrics;
            display.getRealMetrics(displayMetrics);
            this.f25612n = new d(this.f25611m);
        }
        this.f25613o = new d(context.getResources().getConfiguration());
        if (M2.h()) {
            M2.j("DisplayDensityConfig init id:" + displayId);
        }
        a(context, display, context.getResources().getConfiguration());
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:242:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Context context, @NonNull Display display, Configuration configuration) {
        int i10;
        int i11;
        DisplayMetrics displayMetrics;
        d dVar;
        int i12;
        String str;
        double d;
        double d10;
        h hVar;
        String str2;
        double d11;
        float f10;
        double dMin;
        float fMax;
        float f11;
        d dVar2;
        int i13;
        d dVar3;
        if (this.f25613o == null) {
            Log.w("AutoDensity", "AutoDensity doesn't init, updateConfig failed id:" + this.f25602a);
            return;
        }
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        this.f25611m = displayMetrics2;
        display.getRealMetrics(displayMetrics2);
        DisplayMetrics displayMetrics3 = this.f25611m;
        Point point = this.f25614p;
        point.set(0, 0);
        Display.Mode[] supportedModes = display.getSupportedModes();
        for (int i14 = 0; i14 < supportedModes.length; i14++) {
            Display.Mode mode = supportedModes[i14];
            if (M2.h()) {
                M2.j("\tupdatePhysicalSizeFromDisplay mode" + i14 + " " + mode);
            }
            point.x = Math.max(mode.getPhysicalWidth(), point.x);
            point.y = Math.max(mode.getPhysicalHeight(), point.y);
        }
        if (M2.h()) {
            M2.j("\tupdatePhysicalSizeFromDisplay mPhysicalScreenSize " + point);
        }
        if (M2.h()) {
            M2.j("\tupdateDeviceDisplayInfo context.densityDpi " + context.getResources().getConfiguration().densityDpi);
        }
        if (this.f25602a != C2781b.f22804a || (dVar3 = this.f25612n) == null) {
            d dVar4 = this.f25612n;
            i10 = SystemProperties.getInt("ro.sf.lcd_density", dVar4 != null ? dVar4.d : -1);
        } else {
            try {
                i10 = SystemProperties.getInt("ro.sf.lcd_sec_density", dVar3.d);
            } catch (Exception unused) {
                i10 = this.f25612n.d;
            }
        }
        if (i10 == -1) {
            i10 = displayMetrics3.densityDpi;
            H2.k(i10, "warning!! can not get default dpi!! use defaultDisplayMetrics.densityDpi instead of it: ", "AutoDensity");
        }
        if (M2.h()) {
            M2.j("\tupdateDeviceDisplayInfo getDeviceDefaultDpi " + i10);
        }
        this.f25604f = i10;
        this.f25607i = 1.0f;
        int i15 = point.x;
        int i16 = point.y;
        Point point2 = this.f25615q;
        point2.set(i15, i16);
        if (g.d) {
            String str3 = SystemProperties.get("persist.sys.miui_resolution", null);
            if (M2.h()) {
                M2.j("screenResolution: " + str3);
            }
            if (!TextUtils.isEmpty(str3)) {
                String[] strArrSplit = str3.split(ab.b);
                point2.set(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]));
            }
            if (point2.y != point.y) {
                this.f25604f = (i10 * point2.x) / point.x;
            }
        }
        if (M2.h()) {
            M2.j("\tupdateDeviceDisplayInfo getDeviceDefaultDisplayDpi " + displayMetrics3.densityDpi);
        }
        if (C2780a.f22801g && C2781b.c(context)) {
            this.f25607i = 1.0f;
        } else {
            try {
                int i17 = Settings.System.getInt(context.getContentResolver(), "key_screen_zoom_level", 1);
                if (i17 > 1) {
                    this.f25607i = 1.05f;
                } else if (i17 < 1) {
                    this.f25607i = b.f25592a;
                } else {
                    this.f25607i = 1.0f;
                }
                i11 = Settings.Secure.getInt(context.getContentResolver(), "display_density_forced");
            } catch (Exception e) {
                Log.d("AutoDensity", "\tgetAccessibilityDpi Exception: " + e);
                i11 = -1;
            }
            if (i11 == -1) {
                i11 = this.f25604f;
            }
            this.f25606h = i11;
            this.f25605g = (int) Math.floor(this.f25604f * this.f25607i);
            if (M2.h()) {
                M2.j("\tupdateDisplayInfo currentDefaultDpi=" + this.f25604f + " mCurrentForcedDpi=" + this.f25606h + " mCurrentAccessibilityDpi=" + this.f25605g + " delta=" + this.f25607i + " logicSize=" + point2 + " physicalSize=" + point);
            }
            if (M2.h()) {
                M2.j("DisplayDensityConfig updateDeviceDisplayInfo display-displayMetrics " + this.f25611m);
                M2.j("\t\t\tdisplay:" + display);
            }
            displayMetrics = this.f25611m;
            if (this.f25612n == null && displayMetrics != null) {
                this.f25612n = new d(displayMetrics);
            }
            if ((!C2780a.f22803i && display.getDisplayId() == C2781b.f22804a) && (i13 = configuration.densityDpi) != this.f25605g && i13 != this.f25606h) {
                if (M2.h()) {
                    M2.j(" <- DisplayDensityConfig id:" + this.f25602a + " name:" + this.b + " updateConfig return: newConfig may has been modified by autodensity newConfig.densityDpi=" + configuration.densityDpi + " accessibilityDpi=" + this.f25605g + " forcedDpi=" + this.f25606h);
                    return;
                }
                return;
            }
            if (!M2.h()) {
                M2.j("DisplayDensityConfig id:" + this.f25602a + " name:" + this.b + " updateConfig " + configuration + " context " + context);
            }
            int i18 = context.getResources().getDisplayMetrics().densityDpi;
            dVar = this.f25612n;
            if (dVar != null && displayMetrics != null) {
                float f12 = displayMetrics.density;
                dVar.e = f12;
                float f13 = displayMetrics.scaledDensity;
                dVar.f26595f = f13;
                dVar.d = displayMetrics.densityDpi;
                dVar.f26596g = f13 / f12;
                dVar.f26593a = (int) ((displayMetrics.widthPixels / f12) + 0.5f);
                dVar.b = (int) ((displayMetrics.heightPixels / f12) + 0.5f);
            }
            if (M2.h()) {
                M2.j("DisplayDensityConfig id:" + this.f25602a + " name:" + this.b + " updateConfig newConfig.densityDpi=" + configuration.densityDpi + " defaultDpi=" + this.f25604f + " forceDpi=" + this.f25606h + " accessibilityDpi=" + this.f25605g);
            }
            d dVar5 = new d(configuration);
            this.f25612n = dVar5;
            Ih.a.b = dVar5;
            Point point3 = this.f25614p;
            Point point4 = this.f25615q;
            DisplayMetrics displayMetrics4 = context.getResources().getDisplayMetrics();
            if (M2.h()) {
                M2.j("physical size: " + point3 + " cur size: " + point4 + ", display xdpi: " + displayMetrics4.xdpi + ", ydpi: " + displayMetrics4.ydpi);
            }
            float fMax2 = Math.max(displayMetrics4.xdpi, displayMetrics4.ydpi);
            float fMin = Math.min(displayMetrics4.xdpi, displayMetrics4.ydpi);
            float fMax3 = Math.max(point3.x, point3.y);
            float fMin2 = Math.min(point3.x, point3.y);
            float fMax4 = Math.max(point4.x, point4.y);
            float fMin3 = Math.min(point4.x, point4.y);
            if (this.e) {
                fMin2 = fMin3;
                fMax3 = fMax4;
            } else {
                if (Ec.a.f2221a == -1) {
                    Ec.a.f2221a = SystemProperties.getInt(Constants$Properties.RO_MIUI_UI_VERSION_CODE, 0);
                }
                if (Ec.a.f2221a < 14 || (Build.VERSION.SDK_INT >= 35 && !this.d)) {
                }
            }
            float f14 = fMax3 / fMax2;
            float f15 = fMin2 / fMin;
            this.f25616r = Math.max(f15, f14);
            this.f25617s = Math.min(f15, f14);
            float fSqrt = (float) Math.sqrt(Math.pow(f15, 2.0d) + Math.pow(f14, 2.0d));
            i12 = this.f25610l;
            Point point5 = this.f25615q;
            if (i12 <= 0) {
                if (M2.h()) {
                    M2.j("Screen inches : " + fSqrt + ", ppi-user:" + this.f25610l + ", physicalX:" + f14 + " physicalY:" + f15 + ", logicalX:" + point5.x + " logicalY:" + point5.y + ",min size inches: " + (Math.min(f15, f14) / 2.8f));
                }
                d = this.f25610l;
                str = "AutoDensity";
            } else {
                str = "AutoDensity";
                double dSqrt = Math.sqrt(Math.pow(fMin3, 2.0d) + Math.pow(fMax4, 2.0d)) / ((double) fSqrt);
                if (C2780a.f22801g && fMax4 / displayMetrics4.density <= 640.0f && (k.f25621c != 0 || k.d != 0)) {
                    dSqrt = k.d;
                }
                d = dSqrt;
                if (M2.h()) {
                    M2.j("Screen inches : " + fSqrt + ", ppi:" + d + ", physicalX:" + f14 + " physicalY:" + f15 + ", logicalX:" + point5.x + " logicalY:" + point5.y + ",min size inches: " + (Math.min(f15, f14) / 2.8f));
                }
            }
            d10 = !j.f25619a ? M2.f108a : 0.0f;
            if (d10 >= 0.0d) {
                hVar = this;
                hVar.f25618t = false;
                str2 = str;
                Log.d(str2, "disable auto density in debug mode");
            } else {
                hVar = this;
                str2 = str;
                hVar.f25618t = true;
            }
            d11 = hVar.f25609k;
            if (d11 <= 0.0d) {
                hVar.f25608j = d11;
                if (M2.h()) {
                    M2.j("updateDeviceScale by userDeviceScale " + hVar.f25609k);
                }
                f10 = 1.0f;
            } else {
                if (M2.h()) {
                    M2.j("updateDeviceScale by calcu " + hVar.f25608j);
                }
                float f16 = hVar.f25616r;
                float f17 = hVar.f25617s;
                boolean z4 = hVar.f25603c;
                float f18 = b.f25592a;
                float f19 = k.f25620a;
                if (f19 == 0.0f && k.b == 0.0f) {
                    dMin = 1.0d;
                    if (!C2780a.e) {
                        if (C2780a.b) {
                            fMax = Math.max(1.0f, Math.min((f16 / 9.3f) * 1.06f, 1.15f));
                        } else if (!C2780a.f22799c) {
                            if (z4) {
                                fMax = 0.94f;
                            } else {
                                f10 = 1.0f;
                                dMin = Math.min(1.0f, f17 / 2.8f);
                            }
                        }
                        dMin = fMax;
                    } else if (!"cetus".contentEquals(Build.DEVICE)) {
                        dMin = Math.min(1.0f, f17 / 2.8f);
                    }
                    f10 = 1.0f;
                } else {
                    f10 = 1.0f;
                    boolean z7 = C2780a.f22800f;
                    float f20 = k.b;
                    if (z7 || C2780a.f22802h) {
                        Point pointB = Ih.a.b(context);
                        if (Math.min(pointB.x, pointB.y) > 640) {
                            f19 = f20;
                        }
                    }
                    if (!C2780a.f22801g || !C2781b.c(context)) {
                        f20 = f19;
                    }
                    dMin = f20;
                }
                if (M2.h()) {
                    M2.j("getDeviceScale " + dMin);
                }
                hVar.f25608j = dMin;
            }
            if (d10 <= 0.0d) {
                d10 = hVar.f25608j;
            }
            if (C2780a.f22801g || !C2781b.c(context)) {
                int i19 = hVar.f25604f;
                if (M2.h()) {
                    M2.j("default dpi: " + i19);
                }
                if (Process.isIsolated()) {
                    if (i19 != -1) {
                        f11 = hVar.f25607i;
                        if (M2.h()) {
                            M2.j("accessibility dpi: " + hVar.f25605g + ", delta: " + f11);
                        }
                    }
                    double d12 = d10 * ((double) f11);
                    double d13 = (C2780a.f22799c ? 211.0d : (d * 1.1398963928222656d) * d12) / ((double) hVar.f25605g);
                    dVar2 = hVar.f25612n;
                    if (dVar2 != null) {
                        int iRound = (int) Math.round(((double) dVar2.d) * d13);
                        if (M2.h()) {
                            M2.j("DisplayDensityConfig id:" + hVar.f25602a + "updateConfig deviceScale:" + d12 + " scale:" + d13);
                        }
                        d dVar6 = hVar.f25612n;
                        if (dVar6 != null) {
                            int i20 = dVar6.f26593a;
                            d dVar7 = hVar.f25613o;
                            dVar7.f26593a = i20;
                            dVar7.b = dVar6.b;
                            dVar7.f26594c = iRound;
                            dVar7.d = iRound;
                            float f21 = iRound / 160.0f;
                            dVar7.e = f21;
                            dVar7.f26596g = (float) (((double) dVar6.f26596g) * d13);
                            dVar7.f26595f = f21 * dVar6.f26596g;
                        }
                    }
                    if (M2.h()) {
                        M2.j("  Config changed. OriginConfig(" + hVar.f25612n + ")\n\tTargetConfig(" + hVar.f25613o + ")");
                        return;
                    }
                    return;
                }
                Log.d(str2, "getAccessibilityDelta failed reason: this process is isolated");
            } else if (M2.h()) {
                M2.j("in flip external screen delta: 1.0f");
            }
            f11 = f10;
            double d122 = d10 * ((double) f11);
            double d132 = (C2780a.f22799c ? 211.0d : (d * 1.1398963928222656d) * d122) / ((double) hVar.f25605g);
            dVar2 = hVar.f25612n;
            if (dVar2 != null) {
            }
            if (M2.h()) {
            }
        }
        i11 = -1;
        if (i11 == -1) {
        }
        this.f25606h = i11;
        this.f25605g = (int) Math.floor(this.f25604f * this.f25607i);
        if (M2.h()) {
        }
        if (M2.h()) {
        }
        displayMetrics = this.f25611m;
        if (this.f25612n == null) {
            this.f25612n = new d(displayMetrics);
        }
        if (!C2780a.f22803i && display.getDisplayId() == C2781b.f22804a) {
        }
        if (!M2.h()) {
        }
        int i182 = context.getResources().getDisplayMetrics().densityDpi;
        dVar = this.f25612n;
        if (dVar != null) {
            float f122 = displayMetrics.density;
            dVar.e = f122;
            float f132 = displayMetrics.scaledDensity;
            dVar.f26595f = f132;
            dVar.d = displayMetrics.densityDpi;
            dVar.f26596g = f132 / f122;
            dVar.f26593a = (int) ((displayMetrics.widthPixels / f122) + 0.5f);
            dVar.b = (int) ((displayMetrics.heightPixels / f122) + 0.5f);
        }
        if (M2.h()) {
        }
        d dVar52 = new d(configuration);
        this.f25612n = dVar52;
        Ih.a.b = dVar52;
        Point point32 = this.f25614p;
        Point point42 = this.f25615q;
        DisplayMetrics displayMetrics42 = context.getResources().getDisplayMetrics();
        if (M2.h()) {
        }
        float fMax22 = Math.max(displayMetrics42.xdpi, displayMetrics42.ydpi);
        float fMin4 = Math.min(displayMetrics42.xdpi, displayMetrics42.ydpi);
        float fMax32 = Math.max(point32.x, point32.y);
        float fMin22 = Math.min(point32.x, point32.y);
        float fMax42 = Math.max(point42.x, point42.y);
        float fMin32 = Math.min(point42.x, point42.y);
        if (this.e) {
        }
        float f142 = fMax32 / fMax22;
        float f152 = fMin22 / fMin4;
        this.f25616r = Math.max(f152, f142);
        this.f25617s = Math.min(f152, f142);
        float fSqrt2 = (float) Math.sqrt(Math.pow(f152, 2.0d) + Math.pow(f142, 2.0d));
        i12 = this.f25610l;
        Point point52 = this.f25615q;
        if (i12 <= 0) {
        }
        d10 = !j.f25619a ? M2.f108a : 0.0f;
        if (d10 >= 0.0d) {
        }
        d11 = hVar.f25609k;
        if (d11 <= 0.0d) {
        }
        if (d10 <= 0.0d) {
        }
        if (C2780a.f22801g) {
            int i192 = hVar.f25604f;
            if (M2.h()) {
            }
            if (Process.isIsolated()) {
            }
            f11 = f10;
        }
        double d1222 = d10 * ((double) f11);
        double d1322 = (C2780a.f22799c ? 211.0d : (d * 1.1398963928222656d) * d1222) / ((double) hVar.f25605g);
        dVar2 = hVar.f25612n;
        if (dVar2 != null) {
        }
        if (M2.h()) {
        }
    }
}
