package V6;

import A.N2;
import A.Q;
import J6.InterfaceC0893c;
import b7.C;
import java.io.IOException;
import y6.InterfaceC3664E;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public class g extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC3664E.a f8986i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f8987j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(J6.i iVar, U6.f fVar, String str, boolean z4, J6.i iVar2, InterfaceC3664E.a aVar) {
        super(iVar, fVar, str, z4, iVar2);
        this.f8987j = Q.e("missing type id property '", this.e, "'");
        this.f8986i = aVar;
    }

    @Override // V6.a, U6.e
    public final Object b(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        return abstractC3748i.P(EnumC3751l.START_ARRAY) ? o(abstractC3748i, gVar) : d(abstractC3748i, gVar);
    }

    @Override // V6.a, U6.e
    public Object d(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        String strM;
        Object objH;
        if (abstractC3748i.b() && (objH = abstractC3748i.H()) != null) {
            return l(abstractC3748i, gVar, objH);
        }
        EnumC3751l enumC3751lE = abstractC3748i.e();
        EnumC3751l enumC3751l = EnumC3751l.START_OBJECT;
        String str = this.f8987j;
        C cJ = null;
        if (enumC3751lE == enumC3751l) {
            enumC3751lE = abstractC3748i.Y();
        } else if (enumC3751lE != EnumC3751l.FIELD_NAME) {
            return q(abstractC3748i, gVar, null, str);
        }
        boolean zK = gVar.f3950c.k(J6.p.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        while (enumC3751lE == EnumC3751l.FIELD_NAME) {
            String strD = abstractC3748i.d();
            abstractC3748i.Y();
            String str2 = this.e;
            if ((strD.equals(str2) || (zK && strD.equalsIgnoreCase(str2))) && (strM = abstractC3748i.M()) != null) {
                return p(abstractC3748i, gVar, cJ, strM);
            }
            if (cJ == null) {
                cJ = gVar.j(abstractC3748i);
            }
            cJ.r(strD);
            cJ.d0(abstractC3748i);
            enumC3751lE = abstractC3748i.Y();
        }
        return q(abstractC3748i, gVar, cJ, str);
    }

    @Override // V6.a, U6.e
    public U6.e f(InterfaceC0893c interfaceC0893c) {
        return interfaceC0893c == this.f8996c ? this : new g(this, interfaceC0893c);
    }

    @Override // V6.a, U6.e
    public final InterfaceC3664E.a j() {
        return this.f8986i;
    }

    public final Object p(AbstractC3748i abstractC3748i, J6.g gVar, C c6, String str) throws IOException {
        J6.j<Object> jVarN = n(gVar, str);
        if (this.f8997f) {
            if (c6 == null) {
                c6 = gVar.j(abstractC3748i);
            }
            c6.r(abstractC3748i.d());
            c6.O(str);
        }
        if (c6 != null) {
            abstractC3748i.c();
            abstractC3748i = I6.k.e0(c6.b0(abstractC3748i), abstractC3748i);
        }
        if (abstractC3748i.e() != EnumC3751l.END_OBJECT) {
            abstractC3748i.Y();
        }
        return jVarN.e(abstractC3748i, gVar);
    }

    public final Object q(AbstractC3748i abstractC3748i, J6.g gVar, C c6, String str) throws IOException {
        boolean zK = k();
        J6.i iVar = this.b;
        if (!zK) {
            Object objA = U6.e.a(iVar, abstractC3748i);
            if (objA != null) {
                return objA;
            }
            if (abstractC3748i.T()) {
                return o(abstractC3748i, gVar);
            }
            if (abstractC3748i.P(EnumC3751l.VALUE_STRING) && gVar.K(J6.h.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT) && abstractC3748i.C().trim().isEmpty()) {
                return null;
            }
        }
        J6.j<Object> jVarM = m(gVar);
        if (jVarM != null) {
            if (c6 != null) {
                c6.q();
                abstractC3748i = c6.b0(abstractC3748i);
                abstractC3748i.Y();
            }
            return jVarM.e(abstractC3748i, gVar);
        }
        gVar.f3950c.getClass();
        for (K.a aVar = null; aVar != null; aVar = (K.a) aVar.b) {
            ((M6.m) aVar.f4176a).getClass();
        }
        throw new P6.e(gVar.f3951f, J6.d.a(String.format("Could not resolve subtype of %s", iVar), str));
    }

    public g(g gVar, InterfaceC0893c interfaceC0893c) {
        String strH;
        super(gVar, interfaceC0893c);
        InterfaceC0893c interfaceC0893c2 = this.f8996c;
        if (interfaceC0893c2 == null) {
            strH = Q.e("missing type id property '", this.e, "'");
        } else {
            strH = N2.h("missing type id property '", this.e, "' (for POJO property '", interfaceC0893c2.getName(), "')");
        }
        this.f8987j = strH;
        this.f8986i = gVar.f8986i;
    }
}
