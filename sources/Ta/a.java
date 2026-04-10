package Ta;

import P5.C0996g;
import android.hardware.camera2.CameraCharacteristics;
import c1.AbstractC1412a;
import d6.C2215h;
import d6.J;
import d6.K;
import s3.InterfaceC3314j;
import w7.C3594c;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends AbstractC1412a {
    @Override // c1.AbstractC1412a
    public final boolean C(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7329l4 == null) {
            J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21089p3;
            if (C3594c.f29864j && c0996g.B0(j10.b())) {
                Integer num = (Integer) K.g(c0996g.d, j10, 47806);
                c0996g.f7329l4 = Boolean.valueOf((num == null || (num.intValue() & 4) == 0) ? false : true);
            } else {
                c0996g.f7329l4 = Boolean.FALSE;
            }
        }
        return c0996g.f7329l4.booleanValue();
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d, c1.m
    public final void g(InterfaceC3314j interfaceC3314j) {
        super.g(interfaceC3314j);
        t(interfaceC3314j);
    }

    @Override // c1.k
    public final int getModuleId() {
        return 186;
    }

    @Override // c1.AbstractC1415d
    public final String m() {
        return "DocModuleDevice";
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d
    public final void r(InterfaceC3314j interfaceC3314j) {
        super.r(interfaceC3314j);
        I(interfaceC3314j);
    }
}
