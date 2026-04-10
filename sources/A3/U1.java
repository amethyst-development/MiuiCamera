package A3;

import V3.InterfaceC1065d0;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f583a;
    public final /* synthetic */ com.android.camera.data.data.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f584c;

    public /* synthetic */ U1(com.android.camera.data.data.c cVar, int i10, boolean z4) {
        this.f583a = i10;
        this.b = cVar;
        this.f584c = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f583a) {
            case 0:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                o3.o oVar = new o3.o();
                if (interfaceC1065d0.Wb(13, 255)) {
                    oVar.d(13, 255, 3);
                }
                oVar.d(7, 208, 2);
                oVar.f27103c = new o3.x();
                oVar.d = new RunnableC0666b1(this.b, this.f584c, 0);
                interfaceC1065d0.Bd(oVar);
                break;
            default:
                ((V3.N0) obj).onCustomWheelScroll(this.b, this.f584c);
                break;
        }
    }
}
