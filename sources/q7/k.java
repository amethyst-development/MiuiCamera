package q7;

import A.C0535a3;
import A.W;
import E2.x;
import Ub.a;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.faceunity.pta_helper.auth.BuildConfig;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.market.sdk.utils.Constants$Properties;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.idm.api.IDMServer;
import com.xiaomi.onetrack.api.al;
import com.xiaomi.onetrack.util.ab;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import miuix.core.util.SystemProperties;
import org.json.JSONException;
import org.json.JSONObject;
import r7.C3228a;
import v7.C3495a;
import v7.c;
import v7.h;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f27644a = false;
    public static boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static WeakReference<Context> f27645c = new WeakReference<>(null);
    public static boolean d = false;
    public static q7.d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static d f27646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static a.C0111a f27647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f27648h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f27649i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC3185a f27650j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f27651k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f27652l;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f27653a;

        public a(int i10) {
            this.f27653a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.C0111a c0111a = k.f27647g;
            if (c0111a != null) {
                c0111a.a(this.f27653a, null);
            }
        }
    }

    public class b extends h.b<Boolean> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f27654c;
        public final /* synthetic */ boolean d;

        public b(String str, boolean z4) {
            this.f27654c = str;
            this.d = z4;
        }

        @Override // v7.h.c
        public final Boolean a() throws Throwable {
            Context context = k.f27645c.get();
            boolean zF = false;
            if (context == null) {
                k.d(4);
            } else {
                try {
                    zF = C3228a.x0(context, "com.xiaomi.mipicks").f();
                } catch (Exception e) {
                    k.d(4);
                    e.printStackTrace();
                }
            }
            return Boolean.valueOf(zF);
        }

        @Override // v7.h.c
        public final void c(Object obj) {
            Boolean bool = (Boolean) obj;
            x.e("MarketUpdateAgent", "isGameCenter: " + bool);
            boolean zBooleanValue = bool.booleanValue();
            String str = this.f27654c;
            if (zBooleanValue) {
                x.e("MarketUpdateAgent", "isGameCenter, Switch to bind Discover or request");
                k.b(str, this.d);
            } else {
                x.e("MarketUpdateAgent", "bind GA");
                k.f27652l = "com.xiaomi.mipicks";
                v7.h.a(new l(str));
            }
        }
    }

    public static class c extends AsyncTask<String, Void, Integer> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object[]] */
        /* JADX DEBUG: Multi-variable search result rejected for r0v140, resolved type: java.lang.Object[] */
        /* JADX DEBUG: Multi-variable search result rejected for r0v145, resolved type: java.lang.Object[] */
        /* JADX DEBUG: Multi-variable search result rejected for r0v146, resolved type: java.lang.Object[] */
        /* JADX DEBUG: Multi-variable search result rejected for r5v19, resolved type: java.lang.Object[] */
        /* JADX DEBUG: Multi-variable search result rejected for r5v20, resolved type: java.lang.Object[] */
        /* JADX DEBUG: Multi-variable search result rejected for r5v24, resolved type: java.lang.Object[] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:181:0x050e A[PHI: r7 r9 r19 r21 r23
          0x050e: PHI (r7v7 java.net.HttpURLConnection) = (r7v6 java.net.HttpURLConnection), (r7v9 java.net.HttpURLConnection), (r7v9 java.net.HttpURLConnection) binds: [B:193:0x0557, B:179:0x0509, B:180:0x050b] A[DONT_GENERATE, DONT_INLINE]
          0x050e: PHI (r9v11 int) = (r9v10 int), (r9v18 int), (r9v18 int) binds: [B:193:0x0557, B:179:0x0509, B:180:0x050b] A[DONT_GENERATE, DONT_INLINE]
          0x050e: PHI (r19v6 java.lang.String) = (r19v5 java.lang.String), (r19v14 java.lang.String), (r19v14 java.lang.String) binds: [B:193:0x0557, B:179:0x0509, B:180:0x050b] A[DONT_GENERATE, DONT_INLINE]
          0x050e: PHI (r21v5 v7.c$b) = (r21v4 v7.c$b), (r21v14 v7.c$b), (r21v14 v7.c$b) binds: [B:193:0x0557, B:179:0x0509, B:180:0x050b] A[DONT_GENERATE, DONT_INLINE]
          0x050e: PHI (r23v4 java.lang.String) = (r23v3 java.lang.String), (r23v10 java.lang.String), (r23v10 java.lang.String) binds: [B:193:0x0557, B:179:0x0509, B:180:0x050b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:280:0x0511 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x027d  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x02a0  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x02b0  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x027d -> B:67:0x027e). Please report as a decompilation issue!!! */
        @Override // android.os.AsyncTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Integer doInBackground(String[] strArr) throws Throwable {
            URL url;
            String string;
            String string2;
            int i10;
            String str;
            c.b bVar;
            String str2;
            c.b bVar2;
            HttpURLConnection httpURLConnection;
            HttpURLConnection httpURLConnection2;
            c.b bVar3;
            BufferedInputStream bufferedInputStream;
            d dVar;
            String id2;
            Context context;
            Object[] objArr;
            Bundle bundle;
            String[] strArr2 = strArr;
            Context context2 = k.f27645c.get();
            if (context2 == null) {
                return 4;
            }
            if (!v7.i.b(context2)) {
                return 3;
            }
            v7.i.c(context2);
            int i11 = 0;
            q7.d dVarC = k.c(context2, strArr2[0]);
            k.e = dVarC;
            if (dVarC == null) {
                return 5;
            }
            v7.c cVar = new v7.c();
            try {
                url = new URL("https://global.developer.xiaomi.com/autoupdate/updateself");
            } catch (MalformedURLException e) {
                x.f("MarketConnection", "URL error: " + e);
                url = null;
            }
            if (url != null) {
                String protocol = url.getProtocol();
                if (TextUtils.equals(protocol, "http") || TextUtils.equals(protocol, "https")) {
                    cVar.b = url;
                }
            }
            c.C0415c c0415c = new c.C0415c(cVar);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("screenSize", C3495a.f29113g + CloudFilterItem.FILTER_TYPE_ALL + C3495a.f29114h);
                jSONObject.put("resolution", C3495a.f29115i);
                jSONObject.put("density", C3495a.f29116j);
                jSONObject.put("touchScreen", C3495a.f29117k);
                jSONObject.put("glEsVersion", C3495a.f29118l);
                jSONObject.put(al.f19809p, C3495a.f29119m);
                jSONObject.put("library", C3495a.f29120n);
                jSONObject.put("glExtension", C3495a.f29121o);
                jSONObject.put("sdk", C3495a.f29122p);
                jSONObject.put("version", C3495a.f29123q);
                jSONObject.put("release", C3495a.f29124r);
                string = jSONObject.toString();
            } catch (JSONException unused) {
                string = "";
            }
            c0415c.a("info", string);
            c0415c.a("packageName", k.e.f27635a);
            String str3 = "versionCode";
            c0415c.a("versionCode", k.e.b + "");
            c0415c.a("signature", k.e.f27636c);
            c0415c.a("sdk", String.valueOf(C3495a.f29122p));
            c0415c.a("os", C3495a.f29123q);
            c0415c.a("la", Locale.getDefault().getLanguage());
            c0415c.a("co", Locale.getDefault().getCountry());
            c0415c.a("lo", h.a("ro.miui.region", "CN"));
            if (C3495a.f29111c == null) {
                C3495a.f29111c = h.a(Constants$Properties.RO_MIUI_BUILD_REGION, "");
            }
            c0415c.a("romSku", C3495a.f29111c);
            try {
                bundle = C0535a3.f245a.getPackageManager().getPackageInfo("com.xiaomi.mipicks", 128).applicationInfo.metaData;
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
            }
            if (bundle == null) {
                string2 = "";
            } else {
                string2 = bundle.getString("channel_key");
                Log.d("MarketSdkUtils", "getAppsChannel: " + string2);
            }
            c0415c.a("channel_key", string2);
            c0415c.a("device", Build.DEVICE);
            c0415c.a("deviceType", String.valueOf(h.a("ro.build.characteristics", "").contains("tablet") ? 1 : 0));
            ArrayList arrayList = new ArrayList();
            String strA = h.a("ro.product.cpu.abilist", "");
            if (!TextUtils.isEmpty(strA)) {
                arrayList = new ArrayList(Arrays.asList(TextUtils.split(strA, ab.b)));
            }
            if (arrayList.isEmpty()) {
                arrayList.add(Build.CPU_ABI);
                arrayList.add(Build.CPU_ABI2);
            }
            c0415c.a("cpuArchitecture", TextUtils.join(ab.b, arrayList));
            c0415c.a("model", Build.MODEL);
            c0415c.a("xiaomiSDKVersion", "12");
            c0415c.a("xiaomiSDKVersionName", context2.getResources().getString(f.marketSdkVersion));
            boolean z4 = k.f27644a;
            c0415c.a(BuildConfig.BUILD_TYPE, SessionDescription.SUPPORTED_SDP_VERSION);
            boolean z7 = true;
            if (C3495a.d == null) {
                if (Ec.a.j() > 0) {
                    C3495a.d = h.a(Constants$Properties.RO_MI_OS_VERSION_NAME, "");
                } else {
                    C3495a.d = h.a(Constants$Properties.RO_MIUI_UI_VERSION_NAME, "");
                }
                if (!TextUtils.isEmpty(C3495a.d)) {
                    if ("user".equals(Build.TYPE)) {
                        String str4 = Build.VERSION.INCREMENTAL;
                        boolean zMatches = TextUtils.isEmpty(str4) ? false : (!(Ec.a.j() > 0) == true || Ec.a.j() < 2) ? str4.matches("^V(\\d+.)+([A-Z]+\\d{0,}.?)+(\\d+.?){0,}$") : !str4.matches("^.*?(BETA|PRE)$");
                        if (!zMatches) {
                            if (!h.a(Constants$Properties.RO_PRODUCT_MOD_DEVICE, "").endsWith("_alpha")) {
                                if (!h.a(Constants$Properties.RO_PRODUCT_MOD_DEVICE, "").endsWith("_alpha_global")) {
                                    objArr = false;
                                }
                                if (objArr == true) {
                                    C3495a.d = W.h(new StringBuilder(), C3495a.d, "-dev");
                                } else {
                                    C3495a.d = W.h(new StringBuilder(), C3495a.d, "-alpha");
                                }
                            }
                            objArr = true;
                            if (objArr == true) {
                            }
                        }
                    }
                }
            }
            c0415c.a("miuiBigVersionName", C3495a.d);
            c0415c.a("miuiBigVersionCode", C3495a.a());
            c0415c.a("ext_abTestIdentifier", String.valueOf(k.f27650j.ordinal()));
            if (C3495a.e == null) {
                if (C3495a.f29112f == null) {
                    C3495a.f29112f = new AtomicBoolean(SystemProperties.getBoolean(Constants$Properties.RO_CONFIG_NATIVE_ANDROID, false));
                }
                if (C3495a.f29112f.get()) {
                    C3495a.e = new AtomicBoolean(true);
                } else {
                    ActivityManager activityManager = (ActivityManager) C0535a3.i().getSystemService(IDMServer.PERSIST_TYPE_ACTIVITY);
                    if (activityManager != null) {
                        C3495a.e = new AtomicBoolean(activityManager.isLowRamDevice());
                    } else {
                        C3495a.e = new AtomicBoolean(TextUtils.isEmpty(C3495a.a()));
                    }
                }
            }
            c0415c.a("systemType", String.valueOf(C3495a.e.get() ? 1 : 0));
            if (k.f27648h) {
                try {
                    context = k.f27645c.get();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                if (context == null) {
                    x.e("MarketUpdateAgent", "Check update failed, context is null");
                } else {
                    if (TextUtils.isEmpty(k.f27649i)) {
                        AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                        if (!advertisingIdInfo.isLimitAdTrackingEnabled()) {
                            id2 = advertisingIdInfo.getId();
                            k.f27649i = id2;
                            x.e("MarketUpdateAgent", "gaid:" + id2);
                        }
                    } else {
                        id2 = k.f27649i;
                    }
                    c0415c.a("gpId", id2);
                }
                id2 = null;
                c0415c.a("gpId", id2);
            }
            c.b bVar4 = c.b.f29129a;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            c.a aVar = new c.a();
            aVar.f29133a = byteArrayOutputStream;
            if (cVar.b == null) {
                bVar = c.b.b;
                i10 = 0;
                str = "versionCode";
            } else {
                boolean zB = v7.i.b(C0535a3.i());
                c.b bVar5 = c.b.f29130c;
                if (zB) {
                    if (cVar.f29128c == null) {
                        cVar.f29128c = new c.C0415c(cVar);
                    }
                    c.C0415c c0415c2 = cVar.f29128c;
                    String string3 = cVar.b.toString();
                    if (v7.i.f29145a) {
                        x.e("MarketConnection", "connection url: " + string3);
                    }
                    String string4 = c0415c2.toString();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ArrayList<String> arrayList2 = new ArrayList();
                    arrayList2.add(string3);
                    for (String str5 : arrayList2) {
                        if (v7.i.f29145a) {
                            x.e("MarketConnection", "hosted connection url: " + str5);
                        }
                        try {
                            URL url2 = new URL(str5);
                            try {
                                httpURLConnection2 = (HttpURLConnection) url2.openConnection();
                                try {
                                    try {
                                        httpURLConnection2.setConnectTimeout(10000);
                                        if (v7.i.c(C0535a3.i())) {
                                            httpURLConnection2.setReadTimeout(10000);
                                        } else {
                                            httpURLConnection2.setReadTimeout(30000);
                                        }
                                        httpURLConnection2.setRequestMethod("POST");
                                        httpURLConnection2.setDoOutput(z7);
                                        httpURLConnection2.connect();
                                        if (TextUtils.isEmpty(string4)) {
                                            bVar2 = bVar5;
                                        } else {
                                            try {
                                                OutputStream outputStream = httpURLConnection2.getOutputStream();
                                                outputStream.write(string4.getBytes());
                                                if (v7.i.f29145a) {
                                                    StringBuilder sb2 = new StringBuilder();
                                                    bVar2 = bVar5;
                                                    try {
                                                        sb2.append("[post]");
                                                        sb2.append(string4);
                                                        x.e("MarketConnection", sb2.toString());
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        str2 = string4;
                                                        str = str3;
                                                        i10 = 0;
                                                        x.f("MarketConnection", "Connection Exception for " + url2.getHost() + " :" + e);
                                                        if (httpURLConnection2 != null) {
                                                            httpURLConnection2.disconnect();
                                                        }
                                                        i11 = i10;
                                                        str3 = str;
                                                        bVar5 = bVar2;
                                                        string4 = str2;
                                                        z7 = true;
                                                    }
                                                } else {
                                                    bVar2 = bVar5;
                                                }
                                                outputStream.close();
                                            } catch (Exception e10) {
                                                e = e10;
                                                bVar2 = bVar5;
                                                str2 = string4;
                                                str = str3;
                                                i10 = 0;
                                                x.f("MarketConnection", "Connection Exception for " + url2.getHost() + " :" + e);
                                                if (httpURLConnection2 != null) {
                                                }
                                                i11 = i10;
                                                str3 = str;
                                                bVar5 = bVar2;
                                                string4 = str2;
                                                z7 = true;
                                            }
                                        }
                                        c.b bVarA = v7.c.a(httpURLConnection2.getResponseCode());
                                        if (bVarA == bVar4) {
                                            try {
                                                bVar3 = bVarA;
                                                bufferedInputStream = new BufferedInputStream(httpURLConnection2.getInputStream(), 8192);
                                                try {
                                                    byte[] bArr = new byte[1024];
                                                    str2 = string4;
                                                    str = str3;
                                                    i10 = 0;
                                                    while (true) {
                                                        try {
                                                            try {
                                                                int i12 = bufferedInputStream.read(bArr, 0, 1024);
                                                                if (i12 <= 0) {
                                                                    break;
                                                                }
                                                                aVar.write(bArr, 0, i12);
                                                            } catch (Exception e11) {
                                                                e = e11;
                                                                x.f("MarketConnection", "Connection Exception for " + url2.getHost() + " : read file stream error " + e);
                                                                aVar.f29133a.reset();
                                                                if (bufferedInputStream != null) {
                                                                    try {
                                                                        bufferedInputStream.close();
                                                                    } catch (Exception e12) {
                                                                        e = e12;
                                                                        x.f("MarketConnection", "Connection Exception for " + url2.getHost() + " :" + e);
                                                                        if (httpURLConnection2 != null) {
                                                                        }
                                                                        i11 = i10;
                                                                        str3 = str;
                                                                        bVar5 = bVar2;
                                                                        string4 = str2;
                                                                        z7 = true;
                                                                    }
                                                                }
                                                                httpURLConnection2.disconnect();
                                                                i11 = i10;
                                                                str3 = str;
                                                                bVar5 = bVar2;
                                                                string4 = str2;
                                                                z7 = true;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            if (bufferedInputStream != null) {
                                                                bufferedInputStream.close();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    aVar.flush();
                                                    bufferedInputStream.close();
                                                } catch (Exception e13) {
                                                    e = e13;
                                                    str2 = string4;
                                                    str = str3;
                                                    i10 = 0;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                }
                                            } catch (Exception e14) {
                                                e = e14;
                                                str2 = string4;
                                                str = str3;
                                                i10 = 0;
                                                bufferedInputStream = null;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                bufferedInputStream = null;
                                            }
                                        } else {
                                            bVar3 = bVarA;
                                            str = str3;
                                            i10 = 0;
                                        }
                                        httpURLConnection2.disconnect();
                                        bVar = bVar3;
                                        break;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        httpURLConnection = httpURLConnection2;
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e15) {
                                    e = e15;
                                    str2 = string4;
                                    str = str3;
                                    bVar2 = bVar5;
                                }
                            } catch (Exception e16) {
                                e = e16;
                                str2 = string4;
                                str = str3;
                                bVar2 = bVar5;
                                i10 = 0;
                                httpURLConnection2 = null;
                            } catch (Throwable th6) {
                                th = th6;
                                httpURLConnection = null;
                            }
                        } catch (MalformedURLException e17) {
                            str2 = string4;
                            str = str3;
                            bVar2 = bVar5;
                            i10 = 0;
                            x.f("MarketConnection", " URL error :" + e17);
                        }
                    }
                    i10 = i11;
                    str = str3;
                    bVar = bVar5;
                    if (v7.i.f29145a) {
                        x.e("MarketConnection", "Time(ms) spent in request: " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", " + string3);
                    }
                } else {
                    i10 = 0;
                    str = "versionCode";
                    bVar = bVar5;
                }
            }
            try {
                if (bVar == bVar4) {
                    cVar.f29127a = new JSONObject(byteArrayOutputStream.toString());
                } else {
                    x.f("MarketConnection", "Connection failed : " + bVar);
                }
            } catch (JSONException e18) {
                x.f("MarketConnection", "JSON error: " + e18);
                bVar = c.b.e;
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused2) {
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused3) {
            }
            if (bVar4 == bVar) {
                JSONObject jSONObject2 = cVar.f29127a;
                if (jSONObject2 == null) {
                    x.f("MarketUpdateAgent", "update info json obj null");
                    dVar = null;
                } else {
                    if (v7.i.f29145a) {
                        x.e("MarketUpdateAgent", "updateInfo : " + jSONObject2.toString());
                    }
                    dVar = new d();
                    dVar.f27655a = jSONObject2.optString(al.f19768G);
                    dVar.b = jSONObject2.optInt("fitness");
                    jSONObject2.optInt("source");
                    dVar.f27656c = jSONObject2.optString("updateLog");
                    dVar.d = jSONObject2.optInt(str);
                    dVar.e = jSONObject2.optString("versionName");
                    dVar.f27657f = jSONObject2.optString(SplitConstants.KEY_APK);
                    dVar.f27658g = jSONObject2.optString("apkHash");
                    dVar.f27659h = jSONObject2.optLong("apkSize");
                    dVar.f27663l = jSONObject2.optBoolean("matchLanguage");
                    if (k.d) {
                        dVar.f27660i = jSONObject2.optString("diffFile");
                        dVar.f27661j = jSONObject2.optString("diffFileHash");
                        dVar.f27662k = jSONObject2.optLong("diffFileSize");
                    }
                }
                k.f27646f = dVar;
                if (dVar != null) {
                    x.o(2, "MarketSdk-".concat("MarketUpdateAgent"), dVar.toString());
                    return Integer.valueOf(k.f27646f.b == 0 ? i10 : 1);
                }
            }
            return 4;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // android.os.AsyncTask
        public final void onPostExecute(Integer num) {
            Integer num2 = num;
            x.e("MarketUpdateAgent", "Old version - check update finished, status: " + num2);
            k.b = false;
            if (k.f27645c.get() == null) {
                return;
            }
            j jVar = new j();
            if (num2.intValue() == 0) {
                d dVar = k.f27646f;
                jVar.f27642a = dVar.f27656c;
                jVar.f27643c = dVar.d;
                jVar.b = dVar.e;
                jVar.d = dVar.f27659h;
                String str = dVar.f27655a;
                String str2 = dVar.f27657f;
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    if (str.charAt(str.length() - 1) == '/') {
                        str.substring(0, str.length() - 1);
                    }
                    if (str2.charAt(0) == '/') {
                        str2.substring(1);
                    }
                }
                boolean z4 = k.f27646f.f27663l;
            }
            a.C0111a c0111a = k.f27647g;
            if (c0111a != null) {
                c0111a.a(num2.intValue(), jVar);
            }
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            boolean z4;
            x.e("MarketUpdateAgent", "Old version - start to check update");
            if (k.d) {
                return;
            }
            try {
                System.loadLibrary("sdk_patcher_jni");
                z4 = true;
            } catch (Throwable th2) {
                x.f("MarketPatcher", "load patcher library failed : " + th2.toString());
                z4 = false;
            }
            k.d = z4;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f27655a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f27656c;
        public int d;
        public String e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f27657f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f27658g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f27659h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f27660i = "";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public String f27661j = "";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f27662k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f27663l;

        public final String toString() {
            return "UpdateInfo:\nhost = " + this.f27655a + "\nfitness = " + this.b + "\nupdateLog = " + this.f27656c + "\nversionCode = " + this.d + "\nversionName = " + this.e + "\napkUrl = " + this.f27657f + "\napkHash = " + this.f27658g + "\napkSize = " + this.f27659h + "\ndiffUrl = " + this.f27660i + "\ndiffHash = " + this.f27661j + "\ndiffSize = " + this.f27662k + "\nmatchLanguage = " + this.f27663l;
        }
    }

    static {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            ((String) cls.getDeclaredMethod("get", String.class).invoke(cls, "ro.build.characteristics")).contains("tablet");
        } catch (Exception e2) {
            Log.e("MarketSdkUtils", e2.getMessage(), e2);
        }
        f27648h = true;
        f27650j = EnumC3185a.f27626a;
    }

    public static void a(String str) {
        boolean z4 = false;
        boolean z7 = v7.i.a("com.xiaomi.mipicks") && v7.e.a("com.xiaomi.mipicks");
        if (v7.i.a("com.xiaomi.discover") && v7.e.a("com.xiaomi.discover")) {
            z4 = true;
        }
        x.e("MarketUpdateAgent", "GetApps support check update: " + z7 + ", Discover support check update: " + z4);
        if (z7) {
            v7.h.a(new b(str, z4));
        } else {
            b(str, z4);
        }
    }

    public static void b(String str, boolean z4) {
        f27652l = "com.xiaomi.discover";
        if (z4) {
            x.e("MarketUpdateAgent", "bind discover");
            v7.h.a(new l(str));
        } else {
            x.e("MarketUpdateAgent", "GetApps/Discover not support check update, use old version");
            new c().execute(str);
        }
    }

    public static q7.d c(Context context, String str) {
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        q7.d dVar = new q7.d();
        dVar.b = 0;
        dVar.f27636c = "";
        dVar.d = "";
        dVar.f27635a = str;
        String strA = null;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 64);
        } catch (PackageManager.NameNotFoundException unused) {
            x.f("PkgUtils", "get package info failed");
            packageInfo = null;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) {
            return null;
        }
        packageManager.getApplicationLabel(applicationInfo).toString();
        dVar.b = packageInfo.versionCode;
        String strValueOf = String.valueOf(packageInfo.signatures[0].toChars());
        if (!TextUtils.isEmpty(strValueOf)) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(strValueOf.getBytes());
                strA = v7.b.a(messageDigest.digest());
            } catch (NoSuchAlgorithmException e2) {
                x.f("MarketManager", e2.toString());
            }
        }
        dVar.f27636c = strA;
        dVar.d = packageInfo.applicationInfo.sourceDir;
        return dVar;
    }

    public static void d(int i10) {
        x.e("MarketUpdateAgent", "Check update failed, status: " + i10);
        v7.h.b(new a(i10));
    }

    @Deprecated
    public static synchronized void e(String str) {
        try {
            if (b) {
                return;
            }
            b = true;
            C3495a.b(C0535a3.i());
            f27645c = new WeakReference<>(C0535a3.i());
            if (!f27644a) {
                e = null;
                f27646f = null;
                f27644a = true;
            }
            a(str);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
