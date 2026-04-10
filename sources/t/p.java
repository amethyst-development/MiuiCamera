package t;

import A.N;
import m.C2938j;
import o.InterfaceC3066b;

/* JADX INFO: loaded from: classes.dex */
public final class p implements InterfaceC3359b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28426a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s.g f28427c;
    public final boolean d;

    public p(String str, int i10, s.g gVar, boolean z4) {
        this.f28426a = str;
        this.b = i10;
        this.f28427c = gVar;
        this.d = z4;
    }

    @Override // t.InterfaceC3359b
    public final InterfaceC3066b a(C2938j c2938j, u.b bVar) {
        return new o.p(c2938j, bVar, this);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShapePath{name=");
        sb2.append(this.f28426a);
        sb2.append(", index=");
        return N.h(sb2, this.b, '}');
    }
}
