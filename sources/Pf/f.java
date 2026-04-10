package Pf;

import A3.C0671c2;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.Z;
import Eg.V;
import We.j;
import Xe.m;
import ag.C1195b;
import hg.C2718b;
import java.util.ArrayList;
import java.util.List;
import kg.i;
import kotlin.jvm.internal.Lambda;
import lf.l;
import rg.AbstractC3250C;
import rg.C3251D;
import rg.J;
import rg.Y;
import rg.a0;
import rg.d0;
import rg.f0;
import rg.h0;
import rg.i0;
import rg.n0;
import tg.C3393i;
import tg.EnumC3392h;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends i0 {
    public static final Pf.a d;
    public static final Pf.a e;
    public final C0671c2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f7945c;

    public static final class a extends Lambda implements l<sg.g, J> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC0752e f7946a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0752e interfaceC0752e, f fVar, J j10, Pf.a aVar) {
            super(1);
            this.f7946a = interfaceC0752e;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final J invoke(sg.g gVar) {
            C1195b c1195bF;
            sg.g kotlinTypeRefiner = gVar;
            kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
            InterfaceC0752e interfaceC0752e = this.f7946a;
            if (interfaceC0752e == null) {
                interfaceC0752e = null;
            }
            if (interfaceC0752e != null && (c1195bF = C2718b.f(interfaceC0752e)) != null) {
                kotlinTypeRefiner.d(c1195bF);
            }
            return null;
        }
    }

    static {
        n0 n0Var = n0.b;
        d = Pf.a.a(V.o(n0Var, false, true, null, 5), b.f7939c, false, null, null, 61);
        e = Pf.a.a(V.o(n0Var, false, true, null, 5), b.b, false, null, null, 61);
    }

    public f() {
        C0671c2 c0671c2 = new C0671c2();
        this.b = c0671c2;
        this.f7945c = new d0(c0671c2);
    }

    @Override // rg.i0
    public final f0 d(AbstractC3250C abstractC3250C) {
        return new h0(h(abstractC3250C, new Pf.a(n0.b, false, false, null, 62)));
    }

    public final j<J, Boolean> g(J j10, InterfaceC0752e interfaceC0752e, Pf.a aVar) {
        if (j10.D0().getParameters().isEmpty()) {
            return new j<>(j10, Boolean.FALSE);
        }
        if (yf.j.y(j10)) {
            f0 f0Var = j10.B0().get(0);
            int iB = f0Var.b();
            AbstractC3250C type = f0Var.getType();
            kotlin.jvm.internal.l.e(type, "componentTypeProjection.type");
            return new j<>(C3251D.e(j10.C0(), j10.D0(), Bg.l.q(new h0(iB, h(type, aVar))), j10.E0(), null), Boolean.FALSE);
        }
        if (Eg.J.f(j10)) {
            return new j<>(C3393i.c(EnumC3392h.ERROR_RAW_TYPE, j10.D0().toString()), Boolean.FALSE);
        }
        i iVarU = interfaceC0752e.U(this);
        kotlin.jvm.internal.l.e(iVarU, "declaration.getMemberScope(this)");
        Y yC0 = j10.C0();
        a0 a0VarI = interfaceC0752e.i();
        kotlin.jvm.internal.l.e(a0VarI, "declaration.typeConstructor");
        List<Z> parameters = interfaceC0752e.i().getParameters();
        kotlin.jvm.internal.l.e(parameters, "declaration.typeConstructor.parameters");
        List<Z> list = parameters;
        ArrayList arrayList = new ArrayList(m.y(list, 10));
        for (Z parameter : list) {
            kotlin.jvm.internal.l.e(parameter, "parameter");
            d0 d0Var = this.f7945c;
            arrayList.add(this.b.f(parameter, aVar, d0Var, d0Var.b(parameter, aVar)));
        }
        return new j<>(C3251D.g(yC0, a0VarI, arrayList, j10.E0(), iVarU, new a(interfaceC0752e, this, j10, aVar)), Boolean.TRUE);
    }

    public final AbstractC3250C h(AbstractC3250C abstractC3250C, Pf.a aVar) {
        InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
        if (interfaceC0755hC instanceof Z) {
            aVar.getClass();
            return h(this.f7945c.b((Z) interfaceC0755hC, Pf.a.a(aVar, null, true, null, null, 59)), aVar);
        }
        if (!(interfaceC0755hC instanceof InterfaceC0752e)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + interfaceC0755hC).toString());
        }
        InterfaceC0755h interfaceC0755hC2 = Ae.b.s(abstractC3250C).D0().c();
        if (interfaceC0755hC2 instanceof InterfaceC0752e) {
            j<J, Boolean> jVarG = g(Ae.b.q(abstractC3250C), (InterfaceC0752e) interfaceC0755hC, d);
            J j10 = jVarG.f9910a;
            boolean zBooleanValue = jVarG.b.booleanValue();
            j<J, Boolean> jVarG2 = g(Ae.b.s(abstractC3250C), (InterfaceC0752e) interfaceC0755hC2, e);
            J j11 = jVarG2.f9910a;
            return (zBooleanValue || jVarG2.b.booleanValue()) ? new h(j10, j11) : C3251D.c(j10, j11);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + interfaceC0755hC2 + "\" while for lower it's \"" + interfaceC0755hC + '\"').toString());
    }
}
