package com.xiaomi.onetrack.c;

import android.text.TextUtils;
import com.xiaomi.onetrack.api.am;
import com.xiaomi.onetrack.f.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.poi.ss.formula.ptg.Ref3DPtg;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20124a = "%s/v1/projects/%s/topics/%s:publish";
    private static String b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f20125c = {104, 116, 116, 112, 115, Ref3DPtg.sid, 47, 47, 112, 117, 98, 115, 117, 98, 46, 103, 111, 111, 103, 108, 101, 97, 112, 105, 115, 46, 99, 111, 109};
    private static final String d = "PSUploadDispense";

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f20126a;
        public boolean b;

        public a(boolean z4, boolean z7) {
            this.f20126a = z4;
            this.b = z7;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(q qVar, com.xiaomi.onetrack.i.a aVar) {
        try {
            for (Map.Entry<String, List<m>> entry : d(qVar.f20122a).entrySet()) {
                String key = entry.getKey();
                List<m> value = entry.getValue();
                if (value != null && value.size() != 0) {
                    for (Map.Entry<String, List<m>> entry2 : e(value).entrySet()) {
                        String key2 = entry2.getKey();
                        List<m> value2 = entry2.getValue();
                        if (value2 != null && value2.size() != 0 && a(key, key2, value2, aVar)) {
                            a(value2);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static String b(List<m> list) {
        if (list == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (m mVar : list) {
                JSONObject jSONObject2 = new JSONObject();
                Map<String, String> mapF = mVar.f();
                if (mapF != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    for (Map.Entry<String, String> entry : mapF.entrySet()) {
                        if (!TextUtils.isEmpty(entry.getKey())) {
                            jSONObject3.put(entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject2.put("attributes", jSONObject3);
                }
                jSONObject2.put("data", mVar.e());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("messages", jSONArray);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    private static List<m> c(List<m> list) throws Throwable {
        if (list == null || list.size() == 0) {
            com.xiaomi.onetrack.util.r.a(d, "messages is empty, return null");
            return null;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        String str = com.xiaomi.onetrack.d.f.a().b()[1];
        String str2 = com.xiaomi.onetrack.d.f.a().b()[0];
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            for (m mVar : list) {
                Map<String, String> mapF = mVar.f();
                if (mapF != null) {
                    if (map.get(mapF) == null) {
                        map.put(mapF, new JSONArray());
                    }
                    ((JSONArray) map.get(mapF)).put(mVar.e());
                }
            }
            for (Map.Entry entry : map.entrySet()) {
                Map map2 = (Map) entry.getKey();
                map2.put(com.xiaomi.onetrack.util.a.f20363g, com.xiaomi.onetrack.util.a.f20365i);
                map2.put(com.xiaomi.onetrack.util.a.f20364h, str);
                JSONArray jSONArray = (JSONArray) entry.getValue();
                com.xiaomi.onetrack.util.r.a(d, "zip before : " + jSONArray.toString().length());
                byte[] bArrA = ah.a(jSONArray.toString());
                com.xiaomi.onetrack.util.r.a(d, "zip after : " + bArrA.length);
                arrayList.add(new m(-1L, null, null, com.xiaomi.onetrack.d.c.a(ah.a(bArrA, str2)), map2, -1L));
            }
        } catch (Exception e) {
            com.xiaomi.onetrack.util.r.a(d, "sortByAttribute error: " + e.getMessage());
        }
        return arrayList;
    }

    private static Map<String, List<m>> d(List<m> list) {
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            m mVar = list.get(i10);
            String strC = mVar.c();
            if (map.get(strC) == null) {
                map.put(strC, new ArrayList());
            }
            ((List) map.get(strC)).add(mVar);
        }
        return map;
    }

    private static Map<String, List<m>> e(List<m> list) {
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            m mVar = list.get(i10);
            String strD = mVar.d();
            if (map.get(strD) == null) {
                map.put(strD, new ArrayList());
            }
            ((List) map.get(strD)).add(mVar);
        }
        return map;
    }

    private static void a(List<m> list) {
        try {
            HashMap map = new HashMap();
            Iterator<m> it = list.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectOptJSONObject = new JSONObject(it.next().e()).optJSONObject(am.b);
                if (jSONObjectOptJSONObject != null && !com.xiaomi.onetrack.util.t.b(jSONObjectOptJSONObject.optString(b.C0284b.f20200a)) && com.xiaomi.onetrack.util.ae.b(jSONObjectOptJSONObject.optLong(b.C0284b.f20212p, 0L))) {
                    String strOptString = jSONObjectOptJSONObject.optString(b.C0284b.f20208l);
                    map.put(strOptString, Integer.valueOf((map.get(strOptString) == null ? 0 : ((Integer) map.get(strOptString)).intValue()) + 1));
                }
            }
            if (map.size() == 0) {
                return;
            }
            for (String str : map.keySet()) {
                com.xiaomi.onetrack.h.d.b.a(str, "", com.xiaomi.onetrack.h.d.a.f20301j, "", ((Integer) map.get(str)).intValue());
            }
        } catch (Exception e) {
            com.xiaomi.onetrack.util.r.b(d, "recordUploadSuccessStatsToDb exception ", e);
        }
    }

    private static boolean a(String str, String str2, List<m> list, com.xiaomi.onetrack.i.a aVar) throws Throwable {
        if (list == null || list.size() <= 0) {
            return false;
        }
        List<m> listC = c(list);
        if (aVar.f20326h) {
            com.xiaomi.onetrack.util.r.a(d, "token is inValid,need get new");
            aVar = com.xiaomi.onetrack.b.o.a().b();
        }
        a aVarA = a(aVar, str, str2, listC);
        com.xiaomi.onetrack.util.r.a(d, "uploadGzipEncryptData success:" + aVarA.f20126a);
        if (aVarA.f20126a) {
            com.xiaomi.onetrack.util.r.a(d, "uploadGzipEncryptData deleted:" + n.a().a(list));
            return true;
        }
        if (!aVarA.b) {
            return false;
        }
        com.xiaomi.onetrack.util.r.a(d, "uploadGzipEncryptData deleted:" + n.a().b(list));
        return false;
    }

    private static a a(com.xiaomi.onetrack.i.a aVar, String str, String str2, List<m> list) throws Throwable {
        if (aVar != null) {
            try {
            } catch (Exception e) {
                com.xiaomi.onetrack.util.r.b(d, "Exception while uploading ", e);
            }
            if (!TextUtils.isEmpty(aVar.d) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && list != null && list.size() != 0) {
                com.xiaomi.onetrack.g.d dVarA = com.xiaomi.onetrack.g.b.a(a() + "/v1/projects/" + str + "/topics/" + str2 + ":publish", b(list), aVar.d);
                if (dVarA != null) {
                    int i10 = dVarA.d;
                    if (i10 == 401) {
                        aVar.f20326h = true;
                        com.xiaomi.onetrack.i.b.a().e();
                        return a(com.xiaomi.onetrack.b.o.a().c(), str, str2, list);
                    }
                    if (i10 == 404) {
                        if ("NOT_FOUND".equals(dVarA.f20260g) && !TextUtils.isEmpty(dVarA.f20259f) && (dVarA.f20259f.contains(str) || dVarA.f20259f.contains(str2))) {
                            return new a(false, true);
                        }
                    } else if (i10 == 200) {
                        com.xiaomi.onetrack.i.b.a().f();
                        return new a(true, false);
                    }
                }
                return new a(false, false);
            }
        }
        com.xiaomi.onetrack.util.r.a(d, "token or data is null,return false");
        return new a(false, false);
    }

    private static String a() {
        if (TextUtils.isEmpty(b)) {
            b = com.xiaomi.onetrack.util.z.a().a(f20125c);
        }
        return b;
    }
}
