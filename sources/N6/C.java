package N6;

import java.io.IOException;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class C extends O6.B<Object> {
    public final J6.i d;
    public final String e;

    public C(J6.i iVar, String str) {
        super(iVar);
        this.d = iVar;
        this.e = str;
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        Object objR;
        if (abstractC3748i.e() == EnumC3751l.VALUE_EMBEDDED_OBJECT && ((objR = abstractC3748i.r()) == null || this.d.f3983a.isAssignableFrom(objR.getClass()))) {
            return objR;
        }
        gVar.i(this.e);
        throw null;
    }
}
