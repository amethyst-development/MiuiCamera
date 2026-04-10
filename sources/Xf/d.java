package Xf;

import Vf.n;
import Vf.o;
import Xe.u;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f10211a;
    public final n b;

    public d(o strings, n qualifiedNames) {
        l.f(strings, "strings");
        l.f(qualifiedNames, "qualifiedNames");
        this.f10211a = strings;
        this.b = qualifiedNames;
    }

    @Override // Xf.c
    public final String a(int i10) {
        We.o<List<String>, List<String>, Boolean> oVarC = c(i10);
        List<String> list = oVarC.f9917a;
        String strA0 = u.a0(oVarC.b, ".", null, null, null, 62);
        if (list.isEmpty()) {
            return strA0;
        }
        return u.a0(list, "/", null, null, null, 62) + '/' + strA0;
    }

    @Override // Xf.c
    public final boolean b(int i10) {
        return c(i10).f9918c.booleanValue();
    }

    public final We.o<List<String>, List<String>, Boolean> c(int i10) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z4 = false;
        while (i10 != -1) {
            n.c cVar = this.b.b.get(i10);
            String str = (String) this.f10211a.b.get(cVar.d);
            n.c.EnumC0124c enumC0124c = cVar.e;
            l.c(enumC0124c);
            int iOrdinal = enumC0124c.ordinal();
            if (iOrdinal == 0) {
                linkedList2.addFirst(str);
            } else if (iOrdinal == 1) {
                linkedList.addFirst(str);
            } else if (iOrdinal == 2) {
                linkedList2.addFirst(str);
                z4 = true;
            }
            i10 = cVar.f9297c;
        }
        return new We.o<>(linkedList, linkedList2, Boolean.valueOf(z4));
    }

    @Override // Xf.c
    public final String getString(int i10) {
        String str = (String) this.f10211a.b.get(i10);
        l.e(str, "strings.getString(index)");
        return str;
    }
}
