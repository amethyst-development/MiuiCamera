package vf;

import sf.InterfaceC3336h;
import sf.InterfaceC3339k;
import vf.AbstractC3516H;

/* JADX INFO: renamed from: vf.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3554x<D, E, V> extends C3515G<D, E, V> implements InterfaceC3336h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f29597o;

    /* JADX INFO: renamed from: vf.x$a */
    public static final class a<D, E, V> extends AbstractC3516H.c<V> implements lf.q {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final C3554x<D, E, V> f29598i;

        public a(C3554x<D, E, V> property) {
            kotlin.jvm.internal.l.f(property, "property");
            this.f29598i = property;
        }

        @Override // sf.InterfaceC3339k.a
        public final InterfaceC3339k e() {
            return this.f29598i;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [We.f, java.lang.Object] */
        @Override // lf.q
        public final Object invoke(Object obj, Object obj2, Object obj3) throws O8.c {
            ((a) this.f29598i.f29597o.getValue()).call(obj, obj2, obj3);
            return We.s.f9920a;
        }

        @Override // vf.AbstractC3516H.a
        public final AbstractC3516H p() {
            return this.f29598i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3554x(AbstractC3546p container, Ef.N descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        this.f29597o = Ag.a.v(We.g.b, new C3555y(this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // sf.InterfaceC3336h
    public final InterfaceC3336h.a getSetter() {
        return (a) this.f29597o.getValue();
    }
}
