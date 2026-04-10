package com.android.camera.external.mivi;

import A.N2;
import A.RunnableC0621s0;
import A.RunnableC0650y;
import A.S;
import A.U1;
import B9.c;
import F9.b;
import H9.d;
import I9.e;
import We.k;
import We.l;
import Z0.a;
import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MiuiSettings;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.CameraWorkExecutor;
import com.android.camera.log.Log;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import d4.C2195a;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MiviInfoContentProvider extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f13037a = new d();
    public final c b = new c();

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:136:0x0103 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v10, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r5v14, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r5v15, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r5v16, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r5v9, resolved type: java.lang.String */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x023e  */
    @Override // android.content.ContentProvider
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bundle call(@NonNull String str, @Nullable String str2, @Nullable Bundle bundle) {
        Bundle bundle2;
        c cVar;
        String cloudDataString;
        d dVar;
        Object string;
        String string2;
        String strA;
        JsonObject jsonObject;
        JsonObject asJsonObject;
        String str3;
        Object objA;
        bundle2 = new Bundle();
        str.getClass();
        cVar = this.b;
        cloudDataString = "";
        dVar = this.f13037a;
        switch (str) {
            case "getDynamicCameraInfo":
                Log.d("MiviInfoContentProvider", "METHOD_GET_DYNAMIC_INFO: E", new Object[0]);
                String strA2 = cVar.a(requireContext());
                if (!TextUtils.isEmpty(strA2)) {
                    bundle2.putString("DynamicInfo", strA2);
                    Log.i("MiviInfoContentProvider", "METHOD_GET_DYNAMIC_INFO: " + strA2, new Object[0]);
                }
                Log.d("MiviInfoContentProvider", "METHOD_GET_DYNAMIC_INFO: X", new Object[0]);
                return bundle2;
            case "getMiviInfo":
                Log.d("MiviInfoContentProvider", "METHOD_GET_MIVI_INFO: E", new Object[0]);
                if (!a.c()) {
                    String callingPackage = getCallingPackage();
                    boolean z4 = Z0.d.f10407a;
                    Log.d("MiviHelperForMiui", N2.g("getCloudData: start > ", callingPackage), new Object[0]);
                    String strA3 = Z0.d.a();
                    if (TextUtils.isEmpty(strA3)) {
                        Log.d("MiviHelperForMiui", "getCloudData: getting cloud mivi info", new Object[0]);
                        JsonObject jsonObject2 = new JsonObject();
                        JsonObject jsonObjectI = C2195a.i("camera_sdk", "mivi_platform_info");
                        if (jsonObjectI != null) {
                            jsonObject2.add("platformInfo", jsonObjectI.getAsJsonObject("mivi_platform_info"));
                        }
                        JsonObject jsonObjectI2 = C2195a.i("camera_sdk", "mivi_app_whiteList");
                        if (jsonObjectI2 != null) {
                            jsonObject2.add("appInfo", Z0.d.b(jsonObjectI2, callingPackage));
                        }
                        string2 = jsonObject2.toString();
                        if (!TextUtils.isEmpty(string2)) {
                        }
                        Log.d("MiviInfoContentProvider", "METHOD_GET_MIVI_INFO: X", new Object[0]);
                    } else {
                        Log.d("MiviHelperForMiui", "getCloudData: got local mivi info", new Object[0]);
                        try {
                            JsonObject jsonObject3 = (JsonObject) new Gson().fromJson(strA3, JsonObject.class);
                            if (jsonObject3 != null) {
                                JsonObject jsonObject4 = new JsonObject();
                                jsonObject4.add("platformInfo", jsonObject3.getAsJsonObject("mivi_platform_info"));
                                jsonObject4.add("appInfo", Z0.d.b(jsonObject3, callingPackage));
                                Log.d("MiviHelperForMiui", "parseLocalData: " + jsonObject4, new Object[0]);
                                string = jsonObject4.toString();
                            } else {
                                Log.d("MiviHelperForMiui", "parseLocalData with null json object", new Object[0]);
                            }
                        } catch (Exception e) {
                            Log.i("MiviHelperForMiui", S.h(e, new StringBuilder("parse local data error ")), new Object[0]);
                        }
                        string2 = string;
                        if (!TextUtils.isEmpty(string2)) {
                        }
                        Log.d("MiviInfoContentProvider", "METHOD_GET_MIVI_INFO: X", new Object[0]);
                    }
                    break;
                } else {
                    String callingPackage2 = getCallingPackage();
                    dVar.getClass();
                    if (callingPackage2 == null || callingPackage2.length() == 0) {
                        Log.w("MiviInfoRepository", "getMiviInfo failed, for reason: calling package is invalid", new Object[0]);
                        string2 = cloudDataString;
                    } else {
                        try {
                            Map<String, Object> mapB = dVar.b();
                            strA = mapB != null ? dVar.a(mapB, callingPackage2) : "";
                        } catch (Throwable th2) {
                            strA = l.a(th2);
                        }
                        Throwable thA = k.a(strA);
                        if (thA != null) {
                            Log.e("MiviInfoRepository", "getMiviInfo failed\n", thA);
                        }
                        string = (String) (strA instanceof k.a ? null : strA);
                        string2 = cloudDataString;
                        if (string != null) {
                            string2 = string;
                        }
                    }
                    if (!TextUtils.isEmpty(string2)) {
                        bundle2.putString("miviInfo", string2);
                    }
                    Log.d("MiviInfoContentProvider", "METHOD_GET_MIVI_INFO: X", new Object[0]);
                    break;
                }
                return bundle2;
            case "getCameraControllerInfo":
                Log.d("MiviInfoContentProvider", "METHOD_CAMERA_CONTROLLER_INFO: E", new Object[0]);
                if (a.c()) {
                    dVar.getClass();
                    try {
                        Map<String, Object> mapB2 = dVar.b();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        b.c(linkedHashMap, "version", mapB2 != null ? mapB2.get("version") : null);
                        b.c(linkedHashMap, "cameraControllerInfo", mapB2 != null ? mapB2.get("cameraControllerInfo") : null);
                        b.c(linkedHashMap, "miviAppWhiteList", mapB2 != null ? mapB2.get("miviAppWhiteList") : null);
                        objA = b.a().toJson(linkedHashMap);
                    } catch (Throwable th3) {
                        objA = l.a(th3);
                    }
                    Throwable thA2 = k.a(objA);
                    if (thA2 != null) {
                        Log.e("MiviInfoRepository", "getControllerInfo failed\n", thA2);
                    }
                    String str4 = (String) (objA instanceof k.a ? null : objA);
                    String str5 = cloudDataString;
                    if (str4 != null) {
                        str5 = str4;
                    }
                    Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new U1(1, dVar, cVar, requireContext()));
                    str3 = str5;
                    break;
                } else {
                    String strA4 = Z0.d.a();
                    if (TextUtils.isEmpty(strA4)) {
                        JsonObject jsonObjectI3 = C2195a.i("camera_framework", "camera_controller_info");
                        if (jsonObjectI3 != null && !jsonObjectI3.entrySet().isEmpty()) {
                            JsonObject asJsonObject2 = jsonObjectI3.getAsJsonObject("camera_controller_info");
                            if (asJsonObject2 != null) {
                                string = asJsonObject2.toString();
                            }
                        }
                        str3 = string;
                    } else {
                        Log.d("MiviHelperForMiui", "getCameraControllerData: replace with local mivi info", new Object[0]);
                    }
                    boolean zIsEmpty = TextUtils.isEmpty(strA4);
                    String str6 = strA4;
                    if (zIsEmpty) {
                        try {
                            cloudDataString = MiuiSettings.SettingsCloudData.getCloudDataString(Global.getApplication().getContentResolver(), "camera_v4", "miviInfo", (String) null);
                            break;
                        } catch (Throwable unused) {
                        }
                        str6 = cloudDataString;
                    }
                    if (!TextUtils.isEmpty(str6) && (jsonObject = (JsonObject) new Gson().fromJson(str6, JsonObject.class)) != null && (asJsonObject = jsonObject.getAsJsonObject("camera_controller_info")) != null) {
                        string = asJsonObject.toString();
                    }
                    str3 = string;
                }
                if (!TextUtils.isEmpty(str3)) {
                    bundle2.putString("CameraControllerInfo", str3);
                }
                Log.d("MiviInfoContentProvider", "METHOD_CAMERA_CONTROLLER_INFO: X", new Object[0]);
                return bundle2;
            default:
                return bundle2;
        }
    }

    @Override // android.content.ContentProvider
    public final int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        d dVar = this.f13037a;
        Context context = requireContext();
        dVar.getClass();
        kotlin.jvm.internal.l.f(context, "context");
        Log.d("MiviInfoRepository", "initialize: ", new Object[0]);
        e eVar = (e) dVar.f3328a.getValue();
        eVar.getClass();
        CameraWorkExecutor cameraWorkExecutor = CameraWorkExecutor.NORMAL_WORK_EXECUTOR;
        cameraWorkExecutor.execute(new RunnableC0650y(eVar, 6));
        ((I9.b) dVar.b.getValue()).getClass();
        cameraWorkExecutor.execute(new RunnableC0621s0(context, 5));
        I9.c cVar = (I9.c) dVar.f3329c.getValue();
        cVar.getClass();
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.l.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        cVar.f3735a = (Application) applicationContext;
        Z0.d.c();
        return false;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
