package com.xiaomi.onetrack.api;

import A.Q;
import android.text.TextUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map f19941a;
    final /* synthetic */ c b;

    public s(c cVar, Map map) {
        this.b = cVar;
        this.f19941a = map;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            JSONObject jSONObjectA = com.xiaomi.onetrack.util.t.a((Map<String, Object>) this.f19941a, true);
            String strA = com.xiaomi.onetrack.util.m.a(com.xiaomi.onetrack.util.t.a(this.b.e));
            com.xiaomi.onetrack.util.m.a(com.xiaomi.onetrack.util.t.a(this.b.e), com.xiaomi.onetrack.util.t.a(jSONObjectA, !TextUtils.isEmpty(strA) ? new JSONObject(strA) : null).toString());
        } catch (Exception e) {
            Q.h(e, new StringBuilder(" "), "BaseOneTrackImp");
        }
    }
}
