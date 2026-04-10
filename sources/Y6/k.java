package Y6;

import y6.AbstractC3670K;
import y6.AbstractC3672M;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends AbstractC3672M {
    public final X6.c b;

    public k(X6.c cVar, Class cls) {
        super(cls);
        this.b = cVar;
    }

    @Override // y6.AbstractC3672M, y6.AbstractC3670K
    public final boolean a(AbstractC3670K<?> abstractC3670K) {
        if (abstractC3670K.getClass() != k.class) {
            return false;
        }
        k kVar = (k) abstractC3670K;
        return kVar.f30258a == this.f30258a && kVar.b == this.b;
    }

    @Override // y6.AbstractC3670K
    public final AbstractC3670K<Object> b(Class<?> cls) {
        return cls == this.f30258a ? this : new k(this.b, cls);
    }

    @Override // y6.AbstractC3670K
    public final Object c(Object obj) {
        X6.c cVar = this.b;
        try {
            return cVar.h(obj);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            throw new IllegalStateException("Problem accessing property '" + cVar.f10048c.f1691a + "': " + e2.getMessage(), e2);
        }
    }

    @Override // y6.AbstractC3670K
    public final AbstractC3670K.a e(Object obj) {
        if (obj == null) {
            return null;
        }
        return new AbstractC3670K.a(k.class, this.f30258a, obj);
    }

    @Override // y6.AbstractC3670K
    public final AbstractC3670K f() {
        return this;
    }
}
