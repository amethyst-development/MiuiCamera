package T8;

import J6.i;
import a7.j;
import a7.m;
import a7.p;
import fc.C2588a;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends p {
    @Override // a7.p
    public final i a(i iVar) {
        if (iVar.c() || iVar.y() || iVar.f3983a != C2588a.class) {
            return iVar;
        }
        i iVarH = iVar.h(0);
        int i10 = j.f10731l;
        if (iVarH == null) {
            throw new IllegalArgumentException("Missing referencedType");
        }
        if (iVar instanceof m) {
            return new j((m) iVar, iVarH);
        }
        throw new IllegalArgumentException("Cannot upgrade from an instance of " + iVar.getClass());
    }
}
