package X6;

import J6.C;
import Z6.AbstractC1133d;
import b7.t;
import java.io.IOException;
import java.util.Set;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends AbstractC1133d {
    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, C c6) throws IOException {
        if (this.f10456i != null) {
            abstractC3745f.j(obj);
            p(obj, abstractC3745f, c6, true);
            return;
        }
        abstractC3745f.M(obj);
        if (this.f10454g != null) {
            u(obj, abstractC3745f, c6);
            throw null;
        }
        t(obj, abstractC3745f, c6);
        abstractC3745f.q();
    }

    @Override // J6.n
    public final J6.n<Object> h(t tVar) {
        return new Y6.t(this, tVar);
    }

    @Override // Z6.AbstractC1133d
    public final AbstractC1133d r() {
        return (this.f10456i == null && this.f10453f == null && this.f10454g == null) ? new Y6.b(this) : this;
    }

    public final String toString() {
        return "BeanSerializer for ".concat(this.f10442a.getName());
    }

    @Override // Z6.AbstractC1133d
    public final AbstractC1133d v(Set<String> set, Set<String> set2) {
        return new d(this, set, set2);
    }

    @Override // Z6.AbstractC1133d
    public final AbstractC1133d w(Object obj) {
        return new d(this, this.f10456i, obj);
    }

    @Override // Z6.AbstractC1133d
    public final AbstractC1133d x(Y6.j jVar) {
        return new d(this, jVar, this.f10454g);
    }

    @Override // Z6.AbstractC1133d
    public final AbstractC1133d y(c[] cVarArr, c[] cVarArr2) {
        return new d(this, cVarArr, cVarArr2);
    }
}
