package S0;

import A.C0555e3;
import L0.C0920l;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import g0.C2619b;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Map<Integer, List<FilterData<CloudFilterItem>>> f8349c = new HashMap();
    public static final Type d = new a().getType();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet<String> f8350a = new HashSet<>();

    public class a extends TypeToken<Map<Integer, List<FilterData<CloudFilterItem>>>> {
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f8351a = new i();
    }

    public static void a(ConcurrentHashMap concurrentHashMap) {
        for (Integer num : f8349c.keySet()) {
            f8349c.get(num).forEach(new C0920l(2, concurrentHashMap, num));
        }
    }

    public static final Map<Integer, List<FilterData<CloudFilterItem>>> b() {
        if (!f8349c.isEmpty()) {
            return f8349c;
        }
        C2619b c2619bJ = Z.a.j();
        if ("none".equals(c2619bJ.l("CLOUD_FILTER", "none"))) {
            return b;
        }
        if (f8349c.isEmpty()) {
            f8349c = (Map) C0555e3.c(c2619bJ.l("CLOUD_FILTER", C0555e3.f292a.toJson(b)), d);
        }
        Map<Integer, List<FilterData<CloudFilterItem>>> map = f8349c;
        return map == null ? b : map;
    }
}
