package ng;

import A3.s2;
import Bf.C0766t;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.Y;
import Bf.Z;
import Cf.h;
import Vf.p;
import ag.C1195b;
import ag.C1196c;
import hg.C2718b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import pg.C3161a;
import rg.AbstractC3250C;
import rg.C3251D;
import rg.C3270q;
import rg.N;
import rg.O;
import rg.P;
import rg.X;
import rg.Y;
import rg.a0;
import rg.f0;
import rg.g0;
import rg.h0;
import rg.o0;
import sf.InterfaceC3334f;
import tg.C3393i;
import tg.EnumC3392h;
import zf.EnumC3790c;

/* JADX INFO: renamed from: ng.I, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3048I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f26828a;
    public final C3048I b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26829c;
    public final String d;
    public final qg.h e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qg.h f26830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f26831g;

    /* JADX INFO: renamed from: ng.I$a */
    public static final class a extends Lambda implements lf.l<Integer, InterfaceC0755h> {
        public a() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final InterfaceC0755h invoke(Integer num) {
            int iIntValue = num.intValue();
            n nVar = C3048I.this.f26828a;
            C1195b c1195bQ = Ag.a.q(nVar.b, iIntValue);
            boolean z4 = c1195bQ.f10862c;
            l lVar = nVar.f26872a;
            return z4 ? lVar.b(c1195bQ) : C0766t.b(lVar.b, c1195bQ);
        }
    }

    /* JADX INFO: renamed from: ng.I$b */
    public static final class b extends Lambda implements InterfaceC2906a<List<? extends Cf.c>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3048I f26833a;
        public final /* synthetic */ Vf.p b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Vf.p pVar, C3048I c3048i) {
            super(0);
            this.f26833a = c3048i;
            this.b = pVar;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final List<? extends Cf.c> invoke() {
            n nVar = this.f26833a.f26828a;
            return nVar.f26872a.e.d(this.b, nVar.b);
        }
    }

    /* JADX INFO: renamed from: ng.I$c */
    public static final class c extends Lambda implements lf.l<Integer, InterfaceC0755h> {
        public c() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final InterfaceC0755h invoke(Integer num) {
            int iIntValue = num.intValue();
            n nVar = C3048I.this.f26828a;
            C1195b c1195bQ = Ag.a.q(nVar.b, iIntValue);
            if (c1195bQ.f10862c) {
                return null;
            }
            Bf.B b = nVar.f26872a.b;
            kotlin.jvm.internal.l.f(b, "<this>");
            InterfaceC0755h interfaceC0755hB = C0766t.b(b, c1195bQ);
            if (interfaceC0755hB instanceof Y) {
                return (Y) interfaceC0755hB;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ng.I$d */
    public /* synthetic */ class d extends kotlin.jvm.internal.j implements lf.l<C1195b, C1195b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f26835a = new d(1);

        @Override // kotlin.jvm.internal.AbstractC2856d, sf.InterfaceC3331c
        public final String getName() {
            return "getOuterClassId";
        }

        @Override // kotlin.jvm.internal.AbstractC2856d
        public final InterfaceC3334f getOwner() {
            return kotlin.jvm.internal.D.f23411a.b(C1195b.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2856d
        public final String getSignature() {
            return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final C1195b invoke(C1195b c1195b) {
            C1195b p02 = c1195b;
            kotlin.jvm.internal.l.f(p02, "p0");
            return p02.f();
        }
    }

    /* JADX INFO: renamed from: ng.I$e */
    public static final class e extends Lambda implements lf.l<Vf.p, Vf.p> {
        public e() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Vf.p invoke(Vf.p pVar) {
            Vf.p it = pVar;
            kotlin.jvm.internal.l.f(it, "it");
            return Xf.f.a(it, C3048I.this.f26828a.d);
        }
    }

    /* JADX INFO: renamed from: ng.I$f */
    public static final class f extends Lambda implements lf.l<Vf.p, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f26837a = new f(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Integer invoke(Vf.p pVar) {
            Vf.p it = pVar;
            kotlin.jvm.internal.l.f(it, "it");
            return Integer.valueOf(it.d.size());
        }
    }

    public C3048I(n c6, C3048I c3048i, List<Vf.r> typeParameterProtos, String debugName, String str) {
        Map linkedHashMap;
        kotlin.jvm.internal.l.f(c6, "c");
        kotlin.jvm.internal.l.f(typeParameterProtos, "typeParameterProtos");
        kotlin.jvm.internal.l.f(debugName, "debugName");
        this.f26828a = c6;
        this.b = c3048i;
        this.f26829c = debugName;
        this.d = str;
        l lVar = c6.f26872a;
        this.e = lVar.f26854a.b(new a());
        this.f26830f = lVar.f26854a.b(new c());
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = Xe.x.f10169a;
        } else {
            linkedHashMap = new LinkedHashMap();
            int i10 = 0;
            for (Vf.r rVar : typeParameterProtos) {
                linkedHashMap.put(Integer.valueOf(rVar.d), new pg.q(this.f26828a, rVar, i10));
                i10++;
            }
        }
        this.f26831g = linkedHashMap;
    }

    public static rg.J a(rg.J j10, AbstractC3250C abstractC3250C) {
        yf.j jVarI = s2.i(j10);
        Cf.h annotations = j10.getAnnotations();
        AbstractC3250C abstractC3250CF = yf.f.f(j10);
        List<AbstractC3250C> listD = yf.f.d(j10);
        List listQ = Xe.u.Q(yf.f.g(j10));
        ArrayList arrayList = new ArrayList(Xe.m.y(listQ, 10));
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            arrayList.add(((f0) it.next()).getType());
        }
        return yf.f.b(jVarI, annotations, abstractC3250CF, listD, arrayList, abstractC3250C, true).H0(j10.E0());
    }

    public static final ArrayList e(Vf.p pVar, C3048I c3048i) {
        List<p.b> argumentList = pVar.d;
        kotlin.jvm.internal.l.e(argumentList, "argumentList");
        List<p.b> list = argumentList;
        Vf.p pVarA = Xf.f.a(pVar, c3048i.f26828a.d);
        Iterable iterableE = pVarA != null ? e(pVarA, c3048i) : null;
        if (iterableE == null) {
            iterableE = Xe.w.f10168a;
        }
        return Xe.u.h0(list, iterableE);
    }

    public static rg.Y f(List list, Cf.h hVar, a0 a0Var, InterfaceC0758k interfaceC0758k) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(Xe.m.y(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((X) it.next()).a(hVar));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Xe.q.H(arrayList2, (Iterable) it2.next());
        }
        rg.Y.b.getClass();
        return Y.a.c(arrayList2);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public static final InterfaceC0752e h(C3048I c3048i, Vf.p pVar, int i10) {
        C1195b c1195bQ = Ag.a.q(c3048i.f26828a.b, i10);
        Bg.y yVarI = Bg.w.I(Bg.q.B(c3048i.new e(), pVar), f.f26837a);
        ArrayList arrayList = new ArrayList();
        Iterator it = yVarI.f1277a.iterator();
        while (it.hasNext()) {
            arrayList.add(yVarI.b.invoke((T) it.next()));
        }
        int iC = Bg.w.C(Bg.q.B(d.f26835a, c1195bQ));
        while (arrayList.size() < iC) {
            arrayList.add(0);
        }
        return c3048i.f26828a.f26872a.f26862l.a(c1195bQ, arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public final List<Z> b() {
        return Xe.u.s0(this.f26831g.values());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public final Z c(int i10) {
        Z z4 = (Z) this.f26831g.get(Integer.valueOf(i10));
        if (z4 != null) {
            return z4;
        }
        C3048I c3048i = this.b;
        if (c3048i != null) {
            return c3048i.c(i10);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rg.J d(Vf.p proto, boolean z4) {
        a0 a0VarD;
        InterfaceC0755h interfaceC0755hH;
        Object next;
        Vf.p pVar;
        rg.J jE;
        rg.J jE2;
        f0 f0Var;
        AbstractC3250C type;
        Vf.p pVarA;
        int i10;
        g0 h0Var;
        kotlin.jvm.internal.l.f(proto, "proto");
        boolean zL = proto.l();
        n nVar = this.f26828a;
        if (zL) {
            if (Ag.a.q(nVar.b, proto.f9313i).f10862c) {
                nVar.f26872a.f26857g.getClass();
            }
        } else if ((proto.f9309c & 128) == 128) {
            if (Ag.a.q(nVar.b, proto.f9316l).f10862c) {
                nVar.f26872a.f26857g.getClass();
            }
        }
        if (proto.l()) {
            interfaceC0755hH = (InterfaceC0755h) this.e.invoke(Integer.valueOf(proto.f9313i));
            if (interfaceC0755hH == null) {
                interfaceC0755hH = h(this, proto, proto.f9313i);
            }
        } else {
            int i11 = proto.f9309c;
            if ((i11 & 32) == 32) {
                interfaceC0755hH = c(proto.f9314j);
                if (interfaceC0755hH == null) {
                    C3393i c3393i = C3393i.f28580a;
                    a0VarD = C3393i.d(EnumC3392h.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, String.valueOf(proto.f9314j), this.d);
                }
            } else if ((i11 & 64) == 64) {
                String string = nVar.b.getString(proto.f9315k);
                Iterator<T> it = b().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.l.a(((Z) next).getName().b(), string)) {
                        break;
                    }
                }
                Z z7 = (Z) next;
                if (z7 == null) {
                    C3393i c3393i2 = C3393i.f28580a;
                    a0VarD = C3393i.d(EnumC3392h.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, string, nVar.f26873c.toString());
                } else {
                    interfaceC0755hH = z7;
                }
            } else if ((i11 & 128) == 128) {
                interfaceC0755hH = (InterfaceC0755h) this.f26830f.invoke(Integer.valueOf(proto.f9316l));
                if (interfaceC0755hH == null) {
                    interfaceC0755hH = h(this, proto, proto.f9316l);
                }
            } else {
                C3393i c3393i3 = C3393i.f28580a;
                a0VarD = C3393i.d(EnumC3392h.UNKNOWN_TYPE, new String[0]);
            }
            if (!C3393i.f(a0VarD.c())) {
                C3393i c3393i4 = C3393i.f28580a;
                return C3393i.e(EnumC3392h.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR, Xe.w.f10168a, a0VarD, (String[]) Arrays.copyOf(new String[]{a0VarD.toString()}, 1));
            }
            C3161a c3161a = new C3161a(nVar.f26872a.f26854a, new b(proto, this));
            l lVar = nVar.f26872a;
            List<X> list = lVar.f26869s;
            InterfaceC0758k interfaceC0758k = nVar.f26873c;
            rg.Y yF = f(list, c3161a, a0VarD, interfaceC0758k);
            ArrayList arrayListE = e(proto, this);
            ArrayList arrayList = new ArrayList(Xe.m.y(arrayListE, 10));
            Iterator it2 = arrayListE.iterator();
            int i12 = 0;
            while (true) {
                boolean zHasNext = it2.hasNext();
                Xf.g typeTable = nVar.d;
                if (!zHasNext) {
                    List listS0 = Xe.u.s0(arrayList);
                    InterfaceC0755h interfaceC0755hC = a0VarD.c();
                    if (!z4 || !(interfaceC0755hC instanceof Bf.Y)) {
                        if (!Xf.b.f10186a.c(proto.f9321q).booleanValue()) {
                            pVar = null;
                            jE = C3251D.e(yF, a0VarD, listS0, proto.e, null);
                            if (Xf.b.b.c(proto.f9321q).booleanValue()) {
                                C3270q c3270qA = C3270q.a.a(jE, true);
                                if (c3270qA == null) {
                                    throw new IllegalStateException(("null DefinitelyNotNullType for '" + jE + '\'').toString());
                                }
                                jE = c3270qA;
                            }
                            kotlin.jvm.internal.l.f(typeTable, "typeTable");
                            int i13 = proto.f9309c;
                            if ((i13 & 1024) == 1024) {
                            }
                            if (pVarA != null) {
                            }
                            if (proto.l()) {
                            }
                            return jE;
                        }
                        boolean z10 = proto.e;
                        int size = a0VarD.getParameters().size() - listS0.size();
                        if (size != 0) {
                            if (size != 1) {
                                jE2 = null;
                            } else {
                                int size2 = listS0.size() - 1;
                                if (size2 >= 0) {
                                    a0 a0VarI = a0VarD.j().v(size2).i();
                                    kotlin.jvm.internal.l.e(a0VarI, "functionTypeConstructor.…on(arity).typeConstructor");
                                    jE2 = C3251D.e(yF, a0VarI, listS0, z10, null);
                                } else {
                                    jE2 = null;
                                }
                            }
                            if (jE2 != null) {
                                C3393i c3393i5 = C3393i.f28580a;
                                jE = C3393i.e(EnumC3392h.INCONSISTENT_SUSPEND_FUNCTION, listS0, a0VarD, new String[0]);
                            } else {
                                jE = jE2;
                            }
                        } else {
                            jE2 = C3251D.e(yF, a0VarD, listS0, z10, null);
                            InterfaceC0755h interfaceC0755hC2 = jE2.D0().c();
                            if ((interfaceC0755hC2 != null ? yf.f.e(interfaceC0755hC2) : null) == EnumC3790c.d && (f0Var = (f0) Xe.u.d0(yf.f.g(jE2))) != null && (type = f0Var.getType()) != null) {
                                InterfaceC0755h interfaceC0755hC3 = type.D0().c();
                                C1196c c1196cG = interfaceC0755hC3 != null ? C2718b.g(interfaceC0755hC3) : null;
                                if (type.B0().size() == 1 && (kotlin.jvm.internal.l.a(c1196cG, yf.m.f30445f) || kotlin.jvm.internal.l.a(c1196cG, C3049J.f26838a))) {
                                    AbstractC3250C type2 = ((f0) Xe.u.j0(type.B0())).getType();
                                    kotlin.jvm.internal.l.e(type2, "continuationArgumentType.arguments.single().type");
                                    InterfaceC0748a interfaceC0748a = interfaceC0758k instanceof InterfaceC0748a ? (InterfaceC0748a) interfaceC0758k : null;
                                    jE2 = kotlin.jvm.internal.l.a(interfaceC0748a != null ? C2718b.c(interfaceC0748a) : null, C3047H.f26827a) ? a(jE2, type2) : a(jE2, type2);
                                }
                            }
                            if (jE2 != null) {
                            }
                        }
                        kotlin.jvm.internal.l.f(typeTable, "typeTable");
                        int i132 = proto.f9309c;
                        pVarA = (i132 & 1024) == 1024 ? proto.f9319o : (i132 & 2048) == 2048 ? typeTable.a(proto.f9320p) : pVar;
                        if (pVarA != null) {
                            jE = N.c(jE, d(pVarA, false));
                        }
                        if (proto.l()) {
                            lVar.f26868r.a(Ag.a.q(nVar.b, proto.f9313i), jE);
                        }
                        return jE;
                    }
                    rg.J jB = C3251D.b((Bf.Y) interfaceC0755hC, listS0);
                    List<X> list2 = lVar.f26869s;
                    ArrayList arrayListE0 = Xe.u.e0(c3161a, jB.getAnnotations());
                    jE = jB.H0(o0.f(jB) || proto.e).J0(f(list2, arrayListE0.isEmpty() ? h.a.f1738a : new Cf.i(arrayListE0), a0VarD, interfaceC0758k));
                    pVar = null;
                    kotlin.jvm.internal.l.f(typeTable, "typeTable");
                    int i1322 = proto.f9309c;
                    if ((i1322 & 1024) == 1024) {
                    }
                    if (pVarA != null) {
                    }
                    if (proto.l()) {
                    }
                    return jE;
                }
                Object next2 = it2.next();
                int i14 = i12 + 1;
                if (i12 < 0) {
                    Xe.m.E();
                    throw null;
                }
                p.b bVar = (p.b) next2;
                List<Z> parameters = a0VarD.getParameters();
                kotlin.jvm.internal.l.e(parameters, "constructor.parameters");
                Z z11 = (Z) Xe.u.X(i12, parameters);
                p.b.c cVar = bVar.f9327c;
                if (cVar == p.b.c.STAR) {
                    h0Var = z11 == null ? new O(lVar.b.j()) : new P(z11);
                } else {
                    kotlin.jvm.internal.l.e(cVar, "typeArgumentProto.projection");
                    int iOrdinal = cVar.ordinal();
                    if (iOrdinal == 0) {
                        i10 = 2;
                    } else if (iOrdinal == 1) {
                        i10 = 3;
                    } else {
                        if (iOrdinal != 2) {
                            if (iOrdinal != 3) {
                                throw new We.h();
                            }
                            throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + cVar);
                        }
                        i10 = 1;
                    }
                    kotlin.jvm.internal.l.f(typeTable, "typeTable");
                    int i15 = bVar.b;
                    Vf.p pVarA2 = (i15 & 2) == 2 ? bVar.d : (i15 & 4) == 4 ? typeTable.a(bVar.e) : null;
                    h0Var = pVarA2 == null ? new h0(1, C3393i.c(EnumC3392h.NO_RECORDED_TYPE, bVar.toString())) : new h0(i10, g(pVarA2));
                }
                arrayList.add(h0Var);
                i12 = i14;
            }
        }
        a0VarD = interfaceC0755hH.i();
        kotlin.jvm.internal.l.e(a0VarD, "classifier.typeConstructor");
        if (!C3393i.f(a0VarD.c())) {
        }
    }

    public final AbstractC3250C g(Vf.p proto) {
        kotlin.jvm.internal.l.f(proto, "proto");
        if (!((proto.f9309c & 2) == 2)) {
            return d(proto, true);
        }
        n nVar = this.f26828a;
        String string = nVar.b.getString(proto.f9310f);
        rg.J jD = d(proto, true);
        Xf.g typeTable = nVar.d;
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        int i10 = proto.f9309c;
        Vf.p pVarA = (i10 & 4) == 4 ? proto.f9311g : (i10 & 8) == 8 ? typeTable.a(proto.f9312h) : null;
        kotlin.jvm.internal.l.c(pVarA);
        return nVar.f26872a.f26860j.a(proto, string, jD, d(pVarA, true));
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f26829c);
        C3048I c3048i = this.b;
        if (c3048i == null) {
            str = "";
        } else {
            str = ". Child of " + c3048i.f26829c;
        }
        sb2.append(str);
        return sb2.toString();
    }
}
