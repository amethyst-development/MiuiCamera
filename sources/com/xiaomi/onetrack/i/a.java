package com.xiaomi.onetrack.i;

import A.W;
import android.text.TextUtils;
import com.xiaomi.onetrack.util.r;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f20319i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f20320j = -10;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f20321k = "TokenBean";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20322a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f20323c;
    public String d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f20324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f20325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f20326h = false;

    public static a a(String str) {
        a aVar;
        JSONObject jSONObject;
        String strOptString;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            aVar = new a();
            jSONObject = new JSONObject(str);
            aVar.f20322a = jSONObject.optInt(com.xiaomi.onetrack.g.a.d);
            strOptString = jSONObject.optString("msg");
            aVar.b = strOptString;
        } catch (Exception e) {
            r.b(f20321k, "parseResponseData  e:" + e);
        }
        if (aVar.f20322a != 0) {
            if (!TextUtils.isEmpty(strOptString)) {
                r.b(f20321k, "token exception response :" + aVar.b);
            }
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            String strOptString2 = jSONObjectOptJSONObject.optString("accessToken");
            if (!TextUtils.isEmpty(strOptString2)) {
                aVar.d = com.xiaomi.onetrack.d.a.c(strOptString2, com.xiaomi.onetrack.d.a.f20159a);
                aVar.e = jSONObjectOptJSONObject.optInt("expires");
                long jOptLong = jSONObjectOptJSONObject.optLong("local_time", 0L);
                if (jOptLong == 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    aVar.f20324f = jCurrentTimeMillis;
                    jSONObjectOptJSONObject.put("local_time", jCurrentTimeMillis);
                } else {
                    aVar.f20324f = jOptLong;
                }
            }
            if (TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(aVar.d)) {
                r.b(f20321k, "parseResponseData response token is null");
                return null;
            }
        }
        aVar.f20325g = jSONObject.toString();
        return aVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("TokenBean{code=");
        sb2.append(this.f20322a);
        sb2.append(", msg='");
        sb2.append(this.b);
        sb2.append("', data='");
        sb2.append(this.f20323c);
        sb2.append("', access_token='");
        sb2.append(this.d);
        sb2.append("', expires=");
        sb2.append(this.e);
        sb2.append(", local_time=");
        sb2.append(this.f20324f);
        sb2.append(", response='");
        return W.h(sb2, this.f20325g, "'}");
    }
}
