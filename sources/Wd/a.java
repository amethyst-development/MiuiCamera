package Wd;

import Eg.E0;
import com.xiaomi.onetrack.api.be;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static void a(String str, Vd.a aVar) throws JSONException {
        float[] fArr;
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has(be.b)) {
            aVar.f9043a = jSONObject.optInt(be.b);
        }
        if (jSONObject.has("face_label")) {
            aVar.b = jSONObject.optInt("face_label");
        }
        if (jSONObject.has("eye_label")) {
            aVar.f9044c = jSONObject.optInt("eye_label");
        }
        if (jSONObject.has("mouth_label")) {
            aVar.d = jSONObject.optInt("mouth_label");
        }
        if (jSONObject.has("nose_label")) {
            aVar.e = jSONObject.optInt("nose_label");
        }
        if (jSONObject.has("brow_label")) {
            aVar.f9045f = jSONObject.optInt("brow_label");
        }
        if (jSONObject.has("hair_label")) {
            aVar.f9046g = jSONObject.optInt("hair_label");
        }
        if (jSONObject.has("glasses_label")) {
            aVar.f9047h = jSONObject.optInt("glasses_label");
        }
        double[] dArr = null;
        if (jSONObject.has("dst_transfer_color")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dst_transfer_color");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                fArr = null;
            } else {
                int length = jSONArrayOptJSONArray.length();
                fArr = new float[length];
                for (int i10 = 0; i10 < length; i10++) {
                    fArr[i10] = (float) jSONArrayOptJSONArray.optDouble(i10);
                }
            }
            aVar.f9048i = fArr;
        }
        if (jSONObject.has("mouth_color")) {
            aVar.f9049j = E0.h("mouth_color", jSONObject);
        }
        if (jSONObject.has("hair_color")) {
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("hair_color");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                int length2 = jSONArrayOptJSONArray2.length();
                dArr = new double[length2];
                for (int i11 = 0; i11 < length2; i11++) {
                    dArr[i11] = jSONArrayOptJSONArray2.optDouble(i11);
                }
            }
            aVar.f9050k = dArr;
        }
    }
}
