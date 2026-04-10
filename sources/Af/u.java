package Af;

import Cf.h;
import Ef.I;
import Xe.G;
import ag.C1195b;
import ag.C1199f;
import fg.C2604a;
import fg.C2605b;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends Lambda implements InterfaceC2906a<Cf.h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f965a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(n nVar) {
        super(0);
        this.f965a = nVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final Cf.h invoke() {
        I i10 = this.f965a.f954a;
        C1199f c1199f = Cf.g.f1736a;
        yf.j jVar = i10.d;
        kotlin.jvm.internal.l.f(jVar, "<this>");
        List listQ = Bg.l.q(new Cf.j(jVar, m.a.f30493m, G.L(new We.j(Cf.g.f1736a, new fg.v("This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version")), new We.j(Cf.g.b, new C2604a(new Cf.j(jVar, m.a.f30495o, G.L(new We.j(Cf.g.d, new fg.v("")), new We.j(Cf.g.e, new C2605b(Xe.w.f10168a, new Cf.f(jVar))))))), new We.j(Cf.g.f1737c, new fg.j(C1195b.j(m.a.f30494n), C1199f.f("WARNING"))))));
        return listQ.isEmpty() ? h.a.f1738a : new Cf.i(listQ);
    }
}
