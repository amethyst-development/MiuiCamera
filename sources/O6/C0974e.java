package O6;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: O6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0974e extends y<AtomicReference<Object>> {
    @Override // J6.j, M6.r
    public final Object b(J6.g gVar) throws J6.k {
        return null;
    }

    @Override // O6.y, J6.j, M6.r
    public final Object d(J6.g gVar) throws J6.k {
        return new AtomicReference(this.f6158g.d(gVar));
    }

    @Override // O6.y, J6.j
    public final Object j(J6.g gVar) throws J6.k {
        return new AtomicReference(this.f6158g.d(gVar));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // O6.y
    public final Object l0(AtomicReference<Object> atomicReference) {
        return atomicReference.get();
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // O6.y
    public final AtomicReference<Object> m0(Object obj) {
        return new AtomicReference<>(obj);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // O6.y
    public final AtomicReference<Object> n0(AtomicReference<Object> atomicReference, Object obj) {
        AtomicReference<Object> atomicReference2 = atomicReference;
        atomicReference2.set(obj);
        return atomicReference2;
    }

    @Override // O6.y, J6.j
    public final Boolean o(J6.f fVar) {
        return Boolean.TRUE;
    }

    /* JADX DEBUG: Return type fixed from 'O6.y' to match base method */
    @Override // O6.y
    public final y<AtomicReference<Object>> o0(U6.e eVar, J6.j jVar) {
        return new C0974e(this.d, this.e, eVar, jVar);
    }
}
