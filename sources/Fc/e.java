package Fc;

import V3.InterfaceC1065d0;
import java.util.function.Consumer;
import o3.o;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2850a;
    public final /* synthetic */ o b;

    public /* synthetic */ e(o oVar, int i10) {
        this.f2850a = i10;
        this.b = oVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
        switch (this.f2850a) {
            case 0:
                interfaceC1065d0.Bd(this.b);
                break;
            default:
                interfaceC1065d0.Bd(this.b);
                break;
        }
    }
}
