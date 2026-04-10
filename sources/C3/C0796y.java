package C3;

import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import com.android.camera.module.LongExposureModule;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: renamed from: C3.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0796y implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1633a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1634c;
    public final /* synthetic */ Object d;

    public /* synthetic */ C0796y(Object obj, boolean z4, boolean z7, int i10) {
        this.f1633a = i10;
        this.d = obj;
        this.b = z4;
        this.f1634c = z7;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f1633a) {
            case 0:
                ((InterfaceC1087o0) obj).O9((ArrayList) this.d, this.b, this.f1634c);
                break;
            default:
                InterfaceC1086o interfaceC1086o = (InterfaceC1086o) obj;
                LongExposureModule.a aVar = (LongExposureModule.a) this.d;
                if (!this.b) {
                    boolean z4 = LongExposureModule.this.mTripodAsdEnable;
                    interfaceC1086o.ib(40, z4, this.f1634c, new Object[0]);
                } else {
                    aVar.getClass();
                }
                interfaceC1086o.ib(40, z4, this.f1634c, new Object[0]);
                break;
        }
    }
}
