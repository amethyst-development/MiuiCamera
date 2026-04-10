package rg;

import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import qg.c;

/* JADX INFO: renamed from: rg.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3253F extends r0 {
    public final qg.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lambda f27979c;
    public final qg.i<AbstractC3250C> d;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.a */
    /* JADX WARN: Multi-variable type inference failed */
    public C3253F(qg.c storageManager, InterfaceC2906a interfaceC2906a) {
        kotlin.jvm.internal.l.f(storageManager, "storageManager");
        this.b = storageManager;
        this.f27979c = (Lambda) interfaceC2906a;
        this.d = storageManager.e(interfaceC2906a);
    }

    @Override // rg.AbstractC3250C
    public final AbstractC3250C F0(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C3253F(this.b, new Af.g(1, kotlinTypeRefiner, this));
    }

    @Override // rg.r0
    public final AbstractC3250C H0() {
        return this.d.invoke();
    }

    @Override // rg.r0
    public final boolean I0() {
        c.f fVar = (c.f) this.d;
        return (fVar.f27757c == c.l.f27760a || fVar.f27757c == c.l.b) ? false : true;
    }
}
