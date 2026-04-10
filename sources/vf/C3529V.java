package vf;

import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Yf.a;
import Zf.d;
import ag.C1195b;
import ag.C1196c;
import bg.AbstractC1383h;
import bg.C1381f;
import bg.InterfaceC1391p;
import hg.C2718b;
import java.lang.reflect.Method;
import kf.C2850a;
import pg.InterfaceC3162b;
import vf.AbstractC3534d;
import vf.AbstractC3535e;

/* JADX INFO: renamed from: vf.V, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3529V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1195b f29503a = C1195b.j(new C1196c("java.lang.Void"));

    public static AbstractC3534d.e a(InterfaceC0767u interfaceC0767u) {
        String strA = Kf.G.a(interfaceC0767u);
        if (strA == null) {
            if (interfaceC0767u instanceof Bf.N) {
                String strB = C2718b.k(interfaceC0767u).getName().b();
                kotlin.jvm.internal.l.e(strB, "descriptor.propertyIfAccessor.name.asString()");
                strA = Kf.A.a(strB);
            } else if (interfaceC0767u instanceof Bf.O) {
                String strB2 = C2718b.k(interfaceC0767u).getName().b();
                kotlin.jvm.internal.l.e(strB2, "descriptor.propertyIfAccessor.name.asString()");
                strA = Kf.A.b(strB2);
            } else {
                strA = interfaceC0767u.getName().b();
                kotlin.jvm.internal.l.e(strA, "descriptor.name.asString()");
            }
        }
        return new AbstractC3534d.e(new d.b(strA, Tf.u.a(interfaceC0767u, 1)));
    }

    public static AbstractC3535e b(Bf.M possiblyOverriddenProperty) {
        kotlin.jvm.internal.l.f(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        Bf.M mA = ((Bf.M) dg.i.t(possiblyOverriddenProperty)).a();
        kotlin.jvm.internal.l.e(mA, "unwrapFakeOverride(possi…rriddenProperty).original");
        if (mA instanceof pg.n) {
            pg.n nVar = (pg.n) mA;
            AbstractC1383h.e<Vf.m, a.c> propertySignature = Yf.a.d;
            kotlin.jvm.internal.l.e(propertySignature, "propertySignature");
            Vf.m mVar = nVar.f27556Y;
            a.c cVar = (a.c) Xf.e.a(mVar, propertySignature);
            if (cVar != null) {
                return new AbstractC3535e.c(mA, mVar, cVar, nVar.f27557Z, nVar.f27558a0);
            }
        } else if (mA instanceof Mf.g) {
            Bf.U source = ((Mf.g) mA).getSource();
            Qf.a aVar = source instanceof Qf.a ? (Qf.a) source : null;
            Hf.v vVarA = aVar != null ? aVar.a() : null;
            if (vVarA instanceof Hf.x) {
                return new AbstractC3535e.a(((Hf.x) vVarA).f3562a);
            }
            if (!(vVarA instanceof Hf.A)) {
                throw new C2850a("Incorrect resolution sequence for Java field " + mA + " (source = " + vVarA + ')');
            }
            Method method = ((Hf.A) vVarA).f3528a;
            Bf.O setter = mA.getSetter();
            Bf.U source2 = setter != null ? setter.getSource() : null;
            Qf.a aVar2 = source2 instanceof Qf.a ? (Qf.a) source2 : null;
            Hf.v vVarA2 = aVar2 != null ? aVar2.a() : null;
            Hf.A a10 = vVarA2 instanceof Hf.A ? (Hf.A) vVarA2 : null;
            return new AbstractC3535e.b(method, a10 != null ? a10.f3528a : null);
        }
        Ef.O getter = mA.getGetter();
        kotlin.jvm.internal.l.c(getter);
        AbstractC3534d.e eVarA = a(getter);
        Bf.O setter2 = mA.getSetter();
        return new AbstractC3535e.d(eVarA, setter2 != null ? a(setter2) : null);
    }

    public static AbstractC3534d c(InterfaceC0767u possiblySubstitutedFunction) {
        Method method;
        kotlin.jvm.internal.l.f(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        InterfaceC0767u interfaceC0767uA = ((InterfaceC0767u) dg.i.t(possiblySubstitutedFunction)).a();
        kotlin.jvm.internal.l.e(interfaceC0767uA, "unwrapFakeOverride(possi…titutedFunction).original");
        if (interfaceC0767uA instanceof InterfaceC3162b) {
            InterfaceC3162b interfaceC3162b = (InterfaceC3162b) interfaceC0767uA;
            InterfaceC1391p interfaceC1391pF = interfaceC3162b.F();
            if (interfaceC1391pF instanceof Vf.h) {
                C1381f c1381f = Zf.h.f10616a;
                d.b bVarC = Zf.h.c((Vf.h) interfaceC1391pF, interfaceC3162b.X(), interfaceC3162b.v());
                if (bVarC != null) {
                    return new AbstractC3534d.e(bVarC);
                }
            }
            if (interfaceC1391pF instanceof Vf.c) {
                C1381f c1381f2 = Zf.h.f10616a;
                d.b bVarA = Zf.h.a((Vf.c) interfaceC1391pF, interfaceC3162b.X(), interfaceC3162b.v());
                if (bVarA != null) {
                    InterfaceC0758k interfaceC0758kD = possiblySubstitutedFunction.d();
                    kotlin.jvm.internal.l.e(interfaceC0758kD, "possiblySubstitutedFunction.containingDeclaration");
                    return dg.k.b(interfaceC0758kD) ? new AbstractC3534d.e(bVarA) : new AbstractC3534d.C0426d(bVarA);
                }
            }
            return a(interfaceC0767uA);
        }
        if (interfaceC0767uA instanceof Mf.e) {
            Bf.U source = ((Mf.e) interfaceC0767uA).getSource();
            Qf.a aVar = source instanceof Qf.a ? (Qf.a) source : null;
            Hf.v vVarA = aVar != null ? aVar.a() : null;
            Hf.A a10 = vVarA instanceof Hf.A ? (Hf.A) vVarA : null;
            if (a10 != null && (method = a10.f3528a) != null) {
                return new AbstractC3534d.c(method);
            }
            throw new C2850a("Incorrect resolution sequence for Java method " + interfaceC0767uA);
        }
        if (!(interfaceC0767uA instanceof Mf.b)) {
            if ((interfaceC0767uA.getName().equals(yf.m.f30444c) && dg.h.k(interfaceC0767uA)) || ((interfaceC0767uA.getName().equals(yf.m.f30443a) && dg.h.k(interfaceC0767uA)) || (kotlin.jvm.internal.l.a(interfaceC0767uA.getName(), Af.a.e) && interfaceC0767uA.e().isEmpty()))) {
                return a(interfaceC0767uA);
            }
            throw new C2850a("Unknown origin of " + interfaceC0767uA + " (" + interfaceC0767uA.getClass() + ')');
        }
        Bf.U source2 = ((Mf.b) interfaceC0767uA).getSource();
        Qf.a aVar2 = source2 instanceof Qf.a ? (Qf.a) source2 : null;
        Hf.v vVarA2 = aVar2 != null ? aVar2.a() : null;
        if (vVarA2 instanceof Hf.u) {
            return new AbstractC3534d.b(((Hf.u) vVarA2).f3561a);
        }
        if (vVarA2 instanceof Hf.r) {
            Hf.r rVar = (Hf.r) vVarA2;
            if (rVar.f3559a.isAnnotation()) {
                return new AbstractC3534d.a(rVar.f3559a);
            }
        }
        throw new C2850a("Incorrect resolution sequence for Java constructor " + interfaceC0767uA + " (" + vVarA2 + ')');
    }
}
