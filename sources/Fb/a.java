package Fb;

import A.W;
import Cg.p;
import Wb.f;
import android.app.Application;
import android.os.Build;
import android.os.UserManager;
import com.android.camera.log.Log;
import com.market.sdk.utils.Constants$Properties;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import io.reactivex.Scheduler;
import kotlin.jvm.internal.l;
import w7.C3593b;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: Fb.a$a, reason: collision with other inner class name */
    public static final class C0036a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f2843a;

        static {
            boolean z4 = C3593b.f29847h;
            f2843a = C3593b.C0436b.f29857a.x() ? "31000000285" : "31000402272";
        }
    }

    public static final void a() {
        String appId = C0036a.f2843a;
        String DEVICE = Build.DEVICE;
        String strB = f.b(Constants$Properties.RO_PRODUCT_MOD_DEVICE, DEVICE);
        l.e(strB, "get(...)");
        String strB2 = f.b("ro.product.marketname", "");
        l.e(strB2, "get(...)");
        l.e(DEVICE, "DEVICE");
        boolean z4 = (p.Q(strB2, DEVICE, false) || f.c("camera.test.auto", false)) ? false : true;
        l.f(appId, "appId");
        Application application = Global.getApplication();
        l.e(application, "getApplication(...)");
        Scheduler scheduler = CameraSchedulers.sCameraWorkScheduler;
        if (b.f2844a) {
            return;
        }
        Object systemService = application.getSystemService("user");
        UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
        if (userManager == null || !userManager.isUserUnlocked()) {
            return;
        }
        b.b = f.c("camera.debug.dump_stat_event", false);
        if (f.c("camera.camera_statistic", true)) {
            try {
                b.d = OneTrack.createInstance(application, new Configuration.Builder().setProjectId("camera-77120").setPrivateKeyId("e0c8a21dc4d22b6884eb9e8f348cc3416d13dfaf").setAppId(appId).setChannel(strB).setMode(OneTrack.Mode.APP).setExceptionCatcherEnable(z4).setAutoTrackActivityAction(true).build());
                OneTrack.setDebugMode(false);
                OneTrack.setTestMode(false);
                b.f2845c = scheduler;
                b.f2844a = true;
                Log.d("MiStatsWrapper", "initTrack: success.", new Object[0]);
            } catch (Exception e) {
                Log.e("MiStatsWrapper", W.d(e, "initTrack: fail: "), new Object[0]);
            }
        }
    }
}
