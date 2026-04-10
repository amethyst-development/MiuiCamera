package Z6;

import J6.AbstractC0891a;
import J6.InterfaceC0893c;
import Y6.l;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.util.Objects;
import y6.InterfaceC3687k;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: renamed from: Z6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1131b<T> extends X6.h<T> implements X6.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J6.i f10446c;
    public final InterfaceC0893c d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f10447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U6.h f10448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J6.n<Object> f10449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Y6.l f10450i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1131b(Class<?> cls, J6.i iVar, boolean z4, U6.h hVar, J6.n<Object> nVar) {
        super(cls, 0);
        boolean z7 = false;
        this.f10446c = iVar;
        if (z4 || (iVar != null && Modifier.isFinal(iVar.f3983a.getModifiers()))) {
            z7 = true;
        }
        this.e = z7;
        this.f10448g = hVar;
        this.d = null;
        this.f10449h = nVar;
        this.f10450i = l.b.f10276a;
        this.f10447f = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    @Override // X6.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.n<Object> nVarG;
        J6.i iVar;
        Object objD;
        U6.h hVar = this.f10448g;
        U6.h hVarA = hVar != null ? hVar.a(interfaceC0893c) : hVar;
        if (interfaceC0893c != null) {
            AbstractC0891a abstractC0891aD = c6.f3931a.d();
            R6.j jVarA = interfaceC0893c.a();
            nVarG = (jVarA == null || (objD = abstractC0891aD.d(jVarA)) == null) ? null : c6.G(jVarA, objD);
        }
        InterfaceC3687k.d dVarK = Q.k(c6, interfaceC0893c, this.f10442a);
        Boolean boolB = dVarK != null ? dVarK.b(InterfaceC3687k.a.f30271c) : null;
        J6.n<Object> nVar = this.f10449h;
        if (nVarG == null) {
            nVarG = nVar;
        }
        J6.n<Object> nVarJ = Q.j(c6, interfaceC0893c, nVarG);
        if (nVarJ == null && (iVar = this.f10446c) != null && this.e && !iVar.A()) {
            nVarJ = c6.p(iVar, interfaceC0893c);
        }
        return (nVarJ == nVar && interfaceC0893c == this.d && hVar == hVarA && Objects.equals(this.f10447f, boolB)) ? this : r(interfaceC0893c, hVarA, nVarJ, boolB);
    }

    @Override // J6.n
    public final void g(T t10, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        H6.c cVarE = hVar.e(abstractC3745f, hVar.d(t10, EnumC3751l.START_ARRAY));
        abstractC3745f.j(t10);
        q(t10, abstractC3745f, c6);
        hVar.f(abstractC3745f, cVarE);
    }

    public final J6.n<Object> p(Y6.l lVar, J6.i iVar, J6.C c6) throws J6.k {
        l.d dVarA = lVar.a(iVar, c6, this.d);
        Y6.l lVar2 = dVarA.b;
        if (lVar != lVar2) {
            this.f10450i = lVar2;
        }
        return dVarA.f10278a;
    }

    public abstract void q(T t10, AbstractC3745f abstractC3745f, J6.C c6) throws IOException;

    public abstract AbstractC1131b<T> r(InterfaceC0893c interfaceC0893c, U6.h hVar, J6.n<?> nVar, Boolean bool);

    public AbstractC1131b(AbstractC1131b<?> abstractC1131b, InterfaceC0893c interfaceC0893c, U6.h hVar, J6.n<?> nVar, Boolean bool) {
        super(abstractC1131b.f10442a, 0);
        this.f10446c = abstractC1131b.f10446c;
        this.e = abstractC1131b.e;
        this.f10448g = hVar;
        this.d = interfaceC0893c;
        this.f10449h = nVar;
        this.f10450i = l.b.f10276a;
        this.f10447f = bool;
    }
}
