package N5;

import A.C0611q;
import P5.C0996g;
import P5.C0998h;
import android.util.Range;
import com.android.camera.module.J;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import r9.C3231b;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends I {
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

    @Override // N5.I, M5.g, L5.a
    public final float W3(int i10) {
        float fW3 = super.W3(i10);
        int iX = F3.f.T().x();
        C0996g capabilities = this.b.get().getCameraManager().getCapabilities();
        int i11 = this.f5106c;
        String strF = com.android.camera.data.data.j.f(i11);
        if ("tele".equals(strF)) {
            iX = F3.f.T().j();
        } else if ("ultra".equals(strF)) {
            iX = F3.f.T().A();
        } else if ("macro".equals(strF)) {
            iX = F3.f.T().h();
        } else if ("Standalone".equals(strF)) {
            iX = F3.f.T().s();
        }
        return ((Float) M5.g.Z5(iX, i11, capabilities, true).clamp(Float.valueOf(fW3))).floatValue();
    }

    @Override // N5.I, M5.g
    public final Range<Float> Z() {
        Range<Float> rangeZ = super.Z();
        WeakReference<J> weakReference = this.b;
        if (!F3.f.c0(weakReference.get().getActualCameraId())) {
            return rangeZ;
        }
        float fJ0 = C0998h.j0(com.android.camera.data.data.j.g(this.f5106c), weakReference.get().getCameraManager().getCapabilities());
        Range<Float> rangeCreate = fJ0 > 0.0f ? Range.create(Float.valueOf(1.0f), Float.valueOf(fJ0)) : null;
        return rangeCreate != null ? rangeCreate : rangeZ;
    }

    @Override // N5.I, M5.g
    public final Range<Float> h0() {
        ArrayList<Integer> arrayListB = C3231b.b();
        Range<Float> range = L5.b.f4757a;
        for (Integer num : arrayListB) {
            if (num.intValue() != -1) {
                Range<Float> rangeZ5 = M5.g.Z5(num.intValue(), this.f5106c, this.b.get().getCameraManager().getCapabilities(), true);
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

    @Override // N5.I, M5.g
    public final boolean h7(float f10, float f11, int i10) {
        if (((Boolean) a4.b.impl().map(new C0611q(14)).orElse(Boolean.FALSE)).booleanValue() || Z3.a.i() || i10 == 2 || i10 == 1) {
            return false;
        }
        WeakReference<J> weakReference = this.b;
        return M5.g.W7(f11, i10, weakReference.get().getCameraManager().r().f6950a, weakReference.get());
    }

    @Override // M5.g
    public final void i8(float f10) {
        c0(((Float) this.f5110i.clamp(Float.valueOf(M5.g.m(this.f5111j, -f10)))).floatValue(), 1);
    }

    @Override // M5.g, a4.c
    public final void n1(float f10) {
        c0(((Float) this.f5110i.clamp(Float.valueOf(M5.g.m(this.f5111j, f10)))).floatValue(), 1);
    }
}
