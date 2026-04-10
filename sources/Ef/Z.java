package Ef;

import Bf.C0764q;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0759l;
import Bf.InterfaceC0760m;
import Bf.InterfaceC0767u;
import Bf.U;
import Bf.d0;
import ag.C1199f;
import fg.AbstractC2610g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import lf.InterfaceC2906a;
import rg.AbstractC3250C;
import rg.m0;
import zf.C3792e;

/* JADX INFO: loaded from: classes6.dex */
public class Z extends a0 implements d0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2327i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AbstractC3250C f2328j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d0 f2329k;

    public static final class a extends Z {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final We.n f2330l;

        public a(InterfaceC0767u interfaceC0767u, d0 d0Var, int i10, Cf.h hVar, C1199f c1199f, AbstractC3250C abstractC3250C, boolean z4, boolean z7, boolean z10, AbstractC3250C abstractC3250C2, Bf.U u10, InterfaceC2906a interfaceC2906a) {
            super(interfaceC0767u, d0Var, i10, hVar, c1199f, abstractC3250C, z4, z7, z10, abstractC3250C2, u10);
            this.f2330l = Ag.a.w(interfaceC2906a);
        }

        @Override // Ef.Z, Bf.d0
        public final d0 Q(C3792e c3792e, C1199f c1199f, int i10) {
            Cf.h annotations = getAnnotations();
            kotlin.jvm.internal.l.e(annotations, "annotations");
            AbstractC3250C type = getType();
            kotlin.jvm.internal.l.e(type, "type");
            boolean zM = M();
            U.a aVar = Bf.U.f1202v;
            Y y10 = new Y(this);
            return new a(c3792e, null, i10, annotations, c1199f, type, zM, this.f2326h, this.f2327i, this.f2328j, aVar, y10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(InterfaceC0748a containingDeclaration, d0 d0Var, int i10, Cf.h annotations, C1199f name, AbstractC3250C outType, boolean z4, boolean z7, boolean z10, AbstractC3250C abstractC3250C, Bf.U source) {
        super(containingDeclaration, annotations, name, outType, source);
        kotlin.jvm.internal.l.f(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.f(annotations, "annotations");
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(outType, "outType");
        kotlin.jvm.internal.l.f(source, "source");
        this.f2324f = i10;
        this.f2325g = z4;
        this.f2326h = z7;
        this.f2327i = z10;
        this.f2328j = abstractC3250C;
        this.f2329k = d0Var == null ? this : d0Var;
    }

    @Override // Bf.d0
    public final boolean M() {
        if (this.f2325g) {
            InterfaceC0749b.a kind = ((InterfaceC0749b) d()).getKind();
            kind.getClass();
            if (kind != InterfaceC0749b.a.b) {
                return true;
            }
        }
        return false;
    }

    @Override // Bf.d0
    public d0 Q(C3792e c3792e, C1199f c1199f, int i10) {
        Cf.h annotations = getAnnotations();
        kotlin.jvm.internal.l.e(annotations, "annotations");
        AbstractC3250C type = getType();
        kotlin.jvm.internal.l.e(type, "type");
        boolean zM = M();
        U.a aVar = Bf.U.f1202v;
        return new Z(c3792e, null, i10, annotations, c1199f, type, zM, this.f2326h, this.f2327i, this.f2328j, aVar);
    }

    @Override // Bf.W
    public final InterfaceC0759l b(m0 substitutor) {
        kotlin.jvm.internal.l.f(substitutor, "substitutor");
        if (substitutor.f28023a.e()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // Bf.d0
    public final int getIndex() {
        return this.f2324f;
    }

    @Override // Bf.InterfaceC0762o, Bf.InterfaceC0772z
    public final Bf.r getVisibility() {
        C0764q.i LOCAL = C0764q.f1230f;
        kotlin.jvm.internal.l.e(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // Bf.InterfaceC0748a
    public final Collection<d0> k() {
        Collection<? extends InterfaceC0748a> collectionK = d().k();
        kotlin.jvm.internal.l.e(collectionK, "containingDeclaration.overriddenDescriptors");
        Collection<? extends InterfaceC0748a> collection = collectionK;
        ArrayList arrayList = new ArrayList(Xe.m.y(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC0748a) it.next()).e().get(this.f2324f));
        }
        return arrayList;
    }

    @Override // Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d) {
        return (R) interfaceC0760m.a(this, d);
    }

    @Override // Bf.e0
    public final /* bridge */ /* synthetic */ AbstractC2610g q0() {
        return null;
    }

    @Override // Bf.d0
    public final boolean r0() {
        return this.f2327i;
    }

    @Override // Bf.d0
    public final boolean s0() {
        return this.f2326h;
    }

    @Override // Bf.d0
    public final AbstractC3250C v0() {
        return this.f2328j;
    }

    @Override // Bf.e0
    public final boolean w() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: d()LBf/k; */
    @Override // Ef.AbstractC0814q, Bf.InterfaceC0758k
    public final InterfaceC0748a d() {
        InterfaceC0758k interfaceC0758kD = super.d();
        kotlin.jvm.internal.l.d(interfaceC0758kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (InterfaceC0748a) interfaceC0758kD;
    }

    /* JADX DEBUG: Method merged with bridge method: a()LBf/a; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/k; */
    /* JADX DEBUG: Method merged with bridge method: z0()LBf/n; */
    @Override // Ef.AbstractC0814q
    public final d0 a() {
        d0 d0Var = this.f2329k;
        return d0Var == this ? this : d0Var.a();
    }
}
