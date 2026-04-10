package N5;

import P5.C0996g;
import android.util.Range;
import java.util.ArrayList;
import r9.C3231b;

/* JADX INFO: renamed from: N5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0955d extends I {
    @Override // N5.I, M5.g
    public final Range<Float> T4() {
        ArrayList<Integer> arrayListB = C3231b.b();
        Range<Float> range = L5.b.f4757a;
        C0996g capabilities = this.b.get().getCameraManager().getCapabilities();
        for (Integer num : arrayListB) {
            if (num.intValue() != -1) {
                Range<Float> rangeZ5 = M5.g.Z5(num.intValue(), this.f5106c, capabilities, true);
                if (((Float) rangeZ5.getLower()).floatValue() < ((Float) range.getLower()).floatValue()) {
                    range = new Range<>((Float) rangeZ5.getLower(), (Float) range.getUpper());
                }
                if (((Float) rangeZ5.getUpper()).floatValue() > ((Float) range.getUpper()).floatValue()) {
                    range = new Range<>((Float) range.getLower(), (Float) rangeZ5.getUpper());
                }
            }
        }
        return range;
    }
}
