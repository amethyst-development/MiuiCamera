package U6;

import J6.InterfaceC0893c;
import J6.i;
import java.io.IOException;
import y6.InterfaceC3664E;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public static Object a(i iVar, AbstractC3748i abstractC3748i) throws IOException {
        Class<?> cls = iVar.f3983a;
        EnumC3751l enumC3751lE = abstractC3748i.e();
        if (enumC3751lE == null) {
            return null;
        }
        switch (enumC3751lE.ordinal()) {
            case 7:
                if (cls.isAssignableFrom(String.class)) {
                    return abstractC3748i.C();
                }
                return null;
            case 8:
                if (cls.isAssignableFrom(Integer.class)) {
                    return Integer.valueOf(abstractC3748i.t());
                }
                return null;
            case 9:
                if (cls.isAssignableFrom(Double.class)) {
                    return Double.valueOf(abstractC3748i.q());
                }
                return null;
            case 10:
                if (cls.isAssignableFrom(Boolean.class)) {
                    return Boolean.TRUE;
                }
                return null;
            case 11:
                if (cls.isAssignableFrom(Boolean.class)) {
                    return Boolean.FALSE;
                }
                return null;
            default:
                return null;
        }
    }

    public abstract Object b(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException;

    public abstract Object c(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException;

    public abstract Object d(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException;

    public abstract Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException;

    public abstract e f(InterfaceC0893c interfaceC0893c);

    public abstract Class<?> g();

    public abstract String h();

    public abstract f i();

    public abstract InterfaceC3664E.a j();

    public boolean k() {
        return g() != null;
    }
}
