package vf;

import java.lang.reflect.Member;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import sf.InterfaceC3339k;
import sf.InterfaceC3341m;
import vf.AbstractC3516H;

/* JADX INFO: renamed from: vf.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C3514F<T, V> extends AbstractC3516H<V> implements InterfaceC3341m<T, V> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f29458m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f29459n;

    /* JADX INFO: renamed from: vf.F$a */
    public static final class a<T, V> extends AbstractC3516H.b<V> implements InterfaceC3341m.a<T, V> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final C3514F<T, V> f29460i;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: vf.F<T, ? extends V> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C3514F<T, ? extends V> property) {
            kotlin.jvm.internal.l.f(property, "property");
            this.f29460i = property;
        }

        @Override // sf.InterfaceC3339k.a
        public final InterfaceC3339k e() {
            return this.f29460i;
        }

        @Override // lf.l
        public final V invoke(T t10) {
            return this.f29460i.get(t10);
        }

        @Override // vf.AbstractC3516H.a
        public final AbstractC3516H p() {
            return this.f29460i;
        }
    }

    /* JADX INFO: renamed from: vf.F$b */
    public static final class b extends Lambda implements InterfaceC2906a<a<T, ? extends V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3514F<T, V> f29461a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: vf.F<T, ? extends V> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C3514F<T, ? extends V> c3514f) {
            super(0);
            this.f29461a = c3514f;
        }

        @Override // lf.InterfaceC2906a
        public final Object invoke() {
            return new a(this.f29461a);
        }
    }

    /* JADX INFO: renamed from: vf.F$c */
    public static final class c extends Lambda implements InterfaceC2906a<Member> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3514F<T, V> f29462a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: vf.F<T, ? extends V> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C3514F<T, ? extends V> c3514f) {
            super(0);
            this.f29462a = c3514f;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Member invoke() {
            return this.f29462a.o();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3514F(AbstractC3546p container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(signature, "signature");
        We.g gVar = We.g.b;
        this.f29458m = Ag.a.v(gVar, new b(this));
        this.f29459n = Ag.a.v(gVar, new c(this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // sf.InterfaceC3341m
    public final V get(T t10) {
        return ((a) this.f29458m.getValue()).call(t10);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [We.f, java.lang.Object] */
    @Override // sf.InterfaceC3341m
    public final Object getDelegate(T t10) {
        return p((Member) this.f29459n.getValue(), t10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // sf.InterfaceC3339k
    public final InterfaceC3339k.b getGetter() {
        return (a) this.f29458m.getValue();
    }

    @Override // lf.l
    public final V invoke(T t10) {
        return get(t10);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // vf.AbstractC3516H
    public final AbstractC3516H.b r() {
        return (a) this.f29458m.getValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // sf.InterfaceC3339k
    public final InterfaceC3341m.a getGetter() {
        return (a) this.f29458m.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3514F(AbstractC3546p container, Ef.N descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        We.g gVar = We.g.b;
        this.f29458m = Ag.a.v(gVar, new b(this));
        this.f29459n = Ag.a.v(gVar, new c(this));
    }
}
