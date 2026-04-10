package Zf;

import A.W;
import Vf.b;
import Vf.k;
import Vf.p;
import Vf.t;
import We.j;
import Xe.m;
import Xe.u;
import Xe.y;
import Xf.b;
import Yf.a;
import Zf.d;
import bg.AbstractC1377b;
import bg.AbstractC1383h;
import bg.C1379d;
import bg.C1381f;
import bg.C1385j;
import bg.InterfaceC1391p;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1381f f10616a;

    static {
        C1381f c1381f = new C1381f();
        c1381f.a(Yf.a.f10330a);
        c1381f.a(Yf.a.b);
        c1381f.a(Yf.a.f10331c);
        c1381f.a(Yf.a.d);
        c1381f.a(Yf.a.e);
        c1381f.a(Yf.a.f10332f);
        c1381f.a(Yf.a.f10333g);
        c1381f.a(Yf.a.f10334h);
        c1381f.a(Yf.a.f10335i);
        c1381f.a(Yf.a.f10336j);
        c1381f.a(Yf.a.f10337k);
        c1381f.a(Yf.a.f10338l);
        c1381f.a(Yf.a.f10339m);
        c1381f.a(Yf.a.f10340n);
        f10616a = c1381f;
    }

    public static d.b a(Vf.c proto, Xf.c nameResolver, Xf.g typeTable) {
        String strA0;
        l.f(proto, "proto");
        l.f(nameResolver, "nameResolver");
        l.f(typeTable, "typeTable");
        AbstractC1383h.e<Vf.c, a.b> constructorSignature = Yf.a.f10330a;
        l.e(constructorSignature, "constructorSignature");
        a.b bVar = (a.b) Xf.e.a(proto, constructorSignature);
        String string = (bVar == null || (bVar.b & 1) != 1) ? "<init>" : nameResolver.getString(bVar.f10350c);
        if (bVar == null || (bVar.b & 2) != 2) {
            List<t> list = proto.e;
            l.e(list, "proto.valueParameterList");
            List<t> list2 = list;
            ArrayList arrayList = new ArrayList(m.y(list2, 10));
            for (t it : list2) {
                l.e(it, "it");
                String strE = e(Xf.f.e(it, typeTable), nameResolver);
                if (strE == null) {
                    return null;
                }
                arrayList.add(strE);
            }
            strA0 = u.a0(arrayList, "", "(", ")V", null, 56);
        } else {
            strA0 = nameResolver.getString(bVar.d);
        }
        return new d.b(string, strA0);
    }

    public static d.a b(Vf.m proto, Xf.c nameResolver, Xf.g typeTable, boolean z4) {
        String strE;
        l.f(proto, "proto");
        l.f(nameResolver, "nameResolver");
        l.f(typeTable, "typeTable");
        AbstractC1383h.e<Vf.m, a.c> propertySignature = Yf.a.d;
        l.e(propertySignature, "propertySignature");
        a.c cVar = (a.c) Xf.e.a(proto, propertySignature);
        if (cVar == null) {
            return null;
        }
        a.C0146a c0146a = (cVar.b & 1) == 1 ? cVar.f10356c : null;
        if (c0146a == null && z4) {
            return null;
        }
        int i10 = (c0146a == null || (c0146a.b & 1) != 1) ? proto.f9262f : c0146a.f10344c;
        if (c0146a == null || (c0146a.b & 2) != 2) {
            strE = e(Xf.f.d(proto, typeTable), nameResolver);
            if (strE == null) {
                return null;
            }
        } else {
            strE = nameResolver.getString(c0146a.d);
        }
        return new d.a(nameResolver.getString(i10), strE);
    }

    public static d.b c(Vf.h proto, Xf.c nameResolver, Xf.g typeTable) {
        String strH;
        l.f(proto, "proto");
        l.f(nameResolver, "nameResolver");
        l.f(typeTable, "typeTable");
        AbstractC1383h.e<Vf.h, a.b> methodSignature = Yf.a.b;
        l.e(methodSignature, "methodSignature");
        a.b bVar = (a.b) Xf.e.a(proto, methodSignature);
        int i10 = (bVar == null || (bVar.b & 1) != 1) ? proto.f9207f : bVar.f10350c;
        if (bVar == null || (bVar.b & 2) != 2) {
            List listB = m.B(Xf.f.b(proto, typeTable));
            List<t> list = proto.f9216o;
            l.e(list, "proto.valueParameterList");
            List<t> list2 = list;
            ArrayList arrayList = new ArrayList(m.y(list2, 10));
            for (t it : list2) {
                l.e(it, "it");
                arrayList.add(Xf.f.e(it, typeTable));
            }
            ArrayList arrayListH0 = u.h0(listB, arrayList);
            ArrayList arrayList2 = new ArrayList(m.y(arrayListH0, 10));
            Iterator it2 = arrayListH0.iterator();
            while (it2.hasNext()) {
                String strE = e((p) it2.next(), nameResolver);
                if (strE == null) {
                    return null;
                }
                arrayList2.add(strE);
            }
            String strE2 = e(Xf.f.c(proto, typeTable), nameResolver);
            if (strE2 == null) {
                return null;
            }
            strH = W.h(new StringBuilder(), u.a0(arrayList2, "", "(", ")", null, 56), strE2);
        } else {
            strH = nameResolver.getString(bVar.d);
        }
        return new d.b(nameResolver.getString(i10), strH);
    }

    public static final boolean d(Vf.m proto) {
        l.f(proto, "proto");
        b.a aVar = c.f10608a;
        Object objF = proto.f(Yf.a.e);
        l.e(objF, "proto.getExtension(JvmProtoBuf.flags)");
        return aVar.c(((Number) objF).intValue()).booleanValue();
    }

    public static String e(p pVar, Xf.c cVar) {
        if (pVar.l()) {
            return b.b(cVar.a(pVar.f9313i));
        }
        return null;
    }

    public static final j<f, Vf.b> f(String[] strArr, String[] strings) throws C1385j {
        l.f(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.a(strArr));
        f fVarG = g(byteArrayInputStream, strings);
        b.a aVar = Vf.b.f9099i0;
        aVar.getClass();
        C1379d c1379d = new C1379d(byteArrayInputStream);
        InterfaceC1391p interfaceC1391p = (InterfaceC1391p) aVar.a(c1379d, f10616a);
        try {
            c1379d.a(0);
            AbstractC1377b.b(interfaceC1391p);
            return new j<>(fVarG, (Vf.b) interfaceC1391p);
        } catch (C1385j e) {
            e.f11526a = interfaceC1391p;
            throw e;
        }
    }

    public static f g(ByteArrayInputStream byteArrayInputStream, String[] strings) {
        a.d dVar = (a.d) a.d.f10365h.c(byteArrayInputStream, f10616a);
        l.e(dVar, "parseDelimitedFrom(this, EXTENSION_REGISTRY)");
        l.f(strings, "strings");
        List<Integer> list = dVar.f10367c;
        Set setW0 = list.isEmpty() ? y.f10170a : u.w0(list);
        List<a.d.c> list2 = dVar.b;
        l.e(list2, "types.recordList");
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list2.size());
        for (a.d.c cVar : list2) {
            int i10 = cVar.f10373c;
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(cVar);
            }
        }
        arrayList.trimToSize();
        return new f(strings, setW0, arrayList);
    }

    public static final j<f, k> h(String[] data, String[] strings) throws C1385j {
        l.f(data, "data");
        l.f(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.a(data));
        f fVarG = g(byteArrayInputStream, strings);
        k.a aVar = k.f9238l;
        aVar.getClass();
        C1379d c1379d = new C1379d(byteArrayInputStream);
        InterfaceC1391p interfaceC1391p = (InterfaceC1391p) aVar.a(c1379d, f10616a);
        try {
            c1379d.a(0);
            AbstractC1377b.b(interfaceC1391p);
            return new j<>(fVarG, (k) interfaceC1391p);
        } catch (C1385j e) {
            e.f11526a = interfaceC1391p;
            throw e;
        }
    }
}
