package com.xiaomi.onetrack.api;

import A.Q;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class af implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f19741a;
    final /* synthetic */ Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c f19742c;

    public af(c cVar, String str, Map map) {
        this.f19742c = cVar;
        this.f19741a = str;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f19742c.i()) {
                return;
            }
            com.xiaomi.onetrack.h.d.b.a(this.f19742c.e.getAppId(), this.f19741a, com.xiaomi.onetrack.h.d.a.e, "", 1);
            if (this.f19742c.e(this.f19741a)) {
                com.xiaomi.onetrack.h.d.b.a(this.f19742c.e.getAppId(), this.f19741a, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20304m, 1);
                ao aoVarJ = this.f19742c.j();
                c cVar = this.f19742c;
                c.a(aoVarJ, cVar.e, cVar.f19911g, this.f19741a, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20304m);
                return;
            }
            JSONObject jSONObjectA = com.xiaomi.onetrack.util.t.a((Map<String, Object>) this.b, true);
            Map map = this.b;
            if (map != null && jSONObjectA != null && map.size() != jSONObjectA.length()) {
                com.xiaomi.onetrack.h.d.b.a(this.f19742c.e.getAppId(), this.f19741a, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20305n, 1);
                ao aoVarJ2 = this.f19742c.j();
                c cVar2 = this.f19742c;
                c.a(aoVarJ2, cVar2.e, cVar2.f19911g, this.f19741a, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20305n);
            }
            JSONObject jSONObjectG = this.f19742c.g(this.f19741a);
            String str = this.f19741a;
            c cVar3 = this.f19742c;
            this.f19742c.j().a(this.f19741a, am.a(str, jSONObjectA, cVar3.e, jSONObjectG, cVar3.f19911g));
        } catch (Exception e) {
            Q.h(e, new StringBuilder("track map error: "), "BaseOneTrackImp");
            if (e instanceof JSONException) {
                com.xiaomi.onetrack.h.d.b.a(this.f19742c.e.getAppId(), this.f19741a, com.xiaomi.onetrack.h.d.a.f20298g, "", 1);
                ao aoVarJ3 = this.f19742c.j();
                c cVar4 = this.f19742c;
                c.a(aoVarJ3, cVar4.e, cVar4.f19911g, this.f19741a, com.xiaomi.onetrack.h.d.a.f20298g, "");
            }
        }
    }
}
