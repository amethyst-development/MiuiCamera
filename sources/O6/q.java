package O6;

import M6.x;
import z6.C3746g;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends x.a {
    public static M6.k E(String str, J6.i iVar, int i10) {
        return new M6.k(J6.x.a(str), iVar, null, null, null, null, i10, null, J6.w.f4033h);
    }

    @Override // M6.x
    public final M6.u[] C(J6.f fVar) {
        J6.i iVarC = fVar.c(Integer.TYPE);
        J6.i iVarC2 = fVar.c(Long.TYPE);
        return new M6.u[]{E("sourceRef", fVar.c(Object.class), 0), E("byteOffset", iVarC2, 1), E("charOffset", iVarC2, 2), E("lineNr", iVarC, 3), E("columnNr", iVarC, 4)};
    }

    @Override // M6.x
    public final Object s(J6.g gVar, Object[] objArr) {
        Object obj = objArr[0];
        C6.b bVar = obj instanceof C6.b ? (C6.b) obj : new C6.b(obj, false);
        Object obj2 = objArr[1];
        long jLongValue = obj2 == null ? 0L : ((Number) obj2).longValue();
        Object obj3 = objArr[2];
        long jLongValue2 = obj3 == null ? 0L : ((Number) obj3).longValue();
        Object obj4 = objArr[3];
        int iIntValue = obj4 == null ? 0 : ((Number) obj4).intValue();
        Object obj5 = objArr[4];
        return new C3746g(bVar, jLongValue, jLongValue2, iIntValue, obj5 != null ? ((Number) obj5).intValue() : 0);
    }
}
