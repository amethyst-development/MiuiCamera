package com.xiaomi.onetrack.api;

import A.Q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f19938a;
    final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c f19939c;

    public q(c cVar, String str, long j10) {
        this.f19939c = cVar;
        this.f19938a = str;
        this.b = j10;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f19939c.i()) {
                return;
            }
            if (!this.f19939c.e.isAutoTrackActivityAction()) {
                com.xiaomi.onetrack.util.r.a("BaseOneTrackImp", "config.autoTrackActivityAction is false, ignore onetrack_pa pause event");
                return;
            }
            com.xiaomi.onetrack.h.d.b.a(this.f19939c.e.getAppId(), al.f19802i, com.xiaomi.onetrack.h.d.a.e, "", 1);
            JSONObject jSONObjectG = this.f19939c.g(al.f19802i);
            String str = this.f19938a;
            long j10 = this.b;
            c cVar = this.f19939c;
            com.xiaomi.onetrack.util.ac.h(am.a(str, al.f19802i, j10, cVar.e, jSONObjectG, cVar.f19911g));
        } catch (Exception e) {
            Q.h(e, new StringBuilder("savePageEndData error:"), "BaseOneTrackImp");
            if (e instanceof JSONException) {
                com.xiaomi.onetrack.h.d.b.a(this.f19939c.e.getAppId(), al.f19802i, com.xiaomi.onetrack.h.d.a.f20298g, "", 1);
                ao aoVarJ = this.f19939c.j();
                c cVar2 = this.f19939c;
                c.a(aoVarJ, cVar2.e, cVar2.f19911g, al.f19802i, com.xiaomi.onetrack.h.d.a.f20298g, "");
            }
        }
    }
}
