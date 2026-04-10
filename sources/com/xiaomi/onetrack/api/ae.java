package com.xiaomi.onetrack.api;

import A.Q;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class ae implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f19739a;
    final /* synthetic */ Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f19740c;
    final /* synthetic */ c d;

    public ae(c cVar, String str, Map map, String str2) {
        this.d = cVar;
        this.f19739a = str;
        this.b = map;
        this.f19740c = str2;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.d.i()) {
                return;
            }
            com.xiaomi.onetrack.h.d.b.a(this.d.e.getAppId(), this.f19739a, com.xiaomi.onetrack.h.d.a.e, "", 1);
            if (this.d.e(this.f19739a)) {
                com.xiaomi.onetrack.h.d.b.a(this.d.e.getAppId(), this.f19739a, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20304m, 1);
                ao aoVarJ = this.d.j();
                c cVar = this.d;
                c.a(aoVarJ, cVar.e, cVar.f19911g, this.f19739a, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20304m);
                return;
            }
            JSONObject jSONObjectA = com.xiaomi.onetrack.util.t.a((Map<String, Object>) this.b, true);
            Map map = this.b;
            if (map != null && jSONObjectA != null && map.size() != jSONObjectA.length()) {
                com.xiaomi.onetrack.h.d.b.a(this.d.e.getAppId(), this.f19739a, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20305n, 1);
                ao aoVarJ2 = this.d.j();
                c cVar2 = this.d;
                c.a(aoVarJ2, cVar2.e, cVar2.f19911g, this.f19739a, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20305n);
            }
            JSONObject jSONObjectG = this.d.g(this.f19739a);
            String str = this.f19740c;
            String str2 = this.f19739a;
            c cVar3 = this.d;
            this.d.j().a(this.f19739a, am.a(str, str2, jSONObjectA, cVar3.e, jSONObjectG, cVar3.f19911g));
        } catch (Exception e) {
            Q.h(e, new StringBuilder("track json error:"), "BaseOneTrackImp");
            if (e instanceof JSONException) {
                com.xiaomi.onetrack.h.d.b.a(this.d.e.getAppId(), this.f19739a, com.xiaomi.onetrack.h.d.a.f20298g, "", 1);
                ao aoVarJ3 = this.d.j();
                c cVar4 = this.d;
                c.a(aoVarJ3, cVar4.e, cVar4.f19911g, this.f19739a, com.xiaomi.onetrack.h.d.a.f20298g, "");
            }
        }
    }
}
