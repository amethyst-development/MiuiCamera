package Jd;

import A.W;
import Eg.E0;
import Jg.i;
import Kd.e;
import android.text.TextUtils;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUColorRGBData;
import com.faceunity.core.entity.FUVisibleBundleData;
import com.xiaomi.onetrack.api.al;
import com.xiaomi.onetrack.api.be;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    public static void a(Avatar avatar, HashMap map) {
        for (Map.Entry entry : map.entrySet()) {
            Md.a aVar = (Md.a) entry.getValue();
            double d = aVar.b;
            double d10 = aVar.f5255c;
            double d11 = aVar.d;
            float f10 = aVar.e;
            FUColorRGBData fUColorRGBData = new FUColorRGBData(d, d10, d11, f10);
            if (((String) entry.getKey()).contains("makeup_")) {
                avatar.color.setComponentColorByName((String) entry.getKey(), fUColorRGBData);
            } else {
                avatar.color.setColorIntensity(((String) entry.getKey()) + "_intensity", f10);
            }
            avatar.color.setColor((String) entry.getKey(), fUColorRGBData);
        }
    }

    public static void b(Avatar avatar, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Md.b bVar = (Md.b) it.next();
            int[] iArr = bVar.e;
            boolean z4 = iArr == null || iArr.length == 0;
            String str = bVar.f5256a;
            if (z4) {
                avatar.addComponent(new FUBundleData(bVar.b, str));
            } else {
                avatar.addComponent(new FUVisibleBundleData(bVar.b, bVar.e, str));
            }
        }
    }

    public static String c(e eVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(be.b, eVar.b);
        ArrayList<Md.b> arrayList = (ArrayList) eVar.f4374c;
        JSONArray jSONArray = new JSONArray();
        for (Md.b bVar : arrayList) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", bVar.f5256a);
            jSONObject2.put(al.f19770I, bVar.b);
            int[] iArr = bVar.e;
            if (iArr != null && iArr.length != 0) {
                JSONArray jSONArray2 = new JSONArray();
                for (int i10 : bVar.e) {
                    jSONArray2.put(i10);
                }
                jSONObject2.put("body_invisible_list", jSONArray2);
            }
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("components", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        for (Map.Entry entry : ((HashMap) eVar.d).entrySet()) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("r", ((Md.a) entry.getValue()).b);
            jSONObject4.put("g", ((Md.a) entry.getValue()).f5255c);
            jSONObject4.put("b", ((Md.a) entry.getValue()).d);
            jSONObject3.put((String) entry.getKey(), jSONObject4);
        }
        jSONObject.put("colors", jSONObject3);
        return jSONObject.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(JSONObject jSONObject, boolean z4, e eVar) {
        if (jSONObject.has(be.b)) {
            eVar.b = jSONObject.optInt(be.b);
        }
        if (jSONObject.has("components")) {
            String str = eVar.f4373a;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("components");
            Objects.requireNonNull(jSONArrayOptJSONArray);
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject.has("customize") && "ww".equals(jSONObjectOptJSONObject.optString("customize"))) {
                    boolean z7 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    if (!C3593b.i1()) {
                    }
                } else {
                    Md.b bVar = new Md.b(jSONObjectOptJSONObject.has("name") ? jSONObjectOptJSONObject.optString("name") : "");
                    if (jSONObjectOptJSONObject.has(al.f19770I)) {
                        String strOptString = jSONObjectOptJSONObject.optString(al.f19770I);
                        if (z4) {
                            bVar.b = i.u(strOptString);
                        } else {
                            bVar.b = strOptString;
                        }
                        if (!new File(bVar.b).exists() && !TextUtils.isEmpty(str)) {
                            String strSubstring = strOptString.substring(strOptString.lastIndexOf("/") + 1);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Id.a.f3747a);
                            sb2.append(str);
                            bVar.b = W.h(sb2, File.separator, strSubstring);
                        }
                    }
                    if (jSONObjectOptJSONObject.has("body_invisible_list")) {
                        bVar.e = E0.h("body_invisible_list", jSONObjectOptJSONObject);
                    }
                    if (!arrayList.contains(bVar)) {
                        arrayList.add(bVar);
                    }
                }
            }
            eVar.f4374c = arrayList;
        }
        if (jSONObject.has("colors")) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("colors");
            Objects.requireNonNull(jSONObjectOptJSONObject2);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next);
                Objects.requireNonNull(jSONObjectOptJSONObject3);
                map.put(next, new Md.a(next, jSONObjectOptJSONObject3.has("r") ? jSONObjectOptJSONObject3.optInt("r") : 0, jSONObjectOptJSONObject3.has("g") ? jSONObjectOptJSONObject3.optInt("g") : 0, jSONObjectOptJSONObject3.has("b") ? jSONObjectOptJSONObject3.optInt("b") : 0, jSONObjectOptJSONObject3.has("intensity") ? (float) jSONObjectOptJSONObject3.optDouble("intensity") : 1.0f));
            }
            eVar.d = map;
        }
    }
}
