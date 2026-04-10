package com.xiaomi.onetrack.api;

import A.Q;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f19914a;
    final /* synthetic */ c b;

    public e(c cVar, String str) {
        this.b = cVar;
        this.f19914a = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.b.i()) {
                return;
            }
            JSONArray jSONArray = new JSONArray(this.f19914a);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has(am.b) && jSONObjectOptJSONObject.has(am.f19820a)) {
                    an anVar = new an(jSONObjectOptJSONObject.optJSONObject(am.b));
                    if (!this.b.f(anVar.a())) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(am.f19820a);
                        JSONObject jSONObjectG = this.b.g(anVar.a());
                        c cVar = this.b;
                        this.b.j().a(anVar.a(), am.a(anVar, jSONObjectOptJSONObject2, cVar.e, jSONObjectG, cVar.f19911g));
                    }
                } else {
                    com.xiaomi.onetrack.util.r.a("BaseOneTrackImp", "h5 json is empty or has no \"H\" or \"B\" ");
                }
            }
        } catch (Exception e) {
            Q.h(e, new StringBuilder("trackEventFromH5 error: "), "BaseOneTrackImp");
        }
    }
}
