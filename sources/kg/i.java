package kg;

import Bf.T;
import Xe.y;
import ag.C1199f;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public interface i extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23366a = a.f23367a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f23367a = new a();
        public static final C0330a b = C0330a.f23368a;

        /* JADX INFO: renamed from: kg.i$a$a, reason: collision with other inner class name */
        public static final class C0330a extends Lambda implements lf.l<C1199f, Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0330a f23368a = new C0330a(1);

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.l
            public final Boolean invoke(C1199f c1199f) {
                C1199f it = c1199f;
                kotlin.jvm.internal.l.f(it, "it");
                return Boolean.TRUE;
            }
        }
    }

    public static final class b extends j {
        public static final b b = new b();

        @Override // kg.j, kg.i
        public final Set<C1199f> a() {
            return y.f10170a;
        }

        @Override // kg.j, kg.i
        public final Set<C1199f> c() {
            return y.f10170a;
        }

        @Override // kg.j, kg.i
        public final Set<C1199f> f() {
            return y.f10170a;
        }
    }

    Set<C1199f> a();

    Collection b(C1199f c1199f, Jf.b bVar);

    Set<C1199f> c();

    Set<C1199f> f();

    Collection<? extends T> g(C1199f c1199f, Jf.b bVar);
}
