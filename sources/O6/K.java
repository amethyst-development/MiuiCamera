package O6;

import java.io.IOException;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class K extends E<b7.C> {
    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        EnumC3751l enumC3751lY;
        b7.C cJ = gVar.j(abstractC3748i);
        if (abstractC3748i.P(EnumC3751l.FIELD_NAME)) {
            cJ.L();
            do {
                cJ.d0(abstractC3748i);
                enumC3751lY = abstractC3748i.Y();
            } while (enumC3751lY == EnumC3751l.FIELD_NAME);
            EnumC3751l enumC3751l = EnumC3751l.END_OBJECT;
            if (enumC3751lY != enumC3751l) {
                throw J6.g.Y(gVar.f3951f, enumC3751l, "Expected END_OBJECT after copying contents of a JsonParser into TokenBuffer, got " + enumC3751lY);
            }
            cJ.q();
        } else {
            cJ.d0(abstractC3748i);
        }
        return cJ;
    }

    @Override // O6.E, J6.j
    public final a7.f n() {
        return a7.f.e;
    }
}
