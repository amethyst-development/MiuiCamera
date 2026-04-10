package com.xiaomi.onetrack.b;

import A.N;
import android.text.TextUtils;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.onetrack.BuildConfig;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.util.DeviceUtil;
import com.xiaomi.onetrack.util.ab;
import com.xiaomi.onetrack.util.ac;
import com.xiaomi.onetrack.util.ae;
import com.xiaomi.onetrack.util.r;
import com.xiaomi.onetrack.util.s;
import com.xiaomi.onetrack.util.z;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.poi.ss.usermodel.DateUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f19985a = "l";
    private static final String b = "CommonConfigUpdater";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f19986c = "t";
    private static final String d = "levels";
    private static final String e = "Android";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static ConcurrentHashMap<Integer, Integer> f19987f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f19988g = 172800000;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a() {
        com.xiaomi.onetrack.util.j.a(new f());
    }

    public static void b() {
        if (e()) {
            f();
        } else {
            r.a(b, "CommonConfigUpdater Does not meet prerequisites for request");
        }
    }

    public static Map<Integer, Integer> c() {
        try {
        } catch (Exception e2) {
            r.a(b, "getLevelIntervalConfig: " + e2.toString());
        }
        if (!f19987f.isEmpty()) {
            return f19987f;
        }
        String strI = ac.i();
        if (!TextUtils.isEmpty(strI)) {
            JSONArray jSONArrayOptJSONArray = new JSONObject(strI).optJSONArray(d);
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i10);
                int iOptInt = jSONObject.optInt(f19985a);
                int iOptInt2 = jSONObject.optInt(f19986c);
                if (iOptInt > 0 && iOptInt2 > 0) {
                    f19987f.put(Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2));
                }
            }
        }
        return f19987f.isEmpty() ? g() : f19987f;
    }

    private static boolean e() {
        if (!com.xiaomi.onetrack.g.c.a()) {
            r.b(b, "net is not connected!");
            return false;
        }
        if (TextUtils.isEmpty(ac.i())) {
            return true;
        }
        long jG = ac.g();
        return jG < System.currentTimeMillis() || jG - System.currentTimeMillis() > f19988g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f() {
        if (s.a(b)) {
            return;
        }
        HashMap map = new HashMap();
        try {
            if (OneTrack.getGlobalBasicModeEnable() != 2) {
                String strA = com.xiaomi.onetrack.util.oaid.a.a().a(com.xiaomi.onetrack.f.a.b());
                if (ab.b(strA)) {
                    strA = com.xiaomi.onetrack.d.d.c(strA);
                }
                map.put(l.f20004a, strA);
            }
            map.put(l.f20005c, s.e());
            map.put(l.d, s.d());
            map.put(l.e, s.k() ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : SessionDescription.SUPPORTED_SDP_VERSION);
            map.put(l.f20006f, BuildConfig.SDK_VERSION);
            map.put(l.f20014n, com.xiaomi.onetrack.f.a.c());
            map.put(l.f20007g, s.g());
            map.put(l.f20008h, DeviceUtil.b());
            map.put(l.f20009i, s.l());
            map.put(l.f20013m, e);
            String strD = z.a().d();
            String strB = com.xiaomi.onetrack.g.b.b(strD, map, true);
            r.a(b, "url:" + strD + " response:" + strB);
            a(strB);
        } catch (IOException e2) {
            r.a(b, "requestCloudData: " + e2.toString());
        }
    }

    private static HashMap<Integer, Integer> g() {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(N.e(15000, map, N.e(1000, map, 1, 2), 3), 900000);
        return map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(com.xiaomi.onetrack.g.a.d) == 0) {
                String strOptString = jSONObject.optString(com.xiaomi.onetrack.g.a.e);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("regionUrl");
                    if (jSONObjectOptJSONObject2 != null) {
                        z.a().a(jSONObjectOptJSONObject2);
                    }
                    ac.d(jSONObjectOptJSONObject.toString());
                    ac.c(strOptString);
                }
                ac.e(System.currentTimeMillis() + DateUtil.DAY_MILLISECONDS + ((long) new Random().nextInt(ae.b)));
            }
        } catch (JSONException e2) {
            r.a(b, "saveCommonCloudData: " + e2.toString());
        }
    }
}
