package vf;

import Bf.InterfaceC0749b;
import java.lang.ref.SoftReference;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: vf.Q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3525Q {

    /* JADX INFO: renamed from: vf.Q$a */
    public static class a<T> extends c<T> implements InterfaceC2906a<T> {
        public final InterfaceC2906a<T> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile SoftReference<Object> f29497c;

        public a(InterfaceC0749b interfaceC0749b, InterfaceC2906a interfaceC2906a) {
            if (interfaceC2906a == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
            }
            this.f29497c = null;
            this.b = interfaceC2906a;
            if (interfaceC0749b != null) {
                this.f29497c = new SoftReference<>(interfaceC0749b);
            }
        }

        @Override // lf.InterfaceC2906a
        public final T invoke() {
            T t10;
            SoftReference<Object> softReference = this.f29497c;
            Object obj = c.f29499a;
            if (softReference != null && (t10 = (T) softReference.get()) != null) {
                if (t10 == obj) {
                    return null;
                }
                return t10;
            }
            T tInvoke = this.b.invoke();
            if (tInvoke != null) {
                obj = tInvoke;
            }
            this.f29497c = new SoftReference<>(obj);
            return tInvoke;
        }
    }

    /* JADX INFO: renamed from: vf.Q$b */
    public static class b<T> extends c<T> {
        public final Lambda b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile Object f29498c = null;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: lf.a<T> */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC2906a<T> interfaceC2906a) {
            this.b = (Lambda) interfaceC2906a;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.n, lf.a] */
        public final T invoke() {
            T t10 = (T) this.f29498c;
            Object obj = c.f29499a;
            if (t10 != null) {
                if (t10 == obj) {
                    return null;
                }
                return t10;
            }
            T t11 = (T) this.b.invoke();
            if (t11 != null) {
                obj = t11;
            }
            this.f29498c = obj;
            return t11;
        }
    }

    /* JADX INFO: renamed from: vf.Q$c */
    public static abstract class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f29499a = new a();

        /* JADX INFO: renamed from: vf.Q$c$a */
        public static class a {
        }
    }

    public static a a(InterfaceC0749b interfaceC0749b, InterfaceC2906a interfaceC2906a) {
        if (interfaceC2906a != null) {
            return new a(interfaceC0749b, interfaceC2906a);
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties", "lazySoft"));
    }
}
