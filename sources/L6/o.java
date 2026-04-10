package L6;

import J6.AbstractC0891a;
import L6.e;
import L6.f;
import L6.i;
import L6.o;
import R6.C1042d;
import R6.E;
import R6.H;
import b7.z;
import java.util.HashMap;
import y6.InterfaceC3682f;
import y6.InterfaceC3687k;
import y6.InterfaceC3692p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o<CFG extends e, T extends o<CFG, T>> extends n<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f.a f4790i = f.a.b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f4791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f4792k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E f4793c;
    public final V6.n d;
    public final i.a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f4794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f4795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f4796h;

    static {
        long j10 = 0;
        for (J6.p pVar : J6.p.values()) {
            if (pVar.f4019a) {
                j10 |= pVar.b;
            }
        }
        f4791j = j10;
        f4792k = J6.p.AUTO_DETECT_FIELDS.b | J6.p.AUTO_DETECT_GETTERS.b | J6.p.AUTO_DETECT_IS_GETTERS.b | J6.p.AUTO_DETECT_SETTERS.b | J6.p.AUTO_DETECT_CREATORS.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public o(a aVar, V6.n nVar, E e, z zVar, g gVar, j jVar) {
        super(aVar, f4791j);
        this.f4793c = e;
        this.d = nVar;
        this.f4794f = zVar;
        this.e = i.a.f4775c;
        this.f4795g = gVar;
        this.f4796h = jVar;
    }

    @Override // R6.t.a
    public final Class<?> a(Class<?> cls) {
        return this.f4793c.a(cls);
    }

    @Override // L6.n
    public final f e(Class<?> cls) {
        HashMap map = this.f4795g.f4772a;
        f fVar = map == null ? null : (f) map.get(cls);
        return fVar == null ? f4790i : fVar;
    }

    @Override // L6.n
    public final InterfaceC3687k.d f(Class<?> cls) {
        HashMap map = this.f4795g.f4772a;
        if (map != null) {
        }
        return InterfaceC3687k.d.f30282h;
    }

    @Override // L6.n
    public final H<?> g(Class<?> cls, C1042d c1042d) {
        H.a aVar;
        boolean zU = b7.i.u(cls);
        g gVar = this.f4795g;
        if (zU) {
            aVar = H.a.f8206g;
        } else {
            H.a aVar2 = gVar.f4773c;
            long j10 = this.f4789a;
            long j11 = f4792k;
            aVar = aVar2;
            if ((j10 & j11) != j11) {
                boolean zK = k(J6.p.AUTO_DETECT_FIELDS);
                InterfaceC3682f.a aVar3 = InterfaceC3682f.a.f30267c;
                H.a aVar4 = aVar2;
                if (!zK) {
                    InterfaceC3682f.a aVar5 = aVar2.e;
                    aVar4 = aVar2;
                    if (aVar5 != aVar3) {
                        aVar4 = new H.a(aVar2.f8207a, aVar2.b, aVar2.f8208c, aVar2.d, aVar3);
                    }
                }
                H.a aVar6 = aVar4;
                if (!k(J6.p.AUTO_DETECT_GETTERS)) {
                    InterfaceC3682f.a aVar7 = aVar4.f8207a;
                    aVar6 = aVar4;
                    if (aVar7 != aVar3) {
                        aVar6 = new H.a(aVar3, aVar4.b, aVar4.f8208c, aVar4.d, aVar4.e);
                    }
                }
                H.a aVar8 = aVar6;
                if (!k(J6.p.AUTO_DETECT_IS_GETTERS)) {
                    InterfaceC3682f.a aVar9 = aVar6.b;
                    aVar8 = aVar6;
                    if (aVar9 != aVar3) {
                        aVar8 = new H.a(aVar6.f8207a, aVar3, aVar6.f8208c, aVar6.d, aVar6.e);
                    }
                }
                H.a aVar10 = aVar8;
                if (!k(J6.p.AUTO_DETECT_SETTERS)) {
                    InterfaceC3682f.a aVar11 = aVar8.f8208c;
                    aVar10 = aVar8;
                    if (aVar11 != aVar3) {
                        aVar10 = new H.a(aVar8.f8207a, aVar8.b, aVar3, aVar8.d, aVar8.e);
                    }
                }
                aVar = aVar10;
                if (!k(J6.p.AUTO_DETECT_CREATORS)) {
                    InterfaceC3682f.a aVar12 = aVar10.d;
                    aVar = aVar10;
                    if (aVar12 != aVar3) {
                        aVar = new H.a(aVar10.f8207a, aVar10.b, aVar10.f8208c, aVar3, aVar10.e);
                    }
                }
            }
        }
        AbstractC0891a abstractC0891aD = d();
        H<?> hB = aVar;
        if (abstractC0891aD != null) {
            hB = abstractC0891aD.b(c1042d, aVar);
        }
        HashMap map = gVar.f4772a;
        if ((map == null ? null : (f) map.get(cls)) == null) {
            return hB;
        }
        H.a aVar13 = (H.a) hB;
        aVar13.getClass();
        return aVar13;
    }

    public abstract T l(a aVar);

    public final InterfaceC3692p.a m(Class<?> cls, C1042d c1042d) {
        AbstractC0891a abstractC0891aD = d();
        InterfaceC3692p.a aVarH = abstractC0891aD == null ? null : abstractC0891aD.H(this, c1042d);
        HashMap map = this.f4795g.f4772a;
        if (map != null) {
        }
        InterfaceC3692p.a aVar = InterfaceC3692p.a.f30287f;
        if (aVarH == null) {
            return null;
        }
        return aVarH;
    }

    public final T n(a7.o oVar) {
        a aVar = this.b;
        if (aVar.f4760a != oVar) {
            aVar = new a(aVar.b, aVar.f4761c, oVar, aVar.e, aVar.f4762f, aVar.f4763g, aVar.d);
        }
        return (T) l(aVar);
    }

    public o(o<CFG, T> oVar, a aVar) {
        super(oVar, aVar);
        this.f4793c = oVar.f4793c;
        this.d = oVar.d;
        this.f4794f = oVar.f4794f;
        this.e = oVar.e;
        this.f4795g = oVar.f4795g;
        this.f4796h = oVar.f4796h;
    }

    public o(o<CFG, T> oVar, long j10) {
        super(oVar, j10);
        this.f4793c = oVar.f4793c;
        this.d = oVar.d;
        this.f4794f = oVar.f4794f;
        this.e = oVar.e;
        this.f4795g = oVar.f4795g;
        this.f4796h = oVar.f4796h;
    }
}
