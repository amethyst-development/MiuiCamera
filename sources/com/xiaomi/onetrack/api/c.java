package com.xiaomi.onetrack.api;

import A.Q;
import A.S;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.WorkRequest;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OnMainThreadException;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.ServiceQualityEvent;
import com.xiaomi.onetrack.util.DeviceUtil;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {
    protected static ExecutorService b = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f19907h = "BaseOneTrackImp";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ao f19908a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f19909c;
    protected ap d;
    protected Configuration e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected OneTrack.ICommonPropertyProvider f19910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected com.xiaomi.onetrack.util.x f19911g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f19912i;

    public c(Context context, Configuration configuration) {
        Context applicationContext = context.getApplicationContext();
        this.f19909c = applicationContext;
        this.e = configuration;
        e(applicationContext);
        Log.d(f19907h, "OneTrackImp init : " + configuration.toString());
        Log.d(f19907h, "OneTrackImp sdk ver : 3.1.2");
        com.xiaomi.onetrack.util.r.a(f19907h, "BuildConfig.Channel:global");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void e(Context context) {
        com.xiaomi.onetrack.util.s.a(this.e.isInternational(), this.e.getRegion(), this.e.getMode());
        OneTrack.Mode mode = this.e.getMode();
        OneTrack.Mode mode2 = OneTrack.Mode.APP;
        if (mode == mode2) {
            com.xiaomi.onetrack.util.s.a(this.e.isOverrideMiuiRegionSetting());
        }
        if (b == null) {
            b = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        }
        this.f19911g = new com.xiaomi.onetrack.util.x(this.e);
        a(context);
        m();
        if (this.e.getMode() == mode2) {
            b(context);
            if (this.e.isExceptionCatcherEnable()) {
                com.xiaomi.onetrack.util.j.a(new d(this, context));
            }
        }
        b.execute(new o(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(String str) {
        if ("onetrack_dau".equals(str) || al.f19795ah.equals(str) || "ot_login".equals(str) || "ot_logout".equals(str)) {
            return false;
        }
        boolean zA = com.xiaomi.onetrack.util.t.a(str);
        if (!zA) {
            com.xiaomi.onetrack.util.r.b(f19907h, "Invalid eventname: " + str + ". Eventname can only consist of numbers, letters, underscores ,and can not start with a number or \"onetrack_\" or \"ot_\"");
        }
        return !zA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject g(String str) throws Throwable {
        try {
            OneTrack.ICommonPropertyProvider iCommonPropertyProvider = this.f19910f;
            JSONObject jSONObjectA = com.xiaomi.onetrack.util.t.a(iCommonPropertyProvider != null ? iCommonPropertyProvider.getDynamicProperty(str) : null, false);
            String strA = com.xiaomi.onetrack.util.m.a(com.xiaomi.onetrack.util.t.a(this.e));
            return com.xiaomi.onetrack.util.t.a(jSONObjectA, !TextUtils.isEmpty(strA) ? new JSONObject(strA) : null);
        } catch (Exception e) {
            S.m(e, new StringBuilder("getCommonProperty failed, e: "), f19907h);
            return null;
        }
    }

    private void m() {
        Handler handler = new Handler(Looper.getMainLooper());
        this.f19912i = handler;
        if (handler.getLooper() != null) {
            com.xiaomi.onetrack.util.j.a(new z(this));
            this.f19912i.postDelayed(new ab(this), ((long) (Math.random() * 1000.0d * 20.0d)) + WorkRequest.MIN_BACKOFF_MILLIS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        com.xiaomi.onetrack.util.r.a(f19907h, "triggerOTMonitorBusiness");
        com.xiaomi.onetrack.util.j.a(new ac(this));
        Handler handler = this.f19912i;
        if (handler == null || handler.getLooper() == null) {
            return;
        }
        this.f19912i.postDelayed(new ad(this), 1800000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        b.execute(new n(this));
    }

    private void p() {
        b.execute(new x(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        if (com.xiaomi.onetrack.c.j.d()) {
            b.execute(new y(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        if (i()) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jB = com.xiaomi.onetrack.util.ac.B();
            if (jCurrentTimeMillis - jB > 0 && com.xiaomi.onetrack.util.ae.a(jB)) {
                com.xiaomi.onetrack.util.r.a(f19907h, "trackMonitorEvent has been tracked today");
                return;
            }
            int i10 = 0;
            do {
                com.xiaomi.onetrack.h.c.a aVarB = com.xiaomi.onetrack.h.b.b.a().b();
                if (aVarB != null) {
                    j().a(al.f19799f, am.a(aVarB, this.e, this.f19911g));
                    com.xiaomi.onetrack.h.b.b.a().a(aVarB.b(), aVarB.a());
                }
                i10++;
                if (aVarB == null) {
                    break;
                }
            } while (i10 <= 100);
            com.xiaomi.onetrack.util.ac.j(System.currentTimeMillis());
        } catch (Exception e) {
            Q.h(e, new StringBuilder("trackMonitorEvent error: "), f19907h);
        }
    }

    private static boolean s() {
        try {
            int i10 = com.xiaomi.onetrack.f.a.b().getPackageManager().getPackageInfo(bd.f19873a, 0).versionCode;
            if (i10 >= 2020062900) {
                return true;
            }
            com.xiaomi.onetrack.util.r.a(f19907h, "system analytics version: " + i10);
        } catch (Throwable th2) {
            com.xiaomi.onetrack.util.r.b(f19907h, "isSupportEmptyEvent error:" + th2.getMessage());
        }
        return false;
    }

    private boolean t() {
        try {
            if (TextUtils.isEmpty(this.e.getAdEventAppId()) || OneTrack.isUseSystemNetTrafficOnly()) {
                return true;
            }
            int i10 = com.xiaomi.onetrack.f.a.b().getPackageManager().getPackageInfo(bd.f19873a, 0).versionCode;
            com.xiaomi.onetrack.util.r.a(f19907h, "system analytics version: " + i10);
            return i10 >= 2022042900;
        } catch (Throwable th2) {
            com.xiaomi.onetrack.util.r.b(f19907h, "isSupportAdMonitor error:" + th2.getMessage());
            return true;
        }
    }

    public abstract void a(Context context);

    public abstract boolean a();

    public void h() {
        try {
            if (!i() && this.e.getMode() == OneTrack.Mode.APP) {
                long jD = com.xiaomi.onetrack.f.a.d();
                String strA = a(jD, com.xiaomi.onetrack.f.a.c());
                String strV = com.xiaomi.onetrack.util.ac.v();
                if (TextUtils.isEmpty(strV)) {
                    com.xiaomi.onetrack.util.ac.i(strA);
                    return;
                }
                JSONObject jSONObject = new JSONObject(strV);
                long jOptLong = jSONObject.optLong(al.f19786Z);
                String strOptString = jSONObject.optString(al.f19788aa);
                if (jOptLong != jD) {
                    com.xiaomi.onetrack.h.d.b.a(this.e.getAppId(), al.f19805l, com.xiaomi.onetrack.h.d.a.e, "", 1);
                    com.xiaomi.onetrack.util.ac.i(strA);
                    j().a(al.f19805l, am.a(jOptLong, strOptString, jD, com.xiaomi.onetrack.f.a.f(), this.e, this.f19911g));
                }
            }
        } catch (Exception e) {
            Q.h(e, new StringBuilder("trackUpgradeEvent error: "), f19907h);
            if (e instanceof JSONException) {
                com.xiaomi.onetrack.h.d.b.a(this.e.getAppId(), al.f19805l, com.xiaomi.onetrack.h.d.a.f20298g, "", 1);
                a(j(), this.e, this.f19911g, al.f19805l, com.xiaomi.onetrack.h.d.a.f20298g, "");
            }
        }
    }

    public boolean i() {
        if (!OneTrack.isDisable()) {
            return false;
        }
        com.xiaomi.onetrack.util.r.a(f19907h, "isDisable is true,Not allowed Track");
        return true;
    }

    public ao j() {
        return this.f19908a;
    }

    public boolean k() {
        if (com.xiaomi.onetrack.util.r.f20519a) {
            com.xiaomi.onetrack.util.r.a(f19907h, "enable:" + l() + " isSupportEmptyEvent: " + s() + "_isSupportAdMonitor():" + t());
        }
        return l() && s() && t();
    }

    public boolean l() {
        try {
            int componentEnabledSetting = com.xiaomi.onetrack.f.a.b().getPackageManager().getComponentEnabledSetting(new ComponentName(bd.f19873a, bd.b));
            return componentEnabledSetting == 1 || componentEnabledSetting == 0;
        } catch (Exception e) {
            Q.h(e, new StringBuilder("enable error:"), f19907h);
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public OneTrack.ICommonPropertyProvider d() {
        return this.f19910f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject d(Map<String, Object> map) throws Throwable {
        try {
            JSONObject jSONObjectA = com.xiaomi.onetrack.util.t.a(map, false);
            String strA = com.xiaomi.onetrack.util.m.a(com.xiaomi.onetrack.util.t.a(this.e));
            return com.xiaomi.onetrack.util.t.a(jSONObjectA, !TextUtils.isEmpty(strA) ? new JSONObject(strA) : null);
        } catch (Exception e) {
            S.m(e, new StringBuilder("getCommonPropertyForException failed, e: "), f19907h);
            return null;
        }
    }

    public boolean b() {
        if (this.e.isOverrideMiuiRegionSetting()) {
            return TextUtils.equals(com.xiaomi.onetrack.util.s.m(), this.e.getRegion());
        }
        return true;
    }

    public void c(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        b.execute(new s(this, map));
    }

    public void c() {
        b.execute(new t(this));
    }

    public void b(Map<String, ? extends Number> map) {
        b.execute(new j(this, map));
    }

    public void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = str.toUpperCase();
        }
        com.xiaomi.onetrack.util.s.a(this.e.isInternational(), str, this.e.getMode());
        com.xiaomi.onetrack.b.a.a().d(str);
    }

    public void f() {
        DeviceUtil.e();
    }

    public void a(String str, String str2, Map<String, Object> map) {
        b.execute(new ae(this, str2, map, str));
    }

    public void b(Context context) {
        ((Application) context).registerActivityLifecycleCallbacks(new m(this));
    }

    public void a(String str, Map<String, Object> map) {
        b.execute(new af(this, str, map));
    }

    public void b(String str) {
        b.execute(new u(this, str));
    }

    public void a(String str, Map<String, Object> map, List<String> list) {
        b.execute(new ag(this, str, map, list));
    }

    public void b(boolean z4) {
        if (this.e.isUseCustomPrivacyPolicy()) {
            b.execute(new aa(this, z4));
        }
    }

    public void a(String str) {
        b.execute(new e(this, str));
    }

    public String c(Context context) throws OnMainThreadException {
        if (!com.xiaomi.onetrack.util.y.a()) {
            return DeviceUtil.e(context);
        }
        throw new OnMainThreadException("Can't call this method on main thread");
    }

    public void a(String str, String str2, String str3, String str4, String str5, long j10, Map<String, Object> map, boolean z4) {
        b.execute(new f(this, z4, str3, map, str, str2, str5, str4, j10));
    }

    public void a(Map<String, Object> map) {
        b.execute(new g(this, map));
    }

    public void a(String str, Object obj) {
        b.execute(new h(this, obj, str));
    }

    public void c(boolean z4) {
        com.xiaomi.onetrack.util.x xVar = this.f19911g;
        if (xVar != null) {
            xVar.b(z4);
        }
    }

    public void a(String str, OneTrack.UserIdType userIdType, Map<String, Object> map, boolean z4) {
        b.execute(new i(this, str, userIdType, z4, map));
    }

    public boolean g() {
        return DeviceUtil.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(boolean z4) {
        b.execute(new r(this, z4));
    }

    public void a(String str, Number number) {
        b.execute(new k(this, str, number));
    }

    public void d(String str) {
        b.execute(new v(this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(String str) {
        boolean zA = com.xiaomi.onetrack.util.t.a(str);
        if (!zA) {
            com.xiaomi.onetrack.util.r.b(f19907h, "Invalid eventname: " + str + ". Eventname can only consist of numbers, letters, underscores ,and can not start with a number or \"onetrack_\" or \"ot_\"");
        }
        return !zA;
    }

    public void a(Map<String, Object> map, boolean z4) {
        b.execute(new l(this, z4, map));
    }

    public String d(Context context) throws OnMainThreadException {
        if (!com.xiaomi.onetrack.util.y.a()) {
            return DeviceUtil.f(context);
        }
        throw new OnMainThreadException("Can't call this method on main thread");
    }

    public void a(String str, boolean z4) {
        b.execute(new p(this, str, z4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, long j10) {
        b.execute(new q(this, str, j10));
    }

    public String e() throws OnMainThreadException {
        if (!com.xiaomi.onetrack.util.y.a()) {
            return com.xiaomi.onetrack.util.q.a().b();
        }
        throw new OnMainThreadException("Can't call this method on main thread");
    }

    public void a(OneTrack.ICommonPropertyProvider iCommonPropertyProvider) {
        this.f19910f = iCommonPropertyProvider;
    }

    public void d(boolean z4) {
        com.xiaomi.onetrack.util.oaid.a.a().a(z4);
    }

    public void a(ServiceQualityEvent serviceQualityEvent) {
        if (serviceQualityEvent == null) {
            return;
        }
        b.execute(new w(this, serviceQualityEvent));
    }

    public void a(boolean z4) {
        com.xiaomi.onetrack.util.r.f20519a = z4;
    }

    private String a(long j10, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(al.f19788aa, str);
        jSONObject.put(al.f19786Z, j10);
        return jSONObject.toString();
    }

    public void a(OneTrack.IEventHook iEventHook) {
        this.f19911g.a(iEventHook);
    }

    public String a(Intent intent) throws OnMainThreadException {
        if (!com.xiaomi.onetrack.util.s.k()) {
            if (!com.xiaomi.onetrack.util.y.a()) {
                if (intent != null && a.a().c()) {
                    return a.a().a(intent);
                }
                com.xiaomi.onetrack.util.r.b(f19907h, "Not allowed to call,intent is null or Not specify the package name");
                return "";
            }
            throw new OnMainThreadException("Can't call this method on main thread");
        }
        com.xiaomi.onetrack.util.r.a(f19907h, "this appActiveBroadcast method is not supported in the international version");
        return "";
    }

    public static void a(ao aoVar, Configuration configuration, com.xiaomi.onetrack.util.x xVar, String str, String str2, String str3) {
        try {
            if (!com.xiaomi.onetrack.h.a.a.a().b(configuration.getAppId(), str)) {
                com.xiaomi.onetrack.util.r.a(f19907h, "trackFailedEvent, should not record");
            } else {
                aoVar.a(al.f19800g, am.a(str, str2, str3, configuration, xVar));
                com.xiaomi.onetrack.h.a.a.a().c(configuration.getAppId(), str);
            }
        } catch (Exception e) {
            Q.h(e, new StringBuilder("trackFailedEvent error: "), f19907h);
        }
    }
}
