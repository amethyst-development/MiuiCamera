package tg;

import Bf.A;
import Bf.AbstractC0763p;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.P;
import Bf.T;
import Bf.U;
import Bf.d0;
import Bf.r;
import Ef.AbstractC0820x;
import Ef.S;
import ag.C1199f;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;
import rg.i0;

/* JADX INFO: renamed from: tg.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3386b extends S {

    /* JADX INFO: renamed from: tg.b$a */
    public static final class a implements InterfaceC0767u.a<T> {
        public a() {
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a<T> a(r visibility) {
            l.f(visibility, "visibility");
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a b(InterfaceC0751d interfaceC0751d) {
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u build() {
            return C3386b.this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a<T> c(i0 substitution) {
            l.f(substitution, "substitution");
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a<T> d() {
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a<T> e(A modality) {
            l.f(modality, "modality");
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a<T> f(Cf.h additionalAnnotations) {
            l.f(additionalAnnotations, "additionalAnnotations");
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a<T> g(AbstractC3250C type) {
            l.f(type, "type");
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a h(InterfaceC0752e owner) {
            l.f(owner, "owner");
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a<T> i() {
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a j() {
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a<T> k(List<? extends d0> list) {
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a<T> l(P p10) {
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a<T> m() {
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a n() {
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a o() {
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a<T> p(C1199f name) {
            l.f(name, "name");
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a<T> q(InterfaceC0749b.a kind) {
            l.f(kind, "kind");
            return this;
        }

        @Override // Bf.InterfaceC0767u.a
        public final InterfaceC0767u.a<T> r() {
            return this;
        }
    }

    @Override // Ef.S, Ef.AbstractC0820x
    /* JADX INFO: renamed from: B0 */
    public final /* bridge */ /* synthetic */ InterfaceC0767u I(InterfaceC0752e interfaceC0752e, A a10, AbstractC0763p abstractC0763p) {
        I(interfaceC0752e, a10, abstractC0763p);
        return this;
    }

    @Override // Ef.S, Ef.AbstractC0820x
    public final AbstractC0820x C0(InterfaceC0749b.a kind, InterfaceC0758k newOwner, InterfaceC0767u interfaceC0767u, U u10, Cf.h annotations, C1199f c1199f) {
        l.f(newOwner, "newOwner");
        l.f(kind, "kind");
        l.f(annotations, "annotations");
        return this;
    }

    @Override // Ef.S, Ef.AbstractC0820x, Bf.InterfaceC0749b
    public final /* bridge */ /* synthetic */ InterfaceC0749b I(InterfaceC0752e interfaceC0752e, A a10, AbstractC0763p abstractC0763p) {
        I(interfaceC0752e, a10, abstractC0763p);
        return this;
    }

    @Override // Ef.S
    /* JADX INFO: renamed from: L0 */
    public final T I(InterfaceC0752e newOwner, A a10, AbstractC0763p visibility) {
        l.f(newOwner, "newOwner");
        l.f(visibility, "visibility");
        return this;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0749b
    public final void N(Collection<? extends InterfaceC0749b> overriddenDescriptors) {
        l.f(overriddenDescriptors, "overriddenDescriptors");
    }

    @Override // Ef.S, Ef.AbstractC0820x, Bf.InterfaceC0767u
    public final InterfaceC0767u.a<T> P() {
        return new a();
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0748a
    public final <V> V R(InterfaceC0748a.InterfaceC0012a<V> interfaceC0012a) {
        return null;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0767u
    public final boolean isSuspend() {
        return false;
    }
}
