package vf;

import A3.H2;
import Bf.InterfaceC0749b;
import Cf.h;
import Yf.a;
import ag.C1195b;
import c8.C1430b;
import cg.C1456d;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC2856d;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import sf.InterfaceC3335g;
import sf.InterfaceC3336h;
import sf.InterfaceC3339k;
import uf.C3423a;
import vf.AbstractC3535e;
import vf.C3525Q;

/* JADX INFO: renamed from: vf.H, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3516H<V> extends AbstractC3536f<V> implements InterfaceC3339k<V> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Object f29468l = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC3546p f29469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f29470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f29471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f29472i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f29473j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C3525Q.a<Bf.M> f29474k;

    /* JADX INFO: renamed from: vf.H$a */
    public static abstract class a<PropertyType, ReturnType> extends AbstractC3536f<ReturnType> implements InterfaceC3335g<ReturnType>, InterfaceC3339k.a<PropertyType> {
        @Override // sf.InterfaceC3335g
        public final boolean isExternal() {
            return o().isExternal();
        }

        @Override // sf.InterfaceC3335g
        public final boolean isInfix() {
            return o().isInfix();
        }

        @Override // sf.InterfaceC3335g
        public final boolean isInline() {
            return o().isInline();
        }

        @Override // sf.InterfaceC3335g
        public final boolean isOperator() {
            return o().isOperator();
        }

        @Override // sf.InterfaceC3331c
        public final boolean isSuspend() {
            return o().isSuspend();
        }

        @Override // vf.AbstractC3536f
        public final AbstractC3546p j() {
            return p().f29469f;
        }

        @Override // vf.AbstractC3536f
        public final wf.f<?> k() {
            return null;
        }

        @Override // vf.AbstractC3536f
        public final boolean n() {
            return p().n();
        }

        public abstract Bf.L o();

        public abstract AbstractC3516H<PropertyType> p();
    }

    /* JADX INFO: renamed from: vf.H$b */
    public static abstract class b<V> extends a<V, V> implements InterfaceC3339k.b<V> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ InterfaceC3339k<Object>[] f29475h;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final C3525Q.a f29476f = C3525Q.a(null, new C0423b(this));

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Object f29477g = Ag.a.v(We.g.b, new a(this));

        /* JADX INFO: renamed from: vf.H$b$a */
        public static final class a extends Lambda implements InterfaceC2906a<wf.f<?>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b<V> f29478a;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: vf.H$b<? extends V> */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(b<? extends V> bVar) {
                super(0);
                this.f29478a = bVar;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final wf.f<?> invoke() {
                return C3518J.a(this.f29478a, true);
            }
        }

        /* JADX INFO: renamed from: vf.H$b$b, reason: collision with other inner class name */
        public static final class C0423b extends Lambda implements InterfaceC2906a<Bf.N> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b<V> f29479a;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: vf.H$b<? extends V> */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0423b(b<? extends V> bVar) {
                super(0);
                this.f29479a = bVar;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final Bf.N invoke() {
                b<V> bVar = this.f29479a;
                Ef.O getter = bVar.p().l().getGetter();
                return getter == null ? dg.h.c(bVar.p().l(), h.a.f1738a) : getter;
            }
        }

        static {
            kotlin.jvm.internal.E e = kotlin.jvm.internal.D.f23411a;
            f29475h = new InterfaceC3339k[]{e.f(new kotlin.jvm.internal.v(e.b(b.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;"))};
        }

        public final boolean equals(Object obj) {
            return (obj instanceof b) && kotlin.jvm.internal.l.a(p(), ((b) obj).p());
        }

        @Override // sf.InterfaceC3331c
        public final String getName() {
            return androidx.appcompat.widget.a.h(new StringBuilder("<get-"), p().f29470g, '>');
        }

        public final int hashCode() {
            return p().hashCode();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
        @Override // vf.AbstractC3536f
        public final wf.f<?> i() {
            return (wf.f) this.f29477g.getValue();
        }

        @Override // vf.AbstractC3536f
        public final InterfaceC0749b l() {
            InterfaceC3339k<Object> interfaceC3339k = f29475h[0];
            Object objInvoke = this.f29476f.invoke();
            kotlin.jvm.internal.l.e(objInvoke, "<get-descriptor>(...)");
            return (Bf.N) objInvoke;
        }

        @Override // vf.AbstractC3516H.a
        public final Bf.L o() {
            InterfaceC3339k<Object> interfaceC3339k = f29475h[0];
            Object objInvoke = this.f29476f.invoke();
            kotlin.jvm.internal.l.e(objInvoke, "<get-descriptor>(...)");
            return (Bf.N) objInvoke;
        }

        public final String toString() {
            return "getter of " + p();
        }
    }

    /* JADX INFO: renamed from: vf.H$c */
    public static abstract class c<V> extends a<V, We.s> implements InterfaceC3336h.a<V> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ InterfaceC3339k<Object>[] f29480h;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final C3525Q.a f29481f = C3525Q.a(null, new b(this));

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Object f29482g = Ag.a.v(We.g.b, new a(this));

        /* JADX INFO: renamed from: vf.H$c$a */
        public static final class a extends Lambda implements InterfaceC2906a<wf.f<?>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ c<V> f29483a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(c<V> cVar) {
                super(0);
                this.f29483a = cVar;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final wf.f<?> invoke() {
                return C3518J.a(this.f29483a, false);
            }
        }

        /* JADX INFO: renamed from: vf.H$c$b */
        public static final class b extends Lambda implements InterfaceC2906a<Bf.O> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ c<V> f29484a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(c<V> cVar) {
                super(0);
                this.f29484a = cVar;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final Bf.O invoke() {
                c<V> cVar = this.f29484a;
                Bf.O setter = cVar.p().l().getSetter();
                return setter == null ? dg.h.d(cVar.p().l(), h.a.f1738a) : setter;
            }
        }

        static {
            kotlin.jvm.internal.E e = kotlin.jvm.internal.D.f23411a;
            f29480h = new InterfaceC3339k[]{e.f(new kotlin.jvm.internal.v(e.b(c.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;"))};
        }

        public final boolean equals(Object obj) {
            return (obj instanceof c) && kotlin.jvm.internal.l.a(p(), ((c) obj).p());
        }

        @Override // sf.InterfaceC3331c
        public final String getName() {
            return androidx.appcompat.widget.a.h(new StringBuilder("<set-"), p().f29470g, '>');
        }

        public final int hashCode() {
            return p().hashCode();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
        @Override // vf.AbstractC3536f
        public final wf.f<?> i() {
            return (wf.f) this.f29482g.getValue();
        }

        @Override // vf.AbstractC3536f
        public final InterfaceC0749b l() {
            InterfaceC3339k<Object> interfaceC3339k = f29480h[0];
            Object objInvoke = this.f29481f.invoke();
            kotlin.jvm.internal.l.e(objInvoke, "<get-descriptor>(...)");
            return (Bf.O) objInvoke;
        }

        @Override // vf.AbstractC3516H.a
        public final Bf.L o() {
            InterfaceC3339k<Object> interfaceC3339k = f29480h[0];
            Object objInvoke = this.f29481f.invoke();
            kotlin.jvm.internal.l.e(objInvoke, "<get-descriptor>(...)");
            return (Bf.O) objInvoke;
        }

        public final String toString() {
            return "setter of " + p();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC3516H(AbstractC3546p abstractC3546p, String str, String str2, Ef.N n5, Object obj) {
        this.f29469f = abstractC3546p;
        this.f29470g = str;
        this.f29471h = str2;
        this.f29472i = obj;
        this.f29473j = Ag.a.v(We.g.b, new C3517I(this));
        this.f29474k = C3525Q.a(n5, new C1430b(this, 1));
    }

    public final boolean equals(Object obj) {
        AbstractC3516H<?> abstractC3516HC = X.c(obj);
        return abstractC3516HC != null && kotlin.jvm.internal.l.a(this.f29469f, abstractC3516HC.f29469f) && kotlin.jvm.internal.l.a(this.f29470g, abstractC3516HC.f29470g) && kotlin.jvm.internal.l.a(this.f29471h, abstractC3516HC.f29471h) && kotlin.jvm.internal.l.a(this.f29472i, abstractC3516HC.f29472i);
    }

    @Override // sf.InterfaceC3331c
    public final String getName() {
        return this.f29470g;
    }

    public final int hashCode() {
        return this.f29471h.hashCode() + H2.b(this.f29469f.hashCode() * 31, 31, this.f29470g);
    }

    @Override // vf.AbstractC3536f
    public final wf.f<?> i() {
        return r().i();
    }

    @Override // sf.InterfaceC3339k
    public final boolean isConst() {
        return l().isConst();
    }

    @Override // sf.InterfaceC3339k
    public final boolean isLateinit() {
        return l().x0();
    }

    @Override // sf.InterfaceC3331c
    public final boolean isSuspend() {
        return false;
    }

    @Override // vf.AbstractC3536f
    public final AbstractC3546p j() {
        return this.f29469f;
    }

    @Override // vf.AbstractC3536f
    public final wf.f<?> k() {
        r().getClass();
        return null;
    }

    @Override // vf.AbstractC3536f
    public final boolean n() {
        return !kotlin.jvm.internal.l.a(this.f29472i, AbstractC2856d.NO_RECEIVER);
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [We.f, java.lang.Object] */
    public final Member o() {
        if (!l().V()) {
            return null;
        }
        C1195b c1195b = C3529V.f29503a;
        AbstractC3535e abstractC3535eB = C3529V.b(l());
        if (abstractC3535eB instanceof AbstractC3535e.c) {
            AbstractC3535e.c cVar = (AbstractC3535e.c) abstractC3535eB;
            a.c cVar2 = cVar.f29524c;
            if ((cVar2.b & 16) == 16) {
                a.b bVar = cVar2.f10358g;
                int i10 = bVar.b;
                if ((i10 & 1) != 1 || (i10 & 2) != 2) {
                    return null;
                }
                int i11 = bVar.f10350c;
                Xf.c cVar3 = cVar.d;
                return this.f29469f.i(cVar3.getString(i11), cVar3.getString(bVar.d));
            }
        }
        return (Field) this.f29473j.getValue();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: java.lang.reflect.Member */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object p(Member member, Object obj) throws M7.b {
        try {
            Object obj2 = f29468l;
            if (obj == obj2 && l().b0() == null) {
                throw new RuntimeException("'" + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object objH = n() ? bc.f.h(this.f29472i, l()) : obj;
            if (objH == obj2) {
                objH = null;
            }
            if (!n()) {
                obj = null;
            }
            if (obj == obj2) {
                obj = null;
            }
            AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(C3423a.a(this));
            }
            if (member == 0) {
                return null;
            }
            if (member instanceof Field) {
                return ((Field) member).get(objH);
            }
            if (!(member instanceof Method)) {
                throw new AssertionError("delegate field/method " + member + " neither field nor method");
            }
            int length = ((Method) member).getParameterTypes().length;
            if (length == 0) {
                return ((Method) member).invoke(null, null);
            }
            if (length == 1) {
                Method method = (Method) member;
                if (objH == null) {
                    Class<?> cls = ((Method) member).getParameterTypes()[0];
                    kotlin.jvm.internal.l.e(cls, "fieldOrMethod.parameterTypes[0]");
                    objH = X.e(cls);
                }
                return method.invoke(null, objH);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + member + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) member;
            if (obj == null) {
                Class<?> cls2 = ((Method) member).getParameterTypes()[1];
                kotlin.jvm.internal.l.e(cls2, "fieldOrMethod.parameterTypes[1]");
                obj = X.e(cls2);
            }
            return method2.invoke(null, objH, obj);
        } catch (IllegalAccessException e) {
            throw new M7.b("Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible", e);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: l()LBf/b; */
    @Override // vf.AbstractC3536f
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final Bf.M l() {
        Bf.M mInvoke = this.f29474k.invoke();
        kotlin.jvm.internal.l.e(mInvoke, "_descriptor()");
        return mInvoke;
    }

    public abstract b<V> r();

    public final String toString() {
        C1456d c1456d = C3527T.f29500a;
        return C3527T.c(l());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC3516H(AbstractC3546p container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC3516H(AbstractC3546p container, Ef.N descriptor) {
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        String strB = descriptor.getName().b();
        kotlin.jvm.internal.l.e(strB, "descriptor.name.asString()");
        this(container, strB, C3529V.b(descriptor).a(), descriptor, AbstractC2856d.NO_RECEIVER);
    }
}
