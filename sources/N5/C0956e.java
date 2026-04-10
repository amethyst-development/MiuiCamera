package N5;

import android.util.Range;

/* JADX INFO: renamed from: N5.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0956e extends I {
    @Override // N5.I, M5.g
    public final Range<Float> T4() {
        return new Range<>(Float.valueOf(1.0f), Float.valueOf(6.0f));
    }

    @Override // N5.I, M5.g
    public final float s(float f10, String str) {
        return str != null ? Math.min(f10, Float.parseFloat(str)) : f10;
    }
}
