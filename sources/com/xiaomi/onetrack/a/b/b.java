package com.xiaomi.onetrack.a.b;

import A.Q;
import android.text.TextUtils;
import com.xiaomi.onetrack.api.am;
import com.xiaomi.onetrack.b.h;
import com.xiaomi.onetrack.f.b;
import com.xiaomi.onetrack.util.r;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class b extends com.xiaomi.onetrack.f.b {
    private static final String d = "OTAdEvent";
    private List<a> e = null;

    public b(String str, String str2, String str3, String str4) {
        try {
            a(str);
            c(str3);
            b(str2);
            b(System.currentTimeMillis());
            JSONObject jSONObject = new JSONObject(str4);
            JSONObject jSONObject2 = jSONObject.getJSONObject(am.b);
            b(jSONObject);
            a(h.a().a(str, str3, com.xiaomi.onetrack.b.a.d, 0));
            a(jSONObject2);
            c(jSONObject2);
        } catch (Exception e) {
            Q.h(e, new StringBuilder("CustomEvent error:"), d);
        }
    }

    private void c(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has(b.C0284b.f20196F)) {
            jSONObject.remove(b.C0284b.f20196F);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public List<a> a() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(b.C0284b.f20196F);
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                String strOptString = jSONArrayOptJSONArray.optString(i10);
                if (!TextUtils.isEmpty(strOptString)) {
                    if (strOptString.contains("api.ad.xiaomi.com") && !strOptString.contains("_sn_")) {
                        strOptString = strOptString.contains("?") ? strOptString + "&_sn_=" + UUID.randomUUID().toString() : strOptString + "?_sn_=" + UUID.randomUUID().toString();
                    }
                    a aVar = new a();
                    aVar.c(c());
                    aVar.a(e());
                    aVar.a(h());
                    aVar.d(d());
                    aVar.b(strOptString);
                    arrayList.add(aVar);
                }
            }
            this.e = arrayList;
        } catch (Throwable th2) {
            r.a(d, "parseAdMonitor Throwable:" + th2.getMessage());
        }
    }
}
