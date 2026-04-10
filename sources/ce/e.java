package ce;

import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11787a;
    public final /* synthetic */ String b;

    public /* synthetic */ e(String str, int i10) {
        this.f11787a = i10;
        this.b = str;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f11787a) {
            case 0:
                return "preloadingSingleItemBean   subKey:" + this.b;
            default:
                return "saveCover failed ,msg:" + this.b;
        }
    }
}
