package Vg;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f9432a = new ConcurrentHashMap(16);

    public static final class a<T> {
    }

    public final <T> T a(Rg.d descriptor, a<T> aVar) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        Map map = (Map) this.f9432a.get(descriptor);
        Object obj = map != null ? map.get(aVar) : null;
        if (obj == null) {
            return null;
        }
        return (T) obj;
    }
}
