package com.xiaomi.onetrack.api;

import A.Q;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f19943a;
    final /* synthetic */ c b;

    public u(c cVar, String str) {
        this.b = cVar;
        this.f19943a = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            String strA = com.xiaomi.onetrack.util.m.a(com.xiaomi.onetrack.util.t.a(this.b.e));
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strA);
            jSONObject.remove(this.f19943a);
            com.xiaomi.onetrack.util.m.a(com.xiaomi.onetrack.util.t.a(this.b.e), jSONObject.toString());
        } catch (Exception e) {
            Q.h(e, new StringBuilder("removeCommonProperty error:"), "BaseOneTrackImp");
        }
    }
}
