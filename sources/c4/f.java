package c4;

import com.android.camera.resource.BaseResourceItem;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f<T extends BaseResourceItem> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11663a;
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient boolean f11664c;

    public final void a(JSONObject jSONObject) {
        JSONArray jSONArrayD = d(jSONObject);
        if (jSONArrayD == null || jSONArrayD.length() == 0) {
            return;
        }
        for (int i10 = 0; i10 <= jSONArrayD.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayD.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                ArrayList arrayList = this.b;
                BaseResourceItem baseResourceItemG = g(jSONObjectOptJSONObject, arrayList.size());
                if (baseResourceItemG != null) {
                    arrayList.add(baseResourceItemG);
                }
            }
        }
    }

    public final T b(int i10) {
        return (T) this.b.get(i10);
    }

    public final T c(String str) {
        for (T t10 : this.b) {
            if (t10.f15870id.equals(str)) {
                return t10;
            }
        }
        return null;
    }

    public abstract JSONArray d(JSONObject jSONObject);

    public abstract String e(String str);

    public abstract void f(JSONObject jSONObject);

    public abstract T g(JSONObject jSONObject, int i10);

    public abstract void h(String str, String str2);
}
