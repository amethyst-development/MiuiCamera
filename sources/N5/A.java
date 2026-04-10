package N5;

import P5.C0998h;
import android.util.Range;

/* JADX INFO: loaded from: classes2.dex */
public class A extends p {
    @Override // M5.g
    public final Range<Float> T4() {
        return new Range<>(Float.valueOf(1.0f), Float.valueOf(C0998h.K2() ? 6.0f : 2.0f));
    }

    @Override // M5.g, L5.a
    public float W3(int i10) {
        float fW3 = super.W3(i10);
        if (!com.android.camera.data.data.j.v()) {
            return fW3;
        }
        Wb.g.j(fW3);
        throw null;
    }
}
