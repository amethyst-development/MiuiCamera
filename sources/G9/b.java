package G9;

import P8.l;
import P8.q;
import P8.v;
import P8.y;
import We.n;
import Xe.F;
import Xe.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends l<Map<String, ? extends Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f3084a;
    public final n b;

    public b(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.f3084a = moshi;
        this.b = Ag.a.w(new a(this, 0));
    }

    public static Object a(Object obj) {
        if (obj instanceof Double) {
            Number number = (Number) obj;
            return number.doubleValue() % 1.0d == 0.0d ? Long.valueOf((long) number.doubleValue()) : obj;
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                return obj;
            }
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(m.y(iterable, 10));
            for (Object obj2 : iterable) {
                kotlin.jvm.internal.l.c(obj2);
                arrayList.add(a(obj2));
            }
            return arrayList;
        }
        Set<Map.Entry> setEntrySet = ((Map) obj).entrySet();
        int iH = F.H(m.y(setEntrySet, 10));
        if (iH < 16) {
            iH = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            kotlin.jvm.internal.l.d(key, "null cannot be cast to non-null type kotlin.String");
            Object value = entry.getValue();
            kotlin.jvm.internal.l.c(value);
            linkedHashMap.put((String) key, a(value));
        }
        return linkedHashMap;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // P8.l
    public final Map<String, ? extends Object> fromJson(q reader) throws IOException {
        kotlin.jvm.internal.l.f(reader, "reader");
        Object objP = reader.p();
        LinkedHashMap linkedHashMap = null;
        Map map = objP instanceof Map ? (Map) objP : null;
        if (map != null) {
            linkedHashMap = new LinkedHashMap(F.H(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), a(entry.getValue()));
            }
        }
        return linkedHashMap;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
    @Override // P8.l
    public final void toJson(v writer, Map<String, ? extends Object> map) throws IOException {
        Map<String, ? extends Object> map2 = map;
        kotlin.jvm.internal.l.f(writer, "writer");
        if (map2 == null) {
            return;
        }
        ((l) this.b.getValue()).toJson(writer, map2);
    }
}
