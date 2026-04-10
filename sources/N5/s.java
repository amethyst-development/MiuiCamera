package N5;

import P5.C0996g;
import P5.C0998h;
import android.util.Range;
import com.android.camera.module.J;
import f0.C2318u;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.function.Predicate;
import s0.C3290b;
import s3.InterfaceC3314j;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends M5.g {
    @Override // M5.g
    public final Range<Float> T4() {
        super.T4();
        WeakReference<J> weakReference = this.b;
        C0996g capabilities = weakReference.get().getCameraManager().getCapabilities();
        InterfaceC3314j cameraManager = weakReference.get().getCameraManager();
        if (!Z.a.f().O() && C0998h.b2(capabilities)) {
            return new Range<>(Float.valueOf(1.0f), Float.valueOf(Math.min(6.0f, C0998h.x(capabilities))));
        }
        if (com.android.camera.data.data.v.T()) {
            return L5.b.d;
        }
        int i10 = this.f5106c;
        if (com.android.camera.data.data.h.A0(i10)) {
            return Wb.g.f9890c;
        }
        if (com.android.camera.data.data.v.C(i10)) {
            C2318u c2318u = (C2318u) Z.a.i().v(C2318u.class);
            return new Range<>(Float.valueOf(c2318u.d), Float.valueOf(c2318u.f21975c));
        }
        if (com.android.camera.data.data.h.c1(i10)) {
            return L5.b.b;
        }
        if (C3290b.Z()) {
            return C3593b.C0436b.f29857a.e.F4() ? new Range<>(Float.valueOf(Wb.g.f9889a), Float.valueOf(2.0f)) : L5.b.b;
        }
        if (com.android.camera.data.data.j.z(i10)) {
            Range<Float> rangeCreate = Range.create(Float.valueOf(1.0f), Float.valueOf(Math.min(6.0f, C0998h.x(capabilities))));
            List<Float> listC = Wb.g.c();
            if (listC.size() <= 1) {
                return rangeCreate;
            }
            float fD = Wb.g.d();
            final float fE = Wb.g.e();
            return listC.stream().anyMatch(new Predicate() { // from class: N5.q
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((Float) obj).floatValue() == fE;
                }
            }) ? Range.create(Float.valueOf(1.0f), Float.valueOf(Ag.a.z(fE * 3.0f))) : listC.stream().anyMatch(new r(fD, 0)) ? Range.create(Float.valueOf(1.0f), Float.valueOf(Ag.a.z(fD * 3.0f))) : rangeCreate;
        }
        Range<Float> range = L5.b.d;
        if (capabilities != null) {
            range = new Range<>(Float.valueOf(1.0f), Float.valueOf(capabilities.y()));
        }
        C3593b.C0436b.f29857a.getClass();
        if (!C3593b.u()) {
            return range;
        }
        Range<Float> rangeP4 = M5.g.P4(cameraManager);
        return rangeP4 == null ? M5.g.S(i10, capabilities) : rangeP4;
    }

    @Override // M5.g
    public final Range<Float> h0() {
        Range<Float> rangeH0 = super.h0();
        C3593b.C0436b.f29857a.getClass();
        boolean zU = C3593b.u();
        WeakReference<J> weakReference = this.b;
        int i10 = this.f5106c;
        if (zU) {
            if (rangeH0 == null) {
                rangeH0 = M5.g.P4(weakReference.get().getCameraManager());
            }
            return rangeH0 == null ? M5.g.S(i10, weakReference.get().getCameraManager().getCapabilities()) : rangeH0;
        }
        if (com.android.camera.data.data.h.c1(i10) || com.android.camera.data.data.h.A0(i10)) {
            return L5.b.b;
        }
        return new Range<>(Float.valueOf(1.0f), Float.valueOf(Math.min(6.0f, C0998h.x(weakReference.get().getCameraManager().getCapabilities()))));
    }
}
