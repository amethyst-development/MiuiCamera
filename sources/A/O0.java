package A;

import V3.InterfaceC1061b0;
import androidx.fragment.app.Fragment;
import com.android.camera.Camera;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import s3.InterfaceC3310f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f114a;
    public final /* synthetic */ int b;

    public /* synthetic */ O0(int i10, int i11) {
        this.f114a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.b;
        switch (this.f114a) {
            case 0:
                InterfaceC3310f interfaceC3310f = (InterfaceC3310f) obj;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                interfaceC3310f.k0(false);
                interfaceC3310f.Q(i10);
                break;
            case 1:
                e0.p pVar = (e0.p) obj;
                pVar.getClass();
                pVar.h(Z.a.f(), i10);
                pVar.z(pVar.p(), null);
                pVar.x(true);
                break;
            case 2:
                ((InterfaceC1061b0) ((Fragment) obj)).onContainerVisibilityChange(i10, 21, false);
                break;
            default:
                ((a4.d) obj).ii(i10);
                break;
        }
    }
}
