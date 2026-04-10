package N5;

import P5.C0998h;
import android.util.Range;

/* JADX INFO: renamed from: N5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0952a extends p {
    @Override // M5.g
    public final Range<Float> T4() {
        return new Range<>(Float.valueOf(1.0f), Float.valueOf(Math.min(10.0f, C0998h.x(this.b.get().getCameraManager().getCapabilities()))));
    }
}
