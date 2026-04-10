package N5;

import P5.C0998h;
import android.util.Range;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends p {
    @Override // M5.g
    public final Range<Float> T4() {
        float fX = C0998h.x(this.b.get().getCameraManager().getCapabilities());
        int i10 = this.f5106c;
        return !com.android.camera.data.data.m.h(i10) ? new Range<>(Float.valueOf(1.0f), Float.valueOf(fX)) : new Range<>(Float.valueOf(com.android.camera.data.data.h.z(i10)), Float.valueOf(fX));
    }
}
