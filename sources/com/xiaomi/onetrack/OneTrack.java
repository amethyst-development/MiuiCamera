package com.xiaomi.onetrack;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.onetrack.api.al;
import com.xiaomi.onetrack.api.ar;
import com.xiaomi.onetrack.f.a;
import com.xiaomi.onetrack.util.ab;
import com.xiaomi.onetrack.util.j;
import com.xiaomi.onetrack.util.r;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class OneTrack {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f19639a = "OneTrack";
    private static boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile int f19640c = 0;
    private static volatile boolean d = false;
    private static boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f19641f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static HttpRequestProperty f19642h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ar f19643g;

    public enum HttpRequestProperty {
        KEEP_ALIVE("keep-alive"),
        CLOSE("close");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f19645a;

        HttpRequestProperty(String str) {
            this.f19645a = str;
        }

        public String getType() {
            return this.f19645a;
        }
    }

    public interface ICommonPropertyProvider {
        Map<String, Object> getDynamicProperty(String str);
    }

    public interface IEventHook {
        boolean isCustomDauEvent(String str);

        boolean isRecommendEvent(String str);
    }

    public enum Mode {
        APP("app"),
        PLUGIN("plugin"),
        SDK("sdk");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f19646a;

        Mode(String str) {
            this.f19646a = str;
        }

        public String getType() {
            return this.f19646a;
        }
    }

    public enum NetType {
        NOT_CONNECTED("NONE"),
        MOBILE_2G("2G"),
        MOBILE_3G("3G"),
        MOBILE_4G("4G"),
        MOBILE_5G("5G"),
        WIFI("WIFI"),
        ETHERNET("ETHERNET"),
        UNKNOWN("UNKNOWN"),
        CONNECTED("CONNECTED");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f19647a;

        NetType(String str) {
            this.f19647a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f19647a;
        }
    }

    public enum UserIdType {
        XIAOMI("xiaomi"),
        PHONE_NUMBER("phone_number"),
        WEIXIN("weixin"),
        WEIBO("weibo"),
        QQ("qq"),
        OTHER("other");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f19648a;

        UserIdType(String str) {
            this.f19648a = str;
        }

        public String getUserIdType() {
            return this.f19648a;
        }
    }

    private OneTrack(Context context, Configuration configuration) {
        a.a(context.getApplicationContext());
        this.f19643g = new ar(context, configuration);
        setEventHook(new DefaultEventHook());
    }

    private static void a(Context context) {
        if (context == null) {
            throw new IllegalStateException("context is null!");
        }
        a.a(context.getApplicationContext());
    }

    public static OneTrack createInstance(Context context, Configuration configuration) {
        return new OneTrack(context, configuration);
    }

    public static boolean getForceDeviceProvisioned() {
        return d;
    }

    public static int getGlobalBasicModeEnable() {
        return f19640c;
    }

    public static HttpRequestProperty getHttpReqPropConnection() {
        return f19642h;
    }

    public static boolean isDisable() {
        return b;
    }

    public static boolean isRestrictGetNetworkInfo() {
        return f19641f;
    }

    public static boolean isUseSystemNetTrafficOnly() {
        return e;
    }

    public static void registerCrashHook(Context context) {
        CrashAnalysis.a(context);
    }

    public static String sdkVersion() {
        return BuildConfig.SDK_VERSION;
    }

    public static void setAccessNetworkEnable(Context context, final boolean z4) {
        a(context);
        j.a(new Runnable() { // from class: com.xiaomi.onetrack.OneTrack.1
            @Override // java.lang.Runnable
            public void run() {
                com.xiaomi.onetrack.c.j.a(z4);
                com.xiaomi.onetrack.c.j.b(z4);
            }
        });
    }

    public static void setDebugMode(boolean z4) {
        r.a(z4);
    }

    public static void setDisable(boolean z4) {
        b = z4;
    }

    public static void setForceDeviceProvisioned() {
        d = true;
    }

    public static void setGlobalBasicModeEnable(boolean z4) {
        if (z4) {
            f19640c = 2;
        } else {
            f19640c = 1;
        }
    }

    public static void setHttpReqPropConnection(HttpRequestProperty httpRequestProperty) {
        f19642h = httpRequestProperty;
    }

    public static void setRestrictGetNetworkInfo(boolean z4) {
        f19641f = z4;
    }

    public static void setTestMode(boolean z4) {
        r.b(z4);
    }

    public static void setUseSystemNetTrafficOnly() {
        e = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void adTrack(String str, Map<String, Object> map) {
        this.f19643g.a(str, map, (List<String>) null);
    }

    public String appActiveBroadcast(Intent intent) throws OnMainThreadException {
        return this.f19643g.a(intent);
    }

    public void clearCommonProperty() {
        this.f19643g.c();
    }

    public String getAndroidId(Context context) throws OnMainThreadException {
        return this.f19643g.d(context);
    }

    public String getInstanceId() throws OnMainThreadException {
        return this.f19643g.e();
    }

    public String getOAID(Context context) throws OnMainThreadException {
        return this.f19643g.c(context);
    }

    public boolean hasMemoryOaid() {
        return this.f19643g.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void login(String str, UserIdType userIdType, Map<String, Object> map, boolean z4) {
        this.f19643g.a(str, userIdType, map, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void logout() {
        logout(null, false);
    }

    public void refreshGetOaidTime() {
        this.f19643g.f();
    }

    public void removeCommonProperty(String str) {
        this.f19643g.b(str);
    }

    public void setBasicModeEnable(boolean z4) {
        this.f19643g.c(z4);
    }

    public void setCloseOaidDependMsaSDK(boolean z4) {
        this.f19643g.d(z4);
    }

    public void setCommonProperty(Map<String, Object> map) {
        this.f19643g.c(map);
    }

    public void setCustomPrivacyPolicyAccepted(boolean z4) {
        this.f19643g.b(z4);
    }

    public void setDynamicCommonProperty(ICommonPropertyProvider iCommonPropertyProvider) {
        this.f19643g.a(iCommonPropertyProvider);
    }

    public void setEventHook(IEventHook iEventHook) {
        this.f19643g.a(iEventHook);
    }

    public void setInstanceId(String str) {
        this.f19643g.d(str);
    }

    public void setRegion(String str) {
        if (TextUtils.equals(a.e(), "com.xiaomi.smarthome")) {
            this.f19643g.c(str);
        } else {
            r.c(f19639a, "only smarthome call this method! ");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setUserProfile(Map<String, Object> map) {
        this.f19643g.a(map);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void track(String str, Map<String, Object> map) {
        this.f19643g.a(str, map);
    }

    public void trackEventFromH5(String str) {
        this.f19643g.a(str);
    }

    public void trackException(String str, String str2, String str3, String str4, String str5, long j10) {
        this.f19643g.a(str, str2, str3, str4, str5, j10, null, true);
    }

    public void trackPluginEvent(String str, String str2, Map<String, Object> map) {
        this.f19643g.a(str, str2, map);
    }

    public void trackServiceQualityEvent(ServiceQualityEvent serviceQualityEvent) {
        this.f19643g.a(serviceQualityEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void userProfileIncrement(Map<String, ? extends Number> map) {
        this.f19643g.b(map);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void adTrack(String str, Map<String, Object> map, List<String> list) {
        this.f19643g.a(str, map, list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void login(String str, UserIdType userIdType, Map<String, Object> map) {
        login(str, userIdType, map, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void logout(Map<String, Object> map, boolean z4) {
        this.f19643g.a(map, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setUserProfile(String str, Object obj) {
        this.f19643g.a(str, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void track(String str, List<String> list, Map<String, Object> map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        map2.put(al.f19793af, String.join(ab.b, list));
        this.f19643g.a(str, (Map<String, Object>) map2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void userProfileIncrement(String str, Number number) {
        this.f19643g.a(str, number);
    }
}
