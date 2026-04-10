package com.xiaomi.onetrack.h.a;

import A.S;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.xiaomi.onetrack.api.al;
import com.xiaomi.onetrack.b.h;
import com.xiaomi.onetrack.util.ac;
import com.xiaomi.onetrack.util.ae;
import com.xiaomi.onetrack.util.o;
import com.xiaomi.onetrack.util.r;
import com.xiaomi.onetrack.util.t;
import com.xiaomi.onetrack.util.x;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20261a = "OTMonitorConfigManager";
    private static final String b = "content://com.miui.analytics.OneTrackProvider/monitorConfig";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f20262c = "monitorConfig";
    private static final String d = "appId";
    private static final String e = "pkg";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f20263f = "sign";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f20264g = "dl";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f20265h = "monitor";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f20266i = "failed";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f20267j = "last_update_time";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f20268k = 1000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f20269l = 100;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f20270m = 10;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static a f20271r;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private HashMap<String, Boolean> f20272n = new HashMap<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private HashMap<String, x> f20273o = new HashMap<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private HashMap<String, Boolean> f20274p = new HashMap<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private HashMap<String, Boolean> f20275q = new HashMap<>();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static a a() {
        if (f20271r == null) {
            synchronized (a.class) {
                try {
                    if (f20271r == null) {
                        f20271r = new a();
                    }
                } finally {
                }
            }
        }
        return f20271r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private synchronized String c(String str) {
        Cursor cursorQuery;
        String string;
        Cursor cursor = null;
        string = null;
        string = null;
        string = null;
        try {
            Uri.Builder builderBuildUpon = Uri.parse(b).buildUpon();
            builderBuildUpon.appendQueryParameter("appId", str);
            builderBuildUpon.appendQueryParameter(e, com.xiaomi.onetrack.f.a.e());
            builderBuildUpon.appendQueryParameter(f20263f, com.xiaomi.onetrack.d.a.a(f20262c + com.xiaomi.onetrack.f.a.e() + str));
            cursorQuery = com.xiaomi.onetrack.f.a.a().getContentResolver().query(builderBuildUpon.build(), null, null, null, null);
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(0);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        r.b(f20261a, "getRemoteMonitorConfig error", e);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    o.b(cursor);
                    throw th;
                }
            }
        } catch (Exception e4) {
            e = e4;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            o.b(cursor);
            throw th;
        }
        o.b(cursorQuery);
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void d(String str) {
        long jN = ac.n(str);
        if (ae.b() == jN / 100) {
            ac.a(str, jN + 1);
        } else {
            ac.a(str, ae.b() * 100);
        }
    }

    private void e(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reportTime", ae.b());
            jSONObject.put("total", 1000);
            jSONObject.put("events", new JSONObject());
            ac.b(str, jSONObject.toString());
        } catch (Exception e2) {
            r.b(f20261a, "setDefaultReportOTFailedTicket error: ", e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void b(String str, x xVar, boolean z4) {
        this.f20272n.put(str, Boolean.valueOf(z4));
        this.f20273o.put(str, xVar);
        a(str);
    }

    private boolean b(String str) {
        long jN = ac.n(str);
        if (ae.b() == jN / 100) {
            return ((int) (jN % 100)) <= 10;
        }
        ac.a(str, ae.b() * 100);
        return true;
    }

    private boolean d(String str, String str2) {
        String strP = ac.p(str);
        if (TextUtils.isEmpty(strP)) {
            e(str);
            return true;
        }
        try {
            JSONObject jSONObject = new JSONObject(strP);
            if (ae.b() == jSONObject.optLong("reportTime")) {
                return jSONObject.optInt("total") > 0 && jSONObject.optJSONObject("events").optInt(str2, 100) > 0;
            }
            e(str);
            return true;
        } catch (Exception e2) {
            r.b(f20261a, "hasReportOTFailedTicket error: ", e2);
            return false;
        }
    }

    public void a(String str, x xVar, boolean z4) {
        JSONObject jSONObjectG;
        this.f20272n.put(str, Boolean.valueOf(z4));
        this.f20273o.put(str, xVar);
        try {
            if (this.f20272n.get(str).booleanValue()) {
                String strO = ac.o(str);
                jSONObjectG = !TextUtils.isEmpty(strO) ? new JSONObject(strO) : null;
            } else {
                jSONObjectG = h.a().g(str);
            }
            if (jSONObjectG == null || jSONObjectG.length() <= 0) {
                return;
            }
            a(str, jSONObjectG);
        } catch (Exception e2) {
            r.b(f20261a, "loadLocalMonitorConfig error: " + e2);
        }
    }

    public boolean b(String str, String str2) {
        if (t.b(str2)) {
            r.a(f20261a, "shouldRecordEventFailed, not record ot_quality event");
            return false;
        }
        if (this.f20273o.get(str) != null && this.f20273o.get(str).a(al.f19800g)) {
            if (this.f20275q.get(str) != null && this.f20275q.get(str).booleanValue()) {
                if (d(str, str2)) {
                    return true;
                }
                r.a(f20261a, "shouldRecordEventFailed, no ticket");
                return false;
            }
            r.a(f20261a, "shouldRecordEventFailed, quality config not permitted");
            return false;
        }
        r.a(f20261a, "shouldRecordEventFailed, privacy not permitted");
        return false;
    }

    public void c(String str, String str2) {
        try {
            String strP = ac.p(str);
            if (TextUtils.isEmpty(strP)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strP);
            if (jSONObject.optLong("reportTime") != ae.b()) {
                return;
            }
            int iOptInt = jSONObject.optInt("total");
            jSONObject.put("total", iOptInt > 0 ? iOptInt - 1 : 0);
            int iOptInt2 = jSONObject.optJSONObject("events").optInt(str2, -1);
            if (iOptInt2 == -1) {
                jSONObject.getJSONObject("events").put(str2, 99);
            } else {
                jSONObject.getJSONObject("events").put(str2, iOptInt2 > 0 ? iOptInt2 - 1 : 0);
            }
            ac.b(str, jSONObject.toString());
        } catch (Exception e2) {
            r.b(f20261a, "updateReportOTFailedTicket error: ", e2);
        }
    }

    public void a(String str) {
        JSONObject jSONObjectG;
        try {
            if (this.f20272n.get(str).booleanValue()) {
                String strO = ac.o(str);
                jSONObjectG = !TextUtils.isEmpty(strO) ? new JSONObject(strO) : null;
                if (b(str) && a(jSONObjectG)) {
                    String strC = c(str);
                    r.a(f20261a, "checkUpdateMonitorConfig, remoteConfig: " + strC + ", cachedConfig: " + strO);
                    if (!TextUtils.isEmpty(strC) && !strC.equals(strO)) {
                        jSONObjectG = new JSONObject(strC);
                        jSONObjectG.put(f20267j, System.currentTimeMillis());
                        ac.a(str, jSONObjectG.toString());
                    }
                    d(str);
                }
            } else {
                jSONObjectG = h.a().g(str);
            }
            if (jSONObjectG == null || jSONObjectG.length() <= 0) {
                return;
            }
            a(str, jSONObjectG);
        } catch (Exception e2) {
            r.b(f20261a, "checkUpdateMonitorConfig error: " + e2);
        }
    }

    private boolean a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            try {
                if (System.currentTimeMillis() - jSONObject.getLong(f20267j) < 1800000) {
                    return false;
                }
            } catch (Exception e2) {
                r.b(f20261a, "shouldGetRemoteMonitorConfig error: " + e2);
            }
        }
        return true;
    }

    public void a(String str, JSONObject jSONObject) {
        boolean z4;
        try {
            long jA = ae.a(jSONObject.optString(f20264g));
            boolean z7 = true;
            if (jA == -1) {
                z4 = jSONObject.optInt("monitor", 0) == 1;
                if (jSONObject.optInt(f20266i, 0) != 1) {
                    z7 = false;
                }
            } else {
                boolean z10 = jA >= System.currentTimeMillis() && jSONObject.optInt("monitor", 0) == 1;
                if (jA < System.currentTimeMillis() || jSONObject.optInt(f20266i, 0) != 1) {
                    z7 = false;
                }
                z4 = z10;
            }
            this.f20274p.put(str, Boolean.valueOf(z4));
            this.f20275q.put(str, Boolean.valueOf(z7));
            r.a(f20261a, "updateCachedMonitorConfig, shouldRecordAppStats: " + z4 + ", shouldRecordEventFailed: " + z7);
            if (z7) {
                return;
            }
            ac.q(str);
        } catch (Exception e2) {
            S.m(e2, new StringBuilder("checkUpdateMonitorConfig error"), f20261a);
        }
    }

    public boolean a(String str, String str2) {
        if (t.b(str2)) {
            r.a(f20261a, "shouldRecordStats, not record ot_quality event");
            return false;
        }
        if (this.f20273o.get(str) != null && this.f20273o.get(str).a(al.f19799f)) {
            return this.f20274p.get(str) != null && this.f20274p.get(str).booleanValue();
        }
        r.a(f20261a, "shouldRecordStats, privacy not permitted");
        return false;
    }
}
