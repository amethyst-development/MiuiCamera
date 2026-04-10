package miuix.autodensity;

import A.M2;
import android.app.Activity;
import android.app.ResourcesManager;
import android.content.Context;
import android.content.res.CompatibilityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.ResourcesImpl;
import android.content.res.ResourcesKey;
import android.content.res.loader.ResourcesLoader;
import android.graphics.Bitmap;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.ArrayMap;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.Display;
import androidx.annotation.NonNull;
import ii.C2781b;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ResourcesManager f25600a;
    public static final ArrayMap<ResourcesKey, WeakReference<ResourcesImpl>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f25601c;
    public static final boolean d;

    static {
        try {
            f25600a = (ResourcesManager) Ci.a.a(ResourcesManager.class, new Class[0], new Object[0]);
            ResourcesManager resourcesManager = ResourcesManager.getInstance();
            f25600a = resourcesManager;
            b = (ArrayMap) Ci.a.c(resourcesManager, ResourcesManager.class, "mResourceImpls");
            f25601c = resourcesManager;
        } catch (Exception unused) {
        }
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                f25601c = Ci.a.c(f25600a, ResourcesManager.class, "mLock");
            } catch (Exception unused2) {
                f25601c = null;
            }
        }
        if (f25600a == null || b == null || f25601c == null) {
            Log.w("AutoDensity", "ResourcesManager reflection failed, this app do not have permission to disable AutoDensity for activity/application");
        }
        try {
            int[] iArr = (int[]) Ci.a.f(Class.forName("miui.util.FeatureParser"), null, "getIntArray", new Class[]{String.class}, "screen_resolution_supported");
            if (iArr == null || iArr.length <= 1) {
                return;
            }
            d = true;
        } catch (Throwable th2) {
            Log.d("AutoDensity", "DensityUtil init screen_resolution_supported Exception: " + th2);
        }
    }

    public static void a(Resources resources, int i10, Display display) {
        d dVarF = e.c().f(display);
        if (dVarF != null) {
            if (i10 > 0 || resources.getDisplayMetrics().densityDpi != dVarF.d) {
                b(dVarF, resources, i10);
                if (AutoDensityConfig.shouldUpdateSystemResource()) {
                    g(dVarF);
                }
            }
        }
    }

    public static void b(@NonNull d dVar, Resources resources, int i10) {
        ArrayMap<ResourcesKey, WeakReference<ResourcesImpl>> arrayMap;
        Object obj;
        ResourcesImpl resourcesImpl;
        ResourcesImpl resourcesImplD;
        if (f25600a != null && (arrayMap = b) != null && (obj = f25601c) != null) {
            try {
                synchronized (obj) {
                    try {
                        ResourcesImpl resourcesImpl2 = (ResourcesImpl) Ci.a.c(resources, Resources.class, "mResourcesImpl");
                        int size = arrayMap.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 >= size) {
                                break;
                            }
                            WeakReference<ResourcesImpl> weakReferenceValueAt = arrayMap.valueAt(i11);
                            if (resourcesImpl2 == (weakReferenceValueAt != null ? weakReferenceValueAt.get() : null)) {
                                resourcesImpl = (ResourcesKey) arrayMap.keyAt(i11);
                                break;
                            }
                            i11++;
                        }
                        M2.j("oldKey " + resourcesImpl);
                        if (resourcesImpl != null && (resourcesImplD = d(resourcesImpl, dVar)) != null) {
                            Ci.a.e(Resources.class, resources, "setImpl", new Class[]{ResourcesImpl.class}, resourcesImplD);
                            M2.j("set impl success " + resourcesImplD);
                        }
                    } finally {
                    }
                }
            } catch (Exception e) {
                M2.j("tryToCreateAndSetResourcesImpl failed " + e.toString());
            }
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        Configuration configuration = resources.getConfiguration();
        float f10 = displayMetrics.widthPixels;
        float f11 = 1.0f;
        float f12 = dVar.e;
        float f13 = (f10 * 1.0f) / f12;
        if (i10 > 0) {
            float f14 = i10;
            if (f13 < f14) {
                f11 = f10 / (f14 * f12);
            }
        }
        int i12 = (int) (dVar.d * f11);
        configuration.densityDpi = i12;
        displayMetrics.densityDpi = i12;
        displayMetrics.density = f12 * f11;
        displayMetrics.scaledDensity = dVar.f26595f * f11;
        configuration.fontScale = dVar.f26596g;
        M2.j("after doChangeDensity baseWidthDp:" + i10 + " ratio:" + f11 + " " + displayMetrics + " " + configuration);
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:5:0x0006 */
    public static a c(Context context) {
        if (!(context instanceof ContextThemeWrapper)) {
            return null;
        }
        while (true) {
            ContextThemeWrapper contextThemeWrapper = (ContextThemeWrapper) context;
            if (!(contextThemeWrapper.getBaseContext() instanceof ContextThemeWrapper)) {
                return null;
            }
            if (contextThemeWrapper.getBaseContext() instanceof a) {
                return (a) contextThemeWrapper.getBaseContext();
            }
            context = contextThemeWrapper.getBaseContext();
        }
    }

    public static ResourcesImpl d(ResourcesKey resourcesKey, d dVar) {
        try {
            Configuration configuration = new Configuration();
            Configuration configuration2 = (Configuration) Ci.a.c(resourcesKey, ResourcesKey.class, "mOverrideConfiguration");
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 35 && configuration.equals(configuration2)) {
                return null;
            }
            configuration.setTo(configuration2);
            configuration.densityDpi = dVar.d;
            Integer num = (Integer) Ci.a.c(resourcesKey, ResourcesKey.class, "mDisplayId");
            num.getClass();
            String[] strArr = (String[]) Ci.a.c(resourcesKey, ResourcesKey.class, "mLibDirs");
            CompatibilityInfo compatibilityInfo = (CompatibilityInfo) Ci.a.c(resourcesKey, ResourcesKey.class, "mCompatInfo");
            String[] strArr2 = i10 <= 30 ? (String[]) Ci.a.c(resourcesKey, ResourcesKey.class, "mOverlayDirs") : (String[]) Ci.a.c(resourcesKey, ResourcesKey.class, "mOverlayPaths");
            ResourcesKey resourcesKey2 = i10 <= 29 ? (ResourcesKey) Ci.a.a(ResourcesKey.class, new Class[]{String.class, String[].class, String[].class, String[].class, Integer.TYPE, Configuration.class, CompatibilityInfo.class}, resourcesKey.mResDir, resourcesKey.mSplitResDirs, strArr2, strArr, num, configuration, compatibilityInfo) : (ResourcesKey) Ci.a.a(ResourcesKey.class, new Class[]{String.class, String[].class, String[].class, String[].class, Integer.TYPE, Configuration.class, CompatibilityInfo.class, ResourcesLoader[].class}, resourcesKey.mResDir, resourcesKey.mSplitResDirs, strArr2, strArr, num, configuration, compatibilityInfo, (ResourcesLoader[]) Ci.a.c(resourcesKey, ResourcesKey.class, "mLoaders"));
            M2.j("newKey " + resourcesKey2);
            return (ResourcesImpl) Ci.a.f(ResourcesManager.class, f25600a, "findOrCreateResourcesImplForKeyLocked", new Class[]{ResourcesKey.class}, resourcesKey2);
        } catch (Error e) {
            M2.j("findOrCreateResourcesImplForKeyLocked failed " + e.toString());
            return null;
        } catch (Exception e2) {
            M2.j("findOrCreateResourcesImplForKeyLocked failed " + e2.toString());
            return null;
        }
    }

    public static Display e(Context context) {
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                return context.getDisplay();
            } catch (Exception unused) {
            }
        }
        return ((DisplayManager) context.getSystemService("display")).getDisplay(0);
    }

    public static boolean f(Context context) {
        d dVarE;
        if (context == null) {
            Log.w("AutoDensity", "restoreDefaultDensity context should not null");
            return false;
        }
        Display displayE = e(context);
        h hVarA = e.c().a();
        if (!(hVarA == null ? false : hVarA.f25618t)) {
            return false;
        }
        Resources resources = context.getResources();
        e eVarC = e.c();
        if (displayE == null) {
            dVarE = eVarC.e();
        } else {
            eVarC.getClass();
            h hVar = eVarC.f25595a.get(Integer.valueOf(displayE.getDisplayId() == 0 ? 0 : displayE.hashCode()));
            dVarE = hVar == null ? null : hVar.f25612n;
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        if (dVarE == null || dVarE.e == displayMetrics.density) {
            return false;
        }
        M2.j("restoreDensity success");
        b(dVarE, resources, 0);
        return true;
    }

    public static void g(d dVar) {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        Configuration configuration = Resources.getSystem().getConfiguration();
        int i10 = dVar.d;
        configuration.densityDpi = i10;
        displayMetrics.densityDpi = i10;
        displayMetrics.scaledDensity = dVar.f26595f;
        displayMetrics.density = dVar.e;
        configuration.fontScale = dVar.f26596g;
        int i11 = dVar.f26594c;
        try {
            Ci.a.e(Bitmap.class, null, "setDefaultDensity", new Class[]{Integer.TYPE}, Integer.valueOf(i11));
            M2.j("setDefaultBitmapDensity " + i11);
        } catch (Exception e) {
            M2.j("reflect exception: " + e.toString());
        }
        M2.j("setSystemResources " + displayMetrics + " " + configuration + " defaultBitmapDensity:" + dVar.f26594c);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: android.content.Context */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void h(Context context) {
        int iIndexOf;
        int iB;
        if (context == 0) {
            Log.w("AutoDensity", "updateCustomDensity context should not null");
            return;
        }
        if (M2.h()) {
            M2.j("updateCustomDensity context is " + context);
        }
        h hVarA = e.c().a();
        if (hVarA == null ? false : hVarA.f25618t) {
            if (context instanceof i) {
            }
            Display displayE = e(context);
            boolean z4 = true;
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                Configuration configuration = activity.getResources().getConfiguration();
                if (!C2781b.b(activity, displayE)) {
                    boolean zE = C2781b.e(activity);
                    if (M2.h()) {
                        M2.j("shouldProcessDensity isSynergy " + zE);
                    }
                    if (zE) {
                        String name = displayE.getName();
                        String strSubstring = "";
                        if (name != null && (iIndexOf = name.indexOf(":")) != -1) {
                            strSubstring = name.substring(iIndexOf + 1);
                        }
                        if ("Windows".contentEquals(strSubstring) || (!"AndroidPad".contentEquals(strSubstring) ? !(!"AndroidPadCar".contentEquals(strSubstring) || displayE.getDisplayId() == 0) : Ec.a.j() > 1)) {
                        }
                    }
                    if (M2.h()) {
                        StringBuilder sb2 = new StringBuilder("updateCustomDensity -> display is ");
                        sb2.append(displayE != null ? displayE.getName() : "null");
                        sb2.append(" id:");
                        sb2.append(displayE != null ? Integer.valueOf(displayE.getDisplayId()) : "null");
                        sb2.append(" shouldProcessDensity=");
                        sb2.append(z4);
                        sb2.append(" activity is ");
                        sb2.append(activity);
                        sb2.append(" config is ");
                        sb2.append(configuration);
                        M2.j(sb2.toString());
                    }
                    if (!z4) {
                        int i10 = configuration.densityDpi;
                        e eVarC = e.c();
                        if (displayE == null) {
                            iB = eVarC.b();
                        } else {
                            eVarC.getClass();
                            h hVar = eVarC.f25595a.get(Integer.valueOf(displayE.getDisplayId() == 0 ? 0 : displayE.hashCode()));
                            iB = hVar == null ? 160 : hVar.f25605g;
                        }
                        if (i10 == iB) {
                            if (M2.h()) {
                                StringBuilder sb3 = new StringBuilder("updateCustomDensity -> will not changeDensity cause display is ");
                                sb3.append(displayE != null ? displayE.getName() : "null");
                                sb3.append(", try restore density, activity is ");
                                sb3.append(activity);
                                sb3.append(" config is ");
                                sb3.append(configuration);
                                M2.j(sb3.toString());
                            }
                            f(activity);
                        }
                    }
                } else if (M2.h()) {
                    M2.j("shouldProcessDensity isCarWithScreen");
                }
                z4 = false;
                if (M2.h()) {
                }
                if (!z4) {
                }
            }
            if (z4) {
                a(context.getResources(), 0, displayE);
            }
        }
    }
}
