package Ka;

import A.B;
import V3.InterfaceC1064d;
import com.android.camera.module.BaseModule;
import com.android.camera.module.J;

/* JADX INFO: loaded from: classes5.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f4306a;

    public n(r rVar) {
        this.f4306a = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1064d.impl().ifPresent(new B(23));
        J j10 = this.f4306a.f4317a.get();
        if (j10 == null || !(j10 instanceof BaseModule)) {
            return;
        }
        ((BaseModule) j10).lockScreenOrientation(false);
    }
}
