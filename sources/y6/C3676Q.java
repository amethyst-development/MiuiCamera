package y6;

import java.util.HashMap;
import y6.AbstractC3670K;

/* JADX INFO: renamed from: y6.Q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3676Q implements InterfaceC3673N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f30263a;

    @Override // y6.InterfaceC3673N
    public final C3676Q a() {
        return new C3676Q();
    }

    @Override // y6.InterfaceC3673N
    public final boolean b(InterfaceC3673N interfaceC3673N) {
        return interfaceC3673N.getClass() == C3676Q.class;
    }

    @Override // y6.InterfaceC3673N
    public final Object c(AbstractC3670K.a aVar) {
        HashMap map = this.f30263a;
        if (map == null) {
            return null;
        }
        return map.get(aVar);
    }

    @Override // y6.InterfaceC3673N
    public final void d(AbstractC3670K.a aVar, Object obj) {
        HashMap map = this.f30263a;
        if (map == null) {
            this.f30263a = new HashMap();
        } else {
            Object obj2 = map.get(aVar);
            if (obj2 != null) {
                if (obj2 == obj) {
                    return;
                }
                throw new IllegalStateException("Already had POJO for id (" + aVar.f30257c.getClass().getName() + ") [" + aVar + "]");
            }
        }
        this.f30263a.put(aVar, obj);
    }
}
