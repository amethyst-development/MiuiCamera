package N5;

import P5.C0996g;
import P5.C0998h;
import android.util.Range;
import defpackage.C0491;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends I {
    public final Range<Float> K8() {
        float fV4;
        C0996g capabilities = this.b.get().getCameraManager().getCapabilities();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        boolean zU = C3593b.u();
        int i10 = this.f5106c;
        if (!zU) {
            if (com.android.camera.data.data.h.c1(i10) || com.android.camera.data.data.h.A0(i10)) {
                return L5.b.b;
            }
            return new Range<>(Float.valueOf(1.0f), Float.valueOf(Math.min(6.0f, C0998h.x(capabilities))));
        }
        C0491 c0491 = c3593b.e;
        if (c0491.v2()) {
            fV4 = Ag.a.z(Float.parseFloat(c3593b.m()) * com.android.camera.data.data.h.P(169, false)[r1.length - 1]);
        } else {
            c3593b.V0();
            fV4 = c3593b.e.N4() ? M5.g.v4(i10, capabilities) : Math.min(6.0f, C0998h.x(capabilities));
        }
        return com.android.camera.data.data.h.A0(i10) ? L5.b.b : new Range<>(Float.valueOf(c0491.F4() ? Wb.g.f9889a : 1.0f), Float.valueOf(fV4));
    }

    @Override // N5.I, M5.g
    public final Range<Float> T4() {
        Range<Float> rangeK8 = K8();
        return rangeK8 != null ? rangeK8 : super.T4();
    }

    @Override // N5.I, M5.g
    public final Range<Float> h0() {
        Range<Float> rangeK8 = K8();
        return rangeK8 != null ? rangeK8 : super.h0();
    }
}
