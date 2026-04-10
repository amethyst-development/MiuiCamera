package com.xiaomi.onetrack.api;

import A.Q;
import com.xiaomi.onetrack.ServiceQualityEvent;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ServiceQualityEvent f19945a;
    final /* synthetic */ c b;

    public w(c cVar, ServiceQualityEvent serviceQualityEvent) {
        this.b = cVar;
        this.f19945a = serviceQualityEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.b.i()) {
                return;
            }
            com.xiaomi.onetrack.h.d.b.a(this.b.e.getAppId(), al.e, com.xiaomi.onetrack.h.d.a.e, "", 1);
            ServiceQualityEvent serviceQualityEvent = this.f19945a;
            c cVar = this.b;
            this.b.j().a(al.e, am.a(serviceQualityEvent, cVar.e, cVar.f19911g));
        } catch (Exception e) {
            Q.h(e, new StringBuilder("trackNetAvailableEvent error: "), "BaseOneTrackImp");
            if (e instanceof JSONException) {
                com.xiaomi.onetrack.h.d.b.a(this.b.e.getAppId(), al.e, com.xiaomi.onetrack.h.d.a.f20298g, "", 1);
                ao aoVarJ = this.b.j();
                c cVar2 = this.b;
                c.a(aoVarJ, cVar2.e, cVar2.f19911g, al.e, com.xiaomi.onetrack.h.d.a.f20298g, "");
            }
        }
    }
}
