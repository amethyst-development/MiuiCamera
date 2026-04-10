package tg;

import Bf.A;
import Bf.AbstractC0763p;
import Bf.C0764q;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0760m;
import Bf.M;
import Bf.P;
import Bf.U;
import Bf.Z;
import Bf.d0;
import Bf.r;
import Ef.C0817u;
import Ef.N;
import Ef.O;
import Xe.w;
import ag.C1199f;
import fg.AbstractC2610g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;
import rg.m0;

/* JADX INFO: renamed from: tg.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3388d implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N f28544a;

    public C3388d() {
        C3393i c3393i = C3393i.f28580a;
        N nD0 = N.D0(C3393i.f28581c, A.f1183c, C0764q.e, true, C1199f.i("<Error property>"), InterfaceC0749b.a.f1208a, U.f1202v);
        C3390f c3390f = C3393i.e;
        w wVar = w.f10168a;
        nD0.H0(c3390f, wVar, null, null, wVar);
        this.f28544a = nD0;
    }

    @Override // Bf.InterfaceC0749b
    public final InterfaceC0749b I(InterfaceC0752e interfaceC0752e, A a10, AbstractC0763p abstractC0763p) {
        return this.f28544a.I(interfaceC0752e, a10, abstractC0763p);
    }

    @Override // Bf.M
    public final C0817u K() {
        return this.f28544a.f2282V;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Collection<? extends Bf.b> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Bf.InterfaceC0749b
    public final void N(Collection<? extends InterfaceC0749b> collection) {
        this.f28544a.f2286k = collection;
    }

    @Override // Bf.InterfaceC0748a
    public final <V> V R(InterfaceC0748a.InterfaceC0012a<V> interfaceC0012a) {
        this.f28544a.getClass();
        return null;
    }

    @Override // Bf.f0
    public final boolean V() {
        return this.f28544a.f2293r;
    }

    @Override // Bf.InterfaceC0748a
    public final P Z() {
        return this.f28544a.f2295t;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Bf.InterfaceC0748a, Bf.InterfaceC0758k
    public final InterfaceC0748a a() {
        return this.f28544a.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b(Lrg/m0;)LBf/l; */
    @Override // Bf.W
    public final M b(m0 substitutor) {
        l.f(substitutor, "substitutor");
        return this.f28544a.b(substitutor);
    }

    @Override // Bf.InterfaceC0748a
    public final P b0() {
        return this.f28544a.f2296u;
    }

    @Override // Bf.InterfaceC0758k
    public final InterfaceC0758k d() {
        return this.f28544a.d();
    }

    @Override // Bf.InterfaceC0748a
    public final List<d0> e() {
        return this.f28544a.e();
    }

    @Override // Bf.InterfaceC0772z
    public final boolean e0() {
        this.f28544a.getClass();
        return false;
    }

    @Override // Bf.InterfaceC0772z
    public final A f() {
        return this.f28544a.f();
    }

    @Override // Cf.a
    public final Cf.h getAnnotations() {
        Cf.h annotations = this.f28544a.getAnnotations();
        l.e(annotations, "<get-annotations>(...)");
        return annotations;
    }

    @Override // Bf.M
    public final O getGetter() {
        return this.f28544a.f2298x;
    }

    @Override // Bf.InterfaceC0749b
    public final InterfaceC0749b.a getKind() {
        return this.f28544a.getKind();
    }

    @Override // Bf.InterfaceC0758k
    public final C1199f getName() {
        return this.f28544a.getName();
    }

    @Override // Bf.InterfaceC0748a
    public final AbstractC3250C getReturnType() {
        return this.f28544a.getReturnType();
    }

    @Override // Bf.M
    public final Bf.O getSetter() {
        return this.f28544a.f2299y;
    }

    @Override // Bf.InterfaceC0761n
    public final U getSource() {
        return this.f28544a.getSource();
    }

    @Override // Bf.c0
    public final AbstractC3250C getType() {
        return this.f28544a.getType();
    }

    @Override // Bf.InterfaceC0748a
    public final List<Z> getTypeParameters() {
        return this.f28544a.getTypeParameters();
    }

    @Override // Bf.InterfaceC0762o, Bf.InterfaceC0772z
    public final r getVisibility() {
        return this.f28544a.getVisibility();
    }

    @Override // Bf.e0
    public final boolean isConst() {
        return this.f28544a.f2290o;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean isExternal() {
        return this.f28544a.isExternal();
    }

    @Override // Bf.InterfaceC0748a
    public final boolean j0() {
        this.f28544a.getClass();
        return false;
    }

    @Override // Bf.InterfaceC0749b, Bf.InterfaceC0748a
    public final Collection<? extends M> k() {
        return this.f28544a.k();
    }

    @Override // Bf.InterfaceC0772z
    public final boolean m0() {
        return this.f28544a.f2291p;
    }

    @Override // Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d) {
        N n5 = this.f28544a;
        n5.getClass();
        return (R) interfaceC0760m.g(n5, d);
    }

    @Override // Bf.M
    public final ArrayList o() {
        return this.f28544a.o();
    }

    @Override // Bf.e0
    public final AbstractC2610g<?> q0() {
        return this.f28544a.q0();
    }

    @Override // Bf.e0
    public final boolean w() {
        return this.f28544a.f2337f;
    }

    @Override // Bf.InterfaceC0748a
    public final List<P> w0() {
        return this.f28544a.w0();
    }

    @Override // Bf.e0
    public final boolean x0() {
        return this.f28544a.f2289n;
    }

    @Override // Bf.M
    public final C0817u y() {
        return this.f28544a.f2283W;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // Bf.InterfaceC0749b, Bf.InterfaceC0748a, Bf.InterfaceC0758k
    public final InterfaceC0749b a() {
        return this.f28544a.a();
    }

    @Override // Bf.InterfaceC0758k
    public final InterfaceC0758k a() {
        return this.f28544a.a();
    }

    @Override // Bf.M, Bf.InterfaceC0749b, Bf.InterfaceC0748a, Bf.InterfaceC0758k
    public final M a() {
        return this.f28544a.a();
    }
}
