package Tc;

import com.android.camera.resource.BaseResourceItem;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends c4.f<AvatarItem> {
    public String d = "mimojilist";
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f8602f;

    @Override // c4.f
    public final JSONArray d(JSONObject jSONObject) {
        return jSONObject.optJSONArray("data");
    }

    @Override // c4.f
    public final String e(String str) {
        return this.f11663a;
    }

    @Override // c4.f
    public final void f(JSONObject jSONObject) {
        this.f11663a = jSONObject.optString("version");
        this.e = jSONObject.optString("material_version");
        this.f8602f = jSONObject.optString("material_size");
    }

    @Override // c4.f
    public final BaseResourceItem g(JSONObject jSONObject, int i10) {
        AvatarItem avatarItem = new AvatarItem();
        avatarItem.parseSummaryData(jSONObject, i10);
        return avatarItem;
    }

    @Override // c4.f
    public final void h(String str, String str2) {
        this.f11664c = false;
        this.d = str;
        e0.q qVarF = Z.a.f();
        qVarF.f();
        qVarF.q(str, str2);
        qVarF.b();
    }
}
