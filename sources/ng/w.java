package ng;

import Bf.EnumC0753f;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Bf.P;
import Bf.U;
import Bf.Z;
import Bf.d0;
import Cf.h;
import Ef.C0817u;
import Ef.O;
import Ef.Q;
import Xf.b;
import ag.C1196c;
import ag.C1199f;
import bg.AbstractC1383h;
import fg.AbstractC2610g;
import hg.C2718b;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import ng.AbstractC3044E;
import pg.C3161a;
import pg.C3163c;
import pg.C3164d;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f26893a;
    public final C3055f b;

    public static final class a extends Lambda implements InterfaceC2906a<List<? extends Cf.c>> {
        public final /* synthetic */ boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Vf.m f26895c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z4, Vf.m mVar) {
            super(0);
            this.b = z4;
            this.f26895c = mVar;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final List<? extends Cf.c> invoke() {
            List<? extends Cf.c> listS0;
            w wVar = w.this;
            AbstractC3044E abstractC3044EA = wVar.a(wVar.f26893a.f26873c);
            if (abstractC3044EA != null) {
                n nVar = wVar.f26893a;
                boolean z4 = this.b;
                Vf.m mVar = this.f26895c;
                listS0 = z4 ? Xe.u.s0(nVar.f26872a.e.h(abstractC3044EA, mVar)) : Xe.u.s0(nVar.f26872a.e.i(abstractC3044EA, mVar));
            } else {
                listS0 = null;
            }
            return listS0 == null ? Xe.w.f10168a : listS0;
        }
    }

    public w(n c6) {
        kotlin.jvm.internal.l.f(c6, "c");
        this.f26893a = c6;
        l lVar = c6.f26872a;
        this.b = new C3055f(lVar.b, lVar.f26862l);
    }

    public final AbstractC3044E a(InterfaceC0758k interfaceC0758k) {
        if (interfaceC0758k instanceof Bf.E) {
            C1196c c1196cC = ((Bf.E) interfaceC0758k).c();
            n nVar = this.f26893a;
            return new AbstractC3044E.b(c1196cC, nVar.b, nVar.d, nVar.f26875g);
        }
        if (interfaceC0758k instanceof C3164d) {
            return ((C3164d) interfaceC0758k).f27510x;
        }
        return null;
    }

    public final Cf.h b(AbstractC1383h.c cVar, int i10, EnumC3052c enumC3052c) {
        return !Xf.b.f10187c.c(i10).booleanValue() ? h.a.f1738a : new pg.r(this.f26893a.f26872a.f26854a, new v(this, cVar, enumC3052c));
    }

    public final Cf.h c(Vf.m mVar, boolean z4) {
        return !Xf.b.f10187c.c(mVar.d).booleanValue() ? h.a.f1738a : new pg.r(this.f26893a.f26872a.f26854a, new a(z4, mVar));
    }

    public final C3163c d(Vf.c cVar, boolean z4) {
        n nVar = this.f26893a;
        InterfaceC0758k interfaceC0758k = nVar.f26873c;
        kotlin.jvm.internal.l.d(interfaceC0758k, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        InterfaceC0752e interfaceC0752e = (InterfaceC0752e) interfaceC0758k;
        int i10 = cVar.d;
        EnumC3052c enumC3052c = EnumC3052c.f26842a;
        C3163c c3163c = new C3163c(interfaceC0752e, null, b(cVar, i10, enumC3052c), z4, InterfaceC0749b.a.f1208a, cVar, nVar.b, nVar.d, nVar.e, nVar.f26875g, null);
        n nVarA = nVar.a(c3163c, Xe.w.f10168a, nVar.b, nVar.d, nVar.e, nVar.f26874f);
        List<Vf.t> list = cVar.e;
        kotlin.jvm.internal.l.e(list, "proto.valueParameterList");
        c3163c.N0(nVarA.f26877i.g(list, cVar, enumC3052c), C3046G.a((Vf.w) Xf.b.d.c(cVar.d)));
        c3163c.K0(interfaceC0752e.m());
        c3163c.f2394r = interfaceC0752e.m0();
        c3163c.f2399x = !Xf.b.f10196n.c(cVar.d).booleanValue();
        return c3163c;
    }

    public final pg.o e(Vf.h proto) {
        int i10;
        AbstractC3250C abstractC3250CG;
        kotlin.jvm.internal.l.f(proto, "proto");
        if ((proto.f9206c & 1) == 1) {
            i10 = proto.d;
        } else {
            int i11 = proto.e;
            i10 = ((i11 >> 8) << 6) + (i11 & 63);
        }
        int i12 = i10;
        EnumC3052c enumC3052c = EnumC3052c.f26842a;
        Cf.h hVarB = b(proto, i12, enumC3052c);
        boolean zL = proto.l();
        h.a.C0016a c0016a = h.a.f1738a;
        n nVar = this.f26893a;
        Cf.h c3161a = (zL || (proto.f9206c & 64) == 64) ? new C3161a(nVar.f26872a.f26854a, new x(this, proto, enumC3052c)) : c0016a;
        C1196c c1196cG = C2718b.g(nVar.f26873c);
        int i13 = proto.f9207f;
        Xf.c cVar = nVar.b;
        Cf.h hVar = c3161a;
        pg.o oVar = new pg.o(nVar.f26873c, null, hVarB, Ag.a.s(cVar, proto.f9207f), C3046G.b((Vf.i) Xf.b.f10197o.c(i12)), proto, nVar.b, nVar.d, c1196cG.c(Ag.a.s(cVar, i13)).equals(C3047H.f26827a) ? Xf.h.b : nVar.e, nVar.f26875g, null);
        List<Vf.r> list = proto.f9210i;
        kotlin.jvm.internal.l.e(list, "proto.typeParameterList");
        n nVarA = nVar.a(oVar, list, nVar.b, nVar.d, nVar.e, nVar.f26874f);
        Xf.g typeTable = nVar.d;
        Vf.p pVarB = Xf.f.b(proto, typeTable);
        C3048I c3048i = nVarA.f26876h;
        Q qH = (pVarB == null || (abstractC3250CG = c3048i.g(pVarB)) == null) ? null : dg.h.h(oVar, abstractC3250CG, hVar);
        InterfaceC0758k interfaceC0758k = nVar.f26873c;
        InterfaceC0752e interfaceC0752e = interfaceC0758k instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0758k : null;
        P pS = interfaceC0752e != null ? interfaceC0752e.S() : null;
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        List<Vf.p> list2 = proto.f9213l;
        if (list2.isEmpty()) {
            list2 = null;
        }
        if (list2 == null) {
            List<Integer> contextReceiverTypeIdList = proto.f9214m;
            kotlin.jvm.internal.l.e(contextReceiverTypeIdList, "contextReceiverTypeIdList");
            List<Integer> list3 = contextReceiverTypeIdList;
            ArrayList arrayList = new ArrayList(Xe.m.y(list3, 10));
            for (Integer it : list3) {
                kotlin.jvm.internal.l.e(it, "it");
                arrayList.add(typeTable.a(it.intValue()));
            }
            list2 = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        int i14 = 0;
        for (Object obj : list2) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                Xe.m.E();
                throw null;
            }
            Q qB = dg.h.b(oVar, c3048i.g((Vf.p) obj), null, c0016a, i14);
            if (qB != null) {
                arrayList2.add(qB);
            }
            i14 = i15;
        }
        List<Z> listB = c3048i.b();
        List<Vf.t> list4 = proto.f9216o;
        kotlin.jvm.internal.l.e(list4, "proto.valueParameterList");
        oVar.P0(qH, pS, arrayList2, listB, nVarA.f26877i.g(list4, proto, enumC3052c), c3048i.g(Xf.f.c(proto, typeTable)), C3045F.a((Vf.j) Xf.b.e.c(i12)), C3046G.a((Vf.w) Xf.b.d.c(i12)), Xe.x.f10169a);
        oVar.f2389m = Xf.b.f10198p.c(i12).booleanValue();
        oVar.f2390n = Xf.b.f10199q.c(i12).booleanValue();
        oVar.f2391o = Xf.b.f10202t.c(i12).booleanValue();
        oVar.f2392p = Xf.b.f10200r.c(i12).booleanValue();
        oVar.f2393q = Xf.b.f10201s.c(i12).booleanValue();
        oVar.f2398w = Xf.b.f10203u.c(i12).booleanValue();
        oVar.f2394r = Xf.b.f10204v.c(i12).booleanValue();
        oVar.f2399x = !Xf.b.f10205w.c(i12).booleanValue();
        nVar.f26872a.f26863m.getClass();
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        return oVar;
    }

    public final pg.n f(Vf.m proto) {
        int i10;
        Vf.m mVar;
        Cf.h c3161a;
        n nVar;
        Vf.p pVarA;
        int i11;
        b.a aVar;
        b.a aVar2;
        b.a aVar3;
        b.C0139b c0139b;
        Vf.m mVar2;
        O o10;
        O o11;
        qg.j<AbstractC2610g<?>> jVar;
        Ef.P pD;
        w wVar;
        O oC;
        AbstractC3250C abstractC3250CG;
        kotlin.jvm.internal.l.f(proto, "proto");
        if ((proto.f9261c & 1) == 1) {
            i10 = proto.d;
        } else {
            int i12 = proto.e;
            i10 = ((i12 >> 8) << 6) + (i12 & 63);
        }
        int i13 = i10;
        n nVar2 = this.f26893a;
        pg.n nVar3 = new pg.n(nVar2.f26873c, null, b(proto, i13, EnumC3052c.b), C3045F.a((Vf.j) Xf.b.e.c(i13)), C3046G.a((Vf.w) Xf.b.d.c(i13)), Xf.b.f10206x.c(i13).booleanValue(), Ag.a.s(nVar2.b, proto.f9262f), C3046G.b((Vf.i) Xf.b.f10197o.c(i13)), Xf.b.f10175B.c(i13).booleanValue(), Xf.b.f10174A.c(i13).booleanValue(), Xf.b.f10177D.c(i13).booleanValue(), Xf.b.f10178E.c(i13).booleanValue(), Xf.b.f10179F.c(i13).booleanValue(), proto, nVar2.b, nVar2.d, nVar2.e, nVar2.f26875g);
        List<Vf.r> list = proto.f9265i;
        kotlin.jvm.internal.l.e(list, "proto.typeParameterList");
        n nVarA = nVar2.a(nVar3, list, nVar2.b, nVar2.d, nVar2.e, nVar2.f26874f);
        boolean zBooleanValue = Xf.b.f10207y.c(i13).booleanValue();
        h.a.C0016a c0016a = h.a.f1738a;
        EnumC3052c enumC3052c = EnumC3052c.f26843c;
        if (zBooleanValue && (proto.l() || (proto.f9261c & 64) == 64)) {
            qg.l lVar = nVar2.f26872a.f26854a;
            mVar = proto;
            c3161a = new C3161a(lVar, new x(this, mVar, enumC3052c));
        } else {
            mVar = proto;
            c3161a = c0016a;
        }
        Xf.g typeTable = nVar2.d;
        Vf.p pVarD = Xf.f.d(mVar, typeTable);
        C3048I c3048i = nVarA.f26876h;
        AbstractC3250C abstractC3250CG2 = c3048i.g(pVarD);
        List<Z> listB = c3048i.b();
        InterfaceC0758k interfaceC0758k = nVar2.f26873c;
        InterfaceC0752e interfaceC0752e = interfaceC0758k instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0758k : null;
        P pS = interfaceC0752e != null ? interfaceC0752e.S() : null;
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        if (proto.l()) {
            pVarA = mVar.f9266j;
            nVar = nVarA;
        } else {
            nVar = nVarA;
            pVarA = (mVar.f9261c & 64) == 64 ? typeTable.a(mVar.f9267k) : null;
        }
        Q qH = (pVarA == null || (abstractC3250CG = c3048i.g(pVarA)) == null) ? null : dg.h.h(nVar3, abstractC3250CG, c3161a);
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        List<Vf.p> list2 = mVar.f9268l;
        if (list2.isEmpty()) {
            list2 = null;
        }
        if (list2 == null) {
            List<Integer> contextReceiverTypeIdList = mVar.f9269m;
            kotlin.jvm.internal.l.e(contextReceiverTypeIdList, "contextReceiverTypeIdList");
            List<Integer> list3 = contextReceiverTypeIdList;
            ArrayList arrayList = new ArrayList(Xe.m.y(list3, 10));
            for (Integer it : list3) {
                kotlin.jvm.internal.l.e(it, "it");
                arrayList.add(typeTable.a(it.intValue()));
            }
            list2 = arrayList;
        }
        List<Vf.p> list4 = list2;
        ArrayList arrayList2 = new ArrayList(Xe.m.y(list4, 10));
        int i14 = 0;
        for (Object obj : list4) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                Xe.m.E();
                throw null;
            }
            arrayList2.add(dg.h.b(nVar3, c3048i.g((Vf.p) obj), null, c0016a, i14));
            i14 = i15;
        }
        nVar3.H0(abstractC3250CG2, listB, pS, qH, arrayList2);
        b.a aVar4 = Xf.b.f10187c;
        boolean zBooleanValue2 = aVar4.c(i13).booleanValue();
        b.C0139b c0139b2 = Xf.b.d;
        Vf.w wVar2 = (Vf.w) c0139b2.c(i13);
        b.C0139b c0139b3 = Xf.b.e;
        Vf.j jVar2 = (Vf.j) c0139b3.c(i13);
        if (wVar2 == null) {
            Xf.b.a(10);
            throw null;
        }
        if (jVar2 == null) {
            Xf.b.a(11);
            throw null;
        }
        int number = (zBooleanValue2 ? 1 << aVar4.f10210a : 0) | (jVar2.getNumber() << c0139b3.f10210a) | (wVar2.getNumber() << c0139b2.f10210a);
        b.a aVar5 = Xf.b.f10183J;
        aVar5.getClass();
        b.a aVar6 = Xf.b.f10184K;
        aVar6.getClass();
        b.a aVar7 = Xf.b.L;
        aVar7.getClass();
        U.a aVar8 = U.f1202v;
        if (zBooleanValue) {
            int i16 = (mVar.f9261c & 256) == 256 ? mVar.f9272p : number;
            boolean zBooleanValue3 = aVar5.c(i16).booleanValue();
            boolean zBooleanValue4 = aVar6.c(i16).booleanValue();
            boolean zBooleanValue5 = aVar7.c(i16).booleanValue();
            Cf.h hVarB = b(mVar, i16, enumC3052c);
            if (zBooleanValue3) {
                aVar2 = aVar6;
                aVar = aVar7;
                i11 = number;
                aVar3 = aVar5;
                c0139b = c0139b2;
                mVar2 = mVar;
                oC = new O(nVar3, hVarB, C3045F.a((Vf.j) c0139b3.c(i16)), C3046G.a((Vf.w) c0139b2.c(i16)), !zBooleanValue3, zBooleanValue4, zBooleanValue5, nVar3.getKind(), null, aVar8);
            } else {
                i11 = number;
                aVar = aVar7;
                aVar2 = aVar6;
                aVar3 = aVar5;
                c0139b = c0139b2;
                mVar2 = mVar;
                oC = dg.h.c(nVar3, hVarB);
            }
            oC.E0(nVar3.getReturnType());
            o10 = oC;
        } else {
            i11 = number;
            aVar = aVar7;
            aVar2 = aVar6;
            aVar3 = aVar5;
            c0139b = c0139b2;
            mVar2 = mVar;
            o10 = null;
        }
        if (Xf.b.f10208z.c(i13).booleanValue()) {
            int i17 = (mVar2.f9261c & 512) == 512 ? mVar2.f9273q : i11;
            boolean zBooleanValue6 = aVar3.c(i17).booleanValue();
            boolean zBooleanValue7 = aVar2.c(i17).booleanValue();
            boolean zBooleanValue8 = aVar.c(i17).booleanValue();
            EnumC3052c enumC3052c2 = EnumC3052c.d;
            Cf.h hVarB2 = b(mVar2, i17, enumC3052c2);
            if (zBooleanValue6) {
                pD = p;
                o11 = o10;
                Ef.P p10 = new Ef.P(nVar3, hVarB2, C3045F.a((Vf.j) c0139b3.c(i17)), C3046G.a((Vf.w) c0139b.c(i17)), !zBooleanValue6, zBooleanValue7, zBooleanValue8, nVar3.getKind(), null, aVar8);
                n nVar4 = nVar;
                d0 d0Var = (d0) Xe.u.j0(nVar4.a(pD, Xe.w.f10168a, nVar4.b, nVar4.d, nVar4.e, nVar4.f26874f).f26877i.g(Bg.l.q(mVar2.f9271o), mVar2, enumC3052c2));
                if (d0Var == null) {
                    Ef.P.G(6);
                    throw null;
                }
                pD.f2310m = d0Var;
                jVar = null;
            } else {
                o11 = o10;
                jVar = null;
                pD = dg.h.d(nVar3, hVarB2);
            }
        } else {
            o11 = o10;
            jVar = null;
            pD = null;
        }
        if (Xf.b.f10176C.c(i13).booleanValue()) {
            wVar = this;
            nVar3.B0(jVar, new z(wVar, mVar2, nVar3));
        } else {
            wVar = this;
        }
        InterfaceC0758k interfaceC0758k2 = nVar2.f26873c;
        InterfaceC0752e interfaceC0752e2 = interfaceC0758k2 instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0758k2 : null;
        if ((interfaceC0752e2 != null ? interfaceC0752e2.getKind() : null) == EnumC0753f.e) {
            nVar3.B0(null, new C3041B(wVar, mVar2, nVar3));
        }
        nVar3.F0(o11, pD, new C0817u(wVar.c(mVar2, false), nVar3), new C0817u(wVar.c(mVar2, true), nVar3));
        return nVar3;
    }

    public final List g(List list, AbstractC1383h.c cVar, EnumC3052c enumC3052c) {
        n nVar = this.f26893a;
        InterfaceC0758k interfaceC0758k = nVar.f26873c;
        kotlin.jvm.internal.l.d(interfaceC0758k, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        InterfaceC0748a interfaceC0748a = (InterfaceC0748a) interfaceC0758k;
        InterfaceC0758k interfaceC0758kD = interfaceC0748a.d();
        kotlin.jvm.internal.l.e(interfaceC0758kD, "callableDescriptor.containingDeclaration");
        AbstractC3044E abstractC3044EA = a(interfaceC0758kD);
        List list2 = list;
        ArrayList arrayList = new ArrayList(Xe.m.y(list2, 10));
        int i10 = 0;
        for (Object obj : list2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Xe.m.E();
                throw null;
            }
            Vf.t tVar = (Vf.t) obj;
            int i12 = (tVar.f9392c & 1) == 1 ? tVar.d : 0;
            Cf.h rVar = (abstractC3044EA == null || !Xf.b.f10187c.c(i12).booleanValue()) ? h.a.f1738a : new pg.r(nVar.f26872a.f26854a, new C3042C(this, abstractC3044EA, cVar, enumC3052c, i10, tVar));
            C1199f c1199fS = Ag.a.s(nVar.b, tVar.e);
            Xf.g typeTable = nVar.d;
            Vf.p pVarE = Xf.f.e(tVar, typeTable);
            C3048I c3048i = nVar.f26876h;
            AbstractC3250C abstractC3250CG = c3048i.g(pVarE);
            boolean zBooleanValue = Xf.b.f10180G.c(i12).booleanValue();
            boolean zBooleanValue2 = Xf.b.f10181H.c(i12).booleanValue();
            boolean zBooleanValue3 = Xf.b.f10182I.c(i12).booleanValue();
            kotlin.jvm.internal.l.f(typeTable, "typeTable");
            int i13 = tVar.f9392c;
            Vf.p pVarA = (i13 & 16) == 16 ? tVar.f9395h : (i13 & 32) == 32 ? typeTable.a(tVar.f9396i) : null;
            AbstractC3250C abstractC3250CG2 = pVarA != null ? c3048i.g(pVarA) : null;
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new Ef.Z(interfaceC0748a, null, i10, rVar, c1199fS, abstractC3250CG, zBooleanValue, zBooleanValue2, zBooleanValue3, abstractC3250CG2, U.f1202v));
            arrayList = arrayList2;
            i10 = i11;
        }
        return Xe.u.s0(arrayList);
    }
}
