package O6;

import java.io.IOException;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends B<Object> {
    public static final u d = new u(Object.class);

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        if (!abstractC3748i.P(EnumC3751l.FIELD_NAME)) {
            abstractC3748i.c0();
            return null;
        }
        while (true) {
            EnumC3751l enumC3751lY = abstractC3748i.Y();
            if (enumC3751lY == null || enumC3751lY == EnumC3751l.END_OBJECT) {
                return null;
            }
            abstractC3748i.c0();
        }
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        int iF = abstractC3748i.f();
        if (iF == 1 || iF == 3 || iF == 5) {
            return eVar.b(abstractC3748i, gVar);
        }
        return null;
    }

    @Override // J6.j
    public final Boolean o(J6.f fVar) {
        return Boolean.FALSE;
    }
}
