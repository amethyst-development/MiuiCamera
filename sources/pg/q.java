package pg;

import Bf.X;
import Cf.h;
import Ef.AbstractC0800c;
import Vf.r;
import Xe.u;
import ag.C1199f;
import hg.C2718b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends AbstractC0800c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ng.n f27577k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Vf.r f27578l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C3161a f27579m;

    public static final class a extends Lambda implements InterfaceC2906a<List<? extends Cf.c>> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final List<? extends Cf.c> invoke() {
            q qVar = q.this;
            ng.n nVar = qVar.f27577k;
            return u.s0(nVar.f26872a.e.a(qVar.f27578l, nVar.b));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q(ng.n c6, Vf.r rVar, int i10) {
        int i11;
        kotlin.jvm.internal.l.f(c6, "c");
        ng.l lVar = c6.f26872a;
        qg.l lVar2 = lVar.f26854a;
        h.a.C0016a c0016a = h.a.f1738a;
        C1199f c1199fS = Ag.a.s(c6.b, rVar.e);
        r.c cVar = rVar.f9371g;
        kotlin.jvm.internal.l.e(cVar, "proto.variance");
        int iOrdinal = cVar.ordinal();
        if (iOrdinal != 0) {
            i11 = 1;
            if (iOrdinal == 1) {
                i11 = 3;
            } else if (iOrdinal != 2) {
                throw new We.h();
            }
        } else {
            i11 = 2;
        }
        super(lVar2, c6.f26873c, c0016a, c1199fS, i11, rVar.f9370f, i10, X.a.f1204a);
        this.f27577k = c6;
        this.f27578l = rVar;
        this.f27579m = new C3161a(lVar.f26854a, new a());
    }

    @Override // Ef.AbstractC0808k
    public final void C0(AbstractC3250C type) {
        kotlin.jvm.internal.l.f(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x0054 */
    /* JADX DEBUG: Type inference failed for r2v7. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // Ef.AbstractC0808k
    public final List<AbstractC3250C> D0() {
        ng.n nVar = this.f27577k;
        Xf.g typeTable = nVar.d;
        Vf.r rVar = this.f27578l;
        kotlin.jvm.internal.l.f(rVar, "<this>");
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        List<Vf.p> list = rVar.f9372h;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> upperBoundIdList = rVar.f9373i;
            kotlin.jvm.internal.l.e(upperBoundIdList, "upperBoundIdList");
            List<Integer> list2 = upperBoundIdList;
            arrayList = new ArrayList(Xe.m.y(list2, 10));
            for (Integer it : list2) {
                kotlin.jvm.internal.l.e(it, "it");
                arrayList.add(typeTable.a(it.intValue()));
            }
        }
        if (arrayList.isEmpty()) {
            return Bg.l.q(C2718b.e(this).m());
        }
        Iterable iterable = (Iterable) arrayList;
        ArrayList arrayList2 = new ArrayList(Xe.m.y(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList2.add(nVar.f26876h.g((Vf.p) it2.next()));
        }
        return arrayList2;
    }

    @Override // Cf.b, Cf.a
    public final Cf.h getAnnotations() {
        return this.f27579m;
    }
}
