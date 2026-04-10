package com.xiaomi.onetrack.api;

import android.content.Context;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.ServiceQualityEvent;
import com.xiaomi.onetrack.f.b;
import com.xiaomi.onetrack.util.DeviceUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f19820a = "B";
    public static final String b = "H";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f19821c = "EventDataBuilder";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(String str, JSONObject jSONObject, Configuration configuration, JSONObject jSONObject2, com.xiaomi.onetrack.util.x xVar) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(b, com.xiaomi.onetrack.f.b.a(str, configuration, xVar, false));
        jSONObject3.put(f19820a, com.xiaomi.onetrack.util.t.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String b(JSONObject jSONObject, Configuration configuration, JSONObject jSONObject2, com.xiaomi.onetrack.util.x xVar) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(b, com.xiaomi.onetrack.f.b.a(al.d, configuration, xVar, false));
        jSONObject3.put(f19820a, com.xiaomi.onetrack.util.t.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String c(JSONObject jSONObject, Configuration configuration, JSONObject jSONObject2, com.xiaomi.onetrack.util.x xVar) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(b, com.xiaomi.onetrack.f.b.a("ot_login", configuration, xVar, false));
        jSONObject3.put(f19820a, com.xiaomi.onetrack.util.t.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String d(JSONObject jSONObject, Configuration configuration, JSONObject jSONObject2, com.xiaomi.onetrack.util.x xVar) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(b, com.xiaomi.onetrack.f.b.a("ot_logout", configuration, xVar, false));
        jSONObject3.put(f19820a, com.xiaomi.onetrack.util.t.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String a(an anVar, JSONObject jSONObject, Configuration configuration, JSONObject jSONObject2, com.xiaomi.onetrack.util.x xVar) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(b, com.xiaomi.onetrack.f.b.a(anVar, configuration, xVar, false));
        jSONObject3.put(f19820a, com.xiaomi.onetrack.util.t.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String a(String str, String str2, Configuration configuration, JSONObject jSONObject, boolean z4, com.xiaomi.onetrack.util.x xVar) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(b, com.xiaomi.onetrack.f.b.a(str2, configuration, xVar, false));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("class", str);
        jSONObject3.put("type", 1);
        jSONObject3.put(al.f19816w, z4);
        jSONObject2.put(f19820a, com.xiaomi.onetrack.util.t.a(jSONObject3, jSONObject));
        return jSONObject2.toString();
    }

    public static String a(String str, String str2, long j10, Configuration configuration, JSONObject jSONObject, com.xiaomi.onetrack.util.x xVar) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(b, com.xiaomi.onetrack.f.b.a(str2, configuration, xVar, false));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("class", str);
        jSONObject3.put("type", 2);
        jSONObject3.put("duration", j10);
        jSONObject2.put(f19820a, com.xiaomi.onetrack.util.t.a(jSONObject3, jSONObject));
        return jSONObject2.toString();
    }

    public static String a(String str, String str2, String str3, String str4, String str5, long j10, Configuration configuration, JSONObject jSONObject, com.xiaomi.onetrack.util.x xVar, boolean z4) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObjectA = com.xiaomi.onetrack.f.b.a("onetrack_bug_report", configuration, xVar, false);
        if (str5 != null) {
            jSONObjectA.put(b.C0284b.f20209m, str5);
        }
        jSONObject2.put(b, jSONObjectA);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("exception", str);
        jSONObject3.put("type", str3);
        jSONObject3.put(al.f19808o, str2);
        jSONObject3.put(al.f19809p, str4);
        jSONObject3.put(al.f19810q, j10);
        if (z4) {
            jSONObject3.put("custom", 1);
        }
        jSONObject2.put(f19820a, com.xiaomi.onetrack.util.t.a(jSONObject3, jSONObject));
        return jSONObject2.toString();
    }

    public static String a(Configuration configuration, JSONObject jSONObject, com.xiaomi.onetrack.util.x xVar) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(b, com.xiaomi.onetrack.f.b.a("onetrack_dau", configuration, xVar, false));
        JSONObject jSONObject3 = new JSONObject();
        Context contextB = com.xiaomi.onetrack.f.a.b();
        boolean zN = com.xiaomi.onetrack.util.ac.n();
        if (zN) {
            com.xiaomi.onetrack.util.ac.c(false);
        }
        jSONObject3.put(al.f19762A, zN);
        if (!(com.xiaomi.onetrack.util.s.b() ? com.xiaomi.onetrack.util.s.k() : configuration.isInternational())) {
            if (configuration.isIMEIEnable()) {
                jSONObject3.put(al.f19763B, DeviceUtil.c(contextB));
            }
            if (configuration.isIMSIEnable()) {
                jSONObject3.put(al.f19764C, DeviceUtil.d(contextB));
            }
        }
        jSONObject3.put(al.f19766E, ak.a(configuration));
        jSONObject2.put(f19820a, com.xiaomi.onetrack.util.t.a(jSONObject3, jSONObject));
        return jSONObject2.toString();
    }

    public static String a(JSONObject jSONObject, Configuration configuration, JSONObject jSONObject2, com.xiaomi.onetrack.util.x xVar) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(b, com.xiaomi.onetrack.f.b.a(al.f19798c, configuration, xVar, false));
        jSONObject3.put(f19820a, com.xiaomi.onetrack.util.t.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String a(String str, String str2, JSONObject jSONObject, Configuration configuration, JSONObject jSONObject2, com.xiaomi.onetrack.util.x xVar) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(b, com.xiaomi.onetrack.f.b.a(str2, configuration, str, xVar, false));
        jSONObject3.put(f19820a, com.xiaomi.onetrack.util.t.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String a(Configuration configuration, com.xiaomi.onetrack.util.x xVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(b, com.xiaomi.onetrack.f.b.a(al.f19804k, configuration, xVar, false));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("value", com.xiaomi.onetrack.c.j.b());
        jSONObject.put(f19820a, jSONObject2);
        return jSONObject.toString();
    }

    public static String a(ServiceQualityEvent serviceQualityEvent, Configuration configuration, com.xiaomi.onetrack.util.x xVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(b, com.xiaomi.onetrack.f.b.a(al.e, configuration, xVar, false));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(al.f19767F, serviceQualityEvent.getScheme());
        jSONObject2.put(al.f19768G, serviceQualityEvent.getHost());
        jSONObject2.put("port", serviceQualityEvent.getPort());
        jSONObject2.put(al.f19770I, serviceQualityEvent.getPath());
        jSONObject2.put(al.f19771J, serviceQualityEvent.getIps());
        jSONObject2.put(al.f19772K, serviceQualityEvent.getResponseCode());
        jSONObject2.put("status", serviceQualityEvent.getStatusCode());
        jSONObject2.put("exception", serviceQualityEvent.getExceptionTag());
        jSONObject2.put(al.f19774N, serviceQualityEvent.getResultType());
        jSONObject2.put(al.f19775O, serviceQualityEvent.getRetryCount());
        jSONObject2.put(al.f19776P, serviceQualityEvent.getRequestTimestamp());
        jSONObject2.put(al.f19777Q, serviceQualityEvent.getRequestNetType());
        jSONObject2.put(al.f19778R, serviceQualityEvent.getDnsLookupTime());
        jSONObject2.put(al.f19779S, serviceQualityEvent.getTcpConnectTime());
        jSONObject2.put(al.f19781U, serviceQualityEvent.getHandshakeTime());
        jSONObject2.put(al.f19782V, serviceQualityEvent.getReceiveFirstByteTime());
        jSONObject2.put(al.f19783W, serviceQualityEvent.getReceiveAllByteTime());
        jSONObject2.put(al.f19780T, serviceQualityEvent.getRequestDataSendTime());
        jSONObject2.put("duration", serviceQualityEvent.getDuration());
        jSONObject2.put(al.f19785Y, serviceQualityEvent.getNetSdkVersion());
        Map<String, Object> extraParams = serviceQualityEvent.getExtraParams();
        if (extraParams != null && extraParams.size() > 0) {
            for (Map.Entry<String, Object> entry : extraParams.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (com.xiaomi.onetrack.util.t.b(value)) {
                    jSONObject2.put(key, value);
                }
            }
        }
        jSONObject.put(f19820a, jSONObject2);
        return jSONObject.toString();
    }

    public static String a(long j10, String str, long j11, long j12, Configuration configuration, com.xiaomi.onetrack.util.x xVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(b, com.xiaomi.onetrack.f.b.a(al.f19805l, configuration, xVar, false));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(al.f19786Z, j10);
        jSONObject2.put(al.f19788aa, str);
        jSONObject2.put(al.f19789ab, j11);
        jSONObject2.put(al.f19790ac, j12);
        jSONObject.put(f19820a, jSONObject2);
        return jSONObject.toString();
    }

    public static String a(String str, JSONObject jSONObject, Configuration configuration, JSONObject jSONObject2, com.xiaomi.onetrack.util.x xVar, JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObjectA = com.xiaomi.onetrack.f.b.a(str, configuration, xVar, true);
        if (jSONArray != null && jSONArray.length() > 0) {
            jSONObjectA.put(b.C0284b.f20196F, jSONArray);
        }
        jSONObject3.put(b, jSONObjectA);
        jSONObject3.put(f19820a, com.xiaomi.onetrack.util.t.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String a(com.xiaomi.onetrack.h.c.a aVar, Configuration configuration, com.xiaomi.onetrack.util.x xVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(b, com.xiaomi.onetrack.f.b.a(al.f19799f, configuration, xVar, false));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(com.xiaomi.onetrack.h.d.a.f20295a, aVar.b());
        jSONObject2.put(com.xiaomi.onetrack.h.d.a.b, "sdk");
        JSONObject jSONObject3 = new JSONObject();
        HashMap<String, HashMap<String, Integer>> mapC = aVar.c();
        if (mapC != null) {
            jSONObject3 = a(mapC);
        }
        jSONObject2.put(com.xiaomi.onetrack.h.d.a.f20296c, jSONObject3.toString());
        JSONArray jSONArray = new JSONArray();
        HashMap<String, Integer> mapD = aVar.d();
        if (mapD != null && mapD.size() > 0) {
            for (Map.Entry<String, Integer> entry : mapD.entrySet()) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put(com.xiaomi.onetrack.h.d.a.f20309r, entry.getKey());
                jSONObject4.put(com.xiaomi.onetrack.h.d.a.f20310s, entry.getValue());
                jSONArray.put(jSONObject4);
            }
        }
        jSONObject2.put(com.xiaomi.onetrack.h.d.a.d, jSONArray);
        jSONObject.put(f19820a, jSONObject2);
        return jSONObject.toString();
    }

    private static JSONObject a(HashMap<String, HashMap<String, Integer>> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        HashMap<String, Integer> map2 = map.get(com.xiaomi.onetrack.h.d.a.e);
        if (map2 != null) {
            jSONObject.put(com.xiaomi.onetrack.h.d.a.e, map2.get(""));
        } else {
            jSONObject.put(com.xiaomi.onetrack.h.d.a.e, 0);
        }
        HashMap<String, Integer> map3 = map.get(com.xiaomi.onetrack.h.d.a.f20297f);
        JSONObject jSONObject2 = new JSONObject();
        if (map3 == null) {
            jSONObject2.put(com.xiaomi.onetrack.h.d.a.f20304m, 0);
            jSONObject2.put(com.xiaomi.onetrack.h.d.a.f20305n, 0);
            jSONObject2.put(com.xiaomi.onetrack.h.d.a.f20306o, 0);
            jSONObject2.put(com.xiaomi.onetrack.h.d.a.f20307p, 0);
        } else {
            jSONObject2.put(com.xiaomi.onetrack.h.d.a.f20304m, map3.get(com.xiaomi.onetrack.h.d.a.f20304m) == null ? 0 : map3.get(com.xiaomi.onetrack.h.d.a.f20304m).intValue());
            jSONObject2.put(com.xiaomi.onetrack.h.d.a.f20305n, map3.get(com.xiaomi.onetrack.h.d.a.f20305n) == null ? 0 : map3.get(com.xiaomi.onetrack.h.d.a.f20305n).intValue());
            jSONObject2.put(com.xiaomi.onetrack.h.d.a.f20306o, map3.get(com.xiaomi.onetrack.h.d.a.f20306o) == null ? 0 : map3.get(com.xiaomi.onetrack.h.d.a.f20306o).intValue());
            jSONObject2.put(com.xiaomi.onetrack.h.d.a.f20307p, map3.get(com.xiaomi.onetrack.h.d.a.f20307p) == null ? 0 : map3.get(com.xiaomi.onetrack.h.d.a.f20307p).intValue());
        }
        jSONObject.put(com.xiaomi.onetrack.h.d.a.f20297f, jSONObject2);
        HashMap<String, Integer> map4 = map.get(com.xiaomi.onetrack.h.d.a.f20298g);
        if (map4 != null) {
            jSONObject.put(com.xiaomi.onetrack.h.d.a.f20298g, map4.get(""));
        } else {
            jSONObject.put(com.xiaomi.onetrack.h.d.a.f20298g, 0);
        }
        HashMap<String, Integer> map5 = map.get(com.xiaomi.onetrack.h.d.a.f20299h);
        JSONObject jSONObject3 = new JSONObject();
        if (map5 == null) {
            jSONObject3.put(com.xiaomi.onetrack.h.d.a.f20304m, 0);
            jSONObject3.put(com.xiaomi.onetrack.h.d.a.f20305n, 0);
        } else {
            jSONObject3.put(com.xiaomi.onetrack.h.d.a.f20304m, map5.get(com.xiaomi.onetrack.h.d.a.f20304m) == null ? 0 : map5.get(com.xiaomi.onetrack.h.d.a.f20304m).intValue());
            jSONObject3.put(com.xiaomi.onetrack.h.d.a.f20305n, map5.get(com.xiaomi.onetrack.h.d.a.f20305n) == null ? 0 : map5.get(com.xiaomi.onetrack.h.d.a.f20305n).intValue());
        }
        jSONObject.put(com.xiaomi.onetrack.h.d.a.f20299h, jSONObject3);
        if (map.get(com.xiaomi.onetrack.h.d.a.f20300i) != null) {
            HashMap<String, Integer> map6 = map.get(com.xiaomi.onetrack.h.d.a.f20300i);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(com.xiaomi.onetrack.h.d.a.f20303l, map6.get(com.xiaomi.onetrack.h.d.a.f20303l) == null ? 0 : map6.get(com.xiaomi.onetrack.h.d.a.f20303l).intValue());
            jSONObject4.put(com.xiaomi.onetrack.h.d.a.f20304m, map6.get(com.xiaomi.onetrack.h.d.a.f20304m) == null ? 0 : map6.get(com.xiaomi.onetrack.h.d.a.f20304m).intValue());
            jSONObject4.put(com.xiaomi.onetrack.h.d.a.f20305n, map6.get(com.xiaomi.onetrack.h.d.a.f20305n) == null ? 0 : map6.get(com.xiaomi.onetrack.h.d.a.f20305n).intValue());
            jSONObject4.put(com.xiaomi.onetrack.h.d.a.f20306o, map6.get(com.xiaomi.onetrack.h.d.a.f20306o) == null ? 0 : map6.get(com.xiaomi.onetrack.h.d.a.f20306o).intValue());
            jSONObject4.put(com.xiaomi.onetrack.h.d.a.f20307p, map6.get(com.xiaomi.onetrack.h.d.a.f20307p) == null ? 0 : map6.get(com.xiaomi.onetrack.h.d.a.f20307p).intValue());
            jSONObject4.put(com.xiaomi.onetrack.h.d.a.f20308q, map6.get(com.xiaomi.onetrack.h.d.a.f20308q) != null ? map6.get(com.xiaomi.onetrack.h.d.a.f20308q).intValue() : 0);
            jSONObject.put(com.xiaomi.onetrack.h.d.a.f20300i, jSONObject4);
        }
        if (map.get(com.xiaomi.onetrack.h.d.a.f20301j) != null) {
            jSONObject.put(com.xiaomi.onetrack.h.d.a.f20301j, map.get(com.xiaomi.onetrack.h.d.a.f20301j).get(""));
        }
        if (map.get(com.xiaomi.onetrack.h.d.a.f20302k) != null) {
            jSONObject.put(com.xiaomi.onetrack.h.d.a.f20302k, map.get(com.xiaomi.onetrack.h.d.a.f20302k).get(""));
        }
        return jSONObject;
    }

    public static String a(String str, String str2, String str3, Configuration configuration, com.xiaomi.onetrack.util.x xVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(b, com.xiaomi.onetrack.f.b.a(al.f19800g, configuration, xVar, false));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(com.xiaomi.onetrack.h.d.a.f20311t, str);
        jSONObject2.put(com.xiaomi.onetrack.h.d.a.f20312u, "sdk");
        jSONObject2.put(com.xiaomi.onetrack.h.d.a.f20313v, str2);
        jSONObject2.put(com.xiaomi.onetrack.h.d.a.f20314w, str3);
        jSONObject.put(f19820a, jSONObject2);
        return jSONObject.toString();
    }

    public static com.xiaomi.onetrack.f.b a(com.xiaomi.onetrack.f.b bVar, String str, String str2) throws JSONException {
        com.xiaomi.onetrack.f.b bVar2 = new com.xiaomi.onetrack.f.b(bVar);
        bVar2.c(al.f19800g);
        JSONObject jSONObjectG = bVar2.g();
        jSONObjectG.getJSONObject(b).put(b.C0284b.f20200a, al.f19800g);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.xiaomi.onetrack.h.d.a.f20311t, bVar.e());
        jSONObject.put(com.xiaomi.onetrack.h.d.a.f20312u, "sdk");
        jSONObject.put(com.xiaomi.onetrack.h.d.a.f20313v, str);
        jSONObject.put(com.xiaomi.onetrack.h.d.a.f20314w, str2);
        jSONObjectG.put(f19820a, jSONObject);
        return bVar2;
    }
}
