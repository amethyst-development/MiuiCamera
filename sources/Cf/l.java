package Cf;

import ag.C1196c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import rg.l0;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f1746a;
    public final l0 b;

    public l(h hVar, l0 l0Var) {
        this.f1746a = hVar;
        this.b = l0Var;
    }

    @Override // Cf.h
    public final c a(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        if (((Boolean) this.b.invoke(fqName)).booleanValue()) {
            return this.f1746a.a(fqName);
        }
        return null;
    }

    @Override // Cf.h
    public final boolean e(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        if (((Boolean) this.b.invoke(fqName)).booleanValue()) {
            return this.f1746a.e(fqName);
        }
        return false;
    }

    @Override // Cf.h
    public final boolean isEmpty() {
        h hVar = this.f1746a;
        if ((hVar instanceof Collection) && ((Collection) hVar).isEmpty()) {
            return false;
        }
        Iterator<c> it = hVar.iterator();
        while (it.hasNext()) {
            C1196c c1196cC = it.next().c();
            if (c1196cC != null && ((Boolean) this.b.invoke(c1196cC)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator<c> iterator() {
        ArrayList arrayList = new ArrayList();
        for (c cVar : this.f1746a) {
            C1196c c1196cC = cVar.c();
            if (c1196cC != null && ((Boolean) this.b.invoke(c1196cC)).booleanValue()) {
                arrayList.add(cVar);
            }
        }
        return arrayList.iterator();
    }
}
