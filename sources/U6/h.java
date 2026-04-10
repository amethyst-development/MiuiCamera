package U6;

import H6.c;
import I6.p;
import J6.InterfaceC0893c;
import java.io.IOException;
import y6.InterfaceC3664E;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    public abstract h a(InterfaceC0893c interfaceC0893c);

    public abstract String b();

    public abstract InterfaceC3664E.a c();

    public final H6.c d(Object obj, EnumC3751l enumC3751l) {
        H6.c cVar = new H6.c(obj, enumC3751l);
        int iOrdinal = c().ordinal();
        if (iOrdinal == 0) {
            cVar.e = c.a.f3318c;
            cVar.d = b();
        } else if (iOrdinal == 1) {
            cVar.e = c.a.b;
        } else if (iOrdinal == 2) {
            cVar.e = c.a.f3317a;
        } else if (iOrdinal == 3) {
            cVar.e = c.a.e;
            cVar.d = b();
        } else {
            if (iOrdinal != 4) {
                p.c();
                throw null;
            }
            cVar.e = c.a.d;
            cVar.d = b();
        }
        return cVar;
    }

    public abstract H6.c e(AbstractC3745f abstractC3745f, H6.c cVar) throws IOException;

    public abstract H6.c f(AbstractC3745f abstractC3745f, H6.c cVar) throws IOException;
}
