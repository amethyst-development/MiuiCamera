package com.xiaomi.onetrack.b;

import A.Q;
import A.S;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.onetrack.BuildConfig;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.api.ar;
import com.xiaomi.onetrack.util.DeviceUtil;
import com.xiaomi.onetrack.util.ab;
import com.xiaomi.onetrack.util.ac;
import com.xiaomi.onetrack.util.ae;
import com.xiaomi.onetrack.util.r;
import com.xiaomi.onetrack.util.s;
import com.xiaomi.onetrack.util.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.poi.ss.usermodel.DateUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int f19949A = 2;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int f19950B = 100;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final long f19952D = 1800000;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final int f19954F = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f19958a = "disable_log";
    public static final String b = "event";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f19959c = "events";
    public static final String d = "level";
    public static final String e = "sample";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f19960f = "needIds";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f19961g = "bannedParams";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f19962h = "wl";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f19963i = "nvc";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f19964j = "version";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f19965k = "cycle";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f19966l = "h_sample";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f19967m = "nc";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f19968n = "needId";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f19969o = "AppConfigUpdater";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f19970p = 172800000;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f19971q = "hash";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f19972r = "appId";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f19973s = "apps";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f19974t = "type";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f19975u = "status";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f19976v = "deleted";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f19977w = "Android";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f19979y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f19980z = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static AtomicBoolean f19978x = new AtomicBoolean(false);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static ConcurrentHashMap<String, Long> f19951C = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static b f19953E = new b(Looper.getMainLooper(), null);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static ConcurrentHashMap<String, Boolean> f19955G = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static ConcurrentHashMap<String, Boolean> f19956H = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static String f19957I = "";

    /* JADX INFO: renamed from: com.xiaomi.onetrack.b.a$a, reason: collision with other inner class name */
    public static class C0283a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f19981a = new a(null);

        private C0283a() {
        }
    }

    public static class b extends Handler {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 android.os.Looper) A[MD:(android.os.Looper):void (m)] (LINE:1) call: com.xiaomi.onetrack.b.a.b.<init>(android.os.Looper):void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ b(Looper looper, com.xiaomi.onetrack.b.b bVar) {
            this(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            r.a(a.f19969o, "ScheduleCloudHandler.handleMessage, msg.what=" + message.what);
            if (message.what == 0) {
                Object obj = message.obj;
                if (obj == null) {
                    r.a(a.f19969o, "ScheduleCloudHandler.handleMessage, msg.obj is null");
                    return;
                }
                try {
                    String str = (String) obj;
                    r.a(a.f19969o, "ScheduleCloudHandler.handleMessage, appId: ".concat(str));
                    com.xiaomi.onetrack.util.j.a(new d(this, str));
                } catch (Exception e) {
                    S.m(e, new StringBuilder("handleMessage error: "), a.f19969o);
                }
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private b(Looper looper) {
            super(looper);
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.onetrack.b.a.<init>():void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ a(com.xiaomi.onetrack.b.b bVar) {
        this();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void d(List<String> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            f19951C.put(list.get(i10), Long.valueOf(System.currentTimeMillis() + f19952D));
        }
    }

    private static boolean f(String str) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap = f19956H;
        return concurrentHashMap != null && concurrentHashMap.containsKey(str) && f19956H.get(str).booleanValue();
    }

    private boolean g(String str) {
        if (!com.xiaomi.onetrack.g.c.a()) {
            r.a(f19969o, "net is not connected!");
            return false;
        }
        k kVarF = h.a().f(str);
        if (kVarF == null) {
            return true;
        }
        long j10 = kVarF.f20003c;
        return j10 < System.currentTimeMillis() || j10 - System.currentTimeMillis() > f19970p || f(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(String str) {
        Long l8 = f19951C.get(str);
        return l8 == null || l8.longValue() - System.currentTimeMillis() < 0 || l8.longValue() - System.currentTimeMillis() > f19952D;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private a() {
        String strX = ac.x();
        if (!TextUtils.isEmpty(strX)) {
            f19957I = strX;
            return;
        }
        String strL = s.l();
        if (TextUtils.isEmpty(strL)) {
            return;
        }
        f19957I = strL;
        ac.k(strL);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static a a() {
        return C0283a.f19981a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void b(String str) {
        com.xiaomi.onetrack.util.j.a(new com.xiaomi.onetrack.b.b(this, str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void c(String str) {
        if (!g(str)) {
            r.a(f19969o, "AppConfigUpdater Does not meet prerequisites for request");
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        b(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(List<String> list) {
        r.a(f19969o, "pullCloudData start, appIds: " + list.toString());
        if (!s.a(f19969o) && f19978x.compareAndSet(false, true)) {
            HashMap map = new HashMap();
            try {
                try {
                    String strL = s.l();
                    if (OneTrack.getGlobalBasicModeEnable() != 2) {
                        Context contextB = com.xiaomi.onetrack.f.a.b();
                        if (s.k()) {
                            String strB = DeviceUtil.b(contextB);
                            if (!TextUtils.isEmpty(strB)) {
                                map.put(l.b, com.xiaomi.onetrack.d.d.c(strB));
                            }
                        } else {
                            String strA = com.xiaomi.onetrack.util.oaid.a.a().a(contextB);
                            if (ab.b(strA)) {
                                map.put(l.f20004a, com.xiaomi.onetrack.d.d.c(strA));
                            }
                        }
                    }
                    map.put(l.f20005c, s.e());
                    map.put(l.d, s.d());
                    map.put(l.e, s.k() ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : SessionDescription.SUPPORTED_SDP_VERSION);
                    map.put(l.f20006f, BuildConfig.SDK_VERSION);
                    map.put(l.f20014n, com.xiaomi.onetrack.f.a.c());
                    map.put(l.f20007g, s.g());
                    map.put(l.f20008h, DeviceUtil.b());
                    map.put(l.f20009i, strL);
                    map.put(l.f20010j, c(list));
                    map.put(l.f20011k, com.xiaomi.onetrack.f.a.e());
                    map.put(l.f20013m, f19977w);
                    map.put(l.f20015o, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                    map.put("nvc", ExifInterface.GPS_MEASUREMENT_2D);
                    String strC = z.a().c();
                    r.a(f19969o, "pullData:" + strC);
                    String strB2 = com.xiaomi.onetrack.g.b.b(strC, map, true);
                    r.a(f19969o, "response:" + strB2);
                    a(strB2, list);
                } catch (Exception e2) {
                    r.b(f19969o, "pullCloudData error: " + e2.getMessage());
                }
                f19978x.set(false);
            } catch (Throwable th2) {
                f19978x.set(false);
                throw th2;
            }
        }
    }

    public void a(String str) {
        f19956H.put(str, Boolean.FALSE);
    }

    public static void a(String str, List<String> list) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(com.xiaomi.onetrack.g.a.d) == 0) {
                d(list);
                a(jSONObject.optJSONObject("data").optJSONArray(f19973s), list);
            }
        } catch (Exception e2) {
            r.a(f19969o, "saveAppCloudData: " + e2.toString());
        }
    }

    public void d(String str) {
        if (TextUtils.isEmpty(f19957I) || TextUtils.isEmpty(str) || TextUtils.equals(f19957I, str)) {
            return;
        }
        ar.a(f19957I, str);
        Iterator<Map.Entry<String, Boolean>> it = f19956H.entrySet().iterator();
        while (it.hasNext()) {
            it.next().setValue(Boolean.TRUE);
        }
        f19957I = str;
        ac.k(str);
    }

    private static String c(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            for (int i10 = 0; i10 < list.size(); i10++) {
                String str = list.get(i10);
                jSONObject.put("appId", str);
                if (f(str)) {
                    jSONObject.put("hash", "");
                } else {
                    jSONObject.put("hash", h.a().c(str));
                }
                jSONArray.put(jSONObject);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONArray.toString();
    }

    private static void a(JSONArray jSONArray, List<String> list) throws JSONException {
        r.a(f19969o, "updateDataToDb start");
        long jCurrentTimeMillis = System.currentTimeMillis() + DateUtil.DAY_MILLISECONDS + ((long) new Random().nextInt(ae.b));
        if (jSONArray != null && jSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                String strOptString = jSONObjectOptJSONObject == null ? "" : jSONObjectOptJSONObject.optString("appId");
                r.a(f19969o, "appId: " + strOptString);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(strOptString);
                    a(strOptString, jSONObjectOptJSONObject, jCurrentTimeMillis);
                }
            }
            a(list, jCurrentTimeMillis, arrayList);
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                f19956H.put(it.next(), Boolean.FALSE);
            }
            return;
        }
        a(list, jCurrentTimeMillis);
    }

    private static void a(String str, JSONObject jSONObject, long j10) throws JSONException {
        int iOptInt = jSONObject == null ? 0 : jSONObject.optInt("version");
        int iD = h.a().d(str);
        r.a(f19969o, "local version: " + iD + ", server version: " + iOptInt);
        if (iD > 0 && iOptInt < iD && !f(str)) {
            a(jSONObject, j10);
            return;
        }
        int iOptInt2 = jSONObject != null ? jSONObject.optInt("type") : -1;
        r.a(f19969o, "type: " + iOptInt2);
        if (iOptInt2 == 0 || iOptInt2 == 1 || f(str)) {
            a(jSONObject, j10, iOptInt);
        } else if (iOptInt2 == 2) {
            b(jSONObject, j10);
        } else {
            r.a(f19969o, "handleData do nothing!");
        }
    }

    private static void a(JSONObject jSONObject, long j10) {
        ArrayList<k> arrayList = new ArrayList<>();
        if (jSONObject != null) {
            k kVar = new k();
            kVar.f20002a = jSONObject.optString("appId");
            kVar.f20003c = j10;
            arrayList.add(kVar);
        }
        if (!arrayList.isEmpty()) {
            h.a().a(arrayList);
        } else {
            r.a(f19969o, "updateMinVersionData no timestamp can be updated!");
        }
    }

    private static void b(JSONObject jSONObject, long j10) {
        ArrayList<k> arrayList = new ArrayList<>();
        if (jSONObject == null || !jSONObject.has("events")) {
            r.a(f19969o, "handleIncrementalUpdate config is not change!");
        } else {
            k kVar = new k();
            kVar.d = jSONObject.optString("hash");
            String strOptString = jSONObject.optString("appId");
            kVar.f20002a = strOptString;
            kVar.b = b(jSONObject);
            kVar.f20003c = j10;
            kVar.e = a(strOptString, jSONObject);
            arrayList.add(kVar);
        }
        if (arrayList.isEmpty()) {
            r.a(f19969o, "handleIncrementalUpdate no configuration can be updated!");
        } else {
            h.a().a(arrayList);
        }
    }

    private static void a(JSONObject jSONObject, long j10, int i10) throws JSONException {
        k kVarF;
        JSONObject jSONObject2;
        ArrayList<k> arrayList = new ArrayList<>();
        if (jSONObject != null) {
            k kVar = new k();
            kVar.d = jSONObject.optString("hash");
            kVar.f20002a = jSONObject.optString("appId");
            kVar.b = b(jSONObject);
            kVar.f20003c = j10;
            if (!jSONObject.has("events") && (kVarF = h.a().f(kVar.f20002a)) != null && (jSONObject2 = kVarF.e) != null && jSONObject2.optJSONArray("events") != null) {
                jSONObject.put("events", kVarF.e.optJSONArray("events"));
            }
            kVar.e = jSONObject;
            arrayList.add(kVar);
        }
        if (!arrayList.isEmpty()) {
            h.a().a(arrayList);
        } else {
            r.a(f19969o, "handleFullOrNoNewData no configuration can be updated!");
        }
    }

    private static int b(JSONObject jSONObject) {
        try {
            int iOptInt = jSONObject.optInt(e, 100);
            if (iOptInt < 0 || iOptInt > 100) {
                return 100;
            }
            return iOptInt;
        } catch (Exception e2) {
            r.a(f19969o, "getCommonSample Exception:" + e2.getMessage());
            return 100;
        }
    }

    private static JSONObject a(String str, JSONObject jSONObject) {
        try {
            k kVarF = h.a().f(str);
            jSONObject.put("events", a(kVarF != null ? kVarF.e.optJSONArray("events") : null, jSONObject.optJSONArray("events")));
            return jSONObject;
        } catch (Exception e2) {
            Q.h(e2, new StringBuilder("mergeConfig: "), f19969o);
            return null;
        }
    }

    private static JSONArray a(JSONArray jSONArray, JSONArray jSONArray2) {
        int i10 = 0;
        while (jSONArray2 != null) {
            try {
                if (i10 >= jSONArray2.length()) {
                    break;
                }
                JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i10);
                String strOptString = jSONObjectOptJSONObject.optString("event");
                int i11 = 0;
                while (true) {
                    if (jSONArray == null || i11 >= jSONArray.length()) {
                        break;
                    }
                    if (TextUtils.equals(strOptString, jSONArray.optJSONObject(i11).optString("event"))) {
                        jSONArray.remove(i11);
                        break;
                    }
                    i11++;
                }
                if (!jSONObjectOptJSONObject.has("status") || (jSONObjectOptJSONObject.has("status") && !TextUtils.equals(jSONObjectOptJSONObject.optString("status"), f19976v))) {
                    if (jSONArray == null) {
                        jSONArray = new JSONArray();
                    }
                    jSONArray.put(jSONObjectOptJSONObject);
                }
                i10++;
            } catch (Exception e2) {
                Q.h(e2, new StringBuilder("mergeEventsElement error:"), f19969o);
            }
        }
        return jSONArray;
    }

    private static void a(List<String> list, long j10, List<String> list2) {
        try {
            if (list.size() != list2.size()) {
                list.removeAll(list2);
                a(list, j10);
            }
        } catch (Exception e2) {
            Q.h(e2, new StringBuilder("handleInvalidAppIds error:"), f19969o);
        }
    }

    private static void a(List<String> list, long j10) {
        try {
            ArrayList<k> arrayList = new ArrayList<>();
            for (int i10 = 0; i10 < list.size(); i10++) {
                k kVar = new k();
                kVar.f20002a = list.get(i10);
                kVar.b = 100L;
                kVar.f20003c = j10;
                arrayList.add(kVar);
            }
            h.a().a(arrayList);
        } catch (Exception e2) {
            Q.h(e2, new StringBuilder("handleError"), f19969o);
        }
    }

    public void a(JSONObject jSONObject) {
        com.xiaomi.onetrack.util.j.a(new c(this, jSONObject));
    }
}
