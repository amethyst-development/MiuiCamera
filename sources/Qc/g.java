package Qc;

import V3.InterfaceC1065d0;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8061a;
    public final /* synthetic */ o3.o b;

    public /* synthetic */ g(o3.o oVar, int i10) {
        this.f8061a = i10;
        this.b = oVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
        switch (this.f8061a) {
            case 0:
                interfaceC1065d0.Bd(this.b);
                break;
            default:
                interfaceC1065d0.Bd(this.b);
                break;
        }
    }
}
