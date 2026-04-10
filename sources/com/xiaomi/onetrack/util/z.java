package com.xiaomi.onetrack.util;

import A.Q;
import android.content.Context;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class z {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final String f20567B = "/track/v4";

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final String f20568C = "/track/key_get";

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final String f20569D = "/api/v4/detail/config";

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final String f20570E = "/api/v4/detail/config_common";

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final String f20571F = "/api/v1/token";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20573a = "RegionDomainManager";
    private static final String b = "CN";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f20574c = "INTL";
    private static final String d = "IN";
    private static final String e = "RU";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f20575f = "http://";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f20576g = "https://";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f20577h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f20578i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f20579j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f20580k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f20581l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static String f20582m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static String f20583n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f20584o = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static String f20585p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static String f20586q = "";

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Context f20596G;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final byte[] f20587r = {116, 114, 97, 99, 107, 105, 110, 103, 46, 109, 105, 117, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f20588s = {116, 114, 97, 99, 107, 105, 110, 103, 46, 105, 110, 116, 108, 46, 109, 105, 117, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte[] f20589t = {116, 114, 97, 99, 107, 105, 110, 103, 46, 114, 117, 115, 46, 109, 105, 117, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final byte[] f20590u = {116, 114, 97, 99, 107, 105, 110, 103, 46, 105, 110, 100, 105, 97, 46, 109, 105, 117, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final byte[] f20591v = {116, 114, 97, 99, 107, 105, 110, 103, 46, 101, 117, 46, 109, 105, 117, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final byte[] f20592w = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final byte[] f20593x = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 105, 110, 116, 108, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final byte[] f20594y = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 105, 110, 100, 105, 97, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final byte[] f20595z = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 114, 117, 115, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final byte[] f20566A = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 101, 117, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static ConcurrentHashMap<String, String> f20572H = new ConcurrentHashMap<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final z f20597a = new z();

        private a() {
        }
    }

    private void g() {
        f20577h = a(f20587r);
        f20578i = a(f20588s);
        f20579j = a(f20589t);
        f20580k = a(f20590u);
        f20581l = a(f20591v);
        f20582m = a(f20592w);
        f20583n = a(f20593x);
        f20584o = a(f20594y);
        f20585p = a(f20595z);
        f20586q = a(f20566A);
    }

    private void h() {
        try {
            String strE = ac.e();
            if (TextUtils.isEmpty(strE)) {
                return;
            }
            a(new JSONObject(strE));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private String i() {
        return f20576g;
    }

    private String j() {
        String strL = s.l();
        if (TextUtils.equals(strL, b)) {
            return f20577h;
        }
        String str = f20572H.get(strL);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return com.xiaomi.onetrack.util.a.f20370n.contains(strL.toUpperCase()) ? f20581l : f20578i;
        } catch (Exception e2) {
            r.b(f20573a, "getTrackingHostname error: ", e2);
            return f20578i;
        }
    }

    private String k() {
        String strL = s.l();
        if (TextUtils.equals(strL, b)) {
            return f20582m;
        }
        if (TextUtils.equals(strL, d)) {
            return f20584o;
        }
        if (TextUtils.equals(strL, e)) {
            return f20585p;
        }
        try {
            return com.xiaomi.onetrack.util.a.f20370n.contains(strL.toUpperCase()) ? f20586q : f20583n;
        } catch (Exception e2) {
            r.b(f20573a, "getSdkConfigHost error: ", e2);
            return f20583n;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String a(String str, String str2, String str3) {
        return Q.e(str, str2, str3);
    }

    public String b() {
        try {
            if (TextUtils.isEmpty(ac.i())) {
                com.xiaomi.onetrack.b.e.b();
            }
        } catch (Exception e2) {
            r.a(f20573a, "getTrackingUrl: " + e2.toString());
        }
        return a(i(), j(), f20567B);
    }

    public String c() {
        return a(i(), k(), f20569D);
    }

    public String d() {
        return a(i(), k(), f20570E);
    }

    public String e() {
        return a(i(), j(), f20568C);
    }

    public String f() {
        try {
            if (TextUtils.isEmpty(ac.i())) {
                com.xiaomi.onetrack.b.e.b();
            }
        } catch (Exception e2) {
            r.a(f20573a, "getTrackingUrl: " + e2.toString());
        }
        return a(i(), k(), f20571F);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private z() {
        g();
        f20572H.put(d, f20580k);
        f20572H.put(e, f20579j);
        h();
    }

    public String a(byte[] bArr) {
        String str;
        String str2 = "";
        try {
            str = new String(bArr, "UTF-8");
        } catch (Exception e2) {
            e = e2;
        }
        try {
            r.a(f20573a, "transmitToString host:".concat(str));
            return str;
        } catch (Exception e4) {
            e = e4;
            str2 = str;
            r.b(f20573a, e.getMessage());
            return str2;
        }
    }

    public static z a() {
        return a.f20597a;
    }

    public synchronized void a(JSONObject jSONObject) {
        try {
            r.a(f20573a, "updateHostMap:" + jSONObject.toString());
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObject.optString(next);
                    if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strOptString)) {
                        f20572H.put(next, strOptString);
                    }
                }
                ac.b(new JSONObject(f20572H).toString());
            } catch (Exception e2) {
                r.a(f20573a, "updateHostMap: " + e2.toString());
            }
            r.a(f20573a, "merge config:" + new JSONObject(f20572H).toString());
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
