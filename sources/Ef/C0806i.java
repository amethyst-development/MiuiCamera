package Ef;

import kg.q;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: Ef.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0806i implements InterfaceC2906a<kg.i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0807j f2347a;

    public C0806i(C0807j c0807j) {
        this.f2347a = c0807j;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final kg.i invoke() {
        StringBuilder sb2 = new StringBuilder("Scope for type parameter ");
        C0807j c0807j = this.f2347a;
        sb2.append(c0807j.f2348a.b());
        return q.a.a(sb2.toString(), c0807j.b.getUpperBounds());
    }
}
