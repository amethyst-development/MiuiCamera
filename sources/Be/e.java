package Be;

import Me.A;
import Me.C0951s;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1109a;
    public final /* synthetic */ k b;

    public /* synthetic */ e(k kVar, int i10) {
        this.f1109a = i10;
        this.b = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1109a) {
            case 0:
                A a10 = this.b.f1128F;
                if (a10 != null) {
                    a10.j();
                }
                break;
            default:
                k kVar = this.b;
                C0951s c0951s = kVar.f1129G;
                if (c0951s != null) {
                    kVar.f1140S = false;
                    c0951s.k();
                }
                break;
        }
    }
}
