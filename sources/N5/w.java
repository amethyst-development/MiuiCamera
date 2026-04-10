package N5;

import A.M2;
import P5.C0996g;
import P5.C0998h;
import P5.C1014p;
import P5.O;
import android.util.Range;
import android.util.SparseArray;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import f0.b0;
import f0.q0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import s3.InterfaceC3314j;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends p {
    @Override // M5.g
    public final boolean G6(float f10, float f11, J j10) {
        List<Float> listT = T();
        Log.d("PortraitZoomManager", "switchCameraLens(): LensSwitchZoomBounds = " + listT, new Object[0]);
        for (Float f12 : listT) {
            if ((f12.floatValue() > f10 && f12.floatValue() <= f11) || (f11 < f12.floatValue() && f10 >= f12.floatValue())) {
                M5.g.U7(j10, false);
                return true;
            }
        }
        return false;
    }

    @Override // M5.g
    public final Range<Float> P5() {
        Range<Float> rangeP5 = super.P5();
        if (O.d(true, false)) {
            float[] fArrM = ((b0) Z.a.i().v(b0.class)).m(true);
            rangeP5 = new Range<>(Float.valueOf(fArrM[0]), Float.valueOf(fArrM[fArrM.length - 1]));
        }
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.z3() || O.d(true, false) || com.android.camera.data.data.v.Y()) {
            return rangeP5;
        }
        float fM = com.android.camera.data.data.h.m(this.f5106c, 0);
        return new Range<>(Float.valueOf(fM), Float.valueOf(fM));
    }

    @Override // M5.g
    public final List<Float> T() {
        if (!com.android.camera.data.data.h.Q0(this.f5106c) || C0998h.z1()) {
            return super.T();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<Float> arrayListN = ((b0) Z.a.i().v(b0.class)).n();
        return !arrayListN.isEmpty() ? arrayListN : arrayList;
    }

    @Override // M5.g
    public final Range<Float> T4() {
        C0996g capabilities = this.b.get().getCameraManager().getCapabilities();
        b0 b0Var = (b0) Z.a.i().v(b0.class);
        if (C0998h.A1(capabilities) && b0Var.f21786a != null) {
            float[] fArrJ = b0Var.j();
            float[] fArrI = b0Var.i();
            if (!com.android.camera.data.data.h.Q0(171) || C0998h.A1(capabilities)) {
                return new Range<>(Float.valueOf(fArrJ[0]), Float.valueOf(fArrI[fArrI.length - 1]));
            }
            SparseArray<Float[]> sparseArrayX0 = C3593b.C0436b.f29857a.e.X0();
            Float[] fArr = sparseArrayX0 == null ? new Float[0] : sparseArrayX0.get(171);
            return new Range<>(fArr[0], fArr[fArr.length - 1]);
        }
        Range<Float> range = new Range<>(Float.valueOf(1.0f), Float.valueOf(C0998h.x(capabilities)));
        if (com.android.camera.data.data.v.Z()) {
            Range<Float> range2 = new Range<>(Float.valueOf(1.0f), Float.valueOf(2.0f));
            boolean z4 = C3593b.f29847h;
            return C3593b.C0436b.f29857a.e.F4() ? new Range<>(Float.valueOf(Wb.g.f9889a), Float.valueOf(2.0f)) : range2;
        }
        if (b0Var.f21786a == null || !com.android.camera.data.data.h.R0(this.f5106c)) {
            return range;
        }
        float[] fArrJ2 = b0Var.j();
        float[] fArrI2 = b0Var.i();
        Log.d("PortraitZoomManager", "PortraitPanel starts = " + Arrays.toString(fArrJ2) + " ends = " + Arrays.toString(fArrI2), new Object[0]);
        return new Range<>(Float.valueOf(fArrJ2[0]), Float.valueOf(fArrI2[fArrI2.length - 1]));
    }

    @Override // M5.g, a4.c
    public final float Ue(float f10) {
        float fUe = super.Ue(f10);
        q0 q0Var = (q0) Z.a.i().v(q0.class);
        WeakReference<J> weakReference = this.b;
        if (!com.android.camera.data.data.h.Q0(weakReference.get().getModuleIndex()) || q0Var.f21923o) {
            return fUe;
        }
        b0 b0Var = (b0) Z.a.i().v(b0.class);
        return b0Var.f21786a != null ? !com.android.camera.data.data.h.R0(this.f5106c) ? b0Var.o(fUe) : fUe : ((com.android.camera.data.data.v.d0() || C3593b.C0436b.f29857a.e.G4()) && !com.android.camera.data.data.v.D()) ? C3593b.C0436b.f29857a.e.G4() ? fUe > 1.0f ? com.android.camera.data.data.h.l(weakReference.get().getModuleIndex()).f21913c : fUe : b0Var.p(fUe, weakReference.get().getCameraManager().x0()) : fUe;
    }

    @Override // M5.g, L5.a
    public final float W3(int i10) {
        InterfaceC3314j cameraManager = this.b.get().getCameraManager();
        float fW3 = super.W3(i10);
        boolean zD = O.d(cameraManager.x0(), com.android.camera.data.data.h.o0());
        int i11 = this.f5106c;
        if (zD || C0998h.z1()) {
            fW3 = com.android.camera.data.data.h.J(i11);
        }
        float[] fArrP = com.android.camera.data.data.h.P(i11, false);
        if (fArrP == null || fArrP.length <= 0) {
            return fW3;
        }
        float f10 = fArrP[0];
        return fW3 < f10 ? f10 : fW3;
    }

    @Override // N5.p, M5.g
    public final boolean h7(float f10, float f11, int i10) {
        WeakReference<J> weakReference = this.b;
        if (weakReference.get().isCameraSwitchingDuringZoomingAllowed()) {
            if (!O.d(Z.a.f().K(), com.android.camera.data.data.h.o0()) && !((q0) Z.a.i().v(q0.class)).f21922n && !com.android.camera.data.data.h.Q0(weakReference.get().getModuleIndex()) && !com.android.camera.data.data.m.k()) {
                return super.h7(f10, f11, i10);
            }
            M5.g.U7(weakReference.get(), false);
            return true;
        }
        if (!com.android.camera.data.data.h.Q0(weakReference.get().getModuleIndex()) || C0998h.z1()) {
            return false;
        }
        if (com.android.camera.data.data.h.R0(this.f5106c)) {
            return G6(f10, f11, weakReference.get());
        }
        M5.g.U7(weakReference.get(), false);
        return true;
    }

    @Override // N5.p, M5.g, L5.a
    public final void v2() {
        float f10 = this.f5111j;
        float fUe = Ue(f10);
        WeakReference<J> weakReference = this.b;
        P5.G gN = weakReference.get().getCameraManager().N();
        gN.getClass();
        Log.v("CameraConfigManager", "setZoomRatio(): " + fUe);
        boolean zF = gN.f6521a.f(fUe);
        if (zF) {
            gN.c().ifPresent(new C1014p(gN, 2));
        }
        if (zF) {
            weakReference.get().getCameraManager().B();
        }
        M2.g("PortraitZoomManager", String.format(Locale.ENGLISH, "applyZoomRatio(): apply zoom ratio to device = %f", Float.valueOf(fUe)));
        gN.Z(f10);
        gN.a0(f10);
    }
}
