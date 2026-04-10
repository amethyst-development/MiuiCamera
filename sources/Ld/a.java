package Ld;

import Eg.E0;
import Jg.i;
import Md.b;
import com.xiaomi.onetrack.api.be;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static b a(String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        b bVar = new b(str);
        if (jSONObject.has(be.b)) {
            jSONObject.optInt(be.b);
        }
        if (jSONObject.has("enable")) {
            jSONObject.optInt("enable");
        }
        if (jSONObject.has("bundle")) {
            bVar.b = i.u(jSONObject.optString("bundle"));
        }
        if (jSONObject.has("gender_match")) {
            bVar.f5257c = jSONObject.optInt("gender_match");
        }
        if (jSONObject.has("icon")) {
            i.u(jSONObject.optString("icon"));
        }
        if (jSONObject.has("label")) {
            bVar.d = E0.h("label", jSONObject);
        }
        if (jSONObject.has("body_invisible_list")) {
            bVar.e = E0.h("body_invisible_list", jSONObject);
        }
        if (jSONObject.has("filter")) {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("filter");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i10));
                }
            }
            bVar.f5260h = arrayList;
        }
        if (jSONObject.has("group") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("group")) != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            HashMap map = new HashMap();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                Objects.requireNonNull(jSONObjectOptJSONObject2);
                map.put(next, a(next, jSONObjectOptJSONObject2));
            }
            bVar.f5259g = map;
        }
        return bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList b(String str, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject.has("customize") && "ww".equals(jSONObjectOptJSONObject.optString("customize"))) {
                    boolean z4 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    if (!C3593b.i1()) {
                    }
                } else {
                    arrayList.add(a(str, jSONObjectOptJSONObject));
                }
            }
        }
        return arrayList;
    }
}
