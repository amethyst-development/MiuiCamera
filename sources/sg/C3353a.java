package sg;

import rg.Z;
import sg.e;
import sg.g;

/* JADX INFO: renamed from: sg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3353a {
    public static Z a(boolean z4, boolean z7, o oVar, e eVar, g.a aVar, int i10) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        boolean z10 = z7;
        if ((i10 & 4) != 0) {
            oVar = o.f28369a;
        }
        o typeSystemContext = oVar;
        if ((i10 & 8) != 0) {
            eVar = e.a.f28357a;
        }
        e kotlinTypePreparator = eVar;
        if ((i10 & 16) != 0) {
            aVar = g.a.f28358a;
        }
        g.a kotlinTypeRefiner = aVar;
        kotlin.jvm.internal.l.f(typeSystemContext, "typeSystemContext");
        kotlin.jvm.internal.l.f(kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new Z(z4, z10, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }
}
