package fg;

import java.util.List;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;
import yf.m;

/* JADX INFO: renamed from: fg.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C2605b extends AbstractC2610g<List<? extends AbstractC2610g<?>>> {
    public final Lambda b;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.l<? super Bf.B, ? extends rg.C> */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2605b(List<? extends AbstractC2610g<?>> list, lf.l<? super Bf.B, ? extends AbstractC3250C> computeType) {
        super(list);
        kotlin.jvm.internal.l.f(computeType, "computeType");
        this.b = (Lambda) computeType;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.internal.n, lf.l] */
    @Override // fg.AbstractC2610g
    public final AbstractC3250C a(Bf.B module) {
        kotlin.jvm.internal.l.f(module, "module");
        AbstractC3250C abstractC3250C = (AbstractC3250C) this.b.invoke(module);
        if (!yf.j.y(abstractC3250C) && !yf.j.F(abstractC3250C) && !yf.j.B(abstractC3250C, m.a.f30476V.i()) && !yf.j.B(abstractC3250C, m.a.f30477W.i()) && !yf.j.B(abstractC3250C, m.a.f30478X.i())) {
            yf.j.B(abstractC3250C, m.a.f30479Y.i());
        }
        return abstractC3250C;
    }
}
