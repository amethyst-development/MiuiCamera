package ce;

import A.N2;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: ce.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class C1441b implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11784a;
    public final /* synthetic */ zd.d b;

    public /* synthetic */ C1441b(int i10, zd.d dVar) {
        this.f11784a = i10;
        this.b = dVar;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f11784a) {
            case 0:
                return N2.g("preloadingMinorCategoryIcon   minor:", this.b.f30765a);
            default:
                return N2.g("onMinorCategorySelected  minor:", this.b.f30765a);
        }
    }
}
