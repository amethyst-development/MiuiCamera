package V6;

import J6.InterfaceC0893c;
import b7.C;
import java.io.IOException;
import y6.InterfaceC3664E;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public class a extends q {
    @Override // U6.e
    public Object b(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        return o(abstractC3748i, gVar);
    }

    @Override // U6.e
    public final Object c(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        return o(abstractC3748i, gVar);
    }

    @Override // U6.e
    public Object d(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        return o(abstractC3748i, gVar);
    }

    @Override // U6.e
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        return o(abstractC3748i, gVar);
    }

    @Override // U6.e
    public U6.e f(InterfaceC0893c interfaceC0893c) {
        return interfaceC0893c == this.f8996c ? this : new a(this, interfaceC0893c);
    }

    @Override // U6.e
    public InterfaceC3664E.a j() {
        return InterfaceC3664E.a.f30249c;
    }

    public final Object o(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        String strC;
        Object objH;
        if (abstractC3748i.b() && (objH = abstractC3748i.H()) != null) {
            return l(abstractC3748i, gVar, objH);
        }
        boolean zT = abstractC3748i.T();
        boolean zT2 = abstractC3748i.T();
        J6.i iVar = this.b;
        if (zT2) {
            EnumC3751l enumC3751lY = abstractC3748i.Y();
            EnumC3751l enumC3751l = EnumC3751l.VALUE_STRING;
            if (enumC3751lY != enumC3751l) {
                gVar.V(enumC3751l, "need JSON String that contains type id (for subtype of %s)", iVar.f3983a.getName());
                throw null;
            }
            strC = abstractC3748i.C();
            abstractC3748i.Y();
        } else {
            if (this.d == null) {
                gVar.V(EnumC3751l.START_ARRAY, "need JSON Array to contain As.WRAPPER_ARRAY type information for class ".concat(iVar.f3983a.getName()), new Object[0]);
                throw null;
            }
            strC = this.f8995a.e();
        }
        J6.j<Object> jVarN = n(gVar, strC);
        if (this.f8997f && !(this instanceof e) && abstractC3748i.P(EnumC3751l.START_OBJECT)) {
            C cJ = gVar.j(abstractC3748i);
            cJ.L();
            cJ.r(this.e);
            cJ.O(strC);
            abstractC3748i.c();
            abstractC3748i = I6.k.e0(cJ.b0(abstractC3748i), abstractC3748i);
            abstractC3748i.Y();
        }
        if (zT && abstractC3748i.e() == EnumC3751l.END_ARRAY) {
            return jVarN.d(gVar);
        }
        Object objE = jVarN.e(abstractC3748i, gVar);
        if (zT) {
            EnumC3751l enumC3751lY2 = abstractC3748i.Y();
            EnumC3751l enumC3751l2 = EnumC3751l.END_ARRAY;
            if (enumC3751lY2 != enumC3751l2) {
                gVar.V(enumC3751l2, "expected closing END_ARRAY after type information and deserialized value", new Object[0]);
                throw null;
            }
        }
        return objE;
    }
}
