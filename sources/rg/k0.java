package rg;

import Cf.h;
import java.util.Arrays;
import java.util.List;
import tg.C3390f;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 {
    public static final J a(AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        q0 q0VarG0 = abstractC3250C.G0();
        J j10 = q0VarG0 instanceof J ? (J) q0VarG0 : null;
        if (j10 != null) {
            return j10;
        }
        throw new IllegalStateException(("This is should be simple type: " + abstractC3250C).toString());
    }

    public static final J b(J j10, List<? extends f0> newArguments, Y newAttributes) {
        kotlin.jvm.internal.l.f(j10, "<this>");
        kotlin.jvm.internal.l.f(newArguments, "newArguments");
        kotlin.jvm.internal.l.f(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == j10.C0()) {
            return j10;
        }
        if (newArguments.isEmpty()) {
            return j10.J0(newAttributes);
        }
        if (!(j10 instanceof C3390f)) {
            return C3251D.e(newAttributes, j10.D0(), newArguments, j10.E0(), null);
        }
        C3390f c3390f = (C3390f) j10;
        String[] strArr = c3390f.f28547g;
        return new C3390f(c3390f.b, c3390f.f28545c, c3390f.d, newArguments, c3390f.f28546f, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static AbstractC3250C c(AbstractC3250C abstractC3250C, List list, Cf.h newAnnotations, int i10) {
        if ((i10 & 2) != 0) {
            newAnnotations = abstractC3250C.getAnnotations();
        }
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        kotlin.jvm.internal.l.f(newAnnotations, "newAnnotations");
        if ((list.isEmpty() || list == abstractC3250C.B0()) && newAnnotations == abstractC3250C.getAnnotations()) {
            return abstractC3250C;
        }
        Y yC0 = abstractC3250C.C0();
        if ((newAnnotations instanceof Cf.l) && newAnnotations.isEmpty()) {
            newAnnotations = h.a.f1738a;
        }
        Y yS = Bg.l.s(yC0, newAnnotations);
        q0 q0VarG0 = abstractC3250C.G0();
        if (q0VarG0 instanceof AbstractC3275w) {
            AbstractC3275w abstractC3275w = (AbstractC3275w) q0VarG0;
            return C3251D.c(b(abstractC3275w.b, list, yS), b(abstractC3275w.f28034c, list, yS));
        }
        if (q0VarG0 instanceof J) {
            return b((J) q0VarG0, list, yS);
        }
        throw new We.h();
    }

    public static /* synthetic */ J d(J j10, List list, Y y10, int i10) {
        if ((i10 & 1) != 0) {
            list = j10.B0();
        }
        if ((i10 & 2) != 0) {
            y10 = j10.C0();
        }
        return b(j10, list, y10);
    }
}
