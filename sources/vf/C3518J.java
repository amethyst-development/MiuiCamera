package vf;

import Bf.C0764q;
import Bf.EnumC0753f;
import Bf.InterfaceC0758k;
import Yf.a;
import Zf.d;
import ag.C1195b;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kf.C2850a;
import rg.o0;
import vf.AbstractC3516H;
import vf.AbstractC3534d;
import vf.AbstractC3535e;
import wf.g;
import wf.i;

/* JADX INFO: renamed from: vf.J, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3518J {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0104  */
    /* JADX WARN: Type inference failed for: r0v34, types: [We.f, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final wf.f a(AbstractC3516H.a aVar, boolean z4) throws ClassNotFoundException {
        AbstractC3534d.e eVar;
        Method method;
        wf.f aVar2;
        a.b bVar;
        if (AbstractC3546p.f29573a.a(aVar.p().f29471h)) {
            return wf.j.f29942a;
        }
        C1195b c1195b = C3529V.f29503a;
        AbstractC3535e abstractC3535eB = C3529V.b(aVar.p().l());
        if (abstractC3535eB instanceof AbstractC3535e.c) {
            AbstractC3535e.c cVar = (AbstractC3535e.c) abstractC3535eB;
            Method methodI = null;
            a.c cVar2 = cVar.f29524c;
            if (z4) {
                bVar = (cVar2.b & 4) == 4 ? cVar2.e : null;
                if (bVar != null) {
                    AbstractC3546p abstractC3546p = aVar.p().f29469f;
                    int i10 = bVar.f10350c;
                    Xf.c cVar3 = cVar.d;
                    methodI = abstractC3546p.i(cVar3.getString(i10), cVar3.getString(bVar.d));
                }
                if (methodI == null) {
                    aVar2 = !Modifier.isStatic(methodI.getModifiers()) ? aVar.n() ? new g.AbstractC0440g.a(methodI, d(aVar)) : new g.AbstractC0440g.d(methodI) : aVar.p().l().getAnnotations().e(X.f29505a) ? aVar.n() ? new g.AbstractC0440g.b(methodI) : new g.AbstractC0440g.e(methodI) : aVar.n() ? new g.AbstractC0440g.c(methodI, d(aVar)) : new g.AbstractC0440g.f(methodI);
                } else if (dg.k.d(aVar.p().l()) && kotlin.jvm.internal.l.a(aVar.p().l().getVisibility(), C0764q.d)) {
                    Class clsS = bc.f.s(aVar.p().l().d());
                    if (clsS == null) {
                        throw new C2850a("Underlying property of inline class " + aVar.p() + " should have a field");
                    }
                    Method methodM = bc.f.m(clsS, aVar.p().l());
                    aVar2 = aVar.n() ? new i.a(methodM, d(aVar)) : new i.b(methodM, Bg.l.q(methodM.getDeclaringClass()));
                } else {
                    Field field = (Field) aVar.p().f29473j.getValue();
                    if (field == null) {
                        throw new C2850a("No accessors or field is found for property " + aVar.p());
                    }
                    aVar2 = b(aVar, z4, field);
                }
            } else {
                if ((cVar2.b & 8) == 8) {
                    bVar = cVar2.f10357f;
                }
                if (bVar != null) {
                }
                if (methodI == null) {
                }
            }
        } else if (abstractC3535eB instanceof AbstractC3535e.a) {
            aVar2 = b(aVar, z4, ((AbstractC3535e.a) abstractC3535eB).f29521a);
        } else {
            if (!(abstractC3535eB instanceof AbstractC3535e.b)) {
                if (!(abstractC3535eB instanceof AbstractC3535e.d)) {
                    throw new We.h();
                }
                if (z4) {
                    eVar = ((AbstractC3535e.d) abstractC3535eB).f29526a;
                } else {
                    eVar = ((AbstractC3535e.d) abstractC3535eB).b;
                    if (eVar == null) {
                        throw new C2850a("No setter found for property " + aVar.p());
                    }
                }
                AbstractC3546p abstractC3546p2 = aVar.p().f29469f;
                d.b bVar2 = eVar.f29520a;
                Method methodI2 = abstractC3546p2.i(bVar2.f10610a, bVar2.b);
                if (methodI2 != null) {
                    Modifier.isStatic(methodI2.getModifiers());
                    return aVar.n() ? new g.AbstractC0440g.a(methodI2, d(aVar)) : new g.AbstractC0440g.d(methodI2);
                }
                throw new C2850a("No accessor found for property " + aVar.p());
            }
            if (z4) {
                method = ((AbstractC3535e.b) abstractC3535eB).f29522a;
            } else {
                AbstractC3535e.b bVar3 = (AbstractC3535e.b) abstractC3535eB;
                method = bVar3.b;
                if (method == null) {
                    throw new C2850a("No source found for setter of Java method property: " + bVar3.f29522a);
                }
            }
            aVar2 = aVar.n() ? new g.AbstractC0440g.a(method, d(aVar)) : new g.AbstractC0440g.d(method);
        }
        return bc.f.i(aVar.o(), aVar2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final wf.g<Field> b(AbstractC3516H.a<?, ?> aVar, boolean z4, Field field) {
        Bf.M mL = aVar.p().l();
        InterfaceC0758k containingDeclaration = mL.d();
        kotlin.jvm.internal.l.e(containingDeclaration, "containingDeclaration");
        if (dg.i.l(containingDeclaration)) {
            InterfaceC0758k interfaceC0758kD = containingDeclaration.d();
            if ((dg.i.n(interfaceC0758kD, EnumC0753f.b) || dg.i.n(interfaceC0758kD, EnumC0753f.e)) && (!(mL instanceof pg.n) || !Zf.h.d(((pg.n) mL).f27556Y))) {
            }
        } else if (Modifier.isStatic(field.getModifiers())) {
            if (!aVar.p().l().getAnnotations().e(X.f29505a)) {
                return z4 ? new g.e.C0439e(field, false) : new g.f.e(field, c(aVar), false);
            }
            if (z4) {
                return aVar.n() ? new g.e.b(field, false) : new g.e.d(field, true);
            }
            return aVar.n() ? new g.f.b(field, c(aVar), false) : new g.f.d(field, c(aVar), true);
        }
        if (z4) {
            if (aVar.n()) {
                return new g.e.a(d(aVar), field);
            }
            kotlin.jvm.internal.l.f(field, "field");
            return new g.e.c(field, true);
        }
        if (aVar.n()) {
            return new g.f.a(field, c(aVar), d(aVar));
        }
        boolean zC = c(aVar);
        kotlin.jvm.internal.l.f(field, "field");
        return new g.f.c(field, zC, true);
    }

    public static final boolean c(AbstractC3516H.a<?, ?> aVar) {
        return !o0.f(aVar.p().l().getType());
    }

    public static final Object d(AbstractC3516H.a<?, ?> aVar) {
        kotlin.jvm.internal.l.f(aVar, "<this>");
        AbstractC3516H<?> abstractC3516HP = aVar.p();
        return bc.f.h(abstractC3516HP.f29472i, abstractC3516HP.l());
    }
}
