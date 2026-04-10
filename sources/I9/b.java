package I9;

import We.k;
import We.l;
import com.android.camera.log.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import z9.C3766a;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:19:0x005d */
    public static Map a() {
        Object objA;
        C3766a.f30664a.getClass();
        if (!((Boolean) C3766a.e.getValue()).booleanValue()) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            b(linkedHashMap, "miviAppWhiteList");
            b(linkedHashMap, "miviPlatformInfo");
            b(linkedHashMap, "cameraControllerInfo");
            b(linkedHashMap, "miviInfoHal");
            objA = linkedHashMap;
        } catch (Throwable th2) {
            objA = l.a(th2);
        }
        Throwable thA = k.a(objA);
        if (thA != null) {
            C3766a.f30664a.getClass();
            if (!C3766a.b()) {
                thA = null;
            }
            Log.w("CloudMivi4InfoDataSource", "request cloud mivi info failed\n", thA);
        }
        boolean z4 = objA instanceof k.a;
        if (!z4) {
            Log.w("CloudMivi4InfoDataSource", "request cloud mivi info success", new Object[0]);
        }
        return (Map) (z4 ? null : objA);
    }

    public static void b(LinkedHashMap linkedHashMap, String str) {
        Map<String, ? extends Object> mapFromJson;
        String str2 = (String) D7.b.d("camera_app_mivi_v4_0", str, false);
        if (str2 == null || (mapFromJson = F9.b.a().fromJson(str2)) == null) {
            return;
        }
        linkedHashMap.putAll(mapFromJson);
    }
}
