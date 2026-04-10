package N6;

import A.W;
import M6.u;
import java.io.IOException;
import java.util.Collection;
import java.util.Map;
import z6.AbstractC3748i;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends u.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f5653n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f5654o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final M6.u f5655p;

    public m(M6.u uVar, String str, M6.u uVar2, boolean z4) {
        super(uVar);
        this.f5653n = str;
        this.f5655p = uVar2;
        this.f5654o = z4;
    }

    @Override // M6.u.a
    public final M6.u D(M6.u uVar) {
        throw new IllegalStateException("Should never try to reset delegate");
    }

    @Override // M6.u
    public final void g(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        y(obj, this.f5178m.f(abstractC3748i, gVar));
    }

    @Override // M6.u
    public final Object h(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        return y(obj, f(abstractC3748i, gVar));
    }

    @Override // M6.u.a, M6.u
    public final void j(J6.f fVar) {
        this.f5178m.j(fVar);
        this.f5655p.j(fVar);
    }

    @Override // M6.u.a, M6.u
    public final void x(Object obj, Object obj2) throws IOException {
        y(obj, obj2);
    }

    @Override // M6.u.a, M6.u
    public final Object y(Object obj, Object obj2) throws IOException {
        if (obj2 != null) {
            boolean z4 = this.f5654o;
            M6.u uVar = this.f5655p;
            if (!z4) {
                uVar.x(obj2, obj);
            } else if (obj2 instanceof Object[]) {
                for (Object obj3 : (Object[]) obj2) {
                    if (obj3 != null) {
                        uVar.x(obj3, obj);
                    }
                }
            } else if (obj2 instanceof Collection) {
                for (Object obj4 : (Collection) obj2) {
                    if (obj4 != null) {
                        uVar.x(obj4, obj);
                    }
                }
            } else {
                if (!(obj2 instanceof Map)) {
                    StringBuilder sb2 = new StringBuilder("Unsupported container type (");
                    sb2.append(obj2.getClass().getName());
                    sb2.append(") when resolving reference '");
                    throw new IllegalStateException(W.h(sb2, this.f5653n, "'"));
                }
                for (Object obj5 : ((Map) obj2).values()) {
                    if (obj5 != null) {
                        uVar.x(obj5, obj);
                    }
                }
            }
        }
        return this.f5178m.y(obj, obj2);
    }
}
