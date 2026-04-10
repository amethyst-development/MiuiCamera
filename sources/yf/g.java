package yf;

import Bf.I;
import java.util.Arrays;
import java.util.Collection;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements InterfaceC2906a<Collection<I>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f30422a;

    public g(j jVar) {
        this.f30422a = jVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final Collection<I> invoke() {
        j jVar = this.f30422a;
        return Arrays.asList(jVar.k().x(m.f30450k), jVar.k().x(m.f30452m), jVar.k().x(m.f30453n), jVar.k().x(m.f30451l));
    }
}
