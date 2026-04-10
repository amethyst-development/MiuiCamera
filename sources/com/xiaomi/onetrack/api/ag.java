package com.xiaomi.onetrack.api;

import A.Q;
import android.text.TextUtils;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class ag implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f19743a;
    final /* synthetic */ Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ List f19744c;
    final /* synthetic */ c d;

    public ag(c cVar, String str, Map map, List list) {
        this.d = cVar;
        this.f19743a = str;
        this.b = map;
        this.f19744c = list;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.d.i()) {
                return;
            }
            com.xiaomi.onetrack.h.d.b.a(this.d.e.getAppId(), this.f19743a, com.xiaomi.onetrack.h.d.a.e, "", 1);
            if (TextUtils.isEmpty(this.d.e.getAdEventAppId())) {
                com.xiaomi.onetrack.util.r.a("BaseOneTrackImp", "adEventAppId is null,Please configure,event name:" + this.f19743a);
                com.xiaomi.onetrack.h.d.b.a(this.d.e.getAppId(), this.f19743a, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20306o, 1);
                ao aoVarJ = this.d.j();
                c cVar = this.d;
                c.a(aoVarJ, cVar.e, cVar.f19911g, this.f19743a, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20306o);
                return;
            }
            if (this.d.e(this.f19743a)) {
                com.xiaomi.onetrack.h.d.b.a(this.d.e.getAppId(), this.f19743a, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20304m, 1);
                ao aoVarJ2 = this.d.j();
                c cVar2 = this.d;
                c.a(aoVarJ2, cVar2.e, cVar2.f19911g, this.f19743a, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20304m);
                return;
            }
            JSONObject jSONObjectA = com.xiaomi.onetrack.util.t.a((Map<String, Object>) this.b, true);
            Map map = this.b;
            if (map != null && jSONObjectA != null && map.size() != jSONObjectA.length()) {
                com.xiaomi.onetrack.h.d.b.a(this.d.e.getAppId(), this.f19743a, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20305n, 1);
                ao aoVarJ3 = this.d.j();
                c cVar3 = this.d;
                c.a(aoVarJ3, cVar3.e, cVar3.f19911g, this.f19743a, com.xiaomi.onetrack.h.d.a.f20297f, com.xiaomi.onetrack.h.d.a.f20305n);
            }
            JSONArray jSONArrayA = com.xiaomi.onetrack.util.t.a(this.f19744c);
            JSONObject jSONObjectG = this.d.g(this.f19743a);
            String str = this.f19743a;
            c cVar4 = this.d;
            this.d.j().a(this.f19743a, am.a(str, jSONObjectA, cVar4.e, jSONObjectG, cVar4.f19911g, jSONArrayA));
        } catch (Exception e) {
            Q.h(e, new StringBuilder("track map error: "), "BaseOneTrackImp");
            if (e instanceof JSONException) {
                com.xiaomi.onetrack.h.d.b.a(this.d.e.getAppId(), this.f19743a, com.xiaomi.onetrack.h.d.a.f20298g, "", 1);
                ao aoVarJ4 = this.d.j();
                c cVar5 = this.d;
                c.a(aoVarJ4, cVar5.e, cVar5.f19911g, this.f19743a, com.xiaomi.onetrack.h.d.a.f20298g, "");
            }
        }
    }
}
