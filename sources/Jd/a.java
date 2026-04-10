package Jd;

import Jg.i;
import Kd.b;
import Kd.f;
import android.text.TextUtils;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUEmotionBundleData;
import com.faceunity.core.entity.FUGroupAnimationBundleData;
import com.faceunity.core.entity.FULogicNodeEnum;
import com.google.android.exoplayer2.offline.DownloadService;
import com.xiaomi.onetrack.api.al;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static void a(b.a aVar, FUGroupAnimationBundleData fUGroupAnimationBundleData) {
        Iterator it = aVar.f4369a.iterator();
        while (it.hasNext()) {
            fUGroupAnimationBundleData.getSubAnimations().add((FUAnimationBundleData) it.next());
        }
        Iterator it2 = aVar.b.iterator();
        while (it2.hasNext()) {
            fUGroupAnimationBundleData.getSubProps().add((FUBundleData) it2.next());
        }
    }

    public static Kd.c b(JSONObject jSONObject) {
        Kd.c cVar = new Kd.c();
        if (jSONObject.has("probability")) {
            cVar.f4370a = jSONObject.optInt("probability");
        } else {
            cVar.f4370a = 1;
        }
        if (jSONObject.has("repeatable")) {
            cVar.b = jSONObject.optBoolean("repeatable");
        } else {
            cVar.b = true;
        }
        if (jSONObject.has("randomGroupMark")) {
            cVar.f4371c = jSONObject.optInt("randomGroupMark") + "";
        }
        if (jSONObject.has("randomGroupIndex")) {
            cVar.d = Integer.valueOf(jSONObject.optInt("randomGroupIndex"));
        }
        if (jSONObject.has("randomGroupRepeatable")) {
            cVar.e = Boolean.valueOf(jSONObject.optInt("randomGroupRepeatable") == 1);
        }
        return cVar;
    }

    public static FUAnimationBundleData c(JSONObject jSONObject) {
        String strOptString = jSONObject.has("name") ? jSONObject.optString("name") : null;
        String strA = jSONObject.has(al.f19770I) ? i.A(jSONObject.optString(al.f19770I)) : null;
        return !TextUtils.isEmpty(strOptString) ? new FUAnimationBundleData(strA, strOptString) : new FUAnimationBundleData(strA);
    }

    public static f d(JSONObject jSONObject) {
        f fVar = new f();
        if (jSONObject.has("camera")) {
            fVar.f4375a = new FUAnimationBundleData(i.A(jSONObject.optString("camera")), "camera");
        }
        if (jSONObject.has("light")) {
            fVar.b = new FUAnimationBundleData(i.A(jSONObject.optString("light")), "light");
        }
        return fVar;
    }

    public static ArrayList e(String str, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            Kd.b bVar = new Kd.b();
            if (jSONObjectOptJSONObject.has("ID")) {
                bVar.f4367a = jSONObjectOptJSONObject.optString("ID");
            }
            if (jSONObjectOptJSONObject.has("name")) {
                bVar.b = jSONObjectOptJSONObject.optString("name");
            }
            if (jSONObjectOptJSONObject.has("description")) {
                jSONObjectOptJSONObject.optString("description");
            }
            Kd.c cVarB = b(jSONObjectOptJSONObject);
            String strA = jSONObjectOptJSONObject.has(al.f19770I) ? i.A(jSONObjectOptJSONObject.optString(al.f19770I)) : null;
            if (jSONObjectOptJSONObject.has("associate")) {
                bVar.f4368c = new FUGroupAnimationBundleData(strA, bVar.b, str, cVarB.b, null, cVarB.f4370a, cVarB.f4371c, cVarB.d, cVarB.e);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("associate");
                Objects.requireNonNull(jSONObjectOptJSONObject2);
                b.a aVar = new b.a();
                aVar.f4369a = new ArrayList();
                aVar.b = new ArrayList();
                if (jSONObjectOptJSONObject2.has("animations")) {
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("animations");
                    Objects.requireNonNull(jSONArrayOptJSONArray);
                    String nodeName = FULogicNodeEnum.ITEM_ANIMATION.getNodeName();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i11);
                        arrayList2.add(new FUAnimationBundleData(jSONObjectOptJSONObject3.has(al.f19770I) ? i.A(jSONObjectOptJSONObject3.optString(al.f19770I)) : null, jSONObjectOptJSONObject3.has("name") ? jSONObjectOptJSONObject3.optString("name") : null, nodeName));
                    }
                    aVar.f4369a = arrayList2;
                }
                if (jSONObjectOptJSONObject2.has("components")) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("components");
                    Objects.requireNonNull(jSONArrayOptJSONArray2);
                    ArrayList arrayList3 = new ArrayList();
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                        arrayList3.add(c(jSONArrayOptJSONArray2.optJSONObject(i12)));
                    }
                    aVar.b = arrayList3;
                }
                if (jSONObjectOptJSONObject2.has("camera")) {
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("camera");
                    Objects.requireNonNull(jSONObjectOptJSONObject4);
                    c(jSONObjectOptJSONObject4);
                }
                if (jSONObjectOptJSONObject2.has("light")) {
                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject("light");
                    Objects.requireNonNull(jSONObjectOptJSONObject5);
                    c(jSONObjectOptJSONObject5);
                }
                if (jSONObjectOptJSONObject2.has("background")) {
                    JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject2.optJSONObject("background");
                    Objects.requireNonNull(jSONObjectOptJSONObject6);
                    c(jSONObjectOptJSONObject6);
                }
                if (jSONObjectOptJSONObject2.has(DownloadService.KEY_FOREGROUND)) {
                    JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject2.optJSONObject(DownloadService.KEY_FOREGROUND);
                    Objects.requireNonNull(jSONObjectOptJSONObject7);
                    c(jSONObjectOptJSONObject7);
                }
                if (jSONObjectOptJSONObject2.has("emotion")) {
                    JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject2.optJSONObject("emotion");
                    Objects.requireNonNull(jSONObjectOptJSONObject8);
                    new FUEmotionBundleData(jSONObjectOptJSONObject8.has(al.f19770I) ? i.A(jSONObjectOptJSONObject8.optString(al.f19770I)) : null, jSONObjectOptJSONObject8.has("name") ? jSONObjectOptJSONObject8.optString("name") : null);
                }
                bVar.d = aVar;
                a(aVar, (FUGroupAnimationBundleData) bVar.f4368c);
            } else {
                bVar.f4368c = new FUAnimationBundleData(strA, bVar.b, str, cVarB.b, null, cVarB.f4370a, cVarB.f4371c, cVarB.d, cVarB.e);
            }
            arrayList.add(bVar);
        }
        return arrayList;
    }

    public static ArrayList f(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            Kd.d dVar = new Kd.d();
            if (jSONObjectOptJSONObject.has("ID")) {
                dVar.f4372a = jSONObjectOptJSONObject.optString("ID");
            }
            if (jSONObjectOptJSONObject.has("name")) {
                dVar.b = jSONObjectOptJSONObject.optString("name");
            }
            if (jSONObjectOptJSONObject.has("description")) {
                jSONObjectOptJSONObject.optString("description");
            }
            if (jSONObjectOptJSONObject.has(al.f19770I)) {
                new FUEmotionBundleData(i.A(jSONObjectOptJSONObject.optString(al.f19770I)), dVar.b);
            }
            arrayList.add(dVar);
        }
        return arrayList;
    }

    public static ArrayList g(JSONObject jSONObject, String str, HashMap map) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("animations");
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            Objects.requireNonNull(jSONArrayOptJSONArray);
            if (i10 >= jSONArrayOptJSONArray.length()) {
                return arrayList;
            }
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            Kd.b bVar = (Kd.b) map.get(jSONObjectOptJSONObject.optString("ID"));
            if (bVar != null) {
                Kd.c cVarB = b(jSONObjectOptJSONObject);
                b.a aVar = bVar.d;
                if (aVar != null) {
                    FUGroupAnimationBundleData fUGroupAnimationBundleData = new FUGroupAnimationBundleData(bVar.f4368c.getPath(), bVar.b, str, cVarB.b, null, cVarB.f4370a, cVarB.f4371c, cVarB.d, cVarB.e);
                    bVar.f4368c = fUGroupAnimationBundleData;
                    a(aVar, fUGroupAnimationBundleData);
                } else {
                    bVar.f4368c = new FUAnimationBundleData(bVar.f4368c.getPath(), bVar.b, str, cVarB.b, null, cVarB.f4370a, cVarB.f4371c, cVarB.d, cVarB.e);
                }
                arrayList.add(bVar);
            }
            i10++;
        }
    }
}
