package com.android.camera.fragment.zoomring;

import A.N2;
import A.O;
import A.S;
import A.r;
import A3.C0712n1;
import Ka.m;
import M5.f;
import P5.C0998h;
import V3.InterfaceC1098u0;
import V3.J;
import V3.n1;
import V3.x1;
import Wb.g;
import Xb.x;
import a4.c;
import android.animation.ValueAnimator;
import android.graphics.Camera;
import android.graphics.Matrix;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import b0.C1309l0;
import c3.C1418b;
import c3.C1419c;
import c3.C1420d;
import c3.C1421e;
import c3.InterfaceC1422f;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.zoomring.FragmentZoomRing;
import com.android.camera.fragment.zoomring.ZoomRingView;
import com.android.camera.fragment.zoomring.ZoomRingView.ZoomRingAdapter;
import com.android.camera.fragment.zoomring.ZoomRingView.ZoomRingSnapHelper;
import com.android.camera.fragment.zoomring.ZoomRingView.b;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import f0.C2311m;
import f0.b0;
import f0.q0;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import o3.p;
import s0.C3290b;
import w7.C3593b;
import y7.C3698a;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentZoomRing extends BaseFragment implements x1, InterfaceC1422f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f15363a;
    public ZoomRingView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ValueAnimator f15364c;
    public ValueAnimator d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f15366g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public x.a f15367h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x.a f15368i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f15369j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f15370k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap<String, SparseArray<C3698a>> f15371l = new HashMap<>();

    public static void Ac(FragmentZoomRing fragmentZoomRing, ValueAnimator valueAnimator) {
        fragmentZoomRing.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        Log.d(fragmentZoomRing.TAG, "onAnimationUpdate(): zoom ratio = " + fFloatValue + ", forceSwitchLens = false", new Object[0]);
        float f10 = fragmentZoomRing.f15369j;
        float f11 = fragmentZoomRing.f15370k;
        if (f10 <= f11) {
            if (f10 < 1.0f) {
                int i10 = (f11 > 1.0f ? 1 : (f11 == 1.0f ? 0 : -1));
            }
        } else if (f10 >= 1.0f) {
            int i11 = (f11 > 1.0f ? 1 : (f11 == 1.0f ? 0 : -1));
        }
        if ((f11 <= 0.0f || fragmentZoomRing.f15364c.getDuration() != 0) && Math.abs(fFloatValue - f11) >= 1.0E-7f) {
            InterfaceC1098u0.impl().ifPresent(new C1419c(fragmentZoomRing, fFloatValue, 10));
        } else {
            InterfaceC1098u0.impl().ifPresent(new C1419c(fragmentZoomRing, fragmentZoomRing.f15370k, 10));
        }
    }

    public static void Zc(FragmentZoomRing fragmentZoomRing, boolean z4, int i10, float f10, int i11) {
        if (fragmentZoomRing.isAdded()) {
            if (!z4) {
                InterfaceC1098u0.impl().ifPresent(new C1419c(fragmentZoomRing, f10, i11));
                Log.d(fragmentZoomRing.TAG, S.e(f10, "onScrollEnd targetZoomRatio = "), new Object[0]);
            }
            j.E0(0.0f);
            c.impl().ifPresent(new r(21));
            if (C0998h.Q2()) {
                fragmentZoomRing.We(i10);
            }
        }
    }

    public static /* synthetic */ void wc(FragmentZoomRing fragmentZoomRing, boolean z4, J j10) {
        int iC2 = j10.C2(j.j(fragmentZoomRing.mCurrentMode), z4, false);
        float fCi = j10.ci(iC2);
        if (iC2 < 0 || fCi <= 0.0f) {
            return;
        }
        fragmentZoomRing.ng((int) fCi, 14);
    }

    @Override // V3.x1
    public final void Eb(boolean z4) {
        float fJ = h.J(this.mCurrentMode);
        this.f15366g = fJ;
        this.f15365f = j.i(fJ, this.mCurrentMode);
        if (L.m(this.mCurrentMode) && j.v()) {
            g.j(this.f15366g);
            throw null;
        }
        ZoomRingView zoomRingView = this.b;
        if (zoomRingView != null) {
            zoomRingView.postDelayed(new m(this, z4, 1), 500L);
        }
    }

    @Override // V3.x1
    public final boolean J7() {
        ZoomRingView zoomRingView = this.b;
        return (zoomRingView == null || zoomRingView.getScrollState() == 0) ? false : true;
    }

    @Override // V3.x1
    public final SparseArray<C3698a> Uc(int i10) {
        int[] iArrF;
        String strValueOf = String.valueOf(Z.a.f().z());
        HashMap<String, SparseArray<C3698a>> map = this.f15371l;
        if (map.containsKey(strValueOf) && !com.android.camera.data.data.m.g()) {
            Log.d(this.TAG, N2.g("getZoomRatioSparseArray: cameraId = ", strValueOf), new Object[0]);
            return map.get(strValueOf);
        }
        SparseArray<C3698a> sparseArray = new SparseArray<>();
        float[] fArrP = null;
        if (L.m(i10)) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.b();
            float f10 = ((C2311m) Z.a.i().v(C2311m.class)).b;
            throw null;
        }
        if (i10 == 171) {
            b0 b0Var = (b0) Z.a.i().v(b0.class);
            if (b0Var.f21786a != null) {
                fArrP = b0Var.j();
                iArrF = b0Var.h();
            } else {
                iArrF = null;
            }
            if (fArrP == null || fArrP.length == 0 || iArrF == null || iArrF.length == 0) {
                fArrP = h.P(i10, false);
                boolean z7 = C3593b.f29847h;
                iArrF = C3593b.C0436b.f29857a.f(Z.a.f().K());
            }
            if (fArrP.length != iArrF.length) {
                Log.e(this.TAG, "getZoomRatioSparseArray: invalid data! zoomArray = " + Arrays.toString(fArrP) + ", focalLengthArray = " + Arrays.toString(iArrF), new Object[0]);
            }
            int iMin = Math.min(fArrP.length, iArrF.length);
            SparseArray<C3698a> sparseArray2 = new SparseArray<>();
            for (int i11 = 0; i11 < iMin; i11++) {
                float f11 = fArrP[i11];
                int i12 = iArrF[i11];
                sparseArray2.put(i12, new C3698a(f11));
                Log.d(this.TAG, "getZoomRatioSparseArray focalLength = " + i12 + " zoomRatio = " + f11, new Object[0]);
            }
            sparseArray = sparseArray2;
        }
        map.put(strValueOf, sparseArray);
        return sparseArray;
    }

    @Override // V3.x1
    public final void V8() {
        ZoomRingView zoomRingView = this.b;
        if (zoomRingView != null) {
            zoomRingView.setTouchable(false);
        }
        if (this.f15363a != null) {
            Log.d(this.TAG, "hideZoomRing", new Object[0]);
            animateViews(-1, (List<Completable>) null, this.f15363a);
        }
    }

    @JacocoForceIgnore
    public final void We(int i10) {
        com.android.camera.module.J j10;
        ActivityBase activityBase = (ActivityBase) getActivity();
        if (activityBase == null || (j10 = activityBase.Si().f18266i) == null) {
            return;
        }
        j10.getUserEventMgr().updatePreferenceInWorkThread(127);
        n1.impl().ifPresent(new C0712n1(i10, 1));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 4085;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eey;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentZoomRing";
    }

    @Override // V3.x1
    @JacocoForceIgnore
    public final void hi(boolean z4) {
        J.impl().ifPresent(new f(this, z4, 1));
    }

    public final float ie(C3698a c3698a) {
        if (L.m(this.mCurrentMode) && j.v()) {
            return c3698a.f30299a;
        }
        return c3698a.b;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        Log.d(this.TAG, "initView", new Object[0]);
        this.f15363a = view;
        ZoomRingView zoomRingView = (ZoomRingView) view.findViewById(R.id.zoom_ring_view);
        this.b = zoomRingView;
        zoomRingView.f15380g = ((double) ((zoomRingView.getItemViewWidth() * 16) / 2.0f)) / 3.141592653589793d;
        zoomRingView.e = new Camera();
        zoomRingView.f15379f = new Matrix();
        zoomRingView.d = this;
        ZoomRingView.ZoomRingAdapter zoomRingAdapter = zoomRingView.new ZoomRingAdapter();
        zoomRingView.f15377a = zoomRingAdapter;
        zoomRingView.setAdapter(zoomRingAdapter);
        if (zoomRingView.b == null) {
            zoomRingView.b = new LinearLayoutManager(zoomRingView.getContext(), 0, false);
        }
        zoomRingView.setLayoutManager(zoomRingView.b);
        if (zoomRingView.f15378c == null) {
            ZoomRingView.ZoomRingSnapHelper zoomRingSnapHelper = zoomRingView.new ZoomRingSnapHelper();
            zoomRingView.f15378c = zoomRingSnapHelper;
            zoomRingSnapHelper.attachToRecyclerView(zoomRingView);
        }
        zoomRingView.addOnItemTouchListener(zoomRingView.new b());
        this.b.setDegree(getDegree());
        ImageView imageView = (ImageView) view.findViewById(R.id.selected_item_indicator);
        imageView.setImageResource(R.drawable.selected_item_dot);
        imageView.setColorFilter(o.x());
        this.f15364c = new ValueAnimator();
        this.d = new ValueAnimator();
        provideAnimateElement(this.mCurrentMode, null, 8);
    }

    public final void ke(int i10, int i11, final int i12, boolean z4) {
        float fE;
        float f10;
        x.a aVar;
        SparseArray<C3698a> sparseArrayUc = Uc(this.mCurrentMode);
        if (sparseArrayUc == null || sparseArrayUc.get(i10) == null || sparseArrayUc.get(i11) == null) {
            return;
        }
        this.e = i11;
        float fIe = ie(sparseArrayUc.get(i10));
        final float fIe2 = ie(sparseArrayUc.get(i11));
        Log.d(this.TAG, "srcZoomRatio = " + fIe + " dstZoomRatio = " + fIe2, new Object[0]);
        if (L.m(this.mCurrentMode)) {
            if (j.v()) {
                sparseArrayUc.get(i11).getClass();
                j.z0(Float.toString(0.0f));
            }
            if (fIe == fIe2) {
                ((C1309l0) Z.a.a().v(C1309l0.class)).setComponentValue(this.mCurrentMode, Float.toString(fIe2));
                if (C0998h.Q2()) {
                    We(i11);
                }
            }
            if (this.d != null && (aVar = this.f15367h) != null && this.f15368i != null) {
                float f11 = this.f15366g;
                if (f11 != fIe2) {
                    float fB = aVar.b(f11);
                    float fB2 = this.f15367h.b(fIe2);
                    this.d.removeAllUpdateListeners();
                    this.d.removeAllListeners();
                    this.d.setInterpolator(new LinearInterpolator());
                    this.d.setFloatValues(fB, fB2);
                    this.d.setDuration(Math.abs(Math.round(fB2 - fB)));
                    if (i12 != 0) {
                        this.d.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c3.a
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                FragmentZoomRing fragmentZoomRing = this.f11649a;
                                fragmentZoomRing.getClass();
                                float fB3 = fragmentZoomRing.f15368i.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                                float f12 = fragmentZoomRing.f15366g;
                                float f13 = fIe2;
                                if (fB3 < Math.min(f12, f13) || fB3 > Math.max(fragmentZoomRing.f15366g, f13)) {
                                    return;
                                }
                                InterfaceC1098u0.impl().ifPresent(new C1419c(fragmentZoomRing, fB3, i12));
                            }
                        });
                    }
                    this.d.addListener(new C1421e(this, fIe2, i11, i12, fB2));
                    this.d.start();
                }
            }
        } else if (this.mCurrentMode == 171) {
            ValueAnimator valueAnimator = this.d;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.d.cancel();
            }
            b0 b0Var = (b0) Z.a.i().v(b0.class);
            if (b0Var.f21786a != null) {
                int[] iArrH = b0Var.h();
                int i13 = 0;
                while (true) {
                    if (i13 >= iArrH.length) {
                        i13 = 0;
                        break;
                    } else if (i10 == iArrH[i13]) {
                        break;
                    } else {
                        i13++;
                    }
                }
                float f12 = b0Var.j()[i13];
                fE = b0Var.j()[i13];
                Log.d(this.TAG, "srcZoomRatio = " + f12 + " dstZoomRatio = " + fE, new Object[0]);
                fIe = f12;
                f10 = fE;
            } else {
                int i14 = 0;
                while (true) {
                    if (i14 >= sparseArrayUc.size()) {
                        i14 = 0;
                        break;
                    } else if (sparseArrayUc.keyAt(i14) == i11) {
                        break;
                    } else {
                        i14++;
                    }
                }
                fE = h.E(this.mCurrentMode, i14, false, false);
                f10 = fIe2;
            }
            ValueAnimator valueAnimator2 = this.f15364c;
            if (valueAnimator2 != null) {
                this.f15369j = fIe;
                this.f15370k = fE;
                valueAnimator2.setFloatValues(fIe, fE);
                this.f15364c.start();
            }
            fIe2 = f10;
        }
        if (z4) {
            P4.c.c(i11, i12 == 14 ? "grip" : "click", fIe2);
        }
    }

    @Override // V3.x1
    public final void ng(int i10, int i11) {
        ZoomRingView zoomRingView = this.b;
        if (zoomRingView != null) {
            zoomRingView.b(i10, i11);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        int[] iArrCalculateDistanceToFinalSnap;
        super.notifyAfterFrameAvailable(i10);
        if (com.android.camera.data.data.m.g() ? !(h.W0(this.mCurrentMode) && Z.a.f().I()) : !h.W0(this.mCurrentMode) || v.D()) {
            V8();
            return;
        }
        w1();
        Log.d(this.TAG, "notifyAfterFrameAvailable:  mZoomRatio = " + this.f15366g, new Object[0]);
        ZoomRingView zoomRingView = this.b;
        if (zoomRingView != null) {
            int i11 = this.f15365f;
            int i12 = zoomRingView.f15381h;
            if (i11 != i12) {
                Log.d("ZoomRingView", O.c(new StringBuilder("mCurrentFocalLength = "), zoomRingView.f15381h, i11, " focalLength = "), new Object[0]);
                zoomRingView.c(zoomRingView.f15381h, 10, false, true, true);
                return;
            }
            View viewFindViewByPosition = zoomRingView.b.findViewByPosition(zoomRingView.a(i12));
            if (viewFindViewByPosition == null || (iArrCalculateDistanceToFinalSnap = zoomRingView.f15378c.calculateDistanceToFinalSnap(zoomRingView.b, viewFindViewByPosition)) == null) {
                return;
            }
            int i13 = iArrCalculateDistanceToFinalSnap[0];
            if (i13 == 0 && iArrCalculateDistanceToFinalSnap[1] == 0) {
                return;
            }
            zoomRingView.smoothScrollBy(i13, iArrCalculateDistanceToFinalSnap[1], new Ui.j(), 200);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        int i12 = 0;
        super.provideAnimateElement(i10, list, i11);
        if (!L.m(i10) && (i11 == 8 || i11 == 16)) {
            V8();
        }
        Eb(i11 != 128);
        SparseArray<C3698a> sparseArrayUc = Uc(i10);
        if (sparseArrayUc == null) {
            Log.w(this.TAG, "updateData: invalid data!", new Object[0]);
        } else {
            ArrayList arrayList = new ArrayList();
            SparseArray<C3698a> sparseArrayUc2 = Uc(this.mCurrentMode);
            for (int i13 = 0; i13 < sparseArrayUc2.size(); i13++) {
                float fIe = ie(sparseArrayUc2.valueAt(i13));
                if (!arrayList.contains(Float.valueOf(fIe))) {
                    arrayList.add(Float.valueOf(fIe));
                }
            }
            int size = arrayList.size();
            float[] fArr = new float[size];
            for (int i14 = 0; i14 < arrayList.size(); i14++) {
                fArr[i14] = ((Float) arrayList.get(i14)).floatValue();
            }
            if (size <= 1) {
                Log.w(this.TAG, "updateData: invalid data!", new Object[0]);
            } else {
                boolean z4 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                float[] fArrCopyOf = Arrays.copyOf(c3593b.e.F0(), size);
                if (L.m(i10)) {
                    this.f15367h = x.a(fArr, fArrCopyOf);
                    this.f15368i = x.a(fArrCopyOf, fArr);
                }
                if (this.b != null) {
                    int i15 = c3593b.i();
                    q0 q0VarL = h.l(i10);
                    float f10 = q0VarL != null ? Float.parseFloat(q0VarL.getComponentValue(i10)) : 0.0f;
                    for (int i16 = 0; i16 < sparseArrayUc.size(); i16++) {
                        if (sparseArrayUc.valueAt(i16).b == f10) {
                            i15 = sparseArrayUc.keyAt(i16);
                        }
                    }
                    ZoomRingView zoomRingView = this.b;
                    zoomRingView.getClass();
                    Log.d("ZoomRingView", "setData currentFocalLength = " + i15, new Object[0]);
                    zoomRingView.f15386m = sparseArrayUc;
                    zoomRingView.f15377a.notifyDataSetChanged();
                    zoomRingView.b(i15, 10);
                }
            }
        }
        this.f15364c.setInterpolator(new LinearInterpolator());
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.T4() || C3593b.u()) {
            this.f15364c.setDuration(0L);
        } else {
            this.f15364c.setDuration(100L);
        }
        this.f15364c.removeAllUpdateListeners();
        this.f15364c.addUpdateListener(new C1418b(this, 0));
        this.f15364c.removeAllListeners();
        this.f15364c.addListener(new C1420d(this, i12));
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        ZoomRingView zoomRingView = this.b;
        if (zoomRingView != null) {
            zoomRingView.setDegree(i10);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(x1.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void setClickEnable(boolean z4) {
        super.setClickEnable(z4);
        ZoomRingView zoomRingView = this.b;
        if (zoomRingView != null) {
            zoomRingView.setTouchable(z4);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void setUIType(p pVar) {
        super.setUIType(pVar);
        if (pVar == p.b) {
            setClickEnable(false);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(x1.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        Log.d(this.TAG, "updateView", new Object[0]);
        int i10 = C3290b.i();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f15363a.getLayoutParams();
        layoutParams.topMargin = 0;
        layoutParams.bottomMargin = i10;
        layoutParams.width = C3290b.l();
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.gravity = 81;
        this.f15363a.setLayoutParams(layoutParams);
    }

    @Override // V3.x1
    public final void w1() {
        if (a.a(this.mCurrentMode).f15391a == 1) {
            if ((v.D() || com.android.camera.data.data.m.g()) && !(Z.a.f().I() && com.android.camera.data.data.m.g())) {
                return;
            }
            if (this.f15363a != null) {
                Log.d(this.TAG, "showZoomRing", new Object[0]);
                animateViews(1, (List<Completable>) null, this.f15363a);
            }
            ZoomRingView zoomRingView = this.b;
            if (zoomRingView != null) {
                zoomRingView.setTouchable(true);
            }
        }
    }

    @Override // V3.x1
    public final void xc() {
        if (this.b != null) {
            Log.d(this.TAG, "resetZoomRingSelectedFocalLength", new Object[0]);
            ZoomRingView zoomRingView = this.b;
            boolean z4 = C3593b.f29847h;
            zoomRingView.b(C3593b.C0436b.f29857a.i(), 0);
        }
    }
}
