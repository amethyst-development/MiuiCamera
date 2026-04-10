package com.xiaomi.onetrack.api;

import A.Q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f19936a;
    final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c f19937c;

    public p(c cVar, String str, boolean z4) {
        this.f19937c = cVar;
        this.f19936a = str;
        this.b = z4;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f19937c.i()) {
                return;
            }
            if (!this.f19937c.e.isAutoTrackActivityAction()) {
                com.xiaomi.onetrack.util.r.a("BaseOneTrackImp", "config.autoTrackActivityAction is false, ignore onetrack_pa resume event");
                return;
            }
            com.xiaomi.onetrack.h.d.b.a(this.f19937c.e.getAppId(), al.f19802i, com.xiaomi.onetrack.h.d.a.e, "", 1);
            JSONObject jSONObjectG = this.f19937c.g(al.f19802i);
            String str = this.f19936a;
            c cVar = this.f19937c;
            this.f19937c.j().a(al.f19802i, am.a(str, al.f19802i, cVar.e, jSONObjectG, this.b, cVar.f19911g));
            if (com.xiaomi.onetrack.util.r.f20519a) {
                com.xiaomi.onetrack.util.r.a("BaseOneTrackImp", "trackPageStartAuto");
            }
        } catch (Exception e) {
            Q.h(e, new StringBuilder("auto trackPageStartAuto error: "), "BaseOneTrackImp");
            if (e instanceof JSONException) {
                com.xiaomi.onetrack.h.d.b.a(this.f19937c.e.getAppId(), al.f19802i, com.xiaomi.onetrack.h.d.a.f20298g, "", 1);
                ao aoVarJ = this.f19937c.j();
                c cVar2 = this.f19937c;
                c.a(aoVarJ, cVar2.e, cVar2.f19911g, al.f19802i, com.xiaomi.onetrack.h.d.a.f20298g, "");
            }
        }
    }
}
