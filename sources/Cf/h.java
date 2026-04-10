package Cf;

import Xe.v;
import ag.C1196c;
import java.util.Iterator;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public interface h extends Iterable<c>, InterfaceC2980a {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0016a f1738a = new C0016a();

        /* JADX INFO: renamed from: Cf.h$a$a, reason: collision with other inner class name */
        public static final class C0016a implements h {
            @Override // Cf.h
            public final c a(C1196c fqName) {
                kotlin.jvm.internal.l.f(fqName, "fqName");
                return null;
            }

            @Override // Cf.h
            public final boolean e(C1196c c1196c) {
                return b.b(this, c1196c);
            }

            @Override // Cf.h
            public final boolean isEmpty() {
                return true;
            }

            @Override // java.lang.Iterable
            public final Iterator<c> iterator() {
                return v.f10167a;
            }

            public final String toString() {
                return "EMPTY";
            }
        }
    }

    public static final class b {
        public static c a(h hVar, C1196c fqName) {
            c next;
            kotlin.jvm.internal.l.f(fqName, "fqName");
            Iterator<c> it = hVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.l.a(next.c(), fqName)) {
                    break;
                }
            }
            return next;
        }

        public static boolean b(h hVar, C1196c fqName) {
            kotlin.jvm.internal.l.f(fqName, "fqName");
            return hVar.a(fqName) != null;
        }
    }

    c a(C1196c c1196c);

    boolean e(C1196c c1196c);

    boolean isEmpty();
}
