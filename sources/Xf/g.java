package Xf;

import Vf.p;
import Vf.s;
import Xe.m;
import bg.C1397v;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<p> f10212a;

    public g(s typeTable) {
        l.f(typeTable, "typeTable");
        List<p> list = typeTable.f9387c;
        if ((typeTable.b & 1) == 1) {
            int i10 = typeTable.d;
            l.e(list, "typeTable.typeList");
            List<p> list2 = list;
            ArrayList arrayList = new ArrayList(m.y(list2, 10));
            int i11 = 0;
            for (Object obj : list2) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    m.E();
                    throw null;
                }
                p pVarK = (p) obj;
                if (i11 >= i10) {
                    pVarK.getClass();
                    p.c cVarN = p.n(pVarK);
                    cVarN.d |= 2;
                    cVarN.f9334f = true;
                    pVarK = cVarN.k();
                    if (!pVarK.isInitialized()) {
                        throw new C1397v();
                    }
                }
                arrayList.add(pVarK);
                i11 = i12;
            }
            list = arrayList;
        }
        l.e(list, "run {\n        val origin… else originalTypes\n    }");
        this.f10212a = list;
    }

    public final p a(int i10) {
        return this.f10212a.get(i10);
    }
}
