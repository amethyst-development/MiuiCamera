package A1;

import P5.C0998h;
import c1.AbstractC1412a;
import c1.e;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.LogK;
import com.xiaomi.engine.CameraOperationMode;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends AbstractC1412a {
    @Override // c1.AbstractC1412a
    @JacocoIgnore(ignore = false, key = "supportAlgoUp", type = 0)
    public final int B(e eVar) {
        if (!Z.a.f().Q() && !Z.a.f().R() && !C0998h.a1(eVar.d)) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.y0()) {
                return w(eVar);
            }
        }
        LogK.i(this.f11614a, "getOperatingMode: SESSION_OPERATION_MODE_SUPER_NIGHT");
        return CameraOperationMode.SESSION_OPERATION_MODE_SUPER_NIGHT;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 173;
    }

    @Override // c1.AbstractC1415d
    public final String m() {
        return "NightModuleDevice";
    }

    @Override // c1.AbstractC1412a
    @JacocoIgnore(ignore = false, key = "!supportAlgoUp", type = 0)
    public final int y(e eVar) {
        if (!eVar.a()) {
            return CameraOperationMode.SESSION_OPERATION_MODE_SUPER_NIGHT;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.g6() || c3593b.y0()) {
            return CameraOperationMode.SESSION_OPERATION_MODE_SUPER_NIGHT;
        }
        return 32773;
    }
}
