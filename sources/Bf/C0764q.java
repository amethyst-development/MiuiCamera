package Bf;

import Bf.g0;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceConfigurationError;
import lg.InterfaceC2922f;
import lg.InterfaceC2923g;
import lg.InterfaceC2924h;
import rg.AbstractC3250C;
import xg.o;

/* JADX INFO: renamed from: Bf.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0764q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f1228a;
    public static final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f1229c;
    public static final g d;
    public static final h e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f1230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j f1231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f1232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final l f1233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Map<r, Integer> f1234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final h f1235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f1236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f1237m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Deprecated
    public static final c f1238n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final xg.o f1239o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final HashMap f1240p;

    /* JADX INFO: renamed from: Bf.q$a */
    public static class a implements InterfaceC2922f {
        @Override // lg.InterfaceC2922f
        public final AbstractC3250C getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: Bf.q$b */
    public static class b implements InterfaceC2922f {
        @Override // lg.InterfaceC2922f
        public final AbstractC3250C getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: Bf.q$c */
    public static class c implements InterfaceC2922f {
        @Override // lg.InterfaceC2922f
        public final AbstractC3250C getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: Bf.q$d */
    public static class d extends AbstractC0763p {
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x0033 */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:43:? */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r4v0, types: [Bf.k, Bf.o] */
        /* JADX WARN: Type inference failed for: r4v2, types: [Bf.k] */
        /* JADX WARN: Type inference failed for: r4v3, types: [Bf.k] */
        /* JADX WARN: Type inference failed for: r4v6, types: [Bf.k] */
        @Override // Bf.r
        public final boolean c(b bVar, InterfaceC0762o interfaceC0762o, InterfaceC0758k interfaceC0758k) {
            if (interfaceC0758k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", TypedValues.TransitionType.S_FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1", "isVisible"));
            }
            if (dg.i.s(interfaceC0762o) && dg.i.f(interfaceC0758k) != V.f1203a) {
                return C0764q.d(interfaceC0762o, interfaceC0758k);
            }
            if (interfaceC0762o instanceof InterfaceC0757j) {
                ((InterfaceC0757j) interfaceC0762o).d();
            }
            while (interfaceC0762o != 0) {
                interfaceC0762o = interfaceC0762o.d();
                if (((interfaceC0762o instanceof InterfaceC0752e) && !dg.i.l(interfaceC0762o)) || (interfaceC0762o instanceof E)) {
                    break;
                }
            }
            if (interfaceC0762o == 0) {
                return false;
            }
            while (interfaceC0758k != null) {
                if (interfaceC0762o == interfaceC0758k) {
                    return true;
                }
                if (interfaceC0758k instanceof E) {
                    return (interfaceC0762o instanceof E) && ((E) interfaceC0762o).c().equals(((E) interfaceC0758k).c()) && dg.i.d(interfaceC0758k).equals(dg.i.d(interfaceC0762o));
                }
                interfaceC0758k = interfaceC0758k.d();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: Bf.q$e */
    public static class e extends AbstractC0763p {
        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: Bf.q$b */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // Bf.r
        public final boolean c(b bVar, InterfaceC0762o interfaceC0762o, InterfaceC0758k interfaceC0758k) {
            InterfaceC0758k interfaceC0758kI;
            if (interfaceC0758k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", TypedValues.TransitionType.S_FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2", "isVisible"));
            }
            if (C0764q.f1228a.c(bVar, interfaceC0762o, interfaceC0758k)) {
                if (bVar == C0764q.f1237m) {
                    return true;
                }
                if (bVar != C0764q.f1236l && (interfaceC0758kI = dg.i.i(interfaceC0762o, InterfaceC0752e.class, true)) != null && (bVar instanceof InterfaceC2924h)) {
                    return ((InterfaceC2924h) bVar).h().a().equals(interfaceC0758kI.a());
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: Bf.q$f */
    public static class f extends AbstractC0763p {
        /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: Bf.q$b */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0089, code lost:
        
            if (rg.C3274v.a(r0) == false) goto L49;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // Bf.r
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean c(b bVar, InterfaceC0762o interfaceC0762o, InterfaceC0758k interfaceC0758k) {
            InterfaceC0752e interfaceC0752e;
            if (interfaceC0758k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", TypedValues.TransitionType.S_FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3", "isVisible"));
            }
            InterfaceC0752e interfaceC0752e2 = (InterfaceC0752e) dg.i.i(interfaceC0762o, InterfaceC0752e.class, true);
            InterfaceC0752e interfaceC0752e3 = (InterfaceC0752e) dg.i.i(interfaceC0758k, InterfaceC0752e.class, false);
            if (interfaceC0752e3 == null) {
                return false;
            }
            if (interfaceC0752e2 != null && dg.i.l(interfaceC0752e2) && (interfaceC0752e = (InterfaceC0752e) dg.i.i(interfaceC0752e2, InterfaceC0752e.class, true)) != null && dg.i.r(interfaceC0752e3.m(), interfaceC0752e.a())) {
                return true;
            }
            InterfaceC0762o interfaceC0762oT = interfaceC0762o instanceof InterfaceC0749b ? dg.i.t((InterfaceC0749b) interfaceC0762o) : interfaceC0762o;
            InterfaceC0752e interfaceC0752e4 = (InterfaceC0752e) dg.i.i(interfaceC0762oT, InterfaceC0752e.class, true);
            if (interfaceC0752e4 == null) {
                return false;
            }
            if (dg.i.r(interfaceC0752e3.m(), interfaceC0752e4.a()) && bVar != C0764q.f1238n) {
                if ((interfaceC0762oT instanceof InterfaceC0749b) && !(interfaceC0762oT instanceof InterfaceC0757j) && bVar != C0764q.f1237m) {
                    if (bVar != C0764q.f1236l && bVar != 0) {
                        if (!(bVar instanceof InterfaceC2923g)) {
                            bVar.getType();
                            throw null;
                        }
                        AbstractC3250C abstractC3250CB = ((InterfaceC2923g) bVar).b();
                        if (!dg.i.r(abstractC3250CB, interfaceC0752e3)) {
                        }
                    }
                }
                return true;
            }
            return c(bVar, interfaceC0762o, interfaceC0752e3.d());
        }
    }

    /* JADX INFO: renamed from: Bf.q$g */
    public static class g extends AbstractC0763p {
        @Override // Bf.r
        public final boolean c(b bVar, InterfaceC0762o interfaceC0762o, InterfaceC0758k interfaceC0758k) {
            if (interfaceC0758k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", TypedValues.TransitionType.S_FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4", "isVisible"));
            }
            if (!dg.i.d(interfaceC0758k).t(dg.i.d(interfaceC0762o))) {
                return false;
            }
            C0764q.f1239o.a(interfaceC0762o, interfaceC0758k);
            return true;
        }
    }

    /* JADX INFO: renamed from: Bf.q$h */
    public static class h extends AbstractC0763p {
        @Override // Bf.r
        public final boolean c(b bVar, InterfaceC0762o interfaceC0762o, InterfaceC0758k interfaceC0758k) {
            if (interfaceC0758k != null) {
                return true;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", TypedValues.TransitionType.S_FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5", "isVisible"));
        }
    }

    /* JADX INFO: renamed from: Bf.q$i */
    public static class i extends AbstractC0763p {
        @Override // Bf.r
        public final boolean c(b bVar, InterfaceC0762o interfaceC0762o, InterfaceC0758k interfaceC0758k) {
            if (interfaceC0758k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", TypedValues.TransitionType.S_FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6", "isVisible"));
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    /* JADX INFO: renamed from: Bf.q$j */
    public static class j extends AbstractC0763p {
        @Override // Bf.r
        public final boolean c(b bVar, InterfaceC0762o interfaceC0762o, InterfaceC0758k interfaceC0758k) {
            if (interfaceC0758k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", TypedValues.TransitionType.S_FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7", "isVisible"));
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    /* JADX INFO: renamed from: Bf.q$k */
    public static class k extends AbstractC0763p {
        @Override // Bf.r
        public final boolean c(b bVar, InterfaceC0762o interfaceC0762o, InterfaceC0758k interfaceC0758k) {
            if (interfaceC0758k != null) {
                return false;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", TypedValues.TransitionType.S_FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8", "isVisible"));
        }
    }

    /* JADX INFO: renamed from: Bf.q$l */
    public static class l extends AbstractC0763p {
        @Override // Bf.r
        public final boolean c(b bVar, InterfaceC0762o interfaceC0762o, InterfaceC0758k interfaceC0758k) {
            if (interfaceC0758k != null) {
                return false;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", TypedValues.TransitionType.S_FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9", "isVisible"));
        }
    }

    static {
        d dVar = new d(g0.e.f1221c);
        f1228a = dVar;
        e eVar = new e(g0.f.f1222c);
        b = eVar;
        f fVar = new f(g0.g.f1223c);
        f1229c = fVar;
        g gVar = new g(g0.b.f1218c);
        d = gVar;
        h hVar = new h(g0.h.f1224c);
        e = hVar;
        i iVar = new i(g0.d.f1220c);
        f1230f = iVar;
        j jVar = new j(g0.a.f1217c);
        f1231g = jVar;
        k kVar = new k(g0.c.f1219c);
        f1232h = kVar;
        l lVar = new l(g0.i.f1225c);
        f1233i = lVar;
        Collections.unmodifiableSet(Xe.k.V(new r[]{dVar, eVar, gVar, iVar}));
        HashMap map = new HashMap(6);
        map.put(eVar, 0);
        map.put(dVar, 0);
        map.put(gVar, 1);
        map.put(fVar, 1);
        map.put(hVar, 2);
        f1234j = Collections.unmodifiableMap(map);
        f1235k = hVar;
        f1236l = new a();
        f1237m = new b();
        f1238n = new c();
        try {
            Iterator it = Arrays.asList(new xg.o[0]).iterator();
            f1239o = it.hasNext() ? (xg.o) it.next() : o.a.f30168a;
            f1240p = new HashMap();
            f(dVar);
            f(eVar);
            f(fVar);
            f(gVar);
            f(hVar);
            f(iVar);
            f(jVar);
            f(kVar);
            f(lVar);
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void a(int i10) {
        String str = i10 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 16 ? 3 : 2];
        if (i10 != 1 && i10 != 3 && i10 != 5 && i10 != 7) {
            switch (i10) {
                case 9:
                    break;
                case 10:
                case 12:
                    objArr[0] = "first";
                    break;
                case 11:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = TypedValues.TransitionType.S_FROM;
        }
        if (i10 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i10) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case 5:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case 6:
            case 7:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case 9:
                objArr[2] = "findInvisibleMember";
                break;
            case 10:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    public static Integer b(r rVar, r rVar2) {
        if (rVar == null) {
            a(12);
            throw null;
        }
        if (rVar2 == null) {
            a(13);
            throw null;
        }
        Integer numA = rVar.a().a(rVar2.a());
        if (numA != null) {
            return numA;
        }
        Integer numA2 = rVar2.a().a(rVar.a());
        if (numA2 != null) {
            return Integer.valueOf(-numA2.intValue());
        }
        return null;
    }

    public static InterfaceC0762o c(b bVar, InterfaceC0749b interfaceC0749b, InterfaceC0758k interfaceC0758k) {
        InterfaceC0762o interfaceC0762oC;
        if (interfaceC0749b == null) {
            a(8);
            throw null;
        }
        if (interfaceC0758k == null) {
            a(9);
            throw null;
        }
        for (InterfaceC0762o interfaceC0762o = (InterfaceC0762o) interfaceC0749b.a(); interfaceC0762o != null && interfaceC0762o.getVisibility() != f1230f; interfaceC0762o = (InterfaceC0762o) dg.i.i(interfaceC0762o, InterfaceC0762o.class, true)) {
            if (!interfaceC0762o.getVisibility().c(bVar, interfaceC0762o, interfaceC0758k)) {
                return interfaceC0762o;
            }
        }
        if (!(interfaceC0749b instanceof Ef.U) || (interfaceC0762oC = c(bVar, ((Ef.U) interfaceC0749b).A(), interfaceC0758k)) == null) {
            return null;
        }
        return interfaceC0762oC;
    }

    public static boolean d(InterfaceC0762o interfaceC0762o, InterfaceC0758k interfaceC0758k) {
        if (interfaceC0758k == null) {
            a(7);
            throw null;
        }
        V vF = dg.i.f(interfaceC0758k);
        if (vF != V.f1203a) {
            return vF.equals(dg.i.f(interfaceC0762o));
        }
        return false;
    }

    public static boolean e(r rVar) {
        if (rVar != null) {
            return rVar == f1228a || rVar == b;
        }
        a(14);
        throw null;
    }

    public static void f(AbstractC0763p abstractC0763p) {
        f1240p.put(abstractC0763p.f1227a, abstractC0763p);
    }

    public static r g(h0 h0Var) {
        if (h0Var == null) {
            a(15);
            throw null;
        }
        r rVar = (r) f1240p.get(h0Var);
        if (rVar != null) {
            return rVar;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + h0Var);
    }
}
