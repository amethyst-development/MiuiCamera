package P5;

import java.util.function.Consumer;

/* JADX INFO: renamed from: P5.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1027w implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7557a;
    public final /* synthetic */ G b;

    public /* synthetic */ C1027w(G g2, int i10) {
        this.f7557a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f7557a;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        G g2 = this.b;
        g2.getClass();
        switch (i10) {
            case 0:
                K.j0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 1:
                K.R(abstractC0984a.B(), g2.f6521a);
                break;
            case 2:
                K.t0(abstractC0984a.B(), g2.f6521a);
                break;
            case 3:
                K.v0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 4:
                K.T(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            default:
                K.W(abstractC0984a.B(), g2.f6521a);
                break;
        }
    }
}
