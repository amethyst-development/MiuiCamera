package Of;

import A3.C0671c2;
import A3.s2;
import Bf.C0766t;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.U;
import Bf.Z;
import Bf.d0;
import Eg.V;
import Kf.B;
import Rf.InterfaceC1047a;
import Xe.G;
import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import cg.AbstractC1455c;
import fg.AbstractC2610g;
import fg.C2604a;
import fg.C2611h;
import fg.r;
import hg.C2718b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import qg.c;
import rg.AbstractC3250C;
import rg.J;
import rg.f0;
import rg.n0;
import sf.InterfaceC3339k;
import tg.C3393i;
import tg.EnumC3392h;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Cf.c, Mf.h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f6279i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nf.g f6280a;
    public final InterfaceC1047a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qg.j f6281c;
    public final qg.i d;
    public final Qf.a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qg.i f6282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6284h;

    public static final class a extends Lambda implements InterfaceC2906a<Map<C1199f, ? extends AbstractC2610g<?>>> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Map<C1199f, ? extends AbstractC2610g<?>> invoke() {
            d dVar = d.this;
            ArrayList<Rf.b> arrayListH = dVar.b.h();
            ArrayList arrayList = new ArrayList();
            for (Rf.b bVar : arrayListH) {
                C1199f name = bVar.getName();
                if (name == null) {
                    name = B.b;
                }
                AbstractC2610g<?> abstractC2610gD = dVar.d(bVar);
                We.j jVar = abstractC2610gD != null ? new We.j(name, abstractC2610gD) : null;
                if (jVar != null) {
                    arrayList.add(jVar);
                }
            }
            return G.P(arrayList);
        }
    }

    public static final class b extends Lambda implements InterfaceC2906a<C1196c> {
        public b() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final C1196c invoke() {
            return d.this.b.d().b();
        }
    }

    public static final class c extends Lambda implements InterfaceC2906a<J> {
        public c() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final J invoke() {
            d dVar = d.this;
            C1196c c1196cC = dVar.c();
            InterfaceC1047a interfaceC1047a = dVar.b;
            if (c1196cC == null) {
                return C3393i.c(EnumC3392h.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, interfaceC1047a.toString());
            }
            Nf.g gVar = dVar.f6280a;
            InterfaceC0752e interfaceC0752eB = Af.d.b(c1196cC, gVar.f5867a.f5851o.d);
            if (interfaceC0752eB == null) {
                Hf.r rVarI = interfaceC1047a.i();
                Nf.c cVar = gVar.f5867a;
                interfaceC0752eB = cVar.f5847k.h(rVarI);
                if (interfaceC0752eB == null) {
                    interfaceC0752eB = C0766t.c(cVar.f5851o, C1195b.j(c1196cC), cVar.d.c().f26862l);
                }
            }
            return interfaceC0752eB.m();
        }
    }

    static {
        E e = D.f23411a;
        f6279i = new InterfaceC3339k[]{e.f(new kotlin.jvm.internal.v(e.b(d.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), e.f(new kotlin.jvm.internal.v(e.b(d.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), e.f(new kotlin.jvm.internal.v(e.b(d.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    }

    public d(Nf.g c6, InterfaceC1047a javaAnnotation, boolean z4) {
        kotlin.jvm.internal.l.f(c6, "c");
        kotlin.jvm.internal.l.f(javaAnnotation, "javaAnnotation");
        this.f6280a = c6;
        this.b = javaAnnotation;
        Nf.c cVar = c6.f5867a;
        qg.c cVar2 = cVar.f5840a;
        b bVar = new b();
        cVar2.getClass();
        this.f6281c = new c.f(cVar2, bVar);
        this.d = cVar2.e(new c());
        this.e = cVar.f5846j.a(javaAnnotation);
        this.f6282f = cVar2.e(new a());
        this.f6283g = false;
        this.f6284h = z4;
    }

    @Override // Mf.h
    public final boolean a() {
        return this.f6283g;
    }

    @Override // Cf.c
    public final Map<C1199f, AbstractC2610g<?>> b() {
        return (Map) s2.k(this.f6282f, f6279i[2]);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Cf.c
    public final C1196c c() {
        InterfaceC3339k<Object> p10 = f6279i[0];
        qg.j jVar = this.f6281c;
        kotlin.jvm.internal.l.f(jVar, "<this>");
        kotlin.jvm.internal.l.f(p10, "p");
        return (C1196c) jVar.invoke();
    }

    public final AbstractC2610g<?> d(Rf.b bVar) {
        AbstractC3250C abstractC3250CH;
        if (bVar instanceof Rf.o) {
            return C2611h.f22163a.b(((Rf.o) bVar).getValue(), null);
        }
        if (bVar instanceof Rf.m) {
            Rf.m mVar = (Rf.m) bVar;
            return new fg.j(mVar.b(), mVar.c());
        }
        boolean z4 = bVar instanceof Rf.e;
        Nf.g gVar = this.f6280a;
        if (!z4) {
            if (bVar instanceof Rf.c) {
                return new C2604a(new d(gVar, ((Rf.c) bVar).getAnnotation(), false));
            }
            if (!(bVar instanceof Rf.h)) {
                return null;
            }
            AbstractC3250C abstractC3250CD = gVar.e.d(((Rf.h) bVar).a(), V.o(n0.b, false, false, null, 7));
            if (Eg.J.f(abstractC3250CD)) {
                return null;
            }
            AbstractC3250C type = abstractC3250CD;
            int i10 = 0;
            while (yf.j.y(type)) {
                type = ((f0) Xe.u.j0(type.B0())).getType();
                kotlin.jvm.internal.l.e(type, "type.arguments.single().type");
                i10++;
            }
            InterfaceC0755h interfaceC0755hC = type.D0().c();
            if (interfaceC0755hC instanceof InterfaceC0752e) {
                C1195b c1195bF = C2718b.f(interfaceC0755hC);
                return c1195bF == null ? new fg.r(new r.a.C0303a(abstractC3250CD)) : new fg.r(c1195bF, i10);
            }
            if (interfaceC0755hC instanceof Z) {
                return new fg.r(C1195b.j(m.a.f30481a.g()), 0);
            }
            return null;
        }
        Rf.e eVar = (Rf.e) bVar;
        C1199f name = eVar.getName();
        if (name == null) {
            name = B.b;
        }
        kotlin.jvm.internal.l.e(name, "argument.name ?: DEFAULT_ANNOTATION_MEMBER_NAME");
        ArrayList elements = eVar.getElements();
        J type2 = (J) s2.k(this.d, f6279i[1]);
        kotlin.jvm.internal.l.e(type2, "type");
        if (Eg.J.f(type2)) {
            return null;
        }
        InterfaceC0752e interfaceC0752eD = C2718b.d(this);
        kotlin.jvm.internal.l.c(interfaceC0752eD);
        d0 d0VarI = C0671c2.i(name, interfaceC0752eD);
        if (d0VarI == null || (abstractC3250CH = d0VarI.getType()) == null) {
            abstractC3250CH = gVar.f5867a.f5851o.d.h(C3393i.c(EnumC3392h.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]));
        }
        ArrayList arrayList = new ArrayList(Xe.m.y(elements, 10));
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            AbstractC2610g<?> abstractC2610gD = d((Rf.b) it.next());
            if (abstractC2610gD == null) {
                abstractC2610gD = new fg.t(null);
            }
            arrayList.add(abstractC2610gD);
        }
        return new fg.w(arrayList, abstractC3250CH);
    }

    @Override // Cf.c
    public final U getSource() {
        return this.e;
    }

    @Override // Cf.c
    public final AbstractC3250C getType() {
        return (J) s2.k(this.d, f6279i[1]);
    }

    public final String toString() {
        return AbstractC1455c.f11844a.x(this, null);
    }
}
