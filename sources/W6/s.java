package W6;

import J6.A;
import J6.B;
import J6.C;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends f<s> {
    public final LinkedHashMap b;

    public s(l lVar) {
        super(lVar);
        this.b = new LinkedHashMap();
    }

    @Override // J6.l
    public final J6.l A(String str) {
        J6.l lVar = (J6.l) this.b.get(str);
        return lVar != null ? lVar : o.f9829a;
    }

    public final void D(int i10, String str) {
        this.f9809a.getClass();
        this.b.put(str, l.a(i10));
    }

    public final void E(long j10, String str) {
        this.f9809a.getClass();
        this.b.put(str, new n(j10));
    }

    public final void F(String str, String str2) {
        w wVarB;
        if (str2 == null) {
            wVarB = C();
        } else {
            this.f9809a.getClass();
            wVarB = l.b(str2);
        }
        this.b.put(str, wVarB);
    }

    public final J6.l G(String str, J6.l lVar) {
        if (lVar == null) {
            lVar = C();
        }
        return (J6.l) this.b.put(str, lVar);
    }

    public final void H(AbstractC3745f abstractC3745f, C c6, boolean z4, boolean z7) throws IOException {
        for (Map.Entry entry : this.b.entrySet()) {
            b bVar = (b) entry.getValue();
            if (z4) {
                bVar.getClass();
                if (!(bVar instanceof a) || !bVar.isEmpty()) {
                }
            }
            if (!z7 || bVar.u() != m.e) {
                abstractC3745f.r((String) entry.getKey());
                bVar.f(abstractC3745f, c6);
            }
        }
    }

    public final void I(String str, J6.l lVar) {
        if (lVar == null) {
            lVar = C();
        }
        this.b.put(str, lVar);
    }

    @Override // J6.m.a, J6.m
    public final void b(AbstractC3745f abstractC3745f, C c6, U6.h hVar) throws IOException {
        boolean z4;
        boolean z7;
        if (c6 != null) {
            B b = B.WRITE_EMPTY_JSON_ARRAYS;
            A a10 = c6.f3931a;
            z4 = !a10.r(b);
            L6.m mVar = L6.m.WRITE_NULL_PROPERTIES;
            L6.j jVar = a10.f4796h;
            jVar.getClass();
            mVar.getClass();
            z7 = !mVar.c(jVar.f4777a);
        } else {
            z4 = false;
            z7 = false;
        }
        H6.c cVarE = hVar.e(abstractC3745f, hVar.d(this, EnumC3751l.START_OBJECT));
        if (z4 || z7) {
            H(abstractC3745f, c6, z4, z7);
        } else {
            for (Map.Entry entry : this.b.entrySet()) {
                J6.l lVar = (J6.l) entry.getValue();
                abstractC3745f.r((String) entry.getKey());
                lVar.f(abstractC3745f, c6);
            }
        }
        hVar.f(abstractC3745f, cVarE);
    }

    @Override // z6.InterfaceC3759t
    public final EnumC3751l d() {
        return EnumC3751l.START_OBJECT;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof s)) {
            return this.b.equals(((s) obj).b);
        }
        return false;
    }

    @Override // W6.b, J6.m
    public final void f(AbstractC3745f abstractC3745f, C c6) throws IOException {
        if (c6 != null) {
            B b = B.WRITE_EMPTY_JSON_ARRAYS;
            A a10 = c6.f3931a;
            boolean zR = a10.r(b);
            boolean z4 = !zR;
            L6.m mVar = L6.m.WRITE_NULL_PROPERTIES;
            L6.j jVar = a10.f4796h;
            jVar.getClass();
            mVar.getClass();
            boolean zC = mVar.c(jVar.f4777a);
            boolean z7 = !zC;
            if (!zR || !zC) {
                abstractC3745f.M(this);
                H(abstractC3745f, c6, z4, z7);
                abstractC3745f.q();
                return;
            }
        }
        abstractC3745f.M(this);
        for (Map.Entry entry : this.b.entrySet()) {
            J6.l lVar = (J6.l) entry.getValue();
            abstractC3745f.r((String) entry.getKey());
            lVar.f(abstractC3745f, c6);
        }
        abstractC3745f.q();
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // J6.m.a
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // J6.l
    public final J6.l p() {
        s sVar = new s(this.f9809a);
        for (Map.Entry entry : this.b.entrySet()) {
            sVar.b.put(entry.getKey(), ((J6.l) entry.getValue()).p());
        }
        return sVar;
    }

    @Override // J6.l
    public final Iterator<J6.l> r() {
        return this.b.values().iterator();
    }

    @Override // J6.l
    public final Iterator<Map.Entry<String, J6.l>> s() {
        return this.b.entrySet().iterator();
    }

    @Override // J6.l
    public final int size() {
        return this.b.size();
    }

    @Override // J6.l
    public final J6.l t(String str) {
        return (J6.l) this.b.get(str);
    }

    @Override // J6.l
    public final m u() {
        return m.f9824g;
    }
}
