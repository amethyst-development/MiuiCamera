package N5;

import P5.C0996g;
import P5.C0998h;
import android.util.Range;
import defpackage.C0491;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends p {
    @Override // M5.g
    public final Range<Float> T4() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zE4 = c3593b.e.e4();
        C0491 c0491 = c3593b.e;
        if (!zE4 && !c0491.d4()) {
            return L5.b.f4757a;
        }
        boolean zE42 = c0491.e4();
        int i10 = this.f5106c;
        if (zE42) {
            return new Range<>(Float.valueOf(1.0f), Float.valueOf(com.android.camera.data.data.h.y(i10)));
        }
        C0996g capabilities = this.b.get().getCameraManager().getCapabilities();
        return new Range<>(Float.valueOf(com.android.camera.data.data.h.z(i10)), Float.valueOf(Math.min(com.android.camera.data.data.h.y(i10), C0998h.x(capabilities))));
    }
}
