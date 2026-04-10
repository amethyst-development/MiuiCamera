package N5;

import A.C0617r1;
import A3.s2;
import P5.C0998h;
import V3.InterfaceC1094s0;
import b0.V;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.C2292E;
import f0.q0;
import g0.C2618a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class p extends M5.g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final BaseModule f5611m;

    public p(BaseModule baseModule) {
        super(baseModule);
        this.f5611m = baseModule;
    }

    @Override // M5.g, a4.c
    public final void M() {
        BaseModule baseModule = this.f5611m;
        if (baseModule.getCameraManager().i0()) {
            baseModule.getUserEventMgr().updatePreferenceInWorkThread(79);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    @Override // M5.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean T6() {
        boolean zZ3;
        if (com.android.camera.data.data.j.X()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.e4()) {
                BaseModule baseModule = this.f5611m;
                if (baseModule.getCameraManager().x0()) {
                    boolean z7 = C3593b.f29847h;
                    zZ3 = C3593b.C0436b.f29857a.e.z3();
                } else if (baseModule.getCameraManager().g0() && !baseModule.isInCountDown()) {
                    zZ3 = !((V) Z.a.a().v(V.class)).isSwitchOn(baseModule.getModuleIndex());
                }
            } else {
                float f10 = this.f5111j;
                if (C0998h.p2()) {
                    float[] fArrB = C0998h.B(F3.f.T().P());
                    zZ3 = f10 >= fArrB[0] && f10 <= fArrB[1];
                }
            }
        }
        if (zZ3) {
            return true;
        }
        Log.d("ImageZoomManager", "onZoomingActionStart(): zoom is currently disallowed", new Object[0]);
        return false;
    }

    @Override // M5.g, a4.c, L5.a
    public final void X(int i10) {
        Log.d("ImageZoomManager", "onZoomingActionEnd(): ".concat(s2.u(i10)), new Object[0]);
        BaseModule baseModule = this.f5611m;
        if ((i10 == 4 || i10 == 6 || i10 == 15 || i10 == 16) && baseModule.getCameraManager().I0() != null && !baseModule.getCameraManager().I0().e0() && !baseModule.getCameraManager().I0().T0()) {
            Log.d("ImageZoomManager", "onZoomingActionEnd: restore continuous center focus by slider bar button.", new Object[0]);
            baseModule.updatePreferenceInWorkThread(25);
        }
        W3.a.impl().ifPresent(new A.r(20));
        int moduleIndex = baseModule.getModuleIndex();
        if (moduleIndex == 167) {
            ((C2618a) Z.a.j().v(C2618a.class)).a(moduleIndex);
            InterfaceC1094s0.impl().ifPresent(new C0617r1(20));
        }
    }

    @Override // M5.g, a4.c, L5.a
    public boolean c0(float f10, int i10) {
        O5.k kVar;
        BaseModule baseModule = this.f5611m;
        if (C0998h.Q1(baseModule.getCameraManager().getCapabilities())) {
            R5.a aVar = baseModule.getCameraManager().r().s().f6593K0;
            if ((aVar.f8164a & 2) != 0 && aVar.a()) {
                if (baseModule instanceof Camera2Module) {
                    ((Camera2Module) baseModule).mHdrManager.f30234f = false;
                }
                baseModule.getMutexModePicker().d();
            }
        }
        if ((baseModule instanceof Camera2Module) && (kVar = ((Camera2Module) baseModule).mZoomMapController) != null) {
            kVar.e(f10);
        }
        int moduleIndex = baseModule.getModuleIndex();
        q0 q0Var = (q0) Z.a.i().v(q0.class);
        if (moduleIndex == 171 && q0Var.f21923o) {
            C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
            String componentValue = c2292e.getComponentValue(moduleIndex);
            c2292e.l(moduleIndex, baseModule.getCameraManager().G0());
            String componentValue2 = c2292e.getComponentValue(moduleIndex);
            if (!componentValue.equals(componentValue2)) {
                baseModule.getCameraManager().r().s().I1 = componentValue2;
                Bg.l.u(CameraSchedulers.sMainThreadScheduler, new Hc.b(1));
            }
        }
        return super.c0(f10, i10);
    }

    @Override // M5.g
    public boolean h7(float f10, float f11, int i10) {
        if (i10 == 0 || i10 == 6 || i10 == 17 || i10 == 15 || i10 == 16 || i10 == 4) {
            BaseModule baseModule = this.f5611m;
            if (baseModule.getCameraManager().u0()) {
                Log.d("ImageZoomManager", "onInterceptZoomingEvent: unlockAEAF by toggle or slider bar button.", new Object[0]);
                baseModule.getCameraManager().q0();
            }
            if (i10 == 0 && baseModule.getCameraManager().I0() != null && !baseModule.getCameraManager().I0().e0() && !baseModule.getCameraManager().I0().T0()) {
                Log.d("ImageZoomManager", "onInterceptZoomingEvent: restore continuous center focus by toggle button.", new Object[0]);
                baseModule.getCameraManager().I0().v0(true);
            }
        }
        return super.h7(f10, f11, i10);
    }

    @Override // M5.g, L5.a
    public void v2() {
        super.v2();
        this.f5611m.getCameraManager().v0();
    }
}
