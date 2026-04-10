package fg;

import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends AbstractC2610g<Float> {
    public l(float f10) {
        super(Float.valueOf(f10));
    }

    @Override // fg.AbstractC2610g
    public final AbstractC3250C a(Bf.B module) {
        kotlin.jvm.internal.l.f(module, "module");
        yf.j jVarJ = module.j();
        jVarJ.getClass();
        return jVarJ.s(yf.k.FLOAT);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // fg.AbstractC2610g
    public final String toString() {
        return ((Number) this.f22162a).floatValue() + ".toFloat()";
    }
}
