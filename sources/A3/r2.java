package A3;

import A.N2;
import A.RunnableC0650y;
import A.b4;
import S3.g;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.data.observeable.VMFeature;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.play.core.splitinstall.SplitInstallManager;
import com.google.android.play.core.splitinstall.SplitInstallManagerFactory;
import com.google.android.play.core.splitinstall.SplitInstallRequest;
import com.google.android.play.core.splitinstall.SplitInstallSessionState;
import com.google.android.play.core.splitinstall.SplitInstallStateUpdatedListener;
import com.iqiyi.android.qigsaw.core.Qigsaw;
import com.iqiyi.android.qigsaw.core.SplitConfiguration;
import com.iqiyi.android.qigsaw.core.common.FileUtil;
import com.iqiyi.android.qigsaw.core.splitinstall.SplitInstallInternalErrorCode;
import com.iqiyi.android.qigsaw.core.splitreport.SplitInstallError;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManagerService;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import miuix.appcompat.app.AlertDialog;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"RestrictedApi"})
public final class r2 implements V3.E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActivityBase f798a;
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f799c;
    public ArrayList d;
    public SplitInstallManager e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ConcurrentHashMap<String, Integer> f800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ConcurrentHashMap<String, Long> f801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ConcurrentHashMap<String, String> f802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public VMFeature f803i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Disposable f804j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f805k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AlertDialog f806l;

    public class a implements SplitInstallStateUpdatedListener {
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00ce  */
        @Override // com.google.android.play.core.listener.StateUpdatedListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onStateUpdate(SplitInstallSessionState splitInstallSessionState) {
            SplitInstallSessionState splitInstallSessionState2 = splitInstallSessionState;
            r2 r2Var = r2.this;
            String str = splitInstallSessionState2.moduleNames().get(0);
            if (r2Var.f800f == null) {
                r2Var.f800f = new ConcurrentHashMap<>();
            }
            Integer num = r2Var.f800f.get(str);
            if (num != null && num.intValue() == -1) {
                r2Var.f800f.put(str, Integer.valueOf(splitInstallSessionState2.sessionId()));
                r2Var.n(str);
                return;
            }
            r2Var.f800f.put(str, Integer.valueOf(splitInstallSessionState2.sessionId()));
            switch (splitInstallSessionState2.status()) {
                case 1:
                    Log.d("FML", "PENDING", new Object[0]);
                    r2Var.f803i.updateState(str, 17);
                    break;
                case 2:
                    int iRound = Math.round((splitInstallSessionState2.bytesDownloaded() * 100.0f) / r2Var.G(str));
                    r2Var.f803i.updateState(str, Integer.valueOf(VMFeature.wrapDownloadingProgress(iRound)));
                    Log.d("FML", "DOWNLOADING: " + iRound, new Object[0]);
                    break;
                case 3:
                    r2Var.f803i.updateState(str, 20);
                    Log.d("FML", "DOWNLOADED", new Object[0]);
                    break;
                case 4:
                    Log.d("FML", "INSTALLING", new Object[0]);
                    break;
                case 5:
                    r2.m(5, str);
                    r2Var.f803i.updateState(str, 22);
                    r2Var.f803i.removeFeature(str);
                    Log.d("FML", "onInstalled: " + str, new Object[0]);
                    r2Var.f800f.remove(str);
                    r2Var.f799c.add(str);
                    if (r2Var.e.getInstalledModules().contains(str)) {
                        r2Var.s();
                    } else {
                        r2Var.e.startInstall(SplitInstallRequest.newBuilder().addModule(str).build()).addOnFailureListener(new s2());
                        r2Var.s();
                    }
                    break;
                case 6:
                    int iErrorCode = splitInstallSessionState2.errorCode();
                    r2.m(iErrorCode, str);
                    Log.e("FML", "FAILED :" + iErrorCode, new Object[0]);
                    if (iErrorCode != -6) {
                        if (iErrorCode != 257 && iErrorCode != 258) {
                            switch (iErrorCode) {
                                default:
                                    switch (iErrorCode) {
                                        case SplitInstallError.DEX_OAT_FAILED /* -18 */:
                                        case SplitInstallError.CLASSLOADER_CREATE_FAILED /* -17 */:
                                        case SplitInstallError.MARK_CREATE_FAILED /* -16 */:
                                        case SplitInstallError.LIB_EXTRACT_FAILED /* -15 */:
                                        case SplitInstallError.DEX_EXTRACT_FAILED /* -14 */:
                                        case SplitInstallError.MD5_ERROR /* -13 */:
                                        case SplitInstallError.SIGNATURE_MISMATCH /* -12 */:
                                        case SplitInstallError.APK_FILE_ILLEGAL /* -11 */:
                                            Log.e("FML", "FAILED : SplitInstallError...", new Object[0]);
                                            L3.l.g().a(L3.a.f4653J0, 2000L, new String[0]);
                                            break;
                                    }
                                case -100:
                                case SplitInstallInternalErrorCode.BUILTIN_SPLIT_APK_COPIED_FAILED /* -99 */:
                                case SplitInstallInternalErrorCode.UNINSTALLATION_UNSUPPORTED /* -98 */:
                                    iErrorCode = 258;
                                    break;
                            }
                        }
                    } else {
                        iErrorCode = 257;
                    }
                    r2Var.f803i.updateState(str, Integer.valueOf(iErrorCode));
                    r2Var.f803i.removeFeature(str);
                    Log.d("FML", "onFailed: " + str, new Object[0]);
                    r2Var.f800f.remove(str);
                    HashMap<String, Integer> state = r2Var.f803i.getState();
                    ArrayList<String> arrayList = new ArrayList();
                    for (Map.Entry<String, Integer> entry : state.entrySet()) {
                        if (entry.getValue().intValue() == 18) {
                            arrayList.add(entry.getKey());
                        }
                    }
                    for (String str2 : arrayList) {
                        r2Var.f803i.updateState(str2, 19);
                        r2Var.f803i.getState().remove(str2);
                    }
                    break;
                case 7:
                    Log.d("FML", "CANCELED", new Object[0]);
                    r2.m(7, str);
                    r2Var.f803i.updateState(str, 19);
                    r2Var.f803i.getState().remove(str);
                    Log.d("FML", "onCanceled: " + str, new Object[0]);
                    r2Var.f800f.remove(str);
                    r2Var.s();
                    break;
                case 9:
                    Log.d("FML", "CANCELING", new Object[0]);
                    r2Var.f803i.updateState(str, 19);
                    break;
            }
        }
    }

    public static void T(String str) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_feature";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(str, "attr_operate_state");
        iVar.d();
    }

    public static void m(int i10, String str) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_feature";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(str + "_" + i10, "attr_feature_install_result");
        iVar.d();
    }

    public final void B(String str, Runnable runnable) {
        Integer num = this.f803i.getState().get(str);
        if (num == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 18) {
            this.f803i.updateState(str, 19);
            this.f803i.getState().remove(str);
        } else if (iIntValue == 20) {
            return;
        } else {
            n(str);
        }
        T("attr_feature_install_cancel_conform");
        Log.d("FML", "cancel confirm:" + str, new Object[0]);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // V3.E0
    @JacocoIgnore(ignore = false, key = "supportAutoDownloadFeature", type = 0)
    public final boolean B4() {
        if (com.xiaomi.camera.cta.requester.c.c()) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.S5() || !Z.a.f().g("pref_feature_auto_download_key", false) || !Eh.a.e() || this.f803i.inDownloadingOrWaiting()) {
                return false;
            }
            ArrayList arrayList = this.f799c;
            e0.p pVar = (e0.p) Z.a.f().v(e0.p.class);
            CopyOnWriteArrayList copyOnWriteArrayListL = pVar.l();
            CopyOnWriteArrayList copyOnWriteArrayListN = pVar.n();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(copyOnWriteArrayListL);
            arrayList2.addAll(copyOnWriteArrayListN);
            this.f804j = Observable.fromIterable(arrayList2).filter(new m2(arrayList)).zipWith(Observable.interval(100L, TimeUnit.MILLISECONDS), new A.O()).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new n2(this, 0));
            return true;
        }
        return false;
    }

    public final long G(String str) {
        SplitInfo splitInfo;
        init();
        if (this.f801g == null) {
            this.f801g = new ConcurrentHashMap<>();
        }
        if (this.f802h == null) {
            this.f802h = new ConcurrentHashMap<>();
        }
        Log.d("FML", N2.g("getFeatureSize featureName :", str), new Object[0]);
        if (this.f801g.get(str) == null && (splitInfo = SplitInfoManagerService.getInstance().getSplitInfo(this.b, str)) != null) {
            this.f801g.put(str, Long.valueOf(splitInfo.getSize()));
            this.f802h.put(str, splitInfo.getSplitVersion());
        }
        return this.f801g.get(str).longValue();
    }

    @Override // V3.E0
    public final AlertDialog G0(String str, boolean z4, Context context, boolean z7, Runnable runnable) {
        Log.d("FML", N2.g("cancel :", str), new Object[0]);
        if (!z4) {
            B(str, runnable);
            return null;
        }
        AlertDialog alertDialogB = Xb.p.b(context, null, context.getResources().getString(R.string.fh2, ((e0.p) Z.a.f().v(e0.p.class)).k(VMFeature.getLocalModeByFeatureName(str), z7)), context.getString(R.string.fuk), new q2(0, str, this, runnable), null, null, context.getString(R.string.gm_), null);
        T("attr_feature_install_cancel_show");
        return alertDialogB;
    }

    @Override // V3.E0
    public final boolean Kd(String str) {
        return this.f799c.contains(str);
    }

    @Override // V3.E0
    public final AlertDialog Qe(String str, Context context, boolean z4, Runnable runnable) {
        boolean z7;
        Log.d("FML", N2.g("check :", str), new Object[0]);
        if (!com.xiaomi.camera.cta.requester.c.c()) {
            Log.d("FML", "check cta", new Object[0]);
            ActivityBase activity = this.f798a;
            kotlin.jvm.internal.l.f(activity, "activity");
            com.xiaomi.camera.cta.requester.d.c(activity, null);
            return null;
        }
        if (!Eh.a.d()) {
            Log.d("FML", "check networkError", new Object[0]);
            b4.c(context, R.string.fhb, false);
            return null;
        }
        boolean zE = Eh.a.e();
        long jG = G(str);
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_feature";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(str, "attr_feature_name_version");
        iVar.c(String.valueOf(!z4 ? 1 : 0), "attr_feature_install_from");
        iVar.c(String.valueOf(zE), "attr_feature_install_use_wifi");
        iVar.d();
        if (!zE) {
            AlertDialog alertDialogB = Xb.p.b(context, context.getResources().getString(R.string.fhc), context.getResources().getString(C3594c.f29867m ? R.string.fh_ : R.string.fh9, new DecimalFormat("###.00").format(jG / 1048576.0d)), context.getString(R.string.fh3), new p2(0, this, context, str, runnable), null, null, context.getString(R.string.gm_), null);
            T("attr_feature_install_cellular_show");
            return alertDialogB;
        }
        Log.d("FML", "check connected", new Object[0]);
        if (!Z.a.f().g("pref_camera_download_hint_check_on_wifi_shown_key", true) || (z7 = C3594c.f29867m)) {
            if (S(str)) {
                runnable.run();
            }
            return null;
        }
        this.f806l = Xb.p.c(context, context.getResources().getString(R.string.fhc), context.getResources().getString(z7 ? R.string.fh5 : R.string.fh6, new DecimalFormat("###.00").format(jG / 1048576.0d)), context.getString(R.string.fh3), new o2(this, context, str, runnable, 0), null, null, context.getString(R.string.gm_), new A.H1(this, 2), context.getString(z7 ? R.string.fh7 : R.string.fh8), Z.a.f().g("pref_camera_download_hint_check_on_wifi_checked_key", true), new RunnableC0650y(this, 2));
        T("attr_feature_install_wifi_show");
        return this.f806l;
    }

    @MainThread
    public final boolean S(String str) {
        if (e1(str)) {
            return false;
        }
        if (this.f800f == null) {
            this.f800f = new ConcurrentHashMap<>();
        }
        Log.d("FML", N2.g("startInstall :", str), new Object[0]);
        init();
        if (!this.f800f.isEmpty()) {
            this.f803i.updateState(str, 18);
            return false;
        }
        this.f800f.put(str, 1);
        SplitInstallRequest.Builder builderNewBuilder = SplitInstallRequest.newBuilder();
        builderNewBuilder.addModule(str);
        this.e.startInstall(builderNewBuilder.build());
        return true;
    }

    @Override // V3.E0
    @MainThread
    public final boolean e1(String str) {
        init();
        return this.e.getInstalledModules().contains(str);
    }

    @Override // V3.E0
    @MainThread
    public final void init() {
        if (this.e != null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Qigsaw.install(this.b, new I3.c(), SplitConfiguration.newBuilder().splitLoadMode(2).logger(new J3.a()).verifySignature(false).loadReporter(new J3.c(this.b)).installReporter(new J3.b(this.b)).uninstallReporter(new J3.d(this.b)).updateReporter(new J3.e(this.b)).build());
        Log.d("FML", A.W.a(jCurrentTimeMillis, "ms", new StringBuilder("init: split attach cost ")), new Object[0]);
        Qigsaw.onApplicationCreated();
        SplitInstallManager splitInstallManagerCreate = SplitInstallManagerFactory.create(this.b);
        this.e = splitInstallManagerCreate;
        splitInstallManagerCreate.registerListener(this.f805k);
        Set<String> installedModules = this.e.getInstalledModules();
        this.f803i = (VMFeature) Z.a.d().a(VMFeature.class);
        Iterator<String> it = installedModules.iterator();
        while (it.hasNext()) {
            this.f799c.add(it.next());
        }
    }

    public final void n(String str) {
        Integer num = this.f800f.get(str);
        if (num == null) {
            this.f800f.put(str, -1);
        } else {
            this.e.cancelInstall(num.intValue());
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        Log.d("FML", "registerProtocol: Thread name = " + Thread.currentThread().getName(), new Object[0]);
        g.a.f8386a.a(V3.E0.class, this);
    }

    public final void s() {
        String waitingFeature = this.f803i.getWaitingFeature();
        if (TextUtils.isEmpty(waitingFeature)) {
            return;
        }
        this.f803i.updateState(waitingFeature, 17);
        S(waitingFeature);
    }

    @Override // V3.E0
    public final void td(String str) {
        FileUtil.deleteDir(new File(this.b.getFilesDir().getParent(), "app_qigsaw/5.0.0.0/".concat(str)));
        System.exit(0);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        Log.d("FML", "unRegisterProtocol: Thread name = " + Thread.currentThread().getName(), new Object[0]);
        this.b = null;
        this.f798a = null;
        Disposable disposable = this.f804j;
        if (disposable != null && !disposable.isDisposed()) {
            this.f804j.dispose();
            this.f804j = null;
        }
        if (this.e != null) {
            ConcurrentHashMap<String, Integer> concurrentHashMap = this.f800f;
            if (concurrentHashMap != null) {
                Iterator<Map.Entry<String, Integer>> it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    n(it.next().getKey());
                }
            }
            this.f799c.clear();
            this.d.clear();
            this.e.unregisterListener(this.f805k);
        }
        g.a.f8386a.b(V3.E0.class, this);
    }
}
