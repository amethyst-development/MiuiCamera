package N5;

import A.C0630u;
import A3.H2;
import P5.C0996g;
import P5.C0998h;
import V3.InterfaceC1069f0;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import com.android.camera.log.Log;
import d6.C2215h;
import d6.J;
import d6.K;
import java.util.List;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: renamed from: N5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0954c extends p {
    @Override // M5.g
    public final Range<Float> T4() {
        float fFloatValue;
        super.T4();
        C0996g capabilities = this.b.get().getCameraManager().getCapabilities();
        if (!Z.a.f().O() && C0998h.b2(capabilities)) {
            return new Range<>(Float.valueOf(1.0f), Float.valueOf(C0998h.x(capabilities)));
        }
        int i10 = this.f5106c;
        if (com.android.camera.data.data.h.A0(i10)) {
            return Wb.g.f9890c;
        }
        if (com.android.camera.data.data.h.c1(i10)) {
            return L5.b.b;
        }
        if (C3290b.Z()) {
            Range<Float> range = L5.b.b;
            if (C3593b.C0436b.f29857a.e.F4()) {
                range = new Range<>(Float.valueOf(Wb.g.f9889a), Float.valueOf(2.0f));
            }
            if (!C3290b.Y()) {
                return range;
            }
            List<Float> listB = Wb.g.b();
            return listB.size() > 1 ? new Range<>(listB.get(0), (Float) H2.g(1, listB)) : range;
        }
        if (capabilities == null) {
            fFloatValue = 0.0f;
        } else {
            if (capabilities.f7231X4 == null) {
                J<CameraCharacteristics.Key<Float>> j10 = C2215h.f20888B3;
                if (capabilities.B0(j10.b())) {
                    Float f10 = (Float) K.g(capabilities.d, j10, 47806);
                    capabilities.f7231X4 = Float.valueOf(f10 == null ? 0.0f : f10.floatValue());
                } else {
                    Log.d("CameraCapabilities", "SCALER_AVAILABLE_MAX_DIGITAL_ZOOM_IN_CAPTURE is null.", new Object[0]);
                    capabilities.f7231X4 = Float.valueOf(0.0f);
                }
            }
            fFloatValue = capabilities.f7231X4.floatValue();
        }
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3593b.u()) {
            if (fFloatValue == 0.0f) {
                fFloatValue = c3593b.a1() ? C0998h.x(capabilities) : C0998h.x(F3.f.T().Y());
            }
            return new Range<>(Float.valueOf(com.android.camera.data.data.h.z(i10)), Float.valueOf(fFloatValue));
        }
        if (fFloatValue == 0.0f) {
            fFloatValue = C0998h.x(capabilities);
        }
        return new Range<>(Float.valueOf(1.0f), Float.valueOf(fFloatValue));
    }

    @Override // N5.p, M5.g, L5.a
    public final void v2() {
        super.v2();
        if (!Z.a.f().I() || ((Boolean) InterfaceC1069f0.impl().map(new C0630u(0)).orElse(Boolean.FALSE)).booleanValue()) {
            return;
        }
        this.b.get().getCameraManager().I0().w0(this.f5111j);
    }
}
