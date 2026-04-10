package fg;

import Bf.C0766t;
import Bf.InterfaceC0752e;
import rg.AbstractC3250C;
import rg.J;
import tg.C3393i;
import tg.EnumC3392h;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends AbstractC2603B<Integer> {
    public y(int i10) {
        super(Integer.valueOf(i10));
    }

    @Override // fg.AbstractC2610g
    public final AbstractC3250C a(Bf.B module) {
        kotlin.jvm.internal.l.f(module, "module");
        InterfaceC0752e interfaceC0752eA = C0766t.a(module, m.a.f30474T);
        J jM = interfaceC0752eA != null ? interfaceC0752eA.m() : null;
        return jM == null ? C3393i.c(EnumC3392h.NOT_FOUND_UNSIGNED_TYPE, "UInt") : jM;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // fg.AbstractC2610g
    public final String toString() {
        return ((Number) this.f22162a).intValue() + ".toUInt()";
    }
}
