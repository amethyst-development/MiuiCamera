package L6;

import J6.AbstractC0891a;
import L6.n;
import R6.A;
import R6.C1042d;
import R6.H;
import R6.t;
import java.io.Serializable;
import y6.InterfaceC3687k;
import y6.InterfaceC3694r;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n<T extends n<T>> implements t.a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4789a;
    public final a b;

    static {
        InterfaceC3694r.b bVar = InterfaceC3694r.b.e;
        InterfaceC3687k.d dVar = InterfaceC3687k.d.f30282h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public n(a aVar, long j10) {
        this.b = aVar;
        this.f4789a = j10;
    }

    public static <F extends Enum<F> & e> int b(Class<F> cls) {
        int iA = 0;
        for (Object obj : (Enum[]) cls.getEnumConstants()) {
            e eVar = (e) obj;
            if (eVar.b()) {
                iA |= eVar.a();
            }
        }
        return iA;
    }

    public final J6.i c(Class<?> cls) {
        return this.b.f4760a.k(cls);
    }

    public final AbstractC0891a d() {
        return k(J6.p.USE_ANNOTATIONS) ? this.b.f4761c : A.f8165a;
    }

    public abstract f e(Class<?> cls);

    public abstract InterfaceC3687k.d f(Class<?> cls);

    public abstract H<?> g(Class<?> cls, C1042d c1042d);

    public final void h() {
        this.b.getClass();
    }

    public final R6.q i(J6.i iVar) {
        this.b.b.getClass();
        R6.q qVarB = R6.r.b(this, iVar);
        return qVarB == null ? R6.q.g(iVar, this, R6.r.c(this, iVar, this)) : qVarB;
    }

    public final R6.q j(Class cls) {
        return i(c(cls));
    }

    public final boolean k(J6.p pVar) {
        return (this.f4789a & pVar.b) != 0;
    }

    public n(o oVar, long j10) {
        this.b = oVar.b;
        this.f4789a = j10;
    }

    public n(o oVar, a aVar) {
        this.b = aVar;
        this.f4789a = oVar.f4789a;
    }
}
