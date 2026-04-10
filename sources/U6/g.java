package U6;

import J6.A;
import J6.i;
import U6.g;
import V6.o;
import V6.q;
import V6.t;
import java.util.ArrayList;
import y6.InterfaceC3664E;

/* JADX INFO: loaded from: classes2.dex */
public interface g<T extends g<T>> {
    o a(Class cls);

    t b(A a10, i iVar, ArrayList arrayList);

    o c(InterfaceC3664E.b bVar, f fVar);

    default T d(Class<?> cls) {
        return a(cls);
    }

    q e(J6.f fVar, i iVar, ArrayList arrayList);

    Class<?> f();
}
