package N6;

import y6.AbstractC3670K;
import y6.AbstractC3672M;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends AbstractC3672M {
    @Override // y6.AbstractC3670K
    public final AbstractC3670K<Object> b(Class<?> cls) {
        return cls == this.f30258a ? this : new w(cls);
    }

    @Override // y6.AbstractC3670K
    public final Object c(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // y6.AbstractC3670K
    public final AbstractC3670K.a e(Object obj) {
        if (obj == null) {
            return null;
        }
        return new AbstractC3670K.a(w.class, this.f30258a, obj);
    }

    @Override // y6.AbstractC3670K
    public final AbstractC3670K f() {
        return this;
    }
}
