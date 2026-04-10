package I3;

import androidx.annotation.NonNull;
import c4.u;
import com.android.camera.resource.BaseResourceItem;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends u<a> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BaseResourceItem f3693g;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [org.json.JSONObject, java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // c4.u
    public final a l(JSONObject jSONObject, @NonNull a aVar) throws JSONException, c4.c {
        a aVar2 = aVar;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        jSONObjectOptJSONObject.optString("sha1Base16");
        aVar2.getClass();
        aVar2.f3692a = jSONObjectOptJSONObject.optString("url");
        aVar2.b = this.f3693g;
        return aVar2;
    }
}
