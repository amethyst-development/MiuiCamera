package Eg;

import Eg.p0;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import bf.EnumC1371a;
import cf.AbstractC1444a;

/* JADX INFO: renamed from: Eg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0823a<T> extends u0 implements InterfaceC1188e<T>, F {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1191h f2443c;

    public AbstractC0823a(InterfaceC1191h interfaceC1191h, boolean z4) {
        super(z4);
        R((p0) interfaceC1191h.get(p0.a.f2475a));
        this.f2443c = interfaceC1191h.plus(this);
    }

    @Override // Eg.u0
    public final String G() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // Eg.u0
    public final void Q(C0857v c0857v) {
        E.a(this.f2443c, c0857v);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Eg.u0
    public final void Z(Object obj) {
        if (!(obj instanceof C0856u)) {
            i0(obj);
        } else {
            C0856u c0856u = (C0856u) obj;
            h0(c0856u.f2480a, C0856u.b.get(c0856u) != 0);
        }
    }

    @Override // af.InterfaceC1188e
    public final InterfaceC1191h getContext() {
        return this.f2443c;
    }

    @Override // Eg.F
    public final InterfaceC1191h getCoroutineContext() {
        return this.f2443c;
    }

    public void h0(Throwable th2, boolean z4) {
    }

    public void i0(T t10) {
    }

    public final void j0(H h10, AbstractC0823a abstractC0823a, lf.p pVar) {
        Object objMo1invoke;
        int iOrdinal = h10.ordinal();
        if (iOrdinal == 0) {
            try {
                Jg.g.a(Ae.b.m(Ae.b.i(abstractC0823a, this, pVar)), We.s.f9920a);
                return;
            } finally {
                resumeWith(We.l.a(th));
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                kotlin.jvm.internal.l.f(pVar, "<this>");
                Ae.b.m(Ae.b.i(abstractC0823a, this, pVar)).resumeWith(We.s.f9920a);
                return;
            }
            if (iOrdinal != 3) {
                throw new We.h();
            }
            try {
                InterfaceC1191h interfaceC1191h = this.f2443c;
                Object objC = Jg.A.c(interfaceC1191h, null);
                try {
                    if (pVar instanceof AbstractC1444a) {
                        kotlin.jvm.internal.H.d(2, pVar);
                        objMo1invoke = pVar.mo1invoke(abstractC0823a, this);
                    } else {
                        objMo1invoke = Ae.b.t(pVar, abstractC0823a, this);
                    }
                    Jg.A.a(interfaceC1191h, objC);
                    if (objMo1invoke != EnumC1371a.f11494a) {
                        resumeWith(objMo1invoke);
                    }
                } catch (Throwable th2) {
                    Jg.A.a(interfaceC1191h, objC);
                    throw th2;
                }
            } catch (Throwable th3) {
            }
        }
    }

    @Override // af.InterfaceC1188e
    public final void resumeWith(Object obj) {
        Throwable thA = We.k.a(obj);
        if (thA != null) {
            obj = new C0856u(thA, false);
        }
        Object objV = V(obj);
        if (objV == v0.b) {
            return;
        }
        C(objV);
    }
}
