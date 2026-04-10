package Z0;

import Wb.f;
import android.annotation.SuppressLint;
import android.database.ContentObserver;
import android.os.HwBinder;
import android.os.HwParcel;
import android.os.IHwBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.market.sdk.utils.Constants$Properties;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.AidlBGServiceClient;
import com.xiaomi.camera.mivi.MIVIParallelService;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.engine.MiCameraAlgo;
import d4.C2195a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f10407a = !TextUtils.isEmpty(f.b(Constants$Properties.RO_MIUI_UI_VERSION_NAME, f.a(Constants$Properties.RO_MI_OS_VERSION_NAME)));
    public static final String b = "mivi_info.json";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f10408c = new AtomicBoolean(false);

    public static class a extends ContentObserver {
        @Override // android.database.ContentObserver
        public final void onChange(boolean z4) {
            super.onChange(z4);
            Log.d("MiviHelperForMiui", "SettingDataChangeObserver onChange", new Object[0]);
            Global.getApplication().getContentResolver().unregisterContentObserver(this);
            d.f10408c.compareAndSet(false, true);
            d.c();
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x005e */
    /* JADX WARN: Can't wrap try/catch for region: R(9:(8:127|9|125|10|123|11|121|12)|(3:13|(1:15)(1:129)|118)|22|110|23|104|27|31|118) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        com.android.camera.log.Log.w("MiviHelperForMiui", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0079, code lost:
    
        com.android.camera.log.Log.w("MiviHelperForMiui", r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e0 A[Catch: IOException -> 0x0081, TRY_ENTER, TRY_LEAVE, TryCatch #18 {IOException -> 0x0081, blocks: (B:31:0x007c, B:67:0x00e0, B:81:0x0114), top: B:119:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0114 A[Catch: IOException -> 0x0081, TRY_ENTER, TRY_LEAVE, TryCatch #18 {IOException -> 0x0081, blocks: (B:31:0x007c, B:67:0x00e0, B:81:0x0114), top: B:119:0x0037 }] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0082 -> B:118:0x0117). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a() {
        BufferedReader bufferedReader;
        ?? r02;
        ?? r12;
        BufferedReader bufferedReader2;
        ?? r13;
        IOException e;
        ?? r03;
        FileNotFoundException e2;
        ?? r04;
        ?? r14;
        ?? r15;
        StringBuilder sb2;
        ?? file = new File(Global.getApplication().getCacheDir(), b);
        Log.d("MiviHelperForMiui", Mf.f.e(file, new StringBuilder("getStringFromLocalFile E >> ")), new Object[0]);
        ?? r32 = 0;
        if (!file.exists()) {
            Log.d("MiviHelperForMiui", "getStringFromLocalFile: X return null", new Object[0]);
            return null;
        }
        ?? Exists = file.exists();
        String string = "";
        try {
            try {
            } catch (IOException e4) {
                Log.w("MiviHelperForMiui", e4);
            }
            if (Exists != 0) {
                try {
                    Exists = new FileInputStream((File) file);
                    try {
                        file = new InputStreamReader(Exists);
                        try {
                            bufferedReader2 = new BufferedReader(file);
                            try {
                                sb2 = new StringBuilder();
                            } catch (FileNotFoundException e7) {
                                e2 = e7;
                                r04 = file;
                                r15 = Exists;
                                Log.e("MiviHelperForMiui", "File not found: " + e2.toString(), new Object[0]);
                                if (r15 != 0) {
                                    try {
                                        r15.close();
                                    } catch (IOException e10) {
                                        Log.w("MiviHelperForMiui", e10);
                                    }
                                }
                                if (r04 != 0) {
                                    try {
                                        r04.close();
                                    } catch (IOException e11) {
                                        Log.w("MiviHelperForMiui", e11);
                                    }
                                }
                                if (bufferedReader2 != null) {
                                    bufferedReader2.close();
                                }
                                Log.d("MiviHelperForMiui", "getStringFromLocalFile X", new Object[0]);
                                return string;
                            } catch (IOException e12) {
                                e = e12;
                                r03 = file;
                                r14 = Exists;
                                Log.e("MiviHelperForMiui", "Can not read file: " + e.toString(), new Object[0]);
                                if (r14 != 0) {
                                    try {
                                        r14.close();
                                    } catch (IOException e13) {
                                        Log.w("MiviHelperForMiui", e13);
                                    }
                                }
                                if (r03 != 0) {
                                    try {
                                        r03.close();
                                    } catch (IOException e14) {
                                        Log.w("MiviHelperForMiui", e14);
                                    }
                                }
                                if (bufferedReader2 != null) {
                                    bufferedReader2.close();
                                }
                                Log.d("MiviHelperForMiui", "getStringFromLocalFile X", new Object[0]);
                                return string;
                            }
                        } catch (FileNotFoundException e15) {
                            bufferedReader2 = null;
                            e2 = e15;
                            r04 = file;
                            r15 = Exists;
                        } catch (IOException e16) {
                            bufferedReader2 = null;
                            e = e16;
                            r03 = file;
                            r14 = Exists;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader = null;
                            r32 = Exists;
                            r02 = file;
                            if (r32 != 0) {
                                try {
                                    r32.close();
                                } catch (IOException e17) {
                                    Log.w("MiviHelperForMiui", e17);
                                }
                            }
                            if (r02 != 0) {
                                try {
                                    r02.close();
                                } catch (IOException e18) {
                                    Log.w("MiviHelperForMiui", e18);
                                }
                            }
                            if (bufferedReader != null) {
                                throw th;
                            }
                            try {
                                bufferedReader.close();
                                throw th;
                            } catch (IOException e19) {
                                Log.w("MiviHelperForMiui", e19);
                                throw th;
                            }
                        }
                    } catch (FileNotFoundException e20) {
                        e = e20;
                        bufferedReader2 = null;
                        r13 = Exists;
                        e2 = e;
                        r04 = bufferedReader2;
                        r15 = r13;
                        Log.e("MiviHelperForMiui", "File not found: " + e2.toString(), new Object[0]);
                        if (r15 != 0) {
                        }
                        if (r04 != 0) {
                        }
                        if (bufferedReader2 != null) {
                        }
                        Log.d("MiviHelperForMiui", "getStringFromLocalFile X", new Object[0]);
                        return string;
                    } catch (IOException e21) {
                        e = e21;
                        bufferedReader2 = null;
                        r12 = Exists;
                        e = e;
                        r03 = bufferedReader2;
                        r14 = r12;
                        Log.e("MiviHelperForMiui", "Can not read file: " + e.toString(), new Object[0]);
                        if (r14 != 0) {
                        }
                        if (r03 != 0) {
                        }
                        if (bufferedReader2 != null) {
                        }
                        Log.d("MiviHelperForMiui", "getStringFromLocalFile X", new Object[0]);
                        return string;
                    } catch (Throwable th3) {
                        th = th3;
                        file = 0;
                        bufferedReader = null;
                    }
                } catch (FileNotFoundException e22) {
                    e = e22;
                    r13 = 0;
                    bufferedReader2 = null;
                } catch (IOException e23) {
                    e = e23;
                    r12 = 0;
                    bufferedReader2 = null;
                } catch (Throwable th4) {
                    th = th4;
                    r02 = 0;
                    bufferedReader = null;
                    if (r32 != 0) {
                    }
                    if (r02 != 0) {
                    }
                    if (bufferedReader != null) {
                    }
                }
                while (true) {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append("\n");
                    sb2.append(line);
                }
                string = sb2.toString();
                Exists.close();
                file.close();
                bufferedReader2.close();
            }
            Log.d("MiviHelperForMiui", "getStringFromLocalFile X", new Object[0]);
            return string;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public static JsonObject b(JsonObject jsonObject, String str) {
        JsonArray asJsonArray;
        JsonObject asJsonObject = jsonObject.getAsJsonObject("mivi_app_whiteList");
        if (asJsonObject == null || (asJsonArray = asJsonObject.getAsJsonArray("PackageName")) == null) {
            return null;
        }
        for (JsonElement jsonElement : asJsonArray) {
            JsonObject asJsonObject2 = jsonElement.getAsJsonObject();
            if (jsonElement.isJsonObject() && TextUtils.equals(str, asJsonObject2.get("PackageName").getAsString())) {
                Log.d("MiviHelperForMiui", "parseAppWhiteList: " + asJsonObject2, new Object[0]);
                return asJsonObject2;
            }
        }
        return null;
    }

    @SuppressLint({"CheckResult"})
    public static void c() {
        if (!f10407a || new File("/odm/etc/camera/xiaomi/", "EcoInfo.json").exists()) {
            return;
        }
        Log.d("MiviHelperForMiui", "requestCloudDataAsync", new Object[0]);
        new C2195a().g(A9.a.class).delaySubscription(1L, TimeUnit.SECONDS).subscribeOn(CameraSchedulers.sCameraWorkScheduler).subscribe(new c(), new V2.f(1));
    }

    public static void d(String str) throws RemoteException {
        IHwBinder service = HwBinder.getService("vendor.xiaomi.hardware.campostproc@1.0::IMiPostProcService", "default", true);
        if (service == null) {
            Log.e("MiviHelperForMiui", "Failed to get IHwBinder service", new Object[0]);
            return;
        }
        HwParcel hwParcel = new HwParcel();
        hwParcel.writeInterfaceToken("vendor.xiaomi.hardware.campostproc@1.0::IMiPostProcService");
        hwParcel.writeString(str);
        HwParcel hwParcel2 = new HwParcel();
        try {
            try {
                service.transact(4, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
            } catch (Exception unused) {
                Log.e("MiviHelperForMiui", "remote transact failed", new Object[0]);
            }
        } finally {
            hwParcel2.release();
            hwParcel.release();
        }
    }

    public static void e(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "{}";
        }
        try {
            JsonObject jsonObject = (JsonObject) new Gson().fromJson(str, JsonObject.class);
            if (jsonObject != null && !jsonObject.isJsonNull()) {
                jsonObject.remove("platformInfo");
                jsonObject.remove("mivi_platform_info");
                str = jsonObject.toString();
            }
            if (C3593b.P()) {
                try {
                    Log.d("MiviHelperForMiui", "setMiViInfo: MIVI2.0 E", new Object[0]);
                    if (C3593b.C0436b.f29857a.e.N2()) {
                        AidlBGServiceClient.getInstance().setCapabilities(str);
                    } else {
                        MIVIParallelService.setCapabilities(str);
                    }
                    Log.d("MiviHelperForMiui", "setMiViInfo: MIVI2.0 X", new Object[0]);
                    return;
                } catch (NoSuchElementException e) {
                    Log.w("MiviHelperForMiui", e);
                    return;
                }
            }
            if (MiCameraAlgo.setMiViInfo(str)) {
                return;
            }
            try {
                Log.d("MiviHelperForMiui", "setMiViInfo: iMiPostProcService E", new Object[0]);
                d(str);
                Log.d("MiviHelperForMiui", "setMiViInfo: iMiPostProcService X", new Object[0]);
            } catch (Exception e2) {
                Log.w("MiviHelperForMiui", "setMiViInfo: setMiViInfo failed: " + e2.getLocalizedMessage(), new Object[0]);
            }
        } catch (JsonSyntaxException unused) {
            Log.i("MiviHelperForMiui", "json syntax exception", new Object[0]);
        }
    }
}
