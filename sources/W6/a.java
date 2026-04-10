package W6;

import J6.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends f<a> {
    public final ArrayList b;

    public a(l lVar) {
        super(lVar);
        this.b = new ArrayList();
    }

    @Override // J6.l
    public final J6.l A(String str) {
        return o.f9829a;
    }

    public final void D(J6.l lVar) {
        if (lVar == null) {
            lVar = C();
        }
        this.b.add(lVar);
    }

    public final void E(String str) {
        w wVarB;
        if (str == null) {
            wVarB = C();
        } else {
            this.f9809a.getClass();
            wVarB = l.b(str);
        }
        this.b.add(wVarB);
    }

    public final J6.l F(int i10) {
        if (i10 < 0) {
            return null;
        }
        ArrayList arrayList = this.b;
        if (i10 < arrayList.size()) {
            return (J6.l) arrayList.get(i10);
        }
        return null;
    }

    @Override // J6.m.a, J6.m
    public final void b(AbstractC3745f abstractC3745f, C c6, U6.h hVar) throws IOException {
        H6.c cVarE = hVar.e(abstractC3745f, hVar.d(this, EnumC3751l.START_ARRAY));
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((b) ((J6.l) it.next())).f(abstractC3745f, c6);
        }
        hVar.f(abstractC3745f, cVarE);
    }

    @Override // z6.InterfaceC3759t
    public final EnumC3751l d() {
        return EnumC3751l.START_ARRAY;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof a)) {
            return this.b.equals(((a) obj).b);
        }
        return false;
    }

    @Override // W6.b, J6.m
    public final void f(AbstractC3745f abstractC3745f, C c6) throws IOException {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        abstractC3745f.K(this);
        for (int i10 = 0; i10 < size; i10++) {
            ((J6.l) arrayList.get(i10)).f(abstractC3745f, c6);
        }
        abstractC3745f.p();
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
        a aVar = new a(this.f9809a);
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            aVar.b.add(((J6.l) it.next()).p());
        }
        return aVar;
    }

    @Override // J6.l
    public final Iterator<J6.l> r() {
        return this.b.iterator();
    }

    @Override // J6.l
    public final int size() {
        return this.b.size();
    }

    @Override // J6.l
    public final J6.l t(String str) {
        return null;
    }

    @Override // J6.l
    public final m u() {
        return m.f9821a;
    }
}
