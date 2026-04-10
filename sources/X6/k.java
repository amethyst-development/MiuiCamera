package X6;

import J6.A;
import J6.AbstractC0891a;
import K6.f;
import y6.InterfaceC3694r;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f10071a;
    public final R6.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0891a f10072c;
    public Object d;
    public final InterfaceC3694r.b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f10073f;

    public k(A a10, R6.q qVar) {
        InterfaceC3694r.b bVarJ;
        this.f10071a = a10;
        this.b = qVar;
        InterfaceC3694r.b bVar = InterfaceC3694r.b.e;
        AbstractC0891a abstractC0891a = qVar.d;
        InterfaceC3694r.b bVarB = (abstractC0891a == null || (bVarJ = abstractC0891a.J(qVar.e)) == null) ? bVar : bVar.b(bVarJ);
        InterfaceC3694r.b bVar2 = a10.e(qVar.f3941a.f3983a).f4771a;
        InterfaceC3694r.b bVarB2 = bVarB.b(bVar2 != null ? bVar2 : bVar);
        this.e = a10.f4795g.b.b(bVarB2);
        this.f10073f = bVarB2.f30295a == InterfaceC3694r.a.e;
        this.f10072c = a10.d();
    }

    public final J6.i a(R6.j jVar, boolean z4, J6.i iVar) throws J6.k {
        AbstractC0891a abstractC0891a = this.f10072c;
        J6.i iVarR0 = abstractC0891a.r0(this.f10071a, jVar, iVar);
        if (iVarR0 != iVar) {
            Class<?> cls = iVarR0.f3983a;
            Class<?> cls2 = iVar.f3983a;
            if (!cls.isAssignableFrom(cls2) && !cls2.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Illegal concrete-type annotation for method '" + jVar.d() + "': class " + cls.getName() + " not a super-type of (declared) class " + cls2.getName());
            }
            iVar = iVarR0;
            z4 = true;
        }
        f.b bVarU = abstractC0891a.U(jVar);
        if (bVarU != null && bVarU != f.b.f4255c) {
            z4 = bVarU == f.b.b;
        }
        if (z4) {
            return iVar.R();
        }
        return null;
    }
}
