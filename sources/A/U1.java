package A;

import We.k;
import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.HandlerThread;
import android.text.TextUtils;
import androidx.room.QueryInterceptorDatabase;
import androidx.room.QueryInterceptorProgram;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.work.WorkRequest;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.WorkerUpdater;
import androidx.work.impl.utils.futures.SettableFuture;
import com.android.camera.Camera;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.loader.base.StartControl;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.xiaomi.camera.mivi.AidlBGServiceClient;
import com.xiaomi.camera.mivi.MIVIParallelService;
import com.xiaomi.engine.MiCameraAlgo;
import java.util.Map;
import java.util.NoSuchElementException;
import miuix.animation.internal.AnimTask;
import o3.C3078a;
import tb.C3377a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f171a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f172c;
    public final /* synthetic */ Object d;

    public /* synthetic */ U1(int i10, Object obj, Object obj2, Object obj3) {
        this.f171a = i10;
        this.b = obj;
        this.f172c = obj2;
        this.d = obj3;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.work.impl.WorkerUpdater.b(androidx.work.impl.utils.futures.SettableFuture, androidx.work.impl.WorkManagerImpl, androidx.work.WorkRequest):void */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c9 A[LOOP:0: B:74:0x01c3->B:76:0x01c9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0224 A[LOOP:1: B:93:0x021e->B:95:0x0224, LOOP_END] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object objA;
        String asString;
        boolean z4;
        String asString2;
        boolean z7;
        switch (this.f171a) {
            case 0:
                Camera camera = (Camera) this.b;
                c1.l lVar = (c1.l) this.f172c;
                StartControl startControl = (StartControl) this.d;
                Log.d(camera.f12097W0, "load basic ui done. activity is paused? : " + camera.f11991m, new Object[0]);
                if (camera.f11993n) {
                    C3078a c3078a = camera.f12121q1;
                    c3078a.getClass();
                    Log.d("AsyncUILoadOnSubscribe", "onBasicUILoaded", new Object[0]);
                    c3078a.a(false);
                } else {
                    camera.Hj(lVar, startControl, new L0(camera, 0));
                    if (camera.f11988k0.f27132p.L) {
                        Log.d(camera.f12097W0, "notify frame arrived when basic fragment loaded.", new Object[0]);
                        camera.Ej().c(1);
                    }
                    camera.Ej().a(camera.f12005t);
                }
                break;
            case 1:
                H9.d dVar = (H9.d) this.b;
                dVar.getClass();
                Bundle bundle = null;
                try {
                    Map<String, Object> mapB = dVar.b();
                    objA = F9.b.a().toJson(mapB != null ? Xe.G.M(mapB, Xe.k.V(new String[]{"cameraControllerInfo", "miviPlatformInfo"})) : null);
                } catch (Throwable th2) {
                    objA = We.l.a(th2);
                }
                Throwable thA = We.k.a(objA);
                if (thA != null) {
                    Log.e("MiviInfoRepository", "getControllerInfo failed\n", thA);
                }
                if (objA instanceof k.a) {
                    objA = null;
                }
                String str = (String) objA;
                if (str == null) {
                    str = "";
                }
                String strB = Z0.a.b("dynamicInfo.json");
                Context context = (Context) this.d;
                if (strB == null) {
                    strB = ((B9.c) this.f172c).a(context);
                }
                String strB2 = Z0.a.b("gestureInfo.json");
                if (strB2 == null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("type", 2);
                    bundle2.putString("key", "pref_gesture_effect_apps_list");
                    bundle2.putString("default", "");
                    Uri uri = Uri.parse("content://com.miui.securitycenter.remoteprovider");
                    try {
                        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
                        try {
                            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                                Log.w("SecurityCenterProviderStore", "Not found " + uri, new Object[0]);
                                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                    contentProviderClientAcquireUnstableContentProviderClient.close();
                                }
                            } else {
                                Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call("callPreference", "GET", bundle2);
                                contentProviderClientAcquireUnstableContentProviderClient.close();
                                bundle = bundleCall;
                            }
                        } catch (Throwable th3) {
                            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                try {
                                    contentProviderClientAcquireUnstableContentProviderClient.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                                break;
                            }
                            throw th3;
                        }
                    } catch (Exception unused) {
                        Log.e("SecurityCenterProviderStore", "getResultFromProvider error", new Object[0]);
                    }
                    if (bundle == null) {
                        Log.i("SecurityCenterProviderStore", "No result for pref_gesture_effect_apps_list", new Object[0]);
                        strB2 = "";
                    } else {
                        strB2 = bundle.getString("pref_gesture_effect_apps_list", "");
                    }
                }
                Gson gson = new Gson();
                JsonObject jsonObject = new JsonObject();
                e0.q qVarF = Z.a.f();
                int i10 = 1;
                if (!TextUtils.isEmpty(str)) {
                    JsonObject jsonObject2 = (JsonObject) gson.fromJson(str, JsonObject.class);
                    if (qVarF != null) {
                        if (jsonObject2.has("version")) {
                            asString2 = jsonObject2.get("version").getAsString();
                            z7 = qVarF.l("pref_miviinfo_for_hal_version_eco", "").equals(asString2) ? false : true;
                            if (z7) {
                                LogC.v("MIVIHelper", "eco info is unchanged", new Object[0]);
                            } else {
                                Z0.a.a(qVarF, "pref_miviinfo_for_hal_version_eco", asString2);
                                for (String str2 : jsonObject2.keySet()) {
                                    jsonObject.add(str2, jsonObject2.get(str2));
                                }
                            }
                        } else {
                            asString2 = "";
                        }
                        if (z7) {
                        }
                    } else {
                        while (r7.hasNext()) {
                        }
                    }
                }
                if (!TextUtils.isEmpty(strB)) {
                    JsonObject jsonObject3 = (JsonObject) gson.fromJson(strB, JsonObject.class);
                    if (qVarF != null) {
                        if (jsonObject3.has("versionDynamic")) {
                            asString = jsonObject3.get("versionDynamic").getAsString();
                            z4 = qVarF.l("pref_miviinfo_for_hal_version_dynamic", "").equals(asString) ? false : true;
                            if (z4) {
                                LogC.v("MIVIHelper", "dynamic info is unchanged", new Object[0]);
                            } else {
                                Z0.a.a(qVarF, "pref_miviinfo_for_hal_version_dynamic", asString);
                                for (String str3 : jsonObject3.keySet()) {
                                    jsonObject.add(str3, jsonObject3.get(str3));
                                }
                            }
                        } else {
                            asString = "";
                        }
                        if (z4) {
                        }
                    } else {
                        while (r3.hasNext()) {
                        }
                    }
                }
                if (!TextUtils.isEmpty(strB2)) {
                    try {
                        if (Z0.a.d(qVarF, strB2)) {
                            JsonArray jsonArray = (JsonArray) gson.fromJson(strB2, JsonArray.class);
                            JsonObject jsonObject4 = new JsonObject();
                            jsonObject4.add("prefGestureEffectApps", jsonArray);
                            for (String str4 : jsonObject4.keySet()) {
                                jsonObject.add(str4, jsonObject4.get(str4));
                            }
                        }
                    } catch (JsonSyntaxException unused2) {
                        Log.e("MIVIHelper", "mergeInfo: gestureJson is not a JsonArray", new Object[0]);
                    }
                }
                String json = jsonObject.entrySet().isEmpty() ? "" : gson.toJson((JsonElement) jsonObject);
                if (json == null || json.length() < 1) {
                    LogC.v("MIVIHelper", "setHalInfo: mergeInfo >", new Object[0]);
                } else {
                    int length = json.length();
                    int iMin = Math.min(length, AnimTask.MAX_MAIN_THREAD_TASK_SIZE);
                    int i11 = 0;
                    while (i11 < length) {
                        LogC.v("MIVIHelper", "setHalInfo: mergeInfo(%d) > %s", Integer.valueOf(i10), json.substring(i11, iMin));
                        i10++;
                        i11 = iMin;
                        iMin = Math.min(length, iMin + AnimTask.MAX_MAIN_THREAD_TASK_SIZE);
                    }
                }
                if (TextUtils.isEmpty(json)) {
                    Log.i("MIVIHelper", "setInfo2Hal: empty info", new Object[0]);
                } else if (C3593b.P()) {
                    try {
                        Log.d("MIVIHelper", "setInfo2Hal: MIVI2 E", new Object[0]);
                        if (C3593b.C0436b.f29857a.e.N2()) {
                            AidlBGServiceClient.getInstance().setCapabilities(json);
                        } else {
                            MIVIParallelService.setCapabilities(json);
                        }
                        Log.d("MIVIHelper", "setInfo2Hal: MIVI2 X", new Object[0]);
                    } catch (NoSuchElementException e) {
                        Log.w("MIVIHelper", e);
                        return;
                    }
                } else if (!MiCameraAlgo.setMiViInfo(json)) {
                    try {
                        Log.d("MIVIHelper", "setInfo2Hal: MIVI1 E", new Object[0]);
                        Z0.a.e(json);
                        Log.d("MIVIHelper", "setInfo2Hal: MIVI1 X", new Object[0]);
                    } catch (Exception e2) {
                        Log.w("MIVIHelper", "setInfo2Hal: failed. " + e2.getLocalizedMessage(), new Object[0]);
                        return;
                    }
                }
                break;
            case 2:
                QueryInterceptorDatabase.query$lambda$9((QueryInterceptorDatabase) this.b, (SupportSQLiteQuery) this.f172c, (QueryInterceptorProgram) this.d);
                break;
            case 3:
                WorkerUpdater.updateWorkImpl$lambda$2((SettableFuture) this.b, (WorkManagerImpl) this.f172c, (WorkRequest) this.d);
                break;
            default:
                StringBuilder sb2 = new StringBuilder("release player(");
                y9.h hVar = (y9.h) this.b;
                O1.x xVar = hVar.f30329g;
                sb2.append(C3377a.d((String) xVar.f5962a));
                sb2.append("): E");
                String str5 = hVar.e;
                Log.d(str5, sb2.toString(), new Object[0]);
                IjkMediaPlayer ijkMediaPlayer = (IjkMediaPlayer) this.f172c;
                ijkMediaPlayer.setSurface(null);
                ijkMediaPlayer.setOnCompletionListener(null);
                ijkMediaPlayer.setOnPreparedListener(null);
                ijkMediaPlayer.setOnErrorListener(null);
                ijkMediaPlayer.setOnVideoSizeChangedListener(null);
                ijkMediaPlayer.setSurface(null);
                ijkMediaPlayer.release();
                ((HandlerThread) this.d).quit();
                Log.d(str5, "release player(" + C3377a.d((String) xVar.f5962a) + "): X", new Object[0]);
                break;
        }
    }
}
