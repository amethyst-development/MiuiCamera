package id;

import c4.f;
import com.android.camera.resource.BaseResourceItem;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends f<BaseResourceItem> implements c4.d {
    public String d;

    @Override // c4.f
    public final JSONArray d(JSONObject jSONObject) {
        return null;
    }

    @Override // c4.f
    public final String e(String str) {
        return "";
    }

    @Override // c4.f
    public final void f(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        jSONObjectOptJSONObject.optString("resourceVersion");
        this.d = jSONObjectOptJSONObject.toString();
    }

    @Override // c4.f
    public final BaseResourceItem g(JSONObject jSONObject, int i10) {
        return null;
    }

    @Override // c4.f
    public final void h(String str, String str2) {
    }
}
