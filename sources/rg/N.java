package rg;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import rg.C3270q;

/* JADX INFO: loaded from: classes6.dex */
public final class N {
    public static final q0 a(q0 q0Var, boolean z4) {
        kotlin.jvm.internal.l.f(q0Var, "<this>");
        C3270q c3270qA = C3270q.a.a(q0Var, z4);
        if (c3270qA != null) {
            return c3270qA;
        }
        J jB = b(q0Var);
        return jB != null ? jB : q0Var.H0(false);
    }

    public static final J b(q0 q0Var) {
        C3248A c3248a;
        a0 a0VarD0 = q0Var.D0();
        C3248A c3248a2 = a0VarD0 instanceof C3248A ? (C3248A) a0VarD0 : null;
        if (c3248a2 == null) {
            return null;
        }
        LinkedHashSet<AbstractC3250C> linkedHashSet = c3248a2.b;
        ArrayList arrayList = new ArrayList(Xe.m.y(linkedHashSet, 10));
        boolean z4 = false;
        for (AbstractC3250C abstractC3250CA : linkedHashSet) {
            if (o0.f(abstractC3250CA)) {
                abstractC3250CA = a(abstractC3250CA.G0(), false);
                z4 = true;
            }
            arrayList.add(abstractC3250CA);
        }
        if (z4) {
            AbstractC3250C abstractC3250CA2 = c3248a2.f27967a;
            if (abstractC3250CA2 == null) {
                abstractC3250CA2 = null;
            } else if (o0.f(abstractC3250CA2)) {
                abstractC3250CA2 = a(abstractC3250CA2.G0(), false);
            }
            arrayList.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList);
            linkedHashSet2.hashCode();
            c3248a = new C3248A(linkedHashSet2);
            c3248a.f27967a = abstractC3250CA2;
        } else {
            c3248a = null;
        }
        if (c3248a == null) {
            return null;
        }
        return c3248a.e();
    }

    public static final J c(J j10, J abbreviatedType) {
        kotlin.jvm.internal.l.f(j10, "<this>");
        kotlin.jvm.internal.l.f(abbreviatedType, "abbreviatedType");
        return Eg.J.f(j10) ? j10 : new C3254a(j10, abbreviatedType);
    }
}
