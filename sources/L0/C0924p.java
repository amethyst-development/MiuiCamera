package L0;

import java.util.function.Predicate;

/* JADX INFO: renamed from: L0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0924p implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4611a;
    public final /* synthetic */ int b;

    public /* synthetic */ C0924p(int i10, int i11) {
        this.f4611a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4611a) {
            case 0:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                M0.h selectedIndex = interfaceC0915g.getSelectedIndex();
                M0.h hVar = M0.h.f5077a;
                if (selectedIndex == hVar || M0.f.f().a(interfaceC0915g.q()) != this.b) {
                    return false;
                }
                interfaceC0915g.l(interfaceC0915g.q());
                interfaceC0915g.d(hVar, true);
                return true;
            case 1:
                return ((P0.d) obj).f6484f == this.b;
            default:
                return ((T.c) obj).f8495a == this.b;
        }
    }
}
