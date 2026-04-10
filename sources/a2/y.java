package a2;

import A.C0561g;
import A.C0644w3;
import A3.C0665b0;
import A3.C0737w0;
import P5.C0996g;
import P5.C0998h;
import P5.O;
import S3.g;
import V3.R0;
import V3.l1;
import b0.C1297f0;
import b0.Y;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.zoom.ZoomRatioToggleView;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.milive.data.LiveMasterProcessing;
import f0.C2291D;
import f0.C2318u;
import f0.b0;
import f0.q0;
import r9.C3231b;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class y {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10698a = -1;
        public boolean b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f10699c = true;
        public boolean d = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ZoomRatioToggleView.d a(int i10, boolean z4, boolean z7) {
        int i11;
        a aVar = new a();
        g(i10, aVar, z4, z7);
        int i12 = aVar.f10698a;
        boolean z10 = aVar.b;
        boolean z11 = aVar.f10699c;
        if (!aVar.d) {
            i11 = 0;
        } else if (com.android.camera.data.data.m.m()) {
            i11 = 2;
        } else {
            C3593b.C0436b.f29857a.getClass();
            if (!C3593b.t()) {
                i11 = 1;
            }
        }
        return new ZoomRatioToggleView.d(i12, i11, z10, z11);
    }

    @JacocoIgnore(ignore = false, key = "isMotionSupportZoomPanel", type = 0)
    public static boolean b() {
        return (com.android.camera.data.data.m.m() || F3.f.T().f2680a.I() || !C3593b.C0436b.f29857a.e.g2()) ? false : true;
    }

    public static boolean c() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3593b.t()) {
            return !c3593b.e.R3();
        }
        c3593b.z();
        return false;
    }

    public static void d(int i10, a aVar, C0996g c0996g, boolean z4) {
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.z();
        if ((com.android.camera.data.data.h.A0(i10) || com.android.camera.data.data.h.c1(i10)) && !c3593b.e.R6()) {
            aVar.f10698a = -1;
        } else {
            aVar.f10698a = 1;
        }
        aVar.b = (z4 || !C0998h.b2(c0996g)) ? c() : true;
        if (!(C3593b.f29850k == 2) && !z4) {
            C0998h.b2(c0996g);
        }
        aVar.d = ((!z4 && (c0996g == null || C0998h.b2(c0996g))) || com.android.camera.data.data.h.A0(i10) || com.android.camera.data.data.j.X()) ? false : true;
    }

    public static void e(a aVar) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.e4() && !c3593b.e.d4()) {
            aVar.f10698a = -1;
            aVar.b = true;
            aVar.d = false;
        } else if (!O.g() || (!O.h() && !O.f() && !O.e())) {
            aVar.f10698a = 1;
            aVar.b = c();
            aVar.d = false;
        } else {
            aVar.f10698a = 1;
            aVar.b = Z.a.i().B() && !C0998h.p2();
            Z.a.i().B();
            aVar.d = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0008  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(int i10, a aVar) {
        boolean z4;
        boolean z7;
        if (com.android.camera.data.data.j.V()) {
            if (R0.impl().isPresent()) {
                z4 = !((Boolean) R0.impl().map(new C0665b0(9)).orElse(Boolean.FALSE)).booleanValue();
            } else {
                z4 = (((Boolean) a4.d.impl().map(new C0561g(11)).orElse(Boolean.FALSE)).booleanValue() || ((LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class)).isInWorkSpaceRecording()) ? false : true;
            }
            boolean z10 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.S0();
            if (i10 == 183 || i10 == 190) {
                z7 = !z4;
            } else {
                c3593b.S0();
                z7 = Z3.a.h();
            }
        }
        if (!z7) {
            Log.d("ViewSpecHelper", K2.j.g(i10, "setupByRecordingState(): mode: ", " checkConditionInRecord failed."), new Object[0]);
            return;
        }
        boolean zT0 = com.android.camera.data.data.h.T0(i10);
        boolean zO = Xe.u.O(com.android.camera.module.video.y.f15822a, ((Y) Z.a.a().v(Y.class)).getComponentValue(i10));
        boolean zT = Z.a.f().T();
        boolean zK = Z.a.f().K();
        boolean zU1 = com.android.camera.data.data.h.u1(i10, ((C1297f0) Z.a.a().v(C1297f0.class)).getPreferComponentValue(i10));
        boolean z11 = com.android.camera.data.data.v.P(i10) && ((C2291D) Z.a.i().v(C2291D.class)).k(i10);
        Log.d("ViewSpecHelper", "setupByRecordingState(): supportRecordingZoom = " + zT0 + "isHFR = " + zO + "isVideoCast = " + zT + "isFrontCamera = " + zK + "isSupportVideoSat = " + zU1 + "isEisSupportMultiCamera = " + z11, new Object[0]);
        if (zT0) {
            aVar.f10698a = 1;
        }
        if (zT) {
            aVar.f10698a = zK ? -1 : 1;
        }
        if (i10 == 172 && zO) {
            aVar.f10698a = -1;
        }
        if (aVar.f10698a == 1) {
            aVar.b = !zU1 || (i10 == 162 && (com.android.camera.data.data.j.H() || z11)) || i10 == 180;
        }
        aVar.d = true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v21, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r0v22, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r0v29, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void g(int i10, a aVar, boolean z4, boolean z7) {
        boolean z10;
        if (Z.a.f().K()) {
            Log.d("ViewSpecHelper", "setupByFrontCamera()", new Object[0]);
            if (i10 == 224) {
                aVar.f10698a = -1;
                return;
            }
            if (com.android.camera.data.data.j.c0(i10)) {
                aVar.f10698a = -1;
                return;
            }
            if (i10 == 171 && O.d(true, false)) {
                aVar.f10698a = 1;
                aVar.b = ((b0) Z.a.i().v(b0.class)).m(true).length < 2;
                aVar.d = false;
                return;
            }
            int length = com.android.camera.data.data.h.O(i10).length;
            Log.d("ViewSpecHelper", C0644w3.i("setupByFrontCamera(): size = ", length), new Object[0]);
            if (length <= 1) {
                aVar.f10698a = -1;
                return;
            }
            aVar.f10698a = 1;
            boolean z11 = length < 3;
            if (com.android.camera.data.data.v.C(i10)) {
                z11 = ((C2318u) Z.a.i().v(C2318u.class)).f21975c < 2.0f;
            }
            aVar.b = z11;
            if (F3.f.T().f2680a.f2662a == F3.f.T().J()) {
                z = true;
            } else {
                C3593b.C0436b.f29857a.e.getClass();
            }
            aVar.d = z;
        }
        if (z4) {
            Log.d("ViewSpecHelper", "setupTargetBySetting()", new Object[0]);
            if (com.android.camera.data.data.j.V()) {
                boolean z12 = com.android.camera.data.data.j.V() && com.android.camera.data.data.h.T0(i10) && z7;
                C0996g c0996gP = F3.f.T().P();
                boolean zU1 = com.android.camera.data.data.h.u1(i10, ((C1297f0) Z.a.a().v(C1297f0.class)).getPreferComponentValue(i10));
                if (com.android.camera.data.data.j.c0(i10) && !zU1) {
                    aVar.f10698a = z12 ? 1 : -1;
                    aVar.d = z12;
                    return;
                }
                if (i10 == 162) {
                    if ((c0996gP == null ? false : com.android.camera.data.data.j.f0(i10)) && O.b() == 0) {
                        aVar.f10698a = z12 ? 1 : -1;
                        aVar.d = z12;
                        return;
                    }
                }
                if (com.android.camera.data.data.v.T()) {
                    aVar.f10698a = z12 ? 1 : -1;
                    aVar.d = true;
                    return;
                }
            }
        } else {
            Log.d("ViewSpecHelper", "setupBySettings()", new Object[0]);
            boolean z13 = com.android.camera.data.data.j.V() && com.android.camera.data.data.h.T0(i10) && (Z3.a.f() || Z3.a.i());
            if (com.android.camera.data.data.h.A0(i10)) {
                aVar.f10698a = -1;
                return;
            }
            if (com.android.camera.data.data.v.F(i10)) {
                aVar.f10698a = 1;
                aVar.b = true;
                aVar.d = true;
                return;
            }
            if (com.android.camera.data.data.v.C(i10) && !C3290b.Z()) {
                aVar.b = ((C2318u) Z.a.i().v(C2318u.class)).f21975c < 2.0f || C3290b.Z();
                aVar.f10698a = 1;
                return;
            }
            if (i10 == 162) {
                C3593b.C0436b.f29857a.C();
            }
            C0996g c0996gP2 = F3.f.T().P();
            boolean zU12 = com.android.camera.data.data.h.u1(i10, ((C1297f0) Z.a.a().v(C1297f0.class)).getPreferComponentValue(i10));
            if (com.android.camera.data.data.j.c0(i10) && !zU12) {
                aVar.f10698a = z13 ? 1 : -1;
                aVar.d = z13;
                return;
            }
            if (i10 == 162) {
                if ((c0996gP2 == null ? false : com.android.camera.data.data.j.f0(i10)) && O.b() == 0) {
                    aVar.f10698a = z13 ? 1 : -1;
                    aVar.d = z13;
                    return;
                }
            }
            C2291D c2291d = (C2291D) Z.a.i().v(C2291D.class);
            if (com.android.camera.data.data.v.P(i10) && c2291d.k(i10) && Z3.a.h() && !C3290b.Z()) {
                aVar.f10698a = 1;
                aVar.d = true;
                return;
            } else {
                if (com.android.camera.data.data.v.P(i10) && !c2291d.k(i10)) {
                    aVar.f10698a = -1;
                    return;
                }
                C3593b.C0436b.f29857a.e.getClass();
                if (com.android.camera.data.data.v.T()) {
                    aVar.f10698a = z13 ? 1 : -1;
                    aVar.d = true;
                    return;
                }
            }
        }
        if (C3290b.Z()) {
            Log.d("ViewSpecHelper", "setupBySimpleMode()", new Object[0]);
            aVar.f10698a = (com.android.camera.data.data.v.Z() && ((i10 == 162 && Z3.a.h()) ? false : true)) ? 1 : -1;
            return;
        }
        Log.d("ViewSpecHelper", "setupByModule():  modeIndex = " + i10 + " isTarget = " + z4 + " isRecording = " + z7, new Object[0]);
        boolean zO = Z.a.f().O();
        C0996g c0996gP3 = F3.f.T().P();
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        c3593b.a1();
        switch (i10) {
            case 161:
            case 183:
            case 190:
                aVar.d = (com.android.camera.data.data.m.m() || F3.f.T().f2680a.I()) ? false : true;
                if (C3593b.t()) {
                    if (c3593b.e.R3()) {
                        aVar.f10698a = 1;
                    } else {
                        aVar.f10698a = -1;
                    }
                } else if (com.android.camera.data.data.h.c1(i10)) {
                    aVar.f10698a = -1;
                } else {
                    aVar.f10698a = 1;
                }
                z = aVar.f10698a == -1;
                aVar.b = z;
                aVar.f10699c = z;
                if (z4 && z7) {
                    h(i10, aVar);
                } else {
                    f(i10, aVar);
                }
                break;
            case 162:
                if (com.android.camera.data.data.j.z(i10)) {
                    aVar.f10698a = -1;
                    if (Wb.g.c().size() > 1) {
                        aVar.f10698a = 1;
                    }
                } else if (!(com.android.camera.data.data.h.A0(i10) || com.android.camera.data.data.h.c1(i10)) || c3593b.e.R6() || (C3593b.t() && c3593b.e.R3())) {
                    aVar.f10698a = 1;
                } else {
                    aVar.f10698a = -1;
                }
                boolean zU13 = com.android.camera.data.data.h.u1(i10, ((C1297f0) Z.a.a().v(C1297f0.class)).getPreferComponentValue(i10));
                if (aVar.f10698a == -1 || (!zO && C0998h.b2(c0996gP3))) {
                    z10 = true;
                } else if ((!(c0996gP3 == null ? false : com.android.camera.data.data.j.f0(i10)) || O.b() != 1) && (!com.android.camera.data.data.j.d0(i10, c0996gP3) || zU13)) {
                    z10 = false;
                }
                aVar.b = z10;
                if (aVar.f10698a != -1 && (zO || !C0998h.b2(c0996gP3))) {
                    if (!(c0996gP3 == null ? false : com.android.camera.data.data.j.f0(i10)) || O.b() != 1) {
                        com.android.camera.data.data.j.d0(i10, c0996gP3);
                    }
                }
                if (C3593b.t()) {
                    aVar.b = !c3593b.e.R3();
                }
                aVar.d = zU13 || (!com.android.camera.data.data.m.m() && !F3.f.T().f2680a.I()) == true;
                aVar.f10699c = aVar.b;
                boolean zT = Z.a.f().T();
                boolean zBooleanValue = ((Boolean) g.a.f8386a.d(l1.class).map(new C0737w0(12)).orElse(Boolean.FALSE)).booleanValue();
                if (zT) {
                    aVar.f10698a = zBooleanValue ? -1 : 1;
                }
                if (z4 && z7) {
                    h(i10, aVar);
                } else {
                    f(i10, aVar);
                }
                break;
            case 163:
            case 186:
                d(i10, aVar, c0996gP3, zO);
                break;
            case 164:
                aVar.f10698a = 1;
                aVar.b = false;
                aVar.d = true;
                break;
            case 166:
            case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                aVar.f10698a = -1;
                aVar.b = true;
                aVar.d = false;
                break;
            case 167:
                aVar.f10698a = 1;
                aVar.b = C3231b.b().size() == 1 || c();
                aVar.d = true;
                if (com.android.camera.data.data.j.X()) {
                    c3593b.z();
                    if (aVar.b) {
                        e(aVar);
                    }
                }
                break;
            case 169:
                aVar.d = b();
                if (!C3593b.t() || c3593b.e.R3()) {
                    aVar.f10698a = 1;
                } else {
                    aVar.f10698a = -1;
                }
                z = aVar.f10698a == -1;
                aVar.b = z;
                aVar.f10699c = z;
                if (z4 && z7) {
                    h(i10, aVar);
                } else {
                    f(i10, aVar);
                }
                break;
            case 171:
                if (((q0) Z.a.i().v(q0.class)).f21923o) {
                    aVar.f10698a = 1;
                    aVar.b = false;
                    aVar.d = true;
                } else if (!com.android.camera.data.data.h.Q0(171)) {
                    if (!C0998h.v2(c0996gP3) || C0998h.p3(c0996gP3) || com.android.camera.data.data.v.D()) {
                        aVar.f10698a = -1;
                        aVar.b = true;
                    } else {
                        aVar.f10698a = 1;
                        aVar.b = true;
                    }
                    aVar.d = false;
                } else if (com.android.camera.data.data.v.D() && com.android.camera.data.data.m.a() != 4) {
                    aVar.f10698a = -1;
                    aVar.b = true;
                    aVar.d = false;
                } else {
                    aVar.f10698a = 1;
                    aVar.b = com.android.camera.data.data.h.M(171).length <= 1;
                    aVar.d = c3593b.d1(171);
                }
                break;
            case 172:
                aVar.d = b();
                if (com.android.camera.data.data.j.R(i10) || aVar.d) {
                    aVar.f10698a = 1;
                } else {
                    aVar.f10698a = -1;
                }
                z = com.android.camera.data.data.h.P(i10, false).length < 2 || aVar.f10698a == -1;
                aVar.b = z;
                aVar.f10699c = z;
                if (z4 && z7) {
                    h(i10, aVar);
                } else {
                    f(i10, aVar);
                }
                break;
            case 173:
                aVar.f10698a = 1;
                aVar.d = (com.android.camera.data.data.m.m() || F3.f.T().f2680a.I()) ? false : true;
                if (c3593b.e.c5() || (C3593b.t() && c3593b.e.R3())) {
                    aVar.b = false;
                } else {
                    aVar.b = true;
                }
                break;
            case 175:
                e(aVar);
                break;
            case 180:
                aVar.f10698a = com.android.camera.data.data.v.A() ? -1 : 1;
                aVar.b = C3231b.b().size() == 1 || c();
                aVar.d = true;
                if (z4 && z7) {
                    h(i10, aVar);
                } else {
                    f(i10, aVar);
                }
                break;
            case 188:
                aVar.f10698a = 1;
                aVar.b = true;
                aVar.d = true;
                break;
            case 214:
                f(i10, aVar);
                break;
            case 225:
                if (!C0998h.L2(F3.f.T().O(F3.f.T().g()))) {
                    aVar.f10698a = 1;
                    aVar.b = true;
                    aVar.d = true;
                } else {
                    aVar.f10698a = -1;
                }
                break;
            case 228:
                d(i10, aVar, c0996gP3, zO);
                Float[] fArr = c3593b.e.X0().get(i10);
                if (fArr == null || fArr.length <= 1) {
                    aVar.f10698a = -1;
                }
                break;
        }
    }

    public static void h(int i10, a aVar) {
        if (com.android.camera.data.data.j.V()) {
            boolean zT0 = com.android.camera.data.data.h.T0(i10);
            boolean zO = Xe.u.O(com.android.camera.module.video.y.f15822a, ((Y) Z.a.a().v(Y.class)).getComponentValue(i10));
            boolean zT = Z.a.f().T();
            boolean zK = Z.a.f().K();
            boolean z4 = com.android.camera.data.data.v.P(i10) && ((C2291D) Z.a.i().v(C2291D.class)).k(i10);
            boolean zU1 = com.android.camera.data.data.h.u1(i10, ((C1297f0) Z.a.a().v(C1297f0.class)).getPreferComponentValue(i10));
            if (zT0) {
                aVar.f10698a = 1;
            }
            if (zT) {
                aVar.f10698a = zK ? -1 : 1;
            }
            if (i10 == 172 && zO) {
                aVar.f10698a = -1;
            }
            if (aVar.f10698a == 1) {
                aVar.b = !zU1 || (i10 == 162 && (com.android.camera.data.data.j.H() || z4)) || i10 == 180;
            }
            aVar.d = true;
        }
    }
}
