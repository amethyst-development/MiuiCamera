package E1;

import A.O;
import P5.C0998h;
import c1.AbstractC1412a;
import c1.e;
import com.android.camera.data.data.j;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.engine.CameraOperationMode;
import d6.C2217j;
import s3.InterfaceC3314j;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends AbstractC1412a {
    @Override // c1.AbstractC1412a
    public final int B(e eVar) {
        LogK.i(this.f11614a, "getOperatingMode: SESSION_OPERATION_MODE_ALGO_UP_HD");
        return 36868;
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d, c1.m
    public final void g(InterfaceC3314j interfaceC3314j) {
        super.g(interfaceC3314j);
        if (C0998h.p0(interfaceC3314j.getCapabilities())) {
            boolean zB = Z.a.i().B();
            Log.d(this.f11614a, O.b("updateSessionParams: is200M = ", zB), new Object[0]);
            interfaceC3314j.N().b.a(C2217j.f21152F, Boolean.valueOf(zB));
        }
    }

    @Override // c1.k
    public final int getModuleId() {
        return 175;
    }

    @Override // c1.AbstractC1412a
    @JacocoIgnore(ignore = false, key = "!supportAlgoUp", type = 0)
    public final int y(e eVar) {
        if (!eVar.a()) {
            return CameraOperationMode.SESSION_OPERATION_MODE_NORMAL_ULTRA_PIXEL_PHOTOGRAPHY;
        }
        if (j.X()) {
            return CameraOperationMode.SESSION_OPERATION_MODE_QCFA_FRONT;
        }
        return 32773;
    }
}
