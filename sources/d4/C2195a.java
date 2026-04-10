package d4;

import A.N;
import android.provider.MiuiSettings;
import android.text.TextUtils;
import c4.AbstractC1425b;
import c4.d;
import c4.n;
import com.android.camera.log.Log;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.xiaomi.camera.basic.Global;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: renamed from: d4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2195a extends AbstractC1425b<A9.a> {
    public static JsonObject i(String str, String str2) {
        Iterator<JsonElement> it;
        Iterator<JsonElement> it2;
        List cloudDataList;
        int i10 = 0;
        Log.d("ConfMIVIRequest", "getCloudDataObject: START >>", new Object[0]);
        try {
            cloudDataList = MiuiSettings.SettingsCloudData.getCloudDataList(Global.getApplication().getContentResolver(), str);
        } catch (Throwable unused) {
        }
        String string = cloudDataList != null ? cloudDataList.toString() : "";
        if (string != null && !string.isEmpty()) {
            C2196b.f20663a = null;
            JsonElement jsonElement = new JsonParser().parse(string);
            JsonObject jsonObject = new JsonObject();
            if (!jsonElement.isJsonNull()) {
                Iterator<JsonElement> it3 = jsonElement.getAsJsonArray().iterator();
                while (it3.hasNext()) {
                    JsonObject asJsonObject = it3.next().getAsJsonObject();
                    if (asJsonObject != null) {
                        Iterator<Map.Entry<String, JsonElement>> it4 = asJsonObject.entrySet().iterator();
                        while (it4.hasNext()) {
                            if (TextUtils.equals(it4.next().getKey(), str2)) {
                                JsonObject asJsonObject2 = asJsonObject.getAsJsonObject().getAsJsonObject().getAsJsonObject(str2);
                                if (asJsonObject2 == null) {
                                    break;
                                }
                                JsonElement jsonElement2 = asJsonObject2.get("Version");
                                if (jsonElement2 == null) {
                                    it = it3;
                                    break;
                                }
                                String asString = jsonElement2.getAsString();
                                String str3 = C2196b.f20663a;
                                if (str3 != null) {
                                    int length = asString.length();
                                    int length2 = str3.length();
                                    int i11 = i10;
                                    int i12 = i11;
                                    while (true) {
                                        if (i11 >= length && i12 >= length2) {
                                            it2 = it3;
                                            break;
                                        }
                                        int iCharAt = i10;
                                        while (i11 < length && asString.charAt(i11) != '.') {
                                            iCharAt = (asString.charAt(i11) + (iCharAt * 10)) - 48;
                                            i11++;
                                        }
                                        i11++;
                                        int iCharAt2 = 0;
                                        while (true) {
                                            it2 = it3;
                                            if (i12 >= length2 || str3.charAt(i12) == '.') {
                                                break;
                                            }
                                            iCharAt2 = (str3.charAt(i12) + (iCharAt2 * 10)) - 48;
                                            i12++;
                                            it3 = it2;
                                        }
                                        i12++;
                                        if (iCharAt == iCharAt2) {
                                            it3 = it2;
                                            i10 = 0;
                                        } else if (iCharAt > iCharAt2) {
                                        }
                                    }
                                } else {
                                    it2 = it3;
                                }
                                C2196b.f20663a = asString;
                                Log.d("ConfRequestUtil", "getMatchedDataByKey: mLastVersion = " + C2196b.f20663a, new Object[0]);
                                jsonObject = asJsonObject;
                                it3 = it2;
                                i10 = 0;
                            }
                        }
                        it = it3;
                        asJsonObject = jsonObject;
                        jsonObject = asJsonObject;
                    } else {
                        it = it3;
                    }
                    it3 = it;
                    i10 = 0;
                }
            }
            Log.d("ConfMIVIRequest", "getCloudDataObject " + str2 + ": " + jsonObject, new Object[0]);
            if (jsonObject.has(str2)) {
                return jsonObject;
            }
        }
        Log.d("ConfMIVIRequest", N.g("getCloudDataObject with none module: ", str, ", key: ", str2), new Object[0]);
        return null;
    }

    public static void j(d dVar) throws JSONException {
        A9.a aVar = (A9.a) dVar;
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObjectI = i("camera_framework", "camera_controller_info");
        if (jsonObjectI != null) {
            jsonObject = jsonObjectI;
        }
        JsonObject jsonObjectI2 = i("camera_sdk", "mivi_app_whiteList");
        if (jsonObjectI2 != null) {
            jsonObject.add("mivi_app_whiteList", jsonObjectI2.getAsJsonObject("mivi_app_whiteList"));
            if (jsonObjectI2.has("AppList")) {
                jsonObject.add("AppList", jsonObjectI2.getAsJsonArray("AppList"));
            }
        }
        JsonObject jsonObjectI3 = i("camera_framework", "camera_extension");
        if (jsonObjectI3 != null) {
            jsonObject.add("camera_extension", jsonObjectI3.get("camera_extension"));
        }
        Log.d("ConfMIVIRequest", "getMiviDataString: result = " + jsonObject, new Object[0]);
        aVar.f896a = jsonObject.toString();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [c4.n, java.lang.Object] */
    @Override // c4.AbstractC1425b
    public final void f(n<A9.a> nVar, A9.a aVar) {
        A9.a aVar2 = aVar;
        try {
            j(aVar2);
            ((AbstractC1425b) nVar).d(aVar2, false);
        } catch (Exception e) {
            Log.w("SimpleParseRequest", e);
            ((AbstractC1425b) nVar).d(null, true);
        }
    }
}
