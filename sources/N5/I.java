package N5;

import A.C0591m;
import A3.H2;
import A3.s2;
import P5.C0996g;
import P5.C0998h;
import a4.InterfaceC1160a;
import android.util.Range;
import b0.C1297f0;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.android.camera.module.VideoBase;
import com.android.camera.module.VideoModule;
import f0.C2291D;
import f0.C2318u;
import f0.q0;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import s0.C3290b;
import s3.C3305a;
import s3.InterfaceC3314j;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class I extends M5.g {
    public final boolean E8() {
        final int actualCameraId = this.b.get().getCameraManager().getActualCameraId();
        int[] iArrL = F3.f.T().f2680a.L();
        if (iArrL != null) {
            return Arrays.stream(iArrL).anyMatch(new IntPredicate() { // from class: N5.D
                @Override // java.util.function.IntPredicate
                public final boolean test(int i10) {
                    return actualCameraId == i10;
                }
            });
        }
        return false;
    }

    @Override // M5.g, a4.c
    public void M() {
        WeakReference<J> weakReference = this.b;
        if (weakReference.get().getCameraManager().i0()) {
            weakReference.get().getUserEventMgr().updatePreferenceInWorkThread(79);
        }
    }

    @Override // M5.g
    public final Range<Float> P5() {
        Range<Float> rangeP5 = super.P5();
        int i10 = this.f5106c;
        if (com.android.camera.data.data.j.c0(i10)) {
            return L5.b.f4757a;
        }
        if (!com.android.camera.data.data.v.C(i10)) {
            return rangeP5;
        }
        C2318u c2318u = (C2318u) Z.a.i().v(C2318u.class);
        return new Range<>(Float.valueOf(c2318u.d), Float.valueOf(c2318u.f21975c));
    }

    @Override // M5.g
    public Range<Float> T4() {
        super.T4();
        if (!com.android.camera.data.data.h.k1()) {
            Log.d("VideoZoomManager", "initBackZoomRange but in recording ", new Object[0]);
            return Z();
        }
        WeakReference<J> weakReference = this.b;
        C0996g capabilities = weakReference.get().getCameraManager().getCapabilities();
        InterfaceC3314j cameraManager = weakReference.get().getCameraManager();
        if (!Z.a.f().O() && C0998h.b2(capabilities)) {
            return new Range<>(Float.valueOf(1.0f), Float.valueOf(Math.min(6.0f, C0998h.x(capabilities))));
        }
        int i10 = this.f5106c;
        if (com.android.camera.data.data.v.F(i10)) {
            return L5.b.b;
        }
        if (com.android.camera.data.data.v.T()) {
            return L5.b.d;
        }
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
        Range<Float> rangeCreate = L5.b.d;
        if (capabilities != null) {
            rangeCreate = new Range<>(Float.valueOf(1.0f), Float.valueOf(Math.min(6.0f, capabilities.y())));
        }
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3593b.u()) {
            Range<Float> rangeP4 = M5.g.P4(cameraManager);
            if (rangeP4 == null) {
                rangeP4 = M5.g.S(i10, capabilities);
            }
            rangeCreate = rangeP4;
        }
        if (com.android.camera.data.data.j.z(i10)) {
            rangeCreate = Range.create(Float.valueOf(1.0f), Float.valueOf(Math.min(6.0f, C0998h.x(capabilities))));
            List<Float> listC = Wb.g.c();
            if (listC.size() > 1) {
                final float fD = Wb.g.d();
                final float fE = Wb.g.e();
                if (listC.stream().anyMatch(new Predicate() { // from class: N5.G
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return ((Float) obj).floatValue() == fE;
                    }
                })) {
                    rangeCreate = Range.create(Float.valueOf(1.0f), Float.valueOf(Ag.a.z(fE * 3.0f)));
                } else if (listC.stream().anyMatch(new Predicate() { // from class: N5.H
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return ((Float) obj).floatValue() == fD;
                    }
                })) {
                    rangeCreate = Range.create(Float.valueOf(1.0f), Float.valueOf(Ag.a.z(fD * 3.0f)));
                }
            }
        }
        if (C3290b.X() || C3290b.T()) {
            return c3593b.e.F4() ? new Range<>(Float.valueOf(Wb.g.f9889a), Float.valueOf(2.0f)) : L5.b.b;
        }
        if (!C3290b.Y()) {
            return rangeCreate;
        }
        List<Float> listB = Wb.g.b();
        return listB.size() > 1 ? new Range<>(Float.valueOf(Math.max(listB.get(0).floatValue(), ((Float) rangeCreate.getLower()).floatValue())), Float.valueOf(Math.min(((Float) H2.g(1, listB)).floatValue(), ((Float) rangeCreate.getUpper()).floatValue()))) : rangeCreate;
    }

    @Override // M5.g, L5.a
    public float W3(int i10) {
        int i11 = this.f5106c;
        com.android.camera.data.data.h.J(i11);
        WeakReference<J> weakReference = this.b;
        InterfaceC3314j cameraManager = weakReference.get().getCameraManager();
        int i12 = ((C3305a) weakReference.get().getAppStateMgr()).f28147c;
        if (!cameraManager.x0() && i10 == 16 && i11 == 162) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.S0();
        }
        return super.W3(i10);
    }

    @Override // M5.g, a4.c, L5.a
    public void X(int i10) {
        int i11 = 6;
        int i12 = 1;
        Log.d("VideoZoomManager", "onZoomingActionEnd(): " + s2.u(i10) + " @hash: " + hashCode(), new Object[0]);
        VideoBase videoBase = (VideoBase) this.b.get();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (D.a.b() && com.android.camera.data.data.j.B(this.f5106c)) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_common";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.b(new A4.a(i12));
            iVar.c(videoBase.mRecordRuntimeInfo.f15799f ? 1 : null, "attr_ai_audio_new_video_to_zoom");
            iVar.d();
        }
        if ((i10 == 4 || i10 == 6 || i10 == 15 || i10 == 16) && videoBase.getCameraManager().I0() != null && !videoBase.getCameraManager().I0().e0() && !videoBase.getCameraManager().I0().T0()) {
            Log.d("VideoZoomManager", "onZoomingActionEnd: restore continuous center focus by slider bar button.", new Object[0]);
            this.b.get().getUserEventMgr().updatePreferenceInWorkThread(25);
        }
        W3.a.impl().ifPresent(new A.F(28));
        InterfaceC1160a.impl().ifPresent(new C0591m(this, i11));
    }

    @Override // M5.g
    public Range<Float> Z() {
        Range<Float> rangeZ = super.Z();
        InterfaceC3314j cameraManager = this.b.get().getCameraManager();
        C0996g capabilities = cameraManager.getCapabilities();
        boolean zC0 = F3.f.c0(cameraManager.getActualCameraId());
        int i10 = this.f5106c;
        if (zC0) {
            if (C3290b.T() || C3290b.X()) {
                rangeZ = L5.b.b;
            } else if (C3290b.Y()) {
                rangeZ = L5.b.f4758c;
            } else {
                float fJ0 = C0998h.j0(com.android.camera.data.data.j.g(i10), capabilities);
                Range<Float> rangeCreate = fJ0 > 0.0f ? Range.create(Float.valueOf(1.0f), Float.valueOf(fJ0)) : null;
                if (rangeCreate != null) {
                    rangeZ = rangeCreate;
                }
            }
        }
        if (C3290b.Y()) {
            List<Float> listB = Wb.g.b();
            if (listB.size() > 1) {
                rangeZ = new Range<>(Float.valueOf(Math.max(listB.get(0).floatValue(), ((Float) rangeZ.getLower()).floatValue())), Float.valueOf(Math.min(((Float) H2.g(1, listB)).floatValue(), ((Float) rangeZ.getUpper()).floatValue())));
            }
        }
        if (com.android.camera.data.data.h.d(i10, false) || com.android.camera.data.data.h.c(i10, false)) {
            rangeZ = Range.create(Float.valueOf(Math.max(((Float) rangeZ.getLower()).floatValue(), 1.0f)), (Float) rangeZ.getUpper());
            ((q0) Z.a.i().v(q0.class)).e = rangeZ;
        }
        if (com.android.camera.data.data.v.C(i10)) {
            C2318u c2318u = (C2318u) Z.a.i().v(C2318u.class);
            rangeZ = Range.create(Float.valueOf(c2318u.d), Float.valueOf(c2318u.f21975c));
        }
        return com.android.camera.data.data.v.F(i10) ? L5.b.b : rangeZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008c  */
    @Override // M5.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Range<Float> h0() {
        Range<Float> rangeH0 = super.h0();
        C0996g capabilities = this.b.get().getCameraManager().getCapabilities();
        int i10 = this.f5106c;
        if (com.android.camera.data.data.j.z(i10)) {
            Range<Float> rangeCreate = Range.create(Float.valueOf(1.0f), Float.valueOf(Math.min(6.0f, C0998h.x(capabilities))));
            List<Float> listC = Wb.g.c();
            if (listC.size() > 1) {
                final float fD = Wb.g.d();
                float fE = Wb.g.e();
                rangeH0 = listC.stream().anyMatch(new E(fE, 0)) ? Range.create(Float.valueOf(1.0f), Float.valueOf(Ag.a.z(fE * 3.0f))) : listC.stream().anyMatch(new Predicate() { // from class: N5.F
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return ((Float) obj).floatValue() == fD;
                    }
                }) ? Range.create(Float.valueOf(1.0f), Float.valueOf(Ag.a.z(fD * 3.0f))) : rangeCreate;
            }
        }
        if (C3290b.Y()) {
            List<Float> listB = Wb.g.b();
            if (listB.size() > 1) {
                rangeH0 = new Range<>(Float.valueOf(Math.max(listB.get(0).floatValue(), ((Float) rangeH0.getLower()).floatValue())), Float.valueOf(Math.min(((Float) H2.g(1, listB)).floatValue(), ((Float) rangeH0.getUpper()).floatValue())));
            }
        }
        if (com.android.camera.data.data.h.d(i10, false) || com.android.camera.data.data.h.c(i10, false)) {
            ((q0) Z.a.i().v(q0.class)).e = rangeH0;
        }
        if (com.android.camera.data.data.v.C(i10)) {
            C2318u c2318u = (C2318u) Z.a.i().v(C2318u.class);
            rangeH0 = Range.create(Float.valueOf(c2318u.d), Float.valueOf(c2318u.f21975c));
        }
        return com.android.camera.data.data.v.F(i10) ? L5.b.b : rangeH0;
    }

    @Override // M5.g
    public boolean h7(float f10, float f11, int i10) {
        VideoBase videoBase = (VideoBase) this.b.get();
        if (i10 == 0 || i10 == 6 || i10 == 17 || i10 == 15 || i10 == 16 || i10 == 4) {
            if (videoBase.is3ALocked()) {
                Log.d("VideoZoomManager", "onInterceptZoomingEvent: unlockAEAF by toggle or slider bar button.", new Object[0]);
                videoBase.unlockAEAF();
            }
            if (i10 == 0 && videoBase.getCameraManager().I0() != null && !videoBase.getCameraManager().I0().e0() && !videoBase.getCameraManager().I0().T0()) {
                Log.d("VideoZoomManager", "onInterceptZoomingEvent: restore continuous center focus by toggle button.", new Object[0]);
                videoBase.getCameraManager().I0().v0(true);
            }
        }
        if (com.android.camera.data.data.v.T()) {
            return false;
        }
        C2291D c2291d = (C2291D) Z.a.i().v(C2291D.class);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.M1()) {
            C1297f0 c1297f0 = (C1297f0) Z.a.a().v(C1297f0.class);
            int i11 = this.f5106c;
            if (com.android.camera.data.data.h.u1(i11, c1297f0.getPreferComponentValue(i11)) && (((!com.android.camera.data.data.h.d(i11, false) && !com.android.camera.data.data.h.c(i11, false)) || f11 >= 1.0f) && !com.android.camera.data.data.j.f0(i11) && C3593b.u() && ((i11 == 162 || i11 == 169) && ((!com.android.camera.data.data.h.A0(i11) || c2291d.k(i11)) && !com.android.camera.data.data.v.P(i11) && !videoBase.getCameraManager().x0() && !com.android.camera.data.data.j.H() && !com.android.camera.data.data.v.Z())))) {
                return false;
            }
        }
        return super.h7(f10, f11, i10);
    }

    @Override // M5.g
    public float s(float f10, String str) {
        if (str != null) {
            f10 = Math.min(f10, Float.parseFloat(str));
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return f10;
    }

    @Override // M5.g, L5.a
    public void setZoomRatio(float f10) {
        super.setZoomRatio(f10);
        ((VideoModule) this.b.get()).getAiAudio().f15743n = B(this.f5111j);
    }

    @Override // M5.g, L5.a
    public void v2() {
        super.v2();
        ((VideoModule) this.b.get()).setAiAudioZoomLv();
    }

    @Override // M5.g
    public void y7(Range<Float> range) {
        super.y7(range);
        ((VideoModule) this.b.get()).getAiAudio().f15744o = ((Float) range.getUpper()).floatValue();
    }
}
