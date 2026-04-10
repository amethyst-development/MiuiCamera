package A;

import V3.InterfaceC1064d;
import com.android.camera.Camera;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f124a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f125c;

    public /* synthetic */ Q0(Object obj, boolean z4, int i10) {
        this.f124a = i10;
        this.f125c = obj;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f124a) {
            case 0:
                ((InterfaceC1064d) obj).ve(((Camera) this.f125c).f12109d1, this.b);
                break;
            case 1:
                ((V3.N0) obj).onCustomWheelScroll((b0.B0) this.f125c, this.b);
                break;
            default:
                ((DualVideoModuleBase) this.f125c).lambda$showModeSwitchLayout$11(this.b, (V3.A0) obj);
                break;
        }
    }
}
