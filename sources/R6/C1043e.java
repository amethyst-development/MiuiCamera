package R6;

import J6.AbstractC0891a;
import R6.p;
import R6.t;
import b7.InterfaceC1356b;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: R6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1043e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0891a f8224a;
    public final t.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a7.n f8225c;
    public final Class<?> d;
    public final Class<?> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8226f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C1043e(L6.n<?> nVar, J6.i iVar, t.a aVar) {
        Class<?> cls = iVar.f3983a;
        this.d = cls;
        this.b = aVar;
        this.f8225c = iVar.j();
        nVar.getClass();
        AbstractC0891a abstractC0891aD = nVar.k(J6.p.USE_ANNOTATIONS) ? nVar.d() : null;
        this.f8224a = abstractC0891aD;
        this.e = aVar != null ? aVar.a(cls) : null;
        this.f8226f = (abstractC0891aD == null || (b7.i.u(cls) && iVar.y())) ? false : true;
    }

    public static void d(J6.i iVar, ArrayList arrayList, boolean z4) {
        Class<?> cls = iVar.f3983a;
        if (z4) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((J6.i) arrayList.get(i10)).f3983a == cls) {
                    return;
                }
            }
            arrayList.add(iVar);
            if (cls == List.class || cls == Map.class) {
                return;
            }
        }
        Iterator<J6.i> it = iVar.n().iterator();
        while (it.hasNext()) {
            d(it.next(), arrayList, true);
        }
    }

    public static void e(J6.i iVar, ArrayList arrayList, boolean z4) {
        Class<?> cls = iVar.f3983a;
        if (cls == Object.class || cls == Enum.class) {
            return;
        }
        if (z4) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((J6.i) arrayList.get(i10)).f3983a == cls) {
                    return;
                }
            }
            arrayList.add(iVar);
        }
        Iterator<J6.i> it = iVar.n().iterator();
        while (it.hasNext()) {
            d(it.next(), arrayList, true);
        }
        J6.i iVarQ = iVar.q();
        if (iVarQ != null) {
            e(iVarQ, arrayList, true);
        }
    }

    public static C1042d g(L6.n<?> nVar, Class<?> cls) {
        if (cls.isArray() && (nVar == null || ((L6.o) nVar).f4793c.a(cls) == null)) {
            return new C1042d(cls);
        }
        C1043e c1043e = new C1043e(nVar, cls, nVar);
        List<J6.i> listEmptyList = Collections.emptyList();
        InterfaceC1356b interfaceC1356bF = c1043e.f(listEmptyList);
        a7.o oVar = nVar.b.f4760a;
        return new C1042d(null, cls, listEmptyList, c1043e.e, interfaceC1356bF, c1043e.f8225c, c1043e.f8224a, nVar, oVar, c1043e.f8226f);
    }

    public final p a(p pVar, Annotation[] annotationArr) {
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                if (!pVar.d(annotation)) {
                    pVar = pVar.a(annotation);
                    if (this.f8224a.n0(annotation)) {
                        pVar = c(pVar, annotation);
                    }
                }
            }
        }
        return pVar;
    }

    public final p b(p pVar, Class<?> cls, Class<?> cls2) {
        if (cls2 != null) {
            pVar = a(pVar, b7.i.j(cls2));
            Iterator it = b7.i.l(cls2, cls, false).iterator();
            while (it.hasNext()) {
                pVar = a(pVar, b7.i.j((Class) it.next()));
            }
        }
        return pVar;
    }

    public final p c(p pVar, Annotation annotation) {
        for (Annotation annotation2 : b7.i.j(annotation.annotationType())) {
            if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention) && !pVar.d(annotation2)) {
                pVar = pVar.a(annotation2);
                if (this.f8224a.n0(annotation2)) {
                    pVar = c(pVar, annotation2);
                }
            }
        }
        return pVar;
    }

    public final InterfaceC1356b f(List<J6.i> list) {
        boolean z4;
        p.c cVar = p.f8238a;
        if (this.f8224a == null) {
            return cVar;
        }
        t.a aVar = this.b;
        if (aVar == null) {
            z4 = false;
        } else if (aVar instanceof E) {
            ((E) aVar).getClass();
            z4 = false;
        } else {
            z4 = true;
        }
        boolean z7 = this.f8226f;
        if (!z4 && !z7) {
            return cVar;
        }
        p pVarB = p.a.b;
        Class<?> cls = this.d;
        Class<?> cls2 = this.e;
        if (cls2 != null) {
            pVarB = b(pVarB, cls, cls2);
        }
        if (z7) {
            pVarB = a(pVarB, b7.i.j(cls));
        }
        for (J6.i iVar : list) {
            if (z4) {
                Class<?> cls3 = iVar.f3983a;
                pVarB = b(pVarB, cls3, aVar.a(cls3));
            }
            if (z7) {
                pVarB = a(pVarB, b7.i.j(iVar.f3983a));
            }
        }
        if (z4) {
            pVarB = b(pVarB, Object.class, aVar.a(Object.class));
        }
        return pVarB.c();
    }

    public C1043e(L6.n nVar, Class cls, L6.n nVar2) {
        this.d = cls;
        this.b = nVar2;
        this.f8225c = a7.n.f10740g;
        if (nVar == null) {
            this.f8224a = null;
            this.e = null;
        } else {
            this.f8224a = nVar.k(J6.p.USE_ANNOTATIONS) ? nVar.d() : null;
            this.e = nVar2 != null ? ((L6.o) nVar2).f4793c.a(cls) : null;
        }
        this.f8226f = this.f8224a != null;
    }
}
