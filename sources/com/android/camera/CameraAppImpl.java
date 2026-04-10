package com.android.camera;

import A.A2;
import A.C0550d3;
import A.C0589l2;
import A.C0594m2;
import A.C0628t2;
import A.C0653y2;
import A.M2;
import A.N;
import A.N2;
import A.O2;
import A.RunnableC0616r0;
import A.RunnableC0643w2;
import A.RunnableC0648x2;
import A.S;
import A.Y;
import E2.x;
import Eg.C0833f;
import Ib.g;
import P9.c;
import W.b;
import Wb.f;
import We.k;
import Y9.d;
import af.C1192i;
import android.app.Application;
import android.app.Instrumentation;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.os.Trace;
import android.view.accessibility.AccessibilityManager;
import androidx.startup.AppInitializer;
import com.android.camera.CameraAppImpl;
import com.android.camera.b;
import com.android.camera.log.Log;
import com.android.camera.log.LogP;
import com.market.sdk.utils.Constants$Properties;
import com.uber.rxdogtag.RxDogTag;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.data.repos.DataRepoInitializer;
import com.xiaomi.camera.mivi.ImagePoolAdapter;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import com.xiaomi.camera.mivi.mtk.MizoneReprocessorUtil;
import com.xiaomi.camera.rx.CameraSchedulers;
import defpackage.C0491;
import defpackage.C0506;
import f8.C2346a;
import i0.C2741a;
import i0.C2742b;
import i0.C2743c;
import i0.C2744d;
import i0.e;
import io.reactivex.Completable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import j0.C2784a;
import j6.C2797b;
import j6.C2801f;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.l;
import miuix.autodensity.AutoDensityConfig;
import miuix.autodensity.i;
import n9.C3009B;
import n9.C3011D;
import n9.C3012E;
import n9.C3013F;
import n9.p;
import n9.r;
import nh.ApplicationC3063c;
import s0.C3290b;
import s0.C3296h;
import w7.C3593b;
import w7.C3594c;
import z9.C3766a;

