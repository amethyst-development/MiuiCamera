package J1;

import P5.C0998h;
import b0.H;
import c1.AbstractC1412a;
import c1.AbstractC1415d;
import c1.e;
import c1.o;
import com.android.camera.data.data.j;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.engine.CameraOperationMode;
import d6.C2217j;
import s3.InterfaceC3314j;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends AbstractC1412a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3860c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i10) {
        super(0);
        this.f3860c = i10;
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d, c1.m
    public final int b(o oVar) {
        switch (this.f3860c) {
            case 0:
                if (!((e) oVar).f11615f) {
                    if (oVar.a()) {
                        return 32773;
                    }
                    if (j.X()) {
                        return 33013;
                    }
                    return CameraOperationMode.SESSION_OPERATION_MODE_MANUAL;
                }
                boolean zX = j.X();
                String str = this.f11614a;
                if (!zX) {
                    if (j.b0(oVar.f11626a, oVar.d)) {
                        LogK.i(str, "getOperatingMode: SESSION_OPERATION_MODE_ALGO_UP_MANUAL_ULTRA_RAW");
                        return 36875;
                    }
                    if (C0998h.D2(oVar.d) && j.Q(oVar.f11626a)) {
                        LogK.i(str, "getOperatingMode: MANUAL_JPEG_RAW");
                        return 36877;
                    }
                    LogK.i(str, "getOperatingMode: SESSION_OPERATION_MODE_ALGO_UP_MANUAL");
                    return 36872;
                }
                if (!C0998h.C3(oVar.d)) {
                    if (j.b0(oVar.f11626a, oVar.d)) {
                        LogK.i(str, "getOperatingMode: SESSION_OPERATION_MODE_ALGO_UP_MANUAL_ULTRA_PIXEL_RAW");
                        return 36876;
                    }
                }
                if (!C0998h.h1(oVar.d) && C0998h.D2(oVar.d) && j.Q(oVar.f11626a)) {
                    LogK.i(str, "getOperatingMode: MANUAL_ULTRA_PIXEL_JPEG_RAW");
                    return 36878;
                }
                LogK.i(str, "getOperatingMode: SESSION_OPERATION_MODE_ALGO_UP_MANUAL_ULTRA_PIXEL");
                return 36871;
            default:
                if (j.U(((H) Z.a.a().v(H.class)).i(191))) {
                    return CameraOperationMode.SESSION_OPERATION_MODE_SUPER_NIGHT;
                }
                return 37632;
        }
    }

    @Override // c1.AbstractC1412a, c1.AbstractC1415d, c1.m
    public void g(InterfaceC3314j interfaceC3314j) {
        switch (this.f3860c) {
            case 0:
                super.g(interfaceC3314j);
                AbstractC1415d.u(interfaceC3314j);
                n(interfaceC3314j);
                if (Z.a.i().f21934D) {
                    interfaceC3314j.N().u();
                }
                if (C0998h.p0(interfaceC3314j.getCapabilities())) {
                    boolean zY = j.y();
                    Z.a.i().F(zY);
                    Log.d(this.f11614a, "updateSessionParams: is200M = " + zY, new Object[0]);
                    interfaceC3314j.N().b.a(C2217j.f21152F, Boolean.valueOf(zY));
                }
                break;
            default:
                super.g(interfaceC3314j);
                break;
        }
    }

    @Override // c1.k
    public final int getModuleId() {
        switch (this.f3860c) {
            case 0:
                return 167;
            default:
                return 191;
        }
    }

    @Override // c1.AbstractC1415d
    public String m() {
        switch (this.f3860c) {
            case 0:
                return "ProModuleDevice";
            default:
                return super.m();
        }
    }
}
