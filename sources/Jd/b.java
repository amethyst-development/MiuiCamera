package Jd;

import Eg.E0;
import Jg.i;
import Kd.f;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUVisibleBundleData;
import com.xiaomi.onetrack.api.al;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public static void a(ArrayList arrayList, HashMap map, HashMap map2) {
        HashMap map3 = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Md.b bVar = (Md.b) it.next();
            ArrayList arrayList2 = new ArrayList();
            int[] iArr = bVar.e;
            boolean z4 = iArr == null || iArr.length == 0;
            String str = bVar.f5256a;
            if (z4) {
                FUBundleData fUBundleData = new FUBundleData(bVar.b, str);
                arrayList2.add(fUBundleData);
                map3.put(str, fUBundleData);
            } else {
                FUVisibleBundleData fUVisibleBundleData = new FUVisibleBundleData(bVar.b, bVar.e, str);
                arrayList2.add(fUVisibleBundleData);
                map3.put(str, fUVisibleBundleData);
            }
            map.put(str, arrayList2);
        }
        for (Map.Entry entry : map2.entrySet()) {
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList3.add((FUBundleData) map3.get((String) it2.next()));
            }
            map.put(str2, arrayList3);
        }
    }

    public static ArrayList b(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        ArrayList arrayList = new ArrayList();
        while (itKeys.hasNext()) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(itKeys.next());
            Objects.requireNonNull(jSONObjectOptJSONObject);
            Md.b bVar = new Md.b(jSONObjectOptJSONObject.has("name") ? jSONObjectOptJSONObject.optString("name") : "");
            if (jSONObjectOptJSONObject.has(al.f19770I)) {
                bVar.b = i.u(jSONObjectOptJSONObject.optString(al.f19770I));
            }
            if (jSONObjectOptJSONObject.has("body_invisible_list")) {
                bVar.e = E0.h("body_invisible_list", jSONObjectOptJSONObject);
            }
            arrayList.add(bVar);
        }
        return arrayList;
    }

    public static f c(String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        f fVar = new f();
        if (jSONObjectOptJSONObject.has("camera")) {
            fVar.f4375a = new FUAnimationBundleData(i.A(jSONObjectOptJSONObject.optString("camera")), "camera");
        }
        if (jSONObjectOptJSONObject.has("light")) {
            fVar.b = new FUAnimationBundleData(i.A(jSONObjectOptJSONObject.optString("light")), "light");
        }
        return fVar;
    }
}
