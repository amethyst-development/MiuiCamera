package A3;

import V3.InterfaceC1096t0;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0685g0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f690a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C0685g0(boolean z4, int i10) {
        this.f690a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f690a) {
            case 0:
                ((com.android.camera.ui.e0) obj).i(De.d.f1945Z, this.b);
                break;
            case 1:
                FragmentCineManuallyExtra.lambda$onHiddenChanged$5(this.b, (V3.G0) obj);
                break;
            default:
                ((InterfaceC1096t0) obj).changeViewAccessibility(this.b);
                break;
        }
    }
}
