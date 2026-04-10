package com.xiaomi.onetrack.api;

import A.Q;
import com.xiaomi.onetrack.OneTrack;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f19924a;
    final /* synthetic */ OneTrack.UserIdType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ boolean f19925c;
    final /* synthetic */ Map d;
    final /* synthetic */ c e;

    public i(c cVar, String str, OneTrack.UserIdType userIdType, boolean z4, Map map) {
        this.e = cVar;
        this.f19924a = str;
        this.b = userIdType;
        this.f19925c = z4;
        this.d = map;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.e.i()) {
                return;
            }
            com.xiaomi.onetrack.h.d.b.a(this.e.e.getAppId(), "ot_login", com.xiaomi.onetrack.h.d.a.e, "", 1);
            com.xiaomi.onetrack.util.ac.f(this.f19924a);
            com.xiaomi.onetrack.util.ac.g(this.b.getUserIdType());
            if (this.f19925c) {
                return;
            }
            JSONObject jSONObjectA = com.xiaomi.onetrack.util.t.a((Map<String, Object>) this.d, false);
            Map map = this.d;
            if (map != null && jSONObjectA != null && map.size() != jSONObjectA.length()) {
                com.xiaomi.onetrack.h.d.b.a(this.e.e.getAppId(), "ot_login", com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20305n, 1);
                ao aoVarJ = this.e.j();
                c cVar = this.e;
                c.a(aoVarJ, cVar.e, cVar.f19911g, "ot_login", com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20305n);
            }
            if (!com.xiaomi.onetrack.f.b.a(this.e.f19911g.b())) {
                jSONObjectA.put("uid", this.f19924a);
                jSONObjectA.put("uid_type", this.b.getUserIdType());
            }
            JSONObject jSONObjectG = this.e.g("ot_login");
            c cVar2 = this.e;
            this.e.j().a("ot_login", am.c(jSONObjectA, cVar2.e, jSONObjectG, cVar2.f19911g));
        } catch (Exception e) {
            Q.h(e, new StringBuilder("login error:"), "BaseOneTrackImp");
            if (e instanceof JSONException) {
                com.xiaomi.onetrack.h.d.b.a(this.e.e.getAppId(), "ot_login", com.xiaomi.onetrack.h.d.a.f20298g, "", 1);
                ao aoVarJ2 = this.e.j();
                c cVar3 = this.e;
                c.a(aoVarJ2, cVar3.e, cVar3.f19911g, "ot_login", com.xiaomi.onetrack.h.d.a.f20298g, "");
            }
        }
    }
}
