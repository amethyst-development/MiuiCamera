package A3;

import P5.AbstractC0984a;
import P5.C0998h;
import com.android.camera.log.Log;
import com.android.camera.module.pano.PanoramaModule;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class T1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f580a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f581c;

    public /* synthetic */ T1(Object obj, boolean z4, int i10) {
        this.f580a = i10;
        this.f581c = obj;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f580a) {
            case 0:
                ((V3.W0) obj).onCustomWheelScroll((com.android.camera.data.data.c) this.f581c, this.b);
                break;
            case 1:
                AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
                P5.G g2 = (P5.G) this.f581c;
                g2.getClass();
                if (C0998h.o2(abstractC0984a.p())) {
                    StringBuilder sb2 = new StringBuilder("setEnableOIS ");
                    boolean z4 = this.b;
                    sb2.append(z4);
                    Log.v("CameraConfigManager", sb2.toString());
                    g2.f6521a.f6654a0 = z4;
                    P5.K.p(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                    break;
                }
                break;
            default:
                ((PanoramaModule) this.f581c).lambda$onStopShooting$6(this.b, (V3.O0) obj);
                break;
        }
    }
}
