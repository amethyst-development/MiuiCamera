package Eg;

import af.C1192i;
import af.InterfaceC1188e;
import af.InterfaceC1189f;
import af.InterfaceC1191h;
import cf.InterfaceC1447d;

/* JADX INFO: loaded from: classes6.dex */
public final class A {
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: af.h */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    public static final InterfaceC1191h a(InterfaceC1191h interfaceC1191h, InterfaceC1191h interfaceC1191h2, final boolean z4) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) interfaceC1191h.fold(bool, new C0859x())).booleanValue();
        boolean zBooleanValue2 = ((Boolean) interfaceC1191h2.fold(bool, new C0859x())).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return interfaceC1191h.plus(interfaceC1191h2);
        }
        final kotlin.jvm.internal.C c6 = new kotlin.jvm.internal.C();
        c6.f23410a = interfaceC1191h2;
        C1192i c1192i = C1192i.f10857a;
        InterfaceC1191h interfaceC1191h3 = (InterfaceC1191h) interfaceC1191h.fold(c1192i, new lf.p() { // from class: Eg.y
            /* JADX WARN: Type inference failed for: r3v3, types: [T, af.h] */
            @Override // lf.p
            /* JADX INFO: renamed from: invoke */
            public final Object mo1invoke(Object obj, Object obj2) {
                InterfaceC1191h interfaceC1191h4 = (InterfaceC1191h) obj;
                InterfaceC1191h.a aVar = (InterfaceC1191h.a) obj2;
                if (!(aVar instanceof InterfaceC0858w)) {
                    return interfaceC1191h4.plus(aVar);
                }
                kotlin.jvm.internal.C c10 = c6;
                if (((InterfaceC1191h) c10.f23410a).get(aVar.getKey()) == null) {
                    return interfaceC1191h4.plus(z4 ? ((InterfaceC0858w) aVar).e() : (InterfaceC0858w) aVar);
                }
                c10.f23410a = ((InterfaceC1191h) c10.f23410a).minusKey(aVar.getKey());
                return interfaceC1191h4.plus(((InterfaceC0858w) aVar).w());
            }
        });
        if (zBooleanValue2) {
            c6.f23410a = ((InterfaceC1191h) c6.f23410a).fold(c1192i, new C0861z());
        }
        return interfaceC1191h3.plus((InterfaceC1191h) c6.f23410a);
    }

    public static final InterfaceC1191h b(F f10, InterfaceC1191h interfaceC1191h) {
        InterfaceC1191h interfaceC1191hA = a(f10.getCoroutineContext(), interfaceC1191h, true);
        Lg.c cVar = X.f2441a;
        return (interfaceC1191hA == cVar || interfaceC1191hA.get(InterfaceC1189f.a.f10856a) != null) ? interfaceC1191hA : interfaceC1191hA.plus(cVar);
    }

    public static final K0<?> c(InterfaceC1188e<?> interfaceC1188e, InterfaceC1191h interfaceC1191h, Object obj) {
        K0<?> k02 = null;
        if (!(interfaceC1188e instanceof InterfaceC1447d)) {
            return null;
        }
        if (interfaceC1191h.get(L0.f2436a) != null) {
            InterfaceC1447d callerFrame = (InterfaceC1447d) interfaceC1188e;
            while (true) {
                if ((callerFrame instanceof T) || (callerFrame = callerFrame.getCallerFrame()) == null) {
                    break;
                }
                if (callerFrame instanceof K0) {
                    k02 = (K0) callerFrame;
                    break;
                }
            }
            if (k02 != null) {
                k02.l0(interfaceC1191h, obj);
            }
        }
        return k02;
    }
}
