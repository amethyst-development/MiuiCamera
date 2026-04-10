package com.xiaomi.onetrack.api;

import A.Q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f19927a;
    final /* synthetic */ Number b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c f19928c;

    public k(c cVar, String str, Number number) {
        this.f19928c = cVar;
        this.f19927a = str;
        this.b = number;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f19928c.i()) {
                return;
            }
            com.xiaomi.onetrack.h.d.b.a(this.f19928c.e.getAppId(), al.d, com.xiaomi.onetrack.h.d.a.e, "", 1);
            JSONObject jSONObjectG = this.f19928c.g(al.d);
            JSONObject jSONObjectPut = new JSONObject().put(this.f19927a, this.b);
            c cVar = this.f19928c;
            this.f19928c.j().a(al.d, am.b(jSONObjectPut, cVar.e, jSONObjectG, cVar.f19911g));
        } catch (Exception e) {
            Q.h(e, new StringBuilder("userProfileIncrement single error:"), "BaseOneTrackImp");
            if (e instanceof JSONException) {
                com.xiaomi.onetrack.h.d.b.a(this.f19928c.e.getAppId(), al.d, com.xiaomi.onetrack.h.d.a.f20298g, "", 1);
                ao aoVarJ = this.f19928c.j();
                c cVar2 = this.f19928c;
                c.a(aoVarJ, cVar2.e, cVar2.f19911g, al.d, com.xiaomi.onetrack.h.d.a.f20298g, "");
            }
        }
    }
}
