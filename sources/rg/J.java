package rg;

import cg.AbstractC1455c;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public abstract class J extends q0 implements ug.h, ug.i {
    /* JADX DEBUG: Method merged with bridge method: H0(Z)Lrg/q0; */
    @Override // rg.q0
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public abstract J H0(boolean z4);

    /* JADX DEBUG: Method merged with bridge method: J0(Lrg/Y;)Lrg/q0; */
    @Override // rg.q0
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public abstract J J0(Y y10);

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<Cf.c> it = getAnnotations().iterator();
        while (it.hasNext()) {
            String[] strArr = {"[", AbstractC1455c.f11845c.x(it.next(), null), "] "};
            for (int i10 = 0; i10 < 3; i10++) {
                sb2.append(strArr[i10]);
            }
        }
        sb2.append(D0());
        if (!B0().isEmpty()) {
            Xe.u.Y(B0(), sb2, ", ", (124 & 4) != 0 ? "" : "<", (124 & 8) != 0 ? "" : ">", -1, "...", (124 & 64) != 0 ? null : null);
        }
        if (E0()) {
            sb2.append("?");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