/* JADX INFO: loaded from: classes.dex */
public class CameraAppImpl extends ApplicationC3063c implements i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f12143f = f.e("camera.pool.size", 20);
    public int e = 0;

    public static String a() {
        return Application.getProcessName() + "_" + Process.myPid();
    }

    public static void c(int i10) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_immune_sys";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(Integer.valueOf(i10), "attr_camera_id");
        iVar.d();
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws IllegalAccessException, NoSuchFieldException {
        int i10 = 0;
        Trace.beginSection("attachBaseContext");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C2797b.f22989e0) {
            this.e = c.b().f(300, 6);
        }
        super.attachBaseContext(context);
        x.f2128a = this;
        x8.b.b(this);
        Object obj = null;
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            if (objInvoke == null) {
                Field field = getClass().getField("mLoadedApk");
                field.setAccessible(true);
                Object obj2 = field.get(this);
                Field declaredField = obj2.getClass().getDeclaredField("mActivityThread");
                declaredField.setAccessible(true);
                objInvoke = declaredField.get(obj2);
            }
            obj = objInvoke;
        } catch (Throwable unused) {
        }
        Field fieldC = x8.a.c(obj, "mInstrumentation");
        Object obj3 = fieldC.get(obj);
        l.d(obj3, "null cannot be cast to non-null type android.app.Instrumentation");
        fieldC.set(obj, new s8.c((Instrumentation) obj3));
        Global.init(this, false, "6.2.000870.5", 620008705, "com.android.camera");
        if (!u9.a.e.getAndSet(true)) {
            registerActivityLifecycleCallbacks(u9.a.d);
        }
        C2743c c2743c = new C2743c();
        C2744d c2744d = new C2744d();
        C2742b c2742b = new C2742b();
        C2741a c2741a = new C2741a();
        e eVar = new e();
        C2784a.b = c2743c;
        C2784a.f22912c = c2744d;
        C2784a.d = c2742b;
        C2784a.e = c2741a;
        C2784a.f22913f = eVar;
        Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0643w2(i10));
        Log.d("CameraAppImpl", C0594m2.d(jCurrentTimeMillis, new StringBuilder("attachBaseContext: cost = ")), new Object[0]);
        Trace.endSection();
    }

    /* JADX DEBUG: Class process forced to load method for inline: Eg.f.d(lf.p):java.lang.Object */
    public final void b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Y.g(this);
            C3012E c3012e = C3012E.f26691a;
            C3012E.a aVar = C3012E.f26700m;
            aVar.getClass();
            C0833f.c(C1192i.f10857a, new C3011D(aVar, null));
            List<C3009B> listH = c3012e.h();
            if (listH == null || ((ArrayList) listH).size() < 3) {
                Y.b(C3012E.f26697j.toFile());
                Y.g(this);
                aVar.getClass();
                C0833f.c(C1192i.f10857a, new C3011D(aVar, null));
                c3012e.l();
            }
            com.xiaomi.cam.watermark.b bVarA = c3012e.a();
            if (bVarA != null) {
                boolean zBooleanValue = ((Boolean) d.b().a(Boolean.TRUE, "pref_watermark_clear_mivi_data_key")).booleanValue();
                Log.d("CameraAppImpl", "clear mivi data: " + zBooleanValue, new Object[0]);
                if (zBooleanValue) {
                    bVarA.a();
                    d.b().b("pref_watermark_clear_mivi_data_key", Boolean.FALSE);
                    bVarA.H();
                }
                boolean z4 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                bVarA.Y(c3593b.p(), c3593b.q());
                bVarA.Z(c3593b.W0());
                bVarA.I();
            }
        } catch (Exception e) {
            try {
                Y.b(C3012E.f26697j.toFile());
                Y.g(this);
                C3012E c3012e2 = C3012E.f26691a;
                C3012E.a aVar2 = C3012E.f26700m;
                aVar2.getClass();
                C0833f.c(C1192i.f10857a, new C3011D(aVar2, null));
                c3012e2.l();
            } catch (Exception e2) {
                C3012E c3012e3 = C3012E.f26691a;
                C3012E.a aVar3 = C3012E.f26700m;
                aVar3.getClass();
                C0833f.c(C1192i.f10857a, new C3011D(aVar3, null));
                Log.e("CameraAppImpl", S.h(e2, new StringBuilder("initCloudWatermarkData: error: ")), new Object[0]);
            }
            Log.e("CameraAppImpl", S.h(e, new StringBuilder("initCloudWatermarkData: ")), new Object[0]);
        }
        Log.d("CameraAppImpl", C0594m2.d(jCurrentTimeMillis, new StringBuilder("initCloudWatermarkData cost = ")), new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x015c  */
    @Override // nh.ApplicationC3063c, android.app.Application
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate() throws Throwable {
        Object objA;
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        int i10 = 1;
        Trace.beginSection("onCreate");
        long jCurrentTimeMillis = System.currentTimeMillis();
        System.setProperty("rx2.purge-enabled", "false");
        int i11 = 0;
        if (C2797b.f22989e0) {
            N9.f.a(600, 0);
        }
        super.onCreate();
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            cls.getDeclaredMethod("setFootprintFlag", Boolean.TYPE).invoke(cls.getDeclaredMethod("currentActivityThread", null).invoke(null, null), Boolean.TRUE);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            Log.e("CameraAppImpl", "setFootprintFlag failed:" + e.getMessage(), new Object[0]);
        }
        AppInitializer.getInstance(this).initializeComponent(DataRepoInitializer.class);
        C3290b.f28093c = this;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        C3290b.d = c3593b.o0();
        b.a.f9468a.registerProtocol();
        HashMap map = C3296h.f28117a;
        C3290b.e = C3296h.a.f28118a;
        if (!T3.b.impl().isPresent()) {
            new W.c().registerProtocol();
        }
        W.a.f9467a.registerProtocol();
        MIVISDKConfig imageProcessScheduler = MIVISDKConfig.getInstance().init(this).setSupportAlgoUp(c3593b.e.P5()).setSupportMIVI2(c3593b.y0()).setSupportMIVI2InMTK(c3593b.e.J3()).setSupportInfinityQuickSnapshot(c3593b.u1()).setSupportMIVI3OutputJpeg(c3593b.x1()).setSupportAidlBGService(c3593b.e.N2()).setPackageName(getPackageName()).setMainProcess(Global.isMainProcess()).setImageProcessScheduler(CameraSchedulers.sImageProcessScheduler, CameraSchedulers.sCameraWorkScheduler);
        c3593b.v();
        MIVISDKConfig isAndroidGo = imageProcessScheduler.setIsAndroidGo(false);
        c3593b.w();
        isAndroidGo.setIsAndroidOne(false);
        MIVICaptureManager.initImpl(c3593b.y0(), c3593b.x1(), c3593b.e.J3());
        if (C3594c.b) {
            RxDogTag.install();
        }
        if (Global.isMainProcess() && (c3593b.e.P5() || C3593b.P())) {
            int iS5 = c3593b.e.s5();
            int iV5 = c3593b.e.v5();
            int iM5 = c3593b.e.m5();
            c3593b.e.getClass();
            long j10 = C2801f.f23014a;
            if (j10 > 6) {
                if (!C2801f.a()) {
                    C0491 c0491 = c3593b.e;
                    c0491.getClass();
                    iS5 = c0491 instanceof C0506 ? c3593b.e.t5() : c3593b.e.u5();
                    iV5 = 4;
                }
            }
            StringBuilder sbC = C0589l2.c(j10, "totalMemory:", "G, totalMemoryCeil = ");
            androidx.concurrent.futures.a.h(sbC, C2801f.b, "G, maxAcquireCount = ", iS5, ", maxDequeueCount:");
            sbC.append(iV5);
            Log.d("CameraAppImpl", sbC.toString(), new Object[0]);
            ImagePoolAdapter.init(iS5, iV5, iM5, 4, f12143f);
            if (c3593b.e.J3()) {
                MizoneReprocessorUtil.init(this);
            }
            if (!C3593b.P()) {
                b.c.f12763a.a();
            }
        }
        O2 o22 = O2.a.f118a;
        o22.f116a = this;
        if (o22.b == null) {
            o22.b = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(o22);
        }
        N2 n22 = new N2(i11);
        Ti.b.d = n22;
        Ti.b.f8726c = n22;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C3290b.I(this);
        C2797b.e(this);
        C2797b.e(this);
        if (C0550d3.f281a == null) {
            C0550d3.a aVar = new C0550d3.a();
            Locale locale = Locale.ENGLISH;
            aVar.f282a = new SimpleDateFormat("'IMG'_yyyyMMdd_HHmmss", locale);
            aVar.b = new SimpleDateFormat("'IMG'_yyyyMMdd_HHmmssSSS", locale);
            aVar.e = "'IMG'_yyyyMMdd_HHmmss";
            aVar.f284f = TimeZone.getDefault().getID();
            C0550d3.f281a = aVar;
        }
        Log.d("ApplicationInit", C0594m2.d(jCurrentTimeMillis2, new StringBuilder("<application init> consume time:")), new Object[0]);
        L3.l lVarG = L3.l.g();
        int iJ = c3593b.e.j();
        c3593b.e.getClass();
        D9.c.a(Integer.class);
        try {
            Object obj = D9.c.b.get("bugHunterType");
            objA = obj instanceof Long ? Integer.valueOf((int) ((Number) obj).longValue()) : (Integer) obj;
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        Throwable thA = k.a(objA);
        if (thA != null) {
            C3766a.f30664a.getClass();
            if (!C3766a.b()) {
                thA = null;
            }
            Object obj2 = D9.c.b.get("bugHunterType");
            Log.w("CameraDynamicRepository", "failed cast " + (obj2 != null ? obj2.getClass() : null) + " to " + Integer.class, thA);
        }
        if (objA instanceof k.a) {
            objA = null;
        }
        int iIntValue = ((Number) (objA != null ? objA : -1)).intValue();
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        c3593b2.e.getClass();
        lVarG.f4736a = iJ;
        lVarG.f4744l = 1.0f;
        L3.b.b = -1;
        int i12 = L3.b.f4715a;
        if (i12 != -1) {
            L3.b.b = i12;
        } else if (iIntValue != -1) {
            L3.b.b = iIntValue;
        }
        Locale locale2 = Locale.ENGLISH;
        int i13 = L3.b.b;
        StringBuilder sbB = C0589l2.b(i12, iIntValue, "BUG_HUNTER_PROP=", ", bugHunterCloud=", ", bugHunterAppConfig=-1, sBugHunterType=");
        sbB.append(i13);
        LogP.i("BugHunterManager", sbB.toString());
        boolean z7 = L3.l.f4731r == 1 || C2797b.f22993i || L3.b.b == 2;
        lVarG.f4747o = z7;
        if (z7) {
            lVarG.f4743k = lVarG.f4736a == 2 ? new M3.e(Global.getApplication()) : new M3.b(Global.getApplication());
        }
        Bg.l.u(Schedulers.io(), new RunnableC0643w2(i10));
        F3.k.c().f2691h = new N(i10);
        Bg.l.u(Schedulers.io(), new RunnableC0648x2(this, i11));
        Log.d("CameraAppImpl", "initCloudWatermarkEnv ver: 1.77", new Object[0]);
        r.a aVar2 = new r.a();
        String str = C3594c.f29858a;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            l.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        } else {
            lowerCase = null;
        }
        aVar2.f26728a = lowerCase;
        String strB = f.b("ro.boot.product.theme_customize", "");
        if (strB.isEmpty()) {
            strB = f.b("ro.theme_customize", "");
        }
        if (!strB.isEmpty()) {
            String lowerCase4 = strB.toLowerCase(Locale.ROOT);
            l.e(lowerCase4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            aVar2.d = lowerCase4;
        }
        String strB2 = f.b(Constants$Properties.RO_MIUI_BUILD_REGION, "cn");
        if (strB2 != null) {
            lowerCase2 = strB2.toLowerCase(Locale.ROOT);
            l.e(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        } else {
            lowerCase2 = null;
        }
        aVar2.f26729c = lowerCase2;
        boolean z10 = C3593b.f29847h;
        if (c3593b2.v1()) {
            String lowerCase5 = "leica".toLowerCase(Locale.ROOT);
            l.e(lowerCase5, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            aVar2.b = lowerCase5;
        } else {
            String strP = c3593b2.p();
            if (strP != null) {
                lowerCase3 = strP.toLowerCase(Locale.ROOT);
                l.e(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            } else {
                lowerCase3 = null;
            }
            aVar2.b = lowerCase3;
        }
        Log.d("CameraAppImpl", "initWmManager:  " + aVar2, new Object[0]);
        File fileE = Y.e(getApplicationContext());
        if (fileE != null) {
            Log.d("CameraAppImpl", "initCloudWatermarkEnv: workingDir = " + fileE.toPath(), new Object[0]);
            C3012E c3012e = C3012E.f26691a;
            Context c6 = getApplicationContext();
            Path dir = fileE.toPath();
            boolean zX1 = c3593b2.x1();
            l.f(c6, "c");
            l.f(dir, "dir");
            Ag.a.l("WmManager", "setAppContext: deviceInfo: " + aVar2 + " withMivi: " + zX1);
            p.f26723a = zX1;
            C3012E.f26698k = false;
            WeakReference<Context> weakReference = new WeakReference<>(c6);
            C3012E.e = weakReference;
            Context context = weakReference.get();
            if (context != null) {
                C3013F c3013f = C3012E.f26693f;
                c3013f.getClass();
                Ag.a.l("WmPreference", "init: is ce:" + context.isDeviceProtectedStorage());
                SharedPreferences sharedPreferences = context.getSharedPreferences("watermark_setting", 0);
                l.e(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
                c3013f.f26705a = sharedPreferences;
            }
            C3012E.f26695h = aVar2;
            C3012E.f26696i = zX1;
            C3012E.f26697j = dir;
            C3012E.a aVar3 = C3012E.f26699l;
            aVar3.getClass();
            C0833f.c(C1192i.f10857a, new C3011D(aVar3, null));
        }
        Bg.l.v(Schedulers.io(), new RunnableC0616r0(this, i10), 500L);
        if (Y.d.f10231c == null) {
            synchronized (Y.d.class) {
                try {
                    if (Y.d.f10231c == null) {
                        Y.d.f10231c = new Y.d(this);
                    }
                } finally {
                }
            }
        }
        AutoDensityConfig.init(this);
        Y.c cVar = Y.c.f10229c;
        if (cVar.f10230a != 0) {
            Y.d.f10231c.b = null;
            cVar.f10230a = 0;
        }
        Completable.fromAction(new C0653y2()).subscribeOn(Schedulers.io()).subscribe(new Action() { // from class: A.z2
            @Override // io.reactivex.functions.Action
            public final void run() {
                int i14 = CameraAppImpl.f12143f;
                this.f433a.getClass();
                Log.v("CameraAppImpl", "delete inner task");
            }
        }, new A2(this, i11));
        final C0628t2 c0628t2 = C0628t2.f402f;
        c0628t2.getClass();
        c0628t2.b = getContentResolver();
        AccessibilityManager accessibilityManager = (AccessibilityManager) getSystemService("accessibility");
        c0628t2.f404c = accessibilityManager;
        accessibilityManager.addTouchExplorationStateChangeListener(new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: A.s2
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z11) {
                C0628t2 c0628t22 = c0628t2;
                c0628t22.d = z11;
                c0628t22.f403a.postValue(Boolean.valueOf(z11));
            }
        });
        Trace.endSection();
        if (C2346a.e == null) {
            C2346a.e = new M2();
        }
        C2346a.d = new o4.a();
        if (this.e > 0) {
            c.b().i(this.e);
        }
        Log.d("CameraAppImpl", C0594m2.d(jCurrentTimeMillis, new StringBuilder("onCreate: cost = ")), new Object[0]);
    }
}
