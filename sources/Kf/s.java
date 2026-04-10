package Kf;

import Bf.AbstractC0763p;
import Bf.C0764q;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0762o;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4468a;
    public static final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f4469c;
    public static final HashMap d;

    public static class a extends AbstractC0763p {
        @Override // Bf.r
        public final boolean c(C0764q.b bVar, InterfaceC0762o interfaceC0762o, InterfaceC0758k interfaceC0758k) {
            if (interfaceC0758k != null) {
                return s.c(interfaceC0762o, interfaceC0758k);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", TypedValues.TransitionType.S_FROM, "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1", "isVisible"));
        }
    }

    public static class b extends AbstractC0763p {
        @Override // Bf.r
        public final boolean c(C0764q.b bVar, InterfaceC0762o interfaceC0762o, InterfaceC0758k interfaceC0758k) {
            if (interfaceC0758k != null) {
                return s.b(bVar, interfaceC0762o, interfaceC0758k);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", TypedValues.TransitionType.S_FROM, "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2", "isVisible"));
        }
    }

    public static class c extends AbstractC0763p {
        @Override // Bf.r
        public final boolean c(C0764q.b bVar, InterfaceC0762o interfaceC0762o, InterfaceC0758k interfaceC0758k) {
            if (interfaceC0758k != null) {
                return s.b(bVar, interfaceC0762o, interfaceC0758k);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", TypedValues.TransitionType.S_FROM, "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3", "isVisible"));
        }
    }

    static {
        a aVar = new a(Ff.a.f2947c);
        f4468a = aVar;
        b bVar = new b(Ff.c.f2949c);
        b = bVar;
        c cVar = new c(Ff.b.f2948c);
        f4469c = cVar;
        HashMap map = new HashMap();
        d = map;
        map.put(aVar.f1227a, aVar);
        map.put(bVar.f1227a, bVar);
        map.put(cVar.f1227a, cVar);
    }

    public static /* synthetic */ void a(int i10) {
        String str = (i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = TypedValues.TransitionType.S_FROM;
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i10 == 5 || i10 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i10 == 2 || i10 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i10 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i10 != 5 && i10 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(C0764q.b bVar, InterfaceC0762o interfaceC0762o, InterfaceC0758k interfaceC0758k) {
        if (interfaceC0758k == null) {
            a(1);
            throw null;
        }
        int i10 = dg.i.f21526a;
        if (c(interfaceC0762o instanceof InterfaceC0749b ? dg.i.t((InterfaceC0749b) interfaceC0762o) : interfaceC0762o, interfaceC0758k)) {
            return true;
        }
        return C0764q.f1229c.c(bVar, interfaceC0762o, interfaceC0758k);
    }

    public static boolean c(InterfaceC0762o interfaceC0762o, InterfaceC0758k interfaceC0758k) {
        if (interfaceC0762o == null) {
            a(2);
            throw null;
        }
        if (interfaceC0758k == null) {
            a(3);
            throw null;
        }
        Bf.E e = (Bf.E) dg.i.i(interfaceC0762o, Bf.E.class, false);
        Bf.E e2 = (Bf.E) dg.i.i(interfaceC0758k, Bf.E.class, false);
        return (e2 == null || e == null || !e.c().equals(e2.c())) ? false : true;
    }
}
