package Ef;

import Bf.InterfaceC0767u;
import java.util.Collection;
import java.util.Iterator;
import lf.InterfaceC2906a;
import rg.m0;

/* JADX INFO: renamed from: Ef.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0818v implements InterfaceC2906a<Collection<InterfaceC0767u>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f2374a;
    public final /* synthetic */ AbstractC0820x b;

    public C0818v(AbstractC0820x abstractC0820x, m0 m0Var) {
        this.b = abstractC0820x;
        this.f2374a = m0Var;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final Collection<InterfaceC0767u> invoke() {
        Ag.f fVar = new Ag.f();
        Iterator<? extends InterfaceC0767u> it = this.b.k().iterator();
        while (it.hasNext()) {
            fVar.add(it.next().b(this.f2374a));
        }
        return fVar;
    }
}
