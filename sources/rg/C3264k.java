package rg;

import A.M2;
import sf.InterfaceC3332d;

/* JADX INFO: renamed from: rg.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3264k extends W<C3264k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Cf.h f28020a;

    public C3264k(Cf.h annotations) {
        kotlin.jvm.internal.l.f(annotations, "annotations");
        this.f28020a = annotations;
    }

    @Override // rg.W
    public final C3264k a(W w5) {
        C3264k c3264k = (C3264k) w5;
        return c3264k == null ? this : new C3264k(M2.e(this.f28020a, c3264k.f28020a));
    }

    @Override // rg.W
    public final InterfaceC3332d<? extends C3264k> b() {
        return kotlin.jvm.internal.D.f23411a.b(C3264k.class);
    }

    @Override // rg.W
    public final C3264k c(W w5) {
        if (kotlin.jvm.internal.l.a((C3264k) w5, this)) {
            return this;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3264k) {
            return kotlin.jvm.internal.l.a(((C3264k) obj).f28020a, this.f28020a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f28020a.hashCode();
    }
}
