package N6;

import N6.x;
import java.io.IOException;
import java.util.BitSet;
import z6.AbstractC3748i;

/* JADX INFO: loaded from: classes2.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3748i f5677a;
    public final J6.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f5678c;
    public final Object[] d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BitSet f5680g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public x f5681h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f5682i;

    public y(AbstractC3748i abstractC3748i, J6.g gVar, int i10, s sVar) {
        this.f5677a = abstractC3748i;
        this.b = gVar;
        this.e = i10;
        this.f5678c = sVar;
        this.d = new Object[i10];
        if (i10 < 32) {
            this.f5680g = null;
        } else {
            this.f5680g = new BitSet();
        }
    }

    public final Object a(M6.u uVar) throws J6.e {
        Object objM = uVar.m();
        J6.g gVar = this.b;
        if (objM != null) {
            gVar.p(uVar.m());
            throw null;
        }
        Boolean bool = uVar.f8254a.f4036a;
        boolean z4 = bool != null && bool.booleanValue();
        J6.x xVar = uVar.f5171c;
        if (z4) {
            gVar.S(uVar, "Missing required creator property '%s' (index %d)", xVar.f4041a, Integer.valueOf(uVar.k()));
            throw null;
        }
        if (gVar.K(J6.h.FAIL_ON_MISSING_CREATOR_PROPERTIES)) {
            gVar.S(uVar, "Missing creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES` enabled", xVar.f4041a, Integer.valueOf(uVar.k()));
            throw null;
        }
        try {
            Object objB = uVar.f5173g.b(gVar);
            return objB != null ? objB : uVar.p().b(gVar);
        } catch (J6.e e) {
            R6.j jVarA = uVar.a();
            if (jVarA != null) {
                e.e(jVarA.h(), xVar.f4041a);
            }
            throw e;
        }
    }

    public final boolean b(M6.u uVar, Object obj) {
        int iK = uVar.k();
        this.d[iK] = obj;
        BitSet bitSet = this.f5680g;
        if (bitSet == null) {
            int i10 = this.f5679f;
            int i11 = (1 << iK) | i10;
            if (i10 != i11) {
                this.f5679f = i11;
                int i12 = this.e - 1;
                this.e = i12;
                if (i12 <= 0) {
                    return this.f5678c == null || this.f5682i != null;
                }
            }
        } else if (!bitSet.get(iK)) {
            bitSet.set(iK);
            this.e--;
        }
        return false;
    }

    public final void c(M6.u uVar, Object obj) {
        this.f5681h = new x.c(this.f5681h, obj, uVar);
    }

    public final boolean d(String str) throws IOException {
        s sVar = this.f5678c;
        if (sVar == null || !str.equals(sVar.b.f4041a)) {
            return false;
        }
        this.f5682i = sVar.e.e(this.f5677a, this.b);
        return true;
    }
}
