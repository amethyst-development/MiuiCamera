package vf;

import Hf.C0873d;
import Zf.d;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: vf.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3534d {

    /* JADX INFO: renamed from: vf.d$a */
    public static final class a extends AbstractC3534d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Method> f29514a;

        /* JADX INFO: renamed from: vf.d$a$a, reason: collision with other inner class name */
        public static final class C0425a extends Lambda implements lf.l<Method, CharSequence> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0425a f29515a = new C0425a(1);

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.l
            public final CharSequence invoke(Method method) {
                Class<?> returnType = method.getReturnType();
                kotlin.jvm.internal.l.e(returnType, "it.returnType");
                return C0873d.b(returnType);
            }
        }

        /* JADX INFO: renamed from: vf.d$a$b */
        public static final class b<T> implements Comparator {
            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: T */
            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Ti.b.c(((Method) t10).getName(), ((Method) t11).getName());
            }
        }

        public a(Class<?> jClass) {
            kotlin.jvm.internal.l.f(jClass, "jClass");
            Method[] declaredMethods = jClass.getDeclaredMethods();
            kotlin.jvm.internal.l.e(declaredMethods, "jClass.declaredMethods");
            this.f29514a = Xe.k.Q(new b(), declaredMethods);
        }

        @Override // vf.AbstractC3534d
        public final String a() {
            return Xe.u.a0(this.f29514a, "", "<init>(", ")V", C0425a.f29515a, 24);
        }
    }

    /* JADX INFO: renamed from: vf.d$b */
    public static final class b extends AbstractC3534d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Constructor<?> f29516a;

        /* JADX INFO: renamed from: vf.d$b$a */
        public static final class a extends Lambda implements lf.l<Class<?>, CharSequence> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f29517a = new a(1);

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.l
            public final CharSequence invoke(Class<?> cls) {
                Class<?> it = cls;
                kotlin.jvm.internal.l.e(it, "it");
                return C0873d.b(it);
            }
        }

        public b(Constructor<?> constructor) {
            kotlin.jvm.internal.l.f(constructor, "constructor");
            this.f29516a = constructor;
        }

        @Override // vf.AbstractC3534d
        public final String a() {
            Class<?>[] parameterTypes = this.f29516a.getParameterTypes();
            kotlin.jvm.internal.l.e(parameterTypes, "constructor.parameterTypes");
            return Xe.k.N(parameterTypes, "", "<init>(", ")V", a.f29517a, 24);
        }
    }

    /* JADX INFO: renamed from: vf.d$c */
    public static final class c extends AbstractC3534d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f29518a;

        public c(Method method) {
            kotlin.jvm.internal.l.f(method, "method");
            this.f29518a = method;
        }

        @Override // vf.AbstractC3534d
        public final String a() {
            return E2.x.b(this.f29518a);
        }
    }

    /* JADX INFO: renamed from: vf.d$d, reason: collision with other inner class name */
    public static final class C0426d extends AbstractC3534d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d.b f29519a;
        public final String b;

        public C0426d(d.b bVar) {
            this.f29519a = bVar;
            this.b = bVar.a();
        }

        @Override // vf.AbstractC3534d
        public final String a() {
            return this.b;
        }
    }

    /* JADX INFO: renamed from: vf.d$e */
    public static final class e extends AbstractC3534d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d.b f29520a;
        public final String b;

        public e(d.b bVar) {
            this.f29520a = bVar;
            this.b = bVar.a();
        }

        @Override // vf.AbstractC3534d
        public final String a() {
            return this.b;
        }
    }

    public abstract String a();
}
