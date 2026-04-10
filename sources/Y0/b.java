package Y0;

import A.N2;
import A.X;
import Xb.t;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static HashSet a(JsonObject jsonObject) {
        if (!jsonObject.isJsonObject()) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Iterator<Map.Entry<String, JsonElement>> it = jsonObject.entrySet().iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getKey());
        }
        return hashSet;
    }

    @Nullable
    public static String b(String str) {
        File file = new File(str);
        Log.d("HalCloudDataUtils", N2.g("readStringFromFile| ", str), new Object[0]);
        if (!file.exists()) {
            Log.w("HalCloudDataUtils", N2.g("readStringFromFile| Local file not found -> ", str), new Object[0]);
            return null;
        }
        try {
            String strL = t.l(file);
            Log.d("HalCloudDataUtils", "readStringFromFile| Load from local file success -> " + str, new Object[0]);
            return strL;
        } catch (IOException e) {
            Log.e("HalCloudDataUtils", X.h(e, new StringBuilder("readStringFromFile: ")), new Object[0]);
            return null;
        }
    }
}
