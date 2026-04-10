package V6;

import A.N2;
import J6.InterfaceC0893c;
import b7.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final BitSet f8982m = new BitSet(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f8983k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f8984l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(J6.i iVar, U6.f fVar, J6.i iVar2, J6.f fVar2, ArrayList arrayList) {
        super(iVar, fVar, null, false, iVar2, null);
        this.f8983k = new HashMap();
        boolean zK = fVar2.k(J6.p.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            U6.b bVar = (U6.b) it.next();
            List<R6.s> listC = fVar2.p(fVar2.b.f4760a.k(bVar.f8774a)).c();
            BitSet bitSet = new BitSet(listC.size() + i10);
            Iterator<R6.s> it2 = listC.iterator();
            while (it2.hasNext()) {
                String name = it2.next().getName();
                name = zK ? name.toLowerCase() : name;
                HashMap map2 = this.f8983k;
                Integer numValueOf = (Integer) map2.get(name);
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(i10);
                    map2.put(name, Integer.valueOf(i10));
                    i10++;
                }
                bitSet.set(numValueOf.intValue());
            }
            Class<?> cls = bVar.f8774a;
            String str = (String) map.put(bitSet, cls.getName());
            if (str != null) {
                throw new IllegalStateException(N2.h("Subtypes ", str, " and ", cls.getName(), " have the same signature and cannot be uniquely deduced."));
            }
        }
        this.f8984l = map;
    }

    @Override // V6.g, V6.a, U6.e
    public final Object d(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        String str;
        EnumC3751l enumC3751lE = abstractC3748i.e();
        if (enumC3751lE == EnumC3751l.START_OBJECT) {
            enumC3751lE = abstractC3748i.Y();
        } else if (enumC3751lE != EnumC3751l.FIELD_NAME) {
            return q(abstractC3748i, gVar, null, "Unexpected input");
        }
        EnumC3751l enumC3751l = EnumC3751l.END_OBJECT;
        HashMap map = this.f8984l;
        if (enumC3751lE == enumC3751l && (str = (String) map.get(f8982m)) != null) {
            return p(abstractC3748i, gVar, null, str);
        }
        LinkedList linkedList = new LinkedList(map.keySet());
        C cJ = gVar.j(abstractC3748i);
        boolean zK = gVar.f3950c.k(J6.p.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        while (enumC3751lE == EnumC3751l.FIELD_NAME) {
            String strD = abstractC3748i.d();
            if (zK) {
                strD = strD.toLowerCase();
            }
            cJ.d0(abstractC3748i);
            Integer num = (Integer) this.f8983k.get(strD);
            if (num != null) {
                int iIntValue = num.intValue();
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    if (!((BitSet) it.next()).get(iIntValue)) {
                        it.remove();
                    }
                }
                if (linkedList.size() == 1) {
                    return p(abstractC3748i, gVar, cJ, (String) map.get(linkedList.get(0)));
                }
            }
            enumC3751lE = abstractC3748i.Y();
        }
        return q(abstractC3748i, gVar, cJ, String.format("Cannot deduce unique subtype of %s (%d candidates match)", b7.i.r(this.b), Integer.valueOf(linkedList.size())));
    }

    @Override // V6.g, V6.a, U6.e
    public final U6.e f(InterfaceC0893c interfaceC0893c) {
        return interfaceC0893c == this.f8996c ? this : new c(this, interfaceC0893c);
    }

    public c(c cVar, InterfaceC0893c interfaceC0893c) {
        super(cVar, interfaceC0893c);
        this.f8983k = cVar.f8983k;
        this.f8984l = cVar.f8984l;
    }
}
