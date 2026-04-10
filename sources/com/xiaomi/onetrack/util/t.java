package com.xiaomi.onetrack.util;

import A.Q;
import android.text.TextUtils;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.api.al;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f20551a = "onetrack_";
    public static final String b = "ot_";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f20552c = "ParamUtil";

    public interface a {
        boolean a(Object obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static JSONObject a(Map<String, Object> map, boolean z4) {
        return a(map, new u(z4));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b(Object obj) {
        return (obj instanceof Boolean) || (obj instanceof String) || d(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d(Object obj) {
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (Double.isInfinite(number.doubleValue()) || Double.isNaN(number.doubleValue())) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static JSONObject a(Map<String, Object> map) {
        return a(map, new v());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return al.f19799f.equals(lowerCase) || al.f19800g.equals(lowerCase);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("-?\\d+(\\.\\d+)?");
    }

    private static JSONObject a(Map<String, Object> map, a aVar) {
        JSONObject jSONObject = new JSONObject();
        if (map == null) {
            return jSONObject;
        }
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!aVar.a(value)) {
                    if (r.f20519a) {
                        a(f20552c, entry.getKey());
                    }
                } else if (b(value)) {
                    jSONObject.put(key, value);
                } else if (value instanceof List) {
                    jSONObject.put(key, a((List) value));
                }
            }
        } catch (Exception e) {
            Q.h(e, new StringBuilder("checkParam error:"), f20552c);
        }
        return jSONObject;
    }

    private static boolean d(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        char[] charArray = str.toCharArray();
        for (int i10 = 0; i10 < charArray.length; i10++) {
            char c6 = charArray[i10];
            if (i10 == 0 && Character.isDigit(c6)) {
                return false;
            }
            if (c6 != '_' && !Character.isDigit(c6) && ((c6 < 'a' || c6 > 'z') && (c6 < 'A' || c6 > 'Z'))) {
                return false;
            }
        }
        return true;
    }

    public static JSONArray a(List list) throws JSONException {
        if (list == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (b(obj)) {
                jSONArray.put(obj);
            } else if (obj instanceof Map) {
                JSONObject jSONObject = new JSONObject();
                boolean z4 = false;
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if ((key instanceof String) && b(value)) {
                        jSONObject.put((String) key, value);
                        z4 = true;
                    }
                }
                if (z4) {
                    jSONArray.put(jSONObject);
                }
            }
        }
        return jSONArray;
    }

    public static void a(String str, String str2) {
        r.b(str, "key is " + str2 + ", the param value is invalid，please change the parameter type to string ,numeric, boolean！");
    }

    public static JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return new JSONObject();
        }
        if (jSONObject == null && jSONObject2 != null) {
            return jSONObject2;
        }
        if (jSONObject != null && jSONObject2 == null) {
            return jSONObject;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.opt(next));
            }
            return jSONObject2;
        } catch (Exception e) {
            Q.h(e, new StringBuilder("merge error："), f20552c);
            return jSONObject;
        }
    }

    public static boolean a(Object obj) {
        return b(obj) || (obj instanceof List);
    }

    public static boolean a(String str) {
        if (!d(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return (lowerCase.startsWith(f20551a) || lowerCase.startsWith(b)) ? false : true;
    }

    public static String a(Configuration configuration) {
        StringBuilder sb2 = new StringBuilder();
        String appId = configuration.getAppId();
        String pluginId = configuration.getPluginId();
        if (!TextUtils.isEmpty(appId)) {
            sb2.append(appId);
        }
        if (!TextUtils.isEmpty(pluginId)) {
            sb2.append(pluginId);
        }
        return com.xiaomi.onetrack.d.d.h(sb2.toString());
    }
}
