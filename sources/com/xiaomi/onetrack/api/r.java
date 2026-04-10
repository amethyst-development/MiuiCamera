package com.xiaomi.onetrack.api;

import A.Q;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f19940a;
    final /* synthetic */ c b;

    public r(c cVar, boolean z4) {
        this.b = cVar;
        this.f19940a = z4;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.b.i()) {
                return;
            }
            if (!this.b.e.isAutoTrackActivityAction()) {
                com.xiaomi.onetrack.util.r.a("BaseOneTrackImp", "config.autoTrackActivityAction is false, ignore onetrack_pa pause event");
                return;
            }
            String strU = com.xiaomi.onetrack.util.ac.u();
            if (TextUtils.isEmpty(strU)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strU);
            this.b.j().a(al.f19802i, jSONObject.put(am.f19820a, jSONObject.optJSONObject(am.f19820a).put(al.f19817x, this.f19940a)).toString());
            if (com.xiaomi.onetrack.util.r.f20519a) {
                com.xiaomi.onetrack.util.r.a("BaseOneTrackImp", "trackPageEndAuto");
            }
            com.xiaomi.onetrack.util.ac.h("");
        } catch (Exception e) {
            Q.h(e, new StringBuilder("trackPageEndAuto error:"), "BaseOneTrackImp");
        }
    }
}
