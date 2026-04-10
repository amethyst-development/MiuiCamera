package N5;

import P5.C0998h;
import android.util.Range;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends p {
    @Override // M5.g
    public final Range<Float> T4() {
        float fMax = Math.max(10.0f, C0998h.x(this.b.get().getCameraManager().getCapabilities()));
        if (C3290b.Z()) {
            fMax = 2.0f;
        }
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.F4() ? new Range<>(Float.valueOf(Wb.g.f9889a), Float.valueOf(fMax)) : new Range<>(Float.valueOf(1.0f), Float.valueOf(fMax));
    }
}
