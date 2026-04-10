package Y6;

import J6.B;
import J6.C;
import Z6.AbstractC1133d;
import java.io.IOException;
import java.util.Set;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends AbstractC1133d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b7.t f10288l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public t(t tVar, j jVar, Object obj) {
        super(tVar, jVar, obj);
        this.f10288l = tVar.f10288l;
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, C c6) throws IOException {
        abstractC3745f.j(obj);
        if (this.f10456i != null) {
            p(obj, abstractC3745f, c6, false);
        } else if (this.f10454g == null) {
            t(obj, abstractC3745f, c6);
        } else {
            u(obj, abstractC3745f, c6);
            throw null;
        }
    }

    @Override // Z6.AbstractC1133d, J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, C c6, U6.h hVar) throws IOException {
        if (c6.f3931a.r(B.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS)) {
            c6.h(this.f10442a, "Unwrapped property requires use of type information: cannot serialize without disabling `SerializationFeature.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS`");
            throw null;
        }
        abstractC3745f.j(obj);
        if (this.f10456i != null) {
            o(obj, abstractC3745f, c6, hVar);
        } else if (this.f10454g == null) {
            t(obj, abstractC3745f, c6);
        } else {
            u(obj, abstractC3745f, c6);
            throw null;
        }
    }

    @Override // J6.n
    public final J6.n<Object> h(b7.t tVar) {
        return new t(this, tVar);
    }

    @Override // Z6.AbstractC1133d
    public final AbstractC1133d r() {
        return this;
    }

    public final String toString() {
        return "UnwrappingBeanSerializer for ".concat(this.f10442a.getName());
    }

    @Override // Z6.AbstractC1133d
    public final AbstractC1133d v(Set<String> set, Set<String> set2) {
        return new t(this, set, set2);
    }

    @Override // Z6.AbstractC1133d
    public final AbstractC1133d w(Object obj) {
        return new t(this, this.f10456i, obj);
    }

    @Override // Z6.AbstractC1133d
    public final AbstractC1133d x(j jVar) {
        return new t(this, jVar);
    }

    @Override // Z6.AbstractC1133d
    public final AbstractC1133d y(X6.c[] cVarArr, X6.c[] cVarArr2) {
        return new t(this, cVarArr, cVarArr2);
    }

    public t(t tVar, Set<String> set, Set<String> set2) {
        super(tVar, set, set2);
        this.f10288l = tVar.f10288l;
    }

    public t(t tVar, X6.c[] cVarArr, X6.c[] cVarArr2) {
        super(tVar, cVarArr, cVarArr2);
        this.f10288l = tVar.f10288l;
    }

    public t(t tVar, j jVar) {
        super(tVar, jVar, tVar.f10454g);
        this.f10288l = tVar.f10288l;
    }

    public t(AbstractC1133d abstractC1133d, b7.t tVar) {
        super(abstractC1133d, AbstractC1133d.s(abstractC1133d.d, tVar), AbstractC1133d.s(abstractC1133d.e, tVar));
        this.f10288l = tVar;
    }
}
