package jc;

import android.util.ArraySet;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static HashSet f23069a;

    public static Set<String> a() {
        synchronized (i.class) {
            try {
                if (f23069a == null) {
                    HashSet hashSet = new HashSet();
                    f23069a = hashSet;
                    hashSet.add("device.DEVICE_INFO_V2");
                    f23069a.add("channel.CONFIRM_WITH_USER_DATA");
                    f23069a.add("channel.NOTIFY_SERVER_CONNECTED");
                    f23069a.add("channel.NOTIFY_QOS_STATUS_CHANGED");
                    f23069a.add("message.MESSAGE_DST_DEVICE_IDS");
                    f23069a.add("message.MESSAGE_LINK_DATA");
                    f23069a.add("miwear");
                    f23069a.add("channel.RECEIVE_WITH_PAYLOAD_INFO");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f23069a;
    }

    public static boolean b(String str, String str2) {
        ArraySet arraySet = null;
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("version")) {
                    jSONObject.getString("version");
                }
                if (jSONObject.has("features")) {
                    ArraySet arraySet2 = new ArraySet();
                    try {
                        JSONArray jSONArray = jSONObject.getJSONArray("features");
                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                            arraySet2.add(jSONArray.getString(i10));
                        }
                        arraySet = arraySet2;
                    } catch (JSONException e) {
                        arraySet = arraySet2;
                        e = e;
                        e.printStackTrace();
                    }
                }
            } catch (JSONException e2) {
                e = e2;
            }
        }
        return arraySet != null && arraySet.contains(str2);
    }
}
