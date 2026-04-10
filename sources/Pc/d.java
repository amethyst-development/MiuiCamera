package Pc;

import com.android.camera.resource.BaseResourceItem;
import com.xiaomi.milive.data.MusicItem;
import d0.j;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends c4.f<MusicItem> {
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
    }

    @Override // c4.f
    public final BaseResourceItem g(JSONObject jSONObject, int i10) {
        MusicItem musicItem = new MusicItem();
        musicItem.parseSummaryData(jSONObject, i10);
        if (musicItem.getIsValid()) {
            return musicItem;
        }
        return null;
    }

    @Override // c4.f
    public final void h(String str, String str2) {
        this.f11664c = false;
        j jVarG = Z.a.g();
        jVarG.f();
        jVarG.q(str, str2);
        jVarG.b();
    }
}
