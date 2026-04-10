package E9;

import D7.e;
import D7.i;
import We.k;
import We.l;
import Xe.x;
import com.android.camera.log.Log;
import java.util.Map;
import z9.C3766a;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements e {
    /* JADX DEBUG: Finally have unexpected throw blocks count: 0, expect 1 */
    @Override // D7.e
    public final void onRequestResult(i iVar) {
        Object objA;
        Map<String, ? extends Object> map;
        Map<String, ? extends Object> map2 = d.f2215a;
        if (map2 == null) {
            synchronized (d.class) {
                Object obj = null;
                try {
                    try {
                        String str = (String) D7.b.d("camera_feature", "featureConfig", true);
                        objA = str != null ? (Map) F9.b.a().fromJson(str) : null;
                    } catch (Throwable th2) {
                        objA = l.a(th2);
                    }
                    Throwable thA = k.a(objA);
                    if (thA != null) {
                        C3766a.f30664a.getClass();
                        if (!C3766a.b()) {
                            thA = null;
                        }
                        Log.e("CloudFeatureInfoDataSource", "get feature info failed\n", thA);
                    }
                    if (!(objA instanceof k.a)) {
                        obj = objA;
                    }
                    map = (Map) obj;
                    if (map != null) {
                        d.f2215a = map;
                    } else {
                        map = x.f10169a;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            map2 = map;
        }
        D9.c.b.putAll(map2);
    }
}
