package A;

import B.b;
import P5.C0997g0;
import Te.a;
import We.k;
import Z0.b;
import a1.C1156a;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.ContentLoadingProgressBar;
import androidx.preference.CheckBoxPreference;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.view.ComponentActivity;
import com.android.camera.CameraAppImpl;
import com.android.camera.DocumentTileService;
import com.android.camera.OneShotLivephotoCamera;
import com.android.camera.R;
import com.android.camera.b;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.FragmentBottomIntentDone;
import com.android.camera.fragment.FragmentSwitchButtons;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.fragment.watermark.wmSettingV2.WmGalleryPreference;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.FileLogger;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.VideoModule;
import com.android.camera.ui.seekbar.TimerBurstSeekBar;
import com.android.camera2.compat.theme.custom.cv.widget.MiuiWidgetUtil;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.AidlBGServiceClient;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.core.MIEGL;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milive.music.FragmentLiveMasterMusicCut;
import com.xiaomi.renderengine.log.LogRE;
import io.reactivex.schedulers.Schedulers;
import j0.C2784a;
import j4.C2792a;
import j6.C2797b;
import j6.C2802g;
import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.locks.ReentrantLock;
import l0.C2862b;
import lf.InterfaceC2906a;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.internal.app.widget.ActionBarImpl;
import u4.C3409a;
import w7.C3593b;
import xcrash.XCrash;
import z9.C3766a;

