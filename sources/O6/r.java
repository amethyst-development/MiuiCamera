package O6;

import O6.AbstractC0975f;
import java.io.IOException;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends AbstractC0975f<J6.l> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r f6108g = new r(J6.l.class, null);

    public static final class a extends AbstractC0975f<W6.a> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f6109g = new a(W6.a.class, Boolean.TRUE);

        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            if (!abstractC3748i.T()) {
                gVar.C(W6.a.class, abstractC3748i);
                throw null;
            }
            W6.l lVar = gVar.f3950c.f3946l;
            lVar.getClass();
            W6.a aVar = new W6.a(lVar);
            n0(abstractC3748i, gVar, lVar, new AbstractC0975f.a(), aVar);
            return aVar;
        }

        @Override // J6.j
        public final Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
            W6.a aVar = (W6.a) obj;
            if (abstractC3748i.T()) {
                n0(abstractC3748i, gVar, gVar.f3950c.f3946l, new AbstractC0975f.a(), aVar);
                return aVar;
            }
            gVar.C(W6.a.class, abstractC3748i);
            throw null;
        }

        @Override // O6.AbstractC0975f
        public final J6.j<?> l0(boolean z4, boolean z7) {
            return new a(this, z4, z7);
        }
    }

    public static final class b extends AbstractC0975f<W6.s> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f6110g = new b(W6.s.class, Boolean.TRUE);

        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            W6.l lVar = gVar.f3950c.f3946l;
            if (abstractC3748i.U()) {
                lVar.getClass();
                W6.s sVar = new W6.s(lVar);
                n0(abstractC3748i, gVar, lVar, new AbstractC0975f.a(), sVar);
                return sVar;
            }
            if (abstractC3748i.P(EnumC3751l.FIELD_NAME)) {
                return o0(abstractC3748i, gVar, lVar, new AbstractC0975f.a());
            }
            if (abstractC3748i.P(EnumC3751l.END_OBJECT)) {
                lVar.getClass();
                return new W6.s(lVar);
            }
            gVar.C(W6.s.class, abstractC3748i);
            throw null;
        }

        @Override // J6.j
        public final Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
            W6.s sVar = (W6.s) obj;
            if (abstractC3748i.U() || abstractC3748i.P(EnumC3751l.FIELD_NAME)) {
                return (W6.s) v0(abstractC3748i, gVar, sVar, new AbstractC0975f.a());
            }
            gVar.C(W6.s.class, abstractC3748i);
            throw null;
        }

        @Override // O6.AbstractC0975f
        public final J6.j<?> l0(boolean z4, boolean z7) {
            return new b(this, z4, z7);
        }
    }

    @Override // J6.j, M6.r
    public final Object b(J6.g gVar) {
        return null;
    }

    @Override // J6.j, M6.r
    public final Object d(J6.g gVar) throws J6.k {
        gVar.f3950c.f3946l.getClass();
        return W6.q.f9838a;
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        W6.f sVar;
        AbstractC0975f.a aVar = new AbstractC0975f.a();
        W6.l lVar = gVar.f3950c.f3946l;
        int iF = abstractC3748i.f();
        if (iF == 1) {
            lVar.getClass();
            sVar = new W6.s(lVar);
            n0(abstractC3748i, gVar, lVar, aVar, sVar);
        } else {
            if (iF == 2) {
                lVar.getClass();
                return new W6.s(lVar);
            }
            if (iF != 3) {
                return iF != 5 ? m0(abstractC3748i, gVar) : o0(abstractC3748i, gVar, lVar, aVar);
            }
            lVar.getClass();
            sVar = new W6.a(lVar);
            n0(abstractC3748i, gVar, lVar, aVar, sVar);
        }
        return sVar;
    }

    @Override // O6.AbstractC0975f
    public final J6.j<?> l0(boolean z4, boolean z7) {
        return new r(this, z4, z7);
    }

    @Override // O6.AbstractC0975f, J6.j
    public final Boolean o(J6.f fVar) {
        return this.d;
    }
}
