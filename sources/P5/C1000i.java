package P5;

import java.util.function.Consumer;

/* JADX INFO: renamed from: P5.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1000i implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7440a;
    public final /* synthetic */ G b;

    public /* synthetic */ C1000i(G g2, int i10) {
        this.f7440a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f7440a;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        G g2 = this.b;
        g2.getClass();
        switch (i10) {
            case 0:
                K.L0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 1:
                K.r0(abstractC0984a.B(), g2.f6521a);
                break;
            case 2:
                K.J0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 3:
                K.a0(1, abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            default:
                K.m(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
        }
    }
}
