package vf;

import sf.InterfaceC3336h;
import sf.InterfaceC3339k;
import vf.AbstractC3516H;

/* JADX INFO: renamed from: vf.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3551u<V> extends C3511C<V> implements InterfaceC3336h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f29591o;

    /* JADX INFO: renamed from: vf.u$a */
    public static final class a<R> extends AbstractC3516H.c<R> implements lf.l {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final C3551u<R> f29592i;

        public a(C3551u<R> property) {
            kotlin.jvm.internal.l.f(property, "property");
            this.f29592i = property;
        }

        @Override // sf.InterfaceC3339k.a
        public final InterfaceC3339k e() {
            return this.f29592i;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [We.f, java.lang.Object] */
        @Override // lf.l
        public final Object invoke(Object obj) throws O8.c {
            ((a) this.f29592i.f29591o.getValue()).call(obj);
            return We.s.f9920a;
        }

        @Override // vf.AbstractC3516H.a
        public final AbstractC3516H p() {
            return this.f29592i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3551u(AbstractC3546p container, Ef.N descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        this.f29591o = Ag.a.v(We.g.b, new C3552v(this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // sf.InterfaceC3336h
    public final InterfaceC3336h.a getSetter() {
        return (a) this.f29591o.getValue();
    }
}
