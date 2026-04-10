package vf;

import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import sf.InterfaceC3336h;
import sf.InterfaceC3337i;
import sf.InterfaceC3339k;
import vf.AbstractC3516H;

/* JADX INFO: renamed from: vf.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3553w<T, V> extends C3514F<T, V> implements InterfaceC3337i<T, V> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f29594o;

    /* JADX INFO: renamed from: vf.w$a */
    public static final class a<T, V> extends AbstractC3516H.c<V> implements InterfaceC3337i.a<T, V> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final C3553w<T, V> f29595i;

        public a(C3553w<T, V> property) {
            kotlin.jvm.internal.l.f(property, "property");
            this.f29595i = property;
        }

        @Override // sf.InterfaceC3339k.a
        public final InterfaceC3339k e() {
            return this.f29595i;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Type inference failed for: r0v2, types: [We.f, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final We.s mo1invoke(Object obj, Object obj2) throws O8.c {
            ((a) this.f29595i.f29594o.getValue()).call(obj, obj2);
            return We.s.f9920a;
        }

        @Override // vf.AbstractC3516H.a
        public final AbstractC3516H p() {
            return this.f29595i;
        }
    }

    /* JADX INFO: renamed from: vf.w$b */
    public static final class b extends Lambda implements InterfaceC2906a<a<T, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3553w<T, V> f29596a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3553w<T, V> c3553w) {
            super(0);
            this.f29596a = c3553w;
        }

        @Override // lf.InterfaceC2906a
        public final Object invoke() {
            return new a(this.f29596a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3553w(AbstractC3546p container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(signature, "signature");
        this.f29594o = Ag.a.v(We.g.b, new b(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // sf.InterfaceC3336h
    public final InterfaceC3336h.a getSetter() {
        return (a) this.f29594o.getValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // sf.InterfaceC3337i, sf.InterfaceC3336h
    public final InterfaceC3337i.a getSetter() {
        return (a) this.f29594o.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3553w(AbstractC3546p container, Ef.N descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        this.f29594o = Ag.a.v(We.g.b, new b(this));
    }
}
