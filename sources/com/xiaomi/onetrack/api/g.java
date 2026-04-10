package com.xiaomi.onetrack.api;

import A.Q;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map f19921a;
    final /* synthetic */ c b;

    public g(c cVar, Map map) {
        this.b = cVar;
        this.f19921a = map;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.b.i()) {
                return;
            }
            com.xiaomi.onetrack.h.d.b.a(this.b.e.getAppId(), al.f19798c, com.xiaomi.onetrack.h.d.a.e, "", 1);
            JSONObject jSONObjectG = this.b.g(al.f19798c);
            JSONObject jSONObjectA = com.xiaomi.onetrack.util.t.a((Map<String, Object>) this.f19921a, false);
            c cVar = this.b;
            this.b.j().a(al.f19798c, am.a(jSONObjectA, cVar.e, jSONObjectG, cVar.f19911g));
        } catch (Exception e) {
            Q.h(e, new StringBuilder("setUserProfile map error:"), "BaseOneTrackImp");
            if (e instanceof JSONException) {
                com.xiaomi.onetrack.h.d.b.a(this.b.e.getAppId(), al.f19798c, com.xiaomi.onetrack.h.d.a.f20298g, "", 1);
                ao aoVarJ = this.b.j();
                c cVar2 = this.b;
                c.a(aoVarJ, cVar2.e, cVar2.f19911g, al.f19798c, com.xiaomi.onetrack.h.d.a.f20298g, "");
            }
        }
    }
}
