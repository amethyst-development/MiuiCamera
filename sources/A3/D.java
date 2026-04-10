package A3;

import java.util.Optional;
import java.util.function.Consumer;
import s3.InterfaceC3314j;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f451a;
    public final /* synthetic */ Q0 b;

    public /* synthetic */ D(Q0 q02, int i10) {
        this.f451a = i10;
        this.b = q02;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f451a) {
            case 0:
                this.b.getClass();
                InterfaceC3314j cameraManager = ((com.android.camera.module.J) obj).getCameraManager();
                if (cameraManager != null && cameraManager.I0() != null) {
                    if (cameraManager.u0() || cameraManager.I0().L0()) {
                        cameraManager.I0().v0(!((Boolean) Optional.ofNullable((b0.E0) Z.a.a().v(b0.E0.class)).map(new A.M0(r3, 1)).orElse(Boolean.FALSE)).booleanValue());
                        cameraManager.q0();
                    }
                    break;
                }
                break;
            default:
                X3.e eVar = (X3.e) obj;
                this.b.getClass();
                if (Q0.n9()) {
                    eVar.A6();
                }
                break;
        }
    }
}
