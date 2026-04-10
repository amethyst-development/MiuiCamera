package com.android.camera.fragment.dual;

import A.C0561g;
import A.C0593m1;
import A.C0628t2;
import A.C0635v;
import A.C0644w3;
import A.G0;
import A.H1;
import A.K0;
import A.M2;
import A.N2;
import A.RunnableC0621s0;
import A.r;
import A3.C0;
import A3.C0737w0;
import A3.H0;
import A3.U;
import A3.V;
import C3.C0776d;
import F3.f;
import Ib.i;
import L0.C0919k;
import O.b;
import P4.a;
import P5.C0998h;
import P5.E;
import P5.O;
import S3.g;
import T.a;
import V3.D0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1094s0;
import V3.InterfaceC1098u0;
import V3.InterfaceC1100v0;
import V3.R0;
import V3.Y;
import V3.Y0;
import V3.a1;
import Wb.g;
import Xb.x;
import a2.e;
import a2.t;
import a2.w;
import a2.y;
import a4.c;
import a4.d;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import b0.C1297f0;
import b0.C1336z0;
import cc.C1439d;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.m;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.dual.FragmentZoomToggle;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.J;
import com.android.camera.module.L;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.DragLayout;
import com.android.camera.ui.zoom.ZoomRatioToggleView;
import com.android.camera.ui.zoom.ZoomTextImageView;
import com.google.common.primitives.Floats;
import com.xiaomi.camera.basic.Global;
import d3.k;
import e0.q;
import f0.P;
import f0.e0;
import f0.k0;
import f0.q0;
import f0.u0;
import f0.v0;
import g5.InterfaceC2632a;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import kotlin.jvm.internal.l;
import lb.InterfaceC2898a;
import o3.p;
import r5.C3226a;
import s0.C3290b;
import s0.C3294f;
import ui.C3435c;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentZoomToggle extends BaseFragment implements ZoomRatioToggleView.c, Y, d, AbstractC1571c.e, ZoomRatioToggleView.b, DragLayout.c {
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ZoomRatioToggleView f14127c;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ValueAnimator f14128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ValueAnimator f14129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FrameLayout f14131i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f14132j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C3435c f14133k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f14134l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f14126a = new Handler(Looper.getMainLooper());
    public int d = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int[] f14135m = new int[2];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final RunnableC0621s0 f14136n = new RunnableC0621s0(this, 14);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final H1 f14137o = new H1(this, 11);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f14138p = 0;

    public static /* synthetic */ void Ac(FragmentZoomToggle fragmentZoomToggle, BaseModule baseModule) {
        fragmentZoomToggle.getClass();
        fragmentZoomToggle.e = baseModule.getZoomManager().W3(fragmentZoomToggle.mResetType);
    }

    public static boolean Cf() {
        return g.f9891f != null;
    }

    public static void Yf(boolean z4) {
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A != null) {
            interfaceC1098u0A.da(z4);
        }
    }

    public static void ti(String str, float f10, boolean z4) {
        i iVar = new i();
        iVar.f3746a = "key_zoom";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new a(f10, str, true, Boolean.valueOf(z4)));
        iVar.d();
    }

    public static void ud(float f10, int i10, FragmentZoomToggle fragmentZoomToggle, k0 k0Var, boolean z4, boolean z7) {
        if (z4) {
            fragmentZoomToggle.getClass();
            Yf(false);
        }
        if (!z7) {
            fragmentZoomToggle.getClass();
            return;
        }
        if (i10 == 16) {
            fragmentZoomToggle.U6(i10, false);
            Yf(false);
        }
        k0Var.setComponentValue(fragmentZoomToggle.mCurrentMode, String.valueOf(f10));
    }

    public static /* synthetic */ Boolean wc(FragmentZoomToggle fragmentZoomToggle, BaseModule baseModule) {
        fragmentZoomToggle.getClass();
        if (baseModule.getCameraManager().K0()) {
            Log.d(fragmentZoomToggle.TAG, "CancelTopBarClick cuz isTargetZooming", new Object[0]);
            return Boolean.TRUE;
        }
        if (!baseModule.getModuleState().M()) {
            return Boolean.FALSE;
        }
        Log.d(fragmentZoomToggle.TAG, "CancelTopBarClick cuz zooming", new Object[0]);
        return Boolean.TRUE;
    }

    public static void yh(float f10, int i10) {
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A != null) {
            interfaceC1098u0A.I1(f10, i10);
        }
    }

    @JacocoForceIgnore
    public final boolean Af() {
        if (!Z.a.f().K() || this.mCurrentMode != 163) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        return (!c3593b.e.z3() || !c3593b.g0() || c3593b.f1() || c3593b.e1() || C3290b.U()) ? false : true;
    }

    @Override // a4.d
    public final Size Be() {
        return this.d == -1 ? new Size(0, 0) : new Size(this.f14127c.getViewWidth(), this.f14127c.getViewHeight());
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Eg(int i10, int i11) {
        float f10;
        int i12;
        int i13;
        float[] fArrP;
        int i14;
        if (!isInteractive()) {
            Log.w(this.TAG, "onClick(): ignored due to not interactive", new Object[0]);
            return;
        }
        boolean zK = Z.a.f().K();
        boolean zSf = sf();
        this.f14138p = i11;
        String str = i11 == 4 ? "click_wheel" : "click";
        Log.d(this.TAG, C0644w3.i("onClick(): current zoom ratio index = ", i10), new Object[0]);
        Log.d(this.TAG, "onClick(): current zoom ratio value = " + this.e, new Object[0]);
        if (this.f14127c.f17145s) {
            int i15 = L.f15593a;
            if (i15 == -1) {
                Log.e("ComponentUtil", "FIXME: sCurrentModuleIndex is -1!", new Throwable());
            }
            if (m.n(i15)) {
                C1336z0 c1336z0 = (C1336z0) Z.a.a().v(C1336z0.class);
                InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
                if (interfaceC1098u0A != null) {
                    interfaceC1098u0A.q6(c1336z0, this.mCurrentMode, true);
                    xi(this.f14138p, false);
                }
                String componentValue = c1336z0.getComponentValue(this.mCurrentMode);
                if ("ultra".equals(componentValue)) {
                    fE = g.f9889a;
                } else if (!"wide".equals(componentValue)) {
                    if ("tele".equals(componentValue)) {
                        fE = g.d();
                    } else {
                        if (!"Standalone".equals(componentValue)) {
                            throw new IllegalStateException(N2.g("switchCameraLens(): Unknown camera lens type: ", componentValue));
                        }
                        fE = g.e();
                    }
                }
                ti("click", fE, sf());
            } else if (zK) {
                float fM = h.m(this.mCurrentMode, getDegree());
                float[] fArrO = h.O(this.mCurrentMode);
                float f11 = (Math.abs(fM - this.e) > 0.01f || fArrO.length < 2) ? fM : Math.abs(fArrO[0] - fM) > Math.abs(fArrO[1] - fM) ? fArrO[0] : fArrO[1];
                Log.d(this.TAG, "onClick: defaultZoomRatio = " + fM + ", targetZoomRatio = " + f11, new Object[0]);
                if (v.L(this.mCurrentMode)) {
                    ti(str, f11, zSf);
                }
                Zh(this.e, f11);
            } else {
                float f12 = 2.0f;
                if (!Z.a.f().O() || (fArrP = h.P((i13 = this.mCurrentMode), false)) == null) {
                    f10 = 2.0f;
                    boolean z4 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    c3593b.U0();
                    if (v.Z()) {
                        float f13 = this.e;
                        float[] fArr = q0.f21911r;
                        int length = fArr.length - 1;
                        int length2 = fArr.length;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= length2) {
                                break;
                            }
                            float f14 = fArr[i16];
                            float[] fArr2 = q0.f21911r;
                            if (f13 == fArr2[length]) {
                                f12 = fArr2[0];
                                break;
                            } else {
                                if (f14 > f13) {
                                    f12 = f14;
                                    break;
                                }
                                i16++;
                            }
                        }
                        ti(str, f12, zSf);
                        if (Cf() && rf(this.mCurrentMode)) {
                            if (!this.f14129g.isRunning()) {
                                mi(f12, i11);
                            }
                        } else if (this.mCurrentMode == 171) {
                            yh(f12, this.f14138p);
                        } else if ((C3593b.C0436b.f29857a.e.F4() && this.e < 1.0f && f12 >= 1.0f) || ((this.e >= 1.0f && f12 < 1.0f) || (i12 = this.mCurrentMode) == 163)) {
                            yh(f12, this.f14138p);
                        } else if ((!j.z(i12) || g.c().size() <= 1) && !v.P(this.mCurrentMode)) {
                            Zh(this.e, f12);
                        } else {
                            yh(f12, this.f14138p);
                        }
                    } else {
                        fE = c3593b.d1(163) ? Float.parseFloat(((k0) Z.a.i().v(k0.class)).getDefaultValue(this.mCurrentMode)) : 1.0f;
                        float f15 = this.e;
                        if (f15 == fE) {
                            ti(str, f10, zSf);
                            Zh(this.e, f10);
                        } else if (f15 <= f10) {
                            ti(str, fE, zSf);
                            Zh(this.e, fE);
                        } else {
                            ti(str, fE, zSf);
                            yh(f10, this.f14138p);
                            yh(fE, this.f14138p);
                        }
                    }
                } else {
                    float[] fArrP2 = h.P(i13, false);
                    float fM2 = Z.a.f().I() ? 1.0f : h.m(i13, 0);
                    k0 k0Var = (k0) Z.a.i().v(k0.class);
                    if (k0Var.isSupportMode(i13) && Z.a.f().I()) {
                        fM2 = k0Var.k(o.k());
                    }
                    if (fArrP2 != null) {
                        int length3 = fArrP2.length - 1;
                        while (length3 >= 0) {
                            if (fM2 >= fArrP2[length3]) {
                                break;
                            } else {
                                length3--;
                            }
                        }
                        length3 = 0;
                        i14 = length3 + 1;
                        if (i14 >= fArrP.length) {
                            f10 = fArrP[i14];
                        }
                        boolean z42 = C3593b.f29847h;
                        C3593b c3593b2 = C3593b.C0436b.f29857a;
                        c3593b2.U0();
                        if (v.Z()) {
                        }
                    } else {
                        length3 = 0;
                        i14 = length3 + 1;
                        if (i14 >= fArrP.length) {
                        }
                        boolean z422 = C3593b.f29847h;
                        C3593b c3593b22 = C3593b.C0436b.f29857a;
                        c3593b22.U0();
                        if (v.Z()) {
                        }
                    }
                }
            }
        } else {
            boolean z7 = C3593b.f29847h;
            C3593b c3593b3 = C3593b.C0436b.f29857a;
            c3593b3.getClass();
            if ((C3593b.t() && c3593b3.e.R3()) || C3593b.u()) {
                ri();
                float fE = h.E(this.mCurrentMode, i10, C3290b.U(), zSf);
                if (!zK || v.L(this.mCurrentMode)) {
                    ti(str, fE, zSf);
                }
                int i17 = this.mCurrentMode;
                boolean z10 = ((i17 == 183 || i17 == 190) && !Z3.a.i()) || ((h.d(this.mCurrentMode, false) || h.c(this.mCurrentMode, false)) && fE < 1.0f);
                if (Cf() && !z10) {
                    if (((k0) Z.a.i().v(k0.class)).isSupportMode(this.mCurrentMode)) {
                        Handler handler = this.f14126a;
                        H1 h12 = this.f14137o;
                        if (handler.hasCallbacks(h12)) {
                            handler.removeCallbacks(h12);
                        }
                    }
                    q0 q0Var = (q0) Z.a.i().v(q0.class);
                    if (!h.Q0(this.mCurrentMode) || q0Var.f21923o) {
                        mi(fE, i11);
                    } else {
                        yh(fE, this.f14138p);
                    }
                } else if (!zK || this.mCurrentMode != 171 || !O.d(true, false)) {
                    float f16 = this.e;
                    e0 e0Var = (e0) Z.a.i().v(e0.class);
                    if (e0Var.b && e0Var.f21833j) {
                        float f17 = e0Var.f21834k;
                        if ((f16 < f17 && fE >= f17) || (f16 >= f17 && fE < f17)) {
                            yh(fE, this.f14138p);
                        }
                    }
                    Zh(this.e, fE);
                }
            }
        }
        if (Z3.a.h()) {
            return;
        }
        C1439d.f().k();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Fh(ZoomRatioToggleView.d dVar, boolean z4) {
        int i10;
        Log.d(this.TAG, "setZoomRatioViewAttr(): initialized zoom ratio: " + this.e, new Object[0]);
        int i11 = this.mCurrentMode;
        if ((i11 != 171 || this.e == 1.0f) && (i11 != 175 || this.e == 1.0f)) {
            i10 = ((i11 == 190 && this.d == -1) || this.d == 2) ? 9 : -1;
        }
        this.f14127c.setVerType(C3290b.U());
        this.f14127c.setUseSliderAllowed(dVar.f17156c);
        this.f14127c.k(this.e, i10, z4);
        this.f14127c.j(this.mCurrentMode, dVar.b, z4);
        this.f14127c.setRotation(getDegree());
        if (C0998h.p2()) {
            float[] fArrB = C0998h.B(f.T().P());
            int[] iArr = new int[fArrB.length];
            for (int i12 = 0; i12 < fArrB.length; i12++) {
                iArr[i12] = h.F(this.mCurrentMode, fArrB[i12], C3290b.U(), z4);
            }
            this.f14127c.setmDrawOpticalLineZoomToggleIndexes((List) Arrays.stream(iArr).boxed().collect(Collectors.toList()));
            this.f14127c.setmDrawOpticalLineZoomToggleRatios(Floats.asList(fArrB));
        }
        int i13 = this.mCurrentMode;
        if ((i13 == 180 || i13 == 167) ? !this.f14127c.f17140p0 : false) {
            return;
        }
        this.f14127c.n(i10, z4);
        this.f14127c.post(this.f14136n);
    }

    @Override // a4.d
    public final void Ge(boolean z4) {
        this.f14130h = z4;
        if (z4) {
            return;
        }
        this.f14132j = false;
    }

    @Override // a4.d
    public final boolean I6() {
        ZoomRatioToggleView zoomRatioToggleView = this.f14127c;
        if (zoomRatioToggleView == null) {
            return false;
        }
        return zoomRatioToggleView.f17138o0;
    }

    @Override // a4.d
    public final boolean Kc() {
        return v6() && Af();
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void L6(boolean z4) {
    }

    @Override // a4.d
    public final void R6() {
        int i10;
        if (isAdded()) {
            if (this.f14131i == null) {
                this.f14131i = (FrameLayout) this.b.findViewById(R.id.zoom_toggle_button_layout);
            }
            Log.d(this.TAG, "showZoomButton()", new Object[0]);
            boolean z4 = this.d == 2;
            q qVarF = Z.a.f();
            int iB = qVarF.B(qVarF.f21573r);
            if (this.mCurrentMode != iB) {
                this.mCurrentMode = iB;
            }
            ui((FrameLayout.LayoutParams) this.f14131i.getLayoutParams());
            if (L.m(this.mCurrentMode)) {
                ArrayList arrayList = new ArrayList();
                int i11 = this.mCurrentMode;
                if (i11 == 167 || i11 == 180 || i11 == 164) {
                    String strF = j.f(i11);
                    if ("ultra".equals(strF)) {
                        arrayList.add(Integer.valueOf(f.T().A()));
                        arrayList.add(Integer.valueOf(f.T().x()));
                    } else if ("wide".equals(strF)) {
                        arrayList.add(Integer.valueOf(f.T().x()));
                    } else if ("tele".equals(strF)) {
                        if (f.T().j() >= 0) {
                            arrayList.add(Integer.valueOf(f.T().j()));
                        }
                    } else if ("Standalone".equals(strF)) {
                        int i12 = this.mCurrentMode;
                        if (i12 == 180 || i12 == 164) {
                            boolean z7 = C3593b.f29847h;
                            C3593b.C0436b.f29857a.V0();
                        } else {
                            arrayList.add(Integer.valueOf(f.T().s()));
                        }
                    }
                } else if (i11 == 188) {
                    boolean z10 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.U0();
                    if (f.T().j() >= 0) {
                        arrayList.add(Integer.valueOf(f.T().j()));
                    }
                } else if (L.m(i11)) {
                    arrayList.add(Integer.valueOf(f.T().x()));
                } else {
                    int i13 = this.mCurrentMode;
                    if (i13 == 173) {
                        boolean z11 = C3593b.f29847h;
                        C3593b c3593b = C3593b.C0436b.f29857a;
                        if (c3593b.e.F4() && c3593b.e.c5()) {
                            arrayList.add(Integer.valueOf(f.T().A()));
                        }
                        arrayList.add(Integer.valueOf(f.T().x()));
                    } else if (i13 == 172) {
                        if (this.f14132j) {
                            Optional<BaseModule> baseModule = getBaseModule();
                            int actualCameraId = f.T().f2680a.f2662a;
                            if (baseModule.isPresent()) {
                                actualCameraId = getBaseModule().get().getCameraManager().getActualCameraId();
                            }
                            arrayList.add(Integer.valueOf(actualCameraId));
                        } else {
                            boolean z12 = C3593b.f29847h;
                            C3593b.C0436b.f29857a.e.getClass();
                            arrayList.add(Integer.valueOf(f.T().x()));
                        }
                    } else if (this.f14132j) {
                        Optional<BaseModule> baseModule2 = getBaseModule();
                        int actualCameraId2 = f.T().f2680a.f2662a;
                        if (baseModule2.isPresent()) {
                            actualCameraId2 = getBaseModule().get().getCameraManager().getActualCameraId();
                        }
                        arrayList.add(Integer.valueOf(actualCameraId2));
                    } else if (Z.a.f().I()) {
                        boolean z13 = C3593b.f29847h;
                        C3593b c3593b2 = C3593b.C0436b.f29857a;
                        if (c3593b2.e.F4()) {
                            arrayList.add(Integer.valueOf(f.T().A()));
                        }
                        arrayList.add(Integer.valueOf(f.T().x()));
                        if (c3593b2.a1() && f.T().j() >= 0) {
                            arrayList.add(Integer.valueOf(f.T().j()));
                        }
                        c3593b2.U0();
                    } else {
                        boolean z14 = C3593b.f29847h;
                        C3593b.C0436b.f29857a.I();
                    }
                }
                SparseArray<Float> sparseArray = ((P) Z.a.i().v(P.class)).f21772c;
                ArrayList arrayList2 = new ArrayList();
                if (sparseArray != null && sparseArray.size() >= arrayList.size()) {
                    int i14 = 0;
                    while (true) {
                        if (i14 >= arrayList.size()) {
                            break;
                        }
                        int iIntValue = ((Integer) arrayList.get(i14)).intValue();
                        StringBuilder sb2 = new StringBuilder();
                        Float f10 = sparseArray.get(iIntValue);
                        Object obj = f10;
                        if (L.m(this.mCurrentMode)) {
                            Object objValueOf = f10 == null ? null : Integer.valueOf(Math.round(Ag.a.z(f10.floatValue())));
                            if (objValueOf == null) {
                                objValueOf = "";
                            }
                            sb2.append(objValueOf);
                        } else {
                            if (f10 == null) {
                                obj = "";
                            }
                            sb2.append(obj);
                        }
                        if (TextUtils.isEmpty(sb2)) {
                            Log.d(this.TAG, "initEquivalentFocalLengthValue: equivalentFocalLengthValue is null", new Object[0]);
                            arrayList2.clear();
                            break;
                        } else {
                            arrayList2.add(sb2.toString());
                            i14++;
                        }
                    }
                    if (L.m(this.mCurrentMode) && arrayList2.size() > 0) {
                        arrayList2.add("35mm");
                        arrayList2.add("");
                    }
                }
                List list = (List) new Pair(arrayList2, arrayList).first;
                if (list != null && list.size() > 0) {
                    this.f14127c.setBaseFocalLens((String) list.get(0));
                }
            }
            g.a.f8386a.d(Y0.class).ifPresent(new r(26));
            ZoomRatioToggleView.d dVarA = y.a(this.mCurrentMode, false, false);
            if (this.d == 1 || this.f14130h || v.K() || (i10 = dVarA.f17155a) == -1) {
                return;
            }
            if (i10 == 1) {
                this.f14127c.getClass();
                Fh(dVarA, false);
            }
            this.d = 1;
            xi(-1, false);
            ViewCompat.setRotation(this.f14127c, getDegree());
            if (z4) {
                return;
            }
            Completable.create(new O.a(this.f14127c)).subscribe();
        }
    }

    @Override // a4.d
    public final void Sc(boolean z4) {
        if (isAdded()) {
            if (!z4 || j.V()) {
                J j10 = ((ActivityBase) getActivity()).Si().f18266i;
                if (j10 != null && j10.isRepeatingRequestInProgress()) {
                    Log.v(this.TAG, "updateZoomToggleAttr, repeating request is in progress.");
                    return;
                }
                ZoomRatioToggleView.d dVarA = y.a(this.mCurrentMode, z4, z4);
                int i10 = dVarA.f17155a;
                if (i10 != 1) {
                    if (i10 != -1 || z4) {
                        return;
                    }
                    b.d(this.f14127c);
                    return;
                }
                this.f14127c.setIgnoreAnnounceAccessibility(true);
                if (h.d(this.mCurrentMode, false) || h.c(this.mCurrentMode, false)) {
                    this.f14127c.setIgnoreZoomSelectedAnimation(true);
                }
                this.f14127c.getClass();
                Fh(dVarA, false);
                this.f14127c.setIgnoreZoomSelectedAnimation(false);
                if (!z4 && !((Boolean) InterfaceC1094s0.impl().map(new C0635v(10)).orElse(Boolean.FALSE)).booleanValue()) {
                    O.a.d(this.f14127c);
                }
                this.f14127c.setIgnoreAnnounceAccessibility(false);
            }
        }
    }

    @Override // a4.d
    public final boolean U6(int i10, boolean z4) {
        if (!v6()) {
            return false;
        }
        xi(i10, sf());
        if (i10 == 1 && z4 && i10 == 1) {
            C1439d.f().k();
        }
        return true;
    }

    @Override // a4.d
    @JacocoIgnore(ignore = false, key = "isSupportZoomPanelInRecording", type = 0)
    public final void Vc() {
        int i10;
        ZoomRatioToggleView zoomRatioToggleView;
        if (isAdded() && j.V()) {
            if (this.d == 2 && (zoomRatioToggleView = this.f14127c) != null && zoomRatioToggleView.getVisibility() == 0) {
                return;
            }
            if (this.f14131i == null) {
                this.f14131i = (FrameLayout) this.b.findViewById(R.id.zoom_toggle_button_layout);
            }
            Log.d(this.TAG, "showZoomButtonInRecord()", new Object[0]);
            ui((FrameLayout.LayoutParams) this.f14131i.getLayoutParams());
            ZoomRatioToggleView.d dVarA = y.a(this.mCurrentMode, false, true);
            if (v.K() || (i10 = dVarA.f17155a) == -1) {
                sd();
                Log.d(this.TAG, "showZoomButtonInRecord(): hideButton", new Object[0]);
                return;
            }
            this.f14132j = dVarA.b;
            this.f14127c.setIgnoreAnnounceAccessibility(true);
            if (i10 == 1) {
                if (h.d(this.mCurrentMode, false) || h.c(this.mCurrentMode, false)) {
                    this.f14127c.setIgnoreZoomSelectedAnimation(true);
                }
                this.f14127c.getClass();
                Fh(dVarA, true);
            }
            this.d = 2;
            xi(-1, true);
            this.f14127c.setIgnoreZoomSelectedAnimation(false);
            ViewCompat.setRotation(this.f14127c, getDegree());
            if (this.f14127c.getVisibility() == 8) {
                Completable.create(new O.a(this.f14127c)).subscribe();
            }
            this.f14127c.setIgnoreAnnounceAccessibility(false);
        }
    }

    @Override // a4.d
    public final boolean Vh() {
        if (((Boolean) InterfaceC1065d0.impl().map(new C0(9)).orElse(Boolean.FALSE)).booleanValue()) {
            return false;
        }
        int i10 = this.d;
        return i10 == 1 || i10 == 2;
    }

    public final void We() {
        C3435c c3435c = this.f14133k;
        if (c3435c != null && c3435c.isShowing() && this.f14134l) {
            this.f14133k.dismiss();
            this.f14134l = false;
        }
    }

    @Override // a4.d
    public final boolean X9() {
        return this.f14130h;
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void Z(int i10, boolean z4) {
        if (!z4 || i10 >= (-getResources().getDimensionPixelSize(R.dimen.d8d)) / 2) {
            return;
        }
        We();
    }

    public final void Zh(float f10, float f11) {
        float f12 = Wb.g.f9889a;
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(new LinearInterpolator());
        valueAnimator.setFloatValues(f10, f11);
        this.f14128f = valueAnimator;
        boolean zK = Z.a.f().K();
        if (v.V() || (C3290b.Z() && v.a0())) {
            this.f14128f.setDuration(150L);
        } else if (zK || C3593b.C0436b.f29857a.e.T4() || C3593b.u()) {
            this.f14128f.setDuration(0L);
        } else {
            this.f14128f.setDuration(100L);
        }
        this.f14128f.removeAllUpdateListeners();
        this.f14128f.addUpdateListener(new a2.v(this, f11, zK));
        this.f14128f.removeAllListeners();
        this.f14128f.addListener(new w(this, f11, zK));
        M2.i(this.f14128f);
        this.f14128f.start();
    }

    @Override // a4.d
    public final void a0(float f10) {
        ti("grip", f10, sf());
        v.t0(this.mCurrentMode, true);
        if (this.f14127c.f17145s || !Cf() || (this.mCurrentMode == 171 && !C0998h.z1())) {
            this.f14138p = 15;
            Zh(this.e, f10);
        } else {
            ri();
            mi(f10, 15);
            Log.d(this.TAG, "changeZoomRatioSmoothly: mZoomRatioToggleProcessAnimator", new Object[0]);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportedSwitchZoomButton", type = 0)
    public final void ah(float f10, int i10) {
        boolean z4 = false;
        if (!isInteractive() || this.f14129g.isRunning()) {
            Log.w(this.TAG, "onClick(): ignored due to not interactive", new Object[0]);
            return;
        }
        Handler handler = this.f14126a;
        H1 h12 = this.f14137o;
        handler.removeCallbacks(h12);
        ZoomTextImageView zoomTextImageView = (ZoomTextImageView) this.f14127c.getChildAt(i10);
        zoomTextImageView.c(10, this.mCurrentMode);
        k0 k0Var = (k0) Z.a.i().v(k0.class);
        zoomTextImageView.setZoomRatioFocal(k0Var.h(f10));
        zoomTextImageView.setIsShowRatioAsFocalLens(true);
        zoomTextImageView.d(f10, false);
        ZoomRatioToggleView zoomRatioToggleView = this.f14127c;
        if (zoomRatioToggleView.f17145s) {
            zoomRatioToggleView.setIgnoreFreshSuppress(true);
        }
        if (C0628t2.f402f.d) {
            String string = getContext().getString(R.string.erx, k0Var.h(f10));
            zoomTextImageView.setContentDescription(string);
            zoomTextImageView.announceForAccessibility(string);
        }
        if (this.mCurrentMode == 183 && !Z3.a.i()) {
            z4 = true;
        }
        if (!Cf() || z4) {
            this.f14138p = 16;
            Zh(this.e, f10);
        } else if (h.Q0(this.mCurrentMode)) {
            yh(f10, 16);
        } else {
            mi(f10, 16);
        }
        C1439d.f().k();
        handler.postDelayed(h12, 2000L);
        onBackEvent(5);
        getBaseModule().ifPresent(new E(this, f10, 1));
    }

    @Override // V3.InterfaceC1062c
    public final void changeViewAccessibility(boolean z4) {
        View view;
        if (isAdded() && (view = this.b) != null) {
            view.setImportantForAccessibility(z4 ? 1 : 4);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final T.a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.e = 0;
        return c0102a.a();
    }

    @Override // a4.d
    public final boolean e0() {
        return ((u0) Z.a.i().v(u0.class)).b() == 4 && !C3290b.P();
    }

    @Override // a4.d
    public final void ea() {
        if (this.mCurrentMode == 171 && Z.a.f().I() && Z.a.f().g("pref_common_portrait_zoom_hint", true) && !this.f14134l && Vh() && !v.D() && !C3290b.Y() && ((Boolean) D0.impl().map(new V(5)).orElse(Boolean.FALSE)).booleanValue() && ((k0) Z.a.i().v(k0.class)).isSupportMode(this.mCurrentMode)) {
            if ((C3290b.U() || k.d() || Z.a.f().g("pref_camera_global_guide_hidden", false)) && !C0628t2.f402f.d) {
                C3435c c3435c = new C3435c(getContext());
                TextView textView = new TextView(getContext());
                textView.setText(R.string.fnv);
                textView.setMaxWidth(getContext().getResources().getDimensionPixelSize(R.dimen.d_4));
                textView.setSingleLine(false);
                int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.d88);
                textView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                c3435c.setContentView(textView);
                c3435c.setFocusable(false);
                c3435c.setTouchable(false);
                if (C3290b.U()) {
                    c3435c.e = 0;
                    c3435c.f28843a.setLayoutRtlMode(0);
                    c3435c.b(32);
                    c3435c.f(this.f14127c, 0, 0, false);
                } else {
                    c3435c.b(16);
                    int dimensionPixelSize2 = (getContext().getResources().getDimensionPixelSize(R.dimen.d8d) * (-(h.P(this.mCurrentMode, false).length - 1))) / 2;
                    this.f14127c.getLocationOnScreen(new int[2]);
                    c3435c.f(this.f14127c, dimensionPixelSize2, 0, false);
                }
                this.f14133k = c3435c;
                this.f14134l = true;
            }
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 183;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eez;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentZoomToggle";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getPADLayoutResourceId() {
        return R.layout.ef0;
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void h7(boolean z4) {
        if (z4) {
            return;
        }
        ea();
    }

    @Override // a4.d
    public final void ii(int i10) {
        if (Z.a.f().g("pref_common_portrait_zoom_hint", true) && this.mCurrentMode == 171 && Z.a.f().I()) {
            We();
            q qVarF = Z.a.f();
            qVarF.f();
            qVarF.m("pref_common_portrait_zoom_hint", false);
            qVarF.b();
        }
        ZoomRatioToggleView zoomRatioToggleView = this.f14127c;
        zoomRatioToggleView.onClick(zoomRatioToggleView.getChildAt(i10));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.b = view;
        this.f14127c = (ZoomRatioToggleView) view.findViewById(R.id.zoom_toggle_button);
        this.f14131i = (FrameLayout) view.findViewById(R.id.zoom_toggle_button_layout);
        this.f14127c.setActionListener(this);
        this.f14127c.setSwitchLensListener(this);
        this.f14129g = new ValueAnimator();
        this.f14128f = new ValueAnimator();
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // a4.d
    public final boolean isInteractive() {
        if (!isEnableClick()) {
            return false;
        }
        Optional<U> map = c.impl().map(new V(7));
        Boolean bool = Boolean.FALSE;
        if (!((Boolean) map.orElse(bool)).booleanValue() || (this.mCurrentMode == 175 && Z.a.i().B())) {
            return false;
        }
        if (C3290b.Z() && this.mCurrentMode == 162) {
            return true;
        }
        int i10 = this.mCurrentMode;
        boolean z4 = i10 == 163 || i10 == 186 || i10 == 167 || i10 == 171 || i10 == 188 || i10 == 173 || i10 == 175;
        final boolean z7 = i10 == 164;
        boolean zBooleanValue = ((Boolean) R0.impl().map(new Function() { // from class: a2.r
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                R0 r02 = (R0) obj;
                return Boolean.valueOf((r02.isDoingAction() || r02.isRecording()) && !z7);
            }
        }).orElse(bool)).booleanValue();
        if (j.V() && !z4) {
            final boolean z10 = this.mCurrentMode == 164 || this.d == 180;
            zBooleanValue = ((Boolean) R0.impl().map(new Function() { // from class: a2.s
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    R0 r02 = (R0) obj;
                    return Boolean.valueOf((r02.isPrepareRecording() || r02.isRecorderStopping()) && !z10);
                }
            }).orElse(bool)).booleanValue();
        }
        return !zBooleanValue;
    }

    @Override // a4.d
    public final void kc(boolean z4) {
        ZoomRatioToggleView zoomRatioToggleView = this.f14127c;
        zoomRatioToggleView.f17134m0 = z4;
        zoomRatioToggleView.invalidate();
        ZoomRatioToggleView.d dVarA = y.a(this.mCurrentMode, true, z4);
        if (z4) {
            this.f14127c.setIgnoreAnnounceAccessibility(true);
        }
        if (dVarA.f17155a == 1) {
            Fh(dVarA, false);
        }
        if (z4) {
            this.f14127c.setIgnoreAnnounceAccessibility(false);
        }
    }

    public final void ke() {
        if (C3290b.Z()) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14127c.getLayoutParams();
        if (Af()) {
            layoutParams.gravity = GravityCompat.START;
            layoutParams.setMarginStart(this.f14127c.getResources().getDimensionPixelSize(R.dimen.d89));
        } else if (!C3290b.U()) {
            layoutParams.gravity = 17;
            layoutParams.setMarginStart(0);
        }
        this.f14127c.setLayoutParams(layoutParams);
    }

    @Override // a4.d
    public final int kh(int i10, int i11) {
        ZoomRatioToggleView zoomRatioToggleView = this.f14127c;
        if (zoomRatioToggleView == null) {
            return -1;
        }
        if (zoomRatioToggleView.f17123h == null) {
            zoomRatioToggleView.f17123h = new Rect();
        }
        if (zoomRatioToggleView.f17145s) {
            zoomRatioToggleView.getChildAt(0).getGlobalVisibleRect(zoomRatioToggleView.f17123h);
            if (zoomRatioToggleView.f17123h.contains(i10, i11)) {
                return zoomRatioToggleView.f17125i;
            }
            return -1;
        }
        int childCount = zoomRatioToggleView.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            zoomRatioToggleView.getChildAt(i12).getGlobalVisibleRect(zoomRatioToggleView.f17123h);
            if (zoomRatioToggleView.f17123h.contains(i10, i11)) {
                return i12;
            }
        }
        return -1;
    }

    @Override // a4.d
    public final boolean lf() {
        ZoomRatioToggleView zoomRatioToggleView = this.f14127c;
        if (zoomRatioToggleView == null) {
            return false;
        }
        return zoomRatioToggleView.g(0);
    }

    @Override // a4.d
    public final boolean m5() {
        return ((Boolean) getBaseModule().map(new C0919k(this, 1)).orElse(Boolean.FALSE)).booleanValue();
    }

    public final void mf() {
        getBaseModule().ifPresent(new K0(this, 8));
        Log.d(this.TAG, "initiateZoomRatio(): mZoomRatio = " + this.e, new Object[0]);
        if (Z.a.f().K()) {
            int i10 = this.mResetType;
            if (i10 == 4 || i10 == 8) {
                v.t0(this.mCurrentMode, false);
            } else if (i10 == 16 && Z.a.f().F() != Z.a.f().z()) {
                v.t0(this.mCurrentMode, false);
            }
        } else if (this.mResetType == 8 && C3290b.Z()) {
            v.t0(this.mCurrentMode, false);
        }
        if (((k0) Z.a.i().v(k0.class)).n(this.mCurrentMode) || h.Q0(this.mCurrentMode)) {
            ((k0) Z.a.i().v(k0.class)).setComponentValue(this.mCurrentMode, String.valueOf(this.e));
        }
    }

    public final void mi(final float f10, final int i10) {
        ValueAnimator valueAnimatorI = Wb.g.i(this.e, f10);
        this.f14129g = valueAnimatorI;
        valueAnimatorI.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: a2.u
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FragmentZoomToggle fragmentZoomToggle = this.f10689a;
                fragmentZoomToggle.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x.a aVar = Wb.g.f9891f;
                if (aVar != null) {
                    float fB = aVar.b(fFloatValue);
                    float f11 = fragmentZoomToggle.e;
                    float f12 = f10;
                    if (fB < Math.min(f11, f12) || fB > Math.max(fragmentZoomToggle.e, f12)) {
                        return;
                    }
                    FragmentZoomToggle.yh(fB, i10);
                }
            }
        });
        k0 k0Var = (k0) Z.a.i().v(k0.class);
        this.f14129g.addListener(new a2.x(f10, i10, this, k0Var, rf(this.mCurrentMode) && i10 == 0, k0Var.isSupportMode(this.mCurrentMode)));
        M2.i(this.f14129g);
        this.f14129g.start();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public final boolean needViewClear() {
        return true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        int i11;
        Log.d(this.TAG, C0644w3.i("notifyAfterFrameAvailable(): arrivedType = ", i10), new Object[0]);
        q0 q0VarL = h.l(this.mCurrentMode);
        Range<Float> range = (Range) c.impl().map(new U(8)).orElse(L5.b.f4757a);
        q0VarL.e = range;
        q0VarL.f21914f = this.d == 1;
        q0 q0Var = (q0) Z.a.i().v(q0.class);
        q0Var.e = range;
        q0Var.f21914f = this.d == 1;
        if ((h.J(this.mCurrentMode) != this.e || (i11 = this.mCurrentMode) == 167 || i11 == 180) && Vh() && Z.a.f().O()) {
            xi(-1, false);
        }
        if (i10 == 4 || i10 == 8) {
            Log.d(this.TAG, "notifyAfterFrameAvailable return.", new Object[0]);
            return;
        }
        super.notifyAfterFrameAvailable(i10);
        ea();
        if (Z.a.f().K()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.z3()) {
                provideAnimateElement(this.mCurrentMode, null, 2);
            }
        }
        int i12 = this.mCurrentMode;
        if ((i12 == 167 || i12 == 180) && !((Boolean) InterfaceC1094s0.impl().map(new C0635v(10)).orElse(Boolean.FALSE)).booleanValue()) {
            int i13 = y.a(this.mCurrentMode, false, false).f17155a;
            if (i13 == 1) {
                R6();
            } else if (i13 == -1) {
                sd();
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        if (Z.a.i().f21952s) {
            i11 = 209;
        }
        super.notifyDataChanged(i10, i11);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        if (getCameraMainViewModel().f18264g != null && getCameraMainViewModel().f18264g.e()) {
            We();
        } else {
            We();
            ea();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final boolean notifyLayoutResetType() {
        return true;
    }

    @Override // com.android.camera.fragment.AbstractFragment, k3.j
    public final void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, k3.o oVar) {
        if (oVar == k3.o.f23228c) {
            ea();
        }
        super.notifyPreviewRectChange(gVar, rect, f10, oVar);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        ZoomRatioToggleView zoomRatioToggleView = this.f14127c;
        v0 v0Var = ((u0) Z.a.i().v(u0.class)).b;
        if (zoomRatioToggleView != null) {
            zoomRatioToggleView.setBackgroundColor(v0Var.e());
        }
        ZoomRatioToggleView zoomRatioToggleView2 = this.f14127c;
        if (zoomRatioToggleView2 != null) {
            zoomRatioToggleView2.setEnableStroke(!Y.a.f10219f.h());
        }
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        int i11 = this.d;
        if ((i11 != 1 && i11 != 2) || i10 != 8) {
            return false;
        }
        sd();
        return false;
    }

    @Override // com.android.camera.ui.AbstractC1571c.e
    public final void onClickViewScaleValue(float f10, int i10) {
    }

    @Override // V3.InterfaceC1061b0
    public final void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
        if (!z4 || z7) {
            return;
        }
        ea();
    }

    @Override // V3.InterfaceC1061b0
    public final void onContainerVisibilityChange(int i10, int i11, boolean z4) {
        if (!z4) {
            onBackEvent(5);
            We();
        } else {
            if (this.f14127c == null || !isAdded()) {
                return;
            }
            this.f14127c.setIgnoreZoomSelectedAnimation(true);
            U6(-1, false);
            this.f14127c.setIgnoreZoomSelectedAnimation(false);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        We();
        super.onDetach();
    }

    @Override // com.android.camera.ui.AbstractC1571c.e
    public final boolean onInterceptOtherAction() {
        return ri();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (!k.d()) {
            A.P.i("pref_camera_global_guide_hidden", false);
        }
        We();
    }

    public final void onScrollEnd(boolean z4, float f10, int i10) {
        if (isAdded()) {
            if (!z4) {
                yh(f10, i10);
            }
            j.E0(0.0f);
            c.impl().ifPresent(new r(21));
            onTouchUpState(i10);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void onShot(X.h hVar) {
        super.onShot(hVar);
        int iOrdinal = hVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 9 && this.mCurrentMode == 173) {
                sd();
                return;
            }
            return;
        }
        boolean zV = j.V();
        AudioManager audioManager = (AudioManager) Global.getApplication().getSystemService("audio");
        boolean z4 = false;
        if (audioManager != null && audioManager.getMode() == 2) {
            z4 = true;
        }
        if (C3290b.T() || C3290b.X() || this.mCurrentMode == 164) {
            return;
        }
        if (!z4 || ((Boolean) a1.impl().map(new C0561g(10)).orElse(Boolean.FALSE)).booleanValue()) {
            if (zV && h.T0(this.mCurrentMode)) {
                return;
            }
            sd();
            We();
        }
    }

    @Override // com.android.camera.ui.AbstractC1571c.e
    public final void onTouchUpState(int i10) {
        int i11 = this.d;
        if ((i11 == 1 || i11 == 2) && isAdded()) {
            c.impl().ifPresent(new C0776d(i10, 1));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        int i12;
        int i13;
        boolean z4 = false;
        Log.d(this.TAG, C0644w3.i("resetType = ", i11), new Object[0]);
        if (i11 == 512 || (i11 & 256) == 256) {
            onBackEvent(10);
            ke();
            return;
        }
        ActivityBase activityBase = (ActivityBase) getActivity();
        if (activityBase == null || activityBase.Si().f18266i == null) {
            return;
        }
        if (i11 == 16 && Z.a.f().K()) {
            Log.d(this.TAG, "reset zooming action", new Object[0]);
            this.f14138p = 0;
        }
        Trace.beginSection(this.TAG + "::provideAnimateElement");
        if (Z.a.i().f21952s) {
            i10 = 209;
        }
        int i14 = this.mCurrentMode;
        if (i11 == 16) {
            this.f14126a.removeCallbacks(this.f14137o);
        } else if (i11 == 8) {
            ri();
        }
        super.provideAnimateElement(i10, list, i11);
        ke();
        int i15 = this.mCurrentMode;
        if (i15 != 183 && i15 != 190) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.S0();
            if (this.mCurrentMode != 162) {
                this.f14130h = false;
            }
        }
        if (getResetType() == 8) {
            this.f14126a.removeCallbacks(this.f14137o);
            this.f14127c.i();
        }
        mf();
        int preVisibility = this.f14127c.getPreVisibility();
        if (i14 != 167 && i14 != 180 && i14 != 164 && preVisibility == 0) {
            this.f14127c.getClass();
        }
        this.f14127c.getLocationOnScreen(this.f14135m);
        if (i11 == 8 || i11 == 256 || i11 == 16) {
            We();
            ea();
        }
        int i16 = this.mCurrentMode;
        if ((i16 == 167 || i16 == 180 || i16 == 164) && j.X() && !C3593b.C0436b.f29857a.e.e4()) {
            this.f14127c.setIsSupportedPanelShow(false);
        } else {
            this.f14127c.setIsSupportedPanelShow(true);
        }
        ZoomRatioToggleView.d dVarA = y.a(this.mCurrentMode, false, false);
        if (dVarA.f17155a == 1) {
            Fh(dVarA, false);
        }
        wi();
        vi();
        int i17 = this.mCurrentMode;
        if (i17 == 167 || i17 == 180) {
            i12 = (i14 == 167 || i14 == 180) ? dVarA.f17155a : -1;
            if ((i14 == 167 && i10 == 180) || ((i14 == 180 && i10 == 167) || i14 == i10)) {
                Trace.endSection();
            }
        } else {
            i12 = dVarA.f17155a;
            if (j.V() && (((i13 = this.mCurrentMode) == 183 || i13 == 190) && this.f14130h && dVarA.f17155a == 1)) {
                i12 = 2;
            }
        }
        String str = this.TAG;
        StringBuilder sbG = Mf.f.g(i12, "newState = ", " mCurrentState = ");
        sbG.append(this.d);
        Log.d(str, sbG.toString(), new Object[0]);
        if (i12 == this.d) {
            Trace.endSection();
            return;
        }
        this.d = i12;
        D0 d0A = D0.a();
        boolean zBooleanValue = ((Boolean) Rc.h.impl().map(new C0737w0(11)).orElse(Boolean.FALSE)).booleanValue();
        V3.L l8 = (V3.L) g.a.f8386a.c(V3.L.class);
        boolean z10 = this.f14130h;
        if (j.V()) {
            if (this.f14130h && !h.T0(this.mCurrentMode)) {
                z4 = true;
            }
            z10 = z4;
        }
        if (v.K() || (((i11 == 64 || i11 == 2) && l8 != null && l8.o8()) || ((d0A != null && d0A.isExpanded()) || ((z10 && !C3290b.Z()) || zBooleanValue)))) {
            this.d = -1;
        }
        int i18 = this.d;
        if (i18 == -1) {
            b.d(this.f14127c);
        } else if (i18 == 1 || i18 == 2) {
            O.a.d(this.f14127c);
            if (list == null || (i10 == 163 && ((b0.U) Z.a.a().v(b0.U.class)).k() && i14 != 167)) {
                O.a.d(this.f14127c);
            } else if (i14 == 167) {
                O.a aVar = new O.a(this.f14127c);
                aVar.b = 150;
                list.add(Completable.create(aVar));
            } else {
                list.add(Completable.create(new O.a(this.f14127c)));
            }
        }
        Trace.endSection();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        ZoomRatioToggleView zoomRatioToggleView;
        ZoomRatioToggleView zoomRatioToggleView2;
        super.provideRotateItem(list, i10);
        boolean z4 = this.f14130h && j.V() && this.d == 2;
        if ((this.d == 1 || z4) && (zoomRatioToggleView = this.f14127c) != null) {
            list.add(zoomRatioToggleView);
        }
        if (C3294f.z()) {
            return;
        }
        if ((this.d == 1 || z4) && (zoomRatioToggleView2 = this.f14127c) != null) {
            list.add(zoomRatioToggleView2);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14131i.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14127c.getLayoutParams();
        if (C3290b.U() || this.mCurrentMode != 164) {
            layoutParams.height = -2;
            this.b.setTranslationY(0.0f);
            this.f14131i.setRotation(0.0f);
        } else {
            boolean zIsLandScape = isLandScape();
            this.f14127c.d(zIsLandScape);
            if (zIsLandScape) {
                this.b.setTranslationY((C3290b.j() / 4) + (this.f14127c.getHeight() / 2) + Math.round(C3290b.h() * 0.65f));
                layoutParams.height = -2;
                layoutParams2.topMargin = 0;
                this.f14131i.setRotation(0.0f);
            } else {
                this.b.setTranslationY(110.0f);
                layoutParams.height = C3294f.f28101g;
                layoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.bg9);
                this.f14131i.setRotation(-90.0f);
            }
            ZoomRatioToggleView.d dVarA = y.a(this.mCurrentMode, false, false);
            if (dVarA.f17155a == 1) {
                Fh(dVarA, false);
            }
        }
        this.f14131i.setLayoutParams(layoutParams);
        this.f14127c.setLayoutParams(layoutParams2);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(d.class, this);
        InterfaceC2632a.P3(this.TAG, this);
        registerBackStack(this);
    }

    public final boolean rf(int i10) {
        if (!Cf() || !v.Z()) {
            return false;
        }
        if (i10 == 162) {
            return h.u1(i10, ((C1297f0) Z.a.a().v(C1297f0.class)).getPreferComponentValue(i10));
        }
        if (i10 == 163 || i10 == 228) {
            return C3593b.C0436b.f29857a.e.F4();
        }
        return false;
    }

    public final boolean ri() {
        Log.d(this.TAG, "stopZoomRatioToggleProcessAnimator()", new Object[0]);
        ValueAnimator valueAnimator = this.f14129g;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return false;
        }
        this.f14129g.cancel();
        return true;
    }

    @Override // a4.d
    public final void sd() {
        int i10 = this.d;
        if (i10 == 1 || i10 == 2) {
            Log.d(this.TAG, "hideZoomButton()", new Object[0]);
            this.d = -1;
            b.d(this.f14127c);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void setClickEnable(boolean z4) {
        super.setClickEnable(z4);
        ZoomRatioToggleView zoomRatioToggleView = this.f14127c;
        if (zoomRatioToggleView != null) {
            zoomRatioToggleView.setEnabled(z4);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void setUIType(p pVar) {
        super.setUIType(pVar);
        if (pVar == p.b) {
            setClickEnable(false);
        }
    }

    public final boolean sf() {
        Optional<BaseModule> baseModule = getBaseModule();
        if (baseModule.isPresent()) {
            return baseModule.get().isRecording();
        }
        return false;
    }

    public final boolean si() {
        boolean z4;
        ValueAnimator valueAnimator;
        if (((Boolean) InterfaceC2898a.impl().map(new H0(9)).orElse(Boolean.FALSE)).booleanValue() || (((valueAnimator = this.f14129g) != null && valueAnimator.isRunning()) || ((b0.V) Z.a.a().v(b0.V.class)).isSwitchOn(this.mCurrentMode) || v.C(this.mCurrentMode))) {
            z4 = false;
        } else {
            LogU.i(this.TAG, "showZoomPanel caller = " + DumpTrace.getCallers(5));
            InterfaceC1065d0.impl().ifPresent(new G0(28));
            z4 = true;
        }
        if (z4) {
            v.t0(this.mCurrentMode, true);
            G4.a.e("show_zoom_bar_by_scroll", null, "slider", "icon");
            S3.j.impl().ifPresent(new V1.x(2));
            if (!this.f14130h) {
                C1439d.f().s();
            }
        }
        return z4;
    }

    public final void ui(FrameLayout.LayoutParams layoutParams) {
        int i10 = this.mCurrentMode;
        boolean z4 = i10 == 167 || i10 == 180;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ccl);
        if (!z4) {
            if (C3290b.P()) {
                layoutParams.setMargins(0, 0, 0, C3290b.w());
                return;
            } else {
                layoutParams.setMargins(0, 0, 0, 0);
                return;
            }
        }
        if (!C3290b.U()) {
            if (C3290b.P()) {
                layoutParams.setMargins(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.bp9) + getResources().getDimensionPixelSize(R.dimen.cco));
                return;
            } else {
                layoutParams.setMargins(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.cco));
                return;
            }
        }
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.d5a);
        if (C3290b.e()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.f29859c) {
                dimensionPixelSize2 += getResources().getDimensionPixelSize(R.dimen.ccm);
            }
        }
        layoutParams.setMargins(dimensionPixelSize2, dimensionPixelSize, 0, dimensionPixelSize);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        InterfaceC2632a.cg(this.TAG, this);
        this.f14126a.removeCallbacksAndMessages(null);
        ZoomRatioToggleView zoomRatioToggleView = this.f14127c;
        if (zoomRatioToggleView != null) {
            zoomRatioToggleView.removeCallbacks(this.f14136n);
        }
        ((S3.g) fVar).b(d.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.topMargin = 0;
        if (!C3290b.U()) {
            layoutParams.bottomMargin = C3290b.i();
            layoutParams.width = C3290b.l();
            layoutParams.height = -2;
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
            layoutParams.gravity = 81;
        }
        this.b.setLayoutParams(layoutParams);
        this.f14127c.setVerType(C3290b.U());
        this.f14127c.setEnableStroke(!Y.a.f10219f.h());
        ZoomRatioToggleView.d dVarA = y.a(this.mCurrentMode, false, false);
        if (dVarA.f17155a == 1) {
            this.f14127c.j(this.mCurrentMode, dVarA.b, false);
            zh(9, false);
        }
        vi();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Flip(view, bundle, z4);
        ui((FrameLayout.LayoutParams) this.f14131i.getLayoutParams());
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        super.updateView4Normal(view, bundle);
        ui((FrameLayout.LayoutParams) this.f14131i.getLayoutParams());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0098  */
    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    @SuppressLint({"RtlHardcoded"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        super.updateView4Pad(view, bundle);
        boolean z4 = C3294f.f28108n;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.topMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.gravity = 19;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14127c.getLayoutParams();
        layoutParams2.gravity = 19;
        layoutParams2.topMargin = 0;
        if (C3290b.e()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.f29859c) {
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.e16);
                Context context = view.getContext();
                l.f(context, "context");
                int iE = C3226a.e(context, R.dimen.bov);
                this.f14131i.setMinimumWidth(dimensionPixelSize + iE);
                if (C3294f.f28108n) {
                    Rect rectP = C3290b.p(1);
                    layoutParams.topMargin = C3290b.p(0).top;
                    layoutParams.height = rectP.height();
                } else {
                    layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.d5k) + C3290b.p(0).top;
                    layoutParams.height = C3290b.p(1).width();
                }
                layoutParams.leftMargin = 0;
                layoutParams2.width = dimensionPixelSize;
                layoutParams2.height = dimensionPixelSize;
                layoutParams2.leftMargin = iE;
            } else if (!C3290b.d()) {
                Rect rectP2 = C3290b.p(z4 ? 4 : 0);
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.e16);
                int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.bp6);
                this.f14131i.setMinimumWidth(rectP2.left + dimensionPixelSize2 + dimensionPixelSize3);
                if (C3294f.f28108n) {
                    layoutParams.height = C3290b.p(1).height();
                } else {
                    layoutParams.height = C3290b.p(1).width();
                }
                layoutParams2.width = dimensionPixelSize2;
                layoutParams2.leftMargin = rectP2.left + dimensionPixelSize3;
                if (!C3294f.f28108n) {
                    layoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.d6m);
                }
                layoutParams2.height = -2;
            } else if (C3294f.f28108n) {
                layoutParams.height = C3290b.p(1).height();
                layoutParams.leftMargin = C3290b.p(0).left;
            } else {
                layoutParams.height = C3290b.p(1).width();
                layoutParams.leftMargin = C3290b.p(0).left;
            }
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f14131i.getLayoutParams();
        layoutParams3.width = -1;
        layoutParams3.height = -1;
        ui(layoutParams3);
        wi();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    public final void updateView4SecondScreen(View view, @Nullable Bundle bundle) {
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).bottomMargin = getResources().getDimensionPixelSize(R.dimen.den);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14127c.getLayoutParams();
        layoutParams.gravity = 5;
        layoutParams.rightMargin = getContext().getResources().getDimensionPixelSize(R.dimen.dfe);
        layoutParams.height = getContext().getResources().getDimensionPixelSize(R.dimen.dg8);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    public final void updateView4Simple(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Simple(view, bundle, z4);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).bottomMargin = getResources().getDimensionPixelSize(R.dimen.beh) + (C3294f.f28100f - C3290b.p(0).bottom);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14127c.getLayoutParams();
        if (z4) {
            layoutParams.gravity = 3;
            layoutParams.leftMargin = getContext().getResources().getDimensionPixelSize(R.dimen.d8a);
        } else {
            layoutParams.gravity = 5;
            layoutParams.rightMargin = getContext().getResources().getDimensionPixelSize(R.dimen.d8_);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final void updateView4SplitInner(View view, @Nullable Bundle bundle) {
        super.updateView4SplitInner(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.gravity = 80;
        layoutParams.height = -2;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14131i.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -1;
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = 0;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f14127c.getLayoutParams();
        layoutParams3.gravity = 81;
        layoutParams3.width = -2;
        layoutParams3.height = getResources().getDimensionPixelSize(R.dimen.d8e);
        layoutParams3.topMargin = 0;
        wi();
        ke();
    }

    @Override // a4.d
    @JacocoIgnore(ignore = false, key = "!isSupportPixelModelZoom", type = 0)
    public final boolean v6() {
        return (((Boolean) InterfaceC1065d0.impl().map(new C0593m1(11)).orElse(Boolean.FALSE)).booleanValue() || this.d == -1 || this.f14127c.getVisibility() != 0) ? false : true;
    }

    public final void vi() {
        int i10;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14127c.getLayoutParams();
        int dimensionPixelSize = 0;
        float[] fArrN = h.N(183, false);
        if (C3290b.U() && C3294f.f28108n && (((i10 = this.mCurrentMode) == 183 || i10 == 190) && fArrN.length >= 5)) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.e1i);
        }
        layoutParams.bottomMargin = dimensionPixelSize;
        this.f14127c.setLayoutParams(layoutParams);
    }

    @Override // a4.d
    public final void w6(float f10, int i10) {
        ZoomRatioToggleView zoomRatioToggleView = this.f14127c;
        if (!zoomRatioToggleView.f17145s) {
            zoomRatioToggleView.m(false, i10, true, false, false, -1);
            return;
        }
        if (!isInteractive()) {
            Log.w(this.TAG, "autoChangeZoomRatio(): ignored due to not interactive", new Object[0]);
            return;
        }
        ti("click", f10, sf());
        if (!v.Z() || !v.Y()) {
            Zh(this.e, f10);
        } else if (!this.f14129g.isRunning()) {
            mi(f10, 0);
        }
        C1439d.f().k();
    }

    public final void wi() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14131i.getLayoutParams();
        ui(layoutParams);
        ZoomRatioToggleView zoomRatioToggleView = this.f14127c;
        zoomRatioToggleView.c(zoomRatioToggleView.getContext());
        zoomRatioToggleView.requestLayout();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14127c.getLayoutParams();
        if (C3290b.U()) {
            this.f14127c.d(true);
            if (this.mCurrentMode != 164) {
                this.b.setTranslationY(0.0f);
            }
            this.f14131i.setRotation(0.0f);
            return;
        }
        if (this.mCurrentMode == 164) {
            boolean zIsLandScape = isLandScape();
            this.f14127c.d(zIsLandScape);
            if (zIsLandScape) {
                this.b.setTranslationY((C3290b.j() / 4) + (this.f14127c.getHeight() / 2) + Math.round(C3290b.h() * 0.65f));
                layoutParams.height = -2;
                this.f14131i.setRotation(0.0f);
            } else {
                this.b.setTranslationY(110.0f);
                layoutParams.height = C3294f.f28101g;
                layoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.bg9);
                this.f14131i.setRotation(-90.0f);
            }
        } else {
            this.f14127c.d(false);
            if (this.mCurrentMode == 171 && v.Z() && !C3290b.Y()) {
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.dhh);
                this.b.setTranslationY(0.0f);
            } else {
                ui(layoutParams);
                this.b.setTranslationY(0.0f);
            }
            layoutParams.height = -2;
            layoutParams2.topMargin = 0;
            this.f14131i.setRotation(0.0f);
        }
        this.f14131i.setLayoutParams(layoutParams);
        this.f14127c.setLayoutParams(layoutParams2);
    }

    public final void xi(int i10, boolean z4) {
        if (this.f14127c == null || this.f14128f == null) {
            return;
        }
        this.e = h.J(this.mCurrentMode);
        k0 k0Var = (k0) Z.a.i().v(k0.class);
        if (k0Var.isSupportMode(this.mCurrentMode)) {
            k0Var.setComponentValue(this.mCurrentMode, String.valueOf(this.e));
        }
        if (this.f14128f.isRunning() && (!C3593b.C0436b.f29857a.e.z3() || this.mCurrentMode != 163 || this.e != 2.0f)) {
            int i11 = this.mCurrentMode;
            float f10 = this.e;
            float[] fArrP = h.P(i11, z4);
            Objects.requireNonNull(fArrP, "Illegal zoom ratio: " + f10);
            if ((Arrays.binarySearch(fArrP, f10) < 0 || i10 == 16) && ((i10 != 15 || !((Boolean) V3.J.impl().map(new t(this, 0)).orElse(Boolean.FALSE)).booleanValue()) && (Z.a.f().O() || this.e != 2.0f))) {
                return;
            }
        }
        if (i10 != 1 || Vh()) {
            if (k0Var.isSupportMode(this.mCurrentMode) && i10 != 16 && !Z.a.f().K() && (Z.a.f().O() || !C0998h.b2(f.T().P()))) {
                this.f14127c.i();
            }
            if (i10 == 15 ? ((Boolean) V3.J.impl().map(new O1.g(this, 1)).orElse(Boolean.FALSE)).booleanValue() : true) {
                zh(i10, z4);
            }
        }
        g.a.f8386a.d(InterfaceC1100v0.class).ifPresent(new e(1));
    }

    @Override // a4.d
    public final boolean ya() {
        return si();
    }

    public final void zh(int i10, boolean z4) {
        float[] fArrP = h.P(this.mCurrentMode, z4);
        if (fArrP != null && fArrP.length > 0) {
            float f10 = this.e;
            if (f10 < fArrP[0] && f10 < 1.0f) {
                mf();
            }
        }
        this.f14127c.k(this.e, i10, z4);
        this.f14127c.n(i10, z4);
        this.f14127c.post(this.f14136n);
    }
}
