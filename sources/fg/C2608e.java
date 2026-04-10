package fg;

import java.util.Arrays;
import rg.AbstractC3250C;

/* JADX INFO: renamed from: fg.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2608e extends p<Character> {
    @Override // fg.AbstractC2610g
    public final AbstractC3250C a(Bf.B module) {
        kotlin.jvm.internal.l.f(module, "module");
        yf.j jVarJ = module.j();
        jVarJ.getClass();
        return jVarJ.s(yf.k.CHAR);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // fg.AbstractC2610g
    public final String toString() {
        String strValueOf;
        T t10 = this.f22162a;
        Integer numValueOf = Integer.valueOf(((Character) t10).charValue());
        char cCharValue = ((Character) t10).charValue();
        if (cCharValue == '\b') {
            strValueOf = "\\b";
        } else if (cCharValue == '\t') {
            strValueOf = "\\t";
        } else if (cCharValue == '\n') {
            strValueOf = "\\n";
        } else if (cCharValue == '\f') {
            strValueOf = "\\f";
        } else if (cCharValue == '\r') {
            strValueOf = "\\r";
        } else {
            byte type = (byte) Character.getType(cCharValue);
            strValueOf = (type == 0 || type == 13 || type == 14 || type == 15 || type == 16 || type == 18 || type == 19) ? "?" : String.valueOf(cCharValue);
        }
        return String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{numValueOf, strValueOf}, 2));
    }
}
