package I8;

import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3733a;
    public JSONObject b;

    public static void b(JSONException jSONException) {
        Log.e("MiSightSdkMiSight:", jSONException.getStackTrace()[1].getMethodName() + " add param Error.");
        jSONException.printStackTrace();
    }

    public final void a(String str, String str2) {
        try {
            this.b.put(str, str2);
        } catch (JSONException e) {
            b(e);
        }
    }
}
