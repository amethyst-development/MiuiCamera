package com.xiaomi.onetrack.api;

import A.Q;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f19929a;
    final /* synthetic */ Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c f19930c;

    public l(c cVar, boolean z4, Map map) {
        this.f19930c = cVar;
        this.f19929a = z4;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f19930c.i()) {
                return;
            }
            com.xiaomi.onetrack.h.d.b.a(this.f19930c.e.getAppId(), "ot_logout", com.xiaomi.onetrack.h.d.a.e, "", 1);
            if (!this.f19929a) {
                JSONObject jSONObjectA = com.xiaomi.onetrack.util.t.a((Map<String, Object>) this.b, false);
                Map map = this.b;
                if (map != null && jSONObjectA != null && map.size() != jSONObjectA.length()) {
                    com.xiaomi.onetrack.h.d.b.a(this.f19930c.e.getAppId(), "ot_logout", com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20305n, 1);
                    ao aoVarJ = this.f19930c.j();
                    c cVar = this.f19930c;
                    c.a(aoVarJ, cVar.e, cVar.f19911g, "ot_logout", com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20305n);
                }
                if (!com.xiaomi.onetrack.f.b.a(this.f19930c.f19911g.b())) {
                    String strP = com.xiaomi.onetrack.util.ac.p();
                    String strR = com.xiaomi.onetrack.util.ac.r();
                    jSONObjectA.put("uid", strP);
                    jSONObjectA.put("uid_type", strR);
                }
                JSONObject jSONObjectG = this.f19930c.g("ot_logout");
                c cVar2 = this.f19930c;
                this.f19930c.j().a("ot_logout", am.d(jSONObjectA, cVar2.e, jSONObjectG, cVar2.f19911g));
            }
            com.xiaomi.onetrack.util.ac.q();
            com.xiaomi.onetrack.util.ac.s();
        } catch (Exception e) {
            Q.h(e, new StringBuilder("logout error:"), "BaseOneTrackImp");
            if (e instanceof JSONException) {
                com.xiaomi.onetrack.h.d.b.a(this.f19930c.e.getAppId(), "ot_logout", com.xiaomi.onetrack.h.d.a.f20298g, "", 1);
                ao aoVarJ2 = this.f19930c.j();
                c cVar3 = this.f19930c;
                c.a(aoVarJ2, cVar3.e, cVar3.f19911g, "ot_logout", com.xiaomi.onetrack.h.d.a.f20298g, "");
            }
        }
    }
}
