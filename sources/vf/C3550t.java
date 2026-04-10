package vf;

import A.C0535a3;
import Bf.C0764q;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.d0;
import Zf.d;
import ag.C1195b;
import ag.C1199f;
import cg.C1456d;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kf.C2850a;
import kotlin.jvm.internal.AbstractC2856d;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import lf.InterfaceC2907b;
import lf.InterfaceC2908c;
import lf.InterfaceC2909d;
import lf.InterfaceC2910e;
import lf.InterfaceC2911f;
import lf.InterfaceC2912g;
import lf.InterfaceC2913h;
import lf.InterfaceC2914i;
import lf.InterfaceC2915j;
import lf.InterfaceC2916k;
import org.apache.xmlbeans.impl.common.NameUtil;
import rg.AbstractC3250C;
import sf.InterfaceC3335g;
import sf.InterfaceC3338j;
import sf.InterfaceC3339k;
import vf.AbstractC3534d;
import vf.C3525Q;
import wf.C3602a;
import wf.g;

/* JADX INFO: renamed from: vf.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3550t extends AbstractC3536f<Object> implements kotlin.jvm.internal.i<Object>, InterfaceC3335g<Object>, InterfaceC2906a, lf.l, InterfaceC2907b, InterfaceC2908c, InterfaceC2909d, InterfaceC2910e, InterfaceC2911f, InterfaceC2912g, InterfaceC2913h, InterfaceC2914i, InterfaceC2915j, InterfaceC2916k, lf.p, lf.m, lf.n, lf.o, lf.q, lf.r, lf.s, lf.t, lf.u, lf.v, lf.w {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f29581l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC3546p f29582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f29583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f29584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3525Q.a f29585i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f29586j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f29587k;

    /* JADX INFO: renamed from: vf.t$a */
    public static final class a extends Lambda implements InterfaceC2906a<wf.f<? extends Executable>> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final wf.f<? extends Executable> invoke() throws ClassNotFoundException {
            Object objI;
            wf.g aVar;
            C1195b c1195b = C3529V.f29503a;
            C3550t c3550t = C3550t.this;
            AbstractC3534d abstractC3534dC = C3529V.c(c3550t.l());
            boolean z4 = abstractC3534dC instanceof AbstractC3534d.C0426d;
            C3602a.EnumC0438a enumC0438a = C3602a.EnumC0438a.b;
            AbstractC3546p abstractC3546p = c3550t.f29582f;
            if (z4) {
                if (c3550t.m()) {
                    Class<?> clsE = abstractC3546p.e();
                    List<InterfaceC3338j> parameters = c3550t.getParameters();
                    ArrayList arrayList = new ArrayList(Xe.m.y(parameters, 10));
                    Iterator<T> it = parameters.iterator();
                    while (it.hasNext()) {
                        String name = ((InterfaceC3338j) it.next()).getName();
                        kotlin.jvm.internal.l.c(name);
                        arrayList.add(name);
                    }
                    return new C3602a(clsE, arrayList, enumC0438a);
                }
                String desc = ((AbstractC3534d.C0426d) abstractC3534dC).f29519a.b;
                abstractC3546p.getClass();
                kotlin.jvm.internal.l.f(desc, "desc");
                objI = AbstractC3546p.s(abstractC3546p.e(), abstractC3546p.p(desc));
            } else if (abstractC3534dC instanceof AbstractC3534d.e) {
                d.b bVar = ((AbstractC3534d.e) abstractC3534dC).f29520a;
                objI = abstractC3546p.i(bVar.f10610a, bVar.b);
            } else if (abstractC3534dC instanceof AbstractC3534d.c) {
                objI = ((AbstractC3534d.c) abstractC3534dC).f29518a;
            } else {
                if (!(abstractC3534dC instanceof AbstractC3534d.b)) {
                    if (!(abstractC3534dC instanceof AbstractC3534d.a)) {
                        throw new We.h();
                    }
                    Class<?> clsE2 = abstractC3546p.e();
                    List<Method> list = ((AbstractC3534d.a) abstractC3534dC).f29514a;
                    List<Method> list2 = list;
                    ArrayList arrayList2 = new ArrayList(Xe.m.y(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((Method) it2.next()).getName());
                    }
                    return new C3602a(clsE2, arrayList2, enumC0438a, C3602a.b.f29924a, list);
                }
                objI = ((AbstractC3534d.b) abstractC3534dC).f29516a;
            }
            if (objI instanceof Constructor) {
                aVar = C3550t.o(c3550t, (Constructor) objI, c3550t.l(), false);
            } else {
                if (!(objI instanceof Method)) {
                    throw new C2850a("Could not compute caller for function: " + c3550t.l() + " (member = " + objI + ')');
                }
                Method method = (Method) objI;
                boolean zIsStatic = Modifier.isStatic(method.getModifiers());
                Object obj = c3550t.f29584h;
                aVar = !zIsStatic ? c3550t.n() ? new g.AbstractC0440g.a(method, bc.f.h(obj, c3550t.l())) : new g.AbstractC0440g.d(method) : c3550t.l().getAnnotations().a(X.f29505a) != null ? c3550t.n() ? new g.AbstractC0440g.b(method) : new g.AbstractC0440g.e(method) : c3550t.n() ? new g.AbstractC0440g.c(method, bc.f.h(obj, c3550t.l())) : new g.AbstractC0440g.f(method);
            }
            return bc.f.i(c3550t.l(), aVar, false);
        }
    }

    /* JADX INFO: renamed from: vf.t$b */
    public static final class b extends Lambda implements InterfaceC2906a<wf.f<? extends Executable>> {
        public b() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Removed duplicated region for block: B:43:0x016c  */
        @Override // lf.InterfaceC2906a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final wf.f<? extends Executable> invoke() {
            GenericDeclaration genericDeclarationS;
            wf.g gVarO;
            wf.g cVar;
            C1195b c1195b = C3529V.f29503a;
            C3550t c3550t = C3550t.this;
            AbstractC3534d abstractC3534dC = C3529V.c(c3550t.l());
            boolean z4 = abstractC3534dC instanceof AbstractC3534d.e;
            AbstractC3546p abstractC3546p = c3550t.f29582f;
            if (z4) {
                d.b bVar = ((AbstractC3534d.e) abstractC3534dC).f29520a;
                String name = bVar.f10610a;
                Member memberA = c3550t.i().a();
                kotlin.jvm.internal.l.c(memberA);
                boolean zIsStatic = Modifier.isStatic(memberA.getModifiers());
                boolean z7 = !zIsStatic;
                abstractC3546p.getClass();
                kotlin.jvm.internal.l.f(name, "name");
                String desc = bVar.b;
                kotlin.jvm.internal.l.f(desc, "desc");
                if (name.equals("<init>")) {
                    genericDeclarationS = null;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (!zIsStatic) {
                        arrayList.add(abstractC3546p.e());
                    }
                    abstractC3546p.g(arrayList, desc, false);
                    genericDeclarationS = AbstractC3546p.q(abstractC3546p.n(), name.concat("$default"), (Class[]) arrayList.toArray(new Class[0]), abstractC3546p.r(Cg.p.V(desc, ')', 0, false, 6) + 1, desc.length(), desc), z7);
                }
            } else {
                boolean z10 = abstractC3534dC instanceof AbstractC3534d.C0426d;
                C3602a.EnumC0438a enumC0438a = C3602a.EnumC0438a.f29922a;
                if (!z10) {
                    if (abstractC3534dC instanceof AbstractC3534d.a) {
                        Class<?> clsE = abstractC3546p.e();
                        List<Method> list = ((AbstractC3534d.a) abstractC3534dC).f29514a;
                        List<Method> list2 = list;
                        ArrayList arrayList2 = new ArrayList(Xe.m.y(list2, 10));
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((Method) it.next()).getName());
                        }
                        return new C3602a(clsE, arrayList2, enumC0438a, C3602a.b.f29924a, list);
                    }
                    genericDeclarationS = null;
                } else {
                    if (c3550t.m()) {
                        Class<?> clsE2 = abstractC3546p.e();
                        List<InterfaceC3338j> parameters = c3550t.getParameters();
                        ArrayList arrayList3 = new ArrayList(Xe.m.y(parameters, 10));
                        Iterator<T> it2 = parameters.iterator();
                        while (it2.hasNext()) {
                            String name2 = ((InterfaceC3338j) it2.next()).getName();
                            kotlin.jvm.internal.l.c(name2);
                            arrayList3.add(name2);
                        }
                        return new C3602a(clsE2, arrayList3, enumC0438a);
                    }
                    String desc2 = ((AbstractC3534d.C0426d) abstractC3534dC).f29519a.b;
                    abstractC3546p.getClass();
                    kotlin.jvm.internal.l.f(desc2, "desc");
                    Class<?> clsE3 = abstractC3546p.e();
                    ArrayList arrayList4 = new ArrayList();
                    abstractC3546p.g(arrayList4, desc2, true);
                    We.s sVar = We.s.f9920a;
                    genericDeclarationS = AbstractC3546p.s(clsE3, arrayList4);
                }
            }
            if (genericDeclarationS instanceof Constructor) {
                gVarO = C3550t.o(c3550t, (Constructor) genericDeclarationS, c3550t.l(), true);
            } else if (!(genericDeclarationS instanceof Method)) {
                gVarO = null;
            } else if (c3550t.l().getAnnotations().a(X.f29505a) != null) {
                InterfaceC0758k interfaceC0758kD = c3550t.l().d();
                kotlin.jvm.internal.l.d(interfaceC0758kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                if (((InterfaceC0752e) interfaceC0758kD).g0()) {
                    Method method = (Method) genericDeclarationS;
                    cVar = c3550t.n() ? new g.AbstractC0440g.c(method, bc.f.h(c3550t.f29584h, c3550t.l())) : new g.AbstractC0440g.f(method);
                } else {
                    Method method2 = (Method) genericDeclarationS;
                    cVar = c3550t.n() ? new g.AbstractC0440g.b(method2) : new g.AbstractC0440g.e(method2);
                }
                gVarO = cVar;
            }
            return gVarO != null ? bc.f.i(c3550t.l(), gVarO, true) : null;
        }
    }

    /* JADX INFO: renamed from: vf.t$c */
    public static final class c extends Lambda implements InterfaceC2906a<InterfaceC0767u> {
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.b = str;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final InterfaceC0767u invoke() {
            C3550t c3550t = C3550t.this;
            AbstractC3546p abstractC3546p = c3550t.f29582f;
            abstractC3546p.getClass();
            String str = this.b;
            String signature = c3550t.f29583g;
            kotlin.jvm.internal.l.f(signature, "signature");
            Collection<InterfaceC0767u> collectionS0 = str.equals("<init>") ? Xe.u.s0(abstractC3546p.j()) : abstractC3546p.k(C1199f.f(str));
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionS0) {
                if (kotlin.jvm.internal.l.a(C3529V.c((InterfaceC0767u) obj).a(), signature)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() == 1) {
                return (InterfaceC0767u) Xe.u.j0(arrayList);
            }
            String strA0 = Xe.u.a0(collectionS0, "\n", null, null, C3547q.f29578a, 30);
            StringBuilder sbG = A.P.g("Function '", str, "' (JVM signature: ", signature, ") not resolved in ");
            sbG.append(abstractC3546p);
            sbG.append(NameUtil.COLON);
            sbG.append(strA0.length() == 0 ? " no members found" : "\n".concat(strA0));
            throw new C2850a(sbG.toString());
        }
    }

    static {
        kotlin.jvm.internal.E e = kotlin.jvm.internal.D.f23411a;
        f29581l = new InterfaceC3339k[]{e.f(new kotlin.jvm.internal.v(e.b(C3550t.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"))};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C3550t(AbstractC3546p abstractC3546p, String str, String str2, InterfaceC0767u interfaceC0767u, Object obj) {
        this.f29582f = abstractC3546p;
        this.f29583g = str2;
        this.f29584h = obj;
        this.f29585i = C3525Q.a(interfaceC0767u, new c(str));
        We.g gVar = We.g.b;
        this.f29586j = Ag.a.v(gVar, new a());
        this.f29587k = Ag.a.v(gVar, new b());
    }

    public static final wf.g o(C3550t c3550t, Constructor constructor, InterfaceC0767u interfaceC0767u, boolean z4) {
        Class<?> cls = null;
        if (!z4) {
            c3550t.getClass();
            InterfaceC0751d interfaceC0751d = interfaceC0767u instanceof InterfaceC0751d ? (InterfaceC0751d) interfaceC0767u : null;
            if (interfaceC0751d != null && !C0764q.e(interfaceC0751d.getVisibility())) {
                InterfaceC0752e interfaceC0752eE = interfaceC0751d.E();
                kotlin.jvm.internal.l.e(interfaceC0752eE, "constructorDescriptor.constructedClass");
                if (!dg.k.b(interfaceC0752eE) && !dg.i.q(interfaceC0751d.E())) {
                    List<d0> listE = interfaceC0751d.e();
                    kotlin.jvm.internal.l.e(listE, "constructorDescriptor.valueParameters");
                    List<d0> list = listE;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            AbstractC3250C type = ((d0) it.next()).getType();
                            kotlin.jvm.internal.l.e(type, "it.type");
                            if (Eh.a.h(type)) {
                                if (c3550t.n()) {
                                    return new g.a(constructor, bc.f.h(c3550t.f29584h, c3550t.l()));
                                }
                                kotlin.jvm.internal.l.f(constructor, "constructor");
                                Class declaringClass = constructor.getDeclaringClass();
                                kotlin.jvm.internal.l.e(declaringClass, "constructor.declaringClass");
                                Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                                kotlin.jvm.internal.l.e(genericParameterTypes, "constructor.genericParameterTypes");
                                return new g.b(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : Jg.i.h(0, genericParameterTypes.length - 1, genericParameterTypes)));
                            }
                        }
                    }
                }
            }
        }
        if (c3550t.n()) {
            return new g.c(constructor, bc.f.h(c3550t.f29584h, c3550t.l()));
        }
        kotlin.jvm.internal.l.f(constructor, "constructor");
        Class declaringClass2 = constructor.getDeclaringClass();
        kotlin.jvm.internal.l.e(declaringClass2, "constructor.declaringClass");
        Class declaringClass3 = constructor.getDeclaringClass();
        Class<?> declaringClass4 = declaringClass3.getDeclaringClass();
        if (declaringClass4 != null && !Modifier.isStatic(declaringClass3.getModifiers())) {
            cls = declaringClass4;
        }
        Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
        kotlin.jvm.internal.l.e(genericParameterTypes2, "constructor.genericParameterTypes");
        return new g.d(constructor, declaringClass2, cls, genericParameterTypes2);
    }

    public final boolean equals(Object obj) {
        C3550t c3550tB = X.b(obj);
        return c3550tB != null && kotlin.jvm.internal.l.a(this.f29582f, c3550tB.f29582f) && getName().equals(c3550tB.getName()) && kotlin.jvm.internal.l.a(this.f29583g, c3550tB.f29583g) && kotlin.jvm.internal.l.a(this.f29584h, c3550tB.f29584h);
    }

    @Override // kotlin.jvm.internal.i
    public final int getArity() {
        return C0535a3.h(i());
    }

    @Override // sf.InterfaceC3331c
    public final String getName() {
        String strB = l().getName().b();
        kotlin.jvm.internal.l.e(strB, "descriptor.name.asString()");
        return strB;
    }

    public final int hashCode() {
        return this.f29583g.hashCode() + ((getName().hashCode() + (this.f29582f.hashCode() * 31)) * 31);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // vf.AbstractC3536f
    public final wf.f<?> i() {
        return (wf.f) this.f29586j.getValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        return call(new Object[0]);
    }

    @Override // sf.InterfaceC3335g
    public final boolean isExternal() {
        return l().isExternal();
    }

    @Override // sf.InterfaceC3335g
    public final boolean isInfix() {
        return l().isInfix();
    }

    @Override // sf.InterfaceC3335g
    public final boolean isInline() {
        return l().isInline();
    }

    @Override // sf.InterfaceC3335g
    public final boolean isOperator() {
        return l().isOperator();
    }

    @Override // sf.InterfaceC3331c
    public final boolean isSuspend() {
        return l().isSuspend();
    }

    @Override // vf.AbstractC3536f
    public final AbstractC3546p j() {
        return this.f29582f;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // vf.AbstractC3536f
    public final wf.f<?> k() {
        return (wf.f) this.f29587k.getValue();
    }

    @Override // vf.AbstractC3536f
    public final boolean n() {
        return !kotlin.jvm.internal.l.a(this.f29584h, AbstractC2856d.NO_RECEIVER);
    }

    /* JADX DEBUG: Method merged with bridge method: l()LBf/b; */
    @Override // vf.AbstractC3536f
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final InterfaceC0767u l() {
        InterfaceC3339k<Object> interfaceC3339k = f29581l[0];
        Object objInvoke = this.f29585i.invoke();
        kotlin.jvm.internal.l.e(objInvoke, "<get-descriptor>(...)");
        return (InterfaceC0767u) objInvoke;
    }

    public final String toString() {
        C1456d c1456d = C3527T.f29500a;
        return C3527T.b(l());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // lf.l
    public final Object invoke(Object obj) {
        return call(obj);
    }

    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(Object obj, Object obj2) {
        return call(obj, obj2);
    }

    @Override // lf.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return call(obj, obj2, obj3);
    }

    @Override // lf.r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return call(obj, obj2, obj3, obj4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3550t(AbstractC3546p container, InterfaceC0767u descriptor) {
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        String strB = descriptor.getName().b();
        kotlin.jvm.internal.l.e(strB, "descriptor.name.asString()");
        this(container, strB, C3529V.c(descriptor).a(), descriptor, AbstractC2856d.NO_RECEIVER);
    }
}
