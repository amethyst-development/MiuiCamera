package Fg;

import Eg.C;
import Eg.I0;
import Eg.J;
import Eg.L;
import Eg.O;
import Eg.X;
import Eg.Z;
import Jg.i;
import Jg.p;
import Jg.q;
import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g extends C implements O {
    public Z j(long j10, I0 i02, InterfaceC1191h interfaceC1191h) {
        return L.f2435a.j(j10, i02, interfaceC1191h);
    }

    public abstract g k();

    @Override // Eg.C
    public C limitedParallelism(int i10, String str) {
        i.d(i10);
        return str != null ? new q(this, str) : this;
    }

    @Override // Eg.C
    public String toString() {
        g gVarK;
        String str;
        Lg.c cVar = X.f2441a;
        g gVar = p.f4119a;
        if (this == gVar) {
            str = "Dispatchers.Main";
        } else {
            try {
                gVarK = gVar.k();
            } catch (UnsupportedOperationException unused) {
                gVarK = null;
            }
            str = this == gVarK ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        return getClass().getSimpleName() + '@' + J.c(this);
    }
}
