package N6;

import b7.C;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J6.i f5642a;
    public final b[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f5643c;
    public final String[] d;
    public final b7.C[] e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J6.i f5644a;
        public final ArrayList b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashMap f5645c = new HashMap();

        public a(J6.i iVar) {
            this.f5644a = iVar;
        }

        public final void a(String str, Integer num) {
            HashMap map = this.f5645c;
            Object obj = map.get(str);
            if (obj == null) {
                map.put(str, num);
                return;
            }
            if (obj instanceof List) {
                ((List) obj).add(num);
                return;
            }
            LinkedList linkedList = new LinkedList();
            linkedList.add(obj);
            linkedList.add(num);
            map.put(str, linkedList);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final M6.u f5646a;
        public final U6.e b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f5647c;
        public M6.u d;

        public b(M6.u uVar, U6.e eVar) {
            this.f5646a = uVar;
            this.b = eVar;
            this.f5647c = eVar.h();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(J6.i iVar, b[] bVarArr, HashMap map) {
        this.f5642a = iVar;
        this.b = bVarArr;
        this.f5643c = map;
        this.d = null;
        this.e = null;
    }

    public final void a(AbstractC3748i abstractC3748i, J6.g gVar, Object obj, int i10, String str) throws IOException {
        if (str == null) {
            gVar.getClass();
            throw new P6.f(gVar.f3951f, "Internal error in external Type Id handling: `null` type id passed");
        }
        C.a aVarB0 = this.e[i10].b0(abstractC3748i);
        EnumC3751l enumC3751lY = aVarB0.Y();
        EnumC3751l enumC3751l = EnumC3751l.VALUE_NULL;
        b[] bVarArr = this.b;
        if (enumC3751lY == enumC3751l) {
            bVarArr[i10].f5646a.x(obj, null);
            return;
        }
        b7.C cJ = gVar.j(abstractC3748i);
        cJ.I();
        cJ.O(str);
        cJ.d0(aVarB0);
        cJ.p();
        C.a aVarB02 = cJ.b0(abstractC3748i);
        aVarB02.Y();
        bVarArr[i10].f5646a.g(aVarB02, gVar, obj);
    }

    public final boolean b(AbstractC3748i abstractC3748i, J6.g gVar, String str, Object obj, String str2, int i10) throws IOException {
        if (!str.equals(this.b[i10].f5647c)) {
            return false;
        }
        if (obj != null) {
            b7.C[] cArr = this.e;
            if (cArr[i10] != null) {
                a(abstractC3748i, gVar, obj, i10, str2);
                cArr[i10] = null;
                return true;
            }
        }
        this.d[i10] = str2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(AbstractC3748i abstractC3748i, J6.g gVar, y yVar, v vVar) throws IOException {
        b7.C c6;
        M6.u uVar;
        b[] bVarArr = this.b;
        int length = bVarArr.length;
        Object[] objArr = new Object[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = this.d[i10];
            b bVar = bVarArr[i10];
            Object objF = null;
            J6.i iVar = this.f5642a;
            b7.C[] cArr = this.e;
            String strC = str;
            if (str != null) {
                c6 = cArr[i10];
                if (c6 == null) {
                    C.a aVarB0 = c6.b0(abstractC3748i);
                    if (aVarB0.Y() != EnumC3751l.VALUE_NULL) {
                        b7.C cJ = gVar.j(abstractC3748i);
                        cJ.I();
                        cJ.O(strC);
                        cJ.d0(aVarB0);
                        cJ.p();
                        C.a aVarB02 = cJ.b0(abstractC3748i);
                        aVarB02.Y();
                        objF = bVarArr[i10].f5646a.f(aVarB02, gVar);
                    }
                    objArr[i10] = objF;
                } else {
                    if (gVar.K(J6.h.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY)) {
                        String str2 = bVar.f5646a.f5171c.f4041a;
                        Object[] objArr2 = {str2, bVarArr[i10].f5647c};
                        Class<?> cls = iVar.f3983a;
                        P6.f fVar = new P6.f((Closeable) gVar.f3951f, String.format("Missing property '%s' for external type id '%s'", objArr2));
                        if (str2 == null) {
                            throw fVar;
                        }
                        fVar.e(cls, str2);
                        throw fVar;
                    }
                    b7.C cJ2 = gVar.j(abstractC3748i);
                    cJ2.I();
                    cJ2.O(strC);
                    cJ2.p();
                    C.a aVarB03 = cJ2.b0(abstractC3748i);
                    aVarB03.Y();
                    objArr[i10] = bVarArr[i10].f5646a.f(aVarB03, gVar);
                }
                uVar = bVar.f5646a;
                if (uVar.k() < 0) {
                    yVar.b(uVar, objArr[i10]);
                    M6.u uVar2 = bVar.d;
                    if (uVar2 != null && uVar2.k() >= 0) {
                        Object objE = strC;
                        if (!uVar2.d.u(String.class)) {
                            b7.C cJ3 = gVar.j(abstractC3748i);
                            cJ3.O(strC);
                            J6.j<Object> jVarP = uVar2.p();
                            C.a aVarC0 = cJ3.c0(cJ3.b);
                            aVarC0.Y();
                            objE = jVarP.e(aVarC0, gVar);
                        }
                        yVar.b(uVar2, objE);
                    }
                }
            } else {
                b7.C c10 = cArr[i10];
                if (c10 != null && c10.f11399i.d(0) != EnumC3751l.VALUE_NULL) {
                    if (!bVar.b.k()) {
                        String str3 = bVar.f5646a.f5171c.f4041a;
                        Object[] objArr3 = {bVar.f5647c};
                        gVar.getClass();
                        Class<?> cls2 = iVar.f3983a;
                        P6.f fVar2 = new P6.f((Closeable) gVar.f3951f, String.format("Missing external type id property '%s'", objArr3));
                        if (str3 == null) {
                            throw fVar2;
                        }
                        fVar2.e(cls2, str3);
                        throw fVar2;
                    }
                    U6.e eVar = bVar.b;
                    Class<?> clsG = eVar.g();
                    strC = clsG == null ? null : eVar.i().c(clsG, null);
                    c6 = cArr[i10];
                    if (c6 == null) {
                    }
                    uVar = bVar.f5646a;
                    if (uVar.k() < 0) {
                    }
                }
            }
        }
        Object objA = vVar.a(gVar, yVar);
        for (int i11 = 0; i11 < length; i11++) {
            M6.u uVar3 = bVarArr[i11].f5646a;
            if (uVar3.k() < 0) {
                uVar3.x(objA, objArr[i11]);
            }
        }
        return objA;
    }

    public final void d(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        String strC;
        b[] bVarArr = this.b;
        int length = bVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            String str = this.d[i10];
            b bVar = bVarArr[i10];
            b7.C[] cArr = this.e;
            if (str == null) {
                b7.C c6 = cArr[i10];
                if (c6 != null) {
                    if (c6.f11399i.d(0).f30636h) {
                        C.a aVarB0 = c6.b0(abstractC3748i);
                        aVarB0.Y();
                        M6.u uVar = bVar.f5646a;
                        Object objA = U6.e.a(uVar.d, aVarB0);
                        if (objA != null) {
                            uVar.x(obj, objA);
                        }
                    }
                    boolean zK = bVar.b.k();
                    M6.u uVar2 = bVar.f5646a;
                    J6.i iVar = this.f5642a;
                    String str2 = bVar.f5647c;
                    J6.x xVar = uVar2.f5171c;
                    if (!zK) {
                        String str3 = xVar.f4041a;
                        gVar.getClass();
                        Class<?> cls = iVar.f3983a;
                        P6.f fVar = new P6.f((Closeable) gVar.f3951f, String.format("Missing external type id property '%s' (and no 'defaultImpl' specified)", str2));
                        if (str3 == null) {
                            throw fVar;
                        }
                        fVar.e(cls, str3);
                        throw fVar;
                    }
                    U6.e eVar = bVar.b;
                    Class<?> clsG = eVar.g();
                    strC = clsG != null ? eVar.i().c(clsG, null) : null;
                    if (strC == null) {
                        String str4 = xVar.f4041a;
                        gVar.getClass();
                        Class<?> cls2 = iVar.f3983a;
                        P6.f fVar2 = new P6.f((Closeable) gVar.f3951f, String.format("Invalid default type id for property '%s': `null` returned by TypeIdResolver", str2));
                        if (str4 == null) {
                            throw fVar2;
                        }
                        fVar2.e(cls2, str4);
                        throw fVar2;
                    }
                } else {
                    continue;
                }
            } else {
                if (cArr[i10] == null) {
                    M6.u uVar3 = bVar.f5646a;
                    Boolean bool = uVar3.f8254a.f4036a;
                    if ((bool == null || !bool.booleanValue()) && !gVar.K(J6.h.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY)) {
                        return;
                    }
                    Class<?> cls3 = obj.getClass();
                    String str5 = uVar3.f5171c.f4041a;
                    Object[] objArr = {str5, bVar.f5647c};
                    gVar.getClass();
                    P6.f fVar3 = new P6.f((Closeable) gVar.f3951f, String.format("Missing property '%s' for external type id '%s'", objArr));
                    if (str5 == null) {
                        throw fVar3;
                    }
                    fVar3.e(cls3, str5);
                    throw fVar3;
                }
                strC = str;
            }
            a(abstractC3748i, gVar, obj, i10, strC);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(J6.g gVar, Object obj, String str, AbstractC3748i abstractC3748i) throws IOException {
        Object obj2 = this.f5643c.get(str);
        if (obj2 == null) {
            return false;
        }
        boolean z4 = obj2 instanceof List;
        b[] bVarArr = this.b;
        b7.C[] cArr = this.e;
        String[] strArr = this.d;
        if (z4) {
            Iterator it = ((List) obj2).iterator();
            Integer num = (Integer) it.next();
            if (str.equals(bVarArr[num.intValue()].f5647c)) {
                String strC = abstractC3748i.C();
                abstractC3748i.c0();
                strArr[num.intValue()] = strC;
                while (it.hasNext()) {
                    strArr[((Integer) it.next()).intValue()] = strC;
                }
            } else {
                b7.C cJ = gVar.j(abstractC3748i);
                cJ.d0(abstractC3748i);
                cArr[num.intValue()] = cJ;
                while (it.hasNext()) {
                    cArr[((Integer) it.next()).intValue()] = cJ;
                }
            }
            return true;
        }
        int iIntValue = ((Integer) obj2).intValue();
        if (str.equals(bVarArr[iIntValue].f5647c)) {
            strArr[iIntValue] = abstractC3748i.M();
            abstractC3748i.c0();
            if (obj != null && cArr[iIntValue] != null) {
                String str2 = strArr[iIntValue];
                strArr[iIntValue] = null;
                a(abstractC3748i, gVar, obj, iIntValue, str2);
                cArr[iIntValue] = null;
            }
        } else {
            b7.C cJ2 = gVar.j(abstractC3748i);
            cJ2.d0(abstractC3748i);
            cArr[iIntValue] = cJ2;
            if (obj != null && strArr[iIntValue] != null) {
            }
        }
        return true;
    }

    public final void f(J6.g gVar, Object obj, String str, AbstractC3748i abstractC3748i) throws IOException {
        Object obj2 = this.f5643c.get(str);
        if (obj2 == null) {
            return;
        }
        String strC = abstractC3748i.C();
        if (!(obj2 instanceof List)) {
            b(abstractC3748i, gVar, str, obj, strC, ((Integer) obj2).intValue());
            return;
        }
        Iterator it = ((List) obj2).iterator();
        while (it.hasNext()) {
            b(abstractC3748i, gVar, str, obj, strC, ((Integer) it.next()).intValue());
        }
    }

    public g(g gVar) {
        this.f5642a = gVar.f5642a;
        b[] bVarArr = gVar.b;
        this.b = bVarArr;
        this.f5643c = gVar.f5643c;
        int length = bVarArr.length;
        this.d = new String[length];
        this.e = new b7.C[length];
    }
}
