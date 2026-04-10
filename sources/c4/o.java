package c4;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends u<List<e>> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [org.json.JSONObject, java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // c4.u
    public final List<e> l(JSONObject jSONObject, @NonNull List<e> list) throws JSONException, c {
        List<e> list2 = list;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONObject("data").optJSONArray("galleryResourceInfoList");
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            e eVar = new e();
            eVar.f11661a = jSONObjectOptJSONObject.optString("key");
            jSONObjectOptJSONObject.optLong("size");
            eVar.b = jSONObjectOptJSONObject.optString("icon");
            eVar.f11662c = jSONObjectOptJSONObject.optLong(TtmlNode.ATTR_ID);
            list2.add(eVar);
        }
        return list2;
    }
}
