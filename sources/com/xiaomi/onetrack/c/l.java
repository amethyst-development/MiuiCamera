package com.xiaomi.onetrack.c;

import A.S;
import com.xiaomi.onetrack.api.ao;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ao f20094a;

    public l(ao aoVar) {
        this.f20094a = aoVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            List<JSONObject> listC = j.c();
            if (listC != null && listC.size() > 0) {
                com.xiaomi.onetrack.util.r.a("NetworkAccessManager", "cache file has " + listC.size() + " events, start to upload");
                for (JSONObject jSONObject : listC) {
                    this.f20094a.a(jSONObject.optString(j.b), jSONObject.optString("data"));
                }
            }
            j.c(true);
        } catch (Exception e) {
            S.m(e, new StringBuilder("cta event error: "), "NetworkAccessManager");
        }
        boolean unused = j.f20092k = false;
    }
}
