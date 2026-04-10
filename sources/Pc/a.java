package Pc;

import com.android.camera.resource.BaseResourceItem;
import com.xiaomi.milive.data.EffectItem;
import d0.j;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends c4.f<EffectItem> {
    public int d;
    public int e;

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
        this.d = jSONObject.optInt("fashionSize");
        this.e = jSONObject.optInt("dvSize");
        jSONObject.optInt("kaleidoscopeSize");
    }

    @Override // c4.f
    public final BaseResourceItem g(JSONObject jSONObject, int i10) {
        EffectItem effectItem = new EffectItem();
        effectItem.parseSummaryData(jSONObject, i10);
        if (effectItem.isValid) {
            return effectItem;
        }
        if (effectItem.getType() == 1) {
            this.d--;
        }
        if (effectItem.getType() == 2) {
            this.e--;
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
