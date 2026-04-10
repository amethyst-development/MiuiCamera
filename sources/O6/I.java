package O6;

import java.io.IOException;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class I extends E<String> {
    public static final I d = new I(String.class);

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        return abstractC3748i.P(EnumC3751l.VALUE_STRING) ? abstractC3748i.C() : abstractC3748i.P(EnumC3751l.START_ARRAY) ? C(abstractC3748i, gVar) : X(abstractC3748i, gVar, this);
    }

    @Override // O6.E, O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        return abstractC3748i.P(EnumC3751l.VALUE_STRING) ? abstractC3748i.C() : abstractC3748i.P(EnumC3751l.START_ARRAY) ? C(abstractC3748i, gVar) : X(abstractC3748i, gVar, this);
    }

    @Override // J6.j
    public final Object j(J6.g gVar) throws J6.k {
        return "";
    }

    @Override // J6.j
    public final boolean m() {
        return true;
    }

    @Override // O6.E, J6.j
    public final a7.f n() {
        return a7.f.f10722j;
    }
}
