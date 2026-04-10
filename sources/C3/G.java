package C3;

import A.C0561g;
import A3.C0741x1;
import P5.AbstractC0984a;
import P5.C0998h;
import V3.InterfaceC1087o0;
import V3.b1;
import android.graphics.Rect;
import com.android.camera.module.BaseModule;
import java.lang.ref.WeakReference;
import java.util.Optional;
import java.util.function.Consumer;
import x3.C3619e;

/* JADX INFO: loaded from: classes2.dex */
public class G implements AbstractC0984a.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<com.android.camera.module.J> f1325a;

    public G(BaseModule baseModule) {
        this.f1325a = new WeakReference<>(baseModule);
    }

    @Override // P5.AbstractC0984a.e
    public void a(final P5.J[] jArr, final C3619e c3619e, final Rect rect) {
        final com.android.camera.module.J jOrElse = c().filter(new B(0)).filter(new C(0)).orElse(null);
        if (jOrElse == null || jArr == null) {
            return;
        }
        final Rect rectD = C0998h.d(jOrElse.getCameraManager().getCapabilities());
        b1.impl().ifPresent(new D(jArr, rectD, rect, 0));
        InterfaceC1087o0.impl().ifPresent(new Consumer() { // from class: C3.E
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                InterfaceC1087o0 interfaceC1087o0 = (InterfaceC1087o0) obj;
                Rect rect2 = rect;
                P5.J[] jArr2 = jArr;
                C3619e c3619e2 = c3619e;
                Rect rect3 = rectD;
                if (interfaceC1087o0.Hb(jArr2, c3619e2, rect3, rect2)) {
                    com.android.camera.module.J j10 = jOrElse;
                    if (!j10.getModuleState().isDeparted() && j10.getModuleState().i()) {
                        V3.J.impl().filter(new F(0, jArr2, j10)).ifPresent(new C0741x1(rect3, jArr2));
                    }
                    if (!interfaceC1087o0.Ne() || !interfaceC1087o0.Nc() || j10.getCameraManager().I0() == null || j10.getCameraManager().I0().k0() || j10.getCameraManager().r() == null || 4 != j10.getCameraManager().N().f6521a.f6694j0) {
                        return;
                    }
                    interfaceC1087o0.Ze(7);
                }
            }
        });
    }

    @Override // P5.AbstractC0984a.e
    public boolean b() {
        return ((Boolean) c().map(new C0561g(4)).orElse(Boolean.FALSE)).booleanValue();
    }

    public final Optional<com.android.camera.module.J> c() {
        return Optional.ofNullable(this.f1325a.get());
    }
}
