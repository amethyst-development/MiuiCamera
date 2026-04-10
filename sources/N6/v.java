package N6;

import A.N;
import J6.AbstractC0891a;
import java.io.IOException;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import z6.AbstractC3748i;

/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5670a;
    public final M6.x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, M6.u> f5671c;
    public final M6.u[] d;

    public static class a extends HashMap<String, M6.u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Locale f5672a;

        public a(Locale locale) {
            this.f5672a = locale;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final Object get(Object obj) {
            return (M6.u) super.get(((String) obj).toLowerCase(this.f5672a));
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final Object put(Object obj, Object obj2) {
            return (M6.u) super.put(((String) obj).toLowerCase(this.f5672a), (M6.u) obj2);
        }
    }

    public v(J6.g gVar, M6.x xVar, M6.u[] uVarArr, boolean z4, boolean z7) {
        R6.j jVarA;
        this.b = xVar;
        if (z4) {
            this.f5671c = new a(gVar.f3950c.b.f4762f);
        } else {
            this.f5671c = new HashMap<>();
        }
        int length = uVarArr.length;
        this.f5670a = length;
        this.d = new M6.u[length];
        if (z7) {
            J6.f fVar = gVar.f3950c;
            for (M6.u uVar : uVarArr) {
                if (!uVar.u()) {
                    List<J6.x> listEmptyList = uVar.b;
                    if (listEmptyList == null) {
                        AbstractC0891a abstractC0891aD = fVar.d();
                        if (abstractC0891aD != null && (jVarA = uVar.a()) != null) {
                            listEmptyList = abstractC0891aD.D(jVarA);
                        }
                        listEmptyList = listEmptyList == null ? Collections.emptyList() : listEmptyList;
                        uVar.b = listEmptyList;
                    }
                    if (!listEmptyList.isEmpty()) {
                        Iterator<J6.x> it = listEmptyList.iterator();
                        while (it.hasNext()) {
                            this.f5671c.put(it.next().f4041a, uVar);
                        }
                    }
                }
            }
        }
        for (int i10 = 0; i10 < length; i10++) {
            M6.u uVar2 = uVarArr[i10];
            this.d[i10] = uVar2;
            if (!uVar2.u()) {
                this.f5671c.put(uVar2.f5171c.f4041a, uVar2);
            }
        }
    }

    public static v b(J6.g gVar, M6.x xVar, M6.u[] uVarArr, boolean z4) throws J6.k {
        int length = uVarArr.length;
        M6.u[] uVarArr2 = new M6.u[length];
        for (int i10 = 0; i10 < length; i10++) {
            M6.u uVarC = uVarArr[i10];
            if (!uVarC.r()) {
                uVarC = uVarC.C(gVar.o(uVarC.d, uVarC));
            }
            uVarArr2[i10] = uVarC;
        }
        return new v(gVar, xVar, uVarArr2, z4, false);
    }

    public final Object a(J6.g gVar, y yVar) throws IOException {
        M6.x xVar = this.b;
        M6.u[] uVarArr = this.d;
        xVar.getClass();
        int i10 = yVar.e;
        Object[] objArr = yVar.d;
        if (i10 > 0) {
            BitSet bitSet = yVar.f5680g;
            if (bitSet != null) {
                int length = objArr.length;
                int i11 = 0;
                while (true) {
                    int iNextClearBit = bitSet.nextClearBit(i11);
                    if (iNextClearBit >= length) {
                        break;
                    }
                    objArr[iNextClearBit] = yVar.a(uVarArr[iNextClearBit]);
                    i11 = iNextClearBit + 1;
                }
            } else {
                int i12 = yVar.f5679f;
                int length2 = objArr.length;
                int i13 = 0;
                while (i13 < length2) {
                    if ((i12 & 1) == 0) {
                        objArr[i13] = yVar.a(uVarArr[i13]);
                    }
                    i13++;
                    i12 >>= 1;
                }
            }
        }
        J6.h hVar = J6.h.FAIL_ON_NULL_CREATOR_PROPERTIES;
        J6.g gVar2 = yVar.b;
        if (gVar2.K(hVar)) {
            for (int i14 = 0; i14 < uVarArr.length; i14++) {
                if (objArr[i14] == null) {
                    M6.u uVar = uVarArr[i14];
                    gVar2.S(uVar, "Null value for creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES` enabled", uVar.f5171c.f4041a, Integer.valueOf(uVar.k()));
                    throw null;
                }
            }
        }
        Object objS = xVar.s(gVar, objArr);
        if (objS != null) {
            s sVar = yVar.f5678c;
            if (sVar != null) {
                Object obj = yVar.f5682i;
                M6.u uVar2 = sVar.f5666f;
                if (obj == null) {
                    gVar.getClass();
                    StringBuilder sbI = N.i("No Object Id found for an instance of ", b7.i.f(objS), ", to assign to property '");
                    sbI.append(sVar.b);
                    sbI.append("'");
                    gVar.S(uVar2, sbI.toString(), new Object[0]);
                    throw null;
                }
                gVar.s(obj, sVar.f5665c, sVar.d).b(objS);
                if (uVar2 != null) {
                    objS = uVar2.y(objS, yVar.f5682i);
                }
            }
            for (x xVar2 = yVar.f5681h; xVar2 != null; xVar2 = xVar2.f5673a) {
                xVar2.a(objS);
            }
        }
        return objS;
    }

    public final M6.u c(String str) {
        return this.f5671c.get(str);
    }

    public final y d(AbstractC3748i abstractC3748i, J6.g gVar, s sVar) {
        return new y(abstractC3748i, gVar, this.f5670a, sVar);
    }
}
