package Of;

import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Gf.d;
import Hf.C0873d;
import Of.b;
import Tf.p;
import Uf.a;
import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import ag.C1201h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kg.d;
import kg.i;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import ng.C3057h;
import org.apache.xmlbeans.impl.common.NameUtil;
import qg.c;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends y {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rf.t f6338n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final m f6339o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final qg.j<Set<String>> f6340p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final qg.h<a, InterfaceC0752e> f6341q;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1199f f6342a;
        public final Rf.g b;

        public a(C1199f name, Rf.g gVar) {
            kotlin.jvm.internal.l.f(name, "name");
            this.f6342a = name;
            this.b = gVar;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                if (kotlin.jvm.internal.l.a(this.f6342a, ((a) obj).f6342a)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f6342a.hashCode();
        }
    }

    public static abstract class b {

        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final InterfaceC0752e f6343a;

            public a(InterfaceC0752e interfaceC0752e) {
                this.f6343a = interfaceC0752e;
            }
        }

        /* JADX INFO: renamed from: Of.n$b$b, reason: collision with other inner class name */
        public static final class C0084b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0084b f6344a = new C0084b();
        }

        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f6345a = new c();
        }
    }

    public static final class c extends Lambda implements lf.l<a, InterfaceC0752e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n f6346a;
        public final /* synthetic */ Nf.g b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Nf.g gVar, n nVar) {
            super(1);
            this.f6346a = nVar;
            this.b = gVar;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final InterfaceC0752e invoke(a aVar) {
            p.a.b bVarA;
            b aVar2;
            Gf.d dVarA;
            a request = aVar;
            kotlin.jvm.internal.l.f(request, "request");
            n nVar = this.f6346a;
            C1195b c1195b = new C1195b(nVar.f6339o.e, request.f6342a);
            Nf.g gVar = this.b;
            Nf.c cVar = gVar.f5867a;
            Rf.g javaClass = request.b;
            if (javaClass != null) {
                Zf.e jvmMetadataVersion = n.v(nVar);
                Gf.e eVar = cVar.f5841c;
                eVar.getClass();
                kotlin.jvm.internal.l.f(javaClass, "javaClass");
                kotlin.jvm.internal.l.f(jvmMetadataVersion, "jvmMetadataVersion");
                Class clsP = Ti.b.p(eVar.f3152a, javaClass.c().b());
                bVarA = (clsP == null || (dVarA = d.a.a(clsP)) == null) ? null : new p.a.b(dVarA);
            } else {
                bVarA = cVar.f5841c.a(c1195b, n.v(nVar));
            }
            Gf.d dVar = bVarA != null ? bVarA.f8673a : null;
            C1195b c1195bA = dVar != null ? C0873d.a(dVar.f3151a) : null;
            if (c1195bA != null && (!c1195bA.b.e().d() || c1195bA.f10862c)) {
                return null;
            }
            if (dVar == null) {
                aVar2 = b.C0084b.f6344a;
            } else if (dVar.b.f8794a == a.EnumC0112a.CLASS) {
                Tf.k kVar = nVar.b.f5867a.d;
                kVar.getClass();
                C3057h c3057hF = kVar.f(dVar);
                InterfaceC0752e interfaceC0752eA = c3057hF == null ? null : kVar.c().f26870t.a(C0873d.a(dVar.f3151a), c3057hF);
                aVar2 = interfaceC0752eA != null ? new b.a(interfaceC0752eA) : b.C0084b.f6344a;
            } else {
                aVar2 = b.c.f6345a;
            }
            if (aVar2 instanceof b.a) {
                return ((b.a) aVar2).f6343a;
            }
            if (aVar2 instanceof b.c) {
                return null;
            }
            if (!(aVar2 instanceof b.C0084b)) {
                throw new We.h();
            }
            if (javaClass == null) {
                Af.m mVar = cVar.b;
                mVar.getClass();
                C1196c c1196cG = c1195b.g();
                kotlin.jvm.internal.l.e(c1196cG, "classId.packageFqName");
                String strM = Cg.m.M(c1195b.h().b(), NameUtil.PERIOD, '$');
                if (!c1196cG.d()) {
                    strM = c1196cG.b() + NameUtil.PERIOD + strM;
                }
                Class clsP2 = Ti.b.p((ClassLoader) mVar.b, strM);
                javaClass = clsP2 != null ? new Hf.r(clsP2) : null;
            }
            C1196c c1196cC = javaClass != null ? javaClass.c() : null;
            if (c1196cC == null || c1196cC.d()) {
                return null;
            }
            C1196c c1196cE = c1196cC.e();
            m mVar2 = nVar.f6339o;
            if (!kotlin.jvm.internal.l.a(c1196cE, mVar2.e)) {
                return null;
            }
            e eVar2 = new e(gVar, mVar2, javaClass, null);
            cVar.f5855s.getClass();
            return eVar2;
        }
    }

    public static final class d extends Lambda implements InterfaceC2906a<Set<? extends String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nf.g f6347a;
        public final /* synthetic */ n b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Nf.g gVar, n nVar) {
            super(0);
            this.f6347a = gVar;
            this.b = nVar;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Set<? extends String> invoke() {
            Nf.c cVar = this.f6347a.f5867a;
            C1196c packageFqName = this.b.f6339o.e;
            cVar.b.getClass();
            kotlin.jvm.internal.l.f(packageFqName, "packageFqName");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Nf.g gVar, Rf.t tVar, m ownerDescriptor) {
        super(gVar, null);
        kotlin.jvm.internal.l.f(ownerDescriptor, "ownerDescriptor");
        this.f6338n = tVar;
        this.f6339o = ownerDescriptor;
        qg.c cVar = gVar.f5867a.f5840a;
        d dVar = new d(gVar, this);
        cVar.getClass();
        this.f6340p = new c.f(cVar, dVar);
        this.f6341q = cVar.b(new c(gVar, this));
    }

    public static final Zf.e v(n nVar) {
        return Ag.c.y(nVar.b.f5867a.d.c().f26855c);
    }

    @Override // Of.o, kg.j, kg.i
    public final Collection b(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        return Xe.w.f10168a;
    }

    @Override // Of.o, kg.j, kg.l
    public final Collection<InterfaceC0758k> d(kg.d kindFilter, lf.l<? super C1199f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        d.a aVar = kg.d.f23346c;
        if (!kindFilter.a(kg.d.f23353l | kg.d.e)) {
            return Xe.w.f10168a;
        }
        Collection<InterfaceC0758k> collectionInvoke = this.d.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionInvoke) {
            InterfaceC0758k interfaceC0758k = (InterfaceC0758k) obj;
            if (interfaceC0758k instanceof InterfaceC0752e) {
                C1199f name = ((InterfaceC0752e) interfaceC0758k).getName();
                kotlin.jvm.internal.l.e(name, "it.name");
                if (nameFilter.invoke(name).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // kg.j, kg.l
    public final InterfaceC0755h e(C1199f name, Jf.b location) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        return w(name, null);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Of.o
    public final Set h(kg.d kindFilter, i.a.C0330a c0330a) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        if (!kindFilter.a(kg.d.e)) {
            return Xe.y.f10170a;
        }
        Set<String> setInvoke = this.f6340p.invoke();
        lf.l lVar = c0330a;
        if (setInvoke != null) {
            HashSet hashSet = new HashSet();
            Iterator<T> it = setInvoke.iterator();
            while (it.hasNext()) {
                hashSet.add(C1199f.f((String) it.next()));
            }
            return hashSet;
        }
        if (c0330a == null) {
            lVar = Ag.e.f974a;
        }
        this.f6338n.u(lVar);
        Xe.w<Rf.g> wVar = Xe.w.f10168a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Rf.g gVar : wVar) {
            gVar.getClass();
            C1199f name = gVar.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // Of.o
    public final Set i(kg.d kindFilter, i.a.C0330a c0330a) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        return Xe.y.f10170a;
    }

    @Override // Of.o
    public final Of.b k() {
        return b.a.f6275a;
    }

    @Override // Of.o
    public final void m(LinkedHashSet linkedHashSet, C1199f name) {
        kotlin.jvm.internal.l.f(name, "name");
    }

    @Override // Of.o
    public final Set o(kg.d kindFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        return Xe.y.f10170a;
    }

    @Override // Of.o
    public final InterfaceC0758k q() {
        return this.f6339o;
    }

    public final InterfaceC0752e w(C1199f name, Rf.g gVar) {
        C1199f c1199f = C1201h.f10871a;
        kotlin.jvm.internal.l.f(name, "name");
        String strB = name.b();
        kotlin.jvm.internal.l.e(strB, "name.asString()");
        if (strB.length() <= 0 || name.b) {
            return null;
        }
        Set<String> setInvoke = this.f6340p.invoke();
        if (gVar == null && setInvoke != null && !setInvoke.contains(name.b())) {
            return null;
        }
        return this.f6341q.invoke(new a(name, gVar));
    }
}
