package Ef;

import Bf.AbstractC0763p;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0756i;
import Bf.InterfaceC0757j;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Ef.AbstractC0820x;
import ag.C1199f;
import ag.C1201h;
import rg.AbstractC3250C;
import rg.m0;
import sf.InterfaceC3339k;

/* JADX INFO: loaded from: classes6.dex */
public final class V extends AbstractC0820x implements U {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final a f2314g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f2315h0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final qg.l f2316c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final pg.p f2317d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final qg.j f2318e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public InterfaceC0751d f2319f0;

    public static final class a {
    }

    static {
        kotlin.jvm.internal.E e = kotlin.jvm.internal.D.f23411a;
        f2315h0 = new InterfaceC3339k[]{e.f(new kotlin.jvm.internal.v(e.b(V.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"))};
        f2314g0 = new a();
    }

    public V(qg.l lVar, pg.p pVar, InterfaceC0751d interfaceC0751d, U u10, Cf.h hVar, InterfaceC0749b.a aVar, Bf.U u11) {
        super(aVar, pVar, u10, u11, hVar, C1201h.e);
        this.f2316c0 = lVar;
        this.f2317d0 = pVar;
        this.f2395s = false;
        lVar.d(new W(this, interfaceC0751d));
        this.f2319f0 = interfaceC0751d;
    }

    @Override // Ef.U
    public final InterfaceC0751d A() {
        return this.f2319f0;
    }

    @Override // Ef.AbstractC0820x
    public final AbstractC0820x C0(InterfaceC0749b.a kind, InterfaceC0758k newOwner, InterfaceC0767u interfaceC0767u, Bf.U u10, Cf.h annotations, C1199f c1199f) {
        kotlin.jvm.internal.l.f(newOwner, "newOwner");
        kotlin.jvm.internal.l.f(kind, "kind");
        kotlin.jvm.internal.l.f(annotations, "annotations");
        InterfaceC0749b.a aVar = InterfaceC0749b.a.f1208a;
        if (kind != aVar) {
            InterfaceC0749b.a aVar2 = InterfaceC0749b.a.d;
        }
        return new V(this.f2316c0, this.f2317d0, this.f2319f0, this, annotations, aVar, u10);
    }

    @Override // Bf.InterfaceC0757j
    public final InterfaceC0752e E() {
        InterfaceC0752e interfaceC0752eE = this.f2319f0.E();
        kotlin.jvm.internal.l.e(interfaceC0752eE, "underlyingConstructorDescriptor.constructedClass");
        return interfaceC0752eE;
    }

    /* JADX DEBUG: Method merged with bridge method: B0(LBf/e;LBf/A;LBf/p;)LBf/u; */
    /* JADX DEBUG: Method merged with bridge method: I(LBf/e;LBf/A;LBf/p;)LBf/b; */
    @Override // Ef.AbstractC0820x, Bf.InterfaceC0749b
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public final U I(InterfaceC0752e newOwner, Bf.A a10, AbstractC0763p visibility) {
        InterfaceC0749b.a aVar = InterfaceC0749b.a.b;
        kotlin.jvm.internal.l.f(newOwner, "newOwner");
        kotlin.jvm.internal.l.f(visibility, "visibility");
        AbstractC0820x.a aVarG0 = G0(m0.b);
        aVarG0.b = newOwner;
        aVarG0.f2402c = a10;
        aVarG0.d = visibility;
        aVarG0.f2403f = aVar;
        aVarG0.f2410m = false;
        InterfaceC0749b interfaceC0749bD0 = aVarG0.f2421x.D0(aVarG0);
        kotlin.jvm.internal.l.d(interfaceC0749bD0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (U) interfaceC0749bD0;
    }

    /* JADX DEBUG: Method merged with bridge method: a()LBf/a; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/b; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/k; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/u; */
    /* JADX DEBUG: Method merged with bridge method: z0()LBf/n; */
    @Override // Ef.AbstractC0820x, Ef.AbstractC0814q
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public final U a() {
        InterfaceC0767u interfaceC0767uA = super.a();
        kotlin.jvm.internal.l.d(interfaceC0767uA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (U) interfaceC0767uA;
    }

    /* JADX DEBUG: Method merged with bridge method: b(Lrg/m0;)LBf/l; */
    /* JADX DEBUG: Method merged with bridge method: b(Lrg/m0;)LBf/u; */
    @Override // Ef.AbstractC0820x, Bf.InterfaceC0767u, Bf.W
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public final V b(m0 substitutor) {
        kotlin.jvm.internal.l.f(substitutor, "substitutor");
        InterfaceC0767u interfaceC0767uB = super.b(substitutor);
        kotlin.jvm.internal.l.d(interfaceC0767uB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        V v2 = (V) interfaceC0767uB;
        AbstractC3250C abstractC3250C = v2.f2383g;
        kotlin.jvm.internal.l.c(abstractC3250C);
        InterfaceC0751d interfaceC0751dB = this.f2319f0.a().b(m0.d(abstractC3250C));
        if (interfaceC0751dB == null) {
            return null;
        }
        v2.f2319f0 = interfaceC0751dB;
        return v2;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0767u, Bf.W
    public final /* bridge */ /* synthetic */ InterfaceC0757j b(m0 m0Var) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Ef.AbstractC0814q, Bf.InterfaceC0758k
    public final InterfaceC0756i d() {
        return this.f2317d0;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0748a
    public final AbstractC3250C getReturnType() {
        AbstractC3250C abstractC3250C = this.f2383g;
        kotlin.jvm.internal.l.c(abstractC3250C);
        return abstractC3250C;
    }

    @Override // Bf.InterfaceC0757j
    public final boolean h0() {
        return this.f2319f0.h0();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // Ef.AbstractC0814q, Bf.InterfaceC0758k
    public final InterfaceC0758k d() {
        return this.f2317d0;
    }
}
