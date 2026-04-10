package Z6;

import J6.AbstractC0891a;
import J6.InterfaceC0893c;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import y6.AbstractC3670K;
import y6.AbstractC3672M;
import y6.InterfaceC3687k;
import y6.InterfaceC3692p;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: renamed from: Z6.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1133d extends Q<Object> implements X6.i, X6.n {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final X6.c[] f10451k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J6.i f10452c;
    public final X6.c[] d;
    public final X6.c[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final X6.a f10453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f10454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final R6.j f10455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Y6.j f10456i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final InterfaceC3687k.c f10457j;

    static {
        new J6.x("#object-ref", null);
        f10451k = new X6.c[0];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC1133d(J6.i iVar, X6.e eVar, X6.c[] cVarArr, X6.c[] cVarArr2) {
        super(iVar);
        this.f10452c = iVar;
        this.d = cVarArr;
        this.e = cVarArr2;
        if (eVar == null) {
            this.f10455h = null;
            this.f10453f = null;
            this.f10454g = null;
            this.f10456i = null;
            this.f10457j = null;
            return;
        }
        this.f10455h = eVar.f10066g;
        this.f10453f = eVar.e;
        this.f10454g = eVar.f10065f;
        this.f10456i = eVar.f10067h;
        this.f10457j = eVar.f10063a.e().b;
    }

    public static final X6.c[] s(X6.c[] cVarArr, b7.t tVar) {
        if (cVarArr == null || cVarArr.length == 0 || tVar == null || tVar == b7.t.f11448a) {
            return cVarArr;
        }
        int length = cVarArr.length;
        X6.c[] cVarArr2 = new X6.c[length];
        for (int i10 = 0; i10 < length; i10++) {
            X6.c cVar = cVarArr[i10];
            if (cVar != null) {
                cVarArr2[i10] = cVar.i(tVar);
            }
        }
        return cVarArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0188  */
    @Override // X6.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        InterfaceC3687k.c cVar;
        Object obj;
        InterfaceC3687k.c cVar2;
        Object objM;
        Set<String> set;
        Set<String> setEmptySet;
        Y6.j jVarA;
        int i10;
        X6.c[] cVarArr;
        Set<String> set2;
        Object obj2;
        R6.B bZ;
        InterfaceC3687k.c cVar3;
        AbstractC1133d abstractC1133dW = this;
        AbstractC0891a abstractC0891aD = c6.f3931a.d();
        R6.j jVarA2 = (interfaceC0893c == null || abstractC0891aD == null) ? null : interfaceC0893c.a();
        Class<T> cls = abstractC1133dW.f10442a;
        InterfaceC3687k.d dVarK = Q.k(c6, interfaceC0893c, cls);
        InterfaceC3687k.c cVar4 = abstractC1133dW.f10457j;
        J6.A a10 = c6.f3931a;
        if (dVarK == null || (cVar = dVarK.b) == (cVar3 = InterfaceC3687k.c.f30274a)) {
            cVar = null;
        } else if (cVar != cVar3 && cVar != cVar4) {
            J6.i iVar = abstractC1133dW.f10452c;
            if (iVar.z()) {
                int iOrdinal = cVar.ordinal();
                if (iOrdinal == 5 || iOrdinal == 7 || iOrdinal == 8) {
                    a10.i(iVar);
                    Class<?> cls2 = iVar.f3983a;
                    return c6.A(new C1142m(b7.m.a(a10, cls2), C1142m.o(cls2, dVarK, true, null)), interfaceC0893c);
                }
            } else if (cVar == InterfaceC3687k.c.b && ((!iVar.B() || !Map.class.isAssignableFrom(cls)) && Map.Entry.class.isAssignableFrom(cls))) {
                J6.i iVarI = iVar.i(Map.Entry.class);
                return c6.A(new Y6.i(abstractC1133dW.f10452c, iVarI.h(0), iVarI.h(1), false, null, interfaceC0893c), interfaceC0893c);
            }
        }
        X6.c[] cVarArr2 = abstractC1133dW.d;
        Y6.j jVar = abstractC1133dW.f10456i;
        if (jVarA2 != null) {
            InterfaceC3692p.a aVarH = abstractC0891aD.H(a10, jVarA2);
            setEmptySet = aVarH.f30289c ? Collections.emptySet() : aVarH.f30288a;
            Set<String> set3 = abstractC0891aD.K(a10, jVarA2).f30297a;
            R6.B bY = abstractC0891aD.y(jVarA2);
            if (bY == null) {
                if (jVar == null || (bZ = abstractC0891aD.z(jVarA2, null)) == null) {
                    cVar2 = cVar4;
                    set2 = set3;
                    jVarA = jVar;
                } else {
                    boolean z4 = jVar.e;
                    boolean z7 = bZ.e;
                    if (z7 == z4) {
                        cVar2 = cVar4;
                        jVarA = jVar;
                    } else {
                        cVar2 = cVar4;
                        jVarA = new Y6.j(jVar.f10272a, jVar.b, jVar.f10273c, jVar.d, z7);
                    }
                    set2 = set3;
                }
                obj = null;
            } else {
                cVar2 = cVar4;
                R6.B bZ2 = abstractC0891aD.z(jVarA2, bY);
                Class<? extends AbstractC3670K<?>> cls3 = bZ2.b;
                J6.i iVarK = cls3 == null ? null : c6.e().k(cls3);
                c6.e().getClass();
                J6.i iVar2 = a7.o.m(iVarK, AbstractC3670K.class)[0];
                boolean z10 = bZ2.e;
                set2 = set3;
                J6.x xVar = bZ2.f8167a;
                if (cls3 == AbstractC3672M.class) {
                    String str = xVar.f4041a;
                    int length = cVarArr2.length;
                    i10 = 0;
                    while (i10 != length) {
                        X6.c cVar5 = cVarArr2[i10];
                        int i11 = length;
                        if (str.equals(cVar5.f10048c.f1691a)) {
                            obj = null;
                            jVarA = Y6.j.a(cVar5.e, null, new Y6.k(cVar5, bZ2.d), z10);
                            objM = abstractC0891aD.m(jVarA2);
                            if (objM != null || ((obj2 = abstractC1133dW.f10454g) != null && objM.equals(obj2))) {
                                objM = obj;
                            }
                            set = set2;
                        } else {
                            i10++;
                            length = i11;
                        }
                    }
                    c6.i("Invalid Object Id definition for " + b7.i.z(cls) + ": cannot find property with name " + b7.i.y(str));
                    throw null;
                }
                obj = null;
                jVarA = Y6.j.a(iVar2, xVar, c6.f(bZ2), z10);
            }
            i10 = 0;
            objM = abstractC0891aD.m(jVarA2);
            if (objM != null) {
                objM = obj;
                set = set2;
            }
        } else {
            obj = null;
            cVar2 = cVar4;
            objM = null;
            set = null;
            setEmptySet = null;
            jVarA = jVar;
            i10 = 0;
        }
        if (i10 > 0) {
            X6.c[] cVarArr3 = (X6.c[]) Arrays.copyOf(cVarArr2, cVarArr2.length);
            X6.c cVar6 = cVarArr3[i10];
            System.arraycopy(cVarArr3, 0, cVarArr3, 1, i10);
            cVarArr3[0] = cVar6;
            X6.c[] cVarArr4 = abstractC1133dW.e;
            if (cVarArr4 == null) {
                cVarArr = obj;
            } else {
                cVarArr = (X6.c[]) Arrays.copyOf(cVarArr4, cVarArr4.length);
                X6.c cVar7 = cVarArr[i10];
                System.arraycopy(cVarArr, 0, cVarArr, 1, i10);
                cVarArr[0] = cVar7;
            }
            abstractC1133dW = abstractC1133dW.y(cVarArr3, cVarArr);
        }
        if (jVarA != null) {
            Y6.j jVar2 = new Y6.j(jVarA.f10272a, jVarA.b, jVarA.f10273c, c6.w(jVarA.f10272a, interfaceC0893c), jVarA.e);
            if (jVar2 != jVar) {
                abstractC1133dW = abstractC1133dW.x(jVar2);
            }
        }
        if ((setEmptySet != null && !setEmptySet.isEmpty()) || set != null) {
            abstractC1133dW = abstractC1133dW.v(setEmptySet, set);
        }
        if (objM != null) {
            abstractC1133dW = abstractC1133dW.w(objM);
        }
        return (cVar == null ? cVar2 : cVar) == InterfaceC3687k.c.d ? abstractC1133dW.r() : abstractC1133dW;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a8  */
    @Override // X6.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(J6.C c6) throws J6.k {
        X6.c cVar;
        U6.h hVar;
        R6.j jVar;
        Object objR;
        Q q10;
        X6.c cVar2;
        X6.c[] cVarArr = this.e;
        int length = cVarArr == null ? 0 : cVarArr.length;
        X6.c[] cVarArr2 = this.d;
        int length2 = cVarArr2.length;
        for (int i10 = 0; i10 < length2; i10++) {
            X6.c cVar3 = cVarArr2[i10];
            if (!cVar3.f10058o && cVar3.f10055l == null && (q10 = c6.f3933f) != null) {
                cVar3.f(q10);
                if (i10 < length && (cVar2 = cVarArr[i10]) != null) {
                    cVar2.f(q10);
                }
            }
            if (cVar3.f10054k == null) {
                AbstractC0891a abstractC0891aD = c6.f3931a.d();
                if (abstractC0891aD != null && (jVar = cVar3.f10051h) != null && (objR = abstractC0891aD.R(jVar)) != null) {
                    b7.k kVarC = c6.c(objR);
                    c6.e();
                    J6.i outputType = kVarC.getOutputType();
                    nVarW = new J(kVarC, outputType, outputType.A() ? null : c6.w(outputType, cVar3));
                }
                if (nVarW == null) {
                    J6.i iVar = cVar3.f10049f;
                    if (iVar == null) {
                        iVar = cVar3.e;
                        if (!Modifier.isFinal(iVar.f3983a.getModifiers())) {
                            if (iVar.y() || iVar.g() > 0) {
                                cVar3.f10050g = iVar;
                            }
                        }
                    }
                    nVarW = c6.w(iVar, cVar3);
                    if (iVar.y() && (hVar = (U6.h) iVar.k().d) != null && (nVarW instanceof X6.h)) {
                        nVarW = ((X6.h) nVarW).o(hVar);
                    }
                    if (i10 < length) {
                        cVar3.g(nVarW);
                    }
                } else if (i10 < length || (cVar = cVarArr[i10]) == null) {
                    cVar3.g(nVarW);
                } else {
                    cVar.g(nVarW);
                }
            }
        }
        X6.a aVar = this.f10453f;
        if (aVar != null) {
            J6.n<?> nVar = aVar.f10045c;
            if (nVar instanceof X6.i) {
                J6.n<?> nVarA = c6.A(nVar, aVar.f10044a);
                aVar.f10045c = nVarA;
                if (nVarA instanceof C1148t) {
                    aVar.d = (C1148t) nVarA;
                }
            }
        }
    }

    @Override // J6.n
    public void g(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        if (this.f10456i != null) {
            o(obj, abstractC3745f, c6, hVar);
            return;
        }
        H6.c cVarQ = q(hVar, obj, EnumC3751l.START_OBJECT);
        hVar.e(abstractC3745f, cVarQ);
        abstractC3745f.j(obj);
        if (this.f10454g != null) {
            u(obj, abstractC3745f, c6);
            throw null;
        }
        t(obj, abstractC3745f, c6);
        hVar.f(abstractC3745f, cVarQ);
    }

    @Override // J6.n
    public final boolean i() {
        return this.f10456i != null;
    }

    public final void o(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        Y6.j jVar = this.f10456i;
        Y6.u uVarS = c6.s(obj, jVar.f10273c);
        if (uVarS.b(abstractC3745f, c6, jVar)) {
            return;
        }
        if (uVarS.b == null) {
            uVarS.b = uVarS.f10289a.c(obj);
        }
        Object obj2 = uVarS.b;
        if (jVar.e) {
            jVar.d.f(obj2, abstractC3745f, c6);
            return;
        }
        H6.c cVarQ = q(hVar, obj, EnumC3751l.START_OBJECT);
        hVar.e(abstractC3745f, cVarQ);
        abstractC3745f.j(obj);
        uVarS.a(abstractC3745f, c6, jVar);
        if (this.f10454g != null) {
            u(obj, abstractC3745f, c6);
            throw null;
        }
        t(obj, abstractC3745f, c6);
        hVar.f(abstractC3745f, cVarQ);
    }

    public final void p(Object obj, AbstractC3745f abstractC3745f, J6.C c6, boolean z4) throws IOException {
        Y6.j jVar = this.f10456i;
        Y6.u uVarS = c6.s(obj, jVar.f10273c);
        if (uVarS.b(abstractC3745f, c6, jVar)) {
            return;
        }
        if (uVarS.b == null) {
            uVarS.b = uVarS.f10289a.c(obj);
        }
        Object obj2 = uVarS.b;
        if (jVar.e) {
            jVar.d.f(obj2, abstractC3745f, c6);
            return;
        }
        if (z4) {
            abstractC3745f.M(obj);
        }
        uVarS.a(abstractC3745f, c6, jVar);
        if (this.f10454g != null) {
            u(obj, abstractC3745f, c6);
            throw null;
        }
        t(obj, abstractC3745f, c6);
        if (z4) {
            abstractC3745f.q();
        }
    }

    public final H6.c q(U6.h hVar, Object obj, EnumC3751l enumC3751l) {
        R6.j jVar = this.f10455h;
        if (jVar == null) {
            return hVar.d(obj, enumC3751l);
        }
        Object objK = jVar.k(obj);
        if (objK == null) {
            objK = "";
        }
        H6.c cVarD = hVar.d(obj, enumC3751l);
        cVarD.f3314c = objK;
        return cVarD;
    }

    public abstract AbstractC1133d r();

    public final void t(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        if (this.e != null) {
            c6.getClass();
        }
        X6.c[] cVarArr = this.d;
        int i10 = 0;
        try {
            int length = cVarArr.length;
            while (i10 < length) {
                X6.c cVar = cVarArr[i10];
                if (cVar != null) {
                    cVar.k(obj, abstractC3745f, c6);
                }
                i10++;
            }
            X6.a aVar = this.f10453f;
            if (aVar != null) {
                aVar.a(obj, abstractC3745f, c6);
            }
        } catch (Exception e) {
            Q.n(c6, e, obj, i10 != cVarArr.length ? cVarArr[i10].f10048c.f1691a : "[anySetter]");
            throw null;
        } catch (StackOverflowError e2) {
            J6.k kVar = new J6.k(abstractC3745f, "Infinite recursion (StackOverflowError)", e2);
            kVar.e(obj, i10 != cVarArr.length ? cVarArr[i10].f10048c.f1691a : "[anySetter]");
            throw kVar;
        }
    }

    public final void u(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        if (this.e != null) {
            c6.getClass();
        }
        l(c6, this.f10454g);
        throw null;
    }

    public abstract AbstractC1133d v(Set<String> set, Set<String> set2);

    public abstract AbstractC1133d w(Object obj);

    public abstract AbstractC1133d x(Y6.j jVar);

    public abstract AbstractC1133d y(X6.c[] cVarArr, X6.c[] cVarArr2);

    public AbstractC1133d(AbstractC1133d abstractC1133d, X6.c[] cVarArr, X6.c[] cVarArr2) {
        super(abstractC1133d.f10442a);
        this.f10452c = abstractC1133d.f10452c;
        this.d = cVarArr;
        this.e = cVarArr2;
        this.f10455h = abstractC1133d.f10455h;
        this.f10453f = abstractC1133d.f10453f;
        this.f10456i = abstractC1133d.f10456i;
        this.f10454g = abstractC1133d.f10454g;
        this.f10457j = abstractC1133d.f10457j;
    }

    public AbstractC1133d(AbstractC1133d abstractC1133d, Y6.j jVar, Object obj) {
        super(abstractC1133d.f10442a);
        this.f10452c = abstractC1133d.f10452c;
        this.d = abstractC1133d.d;
        this.e = abstractC1133d.e;
        this.f10455h = abstractC1133d.f10455h;
        this.f10453f = abstractC1133d.f10453f;
        this.f10456i = jVar;
        this.f10454g = obj;
        this.f10457j = abstractC1133d.f10457j;
    }

    public AbstractC1133d(AbstractC1133d abstractC1133d, Set<String> set, Set<String> set2) {
        super(abstractC1133d.f10442a);
        this.f10452c = abstractC1133d.f10452c;
        X6.c[] cVarArr = abstractC1133d.d;
        X6.c[] cVarArr2 = abstractC1133d.e;
        int length = cVarArr.length;
        ArrayList arrayList = new ArrayList(length);
        ArrayList arrayList2 = cVarArr2 == null ? null : new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            X6.c cVar = cVarArr[i10];
            if (!b7.n.b(cVar.f10048c.f1691a, set, set2)) {
                arrayList.add(cVar);
                if (cVarArr2 != null) {
                    arrayList2.add(cVarArr2[i10]);
                }
            }
        }
        this.d = (X6.c[]) arrayList.toArray(new X6.c[arrayList.size()]);
        this.e = arrayList2 != null ? (X6.c[]) arrayList2.toArray(new X6.c[arrayList2.size()]) : null;
        this.f10455h = abstractC1133d.f10455h;
        this.f10453f = abstractC1133d.f10453f;
        this.f10456i = abstractC1133d.f10456i;
        this.f10454g = abstractC1133d.f10454g;
        this.f10457j = abstractC1133d.f10457j;
    }
}
