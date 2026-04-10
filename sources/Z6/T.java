package Z6;

import java.io.IOException;
import java.util.TimeZone;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class T extends P<TimeZone> {
    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        abstractC3745f.O(((TimeZone) obj).getID());
    }

    @Override // Z6.P, J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        TimeZone timeZone = (TimeZone) obj;
        H6.c cVarD = hVar.d(timeZone, EnumC3751l.VALUE_STRING);
        cVarD.b = TimeZone.class;
        H6.c cVarE = hVar.e(abstractC3745f, cVarD);
        abstractC3745f.O(timeZone.getID());
        hVar.f(abstractC3745f, cVarE);
    }
}
