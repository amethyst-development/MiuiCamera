package vf;

import java.lang.reflect.Member;
import kotlin.jvm.internal.AbstractC2856d;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import sf.InterfaceC3339k;
import sf.InterfaceC3342n;
import vf.AbstractC3516H;

/* JADX INFO: renamed from: vf.G, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C3515G<D, E, V> extends AbstractC3516H<V> implements InterfaceC3342n<D, E, V> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f29463m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f29464n;

    /* JADX INFO: renamed from: vf.G$a */
    public static final class a<D, E, V> extends AbstractC3516H.b<V> implements InterfaceC3342n.a<D, E, V> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final C3515G<D, E, V> f29465i;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: vf.G<D, E, ? extends V> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C3515G<D, E, ? extends V> property) {
            kotlin.jvm.internal.l.f(property, "property");
            this.f29465i = property;
        }

        @Override // sf.InterfaceC3339k.a
        public final InterfaceC3339k e() {
            return this.f29465i;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [We.f, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final V mo1invoke(D d, E e) {
            return ((a) this.f29465i.f29463m.getValue()).call(d, e);
        }

        @Override // vf.AbstractC3516H.a
        public final AbstractC3516H p() {
            return this.f29465i;
        }
    }

    /* JADX INFO: renamed from: vf.G$b */
    public static final class b extends Lambda implements InterfaceC2906a<a<D, E, ? extends V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3515G<D, E, V> f29466a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: vf.G<D, E, ? extends V> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C3515G<D, E, ? extends V> c3515g) {
            super(0);
            this.f29466a = c3515g;
        }

        @Override // lf.InterfaceC2906a
        public final Object invoke() {
            return new a(this.f29466a);
        }
    }

    /* JADX INFO: renamed from: vf.G$c */
    public static final class c extends Lambda implements InterfaceC2906a<Member> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3515G<D, E, V> f29467a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: vf.G<D, E, ? extends V> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C3515G<D, E, ? extends V> c3515g) {
            super(0);
            this.f29467a = c3515g;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Member invoke() {
            return this.f29467a.o();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3515G(AbstractC3546p container, String name, String signature) {
        super(container, name, signature, AbstractC2856d.NO_RECEIVER);
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(signature, "signature");
        We.g gVar = We.g.b;
        this.f29463m = Ag.a.v(gVar, new b(this));
        Ag.a.v(gVar, new c(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // sf.InterfaceC3339k
    public final InterfaceC3339k.b getGetter() {
        return (a) this.f29463m.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final V mo1invoke(D d, E e) {
        return ((a) this.f29463m.getValue()).call(d, e);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // vf.AbstractC3516H
    public final AbstractC3516H.b r() {
        return (a) this.f29463m.getValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // sf.InterfaceC3339k
    public final InterfaceC3342n.a getGetter() {
        return (a) this.f29463m.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3515G(AbstractC3546p container, Ef.N descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        We.g gVar = We.g.b;
        this.f29463m = Ag.a.v(gVar, new b(this));
        Ag.a.v(gVar, new c(this));
    }
}
