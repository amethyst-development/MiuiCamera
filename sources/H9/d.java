package H9;

import I9.e;
import P8.l;
import P9.B;
import We.n;
import Xe.G;
import android.app.Application;
import com.android.camera.log.Log;
import com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviAppWhiteList;
import com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviInfo4Entity;
import com.xiaomi.camera.cloudconfig.mivi.data.entity.PackageName;
import e0.q;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public volatile LinkedHashMap e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f3328a = Ag.a.w(new B9.a(1));
    public final n b = Ag.a.w(new B9.b(1));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f3329c = Ag.a.w(new F9.a(1));
    public final Object d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f3330f = Ag.a.w(new c(0));

    public final String a(Map<String, ? extends Object> map, String str) {
        MiviAppWhiteList miviAppWhiteList;
        List<PackageName> list;
        Object next;
        if (!map.containsKey("miviAppWhiteList")) {
            Log.e("MiviInfoRepository", "skip generate mivi info, for reason: App WhiteList is invalid", new Object[0]);
            return "";
        }
        Object obj = map.get("miviAppWhiteList");
        boolean z4 = obj instanceof String;
        n nVar = this.f3330f;
        if (z4) {
            miviAppWhiteList = (MiviAppWhiteList) ((l) nVar.getValue()).fromJson((String) obj);
        } else if (obj instanceof Map) {
            String string = new JSONObject((Map) obj).toString();
            kotlin.jvm.internal.l.e(string, "toString(...)");
            miviAppWhiteList = (MiviAppWhiteList) ((l) nVar.getValue()).fromJson(string);
        } else {
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviAppWhiteList");
            miviAppWhiteList = (MiviAppWhiteList) obj;
        }
        MiviAppWhiteList miviAppWhiteList2 = null;
        if (miviAppWhiteList != null && (list = miviAppWhiteList.f18287a) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.l.a(((PackageName) next).f18304a, str)) {
                    break;
                }
            }
            PackageName packageName = (PackageName) next;
            if (packageName != null) {
                miviAppWhiteList2 = new MiviAppWhiteList(Bg.l.q(packageName), miviAppWhiteList.b);
            }
        }
        if (miviAppWhiteList2 == null) {
            return "";
        }
        LinkedHashMap linkedHashMapS = G.S(map);
        linkedHashMapS.put("miviAppWhiteList", miviAppWhiteList2);
        String json = F9.b.a().toJson(linkedHashMapS);
        kotlin.jvm.internal.l.c(json);
        return json;
    }

    public final Map<String, Object> b() {
        Map<String, Object> mapA;
        Application application = ((I9.c) this.f3329c.getValue()).f3735a;
        LinkedHashMap linkedHashMap = null;
        File file = application == null ? null : new File(application.getCacheDir(), B.g(-1898253120, "\uf4a4\uf4a5\uf4a2\uf4b5\uf4a7\uf49f\uf4ad\uf4a9\uf4b6\uf4a9\uf49f\uf4a9\uf4ae\uf4a6\uf4af\uf4ee\uf4aa\uf4b3\uf4af\uf4ae"));
        boolean zExists = file != null ? file.exists() : false;
        boolean zB = F9.b.b("pref_last_request_time_mivi");
        if (zB) {
            ((I9.b) this.b.getValue()).getClass();
            Log.d("CloudMivi4InfoDataSource", "getMiviInfo: start request MODULE_KEY > camera_app_mivi_v4_0", new Object[0]);
            D7.b.b("camera_app_mivi_v4_0");
        }
        if (this.e != null && !zExists && !zB) {
            return this.e;
        }
        synchronized (this.d) {
            try {
                if (zExists) {
                    mapA = ((I9.c) this.f3329c.getValue()).a();
                } else {
                    q qVarF = Z.a.f();
                    qVarF.f();
                    qVarF.p(System.currentTimeMillis(), "pref_last_request_time_mivi");
                    qVarF.b();
                    ((I9.b) this.b.getValue()).getClass();
                    mapA = I9.b.a();
                }
                MiviInfo4Entity miviInfo4EntityA = ((e) this.f3328a.getValue()).a();
                if (miviInfo4EntityA != null) {
                    linkedHashMap = new LinkedHashMap();
                    F9.b.c(linkedHashMap, "version", miviInfo4EntityA.f18290a);
                    F9.b.c(linkedHashMap, "cameraControllerInfo", miviInfo4EntityA.b);
                    F9.b.c(linkedHashMap, "miviPlatformInfo", miviInfo4EntityA.f18291c);
                    F9.b.c(linkedHashMap, "miviAppWhiteList", miviInfo4EntityA.d);
                    linkedHashMap.putAll(miviInfo4EntityA.e);
                }
                if (mapA != null && !mapA.isEmpty()) {
                    LinkedHashMap linkedHashMapS = G.S(mapA);
                    if (linkedHashMap != null) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            String str = (String) entry.getKey();
                            Object value = entry.getValue();
                            if (!linkedHashMapS.containsKey(str)) {
                                linkedHashMapS.put(str, value);
                            }
                        }
                    }
                    linkedHashMap = linkedHashMapS;
                }
                this.e = linkedHashMap;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return linkedHashMap;
    }
}
