package b7;

import J6.AbstractC0891a;
import R6.C1046h;
import java.util.Collections;
import java.util.Iterator;
import y6.InterfaceC3694r;

/* JADX INFO: renamed from: b7.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1354A extends R6.s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f11380g = 0;
    public final AbstractC0891a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R6.j f11381c;
    public final J6.w d;
    public final J6.x e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC3694r.b f11382f;

    public C1354A(AbstractC0891a abstractC0891a, R6.j jVar, J6.x xVar, J6.w wVar, InterfaceC3694r.b bVar) {
        this.b = abstractC0891a;
        this.f11381c = jVar;
        this.e = xVar;
        this.d = wVar == null ? J6.w.f4034i : wVar;
        this.f11382f = bVar;
    }

    @Override // R6.s
    public final J6.x getFullName() {
        return this.e;
    }

    @Override // R6.s
    public final J6.w getMetadata() {
        return this.d;
    }

    @Override // b7.u
    public final String getName() {
        return this.e.f4041a;
    }

    @Override // R6.s
    public final InterfaceC3694r.b h() {
        return this.f11382f;
    }

    @Override // R6.s
    public final R6.n m() {
        R6.j jVar = this.f11381c;
        if (jVar instanceof R6.n) {
            return (R6.n) jVar;
        }
        return null;
    }

    /* JADX DEBUG: Type inference failed for r0v4. Raw type applied. Possible types: java.util.Iterator<?>, java.util.Iterator<R6.n> */
    @Override // R6.s
    public final Iterator<R6.n> n() {
        R6.n nVarM = m();
        return nVarM == null ? i.f11434c : Collections.singleton(nVarM).iterator();
    }

    @Override // R6.s
    public final C1046h o() {
        R6.j jVar = this.f11381c;
        if (jVar instanceof C1046h) {
            return (C1046h) jVar;
        }
        return null;
    }

    @Override // R6.s
    public final R6.k p() {
        R6.j jVar = this.f11381c;
        if ((jVar instanceof R6.k) && ((R6.k) jVar).d.getParameterCount() == 0) {
            return (R6.k) jVar;
        }
        return null;
    }

    @Override // R6.s
    public final J6.i q() {
        R6.j jVar = this.f11381c;
        return jVar == null ? a7.o.o() : jVar.f();
    }

    @Override // R6.s
    public final Class<?> r() {
        R6.j jVar = this.f11381c;
        return jVar == null ? Object.class : jVar.e();
    }

    @Override // R6.s
    public final R6.k s() {
        R6.j jVar = this.f11381c;
        if ((jVar instanceof R6.k) && ((R6.k) jVar).d.getParameterCount() == 1) {
            return (R6.k) jVar;
        }
        return null;
    }

    @Override // R6.s
    public final J6.x t() {
        R6.j jVar;
        AbstractC0891a abstractC0891a = this.b;
        if (abstractC0891a == null || (jVar = this.f11381c) == null) {
            return null;
        }
        return abstractC0891a.d0(jVar);
    }

    @Override // R6.s
    public final boolean u() {
        return this.f11381c instanceof R6.n;
    }

    @Override // R6.s
    public final boolean v() {
        return this.f11381c instanceof C1046h;
    }

    @Override // R6.s
    public final boolean w(J6.x xVar) {
        return this.e.equals(xVar);
    }

    @Override // R6.s
    public final boolean x() {
        return s() != null;
    }

    @Override // R6.s
    public final boolean y() {
        return false;
    }

    @Override // R6.s
    public final boolean z() {
        return false;
    }
}
