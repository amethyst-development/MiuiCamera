package wf;

import We.s;
import Xe.k;
import Xe.m;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import wf.f;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g<M extends Member> implements wf.f<M> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f29931a;
    public final Type b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<?> f29932c;
    public final List<Type> d;

    public static final class a extends g<Constructor<?>> implements wf.e {
        public final Object e;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Constructor<?> constructor, Object obj) {
            l.f(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            l.e(declaringClass, "constructor.declaringClass");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            l.e(genericParameterTypes, "constructor.genericParameterTypes");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 2 ? new Type[0] : Jg.i.h(1, genericParameterTypes.length - 1, genericParameterTypes)));
            this.e = obj;
        }

        @Override // wf.f
        public final Object call(Object[] args) {
            l.f(args, "args");
            f.a.a(this, args);
            Constructor constructor = (Constructor) this.f29931a;
            G g2 = new G(3);
            g2.a(this.e);
            g2.b(args);
            g2.a(null);
            ArrayList arrayList = (ArrayList) g2.b;
            return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
    }

    public static final class b extends g<Constructor<?>> {
        @Override // wf.f
        public final Object call(Object[] args) {
            l.f(args, "args");
            f.a.a(this, args);
            Constructor constructor = (Constructor) this.f29931a;
            G g2 = new G(2);
            g2.b(args);
            g2.a(null);
            ArrayList arrayList = (ArrayList) g2.b;
            return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
    }

    public static final class c extends g<Constructor<?>> implements wf.e {
        public final Object e;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(Constructor<?> constructor, Object obj) {
            l.f(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            l.e(declaringClass, "constructor.declaringClass");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            l.e(genericParameterTypes, "constructor.genericParameterTypes");
            super(constructor, declaringClass, null, genericParameterTypes);
            this.e = obj;
        }

        @Override // wf.f
        public final Object call(Object[] args) {
            l.f(args, "args");
            f.a.a(this, args);
            Constructor constructor = (Constructor) this.f29931a;
            G g2 = new G(2);
            g2.a(this.e);
            g2.b(args);
            ArrayList arrayList = (ArrayList) g2.b;
            return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
    }

    public static final class d extends g<Constructor<?>> {
        @Override // wf.f
        public final Object call(Object[] args) {
            l.f(args, "args");
            f.a.a(this, args);
            return ((Constructor) this.f29931a).newInstance(Arrays.copyOf(args, args.length));
        }
    }

    public static abstract class e extends g<Field> {

        public static final class a extends e implements wf.e {
            public final Object e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Object obj, Field field) {
                super(field, false);
                l.f(field, "field");
                this.e = obj;
            }

            @Override // wf.g.e, wf.f
            public final Object call(Object[] args) {
                l.f(args, "args");
                f.a.a(this, args);
                return ((Field) this.f29931a).get(this.e);
            }
        }

        public static final class b extends e implements wf.e {
        }

        public static final class c extends e {
        }

        public static final class d extends e {
            @Override // wf.g
            public final void b(Object[] args) {
                l.f(args, "args");
                f.a.a(this, args);
                c(k.H(args));
            }
        }

        /* JADX INFO: renamed from: wf.g$e$e, reason: collision with other inner class name */
        public static final class C0439e extends e {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public e(Field field, boolean z4) {
            Type genericType = field.getGenericType();
            l.e(genericType, "field.genericType");
            super(field, genericType, z4 ? field.getDeclaringClass() : null, new Type[0]);
        }

        @Override // wf.f
        public Object call(Object[] args) {
            l.f(args, "args");
            b(args);
            return ((Field) this.f29931a).get(this.f29932c != null ? k.G(args) : null);
        }
    }

    public static abstract class f extends g<Field> {
        public final boolean e;

        public static final class a extends f implements wf.e {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final Object f29933f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Field field, boolean z4, Object obj) {
                super(field, z4, false);
                l.f(field, "field");
                this.f29933f = obj;
            }

            @Override // wf.g.f, wf.f
            public final Object call(Object[] args) throws IllegalAccessException {
                l.f(args, "args");
                b(args);
                ((Field) this.f29931a).set(this.f29933f, k.G(args));
                return s.f9920a;
            }
        }

        public static final class b extends f implements wf.e {
            @Override // wf.g.f, wf.f
            public final Object call(Object[] args) throws IllegalAccessException {
                l.f(args, "args");
                b(args);
                ((Field) this.f29931a).set(null, k.O(args));
                return s.f9920a;
            }
        }

        public static final class c extends f {
        }

        public static final class d extends f {
            @Override // wf.g.f, wf.g
            public final void b(Object[] args) {
                l.f(args, "args");
                super.b(args);
                c(k.H(args));
            }
        }

        public static final class e extends f {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public f(Field field, boolean z4, boolean z7) {
            Class TYPE = Void.TYPE;
            l.e(TYPE, "TYPE");
            Class<?> declaringClass = z7 ? field.getDeclaringClass() : null;
            Type genericType = field.getGenericType();
            l.e(genericType, "field.genericType");
            super(field, TYPE, declaringClass, new Type[]{genericType});
            this.e = z4;
        }

        @Override // wf.g
        public void b(Object[] args) {
            l.f(args, "args");
            f.a.a(this, args);
            if (this.e && k.O(args) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }

        @Override // wf.f
        public Object call(Object[] args) throws IllegalAccessException {
            l.f(args, "args");
            b(args);
            ((Field) this.f29931a).set(this.f29932c != null ? k.G(args) : null, k.O(args));
            return s.f9920a;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.reflect.Member */
    /* JADX WARN: Multi-variable type inference failed */
    public g(Member member, Type type, Class cls, Type[] typeArr) {
        List<Type> listT;
        this.f29931a = member;
        this.b = type;
        this.f29932c = cls;
        if (cls != null) {
            G g2 = new G(2);
            g2.a(cls);
            g2.b(typeArr);
            ArrayList arrayList = (ArrayList) g2.b;
            listT = m.A(arrayList.toArray(new Type[arrayList.size()]));
        } else {
            listT = k.T(typeArr);
        }
        this.d = listT;
    }

    @Override // wf.f
    public final M a() {
        return this.f29931a;
    }

    public void b(Object[] objArr) {
        f.a.a(this, objArr);
    }

    public final void c(Object obj) {
        if (obj == null || !this.f29931a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // wf.f
    public final List<Type> getParameterTypes() {
        return this.d;
    }

    @Override // wf.f
    public final Type getReturnType() {
        return this.b;
    }

    /* JADX INFO: renamed from: wf.g$g, reason: collision with other inner class name */
    public static abstract class AbstractC0440g extends g<Method> {
        public final boolean e;

        /* JADX INFO: renamed from: wf.g$g$a */
        public static final class a extends AbstractC0440g implements wf.e {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final Object f29934f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Method method, Object obj) {
                super(4, method, false);
                l.f(method, "method");
                this.f29934f = obj;
            }

            @Override // wf.f
            public final Object call(Object[] args) {
                l.f(args, "args");
                f.a.a(this, args);
                return d(this.f29934f, args);
            }
        }

        /* JADX INFO: renamed from: wf.g$g$b */
        public static final class b extends AbstractC0440g implements wf.e {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Method method) {
                super(4, method, false);
                l.f(method, "method");
            }

            @Override // wf.f
            public final Object call(Object[] args) {
                l.f(args, "args");
                f.a.a(this, args);
                return d(null, args);
            }
        }

        /* JADX INFO: renamed from: wf.g$g$c */
        public static final class c extends AbstractC0440g implements wf.e {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final Object f29935f;

            /* JADX WARN: Illegal instructions before constructor call */
            public c(Method method, Object obj) {
                l.f(method, "method");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                l.e(genericParameterTypes, "method.genericParameterTypes");
                super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : Jg.i.h(1, genericParameterTypes.length, genericParameterTypes)));
                this.f29935f = obj;
            }

            @Override // wf.f
            public final Object call(Object[] args) {
                l.f(args, "args");
                f.a.a(this, args);
                G g2 = new G(2);
                g2.a(this.f29935f);
                g2.b(args);
                ArrayList arrayList = (ArrayList) g2.b;
                return d(null, arrayList.toArray(new Object[arrayList.size()]));
            }
        }

        /* JADX INFO: renamed from: wf.g$g$d */
        public static final class d extends AbstractC0440g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Method method) {
                super(6, method, false);
                l.f(method, "method");
            }

            @Override // wf.f
            public final Object call(Object[] args) {
                l.f(args, "args");
                f.a.a(this, args);
                return d(args[0], args.length <= 1 ? new Object[0] : Jg.i.h(1, args.length, args));
            }
        }

        /* JADX INFO: renamed from: wf.g$g$e */
        public static final class e extends AbstractC0440g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Method method) {
                super(4, method, true);
                l.f(method, "method");
            }

            @Override // wf.f
            public final Object call(Object[] args) {
                l.f(args, "args");
                f.a.a(this, args);
                c(k.H(args));
                return d(null, args.length <= 1 ? new Object[0] : Jg.i.h(1, args.length, args));
            }
        }

        /* JADX INFO: renamed from: wf.g$g$f */
        public static final class f extends AbstractC0440g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(Method method) {
                super(6, method, false);
                l.f(method, "method");
            }

            @Override // wf.f
            public final Object call(Object[] args) {
                l.f(args, "args");
                f.a.a(this, args);
                return d(null, args);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ AbstractC0440g(int i10, Method method, boolean z4) {
            z4 = (i10 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z4;
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            l.e(genericParameterTypes, "method.genericParameterTypes");
            this(method, z4, genericParameterTypes);
        }

        public final Object d(Object obj, Object[] args) {
            l.f(args, "args");
            return this.e ? s.f9920a : ((Method) this.f29931a).invoke(obj, Arrays.copyOf(args, args.length));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public AbstractC0440g(Method method, boolean z4, Type[] typeArr) {
            Type genericReturnType = method.getGenericReturnType();
            l.e(genericReturnType, "method.genericReturnType");
            super(method, genericReturnType, z4 ? method.getDeclaringClass() : null, typeArr);
            this.e = genericReturnType.equals(Void.TYPE);
        }
    }
}
