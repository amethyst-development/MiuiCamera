package R6;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Member;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends AbstractC1040b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient F f8232a;
    public final transient G1.l b;

    public j(F f10, G1.l lVar) {
        this.f8232a = f10;
        this.b = lVar;
    }

    @Override // R6.AbstractC1040b
    public final <A extends Annotation> A c(Class<A> cls) {
        G1.l lVar = this.b;
        if (lVar == null) {
            return null;
        }
        return (A) lVar.get(cls);
    }

    public final void g(boolean z4) {
        Member memberJ = j();
        if (memberJ != null) {
            b7.i.e(memberJ, z4);
        }
    }

    public abstract Class<?> h();

    public String i() {
        return h().getName() + "#" + d();
    }

    public abstract Member j();

    public abstract Object k(Object obj) throws UnsupportedOperationException, IllegalArgumentException;

    public final boolean l(Class<?> cls) {
        HashMap map;
        G1.l lVar = this.b;
        if (lVar == null || (map = (HashMap) lVar.b) == null) {
            return false;
        }
        return map.containsKey(cls);
    }

    public final boolean m(Class<? extends Annotation>[] clsArr) {
        G1.l lVar = this.b;
        if (lVar == null || ((HashMap) lVar.b) == null) {
            return false;
        }
        for (Class<? extends Annotation> cls : clsArr) {
            if (((HashMap) lVar.b).containsKey(cls)) {
                return true;
            }
        }
        return false;
    }

    public abstract AbstractC1040b n(G1.l lVar);
}
