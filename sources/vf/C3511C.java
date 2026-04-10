package vf;

import sf.InterfaceC3339k;
import sf.InterfaceC3340l;
import vf.AbstractC3516H;

/* JADX INFO: renamed from: vf.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C3511C<V> extends AbstractC3516H<V> implements InterfaceC3340l<V> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f29453m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f29454n;

    /* JADX INFO: renamed from: vf.C$a */
    public static final class a<R> extends AbstractC3516H.b<R> implements InterfaceC3340l.a<R> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final C3511C<R> f29455i;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: vf.C<? extends R> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C3511C<? extends R> property) {
            kotlin.jvm.internal.l.f(property, "property");
            this.f29455i = property;
        }

        @Override // sf.InterfaceC3339k.a
        public final InterfaceC3339k e() {
            return this.f29455i;
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [We.f, java.lang.Object] */
        @Override // lf.InterfaceC2906a
        public final R invoke() {
            return ((a) this.f29455i.f29453m.getValue()).call(new Object[0]);
        }

        @Override // vf.AbstractC3516H.a
        public final AbstractC3516H p() {
            return this.f29455i;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3511C(AbstractC3546p container, Ef.N descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        We.g gVar = We.g.b;
        this.f29453m = Ag.a.v(gVar, new C3512D(this));
        Ag.a.v(gVar, new C3513E(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // sf.InterfaceC3339k
    public final InterfaceC3339k.b getGetter() {
        return (a) this.f29453m.getValue();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [We.f, java.lang.Object] */
    @Override // lf.InterfaceC2906a
    public final V invoke() {
        return (V) ((a) this.f29453m.getValue()).call(new Object[0]);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // vf.AbstractC3516H
    public final AbstractC3516H.b r() {
        return (a) this.f29453m.getValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // sf.InterfaceC3339k
    public final InterfaceC3340l.a getGetter() {
        return (a) this.f29453m.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3511C(AbstractC3546p container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(signature, "signature");
        We.g gVar = We.g.b;
        this.f29453m = Ag.a.v(gVar, new C3512D(this));
        Ag.a.v(gVar, new C3513E(this));
    }
}
