package com.xiaomi.onetrack.f;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.onetrack.BuildConfig;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.api.am;
import com.xiaomi.onetrack.api.an;
import com.xiaomi.onetrack.util.DeviceUtil;
import com.xiaomi.onetrack.util.ab;
import com.xiaomi.onetrack.util.ac;
import com.xiaomi.onetrack.util.ae;
import com.xiaomi.onetrack.util.q;
import com.xiaomi.onetrack.util.r;
import com.xiaomi.onetrack.util.s;
import com.xiaomi.onetrack.util.x;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f20179a = 0;
    public static final int b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f20180c = 2;
    private static final String d = "Event";
    private long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f20181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f20182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f20183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f20184i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private JSONObject f20185j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f20186k;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f20187a;
        private String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f20188c;
        private String d;
        private int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private JSONObject f20189f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f20190g;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public a a(long j10) {
            this.f20187a = this.f20187a;
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public a b(String str) {
            this.f20188c = str;
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public a c(String str) {
            this.d = str;
            return this;
        }

        public a a(String str) {
            this.b = str;
            return this;
        }

        public a b(long j10) {
            this.f20190g = j10;
            return this;
        }

        public a a(int i10) {
            this.e = i10;
            return this;
        }

        public a a(JSONObject jSONObject) {
            this.f20189f = jSONObject;
            return this;
        }

        public b a() {
            return new b(this);
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.onetrack.f.b$b, reason: collision with other inner class name */
    public static class C0284b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static String f20191A = "ot_test_env";

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static String f20192B = "ot_privacy_policy";

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public static String f20193C = "market_name";

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public static String f20194D = "ot_ad";

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public static String f20195E = "ot_basic_mode";

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public static String f20196F = "ot_ad_monitor";

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public static String f20197G = "ot_hybrid_type";

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public static String f20198H = "ot_mi_os";

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public static String f20199I = "ot_device_type";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static String f20200a = "event";
        public static String b = "oaid";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static String f20201c = "gaid";
        public static String d = "android_id";
        public static String e = "instance_id";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static String f20202f = "mfrs";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static String f20203g = "model";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static String f20204h = "platform";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static String f20205i = "miui";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static String f20206j = "build";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static String f20207k = "os_ver";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static String f20208l = "app_id";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static String f20209m = "app_ver";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static String f20210n = "pkg";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static String f20211o = "channel";

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static String f20212p = "e_ts";

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static String f20213q = "tz";

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static String f20214r = "net";

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static String f20215s = "region";

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static String f20216t = "plugin_id";

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static String f20217u = "sdk_ver";

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static String f20218v = "uid";

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static String f20219w = "uid_type";

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static String f20220x = "sid";

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static String f20221y = "sdk_mode";

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static String f20222z = "ot_first_day";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void a(long j10) {
        this.e = j10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public long b() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String c() {
        return this.f20181f;
    }

    public String d() {
        return this.f20182g;
    }

    public String e() {
        return this.f20183h;
    }

    public int f() {
        return this.f20184i;
    }

    public JSONObject g() {
        return this.f20185j;
    }

    public long h() {
        return this.f20186k;
    }

    public boolean i() {
        try {
            JSONObject jSONObject = this.f20185j;
            if (jSONObject == null || !jSONObject.has(am.b) || !this.f20185j.has(am.f19820a) || TextUtils.isEmpty(this.f20181f)) {
                return false;
            }
            return !TextUtils.isEmpty(this.f20182g);
        } catch (Exception e) {
            r.b(d, "check event isValid error, ", e);
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public b() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void a(String str) {
        this.f20181f = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void b(String str) {
        this.f20182g = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void c(String str) {
        this.f20183h = str;
    }

    public b(b bVar) throws JSONException {
        this.e = bVar.b();
        this.f20181f = bVar.c();
        this.f20182g = bVar.d();
        this.f20183h = bVar.e();
        this.f20184i = bVar.f();
        this.f20185j = new JSONObject(bVar.g().toString());
        this.f20186k = bVar.h();
    }

    public void a(int i10) {
        this.f20184i = i10;
    }

    public void b(JSONObject jSONObject) {
        this.f20185j = jSONObject;
    }

    public static JSONObject a(String str, Configuration configuration, x xVar, boolean z4) throws JSONException {
        return a(str, configuration, "", xVar, z4);
    }

    public void b(long j10) {
        this.f20186k = j10;
    }

    public static JSONObject a(String str, Configuration configuration, String str2, x xVar, boolean z4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Context contextB = com.xiaomi.onetrack.f.a.b();
        jSONObject.put(C0284b.f20200a, str);
        boolean zA = a(xVar.b());
        if (!zA) {
            if (s.b() ? s.k() : configuration.isInternational()) {
                if (xVar.b(str)) {
                    String strB = DeviceUtil.b(contextB);
                    if (!TextUtils.isEmpty(strB)) {
                        jSONObject.put(C0284b.f20201c, strB);
                    }
                }
            } else {
                String strA = com.xiaomi.onetrack.util.oaid.a.a().a(contextB);
                jSONObject.put(C0284b.b, strA);
                if (!ab.b(strA)) {
                    jSONObject.put(C0284b.d, DeviceUtil.f(contextB));
                }
            }
            jSONObject.put(C0284b.e, q.a().b());
            a(jSONObject, configuration, str2);
            a(jSONObject, contextB);
            jSONObject.put(C0284b.f20220x, s.h());
        }
        jSONObject.put(C0284b.f20202f, DeviceUtil.d());
        jSONObject.put(C0284b.f20203g, DeviceUtil.b());
        jSONObject.put(C0284b.f20204h, "Android");
        jSONObject.put(C0284b.f20199I, DeviceUtil.h());
        jSONObject.put(C0284b.f20205i, s.e());
        jSONObject.put(C0284b.f20198H, s.f());
        jSONObject.put(C0284b.f20206j, s.d());
        jSONObject.put(C0284b.f20207k, s.g());
        jSONObject.put(C0284b.f20209m, com.xiaomi.onetrack.f.a.c());
        jSONObject.put(C0284b.f20212p, System.currentTimeMillis());
        jSONObject.put(C0284b.f20213q, s.c());
        jSONObject.put(C0284b.f20214r, com.xiaomi.onetrack.g.c.a(contextB).toString());
        String strL = s.l();
        com.xiaomi.onetrack.b.a.a().d(strL);
        jSONObject.put(C0284b.f20215s, strL);
        jSONObject.put(C0284b.f20217u, BuildConfig.SDK_VERSION);
        if (z4) {
            jSONObject.put(C0284b.f20208l, configuration.getAdEventAppId());
        } else {
            jSONObject.put(C0284b.f20208l, configuration.getAppId());
        }
        jSONObject.put(C0284b.f20194D, z4);
        jSONObject.put(C0284b.f20210n, com.xiaomi.onetrack.f.a.e());
        jSONObject.put(C0284b.f20211o, !TextUtils.isEmpty(configuration.getChannel()) ? configuration.getChannel() : "default");
        jSONObject.put(C0284b.f20221y, (configuration.getMode() != null ? configuration.getMode() : OneTrack.Mode.APP).getType());
        jSONObject.put(C0284b.f20222z, ae.b(ac.w()));
        if (r.f20520c) {
            jSONObject.put(C0284b.f20191A, true);
        }
        jSONObject.put(C0284b.f20192B, xVar.a());
        jSONObject.put(C0284b.f20193C, DeviceUtil.c());
        jSONObject.put(C0284b.f20195E, zA);
        return jSONObject;
    }

    private b(a aVar) {
        this.e = aVar.f20187a;
        this.f20181f = aVar.b;
        this.f20182g = aVar.f20188c;
        this.f20183h = aVar.d;
        this.f20184i = aVar.e;
        this.f20185j = aVar.f20189f;
        this.f20186k = aVar.f20190g;
    }

    public static JSONObject a(an anVar, Configuration configuration, x xVar, boolean z4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Context contextB = com.xiaomi.onetrack.f.a.b();
        jSONObject.put(C0284b.f20200a, anVar.a());
        boolean zA = a(xVar.b());
        if (!zA) {
            if (s.b() ? s.k() : configuration.isInternational()) {
                if (xVar.b(anVar.a())) {
                    String strB = DeviceUtil.b(contextB);
                    if (!TextUtils.isEmpty(strB)) {
                        jSONObject.put(C0284b.f20201c, strB);
                    }
                }
            } else {
                String strA = com.xiaomi.onetrack.util.oaid.a.a().a(contextB);
                jSONObject.put(C0284b.b, strA);
                if (!ab.b(strA)) {
                    jSONObject.put(C0284b.d, DeviceUtil.f(contextB));
                }
            }
            jSONObject.put(C0284b.e, q.a().b());
            jSONObject.put(C0284b.f20216t, configuration.getPluginId());
            if (!TextUtils.isEmpty(anVar.e()) && !TextUtils.isEmpty(anVar.f())) {
                jSONObject.put(C0284b.f20218v, anVar.e());
                jSONObject.put(C0284b.f20219w, anVar.f());
            }
            jSONObject.put(C0284b.f20220x, s.h());
        }
        jSONObject.put(C0284b.f20194D, z4);
        jSONObject.put(C0284b.f20202f, DeviceUtil.d());
        jSONObject.put(C0284b.f20203g, DeviceUtil.b());
        jSONObject.put(C0284b.f20204h, "Android");
        jSONObject.put(C0284b.f20199I, DeviceUtil.h());
        jSONObject.put(C0284b.f20205i, s.e());
        jSONObject.put(C0284b.f20198H, s.f());
        jSONObject.put(C0284b.f20206j, s.d());
        jSONObject.put(C0284b.f20207k, s.g());
        jSONObject.put(C0284b.f20209m, com.xiaomi.onetrack.f.a.c());
        jSONObject.put(C0284b.f20212p, anVar.b());
        jSONObject.put(C0284b.f20213q, s.c());
        jSONObject.put(C0284b.f20214r, com.xiaomi.onetrack.g.c.a(contextB).toString());
        jSONObject.put(C0284b.f20215s, s.l());
        jSONObject.put(C0284b.f20217u, BuildConfig.SDK_VERSION);
        jSONObject.put(C0284b.f20208l, anVar.c());
        jSONObject.put(C0284b.f20210n, com.xiaomi.onetrack.f.a.e());
        jSONObject.put(C0284b.f20211o, !TextUtils.isEmpty(anVar.d()) ? anVar.d() : "default");
        jSONObject.put(C0284b.f20221y, (configuration.getMode() != null ? configuration.getMode() : OneTrack.Mode.APP).getType());
        jSONObject.put(C0284b.f20222z, ae.b(ac.w()));
        if (r.f20520c) {
            jSONObject.put(C0284b.f20191A, true);
        }
        jSONObject.put(C0284b.f20192B, xVar.a());
        jSONObject.put(C0284b.f20193C, DeviceUtil.c());
        jSONObject.put(C0284b.f20195E, zA);
        jSONObject.put(C0284b.f20197G, "JS");
        return jSONObject;
    }

    private static void a(JSONObject jSONObject, Context context) throws JSONException {
        String strP = ac.p();
        String strR = ac.r();
        if (TextUtils.isEmpty(strP) || TextUtils.isEmpty(strR)) {
            return;
        }
        jSONObject.put(C0284b.f20218v, strP);
        jSONObject.put(C0284b.f20219w, strR);
    }

    private static void a(JSONObject jSONObject, Configuration configuration, String str) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put(C0284b.f20216t, str);
        } else {
            jSONObject.put(C0284b.f20216t, configuration.getPluginId());
        }
    }

    public static boolean a(boolean z4) {
        return OneTrack.getGlobalBasicModeEnable() == 0 ? z4 : OneTrack.getGlobalBasicModeEnable() != 1 && OneTrack.getGlobalBasicModeEnable() == 2;
    }
}
