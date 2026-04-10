package Ef;

import Bf.X;
import Ef.AbstractC0808k;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: Ef.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0805h implements InterfaceC2906a<rg.a0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qg.l f2345a;
    public final /* synthetic */ X.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC0808k f2346c;

    public C0805h(AbstractC0808k abstractC0808k, qg.l lVar, X.a aVar) {
        this.f2346c = abstractC0808k;
        this.f2345a = lVar;
        this.b = aVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final rg.a0 invoke() {
        return new AbstractC0808k.a(this.f2346c, this.f2345a, this.b);
    }
}
