package M5;

import A.C;
import A.C0534a2;
import A.C0579j2;
import A.C0587l0;
import A.C0611q;
import A.C0622s1;
import A.C0655z;
import A.F;
import A.G;
import A.K0;
import A.M2;
import A.P1;
import A.S;
import A.T3;
import A.W;
import A.W2;
import A.X;
import A3.C0665b0;
import A3.C0673d0;
import A3.C0684g;
import A3.C0707m;
import A3.C0727t;
import A3.C0745z;
import A3.H2;
import Bg.l;
import N5.E;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.O;
import S3.g;
import V3.B;
import V3.InterfaceC1065d0;
import V3.InterfaceC1098u0;
import V3.U;
import V3.c1;
import V3.e1;
import V3.x1;
import a4.InterfaceC1160a;
import android.util.Range;
import android.util.Size;
import android.view.KeyEvent;
import androidx.core.math.MathUtils;
import b0.C1293d0;
import b0.C1297f0;
import b0.C1336z0;
import b0.Z;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.m;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.android.camera.module.L;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.C2291D;
import f0.T;
import f0.Y;
import f0.e0;
import f0.f0;
import f0.k0;
import f0.q0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;
import r9.C3231b;
import s0.C3290b;
import s0.C3294f;
import s3.C3305a;
import s3.InterfaceC3314j;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class g implements a4.c, L5.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f5104l = Wb.f.a("camera.debug.zoom.default");
    public final WeakReference<J> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5106c;
    public int d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f5107f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Range<Float> f5109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Range<Float> f5110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f5111j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f5112k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f5105a = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5108g = 2;

    public g(J j10) {
        Range<Float> range = L5.b.f4757a;
        this.f5109h = range;
        this.f5110i = range;
        this.f5111j = 1.0f;
        this.b = new WeakReference<>(j10);
        this.f5106c = j10.getModuleIndex();
    }

    public static float H4(C0996g c0996g) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.m();
        if (F3.f.T().f2680a.I()) {
            c3593b.V0();
        }
        return Math.min(6.0f, C0998h.x(c0996g));
    }

    public static float L4(int i10, C0996g c0996g) {
        float fJ0 = C0998h.j0(i10, c0996g);
        return fJ0 <= 0.0f ? Math.min(6.0f, C0998h.x(c0996g)) : fJ0;
    }

    public static Range P4(InterfaceC3314j interfaceC3314j) {
        int actualCameraId = interfaceC3314j.getActualCameraId();
        q0 q0Var = (q0) Z.a.i().v(q0.class);
        HashMap<Integer, Range<Float>> map = q0Var.d;
        Range<Float> range = (map == null || map.size() == 0) ? null : q0Var.d.get(Integer.valueOf(actualCameraId));
        if (range != null) {
            return range;
        }
        if (actualCameraId == F3.f.T().d()) {
            return Range.create(Float.valueOf(Wb.g.f9889a), Float.valueOf(C3593b.C0436b.f29857a.e.g0()));
        }
        return null;
    }

    public static Range Q5(int i10) {
        Range range;
        C0996g c0996gO = F3.f.T().O(i10);
        if (F3.f.f0(i10)) {
            return Range.create(Float.valueOf(Wb.g.f9889a), Float.valueOf(2.0f));
        }
        if (F3.f.Z(i10)) {
            if (m.m()) {
                C3593b.C0436b.f29857a.U0();
                float fD = Wb.g.d();
                range = new Range(Float.valueOf(fD), Float.valueOf(Math.min(C0998h.x(F3.f.T().U()), C0998h.x(c0996gO) * fD)));
            } else {
                float fD2 = Wb.g.d();
                range = new Range(Float.valueOf(fD2), Float.valueOf(C0998h.x(c0996gO) * fD2));
            }
        } else {
            if (!F3.f.e0(i10)) {
                return new Range(Float.valueOf(1.0f), Float.valueOf(C0998h.x(c0996gO)));
            }
            if (m.m()) {
                range = new Range(Float.valueOf(Wb.g.e()), Float.valueOf(Math.min(C0998h.x(F3.f.T().U()), C0998h.x(c0996gO) * Wb.g.e())));
            } else {
                range = new Range(Float.valueOf(Wb.g.e()), Float.valueOf(C0998h.x(c0996gO) * Wb.g.e()));
            }
        }
        return range;
    }

    public static Range<Float> S(int i10, C0996g c0996g) {
        float fMax;
        float fZ = h.z(i10);
        boolean zD0 = j.d0(i10, c0996g);
        boolean zF0 = j.f0(i10);
        boolean z4 = zF0 || zD0 || C0998h.i(c0996g) == F3.f.T().l();
        if ((!zF0 || !((Boolean) O.f6812g.d()).booleanValue()) && z4) {
            fZ = 1.0f;
        }
        if (zD0) {
            fMax = Math.min(6.0f, C0998h.x(c0996g));
        } else {
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.v2()) {
                String strM = c3593b.m();
                float[] fArrP = h.P(i10, false);
                fMax = Ag.a.z(Float.parseFloat(strM) * fArrP[fArrP.length - 1]);
            } else {
                float fL4 = L4(j.g(i10), c0996g);
                boolean z7 = C3593b.f29847h;
                c3593b.V0();
                fMax = Math.max(fL4, c3593b.e.N4() ? v4(i10, c0996g) : Math.min(6.0f, C0998h.x(c0996g)));
            }
        }
        C2291D c2291d = (C2291D) Z.a.i().v(C2291D.class);
        if (v.P(i10) && c2291d.k(i10)) {
            float fD = Wb.g.d();
            Wb.g.e();
            C3593b c3593b2 = C3593b.C0436b.f29857a;
            if (c3593b2.e.F4()) {
                fZ = Wb.g.f();
            }
            c3593b2.U0();
            if (F3.f.T().j() >= 0) {
                fMax = Ag.a.z(fD * 3.0f);
            }
        }
        if (C3290b.X() || C3290b.T()) {
            boolean z10 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.F4()) {
                new Range(Float.valueOf(Wb.g.f9889a), Float.valueOf(2.0f));
            } else {
                Range<Float> range = L5.b.f4757a;
            }
        } else if (C3290b.Y()) {
            List<Float> listB = Wb.g.b();
            if (listB.size() > 1) {
                new Range(Float.valueOf(Math.max(listB.get(0).floatValue(), fZ)), Float.valueOf(Math.min(((Float) H2.g(1, listB)).floatValue(), fMax)));
            }
        }
        return Range.create(Float.valueOf(fZ), Float.valueOf(fMax));
    }

    public static void U7(J j10, boolean z4) {
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.Z0();
        M9.a.e(j10, z4, 2);
    }

    public static boolean W7(float f10, int i10, int i11, J j10) {
        boolean z4;
        String str;
        if (i10 != 0 && i10 != 17) {
            return false;
        }
        int moduleIndex = j10.getModuleIndex();
        boolean z7 = F3.f.T().j() > 0;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.U0();
        if (z7) {
            C0998h.t0(F3.f.T().O(F3.f.T().j()));
        }
        boolean z10 = moduleIndex == 180 && j.f0(moduleIndex);
        String str2 = "wide";
        if (!c3593b.e.F4() || f10 >= 1.0f || F3.f.f0(i11)) {
            z4 = false;
            str = "wide";
        } else {
            str = "ultra";
            z4 = true;
        }
        if (f10 < 1.0f || F3.f.c0(i11) || ((!z7 || f10 >= Wb.g.d()) && z7)) {
            str2 = str;
        } else {
            z4 = true;
        }
        if (z7 && f10 >= Wb.g.d() && !F3.f.Z(i11)) {
            str2 = "tele";
            z4 = true;
        }
        if (z10) {
            j.y0(moduleIndex);
        }
        if (!z4) {
            return false;
        }
        C1336z0 c1336z0 = (C1336z0) Z.a.a().v(C1336z0.class);
        if (c1336z0 != null) {
            c1336z0.setComponentValue(moduleIndex, str2);
        }
        U7(j10, false);
        return true;
    }

    public static Range<Float> Z5(int i10, int i11, C0996g c0996g, boolean z4) {
        float fL4;
        Range<Float> range;
        if (F3.f.f0(i10)) {
            return Range.create(Float.valueOf(Wb.g.f9889a), Float.valueOf(2.0f));
        }
        if (F3.f.Z(i10)) {
            boolean z7 = C3593b.f29847h;
            String strM = C3593b.C0436b.f29857a.m();
            float fZ = Ag.a.z(Wb.g.d() * (strM == null ? Math.min(6.0f, C0998h.x(c0996g)) : Float.parseFloat(strM)));
            Float fValueOf = Float.valueOf(Wb.g.d());
            if (!z4) {
                fZ = v4(i11, c0996g);
            }
            return new Range<>(fValueOf, Float.valueOf(fZ));
        }
        if (F3.f.e0(i10)) {
            boolean z10 = C3593b.f29847h;
            String strM2 = C3593b.C0436b.f29857a.m();
            float fZ2 = Ag.a.z(Wb.g.e() * (strM2 == null ? Math.min(6.0f, C0998h.x(c0996g)) : Float.parseFloat(strM2)));
            Float fValueOf2 = Float.valueOf(Wb.g.e());
            if (!z4) {
                fZ2 = H4(c0996g);
            }
            range = new Range<>(fValueOf2, Float.valueOf(fZ2));
        } else {
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.v2()) {
                String strM3 = c3593b.m();
                if (strM3 == null) {
                    strM3 = "1f";
                }
                if (c3593b.e.y2()) {
                    i11 = 162;
                }
                fL4 = Ag.a.z(Float.parseFloat(strM3) * h.P(i11, false)[r3.length - 1]);
            } else {
                fL4 = z4 ? 6.0f : L4(j.g(i11), F3.f.T().O(i10));
            }
            range = new Range<>(Float.valueOf(1.0f), Float.valueOf(fL4));
        }
        return range;
    }

    public static float m(float f10, float f11) {
        return (((int) (f10 * 10.0f)) + ((int) (f11 * 10.0f))) / 10.0f;
    }

    public static Range<Float> n(int i10, int i11) {
        C0996g c0996gO = F3.f.T().O(i10);
        int iR = C0998h.R(c0996gO);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        String strQ = C0998h.Q(c0996gO);
        c3593b.getClass();
        Size sizeL = C3593b.l(strQ);
        boolean zZ3 = C0998h.z3(c0996gO, sizeL);
        if (!zZ3 && ((T) Z.a.i().v(Y.class)).isSwitchOn(i11)) {
            zZ3 = C0998h.z3(F3.f.T().O(F3.f.T().x()), sizeL);
        }
        if (c3593b.e.e4() && iR > -1 && zZ3 && ((C1293d0) Z.a.a().v(C1293d0.class)).x()) {
            return new Range<>(Float.valueOf(1.0f), Float.valueOf(h.y(175)));
        }
        c3593b.G1();
        return h.c1(i11) ? new Range<>(Float.valueOf(Wb.g.f9889a), Float.valueOf(2.0f)) : (i11 == 180 || i11 == 164) ? Z5(i10, i11, F3.f.T().P(), false) : Q5(i10);
    }

    public static float v4(int i10, C0996g c0996g) {
        boolean zI;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        String strM = c3593b.m();
        if (F3.f.T().f2680a.I() && c3593b.e.N4() && strM != null) {
            if (i10 == 161 || i10 == 162 || i10 == 169 || i10 == 172 || i10 == 179 || i10 == 180 || i10 == 164 || i10 == 183 || i10 == 190 || i10 == 185 || i10 == 213 || i10 == 204 || i10 == 214) {
                c3593b.V0();
                int iJ = F3.f.T().j();
                List<Float> listC = Wb.g.c();
                if (j.z(i10) && listC.size() > 1) {
                    float fD = Wb.g.d();
                    final float fE = Wb.g.e();
                    listC.stream().anyMatch(new Predicate() { // from class: com.android.camera.data.data.g
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return ((Float) obj).floatValue() == fE;
                        }
                    });
                    if (listC.stream().anyMatch(new E(fD, 1))) {
                        iJ = F3.f.T().j();
                    }
                }
                if (i10 == 172) {
                    zI = ((Z) Z.a.a().v(Z.class)).i(i10, iJ);
                } else if (i10 == 183 || i10 == 190) {
                    zI = ((d0.g) Z.a.g().v(d0.g.class)).j(i10, iJ);
                } else {
                    C1297f0 c1297f0 = (C1297f0) Z.a.a().v(C1297f0.class);
                    zI = c1297f0.v(iJ, c1297f0.getPreferComponentValue(i10));
                }
            } else {
                zI = false;
            }
            if (zI) {
                float fZ = Ag.a.z(Float.parseFloat(strM) * Wb.g.d());
                float fW = C0998h.W(c0996g);
                return (fW <= 0.0f || i10 != 172) ? fZ : fW;
            }
        }
        return Math.min(6.0f, C0998h.x(c0996g));
    }

    public final float B(float f10) {
        J j10 = this.b.get();
        if (j10 == null) {
            return 1.0f;
        }
        InterfaceC3314j cameraManager = j10.getCameraManager();
        AbstractC0984a abstractC0984aR = cameraManager.r();
        if (!L6(abstractC0984aR)) {
            return f10;
        }
        int i10 = abstractC0984aR.f6950a;
        if (i10 == F3.f.T().A()) {
            if (!h.A0(this.f5106c) || ((Float) Wb.g.f9890c.getLower()).floatValue() == Wb.g.f9889a) {
                f10 = MathUtils.clamp(f10 / Wb.g.f9889a, 1.0f, C0998h.x(cameraManager.getCapabilities()));
            }
        } else if (i10 == F3.f.T().j()) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (!c3593b.J1() || !h.A0(this.f5106c)) {
                float fD = Wb.g.d();
                c3593b.e.getClass();
                f10 = G(f10, cameraManager, fD);
            }
        } else if (i10 == F3.f.T().s()) {
            f10 = G(f10, cameraManager, Wb.g.e());
        }
        if (F3.f.T().f2680a.n(F3.f.T().f2680a.f2662a) || cameraManager.x0()) {
            return f10;
        }
        if ((this.f5106c == 224 && !C3294f.t()) || !v.a0()) {
            return f10;
        }
        Log.v("ZoomManager", "getDeviceZoomRatio()-Conversion: before = " + f10 + " getActualCameraId = " + cameraManager.getActualCameraId());
        float fJ = v.j(f10);
        StringBuilder sb2 = new StringBuilder("getDeviceZoomRatio()-Conversion: after = ");
        sb2.append(fJ);
        Log.v("ZoomManager", sb2.toString());
        return fJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void E6() {
        J j10 = this.b.get();
        if (j10 == null) {
            return;
        }
        float fW3 = W3(this.f5108g);
        String str = f5104l;
        if (str != null && !str.equals("")) {
            fW3 = Float.parseFloat(str);
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3593b.u() && !j10.getCameraManager().x0()) {
            setZoomRatio(((Float) this.f5109h.clamp(Float.valueOf(fW3))).floatValue());
            if (c3593b.a1()) {
                float f10 = this.f5111j;
                if (f10 < 1.0f) {
                    h8(f10);
                }
            }
        } else if (j10.getCameraManager().x0()) {
            int i10 = ((C3305a) j10.getAppStateMgr()).f28147c;
            if (c3593b.e.z3()) {
                int i11 = this.f5106c;
                if (v.L(i11) || O.d(true, false)) {
                    setZoomRatio(((Float) this.f5109h.clamp(Float.valueOf(fW3))).floatValue());
                } else {
                    setZoomRatio(h.m(i11, i10));
                }
            }
        } else {
            setZoomRatio(((Float) this.f5109h.clamp(Float.valueOf(fW3))).floatValue());
        }
        this.e = true;
        if (C3290b.Z()) {
            this.f5107f = 3.0f;
        }
        Log.d("ZoomManager", "initializeZoomRatio zoom:" + this.f5111j, new Object[0]);
    }

    @Override // a4.c, L5.a
    public final Range<Float> F() {
        return this.f5109h;
    }

    @Override // L5.a
    public float F1() {
        return B(this.f5111j);
    }

    public final float G(float f10, InterfaceC3314j interfaceC3314j, float f11) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.L1() && h.A0(this.f5106c)) {
            return f10;
        }
        return MathUtils.clamp(f10 / f11, 1.0f, s(C0998h.x(interfaceC3314j.getCapabilities()), c3593b.m()));
    }

    @Override // L5.a
    public final Range<Float> G3(int i10, int i11) {
        Range<Float> rangeN = n(i10, i11);
        this.f5110i = rangeN;
        return rangeN;
    }

    public boolean G6(float f10, float f11, J j10) {
        boolean z4;
        List<Float> listT = T();
        Log.d("ZoomManager", "switchCameraLens(): LensSwitchZoomBounds = " + listT, new Object[0]);
        WeakReference<J> weakReference = this.b;
        int actualCameraId = weakReference.get().getActualCameraId();
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zF4 = c3593b.e.F4();
        boolean z10 = F3.f.T().j() > 0;
        c3593b.U0();
        if (!zF4 || !listT.contains(Float.valueOf(Wb.g.f())) || f11 >= 1.0f || f10 < 1.0f) {
            z4 = false;
        } else {
            Log.d("ZoomManager", "switchCameraLens(): other->uw", new Object[0]);
            z4 = true;
        }
        if (f11 >= 1.0f && !F3.f.c0(actualCameraId)) {
            if (z10 && listT.contains(Float.valueOf(Wb.g.d())) && f11 < Wb.g.d() && f10 >= Wb.g.d()) {
                Log.d("ZoomManager", "switchCameraLens(): t->w", new Object[0]);
            } else if (zF4 && listT.contains(Float.valueOf(Wb.g.f())) && (f10 < 1.0f || F3.f.f0(actualCameraId))) {
                Log.d("ZoomManager", "switchCameraLens(): uw->w", new Object[0]);
            }
            z4 = true;
        }
        if (z10 && listT.contains(Float.valueOf(Wb.g.d())) && f11 >= Wb.g.d()) {
            if (zF4 && f10 < 1.0f) {
                Log.d("ZoomManager", "switchCameraLens(): uw->t", new Object[0]);
            } else if ((f10 >= 1.0f && f10 < Wb.g.d()) || weakReference.get().getCameraManager().r().f6950a == F3.f.T().x()) {
                Log.d("ZoomManager", "switchCameraLens(): w->t", new Object[0]);
            } else if (f10 < Wb.g.d()) {
                Log.d("ZoomManager", "switchCameraLens(): other->t", new Object[0]);
            }
            z4 = true;
        }
        if (!z4) {
            return false;
        }
        U7(j10, false);
        return true;
    }

    @Override // L5.a
    public final void L2(boolean z4, boolean z7, KeyEvent keyEvent, String str, float f10, boolean z10) {
        int i10 = this.f5106c;
        boolean zI1 = h.i1(i10);
        WeakReference<J> weakReference = this.b;
        if (!zI1 || weakReference.get().isModeEditing()) {
            if (str != null) {
                weakReference.get().getModuleState().N(str);
                weakReference.get().performKeyClicked(20, str, keyEvent, z7);
                return;
            } else {
                if (z10) {
                    c1.impl().ifPresent(new G(25));
                    return;
                }
                return;
            }
        }
        if (!weakReference.get().isZoomEnabled()) {
            if (z10 && weakReference.get().getCameraManager().g0()) {
                c1.impl().ifPresent(new F(27));
            }
            c1.impl().ifPresent(new C0655z(this, 8));
            return;
        }
        if (!z7) {
            X(1);
            InterfaceC1098u0.impl().ifPresent(new C0534a2(21));
            T3.a.impl().ifPresent(new A.H2(this, 4));
            return;
        }
        if (keyEvent != null && keyEvent.getRepeatCount() == 0) {
            InterfaceC1098u0.impl().ifPresent(new C0684g(22));
        }
        e1.impl().ifPresent(new C0727t(17));
        if (z4) {
            n1(f10);
        } else {
            i8(f10);
        }
        v.t0(i10, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L6(AbstractC0984a abstractC0984a) {
        boolean zH;
        boolean zN;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3593b.u()) {
            int i10 = this.f5106c;
            if (i10 == 167 || i10 == 169) {
                zH = true;
            } else if (i10 == 175) {
                zH = c3593b.e.d4() ? (O.g() && O.f()) ? true : (O.g() && O.e()) ? true : (O.g() && O.h()) ? true : O.h() && O.e() : false;
            } else if (i10 == 180 || i10 == 183) {
                zH = true;
            } else if (i10 == 186) {
                zN = F3.f.T().f2680a.n(F3.f.T().f2680a.f2662a);
                zH = !zN;
            } else if (i10 == 188 || i10 == 190) {
                zH = true;
            } else if (i10 == 214) {
                zH = m.h(i10);
            } else if (i10 == 172) {
                zH = c3593b.e.s4() || c3593b.e.t4();
            } else if (i10 != 173) {
                switch (i10) {
                    case 161:
                    case 164:
                        zH = true;
                        break;
                    case 162:
                        zN = F3.f.T().f2680a.n(F3.f.T().f2680a.f2662a);
                        zH = !zN;
                        break;
                    case 163:
                        break;
                    default:
                        zH = false;
                        break;
                }
            }
            if (zH && abstractC0984a != null) {
                return true;
            }
        }
        return false;
    }

    @Override // a4.c
    @JacocoForceIgnore
    public void M() {
    }

    @Override // a4.c
    public final HashMap N3() {
        return this.f5105a;
    }

    public Range<Float> P5() {
        int i10 = this.f5106c;
        if (h.O(i10).length <= 1) {
            return L5.b.f4757a;
        }
        return new Range<>(Float.valueOf(h.z(i10)), Float.valueOf(Math.min(((e0) Z.a.i().v(e0.class)).f21830g, C0998h.x(this.b.get().getCameraManager().getCapabilities()))));
    }

    public List<Float> T() {
        List<Float> listB = Wb.g.b();
        if (!((C1297f0) Z.a.a().v(C1297f0.class)).z()) {
            return listB;
        }
        int i10 = this.f5106c;
        if (j.z(i10)) {
            return Wb.g.c();
        }
        if (!j.f0(i10)) {
            return listB;
        }
        ArrayList arrayListB = C3231b.b();
        if (arrayListB.size() <= 1) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            C0996g c0996gO = F3.f.T().O(iIntValue);
            if (c0996gO != null && C0998h.t0(c0996gO)) {
                if (F3.f.f0(iIntValue)) {
                    arrayList.add(Float.valueOf(Wb.g.f()));
                } else if (F3.f.c0(iIntValue)) {
                    arrayList.add(Float.valueOf(1.0f));
                } else if (F3.f.Z(iIntValue)) {
                    arrayList.add(Float.valueOf(Wb.g.d()));
                } else if (F3.f.e0(iIntValue)) {
                    arrayList.add(Float.valueOf(Wb.g.e()));
                }
            }
        }
        return arrayList;
    }

    public Range<Float> T4() {
        return new Range<>(Float.valueOf(1.0f), Float.valueOf(C0998h.x(this.b.get().getCameraManager().getCapabilities())));
    }

    public boolean T6() {
        return true;
    }

    @Override // a4.c
    public float Ue(float f10) {
        float fB = B(f10);
        InterfaceC3314j cameraManager = this.b.get().getCameraManager();
        boolean z4 = this.f5106c == 224 && !C3294f.t();
        if (cameraManager.x0()) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.z3() && !z4) {
                return v.j(fB);
            }
        }
        if (cameraManager.x0() || z4 || !v.a0() || L6(cameraManager.r())) {
            return fB;
        }
        Log.v("ZoomManager", "getDeviceZoomRatio(): before = " + fB + " getActualCameraId = " + cameraManager.getActualCameraId());
        float fJ = v.j(fB);
        StringBuilder sb2 = new StringBuilder("getDeviceZoomRatio(): after = ");
        sb2.append(fJ);
        Log.v("ZoomManager", sb2.toString());
        return fJ;
    }

    @Override // L5.a
    public final void V2(int i10) {
        this.f5108g = i10;
    }

    @Override // L5.a
    public float W3(int i10) {
        int i11 = this.f5106c;
        float fJ = h.J(i11);
        WeakReference<J> weakReference = this.b;
        InterfaceC3314j cameraManager = weakReference.get().getCameraManager();
        int i12 = (360 - ((C3305a) weakReference.get().getAppStateMgr()).f28147c) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        if (!cameraManager.x0()) {
            return ((i10 == 4 || i10 == 8) && ((k0) Z.a.i().v(k0.class)).n(i11)) ? Float.parseFloat(((k0) Z.a.i().v(k0.class)).getDefaultValue(i11)) : fJ;
        }
        boolean z4 = C3593b.f29847h;
        return (!C3593b.C0436b.f29857a.e.z3() || v.L(i11) || O.d(true, false)) ? (i10 == 4 || i10 == 8) ? h.m(i11, i12) : i10 != 16 ? v.V() ? h.J(i11) : h.m(i11, i12) : Z.a.f().F() != Z.a.f().z() ? h.m(i11, i12) : h.J(i11) : h.m(i11, i12);
    }

    @Override // a4.c, L5.a
    @JacocoForceIgnore
    public void X(int i10) {
        W3.a.impl().ifPresent(new C(21));
    }

    public Range<Float> Z() {
        WeakReference<J> weakReference = this.b;
        C0996g capabilities = weakReference.get().getCameraManager().getCapabilities();
        Range<Float> rangeP4 = P4(weakReference.get().getCameraManager());
        Float fValueOf = Float.valueOf(1.0f);
        int i10 = this.f5106c;
        if (rangeP4 == null) {
            int actualCameraId = weakReference.get().getActualCameraId();
            if (F3.f.d0(actualCameraId)) {
                rangeP4 = Wb.g.f9890c;
            } else if (F3.f.f0(actualCameraId)) {
                rangeP4 = Range.create(Float.valueOf(Wb.g.f9889a), Float.valueOf(2.0f));
            } else if (F3.f.Z(actualCameraId)) {
                rangeP4 = Range.create(Float.valueOf(Wb.g.d()), Float.valueOf(v4(i10, capabilities)));
            } else if (F3.f.e0(actualCameraId)) {
                rangeP4 = Range.create(Float.valueOf(Wb.g.e()), Float.valueOf(H4(capabilities)));
            } else {
                Range<Float> rangeCreate = null;
                if (F3.f.c0(actualCameraId) && !j.f0(i10)) {
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    if (c3593b.e.v2()) {
                        String strM = c3593b.m();
                        if (strM == null) {
                            strM = "1f";
                        }
                        rangeCreate = Range.create(fValueOf, Float.valueOf(Ag.a.z(Float.parseFloat(strM) * ((c3593b.e.y2() && i10 == 180) ? h.P(162, false) : h.P(i10, false))[r2.length - 1])));
                    }
                }
                rangeP4 = rangeCreate;
            }
        }
        if (rangeP4 == null) {
            return Range.create(fValueOf, Float.valueOf(Math.min(6.0f, C0998h.x(capabilities))));
        }
        if (!F3.f.Z(weakReference.get().getActualCameraId())) {
            return rangeP4;
        }
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        if (!c3593b2.e.v2()) {
            return rangeP4;
        }
        return Range.create(Float.valueOf(Wb.g.d()), Float.valueOf(Ag.a.z(Float.parseFloat(c3593b2.m()) * h.P(i10, false)[r7.length - 1])));
    }

    public final boolean Z6(InterfaceC3314j interfaceC3314j) {
        if (interfaceC3314j.x0()) {
            return true;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!C3593b.u()) {
            return true;
        }
        List listAsList = Arrays.asList(172, 164, 214);
        int i10 = this.f5106c;
        if ((listAsList.contains(Integer.valueOf(i10)) && (!j.R(i10) || i10 != 172)) || v.T()) {
            return true;
        }
        C2291D c2291d = (C2291D) Z.a.i().v(C2291D.class);
        if (h.A0(i10)) {
            return true;
        }
        return (v.P(i10) && !c2291d.k(i10)) || j.d0(i10, interfaceC3314j.getCapabilities());
    }

    @Override // L5.a
    public final boolean a1() {
        if (T6()) {
            this.f5112k = 0.0f;
            e1.impl().ifPresent(new C0727t(17));
            return true;
        }
        c1.impl().ifPresent(new C0655z(this, 8));
        Log.d("ZoomManager", "onScaleBegin failed", new Object[0]);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01a2  */
    @Override // a4.c, L5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean c0(float f10, int i10) {
        int i11 = 2;
        int i12 = 4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WeakReference<J> weakReference = this.b;
        J j10 = weakReference.get();
        if (j10 == null || !j10.isDeviceAndModuleAlive()) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder("onZoomingActionUpdate(): newValue = ");
        final float fFloatValue = f10;
        sb2.append(fFloatValue);
        sb2.append(", ZoomRange = ");
        sb2.append(this.f5109h.toString());
        sb2.append(", action = ");
        sb2.append(i10);
        Log.d("ZoomManager", sb2.toString(), new Object[0]);
        float f11 = this.f5111j;
        int i13 = this.f5106c;
        if (i10 != 0 || i13 != 172) {
            fFloatValue = ((Float) this.f5109h.clamp(Float.valueOf(f10))).floatValue();
        }
        if (f11 == fFloatValue && i10 != 8 && i10 != 17) {
            if (Math.abs(fFloatValue - Wb.g.f9889a) < 0.001d || fFloatValue == ((Float) this.f5109h.getLower()).floatValue() || fFloatValue == ((Float) this.f5109h.getUpper()).floatValue()) {
                this.f5112k = 0.0f;
            }
            return false;
        }
        Log.d("ZoomManager", "onZoomingActionUpdate(): changed from " + f11 + " to " + fFloatValue, new Object[0]);
        InterfaceC1160a.impl().ifPresent(new Consumer() { // from class: M5.a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((InterfaceC1160a) obj).Ig(fFloatValue, false);
            }
        });
        setZoomRatio(fFloatValue);
        f0 f0Var = (f0) Z.a.i().v(f0.class);
        if (f0Var.g()) {
            g.a.f8386a.d(X3.f.class).ifPresent(new K0(f0Var, i12));
            B.impl().ifPresent(new C0622s1(18));
        }
        if (h7(f11, fFloatValue, i10)) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.Z0();
            a4.d.impl().ifPresent(new d(i10, 0));
            a4.b.impl().ifPresent(new C0579j2(i10, i11));
            v.t0(i13, true);
            if (fFloatValue < 1.0f && !((Boolean) O.f6812g.d()).booleanValue()) {
                j.y0(i13);
            }
            return false;
        }
        if (i10 == 0) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.Z0();
            x1.impl().ifPresent(new C0727t(5));
        }
        boolean z10 = f11 <= 1.0f || fFloatValue <= 1.0f;
        float fZ = Ag.a.z(f11);
        float fZ2 = Ag.a.z(fFloatValue);
        if (fZ <= 1.0f || fZ2 <= 1.0f) {
            j10.getUserEventMgr().updatePreferenceTrampoline(11, 30, 34, 42, 20, 149);
        } else if (i13 == 163) {
            InterfaceC3314j cameraManager = weakReference.get().getCameraManager();
            HashMap<Integer, Float> mapE0 = C0998h.e0(cameraManager.getCapabilities());
            if (mapE0 != null) {
                AbstractC0984a abstractC0984aR = cameraManager.r();
                boolean zK = Wb.g.k(abstractC0984aR, mapE0, fFloatValue);
                boolean zK2 = Wb.g.k(abstractC0984aR, mapE0, f11);
                if ((zK && !zK2) || (!zK && zK2)) {
                }
            }
        }
        boolean z11 = Float.compare(f11, 1.0f) == 0 || Float.compare(fFloatValue, 1.0f) == 0;
        if (i13 == 163 && z11 && h.O0(j10.getCameraManager().getCapabilities())) {
            C0996g capabilities = j10.getCameraManager().getCapabilities();
            if (h.D0(capabilities) || h.E0(capabilities)) {
                j10.getUserEventMgr().updatePreferenceTrampoline(82);
            }
        }
        if (C0998h.Y(weakReference.get().getCameraManager().getCapabilities()) != null) {
            boolean z12 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.W0() == 4) {
                j10.getUserEventMgr().updatePreferenceInWorkThread(128);
            }
        }
        if (z10) {
            boolean z13 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.a1()) {
                h8(fFloatValue);
            }
        }
        boolean z14 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (!C3593b.u()) {
            j10.getUserEventMgr().updatePreferenceInWorkThread(24, 111, 112);
        } else if (o.h0()) {
            j10.getUserEventMgr().updatePreferenceInWorkThread(86, 5, 47, 24, 111, 112);
        } else {
            j10.getUserEventMgr().updatePreferenceInWorkThread(47, 24, 111, 112);
        }
        c3593b.Z0();
        a4.d.impl().ifPresent(new T3(i10, 2));
        a4.b.impl().ifPresent(new c(i10, 0));
        x1.impl().ifPresent(new C0587l0(21));
        if (!x1.impl().isPresent() && !V3.C.impl().isPresent() && i10 != 13) {
            String str = Ag.a.z(this.f5111j) + "x";
            Optional<c1> optionalImpl = c1.impl();
            if (i10 == 7 || i10 == 3 || i10 == 4) {
                optionalImpl.ifPresent(new C0673d0(str, 2));
            } else if (i10 != 0 && i10 != 10 && i10 != 11 && i10 != 6 && i10 != 17 && i10 != 15 && i10 != 16 && i10 != 8 && i10 != 19) {
                optionalImpl.ifPresent(new C0707m(str, 4));
            }
        }
        W3.a.impl().ifPresent(new A.B(17));
        U.impl().ifPresent(new P1(this, 4));
        if (L.m(i13)) {
            Optional<B> optionalImpl2 = B.impl();
            if (!optionalImpl2.isPresent()) {
                return true;
            }
            if (Xb.G.c()) {
                optionalImpl2.get().a6();
                optionalImpl2.get().Ah(false);
            } else {
                l.u(CameraSchedulers.sMainThreadScheduler, new W2(optionalImpl2, 5));
            }
        }
        Log.d("ZoomManager", W.a(jCurrentTimeMillis, "ms", new StringBuilder("onZoomingActionUpdate():  cost  ")), new Object[0]);
        return true;
    }

    @Override // L5.a
    public final void d1() {
        J j10 = this.b.get();
        if (j10 == null) {
            return;
        }
        InterfaceC3314j cameraManager = j10.getCameraManager();
        if (Z6(cameraManager) || cameraManager.r() == null) {
            return;
        }
        Range<Float> rangeZ = Z();
        Log.d("ZoomManager", "resetZoomForRecording(): = " + rangeZ, new Object[0]);
        y7(rangeZ);
    }

    @Override // a4.c
    public final void f4(float f10) {
        this.b.get().sendZoomQuickEvent(f10, this.f5106c);
    }

    public Range<Float> h0() {
        WeakReference<J> weakReference = this.b;
        C0996g capabilities = weakReference.get().getCameraManager().getCapabilities();
        Range<Float> rangeCreate = (m.m() || !F3.f.f0(weakReference.get().getActualCameraId())) ? (Z.a.f().O() || !C0998h.b2(capabilities)) ? null : Range.create(Float.valueOf(1.0f), Float.valueOf(Math.min(6.0f, C0998h.x(capabilities)))) : Range.create(Float.valueOf(Wb.g.f9889a), Float.valueOf(Math.min(6.0f, C0998h.x(capabilities))));
        if (rangeCreate == null) {
            rangeCreate = P4(weakReference.get().getCameraManager());
        }
        return rangeCreate == null ? S(this.f5106c, capabilities) : rangeCreate;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean h7(float f10, float f11, int i10) {
        J j10 = this.b.get();
        if (j10 == null || Wb.c.c()) {
            Log.d("ZoomManager", "onInterceptZoomingEvent(): module is null or camera lost.", new Object[0]);
            return false;
        }
        InterfaceC3314j cameraManager = j10.getCameraManager();
        if (!v.Z()) {
            if (!j10.isCameraSwitchingDuringZoomingAllowed()) {
                Log.d("ZoomManager", "onInterceptZoomingEvent(): current status not support switch camera lens.", new Object[0]);
                return false;
            }
            if (!G6(f10, f11, j10)) {
                return false;
            }
            Log.d("ZoomManager", "onInterceptZoomingEvent(): switch camera lens success.", new Object[0]);
            return true;
        }
        if (!(cameraManager.getActualCameraId() == F3.f.T().F())) {
            int i11 = this.f5106c;
            if (i11 == 162 && Z3.a.h()) {
                boolean z4 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.e.F4()) {
                }
            } else {
                boolean z7 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.F4() && ((f11 < 1.0f && f10 >= 1.0f) || (f10 < 1.0f && f11 >= 1.0f))) {
                    U7(j10, false);
                } else if (j.X() || v.P(i11) || (j.z(i11) && Wb.g.c().size() > 1)) {
                    G6(f10, f11, j10);
                }
            }
        } else if (F3.f.T().f2680a.y() && j10.getModuleIndex() == 163 && ((f11 < 2.0f && f10 >= 2.0f) || (f10 < 2.0f && f11 >= 2.0f))) {
            U7(j10, true);
        }
        Log.d("ZoomManager", "onInterceptZoomingEvent(): is in external flip switch zoom.", new Object[0]);
        return false;
    }

    public final void h8(float f10) {
        WeakReference<J> weakReference = this.b;
        C0996g c0996gR = weakReference.get().getCameraManager().x0() ? F3.f.T().R() : F3.f.T().W();
        if (c0996gR == null) {
            c0996gR = weakReference.get().getCameraManager().getCapabilities();
        }
        Log.i("ZoomManager", S.e(f10, "updateUltraWideCapability: currZoomRatio = "), new Object[0]);
        J j10 = weakReference.get();
        if (f10 >= 1.0f) {
            c0996gR = weakReference.get().getCameraManager().getCapabilities();
        }
        j10.onCapabilityChanged(c0996gR);
    }

    @Override // L5.a
    public final void i1() {
        J j10 = this.b.get();
        if (j10 == null || Z6(j10.getCameraManager())) {
            return;
        }
        Range<Float> rangeH0 = h0();
        Log.d("ZoomManager", "restoreZoomAfterRecording(): restoreZoomRange = " + rangeH0, new Object[0]);
        y7(rangeH0);
    }

    public void i8(float f10) {
        float fM = m(this.f5111j, -f10);
        if (j.X()) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.e4() && C0998h.p2()) {
                float[] fArrB = C0998h.B(F3.f.T().P());
                fM = ((Float) new Range(Float.valueOf(fArrB[0]), Float.valueOf(fArrB[1])).clamp(Float.valueOf(fM))).floatValue();
            }
        }
        c0(fM, 1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r14v0, resolved type: int */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f3 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f6  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @Override // L5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void initialize() {
        /*
            r19 = this;
            r0 = r19
            r1 = 2
            r2 = 1
            java.lang.ref.WeakReference<com.android.camera.module.J> r3 = r0.b
            java.lang.Object r3 = r3.get()
            com.android.camera.module.J r3 = (com.android.camera.module.J) r3
            if (r3 != 0) goto L10
            goto L262
        L10:
            s3.j r4 = r3.getCameraManager()
            boolean r4 = r4.H0()
            if (r4 == 0) goto L262
            s3.j r4 = r3.getCameraManager()
            P5.g r4 = r4.getCapabilities()
            java.util.HashMap r5 = r0.f5105a
            r5.clear()
            r6 = 0
            if (r4 == 0) goto L53
            float[] r7 = r4.f7093E5
            if (r7 != 0) goto L50
            d6.J<android.hardware.camera2.CameraCharacteristics$Key<float[]>> r7 = d6.C2215h.f20893C3
            java.lang.String r8 = r7.b()
            boolean r8 = r4.B0(r8)
            if (r8 == 0) goto L4c
            r8 = 47806(0xbabe, float:6.699E-41)
            android.hardware.camera2.CameraCharacteristics r9 = r4.d
            java.lang.Object r7 = d6.K.g(r9, r7, r8)
            float[] r7 = (float[]) r7
            if (r7 != 0) goto L49
            float[] r7 = new float[r6]
        L49:
            r4.f7093E5 = r7
            goto L50
        L4c:
            float[] r7 = new float[r6]
            r4.f7093E5 = r7
        L50:
            float[] r4 = r4.f7093E5
            goto L55
        L53:
            float[] r4 = new float[r6]
        L55:
            r7 = r6
        L56:
            int r8 = r4.length
            if (r7 >= r8) goto L6c
            r8 = r4[r7]
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            int r9 = r7 + 1
            r9 = r4[r9]
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            r5.put(r8, r9)
            int r7 = r7 + r1
            goto L56
        L6c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "initZoomRatiosEquivalentFocalLengths: mZoomRatiosFocalLensMap="
            r4.<init>(r7)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.Object[] r5 = new java.lang.Object[r6]
            java.lang.String r7 = "ZoomManager"
            com.android.camera.log.Log.d(r7, r4, r5)
            s3.j r4 = r3.getCameraManager()
            boolean r4 = r4.x0()
            if (r4 == 0) goto La3
            android.util.Range r4 = r19.P5()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r8 = "initFrontZoomRange(): zoomRange = "
            r5.<init>(r8)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            java.lang.Object[] r8 = new java.lang.Object[r6]
            com.android.camera.log.Log.d(r7, r5, r8)
            goto Lfd
        La3:
            android.util.Range r4 = r19.T4()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r8 = "initZoomForBackCamera(): zoomRange = "
            r5.<init>(r8)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            java.lang.Object[] r8 = new java.lang.Object[r6]
            com.android.camera.log.Log.d(r7, r5, r8)
            int r5 = r0.f5106c
            r7 = 164(0xa4, float:2.3E-43)
            if (r5 == r7) goto Lf6
            r7 = 176(0xb0, float:2.47E-43)
            if (r5 == r7) goto Lf3
            r7 = 182(0xb6, float:2.55E-43)
            if (r5 == r7) goto Lf3
            r7 = 185(0xb9, float:2.59E-43)
            if (r5 == r7) goto Lf3
            r7 = 189(0xbd, float:2.65E-43)
            if (r5 == r7) goto Lf3
            r7 = 213(0xd5, float:2.98E-43)
            if (r5 == r7) goto Lf3
            r7 = 166(0xa6, float:2.33E-43)
            if (r5 == r7) goto Lf3
            r7 = 167(0xa7, float:2.34E-43)
            if (r5 == r7) goto Lf6
            r7 = 179(0xb3, float:2.51E-43)
            if (r5 == r7) goto Lf3
            r7 = 180(0xb4, float:2.52E-43)
            if (r5 == r7) goto Lf6
            r7 = 219(0xdb, float:3.07E-43)
            if (r5 == r7) goto Lf3
            r7 = 220(0xdc, float:3.08E-43)
            if (r5 == r7) goto Lf3
            switch(r5) {
                case 209: goto Lf3;
                case 210: goto Lf3;
                case 211: goto Lf3;
                default: goto Lef;
            }
        Lef:
            switch(r5) {
                case 253: goto Lf3;
                case 254: goto Lf3;
                case 255: goto Lf3;
                default: goto Lf2;
            }
        Lf2:
            goto Lfd
        Lf3:
            android.util.Range<java.lang.Float> r4 = L5.b.f4757a
            goto Lfd
        Lf6:
            int r7 = r3.getActualCameraId()
            r0.G3(r7, r5)
        Lfd:
            r0.y7(r4)
            int r4 = r0.f5106c
            boolean r3 = r3.isCameraSwitchingDuringZoomingAllowed()
            int r5 = r0.f5106c
            com.android.camera.data.data.j.G(r5)
            float r5 = Wb.g.f9889a
            r5 = 162(0xa2, float:2.27E-43)
            if (r4 != r5) goto L113
            r4 = r2
            goto L114
        L113:
            r4 = r6
        L114:
            F3.f r5 = F3.f.T()
            P5.g r5 = r5.P()
            F3.f r7 = F3.f.T()
            F3.b r7 = r7.f2680a
            int r7 = r7.f2662a
            r8 = 0
            Wb.g.f9891f = r8
            F3.f r9 = F3.f.T()
            F3.b r9 = r9.f2680a
            boolean r7 = r9.n(r7)
            if (r7 == 0) goto L262
            if (r4 == 0) goto L13e
            w7.b r7 = w7.C3593b.C0436b.f29857a
            炤炨炪烩炪炮烩炣炢炱炮炤炢烩炤炨炪炪炨炩烩炄炨炪炪炨炩 r7 = r7.e
            float[] r7 = r7.i1()
            goto L146
        L13e:
            w7.b r7 = w7.C3593b.C0436b.f29857a
            炤炨炪烩炪炮烩炣炢炱炮炤炢烩炤炨炪炪炨炩烩炄炨炪炪炨炩 r7 = r7.e
            float[] r7 = r7.E0()
        L146:
            if (r4 == 0) goto L151
            w7.b r9 = w7.C3593b.C0436b.f29857a
            炤炨炪烩炪炮烩炣炢炱炮炤炢烩炤炨炪炪炨炩烩炄炨炪炪炨炩 r9 = r9.e
            float[] r9 = r9.j1()
            goto L159
        L151:
            w7.b r9 = w7.C3593b.C0436b.f29857a
            炤炨炪烩炪炮烩炣炢炱炮炤炢烩炤炨炪炪炨炩烩炄炨炪炪炨炩 r9 = r9.e
            float[] r9 = r9.F0()
        L159:
            if (r5 == 0) goto L228
            e6.p[] r10 = r5.f7336m3
            if (r10 != 0) goto L226
            d6.J<android.hardware.camera2.CameraCharacteristics$Key<byte[]>> r10 = d6.C2215h.f21042h2
            java.lang.String r11 = r10.b()
            boolean r11 = r5.B0(r11)
            if (r11 == 0) goto L222
            int r11 = d6.K.f20871a
            android.hardware.camera2.CameraCharacteristics r12 = r5.d
            java.lang.Object r10 = d6.K.g(r12, r10, r11)
            byte[] r10 = (byte[]) r10
            if (r10 == 0) goto L1f0
            int r11 = r10.length
            r12 = 4
            if (r11 >= r12) goto L17d
            goto L1f0
        L17d:
            java.nio.ByteBuffer r8 = java.nio.ByteBuffer.wrap(r10)
            java.nio.ByteOrder r10 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r8 = r8.order(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
        L18e:
            boolean r11 = r8.hasRemaining()
            if (r11 == 0) goto L1d9
            byte r13 = r8.get()
            byte r14 = r8.get()
            byte r15 = r8.get()
            byte r16 = r8.get()
            float[] r11 = new float[r14]
            float[] r12 = new float[r14]
            r1 = r6
        L1a9:
            if (r1 >= r15) goto L1b9
            if (r1 >= r14) goto L1b4
            float r17 = r8.getFloat()
            r11[r1] = r17
            goto L1b7
        L1b4:
            r8.getFloat()
        L1b7:
            int r1 = r1 + r2
            goto L1a9
        L1b9:
            r1 = r6
        L1ba:
            if (r1 >= r15) goto L1ca
            if (r1 >= r14) goto L1c5
            float r17 = r8.getFloat()
            r12[r1] = r17
            goto L1c8
        L1c5:
            r8.getFloat()
        L1c8:
            int r1 = r1 + r2
            goto L1ba
        L1ca:
            e6.p r1 = new e6.p
            r18 = r12
            r12 = r1
            r17 = r11
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r10.add(r1)
            r1 = 2
            goto L18e
        L1d9:
            int r1 = r10.size()
            e6.p[] r8 = new e6.p[r1]
            r1 = r6
        L1e0:
            int r11 = r10.size()
            if (r1 >= r11) goto L204
            java.lang.Object r11 = r10.get(r1)
            e6.p r11 = (e6.p) r11
            r8[r1] = r11
            int r1 = r1 + r2
            goto L1e0
        L1f0:
            java.util.Locale r1 = java.util.Locale.ENGLISH
            if (r10 != 0) goto L1f6
            r1 = r6
            goto L1f7
        L1f6:
            int r1 = r10.length
        L1f7:
            java.lang.String r10 = "Expected size should be 4, but got: "
            java.lang.String r1 = A.C0644w3.i(r10, r1)
            java.lang.Object[] r10 = new java.lang.Object[r6]
            java.lang.String r11 = "SatZoomSplineData"
            com.android.camera.log.Log.d(r11, r1, r10)
        L204:
            r5.f7336m3 = r8
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r8 = "getSatZoomSplineData -> "
            r1.<init>(r8)
            e6.p[] r8 = r5.f7336m3
            java.lang.String r8 = java.util.Arrays.deepToString(r8)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            java.lang.Object[] r8 = new java.lang.Object[r6]
            java.lang.String r10 = "CameraCapabilities"
            com.android.camera.log.Log.d(r10, r1, r8)
            goto L226
        L222:
            e6.p[] r1 = new e6.p[r6]
            r5.f7336m3 = r1
        L226:
            e6.p[] r8 = r5.f7336m3
        L228:
            if (r8 == 0) goto L256
            int r1 = r8.length
            if (r1 == 0) goto L256
            r1 = r6
        L22e:
            int r5 = r8.length
            if (r1 >= r5) goto L256
            if (r4 == 0) goto L23c
            r5 = r8[r1]
            byte r5 = r5.f21637a
            r10 = 2
            if (r5 != r10) goto L23d
            r5 = r2
            goto L23e
        L23c:
            r10 = 2
        L23d:
            r5 = r6
        L23e:
            if (r3 != 0) goto L248
            r11 = r8[r1]
            byte r11 = r11.f21637a
            if (r11 != r2) goto L248
            r11 = r2
            goto L249
        L248:
            r11 = r6
        L249:
            if (r5 != 0) goto L250
            if (r11 == 0) goto L24e
            goto L250
        L24e:
            int r1 = r1 + r2
            goto L22e
        L250:
            r1 = r8[r1]
            float[] r7 = r1.e
            float[] r9 = r1.f21639f
        L256:
            Xb.x$a r1 = Xb.x.a(r7, r9)
            Wb.g.e = r1
            Xb.x$a r1 = Xb.x.a(r9, r7)
            Wb.g.f9891f = r1
        L262:
            r19.E6()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: M5.g.initialize():void");
    }

    @Override // a4.c
    public final boolean isReady() {
        return this.e;
    }

    @Override // a4.c, L5.a
    public final float l0() {
        return this.f5111j;
    }

    @Override // a4.c
    public void n1(float f10) {
        float fM = m(this.f5111j, f10);
        if (j.X()) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.e4() && C0998h.p2()) {
                float[] fArrB = C0998h.B(F3.f.T().P());
                fM = ((Float) new Range(Float.valueOf(fArrB[0]), Float.valueOf(fArrB[1])).clamp(Float.valueOf(fM))).floatValue();
            }
        }
        c0(fM, 1);
    }

    @Override // L5.a
    public final float n3() {
        return Ag.a.z(this.f5111j);
    }

    @Override // L5.a
    public final boolean onScale(s5.c cVar) {
        float f10 = cVar.e;
        float f11 = f10 > 0.0f ? cVar.d / f10 : 1.0f;
        Log.d("ZoomManager", S.e(f11, "onScale(): scale = "), new Object[0]);
        if (f11 == 0.0f) {
            Log.d("ZoomManager", "onScale(): scale illegal 0.0", new Object[0]);
            return true;
        }
        if (!this.b.get().isZoomEnabled()) {
            cVar.e = cVar.d;
            return false;
        }
        this.f5112k = X.e(f11, 1.0f, 4.0f, this.f5112k);
        float fMin = this.f5107f;
        if (fMin <= 0.0f) {
            fMin = Math.min(((Float) this.f5109h.getUpper()).floatValue(), 10.0f);
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.f29850k >= 4) {
                float f12 = this.f5111j;
                fMin = f12 < 1.0f ? Math.min(((Float) this.f5109h.getUpper()).floatValue(), Wb.g.d()) : f12 < 5.0f ? Math.min(((Float) this.f5109h.getUpper()).floatValue(), Wb.g.e()) : f12 < 10.0f ? Math.min(((Float) this.f5109h.getUpper()).floatValue(), 10.0f) : Math.min(((Float) this.f5109h.getUpper()).floatValue(), 30.0f);
            } else if (C3593b.u()) {
                if (this.f5111j < 1.0f) {
                    fMin = Math.min(((Float) this.f5109h.getUpper()).floatValue(), Wb.g.d());
                }
                if (F3.f.T().s() != -1 && ((Float) this.f5109h.getUpper()).floatValue() >= 30.0f && this.f5111j > 10.0f) {
                    fMin = Math.min(((Float) this.f5109h.getUpper()).floatValue(), 30.0f);
                }
            }
        }
        float f13 = this.f5112k * fMin;
        Log.d("ZoomManager", "onScale(): delta = " + f13 + ", mZoomRatio = " + this.f5111j + " mZoomScaled: " + this.f5112k + " fixedRatio:" + this.f5107f + " ratio: " + fMin, new Object[0]);
        if (Math.abs(f13) < 0.01f) {
            return false;
        }
        float fFloatValue = this.f5111j + f13;
        Range<Float> range = this.f5110i;
        if (j.X()) {
            boolean z7 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.e4() && C0998h.p2()) {
                float[] fArrB = C0998h.B(F3.f.T().P());
                range = new Range<>(Float.valueOf(fArrB[0]), Float.valueOf(fArrB[1]));
            }
        }
        int i10 = this.f5106c;
        if (i10 == 167 || i10 == 180 || v.w()) {
            fFloatValue = ((Float) range.clamp(Float.valueOf(fFloatValue))).floatValue();
        }
        if (j.X()) {
            boolean z10 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.e4()) {
                fFloatValue = ((Float) range.clamp(Float.valueOf(fFloatValue))).floatValue();
            }
        }
        if (!c0(fFloatValue, 2)) {
            return false;
        }
        v.t0(i10, true);
        this.f5112k = 0.0f;
        return true;
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(a4.c.class, this);
    }

    public float s(float f10, String str) {
        return f10;
    }

    @Override // L5.a
    public void setZoomRatio(float f10) {
        this.f5111j = f10;
        Log.d("ZoomManager", S.e(f10, "setZoomRatio(): "), new Object[0]);
        v.s0(f10, this.f5106c);
        h.m1(f10);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(a4.c.class, this);
    }

    @Override // L5.a
    public void v2() {
        float f10 = this.f5111j;
        float fUe = Ue(f10);
        P5.G gN = this.b.get().getCameraManager().N();
        gN.e0(fUe);
        M2.g("ZoomManager", String.format(Locale.ENGLISH, "applyZoomRatio(): apply zoom ratio to device = %f", Float.valueOf(fUe)));
        gN.Z(f10);
        gN.a0(f10);
    }

    @Override // L5.a
    public final byte x0(int i10) {
        if (i10 >= 0) {
            this.d |= i10;
        } else {
            this.d &= i10;
        }
        if (((Boolean) a4.b.impl().map(new C0611q(14)).orElse(Boolean.FALSE)).booleanValue()) {
            this.d = 1;
        }
        Log.d("ZoomManager", A.O.c(new StringBuilder("getZoomingState is "), this.d, i10, " state = "), new Object[0]);
        return (byte) this.d;
    }

    @Override // L5.a
    public final void x2(final boolean z4) {
        Log.d("ZoomManager", A.O.b("updateZoomRatioToggleButtonState: isRecordingOrPausing=", z4), new Object[0]);
        a4.d.impl().ifPresent(new Consumer() { // from class: M5.e
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                a4.d dVar = (a4.d) obj;
                g gVar = this.f5101a;
                gVar.getClass();
                boolean z7 = z4;
                dVar.Ge(z7);
                boolean zV = j.V();
                int i10 = gVar.f5106c;
                if (z7 && !C3290b.Z()) {
                    if (!zV) {
                        dVar.sd();
                        return;
                    } else {
                        if (h.T0(i10)) {
                            dVar.Vc();
                            return;
                        }
                        return;
                    }
                }
                Optional<U> map = InterfaceC1065d0.impl().map(new C0665b0(5));
                Boolean bool = Boolean.FALSE;
                boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
                boolean zU1 = h.u1(i10, ((C1297f0) Z.a.a().v(C1297f0.class)).getPreferComponentValue(i10));
                boolean zBooleanValue2 = ((Boolean) T3.a.impl().map(new b(gVar, 0)).orElse(bool)).booleanValue();
                if (zV && i10 == 214) {
                    dVar.sd();
                    return;
                }
                if (!zU1 && j.c0(i10)) {
                    dVar.sd();
                    return;
                }
                if ((i10 == 162 || i10 == 172 || i10 == 169 || i10 == 180) && zBooleanValue2) {
                    dVar.sd();
                } else {
                    if (zBooleanValue) {
                        return;
                    }
                    dVar.R6();
                }
            }
        });
        c1.impl().ifPresent(new f(this, z4, 0));
    }

    public void y7(Range<Float> range) {
        Log.d("ZoomManager", "setZoomRangeWithUI(): zoomRange = " + range, new Object[0]);
        this.f5109h = range;
        InterfaceC1160a.impl().ifPresent(new C0745z(range, 5));
    }
}
