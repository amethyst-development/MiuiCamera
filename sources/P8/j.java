package P8;

import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends h<Set<Object>, Object> {
    @Override // P8.l
    public final Object fromJson(q qVar) throws IOException {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        qVar.a();
        while (qVar.e()) {
            linkedHashSet.add(this.f7602a.fromJson(qVar));
        }
        qVar.c();
        return linkedHashSet;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // P8.l
    public final void toJson(v vVar, Object obj) throws IOException {
        vVar.a();
        Iterator it = ((Collection) obj).iterator();
        while (it.hasNext()) {
            this.f7602a.toJson(vVar, (T) it.next());
        }
        vVar.d();
    }
}
