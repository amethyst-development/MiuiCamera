package nb;

import android.os.Bundle;
import android.util.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONException;
import org.json.JSONObject;
import tb.C3377a;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f26751a = C3377a.a("RemoteControlContract");

    public static int a(String str) {
        try {
            return new JSONObject(str).optInt(TtmlNode.ATTR_ID, -1);
        } catch (JSONException e) {
            Log.println(5, f26751a, "getIntFromJson: " + e.getMessage());
            return -1;
        }
    }

    public static String b(Bundle bundle) {
        if (bundle == null) {
            return "null";
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            try {
                jSONObject.put(str, JSONObject.wrap(bundle.get(str)));
            } catch (JSONException unused) {
            }
        }
        return jSONObject.toString();
    }
}
