package Of;

import ag.C1199f;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface b {

    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f6275a = new a();

        @Override // Of.b
        public final Rf.v a(C1199f name) {
            kotlin.jvm.internal.l.f(name, "name");
            return null;
        }

        @Override // Of.b
        public final Set<C1199f> b() {
            return Xe.y.f10170a;
        }

        @Override // Of.b
        public final Set<C1199f> c() {
            return Xe.y.f10170a;
        }

        @Override // Of.b
        public final Rf.n d(C1199f name) {
            kotlin.jvm.internal.l.f(name, "name");
            return null;
        }

        @Override // Of.b
        public final Collection e(C1199f name) {
            kotlin.jvm.internal.l.f(name, "name");
            return Xe.w.f10168a;
        }

        @Override // Of.b
        public final Set<C1199f> f() {
            return Xe.y.f10170a;
        }
    }

    Rf.v a(C1199f c1199f);

    Set<C1199f> b();

    Set<C1199f> c();

    Rf.n d(C1199f c1199f);

    Collection<Rf.q> e(C1199f c1199f);

    Set<C1199f> f();
}
