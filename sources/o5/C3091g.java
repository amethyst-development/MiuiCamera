package o5;

import Be.n;
import com.android.camera.log.Log;
import com.android.camera.ui.d0;

/* JADX INFO: renamed from: o5.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3091g implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3090f f27142a;

    public C3091g(C3090f c3090f) {
        this.f27142a = c3090f;
    }

    @Override // Be.n
    public final void z() {
        C3090f c3090f = this.f27142a;
        if (c3090f.f27126j == null) {
            Log.w("RenderListenerV1", "onFrameAvailable() cameraScreenNail is null", new Object[0]);
            return;
        }
        d0 d0VarQ = c3090f.q();
        if (d0VarQ != null) {
            d0VarQ.onRenderRequested();
        }
    }
}
