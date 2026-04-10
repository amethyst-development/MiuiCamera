package Tg;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class j<K, V> extends m<K, V, Map<K, ? extends V>, LinkedHashMap<K, V>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f8692c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Pg.a vSerializer) {
        super(vSerializer);
        y yVar = y.f8714a;
        kotlin.jvm.internal.l.f(vSerializer, "vSerializer");
        v keyDesc = y.b;
        Rg.d valueDesc = vSerializer.getDescriptor();
        kotlin.jvm.internal.l.f(keyDesc, "keyDesc");
        kotlin.jvm.internal.l.f(valueDesc, "valueDesc");
        this.f8692c = new i(keyDesc, valueDesc);
    }

    @Override // Tg.a
    public final Object a() {
        return new LinkedHashMap();
    }

    @Override // Tg.a
    public final int b(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        kotlin.jvm.internal.l.f(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    @Override // Tg.a
    public final Iterator c(Object obj) {
        Map map = (Map) obj;
        kotlin.jvm.internal.l.f(map, "<this>");
        return map.entrySet().iterator();
    }

    @Override // Tg.a
    public final int d(Object obj) {
        Map map = (Map) obj;
        kotlin.jvm.internal.l.f(map, "<this>");
        return map.size();
    }

    @Override // Tg.a
    public final Object f(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        kotlin.jvm.internal.l.f(linkedHashMap, "<this>");
        return linkedHashMap;
    }

    @Override // Pg.a
    public final Rg.d getDescriptor() {
        return this.f8692c;
    }
}
