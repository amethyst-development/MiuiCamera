package vf;

import Bf.InterfaceC0757j;
import Bf.InterfaceC0767u;
import Gf.d;
import Hf.C0873d;
import Uf.a;
import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import bg.AbstractC1383h;
import bg.C1385j;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import ig.C2776b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kg.b;
import kg.i;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import org.apache.xmlbeans.impl.common.NameUtil;
import sf.InterfaceC3334f;
import sf.InterfaceC3339k;
import vf.AbstractC3546p;
import vf.C3525Q;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends AbstractC3546p {
    public final Class<?> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3525Q.b<a> f29600c;

    public final class a extends AbstractC3546p.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ InterfaceC3339k<Object>[] f29601g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C3525Q.a f29602c;
        public final C3525Q.a d;
        public final C3525Q.b e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final C3525Q.b f29603f;

        /* JADX INFO: renamed from: vf.z$a$a, reason: collision with other inner class name */
        public static final class C0430a extends Lambda implements InterfaceC2906a<Gf.d> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ z f29604a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0430a(z zVar) {
                super(0);
                this.f29604a = zVar;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final Gf.d invoke() {
                return d.a.a(this.f29604a.b);
            }
        }

        public static final class b extends Lambda implements InterfaceC2906a<Collection<? extends AbstractC3536f<?>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ z f29605a;
            public final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(a aVar, z zVar) {
                super(0);
                this.f29605a = zVar;
                this.b = aVar;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final Collection<? extends AbstractC3536f<?>> invoke() {
                a aVar = this.b;
                aVar.getClass();
                InterfaceC3339k<Object> interfaceC3339k = a.f29601g[1];
                Object objInvoke = aVar.d.invoke();
                kotlin.jvm.internal.l.e(objInvoke, "<get-scope>(...)");
                AbstractC3546p.b bVar = AbstractC3546p.b.f29576a;
                return this.f29605a.m((kg.i) objInvoke, bVar);
            }
        }

        public static final class c extends Lambda implements InterfaceC2906a<We.o<? extends Zf.f, ? extends Vf.k, ? extends Zf.e>> {
            public c() {
                super(0);
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final We.o<? extends Zf.f, ? extends Vf.k, ? extends Zf.e> invoke() throws C1385j {
                Uf.a aVar;
                String[] strArr;
                String[] strArr2;
                a aVar2 = a.this;
                aVar2.getClass();
                InterfaceC3339k<Object> interfaceC3339k = a.f29601g[0];
                Gf.d dVar = (Gf.d) aVar2.f29602c.invoke();
                if (dVar == null || (aVar = dVar.b) == null || (strArr = aVar.f8795c) == null || (strArr2 = aVar.e) == null) {
                    return null;
                }
                We.j<Zf.f, Vf.k> jVarH = Zf.h.h(strArr, strArr2);
                return new We.o<>(jVarH.f9910a, jVarH.b, aVar.b);
            }
        }

        public static final class d extends Lambda implements InterfaceC2906a<Class<?>> {
            public final /* synthetic */ z b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(z zVar) {
                super(0);
                this.b = zVar;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
            @Override // lf.InterfaceC2906a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Class<?> invoke() {
                String str;
                Uf.a aVar;
                a aVar2 = a.this;
                aVar2.getClass();
                InterfaceC3339k<Object> interfaceC3339k = a.f29601g[0];
                Gf.d dVar = (Gf.d) aVar2.f29602c.invoke();
                if (dVar == null || (aVar = dVar.b) == null) {
                    str = null;
                } else if (aVar.f8794a == a.EnumC0112a.MULTIFILE_CLASS_PART) {
                    str = aVar.f8796f;
                }
                if (str == null || str.length() <= 0) {
                    return null;
                }
                return this.b.b.getClassLoader().loadClass(Cg.m.M(str, '/', NameUtil.PERIOD));
            }
        }

        public static final class e extends Lambda implements InterfaceC2906a<kg.i> {
            public e() {
                super(0);
            }

            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:0x00a5 */
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v15, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r4v7 */
            @Override // lf.InterfaceC2906a
            public final kg.i invoke() {
                ?? Q10;
                a aVar = a.this;
                aVar.getClass();
                InterfaceC3339k<Object> interfaceC3339k = a.f29601g[0];
                Gf.d dVar = (Gf.d) aVar.f29602c.invoke();
                if (dVar == null) {
                    return i.b.b;
                }
                InterfaceC3339k<Object> interfaceC3339k2 = AbstractC3546p.a.b[0];
                Object objInvoke = aVar.f29574a.invoke();
                kotlin.jvm.internal.l.e(objInvoke, "<get-moduleData>(...)");
                Gf.a aVar2 = ((Gf.h) objInvoke).b;
                ConcurrentHashMap<C1195b, kg.i> concurrentHashMap = aVar2.f3149c;
                Class<?> cls = dVar.f3151a;
                C1195b c1195bA = C0873d.a(cls);
                kg.i iVar = concurrentHashMap.get(c1195bA);
                if (iVar == null) {
                    C1196c c1196cG = C0873d.a(cls).g();
                    kotlin.jvm.internal.l.e(c1196cG, "fileClass.classId.packageFqName");
                    Uf.a aVar3 = dVar.b;
                    a.EnumC0112a enumC0112a = aVar3.f8794a;
                    a.EnumC0112a enumC0112a2 = a.EnumC0112a.MULTIFILE_CLASS;
                    Tf.k kVar = aVar2.f3148a;
                    if (enumC0112a == enumC0112a2) {
                        String[] strArr = enumC0112a == enumC0112a2 ? aVar3.f8795c : null;
                        List listB = strArr != null ? Jg.i.b(strArr) : null;
                        if (listB == null) {
                            listB = Xe.w.f10168a;
                        }
                        Q10 = new ArrayList();
                        Iterator it = listB.iterator();
                        while (it.hasNext()) {
                            Tf.r rVarA = Tf.q.a(aVar2.b, C1195b.j(new C1196c(C2776b.d((String) it.next()).f22780a.replace('/', NameUtil.PERIOD))), Ag.c.y(kVar.c().f26855c));
                            if (rVarA != null) {
                                Q10.add(rVarA);
                            }
                        }
                    } else {
                        Q10 = Bg.l.q(dVar);
                    }
                    Ef.r rVar = new Ef.r(kVar.c().b, c1196cG);
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = ((Iterable) Q10).iterator();
                    while (it2.hasNext()) {
                        pg.m mVarA = kVar.a(rVar, (Tf.r) it2.next());
                        if (mVarA != null) {
                            arrayList.add(mVarA);
                        }
                    }
                    kg.i iVarA = b.a.a("package " + c1196cG + " (" + dVar + ')', Xe.u.s0(arrayList));
                    kg.i iVarPutIfAbsent = concurrentHashMap.putIfAbsent(c1195bA, iVarA);
                    iVar = iVarPutIfAbsent == null ? iVarA : iVarPutIfAbsent;
                }
                kotlin.jvm.internal.l.e(iVar, "cache.getOrPut(fileClass…ileClass)\", scopes)\n    }");
                return iVar;
            }
        }

        static {
            kotlin.jvm.internal.E e2 = kotlin.jvm.internal.D.f23411a;
            f29601g = new InterfaceC3339k[]{e2.f(new kotlin.jvm.internal.v(e2.b(a.class), "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;")), e2.f(new kotlin.jvm.internal.v(e2.b(a.class), "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), e2.f(new kotlin.jvm.internal.v(e2.b(a.class), "multifileFacade", "getMultifileFacade()Ljava/lang/Class;")), e2.f(new kotlin.jvm.internal.v(e2.b(a.class), TtmlNode.TAG_METADATA, "getMetadata()Lkotlin/Triple;")), e2.f(new kotlin.jvm.internal.v(e2.b(a.class), "members", "getMembers()Ljava/util/Collection;"))};
        }

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(z zVar) {
            super(zVar);
            this.f29602c = C3525Q.a(null, new C0430a(zVar));
            this.d = C3525Q.a(null, new e());
            this.e = new C3525Q.b(new d(zVar));
            this.f29603f = new C3525Q.b(new c());
            C3525Q.a(null, new b(this, zVar));
        }
    }

    public static final class b extends Lambda implements InterfaceC2906a<a> {
        public b() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final a invoke() {
            return new a(z.this);
        }
    }

    public /* synthetic */ class c extends kotlin.jvm.internal.j implements lf.p<ng.w, Vf.m, Bf.M> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f29610a = new c(2);

        @Override // kotlin.jvm.internal.AbstractC2856d, sf.InterfaceC3331c
        public final String getName() {
            return "loadProperty";
        }

        @Override // kotlin.jvm.internal.AbstractC2856d
        public final InterfaceC3334f getOwner() {
            return kotlin.jvm.internal.D.f23411a.b(ng.w.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2856d
        public final String getSignature() {
            return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Bf.M mo1invoke(ng.w wVar, Vf.m mVar) {
            ng.w p02 = wVar;
            Vf.m p12 = mVar;
            kotlin.jvm.internal.l.f(p02, "p0");
            kotlin.jvm.internal.l.f(p12, "p1");
            return p02.f(p12);
        }
    }

    public z(Class<?> jClass) {
        kotlin.jvm.internal.l.f(jClass, "jClass");
        this.b = jClass;
        this.f29600c = new C3525Q.b<>(new b());
    }

    @Override // kotlin.jvm.internal.InterfaceC2857e
    public final Class<?> e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z) {
            if (kotlin.jvm.internal.l.a(this.b, ((z) obj).b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // vf.AbstractC3546p
    public final Collection<InterfaceC0757j> j() {
        return Xe.w.f10168a;
    }

    /* JADX DEBUG: Type inference failed for r2v7. Raw type applied. Possible types: java.util.Collection<? extends Bf.T>, java.util.Collection<Bf.u> */
    @Override // vf.AbstractC3546p
    public final Collection<InterfaceC0767u> k(C1199f c1199f) {
        a aVarInvoke = this.f29600c.invoke();
        aVarInvoke.getClass();
        InterfaceC3339k<Object> interfaceC3339k = a.f29601g[1];
        Object objInvoke = aVarInvoke.d.invoke();
        kotlin.jvm.internal.l.e(objInvoke, "<get-scope>(...)");
        return ((kg.i) objInvoke).g(c1199f, Jf.b.b);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: C */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: A */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: B */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // vf.AbstractC3546p
    public final Bf.M l(int i10) {
        a aVarInvoke = this.f29600c.invoke();
        aVarInvoke.getClass();
        InterfaceC3339k<Object> interfaceC3339k = a.f29601g[3];
        We.o oVar = (We.o) aVarInvoke.f29603f.invoke();
        if (oVar == null) {
            return null;
        }
        Zf.f fVar = (Zf.f) oVar.f9917a;
        Vf.k kVar = (Vf.k) oVar.b;
        Zf.e eVar = (Zf.e) oVar.f9918c;
        AbstractC1383h.e<Vf.k, List<Vf.m>> packageLocalVariable = Yf.a.f10340n;
        kotlin.jvm.internal.l.e(packageLocalVariable, "packageLocalVariable");
        Vf.m mVar = (Vf.m) Xf.e.b(kVar, packageLocalVariable, i10);
        if (mVar == null) {
            return null;
        }
        Vf.s sVar = kVar.f9241g;
        kotlin.jvm.internal.l.e(sVar, "packageProto.typeTable");
        return (Bf.M) X.f(this.b, mVar, fVar, new Xf.g(sVar), eVar, c.f29610a);
    }

    @Override // vf.AbstractC3546p
    public final Class<?> n() {
        a aVarInvoke = this.f29600c.invoke();
        aVarInvoke.getClass();
        InterfaceC3339k<Object> interfaceC3339k = a.f29601g[2];
        Class<?> cls = (Class) aVarInvoke.e.invoke();
        return cls == null ? this.b : cls;
    }

    @Override // vf.AbstractC3546p
    public final Collection<Bf.M> o(C1199f c1199f) {
        a aVarInvoke = this.f29600c.invoke();
        aVarInvoke.getClass();
        InterfaceC3339k<Object> interfaceC3339k = a.f29601g[1];
        Object objInvoke = aVarInvoke.d.invoke();
        kotlin.jvm.internal.l.e(objInvoke, "<get-scope>(...)");
        return ((kg.i) objInvoke).b(c1199f, Jf.b.b);
    }

    public final String toString() {
        return "file class " + C0873d.a(this.b).b();
    }
}
