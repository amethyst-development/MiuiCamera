package V6;

import A.N2;
import J6.InterfaceC0893c;
import b7.C;
import java.io.IOException;
import y6.InterfaceC3664E;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends q {
    @Override // U6.e
    public final Object b(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        return o(abstractC3748i, gVar);
    }

    @Override // U6.e
    public final Object c(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        return o(abstractC3748i, gVar);
    }

    @Override // U6.e
    public final Object d(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        return o(abstractC3748i, gVar);
    }

    @Override // U6.e
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        return o(abstractC3748i, gVar);
    }

    @Override // U6.e
    public final U6.e f(InterfaceC0893c interfaceC0893c) {
        return interfaceC0893c == this.f8996c ? this : new i(this, interfaceC0893c);
    }

    @Override // U6.e
    public final InterfaceC3664E.a j() {
        return InterfaceC3664E.a.b;
    }

    public final Object o(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        Object objH;
        if (abstractC3748i.b() && (objH = abstractC3748i.H()) != null) {
            return l(abstractC3748i, gVar, objH);
        }
        EnumC3751l enumC3751lE = abstractC3748i.e();
        EnumC3751l enumC3751l = EnumC3751l.START_OBJECT;
        J6.i iVar = this.b;
        if (enumC3751lE == enumC3751l) {
            EnumC3751l enumC3751lY = abstractC3748i.Y();
            EnumC3751l enumC3751l2 = EnumC3751l.FIELD_NAME;
            if (enumC3751lY != enumC3751l2) {
                gVar.V(enumC3751l2, N2.f(iVar.f3983a, new StringBuilder("need JSON String that contains type id (for subtype of "), ")"), new Object[0]);
                throw null;
            }
        } else if (enumC3751lE != EnumC3751l.FIELD_NAME) {
            gVar.V(enumC3751l, "need JSON Object to contain As.WRAPPER_OBJECT type information for class ".concat(iVar.f3983a.getName()), new Object[0]);
            throw null;
        }
        String strC = abstractC3748i.C();
        J6.j<Object> jVarN = n(gVar, strC);
        abstractC3748i.Y();
        if (this.f8997f && abstractC3748i.P(enumC3751l)) {
            C cJ = gVar.j(abstractC3748i);
            cJ.L();
            cJ.r(this.e);
            cJ.O(strC);
            abstractC3748i.c();
            abstractC3748i = I6.k.e0(cJ.b0(abstractC3748i), abstractC3748i);
            abstractC3748i.Y();
        }
        Object objE = jVarN.e(abstractC3748i, gVar);
        EnumC3751l enumC3751lY2 = abstractC3748i.Y();
        EnumC3751l enumC3751l3 = EnumC3751l.END_OBJECT;
        if (enumC3751lY2 == enumC3751l3) {
            return objE;
        }
        gVar.V(enumC3751l3, "expected closing END_OBJECT after type information and deserialized value", new Object[0]);
        throw null;
    }
}
