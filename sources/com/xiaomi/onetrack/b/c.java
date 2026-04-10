package com.xiaomi.onetrack.b;

import A.C0589l2;
import android.os.Message;
import android.text.TextUtils;
import com.xiaomi.onetrack.c.ah;
import com.xiaomi.onetrack.util.r;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ JSONObject f19983a;
    final /* synthetic */ a b;

    public c(a aVar, JSONObject jSONObject) {
        this.b = aVar;
        this.f19983a = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        r.a("AppConfigUpdater", "checkAppConfigVersion start");
        JSONArray jSONArrayOptJSONArray = this.f19983a.optJSONArray(ah.f20051a);
        if (jSONArrayOptJSONArray != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                String strOptString = jSONObjectOptJSONObject == null ? "" : jSONObjectOptJSONObject.optString("appId");
                r.a("AppConfigUpdater", "appId: " + strOptString);
                if (!TextUtils.isEmpty(strOptString)) {
                    int iOptInt = jSONObjectOptJSONObject == null ? 0 : jSONObjectOptJSONObject.optInt("version");
                    int iD = h.a().d(strOptString);
                    boolean zH = a.h(strOptString);
                    boolean z4 = a.f19955G.containsKey(strOptString) && ((Boolean) a.f19955G.get(strOptString)).booleanValue();
                    StringBuilder sbB = C0589l2.b(iD, iOptInt, "local version: ", ", server version: ", ", canUpdate: ");
                    sbB.append(zH);
                    sbB.append(", isScheduling: ");
                    sbB.append(z4);
                    r.a("AppConfigUpdater", sbB.toString());
                    if (iOptInt > 0 && iOptInt > iD && zH && !z4) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 0;
                        messageObtain.obj = strOptString;
                        long jRandom = (long) (Math.random() * 1800000.0d);
                        r.a("AppConfigUpdater", "the message will be handled after " + jRandom + " ms");
                        a.f19953E.sendMessageDelayed(messageObtain, jRandom);
                        a.f19955G.put(strOptString, Boolean.TRUE);
                    }
                }
            }
        }
    }
}
