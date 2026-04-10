package com.xiaomi.onetrack.b;

import A.Q;
import android.text.TextUtils;
import com.xiaomi.onetrack.util.r;
import com.xiaomi.onetrack.util.s;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f20017a = "ConfigProvider";
    private static volatile boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f20018c = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean a() {
        try {
            String[] strArrB = com.xiaomi.onetrack.d.f.a().b();
            return (!TextUtils.isEmpty(strArrB[0]) && !TextUtils.isEmpty(strArrB[1])) && !s.a(f20017a);
        } catch (Exception e) {
            r.a(f20017a, "ConfigProvider.available", e);
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return h.a().b(str, a.f19962h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean c(String str) {
        try {
            return h.a().b(str, a.f19958a);
        } catch (Exception e) {
            Q.h(e, new StringBuilder("isDisableTrackForApp error: "), f20017a);
            return false;
        }
    }

    public static synchronized boolean b() {
        return b;
    }

    public static void b(boolean z4) {
        f20018c = z4;
    }

    public static int a(int i10) {
        int iIntValue;
        if (r.b) {
            r.a(f20017a, "debug upload mode, send events immediately");
            return 0;
        }
        try {
            iIntValue = e.c().get(Integer.valueOf(i10 + 1)).intValue();
        } catch (Exception unused) {
            iIntValue = 60000;
        }
        r.a(f20017a, "getUploadInterval " + iIntValue);
        return iIntValue;
    }

    public static boolean c() {
        return f20018c;
    }

    public static String a(JSONObject jSONObject, String str, String str2, String str3) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str2)) {
                    return jSONObject.optString(str2);
                }
            } catch (Exception e) {
                r.c(f20017a, "getEventString error: " + e.getMessage());
                return str3;
            }
        }
        a("getEventString", str, str2);
        return str3;
    }

    public static JSONArray a(JSONObject jSONObject, String str, String str2, JSONArray jSONArray) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str2)) {
                    return jSONObject.optJSONArray(str2);
                }
            } catch (Exception e) {
                r.c(f20017a, "getEventJSONArray error: " + e.getMessage());
                return jSONArray;
            }
        }
        a("getEventJSONArray", str, str2);
        return jSONArray;
    }

    public static boolean a(JSONObject jSONObject, String str, String str2, boolean z4) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str2)) {
                    return jSONObject.optBoolean(str2);
                }
            } catch (Exception e) {
                r.c(f20017a, "getEventBoolean error: " + e.getMessage());
                return z4;
            }
        }
        a("getEventBoolean", str, str2);
        return z4;
    }

    public static boolean a(String str) {
        return h.a().e(str) == 2;
    }

    public static synchronized void a(boolean z4) {
        b = z4;
    }

    private static void a(String str, String str2, String str3) {
        r.a(f20017a, str + " config not available, use default value eventName:" + str2 + " key:" + str3);
    }
}