/* JADX INFO: renamed from: A.x2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0648x2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f425a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC0648x2(Object obj, int i10) {
        this.f425a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.activity.ComponentActivity.ui(androidx.activity.ComponentActivity):void */
    /* JADX WARN: Removed duplicated region for block: B:296:0x06ba A[Catch: IllegalAccessException | InstantiationException | NullPointerException -> 0x06c1, TRY_LEAVE, TryCatch #8 {IllegalAccessException | InstantiationException | NullPointerException -> 0x06c1, blocks: (B:294:0x06b4, B:296:0x06ba), top: B:389:0x06b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0794 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0795 A[Catch: all -> 0x079a, TRY_LEAVE, TryCatch #7 {all -> 0x079a, blocks: (B:333:0x0777, B:336:0x0795), top: B:387:0x0777 }] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x07d0  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x080b  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x084c A[Catch: Exception -> 0x0874, TRY_LEAVE, TryCatch #9 {Exception -> 0x0874, blocks: (B:356:0x0849, B:358:0x084c), top: B:391:0x0849 }] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x08b9  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i10;
        UserManager userManager;
        int i11;
        C3593b c3593b;
        boolean zC0;
        File[] fileArrListFiles;
        int i12;
        ArrayList<Integer> arrayListA;
        ArrayList<Integer> arrayListB;
        String str;
        Object objA;
        int i13;
        int i14;
        int i15;
        HorizontalScrollView horizontalScrollView;
        View view;
        LinearLayout linearLayout;
        int i16 = 2;
        View childAt = null;
        int childCount = 0;
        int i17 = 1;
        switch (this.f425a) {
            case 0:
                int i18 = CameraAppImpl.f12143f;
                final CameraAppImpl cameraAppImpl = (CameraAppImpl) this.b;
                cameraAppImpl.getClass();
                if (!Global.isMainProcess()) {
                    Log.d("CameraAppImpl", "app not in main process", new Object[0]);
                    return;
                }
                String str2 = Y0.a.f10233a;
                Log.d("HalCloudDataManager", "requestCloudDataAsync| Start async request", new Object[0]);
                Bg.l.v(Schedulers.io(), new I.g(i16), 1000L);
                boolean z4 = C3593b.f29847h;
                C3593b c3593b2 = C3593b.C0436b.f29857a;
                if (c3593b2.e.F3()) {
                    FileLogger.init(cameraAppImpl);
                }
                if (!C2797b.f22989e0) {
                    P9.c.b().f(50, 6);
                }
                if (c3593b2.u1()) {
                    MIVICaptureManager.setPassedProcessPictureListener(new P5.R0());
                } else {
                    Log.d("CameraAppImpl", "markAllDepartedTask>>" + CameraAppImpl.a(), new Object[0]);
                    C2862b.b().B(CameraAppImpl.a(), 0, r9.d.b(), false, MIVICaptureManager.SMALL_REASON_APP_PROCESS_KILLED, false, true, false);
                    Log.d("CameraAppImpl", "markAllDepartedTask<<", new Object[0]);
                }
                ca.d.d();
                F3.f.T().f2680a.T(new B2(childCount));
                LogK.i("CameraAppImpl", "load +");
                C1156a.b();
                LogK.i("CameraAppImpl", "load -");
                e0.q qVarF = Z.a.f();
                e0.q qVarF2 = Z.a.f();
                qVarF2.f();
                int appCurrentVersion = Global.getAppCurrentVersion();
                boolean zE = qVarF2.e("pref_version_key");
                int i19 = qVarF2.i("pref_version_key", appCurrentVersion);
                if (!zE || i19 != appCurrentVersion) {
                    Log.d("GlobalUtil", B2.e(i19, appCurrentVersion, "upgradeGlobalPreferences version is ", ", currentVersion is "), new Object[0]);
                    SparseArray sparseArray = new SparseArray();
                    String[] strArr = new String[4];
                    strArr[0] = "pref_user_edit_modes";
                    if (c3593b2.e.n0() != null) {
                        strArr[1] = "camera_mode_list_new";
                        strArr[3] = com.xiaomi.onetrack.util.a.f20365i;
                    }
                    String[] strArr2 = new String[4];
                    strArr2[0] = "pref_open_more_mode_type";
                    strArr2[1] = "key_shutter_sound";
                    strArr2[2] = qVarF2.e("pref_open_more_mode_type") ? String.valueOf(qVarF2.i(strArr2[0], 0)) : String.valueOf(e0.q.E());
                    strArr2[3] = qVarF2.e(strArr2[1]) ? String.valueOf(qVarF2.i(strArr2[1], 0)) : "-1";
                    String[] strArr3 = new String[4];
                    strArr3[0] = "pref_camera_sort_modes_key";
                    strArr3[1] = "all_support_mode_list";
                    int i20 = 0;
                    while (true) {
                        if (i20 < 2) {
                            int i21 = 2 + i20;
                            if (strArr[i21] == null) {
                                String str3 = strArr[i20];
                                if (str3 == null) {
                                    strArr[i21] = "-1";
                                } else {
                                    strArr[i21] = qVarF2.e(str3) ? String.valueOf(qVarF2.g(strArr[i20], false)) : "-1";
                                }
                            }
                            i20++;
                        } else {
                            int i22 = 0;
                            for (int i23 = 2; i22 < i23; i23 = 2) {
                                strArr3[i23 + i22] = qVarF2.e(strArr3[i22]) ? String.valueOf(qVarF2.l(strArr3[i22], "")) : "-1";
                                i22++;
                                childCount = 0;
                            }
                            int i24 = childCount;
                            sparseArray.put(i24, strArr);
                            sparseArray.put(1, strArr2);
                            sparseArray.put(2, strArr3);
                            int[] iArr = {i24, 1, 9};
                            int i25 = i24;
                            while (i25 < 3) {
                                int i26 = iArr[i25];
                                C2784a.C0314a c0314a = (C2784a.C0314a) Z.a.h();
                                b0.W0 w0C = c0314a.c(i24, i26);
                                w0C.f();
                                w0C.c();
                                w0C.b();
                                b0.W0 w0C2 = c0314a.c(1, i26);
                                w0C2.f();
                                w0C2.c();
                                w0C2.b();
                                i25++;
                                i24 = 0;
                            }
                            qVarF2.c();
                            String[] strArr4 = (String[]) sparseArray.get(0);
                            int length = strArr4.length / 2;
                            for (int i27 = 0; i27 < length; i27++) {
                                int i28 = length + i27;
                                if (!"-1".equals(strArr4[i28])) {
                                    qVarF2.m(strArr4[i27], Boolean.parseBoolean(strArr4[i28]));
                                }
                            }
                            String[] strArr5 = (String[]) sparseArray.get(1);
                            int length2 = strArr5.length / 2;
                            for (int i29 = 0; i29 < length2; i29++) {
                                int i30 = length2 + i29;
                                if (!"-1".equals(strArr5[i30])) {
                                    qVarF2.o(Integer.parseInt(strArr5[i30]), strArr5[i29]);
                                }
                            }
                            String[] strArr6 = (String[]) sparseArray.get(2);
                            int length3 = strArr6.length / 2;
                            for (int i31 = 0; i31 < length3; i31++) {
                                int i32 = length3 + i31;
                                if (!"-1".equals(strArr6[i32])) {
                                    qVarF2.q(strArr6[i31], strArr6[i32]);
                                }
                            }
                            qVarF2.o(appCurrentVersion, "pref_version_key");
                            C3593b.C0436b.f29857a.getClass();
                            if (Ag.a.d == null) {
                                Ag.a.r();
                            }
                            qVarF2.q("pref_device_name_key", Ag.a.d);
                            qVarF2.b();
                            if (i19 == 1) {
                                int[] iArr2 = {0, 1};
                                File file = new File(Global.getApplication().getDataDir(), "shared_prefs");
                                int[] iArr3 = com.android.camera.data.data.o.f12820a;
                                for (int i33 = 0; i33 < 4; i33++) {
                                    int i34 = iArr3[i33];
                                    if (i34 != 0) {
                                        for (int i35 = 0; i35 < 2; i35++) {
                                            File file2 = new File(file, androidx.concurrent.futures.a.g("camera_settings_simple_mode_local_" + iArr2[i35] + i34, ".xml"));
                                            if (file2.exists()) {
                                                file2.delete();
                                            }
                                        }
                                    }
                                }
                                File file3 = new File(file, "camera_settings_simple_mode_global.xml");
                                if (file3.exists()) {
                                    file3.delete();
                                }
                            }
                        }
                    }
                }
                if (qVarF2.i("pref_camera_global_guide_count_key", 0) == 0) {
                    if (qVarF2.i("pref_camera_global_guide_shown_key", -1) == 2 && com.android.camera.data.data.h.B0()) {
                        qVarF2.o(1, "pref_camera_global_guide_shown_key");
                    }
                    qVarF2.o(1, "pref_camera_global_guide_count_key");
                    qVarF2.b();
                }
                PackageManager packageManager = cameraAppImpl.getPackageManager();
                if (packageManager != null) {
                    MiuiWidgetUtil.setCameraWidget(packageManager, cameraAppImpl);
                }
                if ((packageManager == null || Wb.f.b("ro.miui.region", "CN").equals("ID")) && C3593b.C0436b.f29857a.l0()) {
                    i10 = 0;
                } else {
                    ComponentName componentName = new ComponentName(cameraAppImpl, (Class<?>) DocumentTileService.class);
                    i10 = 0;
                    Log.d("CameraAppImpl", "disable document mode", new Object[0]);
                    packageManager.setComponentEnabledSetting(componentName, 2, 1);
                }
                Log.d("CameraAppImpl", "isSupportLiveShot = " + A3.s2.p(), new Object[i10]);
                packageManager.setComponentEnabledSetting(new ComponentName(cameraAppImpl, (Class<?>) OneShotLivephotoCamera.class), A3.s2.p() ? 1 : 2, 1);
                Z.a.a();
                Z.a.g();
                ((C2784a.C0314a) Z.a.h()).b(qVarF.z() == 0 ? 1 : 0);
                L3.l.g().m("loading_class");
                Class[] clsArr = L2.f97a;
                try {
                    ClassLoader classLoader = L2.class.getClassLoader();
                    try {
                        String[] strArr7 = L2.f98c;
                        for (int i36 = 0; i36 < 641; i36++) {
                            try {
                                Class.forName(strArr7[i36], false, classLoader);
                            } catch (ClassNotFoundException e) {
                                e = e;
                                Log.w("ClassUseInLaunch", String.format(Locale.ENGLISH, "ClassNotFoundException when loading: %s", e), new Object[0]);
                                Class[] clsArr2 = L2.f97a;
                                while (i13 < 2) {
                                }
                                boolean z7 = C3593b.f29847h;
                                C3593b.C0436b.f29857a.getClass();
                                C2792a.d();
                                N9.f.i(1, 0);
                                MIEGL.eglGetDisplay(0);
                                C2802g.f23016a.getClass();
                                userManager = (UserManager) C2802g.f23017c.a(C2802g.b[0]);
                                if (!(userManager == null ? userManager.isUserUnlocked() : false)) {
                                }
                                boolean z10 = C3593b.f29847h;
                                C3593b.C0436b.f29857a.e.getClass();
                                str = new String[]{P9.B.g(-1898253120, "\uf4b2\uf4a5\uf4ae\uf4a4\uf4a5\uf4b2\uf49f\uf4a5\uf4ae\uf4a7\uf4a9\uf4ae\uf4a5")}[0];
                                if (TextUtils.isEmpty(str)) {
                                }
                                i11 = 0;
                                L3.l.g().c("loading_class");
                                Log.d("CameraAppImpl", "LoadClassUseInLaunch<<", new Object[i11]);
                                EffectController.q();
                                c3593b = C3593b.C0436b.f29857a;
                                zC0 = c3593b.C0();
                                boolean zD0 = c3593b.D0();
                                boolean zB0 = c3593b.B0();
                                if (!zC0) {
                                    Z.a.g().f();
                                }
                                ((C2784a.C0314a) Z.a.h()).b(1).f();
                                if (c3593b.u1()) {
                                    b.C0156b.f10406a.a(cameraAppImpl.getApplicationContext());
                                }
                                if (com.xiaomi.camera.cta.requester.c.c()) {
                                }
                                V7.a aVar = new V7.a() { // from class: A.C2
                                    @Override // V7.a
                                    public final void a(String str4, String str5) {
                                        int i37 = CameraAppImpl.f12143f;
                                        cameraAppImpl.getClass();
                                        Ib.i iVar = new Ib.i();
                                        iVar.f3746a = "key_cloudconfig_stat";
                                        Ib.g gVar = new Ib.g();
                                        gVar.f3742a = new LinkedHashMap();
                                        gVar.b = new LinkedHashMap();
                                        gVar.e = new LinkedHashMap();
                                        iVar.b = gVar;
                                        iVar.c(str4, "attr_cloudconfig_module");
                                        iVar.d();
                                    }
                                };
                                C3766a c3766a = C3766a.f30664a;
                                P9.B.g(-1898253120, "\uf4a3\uf4a1\uf4ac\uf4ac\uf4a2\uf4a1\uf4a3\uf4ab");
                                C3766a.f30665c.add(aVar);
                                int i37 = Ka.r.f4310G;
                                Log.d("LiveShotManager", "clearLivephotoCache E ", new Object[0]);
                                fileArrListFiles = Global.getApplication().getCacheDir().listFiles(new Ka.i());
                                while (i12 < fileArrListFiles.length) {
                                    try {
                                    } catch (Exception e2) {
                                        Log.d("LiveShotManager", "delete tempFile err ", e2);
                                    }
                                }
                                Log.d("LiveShotManager", "clearLivephotoCache X ", new Object[0]);
                                arrayListA = Wb.c.a();
                                arrayListB = Wb.c.b();
                                if (arrayListA != null) {
                                }
                                if (arrayListB != null) {
                                }
                                XCrash.InitParameters initParameters = new XCrash.InitParameters();
                                initParameters.disableNativeCrashHandler();
                                XCrash.init(cameraAppImpl, initParameters);
                                return;
                            }
                        }
                        Class.forName(L2.b[0], true, classLoader);
                    } catch (ClassNotFoundException e4) {
                        e = e4;
                    }
                } catch (Exception unused) {
                    Log.w("ClassUseInLaunch", "can not find ClassLoader!", new Object[0]);
                }
                try {
                    Class[] clsArr22 = L2.f97a;
                    for (i13 = 0; i13 < 2; i13++) {
                        clsArr22[i13].newInstance();
                    }
                } catch (IllegalAccessException | InstantiationException | NullPointerException e7) {
                    Log.w("ClassUseInLaunch", e7);
                }
                boolean z72 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                C2792a.d();
                N9.f.i(1, 0);
                MIEGL.eglGetDisplay(0);
                C2802g.f23016a.getClass();
                userManager = (UserManager) C2802g.f23017c.a(C2802g.b[0]);
                if (!(userManager == null ? userManager.isUserUnlocked() : false)) {
                    L3.c cVarC = L3.c.c();
                    Object obj = Boolean.FALSE;
                    D9.c.a(Boolean.class);
                    try {
                        Object obj2 = D9.c.b.get("clearCameraCache");
                        boolean z11 = obj2 instanceof Long;
                        objA = (Boolean) obj2;
                    } catch (Throwable th2) {
                        objA = We.l.a(th2);
                    }
                    Throwable thA = We.k.a(objA);
                    if (thA != null) {
                        C3766a.f30664a.getClass();
                        if (!C3766a.b()) {
                            thA = null;
                        }
                        Object obj3 = D9.c.b.get("clearCameraCache");
                        Log.w("CameraDynamicRepository", "failed cast " + (obj3 != null ? obj3.getClass() : null) + " to " + Boolean.class, thA);
                    }
                    Object obj4 = objA instanceof k.a ? null : objA;
                    if (obj4 != null) {
                        obj = obj4;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        cVarC.clear();
                    }
                    break;
                } else {
                    Log.w("ClassUseInLaunch", "preloadMore: isUserUnlocked > false", new Object[0]);
                }
                try {
                    boolean z102 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.e.getClass();
                    str = new String[]{P9.B.g(-1898253120, "\uf4b2\uf4a5\uf4ae\uf4a4\uf4a5\uf4b2\uf49f\uf4a5\uf4ae\uf4a7\uf4a9\uf4ae\uf4a5")}[0];
                    if (TextUtils.isEmpty(str)) {
                        System.loadLibrary(str);
                        break;
                    }
                    i11 = 0;
                } catch (Throwable th3) {
                    i11 = 0;
                    Log.w("ClassUseInLaunch", N2.g("preload lib occur error ", th3.getMessage()), new Object[0]);
                }
                L3.l.g().c("loading_class");
                Log.d("CameraAppImpl", "LoadClassUseInLaunch<<", new Object[i11]);
                EffectController.q();
                c3593b = C3593b.C0436b.f29857a;
                zC0 = c3593b.C0();
                boolean zD02 = c3593b.D0();
                boolean zB02 = c3593b.B0();
                if (!zC0 || zD02 || zB02) {
                    Z.a.g().f();
                }
                ((C2784a.C0314a) Z.a.h()).b(1).f();
                if (c3593b.u1() && C3593b.P() && N3.d.f(N3.d.f5600a).isEmpty()) {
                    b.C0156b.f10406a.a(cameraAppImpl.getApplicationContext());
                }
                if (com.xiaomi.camera.cta.requester.c.c()) {
                    Log.d("CameraAppImpl", "Track init start", new Object[0]);
                    Fb.a.a();
                    C3409a.a();
                }
                V7.a aVar2 = new V7.a() { // from class: A.C2
                    @Override // V7.a
                    public final void a(String str4, String str5) {
                        int i372 = CameraAppImpl.f12143f;
                        cameraAppImpl.getClass();
                        Ib.i iVar = new Ib.i();
                        iVar.f3746a = "key_cloudconfig_stat";
                        Ib.g gVar = new Ib.g();
                        gVar.f3742a = new LinkedHashMap();
                        gVar.b = new LinkedHashMap();
                        gVar.e = new LinkedHashMap();
                        iVar.b = gVar;
                        iVar.c(str4, "attr_cloudconfig_module");
                        iVar.d();
                    }
                };
                C3766a c3766a2 = C3766a.f30664a;
                P9.B.g(-1898253120, "\uf4a3\uf4a1\uf4ac\uf4ac\uf4a2\uf4a1\uf4a3\uf4ab");
                C3766a.f30665c.add(aVar2);
                int i372 = Ka.r.f4310G;
                Log.d("LiveShotManager", "clearLivephotoCache E ", new Object[0]);
                fileArrListFiles = Global.getApplication().getCacheDir().listFiles(new Ka.i());
                for (i12 = 0; i12 < fileArrListFiles.length; i12++) {
                    Files.delete(fileArrListFiles[i12].toPath());
                    Log.d("LiveShotManager", "delete tempFile " + fileArrListFiles[i12].getAbsolutePath(), new Object[0]);
                }
                Log.d("LiveShotManager", "clearLivephotoCache X ", new Object[0]);
                arrayListA = Wb.c.a();
                arrayListB = Wb.c.b();
                if (arrayListA != null) {
                    for (Integer num : arrayListA) {
                        CameraAppImpl.c(num.intValue());
                        String str4 = B.b.e;
                        b.C0005b.f1035a.a(11, num.intValue(), FragmentTopAlert.FRAGMENT_INFO, System.currentTimeMillis());
                    }
                }
                if (arrayListB != null) {
                    for (Integer num2 : arrayListB) {
                        CameraAppImpl.c(num2.intValue());
                        String str5 = B.b.e;
                        b.C0005b.f1035a.a(11, num2.intValue(), FragmentTopAlert.FRAGMENT_INFO, System.currentTimeMillis());
                    }
                }
                XCrash.InitParameters initParameters2 = new XCrash.InitParameters();
                initParameters2.disableNativeCrashHandler();
                XCrash.init(cameraAppImpl, initParameters2);
                return;
            case 1:
                ((C9.a) this.b).invoke();
                return;
            case 2:
                ((InterfaceC2906a) this.b).invoke();
                return;
            case 3:
                LogU.i(((FragmentLiveReview) this.b).TAG, "showExitConfirm onClick negative");
                return;
            case 4:
                Camera2Module camera2Module = (Camera2Module) this.b;
                b.C0201b c0201bA = b.c.f12763a.a();
                if (c0201bA != null) {
                    int iB1 = camera2Module.getCameraManager().b1();
                    Log.d("LocalParallelService", C0644w3.i("stopPostProcessor: E. token=", iB1), new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    synchronized (c0201bA) {
                        for (P9.r rVar : c0201bA.f12760a) {
                            synchronized (rVar.f7879j) {
                                i15 = rVar.f7886q;
                                break;
                            }
                            if (iB1 == i15) {
                                arrayList.add(rVar);
                            }
                        }
                    }
                    synchronized (c0201bA) {
                        try {
                            P9.r rVar2 = c0201bA.b;
                            if (rVar2 != null && arrayList.contains(rVar2)) {
                                P9.r rVar3 = c0201bA.b;
                                synchronized (rVar3.f7879j) {
                                    i14 = rVar3.f7886q;
                                    break;
                                }
                                if (i14 == iB1) {
                                    c0201bA.b.p();
                                } else {
                                    Log.w("LocalParallelService", "stopPostProcessor, current processor " + c0201bA.b, new Object[0]);
                                }
                                arrayList.remove(c0201bA.b);
                            }
                        } finally {
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((P9.r) it.next()).p();
                    }
                    Log.d("LocalParallelService", "stopPostProcessor: X", new Object[0]);
                    return;
                }
                return;
            case 5:
                Hc.d dVar = (Hc.d) this.b;
                dVar.getClass();
                XmsTimeline xmsTimeline = a.C0103a.f8632a.e;
                if (xmsTimeline != null) {
                    XmsContext.getInstance().pause(xmsTimeline);
                }
                dVar.p(4);
                return;
            case 6:
                I2.j jVar = (I2.j) this.b;
                WmGalleryPreference wmGalleryPreference = jVar.f3674a;
                LinearLayout linearLayout2 = wmGalleryPreference.f15107a;
                Context context = wmGalleryPreference.f15108c;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                    if (context instanceof AppCompatActivity) {
                        ((AppCompatActivity) context).b.getActionBar().show();
                    }
                    CheckBoxPreference checkBoxPreference = (CheckBoxPreference) wmGalleryPreference.findPreferenceInHierarchy("pref_watermark_switch_key");
                    if (checkBoxPreference != null) {
                        checkBoxPreference.setVisible(true);
                    }
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) wmGalleryPreference.b.getLayoutManager();
                if (linearLayoutManager != null && (linearLayout = wmGalleryPreference.f15107a) != null) {
                    childCount = linearLayout.getChildCount();
                    childAt = wmGalleryPreference.f15107a.getChildAt(wmGalleryPreference.f15113j);
                }
                if (wmGalleryPreference.f15113j > 1) {
                    if (context instanceof AppCompatActivity) {
                        ((AppCompatActivity) context).b.getActionBar().m();
                    }
                    if (childAt != null && wmGalleryPreference.f15113j < childCount) {
                        linearLayoutManager.scrollToPositionWithOffset(wmGalleryPreference.b.getChildCount() - 1, -childAt.getTop());
                    }
                }
                if (childAt == null || (horizontalScrollView = (HorizontalScrollView) childAt.findViewById(R.id.type_scroll_view)) == null || (view = wmGalleryPreference.f15110g) == null) {
                    return;
                }
                view.post(new Be.d(i17, jVar, horizontalScrollView));
                return;
            case 7:
                Ka.r rVar4 = (Ka.r) this.b;
                rVar4.getClass();
                V3.e1.impl().ifPresent(new C0587l0(19));
                com.android.camera.module.J j10 = rVar4.f4317a.get();
                if (j10 instanceof BaseModule) {
                    ((BaseModule) j10).lockScreenOrientation(true);
                    return;
                }
                return;
            case 8:
                ((C0997g0) this.b).C();
                return;
            case 9:
                ((FragmentLiveMasterMusicCut) this.b).f19209m.setChecked(true);
                return;
            case 10:
                Xb.t.b((String) this.b);
                return;
            case 11:
                ComponentActivity.menuHostHelper$lambda$0((ComponentActivity) this.b);
                return;
            case 12:
                ((ContentLoadingProgressBar) this.b).showOnUiThread();
                return;
            case 13:
                FragmentBottomIntentDone fragmentBottomIntentDone = (FragmentBottomIntentDone) this.b;
                fragmentBottomIntentDone.f13324h.setVisibility(0);
                fragmentBottomIntentDone.f13325i.setVisibility(8);
                fragmentBottomIntentDone.f13327k.setVisibility(0);
                return;
            case 14:
                ((FragmentSwitchButtons) this.b).wc();
                return;
            case 15:
                Xb.I.e((TextView) this.b);
                return;
            case 16:
                ((FragmentTopMenu) this.b).f14790j0.sendAccessibilityEvent(128);
                return;
            case 17:
                Camera2Module.lambda$doAttach$35((P9.o) this.b);
                return;
            case 18:
                ((VideoModule) this.b).lambda$checkLapseError$9();
                return;
            case 19:
                Log.v("RecorderController", "[WTP] mediarecorder reset and release: E");
                long jCurrentTimeMillis = System.currentTimeMillis();
                vb.p pVar = (vb.p) this.b;
                pVar.reset();
                Log.v("RecorderController", "releaseRecorder: reset cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                pVar.release();
                Log.v("RecorderController", "releaseRecorder: release cost: " + (System.currentTimeMillis() - jCurrentTimeMillis2));
                Log.v("RecorderController", "[WTP] mediarecorder reset and release: X");
                return;
            case 20:
                ((com.android.camera.ui.B0) this.b).f15941i.setVisibility(8);
                return;
            case 21:
                ((AidlBGServiceClient) this.b).lambda$initAfterConnected$2();
                return;
            case 22:
                ((MiLiveModule) this.b).lambda$notifyFirstFrameArrived$3();
                return;
            case 23:
                LogU.i(((FragmentVVProcess) this.b).TAG, "showExitConfirm onClick negative");
                return;
            case 24:
                ((CosmeticMirrorModule) this.b).lambda$onActive$7();
                return;
            case 25:
                ((GalleryContainerManager) this.b).d.clear();
                return;
            case 26:
                ActionBarImpl actionBarImpl = (ActionBarImpl) this.b;
                actionBarImpl.r(actionBarImpl.f24873g, actionBarImpl.f24874h);
                return;
            case 27:
                ((LinkedBlockingQueue) this.b).clear();
                return;
            case 28:
                ViewGroup viewGroup = (ViewGroup) ((TimerBurstSeekBar) this.b).getParent();
                if (viewGroup != null) {
                    int iC = com.android.camera.data.data.s.c();
                    viewGroup.setContentDescription(viewGroup.getContext().getResources().getQuantityString(Aa.b.accessibility_timer_burst_interval, iC, Integer.valueOf(iC)));
                    viewGroup.sendAccessibilityEvent(128);
                    return;
                }
                return;
            default:
                t2.b bVar = (t2.b) this.b;
                synchronized (bVar.f28450b0) {
                    MIGL.glDeleteTextures(bVar.f28447Z, "CameraPresentation");
                    bVar.f28447Z[0] = 0;
                    break;
                }
                Je.a aVar3 = bVar.f28452c0;
                aVar3.getClass();
                LogRE.d("PresentationRenderEngine", "release start");
                ReentrantLock reentrantLock = aVar3.f4078i;
                reentrantLock.lock();
                Ge.f fVar = aVar3.f4079j;
                if (fVar != null) {
                    fVar.d();
                    aVar3.f4079j = null;
                }
                reentrantLock.unlock();
                aVar3.d = null;
                LogRE.d("PresentationRenderEngine", "release end");
                bVar.f28454e0 = Ge.a.f3097a;
                bVar.f28453d0 = null;
                bVar.f28452c0 = null;
                Log.d("CameraPresentation", "releaseGL end on GL thread", new Object[0]);
                return;
        }
    }
}
