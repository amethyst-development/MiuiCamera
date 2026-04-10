package com.xiaomi.onetrack.api;

import A.Q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f19934a;

    public n(c cVar) {
        this.f19934a = cVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f19934a.i() || com.xiaomi.onetrack.util.ae.b(com.xiaomi.onetrack.util.ac.o())) {
                return;
            }
            com.xiaomi.onetrack.h.d.b.a(this.f19934a.e.getAppId(), "onetrack_dau", com.xiaomi.onetrack.h.d.a.e, "", 1);
            com.xiaomi.onetrack.util.ac.g(System.currentTimeMillis());
            JSONObject jSONObjectG = this.f19934a.g("onetrack_dau");
            c cVar = this.f19934a;
            this.f19934a.j().a("onetrack_dau", am.a(cVar.e, jSONObjectG, cVar.f19911g));
        } catch (Exception e) {
            Q.h(e, new StringBuilder("trackDau error  e:"), "BaseOneTrackImp");
            if (e instanceof JSONException) {
                com.xiaomi.onetrack.h.d.b.a(this.f19934a.e.getAppId(), "onetrack_dau", com.xiaomi.onetrack.h.d.a.f20298g, "", 1);
                ao aoVarJ = this.f19934a.j();
                c cVar2 = this.f19934a;
                c.a(aoVarJ, cVar2.e, cVar2.f19911g, "onetrack_dau", com.xiaomi.onetrack.h.d.a.f20298g, "");
            }
        }
    }
}
