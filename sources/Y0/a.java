package Y0;

import A.N;
import Bg.l;
import I.g;
import N9.f;
import Xb.t;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.xiaomi.camera.basic.Global;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f10233a = Global.getApplication().getExternalFilesDir(null) + "/hal_cloud/";
    public static boolean b;

    /* JADX INFO: renamed from: Y0.a$a, reason: collision with other inner class name */
    public static class C0141a extends ContentObserver {
        @Override // android.database.ContentObserver
        public final void onChange(boolean z4) {
            super.onChange(z4);
            Log.d("HalCloudChangeObserver", "onChange| Cloud data changed", new Object[0]);
            a.b = true;
            Log.d("HalCloudDataManager", "requestCloudDataAsync| Start async request", new Object[0]);
            l.v(Schedulers.io(), new g(2), 1000L);
        }
    }

    public static void a(String str) {
        Log.d("HalCloudDataManager", "onNext| request hal cloud data: E", new Object[0]);
        if (!TextUtils.isEmpty(str)) {
            Log.d("HalCloudDataManager", "onNext| use hal cloud data", new Object[0]);
            b(str);
        } else if (b) {
            Log.d("HalCloudDataManager", "onNext| hal cloud data is empty", new Object[0]);
            b("{}");
        } else {
            Log.d("HalCloudDataManager", "onNext| hal cloud data not changed", new Object[0]);
            Log.d("HalCloudDataManager", "Listen to cloud data change", new Object[0]);
            Global.getApplication().getContentResolver().registerContentObserver(Uri.parse("content://com.android.settings.cloud.CloudSettings/cloud_all_data/notify"), true, new C0141a(new Handler(Looper.getMainLooper())));
        }
        Log.d("HalCloudDataManager", "onNext| request hal cloud data: X", new Object[0]);
    }

    public static void b(String str) {
        JsonArray jsonArray;
        JsonObject jsonObject;
        JsonObject jsonObject2;
        HashSet<String> hashSet;
        HashSet<String> hashSet2;
        String str2 = f10233a;
        t.j(str2);
        if (str == null) {
            jsonArray = new JsonArray();
        } else {
            try {
                jsonArray = new JsonParser().parse(str).getAsJsonArray();
            } catch (JsonSyntaxException | IllegalStateException e) {
                StringBuilder sbI = N.i("parseStringToJsonArray| Error while parsing <", str, ">, ");
                sbI.append(e.getLocalizedMessage());
                Log.w("HalCloudDataUtils", sbI.toString(), new Object[0]);
                jsonArray = new JsonArray();
            }
        }
        if (jsonArray == null || jsonArray.size() == 0) {
            jsonObject = new JsonObject();
        } else {
            double d = 0.0d;
            jsonObject = null;
            for (JsonElement jsonElement : jsonArray) {
                if (jsonElement.isJsonObject()) {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    if (asJsonObject.has("version")) {
                        double asDouble = asJsonObject.get("version").getAsDouble();
                        if (asDouble > d) {
                            jsonObject = asJsonObject;
                            d = asDouble;
                        }
                    }
                }
            }
            if (jsonObject == null) {
                jsonObject = new JsonObject();
            }
        }
        File file = new File(androidx.concurrent.futures.a.g(str2, "hal_cloud_data.origin.json"));
        if (file.exists()) {
            try {
                t.a(file, new File(androidx.concurrent.futures.a.g(str2, "hal_cloud_data.back.json")), false);
            } catch (FileNotFoundException e2) {
                Log.e("HalCloudDataUtils", "updateLocalConfig| Old file not found, message: " + e2.getLocalizedMessage(), new Object[0]);
            } catch (IOException e4) {
                Log.e("HalCloudDataUtils", "updateLocalConfig| Create backup for config failed, message: " + e4.getLocalizedMessage(), new Object[0]);
            }
        }
        t.o(file, jsonObject.toString());
        String strB = b.b(str2 + "hal_cloud_data.override.json");
        if (strB == null) {
            jsonObject2 = new JsonObject();
        } else {
            try {
                jsonObject2 = new JsonParser().parse(strB).getAsJsonObject();
            } catch (JsonSyntaxException e7) {
                Log.w("HalCloudDataUtils", "parseStringToJsonObject| Error while parsing " + e7.getLocalizedMessage(), new Object[0]);
                jsonObject2 = new JsonObject();
            }
        }
        if (jsonObject2 != null && !jsonObject2.isJsonNull()) {
            if (jsonObject.isJsonNull()) {
                jsonObject = jsonObject2;
            } else {
                HashSet<String> hashSetA = b.a(jsonObject2);
                HashSet hashSetA2 = b.a(jsonObject);
                JsonObject jsonObject3 = new JsonObject();
                if (hashSetA == null) {
                    hashSet = new HashSet();
                } else if (hashSetA2 == null) {
                    hashSet = new HashSet(hashSetA);
                } else {
                    hashSet = new HashSet(hashSetA);
                    hashSet.removeAll(hashSetA2);
                }
                for (String str3 : hashSet) {
                    jsonObject3.add(str3, jsonObject2.get(str3));
                }
                if (hashSetA2 == null) {
                    hashSet2 = new HashSet();
                } else if (hashSetA == null) {
                    hashSet2 = new HashSet(hashSetA2);
                } else {
                    hashSet2 = new HashSet(hashSetA2);
                    hashSet2.removeAll(hashSetA);
                }
                for (String str4 : hashSet2) {
                    jsonObject3.add(str4, jsonObject.get(str4));
                }
                if (hashSetA == null) {
                    hashSetA = hashSetA2;
                } else if (hashSetA2 != null) {
                    HashSet hashSet3 = new HashSet();
                    for (String str5 : hashSetA) {
                        if (hashSetA2.contains(str5)) {
                            hashSet3.add(str5);
                        }
                    }
                    hashSetA = hashSet3;
                }
                for (String str6 : hashSetA) {
                    jsonObject3.add(str6, jsonObject2.get(str6));
                }
                jsonObject = jsonObject3;
            }
        }
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            JsonElement value = entry.getValue();
            if (value.isJsonObject()) {
                String key = entry.getKey();
                t.o(new File(Paths.get(str2, androidx.concurrent.futures.a.g(key, SplitConstants.DOT_JSON)).toString()), value.toString());
                JsonObject asJsonObject2 = value.getAsJsonObject();
                double asDouble2 = asJsonObject2.has("version") ? asJsonObject2.get("version").getAsDouble() : 1.0d;
                if ("camera_booster".equals(key)) {
                    String string = asJsonObject2.toString();
                    Method method = f.f5711h;
                    if (method != null) {
                        try {
                            method.invoke(null, Double.valueOf(asDouble2), string);
                        } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NullPointerException | InvocationTargetException e10) {
                            Log.e("CameraOptManager", "updateCameraBoosterCloudData invoke error:", e10);
                        }
                    } else {
                        Class<?> cls = f.f5710g;
                        if (cls != null) {
                            try {
                                Method declaredMethod = cls.getDeclaredMethod("updateCameraBoosterCloudData", Double.TYPE, String.class);
                                f.f5711h = declaredMethod;
                                declaredMethod.invoke(null, Double.valueOf(asDouble2), string);
                            } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | NullPointerException | SecurityException | InvocationTargetException e11) {
                                Log.e("CameraOptManager", "trySendJson| " + e11.getLocalizedMessage(), new Object[0]);
                            }
                        }
                    }
                }
                if ("hal_cloud".equals(key)) {
                    f.i(8, asJsonObject2.toString());
                }
            }
        }
    }
}
