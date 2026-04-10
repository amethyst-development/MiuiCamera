package O6;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ArrayBlockingQueue;
import z6.AbstractC3748i;

/* JADX INFO: renamed from: O6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0970a extends C0977h {
    @Override // O6.C0977h, O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        return eVar.c(abstractC3748i, gVar);
    }

    @Override // O6.C0977h
    public final Collection<Object> n0(AbstractC3748i abstractC3748i, J6.g gVar, Collection<Object> collection) throws IOException {
        if (collection == null) {
            collection = new ArrayList<>();
        }
        Collection<Object> collectionN0 = super.n0(abstractC3748i, gVar, collection);
        return collectionN0.isEmpty() ? new ArrayBlockingQueue(1, false) : new ArrayBlockingQueue(collectionN0.size(), false, collectionN0);
    }

    @Override // O6.C0977h
    public final Collection<Object> o0(J6.g gVar) throws IOException {
        return null;
    }

    @Override // O6.C0977h
    public final C0977h q0(J6.j jVar, J6.j jVar2, U6.e eVar, M6.r rVar, Boolean bool) {
        return new C0970a(this.d, jVar2, eVar, this.f6077j, jVar, rVar, bool);
    }
}
