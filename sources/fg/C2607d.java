package fg;

import rg.AbstractC3250C;

/* JADX INFO: renamed from: fg.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2607d extends p<Byte> {
    public C2607d(byte b) {
        super(Byte.valueOf(b));
    }

    @Override // fg.AbstractC2610g
    public final AbstractC3250C a(Bf.B module) {
        kotlin.jvm.internal.l.f(module, "module");
        yf.j jVarJ = module.j();
        jVarJ.getClass();
        return jVarJ.s(yf.k.BYTE);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // fg.AbstractC2610g
    public final String toString() {
        return ((Number) this.f22162a).intValue() + ".toByte()";
    }
}
