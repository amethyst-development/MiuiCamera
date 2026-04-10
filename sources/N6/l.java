package N6;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements b7.k<Object, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J6.i f5652a;
    public final int b;

    public l(int i10, J6.i iVar) {
        this.f5652a = iVar;
        this.b = i10;
    }

    public static void a(int i10) {
        if (i10 != 1) {
            throw new IllegalArgumentException(K2.j.g(i10, "Can not deserialize Singleton container from ", " entries"));
        }
    }

    @Override // b7.k
    public final Object convert(Object obj) {
        if (obj == null) {
            return null;
        }
        switch (this.b) {
            case 1:
                Set set = (Set) obj;
                a(set.size());
                return Collections.singleton(set.iterator().next());
            case 2:
                List list = (List) obj;
                a(list.size());
                return Collections.singletonList(list.get(0));
            case 3:
                Map map = (Map) obj;
                a(map.size());
                Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
                return Collections.singletonMap(entry.getKey(), entry.getValue());
            case 4:
                return Collections.unmodifiableSet((Set) obj);
            case 5:
                return Collections.unmodifiableList((List) obj);
            case 6:
                return Collections.unmodifiableMap((Map) obj);
            case 7:
                return Collections.synchronizedSet((Set) obj);
            case 8:
                return Collections.synchronizedCollection((Collection) obj);
            case 9:
                return Collections.synchronizedList((List) obj);
            case 10:
                return Collections.synchronizedMap((Map) obj);
            default:
                return obj;
        }
    }

    @Override // b7.k
    public final J6.i getInputType() {
        return this.f5652a;
    }

    @Override // b7.k
    public final J6.i getOutputType() {
        return this.f5652a;
    }
}
