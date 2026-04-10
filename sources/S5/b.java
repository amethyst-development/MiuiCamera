package S5;

import A.C0636v0;
import A.N;
import A.Q;
import A.S;
import com.android.camera.log.Log;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8390a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<a> f8391c;
    public List<a> d;
    public List<a> e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8392a;
        public int b;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("BeautyItem{keyName = '");
            sb2.append(this.f8392a);
            sb2.append("', defaultValue = ");
            return N.h(sb2, this.b, '}');
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x0062 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
    public static List b(String str, JSONObject jSONObject) {
        ?? EmptyList;
        try {
            jSONObject.getJSONObject(str);
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                EmptyList = new LinkedList();
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("Options");
                if (jSONArrayOptJSONArray == null) {
                    Log.e("HalBeautyJsonData", "current scene unsupport beauty item!", new Object[0]);
                    EmptyList = Collections.emptyList();
                } else {
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i10);
                        int iOptInt = jSONObject3.optInt(PackageRelationship.ID_ATTRIBUTE_NAME, 1);
                        int iOptInt2 = jSONObject3.optInt("Val", 0);
                        a aVar = new a();
                        aVar.f8392a = iOptInt;
                        aVar.b = iOptInt2;
                        EmptyList.add(aVar);
                    }
                }
            } catch (Exception e) {
                Log.e("HalBeautyJsonData", S.h(e, new StringBuilder("parse beauty options exception:")), new Object[0]);
                EmptyList = Collections.emptyList();
            }
            StringBuilder sbI = N.i("sceneKey:", str, ",data:");
            sbI.append((EmptyList == 0 || EmptyList.isEmpty()) ? "beautyData is null" : EmptyList.toString());
            Log.d("HalBeautyJsonData", sbI.toString(), new Object[0]);
            return EmptyList;
        } catch (Exception unused) {
            Log.e("HalBeautyJsonData", Q.e("sceneKey:", str, " don't exist!"), new Object[0]);
            return Collections.emptyList();
        }
    }

    public static int d(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                if ("BeautyOn".equals(itKeys.next())) {
                    int iOptInt = jSONObject2.optInt("BeautyOn", 0);
                    Log.d("HalBeautyJsonData", "sceneKey:" + str + ", beautyDefaultOn: " + iOptInt, new Object[0]);
                    return iOptInt;
                }
            }
            Log.d("HalBeautyJsonData", "sceneKey:" + str + ", beautyDefaultOn: -1", new Object[0]);
            return -1;
        } catch (Exception e) {
            Log.e("HalBeautyJsonData", S.h(e, new StringBuilder("parse beauty default on exception:")), new Object[0]);
            return 0;
        }
    }

    public static int e(String str, JSONObject jSONObject) {
        try {
            int iOptInt = jSONObject.getJSONObject(str).optInt("BeautyMode", 2);
            Log.d("HalBeautyJsonData", "sceneKey:" + str + " beautyMode: " + iOptInt, new Object[0]);
            return iOptInt;
        } catch (Exception e) {
            Log.e("HalBeautyJsonData", S.h(e, new StringBuilder("parse beauty mode exception:")), new Object[0]);
            return 2;
        }
    }

    public final String[] a(boolean z4) {
        List<a> list = z4 ? this.d : this.f8391c;
        if (list == null || list.isEmpty()) {
            return new String[0];
        }
        int size = list.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = C0636v0.a(list.get(i10).f8392a);
        }
        return strArr;
    }

    public final boolean c() {
        List<a> list = this.f8391c;
        return list != null && !list.isEmpty() && list.size() == 1 && list.get(0).f8392a == 1;
    }
}
