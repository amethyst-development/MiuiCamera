package af;

import kotlin.jvm.internal.l;
import lf.p;

/* JADX INFO: renamed from: af.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC1191h {

    /* JADX INFO: renamed from: af.h$a */
    public interface a extends InterfaceC1191h {

        /* JADX INFO: renamed from: af.h$a$a, reason: collision with other inner class name */
        public static final class C0167a {
            public static <R> R a(a aVar, R r10, p<? super R, ? super a, ? extends R> operation) {
                l.f(operation, "operation");
                return operation.mo1invoke(r10, aVar);
            }

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: af.h$a */
            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends a> E b(a aVar, b<E> key) {
                l.f(key, "key");
                if (l.a(aVar.getKey(), key)) {
                    return aVar;
                }
                return null;
            }

            public static InterfaceC1191h c(a aVar, b<?> key) {
                l.f(key, "key");
                return l.a(aVar.getKey(), key) ? C1192i.f10857a : aVar;
            }

            public static InterfaceC1191h d(a aVar, InterfaceC1191h context) {
                l.f(context, "context");
                return context == C1192i.f10857a ? aVar : (InterfaceC1191h) context.fold(aVar, new C1190g());
            }
        }

        b<?> getKey();
    }

    /* JADX INFO: renamed from: af.h$b */
    public interface b<E extends a> {
    }

    <R> R fold(R r10, p<? super R, ? super a, ? extends R> pVar);

    <E extends a> E get(b<E> bVar);

    InterfaceC1191h minusKey(b<?> bVar);

    InterfaceC1191h plus(InterfaceC1191h interfaceC1191h);
}
