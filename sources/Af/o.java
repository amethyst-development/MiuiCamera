package Af;

import Bf.C0766t;
import Bf.D;
import Ef.I;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.J;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends Lambda implements InterfaceC2906a<J> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f960a;
    public final /* synthetic */ qg.c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(n nVar, qg.c cVar) {
        super(0);
        this.f960a = nVar;
        this.b = cVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final J invoke() {
        n nVar = this.f960a;
        I i10 = nVar.g().f947a;
        f.d.getClass();
        return C0766t.c(i10, f.f939h, new D(this.b, nVar.g().f947a)).m();
    }
}
