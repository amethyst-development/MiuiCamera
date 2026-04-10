package V1;

import V1.F;
import V1.G;
import V1.n;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: V1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1053d implements InterfaceC1052c {
    @Override // V1.InterfaceC1052c
    public final C1051b f() {
        return t(1);
    }

    @Override // V1.InterfaceC1052c
    public final C1051b g(int i10) {
        return K2.j.f(i10);
    }

    @Override // V1.InterfaceC1052c
    public final C1051b o(c1.j extraFeature) {
        kotlin.jvm.internal.l.f(extraFeature, "extraFeature");
        if (!Z.a.f().O() || Z.a.f().U()) {
            return null;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c()) {
            if ((!C3290b.L() && !C3290b.S()) || (extraFeature.h() & 2) == 0) {
                return null;
            }
        } else if (!C3594c.d() || (extraFeature.h() & 1) == 0) {
            return null;
        }
        n.a aVar = new n.a();
        aVar.b = 206;
        aVar.d = true;
        return aVar.a();
    }

    @Override // V1.InterfaceC1052c
    public final C1051b q(int i10) {
        G.a aVar = new G.a();
        aVar.f8923a = i10;
        return aVar.a();
    }

    @Override // V1.InterfaceC1052c
    public final C1051b t(int i10) {
        F.a aVar = new F.a();
        aVar.f8923a = i10;
        return aVar.a();
    }

    @Override // V1.InterfaceC1052c
    public final C1051b u() {
        return q(1);
    }
}
