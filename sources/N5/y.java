package N5;

import A.C0611q;
import P5.C0998h;
import android.util.Range;
import com.android.camera.module.J;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import r9.C3231b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends p {
    @Override // M5.g
    public final Range<Float> T4() {
        ArrayList<Integer> arrayListB = C3231b.b();
        Range<Float> range = L5.b.f4757a;
        for (Integer num : arrayListB) {
            if (num.intValue() != -1) {
                Range rangeQ5 = M5.g.Q5(num.intValue());
                if (((Float) rangeQ5.getLower()).floatValue() < ((Float) range.getLower()).floatValue()) {
                    range = new Range<>((Float) rangeQ5.getLower(), (Float) range.getUpper());
                }
                if (((Float) rangeQ5.getUpper()).floatValue() > ((Float) range.getUpper()).floatValue()) {
                    range = new Range<>((Float) range.getLower(), (Float) rangeQ5.getUpper());
                }
            }
        }
        return range;
    }

    @Override // M5.g, L5.a
    public final float W3(int i10) {
        float fW3 = super.W3(i10);
        return com.android.camera.data.data.j.X() ? fW3 : ((Float) this.f5110i.clamp(Float.valueOf(fW3))).floatValue();
    }

    @Override // N5.p, M5.g
    public final boolean h7(float f10, float f11, int i10) {
        if (((Boolean) a4.b.impl().map(new C0611q(14)).orElse(Boolean.FALSE)).booleanValue() || Z3.a.i() || i10 == 2 || i10 == 1) {
            return false;
        }
        WeakReference<J> weakReference = this.b;
        return M5.g.W7(f11, i10, weakReference.get().getCameraManager().r().f6950a, weakReference.get());
    }

    @Override // M5.g
    public final void i8(float f10) {
        float fM = M5.g.m(this.f5111j, -f10);
        Range<Float> range = this.f5110i;
        if (com.android.camera.data.data.j.X()) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.e4() && C0998h.p2()) {
                float[] fArrB = C0998h.B(F3.f.T().P());
                range = new Range<>(Float.valueOf(fArrB[0]), Float.valueOf(fArrB[1]));
            }
        }
        c0(((Float) range.clamp(Float.valueOf(fM))).floatValue(), 1);
    }

    @Override // M5.g, a4.c
    public final void n1(float f10) {
        float fM = M5.g.m(this.f5111j, f10);
        Range<Float> range = this.f5110i;
        if (com.android.camera.data.data.j.X()) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.e4() && C0998h.p2()) {
                float[] fArrB = C0998h.B(F3.f.T().P());
                range = new Range<>(Float.valueOf(fArrB[0]), Float.valueOf(fArrB[1]));
            }
        }
        c0(((Float) range.clamp(Float.valueOf(fM))).floatValue(), 1);
    }
}
