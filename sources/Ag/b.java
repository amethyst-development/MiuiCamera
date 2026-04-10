package Ag;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import lf.l;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: Add missing generic type declarations: [N] */
    public static class a<N> extends AbstractC0003b<N, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f971a;
        public final /* synthetic */ boolean[] b;

        public a(l lVar, boolean[] zArr) {
            this.f971a = lVar;
            this.b = zArr;
        }

        @Override // Ag.b.d
        public final Object a() {
            return Boolean.valueOf(this.b[0]);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, lf.l] */
        @Override // Ag.b.d
        public final boolean b(N n5) {
            boolean zBooleanValue = ((Boolean) this.f971a.invoke(n5)).booleanValue();
            boolean[] zArr = this.b;
            if (zBooleanValue) {
                zArr[0] = true;
            }
            return !zArr[0];
        }
    }

    /* JADX INFO: renamed from: Ag.b$b, reason: collision with other inner class name */
    public static abstract class AbstractC0003b<N, R> implements d<N, R> {
        @Override // Ag.b.d
        public void c(N n5) {
        }
    }

    public interface c<N> {
        Iterable<? extends N> f(N n5);
    }

    public interface d<N, R> {
        R a();

        boolean b(N n5);

        void c(N n5);
    }

    public static class e<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashSet f972a = new HashSet();
    }

    public static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (i10) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static Object b(Collection collection, c cVar, AbstractC0003b abstractC0003b) {
        e eVar = new e();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c(it.next(), cVar, eVar, abstractC0003b);
        }
        return abstractC0003b.a();
    }

    public static void c(Object obj, c cVar, e eVar, AbstractC0003b abstractC0003b) {
        if (obj == null) {
            a(22);
            throw null;
        }
        if (eVar.f972a.add(obj) && abstractC0003b.b(obj)) {
            Iterator it = cVar.f(obj).iterator();
            while (it.hasNext()) {
                c(it.next(), cVar, eVar, abstractC0003b);
            }
            abstractC0003b.c(obj);
        }
    }

    public static <N> Boolean d(Collection<N> collection, c<N> cVar, l<N, Boolean> lVar) {
        if (lVar != null) {
            return (Boolean) b(collection, cVar, new a(lVar, new boolean[1]));
        }
        a(9);
        throw null;
    }
}
