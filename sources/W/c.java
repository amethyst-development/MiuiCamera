package W;

import A.J;
import A3.C0714o0;
import S3.g;
import V3.InterfaceC1092r0;
import a2.y;
import android.widget.ImageView;
import com.android.camera.features.mode.capture.A;
import s4.e;

/* JADX INFO: loaded from: classes.dex */
public final class c implements T3.b {
    @Override // T3.b
    public final boolean gg(int i10) {
        return y.a(i10, false, false).f17155a == 1;
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.f8385c.put(T3.b.class, this);
    }

    @Override // T3.b
    public final boolean u6() {
        return ((Boolean) Z.a.g().t(e.class).map(new C0714o0(10)).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
    }

    @Override // T3.b
    public final boolean wb() {
        return ((Boolean) InterfaceC1092r0.impl().map(new J(9)).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // T3.b
    public final void za(ImageView imageView) {
        A.g(imageView, true);
        A.e(imageView);
    }
}
