package miuix.autodensity;

import A.M2;
import Ih.n;
import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.ICompatCameraControlCallback;
import android.content.ComponentCallbacks;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.View;
import android.view.ViewRootImpl;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import ii.C2780a;
import ii.C2781b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import miuix.autodensity.f;
import miuix.core.util.SystemProperties;
import nh.ApplicationC3063c;

/* JADX INFO: loaded from: classes6.dex */
public class AutoDensityConfig extends f {
    private static final String TAG_CONFIG_CHANGE_FRAGMENT = "ConfigurationChangeFragment";
    private static AutoDensityConfig sInstance = null;
    private static boolean sUpdateSystemResources = true;
    private boolean sCanAccessHiddenAPI = false;

    private AutoDensityConfig(final Application application) {
        prepareInApplication(application);
        if (!(application instanceof ApplicationC3063c)) {
            application.registerActivityLifecycleCallbacks(new f.b(this));
            application.registerComponentCallbacks(new ComponentCallbacks() { // from class: miuix.autodensity.AutoDensityConfig.2
                @Override // android.content.ComponentCallbacks
                public void onConfigurationChanged(Configuration configuration) {
                    AutoDensityConfig.this.processOnAppConfigChanged(application, configuration);
                }

                @Override // android.content.ComponentCallbacks
                public void onLowMemory() {
                }
            });
            return;
        }
        ApplicationC3063c applicationC3063c = (ApplicationC3063c) application;
        f.b bVar = new f.b(this);
        synchronized (applicationC3063c.f26903a) {
            try {
                if (applicationC3063c.f26904c == null) {
                    ApplicationC3063c.b bVar2 = new ApplicationC3063c.b();
                    bVar2.f26906a = new ArrayList<>();
                    applicationC3063c.f26904c = bVar2;
                    applicationC3063c.registerActivityLifecycleCallbacks(bVar2);
                }
                applicationC3063c.f26904c.f26906a.add(bVar);
            } finally {
            }
        }
        ComponentCallbacks componentCallbacks = new ComponentCallbacks() { // from class: miuix.autodensity.AutoDensityConfig.1
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration configuration) {
                AutoDensityConfig.this.processOnAppConfigChanged(application, configuration);
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }
        };
        synchronized (applicationC3063c.b) {
            try {
                if (applicationC3063c.d == null) {
                    ApplicationC3063c.a aVar = new ApplicationC3063c.a();
                    applicationC3063c.d = aVar;
                    applicationC3063c.registerComponentCallbacks(aVar);
                }
                ApplicationC3063c.a aVar2 = applicationC3063c.d;
                if (aVar2.f26905a == null) {
                    aVar2.f26905a = new ArrayList();
                }
                aVar2.f26905a.add(componentCallbacks);
            } finally {
            }
        }
    }

    private void addForOnConfigurationChange(Activity activity) {
        Fragment configurationChangeFragment = getConfigurationChangeFragment(activity);
        if (configurationChangeFragment != null) {
            ((c) configurationChangeFragment).b = this;
            Log.d("AutoDensity", "ConfigurationChangeFragment has already added");
        } else {
            c cVar = new c();
            cVar.b = this;
            activity.getFragmentManager().beginTransaction().add(cVar, TAG_CONFIG_CHANGE_FRAGMENT).commitAllowingStateLoss();
        }
    }

    private void changeCurrentConfig(Activity activity) {
        try {
            ((Configuration) Ci.a.c(activity, Activity.class, "mCurrentConfig")).densityDpi = e.c().f(g.e(activity)).d;
            ActivityInfo activityInfo = (ActivityInfo) Ci.a.c(activity, Activity.class, "mActivityInfo");
            int i10 = activityInfo.configChanges;
            if ((i10 & 4096) == 0) {
                activityInfo.configChanges = i10 | 4096;
                Fragment configurationChangeFragment = getConfigurationChangeFragment(activity);
                if (configurationChangeFragment != null) {
                    ((c) configurationChangeFragment).f25593a = true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Context createAutoDensityContextWrapper(@NonNull Context context) {
        return createAutoDensityContextWrapper(context, 0, 0);
    }

    public static Context createAutoDensityContextWrapperWithBaseDp(@NonNull Context context, int i10) {
        return createAutoDensityContextWrapper(context, 0, i10);
    }

    public static void forceUpdateDensity(Context context) {
        if (sInstance != null) {
            g.h(context);
        }
    }

    private Fragment getConfigurationChangeFragment(Activity activity) {
        return activity.getFragmentManager().findFragmentByTag(TAG_CONFIG_CHANGE_FRAGMENT);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static AutoDensityConfig init(Application application) {
        if (sInstance == null) {
            sInstance = init(application, true);
        }
        return sInstance;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: android.app.Application */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean isShouldAdaptAutoDensity(Application application) {
        if (!(application instanceof i)) {
            return true;
        }
        ((i) application).getClass();
        return true;
    }

    private void removeCurrentConfig(Activity activity) {
        try {
            Ci.a.h(activity, Activity.class, "mCurrentConfig", null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void setForceDeviceScale(float f10) {
        if (M2.h()) {
            M2.j("setForceDeviceScale " + f10 + " trace:" + Log.getStackTraceString(new Throwable()));
        }
        e eVarC = e.c();
        double d = f10;
        eVarC.d = d;
        Iterator<Map.Entry<Integer, h>> it = eVarC.f25595a.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().f25609k = d;
        }
    }

    public static void setForcePPI(int i10) {
        if (M2.h()) {
            StringBuilder sbG = Mf.f.g(i10, "setForcePPI ", " trace:");
            sbG.append(Log.getStackTraceString(new Throwable()));
            M2.j(sbG.toString());
        }
        e eVarC = e.c();
        eVarC.e = i10;
        Iterator<Map.Entry<Integer, h>> it = eVarC.f25595a.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().f25610l = i10;
        }
    }

    public static void setUpdateSystemRes(boolean z4) {
        sUpdateSystemResources = z4;
        if (!z4) {
            d dVarE = e.c().e();
            if (dVarE == null) {
                return;
            }
            g.g(dVarE);
            return;
        }
        h hVarA = e.c().a();
        if ((hVarA == null ? null : hVarA.f25613o) == null) {
            return;
        }
        h hVarA2 = e.c().a();
        g.g(hVarA2 != null ? hVarA2.f25613o : null);
    }

    @Deprecated
    public static void setUseDeprecatedDensityLogic(boolean z4) {
        e eVarC = e.c();
        eVarC.f25596c = z4;
        Iterator<Map.Entry<Integer, h>> it = eVarC.f25595a.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().e = z4;
        }
    }

    @Deprecated
    public static void setUseStableDensityLogic(boolean z4) {
        e eVarC = e.c();
        eVarC.b = z4;
        Iterator<Map.Entry<Integer, h>> it = eVarC.f25595a.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().d = z4;
        }
    }

    public static boolean shouldUpdateSystemResource() {
        return sUpdateSystemResources;
    }

    private void tryToAddActivityConfigCallback(final Activity activity) {
        View viewPeekDecorView;
        if (!this.sCanAccessHiddenAPI || (viewPeekDecorView = activity.getWindow().peekDecorView()) == null) {
            return;
        }
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: miuix.autodensity.AutoDensityConfig.3
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@NonNull View view) {
                try {
                    Object objF = Ci.a.f(View.class, view, "getViewRootImpl", new Class[0], new Object[0]);
                    final Object objC = Ci.a.c(objF, ViewRootImpl.class, "mActivityConfigCallback");
                    Ci.a.f(ViewRootImpl.class, objF, "setActivityConfigCallback", new Class[]{ViewRootImpl.ActivityConfigCallback.class}, new ViewRootImpl.ActivityConfigCallback() { // from class: miuix.autodensity.AutoDensityConfig.3.1
                        public void onConfigurationChanged(Configuration configuration, int i10) {
                            try {
                                Ci.a.f(ViewRootImpl.ActivityConfigCallback.class, objC, "onConfigurationChanged", new Class[]{Configuration.class, Integer.TYPE}, configuration, Integer.valueOf(i10));
                                boolean zIsShouldAdaptAutoDensity = AutoDensityConfig.isShouldAdaptAutoDensity(activity.getApplication());
                                ComponentCallbacks2 componentCallbacks2 = activity;
                                if (componentCallbacks2 instanceof i) {
                                    ((i) componentCallbacks2).getClass();
                                    zIsShouldAdaptAutoDensity = true;
                                }
                                if (zIsShouldAdaptAutoDensity) {
                                    g.h(activity);
                                }
                            } catch (Exception unused) {
                            }
                        }

                        public void requestCompatCameraControl(boolean z4, boolean z7, ICompatCameraControlCallback iCompatCameraControlCallback) {
                        }
                    });
                } catch (Exception unused) {
                }
                view.removeOnAttachStateChangeListener(this);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@NonNull View view) {
            }
        };
        viewPeekDecorView.addOnAttachStateChangeListener(onAttachStateChangeListener);
        f.a aVar = this.mModifier.get(Integer.valueOf(activity.hashCode()));
        aVar.getClass();
        aVar.b = new WeakReference<>(onAttachStateChangeListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static void updateDensity(Context context) {
        Application application;
        boolean z4;
        boolean zIsShouldAdaptAutoDensity;
        if (sInstance == null) {
            return;
        }
        ?? r12 = 0;
        r12 = 0;
        r12 = 0;
        if (context instanceof Activity) {
            r12 = (Activity) context;
            application = null;
        } else if (context instanceof Application) {
            application = (Application) context;
        } else if (context instanceof ContextWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            while (contextWrapper.getBaseContext() instanceof ContextWrapper) {
                contextWrapper = (ContextWrapper) contextWrapper.getBaseContext();
                if (contextWrapper instanceof Activity) {
                    context = (Activity) contextWrapper;
                    application = null;
                    r12 = context;
                    break;
                } else if (contextWrapper instanceof Application) {
                    application = (Application) contextWrapper;
                    break;
                }
            }
            application = null;
        } else {
            application = null;
        }
        if (r12 != 0) {
            zIsShouldAdaptAutoDensity = isShouldAdaptAutoDensity(r12.getApplication());
            if (r12 instanceof i) {
                z4 = zIsShouldAdaptAutoDensity;
                zIsShouldAdaptAutoDensity = true;
            } else {
                z4 = zIsShouldAdaptAutoDensity;
            }
        } else {
            z4 = false;
            zIsShouldAdaptAutoDensity = application != null ? isShouldAdaptAutoDensity(application) : false;
        }
        if (zIsShouldAdaptAutoDensity) {
            forceUpdateDensity(context);
        } else if (z4) {
            g.f(context);
        }
    }

    public static boolean updateDensityByConfig(@Nullable Context context, Configuration configuration) {
        AutoDensityConfig autoDensityConfig = sInstance;
        if (autoDensityConfig == null || context == null) {
            return false;
        }
        return autoDensityConfig.updateDensityOnConfigChanged(context, configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Configuration updateDensityOverrideConfiguration(@NonNull Context context, @NonNull Configuration configuration) {
        Configuration configuration2;
        ContextThemeWrapper contextThemeWrapperC = g.c(context);
        if (contextThemeWrapperC != null) {
            while (contextThemeWrapperC.getBaseContext() instanceof ContextThemeWrapper) {
                contextThemeWrapperC = (ContextThemeWrapper) contextThemeWrapperC.getBaseContext();
            }
            configuration2 = contextThemeWrapperC.getResources().getConfiguration();
            if (configuration2 == null) {
                configuration2 = null;
            }
        }
        if (configuration2 != null) {
            Ih.a.i(context);
        } else {
            configuration2 = configuration;
        }
        d dVarF = e.c().f(g.e(context));
        if (dVarF != null && configuration2.densityDpi != dVarF.d) {
            configuration = new Configuration(configuration2);
            d dVarF2 = e.c().f(g.e(context));
            if (dVarF2 != null) {
                Resources resources = context.getResources();
                resources.getConfiguration().setTo(configuration);
                g.b(dVarF2, resources, 0);
            }
        }
        return configuration;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: android.app.Activity */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.autodensity.f
    public boolean isEnableProcessInActivity(Activity activity) {
        try {
            if (activity instanceof i) {
                ((i) activity).getClass();
            } else {
                if (!(activity.getApplication() instanceof i)) {
                    return false;
                }
                ((i) activity.getApplication()).getClass();
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // miuix.autodensity.f
    public void onDensityChangedOnActivityCreated(Activity activity) {
        super.onDensityChangedOnActivityCreated(activity);
        addForOnConfigurationChange(activity);
    }

    @Override // miuix.autodensity.f
    public void onRegisterDensityCallback(Object obj) {
        if (M2.h()) {
            M2.j("registerCallback obj: " + obj);
        }
    }

    @Override // miuix.autodensity.f
    public void prepareInApplication(Application application) {
        String str;
        try {
            this.sCanAccessHiddenAPI = ((Boolean) Ci.a.f(ApplicationInfo.class, application.getApplicationInfo(), "isAllowedToUseHiddenApis", new Class[0], new Object[0])).booleanValue();
        } catch (Exception unused) {
        }
        try {
            str = SystemProperties.get("log.tag.autodensity.debug.enable");
            M2.b = str;
            if (str == null) {
                str = SessionDescription.SUPPORTED_SDP_VERSION;
            }
        } catch (Exception e) {
            Log.i("AutoDensity", "can not access property log.tag.autodensity.enable, undebugable", e);
            str = "";
        }
        Log.d("AutoDensity", "autodensity debugEnable = ".concat(str));
        try {
            M2.f108a = Float.parseFloat(str);
        } catch (NumberFormatException unused2) {
            M2.f108a = 0.0f;
        }
        try {
            M2.f109c = Integer.parseInt(SystemProperties.get("persist.miuix.dpi.log"));
        } catch (Exception unused3) {
            M2.f109c = 0;
        }
        e eVarC = e.c();
        eVarC.getClass();
        Display displayE = g.e(application);
        if (!C2781b.b(application, displayE) && !C2781b.e(application)) {
            eVarC.d(application, displayE);
        }
        if (isShouldAdaptAutoDensity(application)) {
            g.h(application);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: android.app.Activity */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.autodensity.f
    public void processBeforeActivityConfigChanged(Activity activity, Configuration configuration) {
        boolean z4;
        if (M2.h()) {
            M2.j("->processBeforeActivityConfigChanged");
        }
        boolean zIsShouldAdaptAutoDensity = isShouldAdaptAutoDensity(activity.getApplication());
        if (activity instanceof i) {
            z4 = true;
        } else {
            z4 = zIsShouldAdaptAutoDensity;
        }
        if (z4) {
            g.h(activity);
            n nVarA = Ih.a.a(activity);
            Ih.a.k(activity, nVarA, null, false);
            onDensityChangedBeforeActivityConfigChanged(activity, configuration, nVarA);
            if (Build.VERSION.SDK_INT <= 31) {
                removeCurrentConfig(activity);
                return;
            } else {
                changeCurrentConfig(activity);
                return;
            }
        }
        if (zIsShouldAdaptAutoDensity) {
            boolean zF = g.f(activity);
            n nVarA2 = Ih.a.a(activity);
            Ih.a.k(activity, nVarA2, null, false);
            onDensityChangedBeforeActivityConfigChanged(activity, configuration, nVarA2);
            if (zF) {
                if (Build.VERSION.SDK_INT <= 31) {
                    removeCurrentConfig(activity);
                } else {
                    changeCurrentConfig(activity);
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: android.app.Activity */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.autodensity.f
    public void processOnActivityCreated(Activity activity) {
        boolean z4;
        if (M2.h()) {
            M2.j("->processOnActivityCreated");
        }
        boolean zIsShouldAdaptAutoDensity = isShouldAdaptAutoDensity(activity.getApplication());
        if (activity instanceof i) {
            z4 = true;
        } else {
            z4 = zIsShouldAdaptAutoDensity;
        }
        if (z4) {
            int i10 = C2781b.f22804a;
            if (C2780a.f22803i && Build.VERSION.SDK_INT >= 30) {
                try {
                    if (activity.getDisplay().getDisplayId() == C2781b.f22804a && activity.getResources() != null) {
                        e.c().g(activity, activity.getResources().getConfiguration());
                    }
                } catch (Exception unused) {
                }
            }
        }
        updateApplicationDensity(activity.getApplication());
        if (z4) {
            g.h(activity);
            onDensityChangedOnActivityCreated(activity);
        } else if (zIsShouldAdaptAutoDensity) {
            g.f(activity);
            onDensityChangedOnActivityCreated(activity);
        }
    }

    @Override // miuix.autodensity.f
    public void processOnActivityDestroyed(Activity activity) {
        unregisterCallback(activity);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: android.app.Activity */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.autodensity.f
    public void processOnActivityDisplayChanged(int i10, Activity activity) {
        boolean z4;
        if (M2.h()) {
            StringBuilder sbG = Mf.f.g(i10, "->onDisplayChanged displayId: ", " config ");
            sbG.append(activity.getResources().getConfiguration());
            sbG.append("\n activity: ");
            sbG.append(activity);
            M2.j(sbG.toString());
        }
        boolean zIsShouldAdaptAutoDensity = isShouldAdaptAutoDensity(activity.getApplication());
        if (activity instanceof i) {
            z4 = true;
        } else {
            z4 = zIsShouldAdaptAutoDensity;
        }
        if (z4) {
            g.h(activity);
            onDensityChangedOnActivityDisplayChanged(i10, activity);
        } else if (zIsShouldAdaptAutoDensity) {
            g.f(activity);
            onDensityChangedOnActivityDisplayChanged(i10, activity);
        }
    }

    @Override // miuix.autodensity.f
    public void processOnAppConfigChanged(Application application, Configuration configuration) {
        if (M2.h()) {
            M2.j("->processOnAppConfigChanged");
        }
        e.c().g(application, configuration);
        if (isShouldAdaptAutoDensity(application)) {
            Display displayE = g.e(application);
            g.h(application);
            onDensityChangedOnAppConfigChanged(application);
            configuration.densityDpi = e.c().f(displayE).d;
        }
    }

    @Override // miuix.autodensity.f
    public void registerCallback(Activity activity) {
        super.registerCallback(activity);
        tryToAddActivityConfigCallback(activity);
    }

    public void updateApplicationDensity(Application application) {
        if (Build.VERSION.SDK_INT == 29 && isShouldAdaptAutoDensity(application)) {
            g.h(application);
        }
    }

    public boolean updateDensityOnConfigChanged(Context context, Configuration configuration) {
        boolean zG = e.c().g(context, configuration);
        if (context instanceof Activity) {
            Application application = ((Activity) context).getApplication();
            if (isShouldAdaptAutoDensity(application)) {
                updateApplicationDensity(application);
            }
        }
        updateDensity(context);
        return zG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static Context createAutoDensityContextWrapper(@NonNull Context context, int i10) {
        return createAutoDensityContextWrapper(context, i10, 0);
    }

    public static Context createAutoDensityContextWrapper(@NonNull Context context, int i10, int i11) {
        Configuration configuration = context.getResources().getConfiguration();
        Configuration configuration2 = new Configuration(configuration);
        Display displayE = g.e(context);
        if (e.c().f(displayE) == null) {
            e eVarC = e.c();
            eVarC.getClass();
            Display displayE2 = g.e(context);
            if (!C2781b.b(context, displayE2) && !C2781b.e(context)) {
                eVarC.d(context, displayE2);
            }
        }
        a aVar = new a(context, i10);
        e eVarC2 = e.c();
        if (displayE == null) {
            eVarC2.getClass();
            Display displayE3 = g.e(context);
            h hVarD = eVarC2.d(context, displayE3);
            if (hVarD == null) {
                Log.w("AutoDensity", " -> updateConfig failed: displayConfig is null");
            } else {
                hVarD.a(context, displayE3, configuration);
            }
        } else {
            h hVarD2 = eVarC2.d(context, displayE);
            if (hVarD2 == null) {
                Log.w("AutoDensity", " -> updateConfig failed: displayConfig is null");
            } else {
                hVarD2.a(context, displayE, configuration);
            }
        }
        aVar.f25591a = configuration2;
        h hVarA = e.c().a();
        if (hVarA == null ? false : hVarA.f25618t) {
            g.a(aVar.getResources(), i11, displayE);
        }
        return aVar;
    }

    public static AutoDensityConfig init(Application application, boolean z4) {
        if (sInstance == null) {
            sUpdateSystemResources = z4;
            sInstance = new AutoDensityConfig(application);
        }
        return sInstance;
    }
}
