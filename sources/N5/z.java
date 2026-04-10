package N5;

import P5.C0996g;
import P5.C0998h;
import android.util.Range;
import b0.Y;
import com.android.camera.module.J;
import java.lang.ref.WeakReference;
import s3.InterfaceC3314j;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends I {
    @Override // N5.I, M5.g
    public final Range<Float> T4() {
        super.T4();
        WeakReference<J> weakReference = this.b;
        C0996g capabilities = weakReference.get().getCameraManager().getCapabilities();
        InterfaceC3314j cameraManager = weakReference.get().getCameraManager();
        int i10 = this.f5106c;
        boolean zR = com.android.camera.data.data.j.R(i10);
        Float fValueOf = Float.valueOf(3.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        if (!zR) {
            return F3.f.f0(cameraManager.getActualCameraId()) ? new Range<>(fValueOf2, Float.valueOf(2.0f)) : new Range<>(fValueOf2, fValueOf);
        }
        Y y10 = (Y) Z.a.a().v(Y.class);
        return (!y10.j("ultra_tele") || com.android.camera.data.data.h.A0(i10)) ? (!y10.j("tele") || com.android.camera.data.data.h.A0(i10)) ? (!y10.j("ultra_wide") || com.android.camera.data.data.h.A0(i10)) ? (com.android.camera.data.data.h.c1(i10) || com.android.camera.data.data.h.A0(i10)) ? L5.b.b : new Range<>(fValueOf2, Float.valueOf(Math.min(6.0f, C0998h.x(capabilities)))) : new Range<>(Float.valueOf(0.6f), fValueOf) : new Range<>(Float.valueOf(com.android.camera.data.data.h.z(i10)), Float.valueOf(M5.g.v4(i10, capabilities))) : new Range<>(Float.valueOf(com.android.camera.data.data.h.z(i10)), Float.valueOf(M5.g.H4(capabilities)));
    }

    @Override // N5.I, M5.g
    public final Range<Float> Z() {
        Range<Float> rangeZ = super.Z();
        float fW = C0998h.W(this.b.get().getCameraManager().getCapabilities());
        return fW > 0.0f ? Range.create(Float.valueOf(1.0f), Float.valueOf(fW)) : rangeZ;
    }

    @Override // N5.I, M5.g
    public final Range<Float> h0() {
        super.h0();
        WeakReference<J> weakReference = this.b;
        C0996g capabilities = weakReference.get().getCameraManager().getCapabilities();
        InterfaceC3314j cameraManager = weakReference.get().getCameraManager();
        int i10 = this.f5106c;
        boolean zR = com.android.camera.data.data.j.R(i10);
        Float fValueOf = Float.valueOf(3.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        if (!zR) {
            return F3.f.f0(cameraManager.getActualCameraId()) ? new Range<>(fValueOf2, Float.valueOf(2.0f)) : new Range<>(fValueOf2, fValueOf);
        }
        Y y10 = (Y) Z.a.a().v(Y.class);
        return (!y10.j("ultra_tele") || com.android.camera.data.data.h.A0(i10)) ? (!y10.j("tele") || com.android.camera.data.data.h.A0(i10)) ? (!y10.j("ultra_wide") || com.android.camera.data.data.h.A0(i10)) ? (com.android.camera.data.data.h.c1(i10) || com.android.camera.data.data.h.A0(i10)) ? L5.b.b : new Range<>(fValueOf2, Float.valueOf(Math.min(6.0f, C0998h.x(capabilities)))) : new Range<>(Float.valueOf(0.6f), fValueOf) : new Range<>(Float.valueOf(com.android.camera.data.data.h.z(i10)), Float.valueOf(M5.g.v4(i10, capabilities))) : new Range<>(Float.valueOf(com.android.camera.data.data.h.z(i10)), Float.valueOf(M5.g.H4(capabilities)));
    }

    @Override // N5.I, M5.g
    public final boolean h7(float f10, float f11, int i10) {
        WeakReference<J> weakReference = this.b;
        if (!weakReference.get().isCameraSwitchingDuringZoomingAllowed() || !com.android.camera.data.data.j.R(this.f5106c)) {
            return false;
        }
        if (((Y) Z.a.a().v(Y.class)).f11247a <= 3) {
            super.h7(f10, f11, i10);
            return false;
        }
        if (((Y) Z.a.a().v(Y.class)).j("ultra_wide") && f10 >= 1.0f && f11 < 1.0f) {
            M5.g.U7(weakReference.get(), false);
            return true;
        }
        Y y10 = (Y) Z.a.a().v(Y.class);
        boolean zJ = y10.j("tele");
        boolean zJ2 = y10.j("ultra_tele");
        if (f11 >= 1.0f && (((f10 < 1.0f || (f10 >= Wb.g.d() && zJ)) && f11 < Wb.g.d()) || (!zJ && zJ2 && f10 >= Wb.g.e() && f11 < Wb.g.e()))) {
            M5.g.U7(weakReference.get(), false);
            return true;
        }
        Y y11 = (Y) Z.a.a().v(Y.class);
        boolean zJ3 = y11.j("tele");
        boolean zJ4 = y11.j("ultra_tele");
        if (zJ3 && f11 >= Wb.g.d() && f11 < Wb.g.e() && (f10 < Wb.g.d() || (zJ4 && f10 >= Wb.g.e()))) {
            M5.g.U7(weakReference.get(), false);
            return true;
        }
        if (((Y) Z.a.a().v(Y.class)).j("ultra_tele") && f11 >= Wb.g.e() && f10 < Wb.g.e()) {
            M5.g.U7(weakReference.get(), false);
            return true;
        }
        Y y12 = (Y) Z.a.a().v(Y.class);
        boolean zJ5 = y12.j("ultra_wide");
        boolean zJ6 = y12.j("tele");
        boolean zJ7 = y12.j("ultra_tele");
        if (!F3.f.f0(weakReference.get().getActualCameraId()) || f11 < 1.0f || !zJ5) {
            if (weakReference.get().getCameraManager().r().f6950a != F3.f.T().x() || ((f11 < Wb.g.d() || !zJ6) && (f11 < Wb.g.e() || !zJ7))) {
                return false;
            }
            M5.g.U7(weakReference.get(), false);
        }
        M5.g.U7(weakReference.get(), false);
        return true;
    }
}
