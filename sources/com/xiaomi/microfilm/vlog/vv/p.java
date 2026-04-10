package com.xiaomi.microfilm.vlog.vv;

import com.android.camera.resource.BaseResourceItem;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends c4.f<VVItem> {
    public String d;

    @Override // c4.f
    public final JSONArray d(JSONObject jSONObject) {
        return jSONObject.optJSONArray("data");
    }

    @Override // c4.f
    public final String e(String str) {
        return Z.a.g().l(str, "");
    }

    @Override // c4.f
    public final void f(JSONObject jSONObject) {
        this.f11663a = jSONObject.optString("version");
        this.d = Locale.getDefault().getCountry();
    }

    @Override // c4.f
    public final BaseResourceItem g(JSONObject jSONObject, int i10) {
        VVItem vVItem = new VVItem();
        vVItem.parseSummaryData(jSONObject, i10);
        if (vVItem.f18962o) {
            return vVItem;
        }
        return null;
    }

    @Override // c4.f
    public final void h(String str, String str2) {
        this.f11664c = false;
        d0.j jVarG = Z.a.g();
        jVarG.f();
        jVarG.q(str, str2);
        jVarG.b();
    }

    public final boolean i() {
        for (VVItem vVItem : this.b) {
            if (vVItem.isCloudItem() && vVItem.getCurrentState() != 5) {
                return false;
            }
        }
        return true;
    }
}
