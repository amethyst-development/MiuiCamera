package Z6;

import J6.m;
import java.io.IOException;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class G extends Q<J6.m> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G f10434c = new G(J6.m.class);

    @Override // J6.n
    public final boolean d(J6.C c6, Object obj) {
        J6.m mVar = (J6.m) obj;
        if (mVar instanceof m.a) {
            return ((m.a) mVar).isEmpty();
        }
        return false;
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        ((J6.m) obj).f(abstractC3745f, c6);
    }

    @Override // J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        ((J6.m) obj).b(abstractC3745f, c6, hVar);
    }
}
