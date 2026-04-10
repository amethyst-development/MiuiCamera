package Gg;

import A.M2;
import Eg.M0;
import Gg.l;
import af.InterfaceC1188e;
import com.hannto.avocado.lib.RequestListener;
import kotlin.jvm.internal.D;

/* JADX INFO: loaded from: classes6.dex */
public final class q<E> extends c<E> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f3194l;

    public q(int i10, a aVar, lf.l<? super E, We.s> lVar) {
        super(i10, lVar);
        this.f3194l = aVar;
        if (aVar != a.f3157a) {
            if (i10 < 1) {
                throw new IllegalArgumentException(K2.j.g(i10, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + D.f23411a.b(c.class).getSimpleName() + " instead").toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:?, code lost:
    
        return We.s.f9920a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(E e, boolean z4) {
        m mVar;
        l.a aVar;
        lf.l<E, We.s> lVar;
        J6.z zVarF;
        if (this.f3194l == a.f3158c) {
            Object objJ = super.j(e);
            if (!(objJ instanceof l.b) || (objJ instanceof l.a)) {
                return objJ;
            }
            if (!z4 || (lVar = this.b) == null || (zVarF = Ag.d.f(lVar, e, null)) == null) {
                return We.s.f9920a;
            }
            throw zVarF;
        }
        RequestListener requestListener = g.d;
        m mVar2 = (m) c.f3162g.get(this);
        while (true) {
            long andIncrement = c.f3160c.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zU = u(andIncrement, false);
            int i10 = g.b;
            long j11 = i10;
            long j12 = j10 / j11;
            int i11 = (int) (j10 % j11);
            if (mVar2.f4123c != j12) {
                m mVarB = c.b(this, j12, mVar2);
                if (mVarB != null) {
                    mVar = mVarB;
                } else if (zU) {
                    aVar = new l.a(p());
                    break;
                }
            } else {
                mVar = mVar2;
            }
            int iD = c.d(this, mVar, i11, e, j10, requestListener, zU);
            if (iD == 0) {
                mVar.b();
                break;
            }
            if (iD == 1) {
                break;
            }
            if (iD != 2) {
                if (iD == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iD != 4) {
                    if (iD == 5) {
                        mVar.b();
                    }
                    mVar2 = mVar;
                } else {
                    if (j10 < c.d.get(this)) {
                        mVar.b();
                    }
                    aVar = new l.a(p());
                }
            } else {
                if (!zU) {
                    M0 m02 = requestListener instanceof M0 ? (M0) requestListener : null;
                    if (m02 != null) {
                        m02.b(mVar, i11 + i10);
                    }
                    h((mVar.f4123c * j11) + ((long) i11));
                    return We.s.f9920a;
                }
                mVar.i();
                aVar = new l.a(p());
            }
        }
        return aVar;
    }

    @Override // Gg.c, Gg.y
    public final Object j(E e) {
        return H(e, false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Gg.c, Gg.y
    public final Object s(InterfaceC1188e interfaceC1188e, Object obj) throws Throwable {
        J6.z zVarF;
        if (!(H(obj, true) instanceof l.a)) {
            return We.s.f9920a;
        }
        lf.l<E, We.s> lVar = this.b;
        if (lVar == null || (zVarF = Ag.d.f(lVar, obj, null)) == null) {
            throw p();
        }
        M2.c(zVarF, p());
        throw zVarF;
    }

    @Override // Gg.c
    public final boolean v() {
        return this.f3194l == a.b;
    }
}
