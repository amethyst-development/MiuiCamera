package com.xiaomi.onetrack.api;

import A.Q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Object f19922a;
    final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c f19923c;

    public h(c cVar, Object obj, String str) {
        this.f19923c = cVar;
        this.f19922a = obj;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f19923c.i()) {
                return;
            }
            com.xiaomi.onetrack.h.d.b.a(this.f19923c.e.getAppId(), al.f19798c, com.xiaomi.onetrack.h.d.a.e, "", 1);
            if (com.xiaomi.onetrack.util.t.b(this.f19922a)) {
                JSONObject jSONObjectG = this.f19923c.g(al.f19798c);
                JSONObject jSONObjectPut = new JSONObject().put(this.b, this.f19922a);
                c cVar = this.f19923c;
                this.f19923c.j().a(al.f19798c, am.a(jSONObjectPut, cVar.e, jSONObjectG, cVar.f19911g));
                return;
            }
            com.xiaomi.onetrack.h.d.b.a(this.f19923c.e.getAppId(), al.f19798c, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20305n, 1);
            ao aoVarJ = this.f19923c.j();
            c cVar2 = this.f19923c;
            c.a(aoVarJ, cVar2.e, cVar2.f19911g, al.f19798c, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20305n);
            com.xiaomi.onetrack.util.t.a("BaseOneTrackImp", this.b);
        } catch (Exception e) {
            Q.h(e, new StringBuilder("setUserProfile single error:"), "BaseOneTrackImp");
            if (e instanceof JSONException) {
                com.xiaomi.onetrack.h.d.b.a(this.f19923c.e.getAppId(), al.f19798c, com.xiaomi.onetrack.h.d.a.f20298g, "", 1);
                ao aoVarJ2 = this.f19923c.j();
                c cVar3 = this.f19923c;
                c.a(aoVarJ2, cVar3.e, cVar3.f19911g, al.f19798c, com.xiaomi.onetrack.h.d.a.f20298g, "");
            }
        }
    }
}
