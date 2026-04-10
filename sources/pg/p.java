package pg;

import Bf.A;
import Bf.AbstractC0763p;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0759l;
import Bf.P;
import Bf.U;
import Bf.Z;
import Bf.a0;
import Bf.d0;
import Cf.h;
import Ef.AbstractC0803f;
import Ef.AbstractC0820x;
import Ef.C0802e;
import Ef.Q;
import Ef.V;
import Xe.w;
import ag.C1199f;
import ag.C1200g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kg.i;
import lg.C2917a;
import lg.InterfaceC2921e;
import lg.InterfaceC2922f;
import rg.AbstractC3250C;
import rg.J;
import rg.N;
import rg.k0;
import rg.m0;
import rg.o0;
import tg.C3390f;
import tg.C3393i;
import tg.EnumC3392h;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends AbstractC0803f implements k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qg.l f27566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Vf.q f27567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Xf.c f27568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Xf.g f27569k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Xf.h f27570l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Tf.m f27571m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Object f27572n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public J f27573o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public J f27574p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public List<? extends Z> f27575q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public J f27576r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(qg.l storageManager, InterfaceC0758k containingDeclaration, Cf.h hVar, C1199f c1199f, AbstractC0763p visibility, Vf.q proto, Xf.c nameResolver, Xf.g typeTable, Xf.h versionRequirementTable, Tf.m mVar) {
        super(containingDeclaration, hVar, c1199f, visibility);
        kotlin.jvm.internal.l.f(storageManager, "storageManager");
        kotlin.jvm.internal.l.f(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.f(visibility, "visibility");
        kotlin.jvm.internal.l.f(proto, "proto");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        kotlin.jvm.internal.l.f(versionRequirementTable, "versionRequirementTable");
        this.f27566h = storageManager;
        this.f27567i = proto;
        this.f27568j = nameResolver;
        this.f27569k = typeTable;
        this.f27570l = versionRequirementTable;
        this.f27571m = mVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(List<? extends Z> list, J underlyingType, J expandedType) {
        kg.i iVarC;
        InterfaceC0751d interfaceC0751dB;
        V v2;
        m0 m0Var;
        Q qH;
        List list2;
        V v10;
        int i10 = 1;
        int i11 = 0;
        kotlin.jvm.internal.l.f(underlyingType, "underlyingType");
        kotlin.jvm.internal.l.f(expandedType, "expandedType");
        this.f2341f = list;
        this.f27573o = underlyingType;
        this.f27574p = expandedType;
        this.f27575q = a0.b(this);
        InterfaceC0752e interfaceC0752eH = h();
        if (interfaceC0752eH == null || (iVarC = interfaceC0752eH.C()) == null) {
            iVarC = i.b.b;
        }
        C0802e c0802e = new C0802e(this, 0);
        C3390f c3390f = o0.f28029a;
        this.f27576r = C3393i.f(this) ? C3393i.c(EnumC3392h.UNABLE_TO_SUBSTITUTE_TYPE, toString()) : o0.m(i(), iVarC, c0802e);
        InterfaceC0752e interfaceC0752eH2 = h();
        List list3 = w.f10168a;
        if (interfaceC0752eH2 != null) {
            Collection<InterfaceC0751d> constructors = interfaceC0752eH2.getConstructors();
            kotlin.jvm.internal.l.e(constructors, "classDescriptor.constructors");
            ArrayList arrayList = new ArrayList();
            for (InterfaceC0751d it : constructors) {
                V.a aVar = V.f2314g0;
                kotlin.jvm.internal.l.e(it, "it");
                aVar.getClass();
                qg.l storageManager = this.f27566h;
                kotlin.jvm.internal.l.f(storageManager, "storageManager");
                m0 m0VarD = h() == null ? null : m0.d(W());
                if (m0VarD != null && (interfaceC0751dB = it.b(m0VarD)) != null) {
                    Cf.h annotations = it.getAnnotations();
                    InterfaceC0749b.a kind = it.getKind();
                    kotlin.jvm.internal.l.e(kind, "constructor.kind");
                    U source = getSource();
                    kotlin.jvm.internal.l.e(source, "typeAliasDescriptor.source");
                    m0 m0Var2 = m0VarD;
                    V v11 = new V(storageManager, this, interfaceC0751dB, null, annotations, kind, source);
                    List<d0> listE = it.e();
                    if (listE == null) {
                        AbstractC0820x.G(28);
                        throw null;
                    }
                    ArrayList arrayListE0 = AbstractC0820x.E0(v11, listE, m0Var2, false, false, null);
                    if (arrayListE0 == null) {
                        v10 = null;
                    } else {
                        J jC = N.c(Ae.b.q(interfaceC0751dB.getReturnType().G0()), m());
                        P pZ = it.Z();
                        h.a.C0016a c0016a = h.a.f1738a;
                        if (pZ != null) {
                            m0Var = m0Var2;
                            v2 = v11;
                            qH = dg.h.h(v2, m0Var.h(i10, pZ.getType()), c0016a);
                        } else {
                            v2 = v11;
                            m0Var = m0Var2;
                            qH = null;
                        }
                        InterfaceC0752e interfaceC0752eH3 = h();
                        if (interfaceC0752eH3 != null) {
                            List<P> listW0 = it.w0();
                            kotlin.jvm.internal.l.e(listW0, "constructor.contextReceiverParameters");
                            List<P> list4 = listW0;
                            ArrayList arrayList2 = new ArrayList(Xe.m.y(list4, 10));
                            int i12 = i11;
                            for (Object obj : list4) {
                                int i13 = i12 + 1;
                                if (i12 < 0) {
                                    Xe.m.E();
                                    throw null;
                                }
                                P p10 = (P) obj;
                                AbstractC3250C abstractC3250CH = m0Var.h(i10, p10.getType());
                                InterfaceC2922f value = p10.getValue();
                                kotlin.jvm.internal.l.d(value, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                                C2917a c2917a = new C2917a(interfaceC0752eH3, abstractC3250CH, ((InterfaceC2921e) value).a());
                                Cg.g gVar = C1200g.f10870a;
                                arrayList2.add(new Q(interfaceC0752eH3, c2917a, c0016a, C1199f.f("_context_receiver_" + i12)));
                                i12 = i13;
                                i10 = 1;
                            }
                            list2 = arrayList2;
                        } else {
                            list2 = list3;
                        }
                        v2.F0(qH, null, list2, n(), arrayListE0, jC, A.f1182a, this.e);
                        v10 = v2;
                    }
                }
                if (v10 != null) {
                    arrayList.add(v10);
                }
                i10 = 1;
                i11 = 0;
            }
            list3 = arrayList;
        }
        this.f27572n = list3;
    }

    @Override // Bf.Y
    public final J W() {
        J j10 = this.f27574p;
        if (j10 != null) {
            return j10;
        }
        kotlin.jvm.internal.l.n("expandedType");
        throw null;
    }

    @Override // pg.k
    public final Xf.c X() {
        throw null;
    }

    @Override // pg.k
    public final j Y() {
        return this.f27571m;
    }

    @Override // Bf.W
    public final InterfaceC0759l b(m0 substitutor) {
        kotlin.jvm.internal.l.f(substitutor, "substitutor");
        if (substitutor.f28023a.e()) {
            return this;
        }
        InterfaceC0758k containingDeclaration = d();
        kotlin.jvm.internal.l.e(containingDeclaration, "containingDeclaration");
        Cf.h annotations = getAnnotations();
        kotlin.jvm.internal.l.e(annotations, "annotations");
        C1199f name = getName();
        kotlin.jvm.internal.l.e(name, "name");
        p pVar = new p(this.f27566h, containingDeclaration, annotations, name, this.e, this.f27567i, this.f27568j, this.f27569k, this.f27570l, this.f27571m);
        pVar.B0(n(), k0.a(substitutor.h(1, u0())), k0.a(substitutor.h(1, W())));
        return pVar;
    }

    @Override // Bf.Y
    public final InterfaceC0752e h() {
        if (Eg.J.f(W())) {
            return null;
        }
        InterfaceC0755h interfaceC0755hC = W().D0().c();
        if (interfaceC0755hC instanceof InterfaceC0752e) {
            return (InterfaceC0752e) interfaceC0755hC;
        }
        return null;
    }

    @Override // Bf.InterfaceC0755h
    public final J m() {
        J j10 = this.f27576r;
        if (j10 != null) {
            return j10;
        }
        kotlin.jvm.internal.l.n("defaultTypeImpl");
        throw null;
    }

    @Override // Bf.Y
    public final J u0() {
        J j10 = this.f27573o;
        if (j10 != null) {
            return j10;
        }
        kotlin.jvm.internal.l.n("underlyingType");
        throw null;
    }

    @Override // pg.k
    public final Xf.g v() {
        throw null;
    }
}
