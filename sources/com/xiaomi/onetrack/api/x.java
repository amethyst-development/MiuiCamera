package com.xiaomi.onetrack.api;

import A.Q;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f19946a;

    public x(c cVar) {
        this.f19946a = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f19946a.i()) {
                return;
            }
            com.xiaomi.onetrack.h.d.b.a(this.f19946a.e.getAppId(), al.f19804k, com.xiaomi.onetrack.h.d.a.e, "", 1);
            c cVar = this.f19946a;
            this.f19946a.j().a(al.f19804k, am.a(cVar.e, cVar.f19911g));
        } catch (Exception e) {
            Q.h(e, new StringBuilder("cta event error: "), "BaseOneTrackImp");
            if (e instanceof JSONException) {
                com.xiaomi.onetrack.h.d.b.a(this.f19946a.e.getAppId(), al.f19804k, com.xiaomi.onetrack.h.d.a.f20298g, "", 1);
                ao aoVarJ = this.f19946a.j();
                c cVar2 = this.f19946a;
                c.a(aoVarJ, cVar2.e, cVar2.f19911g, al.f19804k, com.xiaomi.onetrack.h.d.a.f20298g, "");
            }
        }
    }
}
