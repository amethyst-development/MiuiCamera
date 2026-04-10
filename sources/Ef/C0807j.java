package Ef;

import ag.C1199f;
import java.util.Collections;
import java.util.List;
import lf.InterfaceC2906a;
import qg.c;
import rg.C3251D;

/* JADX INFO: renamed from: Ef.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0807j implements InterfaceC2906a<rg.J> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1199f f2348a;
    public final /* synthetic */ AbstractC0808k b;

    public C0807j(AbstractC0808k abstractC0808k, C1199f c1199f) {
        this.b = abstractC0808k;
        this.f2348a = c1199f;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final rg.J invoke() {
        rg.Y.b.getClass();
        rg.Y y10 = rg.Y.f27991c;
        rg.a0 a0VarI = this.b.i();
        List listEmptyList = Collections.emptyList();
        C0806i c0806i = new C0806i(this);
        c.a NO_LOCKS = qg.c.e;
        kotlin.jvm.internal.l.e(NO_LOCKS, "NO_LOCKS");
        return C3251D.f(listEmptyList, new kg.h(NO_LOCKS, c0806i), y10, a0VarI, false);
    }
}
