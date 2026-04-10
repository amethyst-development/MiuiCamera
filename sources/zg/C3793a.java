package zg;

import Ag.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import kg.i;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: zg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3793a {
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Collection<? extends T> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Collection<? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Collection<T> a(Collection<? extends T> collection, Collection<? extends T> collection2) {
        l.f(collection2, "collection");
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == 0) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    public static final f b(ArrayList arrayList) {
        f fVar = new f();
        for (Object obj : arrayList) {
            i iVar = (i) obj;
            if (iVar != null && iVar != i.b.b) {
                fVar.add(obj);
            }
        }
        return fVar;
    }
}
