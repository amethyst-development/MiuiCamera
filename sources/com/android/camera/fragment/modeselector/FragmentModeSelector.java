package com.android.camera.fragment.modeselector;

import A.C0581k;
import A.C0589l2;
import A.C0627t1;
import A.C0630u;
import A.C0644w3;
import A.M;
import A.O;
import A.RunnableC0532a0;
import A.W2;
import A.Z;
import A3.C0729t1;
import A3.H;
import A3.H0;
import A3.H2;
import Bg.l;
import Gc.d;
import L2.k;
import M.i;
import Mf.f;
import O.b;
import O.e;
import P9.c;
import S3.g;
import V1.C1056g;
import V3.A0;
import V3.C0;
import V3.D0;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1108z0;
import V3.L;
import V3.R0;
import V3.c1;
import V3.e1;
import Xb.C1116f;
import Xb.I;
import Xb.u;
import a2.n;
import a4.InterfaceC1160a;
import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentManager;
import cc.C1439d;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.mode.more.FragmentMoreModePopup;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.J;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera.ui.AbstractC1567a;
import com.android.camera.ui.C1578i;
import com.android.camera.ui.DragLayout;
import com.android.camera.ui.EdgeHorizonScrollView;
import com.android.camera.ui.ModeSelectView;
import com.android.camera.ui.ModeSelectView.ModeSelectAdapter;
import com.android.camera.ui.ModeSelectView.ModeSnapHelper;
import com.android.camera.ui.suspendshutter.V9SuspendShutterButton;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.cv.more.DragAnimationConfigCV;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.milive.data.LiveMasterProcessing;
import com.xiaomi.onetrack.util.ab;
import d0.C2190c;
import d3.i;
import d3.m;
import e0.p;
import e0.q;
import f0.C2288A;
import f0.C2300b;
import g1.C2621b;
import g5.InterfaceC2632a;
import g6.C2634a;
import gd.C2643b;
import h2.C2675b;
import hd.C2701c;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import j0.C2784a;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import k2.C2831d;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import q5.InterfaceC3182c;
import s0.C3290b;
import s0.C3293e;
import s0.C3294f;
import s0.C3299k;
import s3.InterfaceC3314j;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentModeSelector extends BaseFragment implements A0, InterfaceC1108z0, D0, View.OnClickListener, DragLayout.c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final LinkedList<Integer> f14432p = new LinkedList<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14433a;
    public p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DragLayout f14434c;
    public FrameLayout d;
    public FrameLayout e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1578i f14435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FrameLayout f14436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f14437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageView f14438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public EdgeHorizonScrollView f14439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ModeSelectView f14440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14441l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FragmentMoreModePopup f14442m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public FrameLayout f14443n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public InterfaceC3182c f14444o;

    public class a implements CompletableObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FrameLayout f14445a;

        public a(FrameLayout frameLayout) {
            this.f14445a = frameLayout;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            FragmentModeSelector fragmentModeSelector = FragmentModeSelector.this;
            Log.d(((BaseFragmentV2) fragmentModeSelector).TAG, "onComplete", new Object[0]);
            C1578i c1578i = fragmentModeSelector.f14435f;
            FrameLayout frameLayout = this.f14445a;
            Object tag = frameLayout == c1578i ? frameLayout.getTag() : null;
            if (tag == null || ((Integer) tag).intValue() != -1) {
                return;
            }
            Log.d(((BaseFragmentV2) fragmentModeSelector).TAG, "mExternalModeTipLayout cancel by reset.", new Object[0]);
            fragmentModeSelector.Td(frameLayout, true);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(@NonNull Throwable th2) {
            Log.d(((BaseFragmentV2) FragmentModeSelector.this).TAG, "onError", new Object[0]);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(@NonNull Disposable disposable) {
            Log.d(((BaseFragmentV2) FragmentModeSelector.this).TAG, "onSubscribe", new Object[0]);
        }
    }

    public static boolean We(int i10, int i11) {
        boolean z4 = i11 == 4;
        if (i10 == 183 || i10 == 190) {
            boolean zBooleanValue = ((Boolean) g.a.f8386a.d(d.class).map(new C2675b(3)).orElse(Boolean.FALSE)).booleanValue();
            if ((Z3.a.i() || zBooleanValue) && !z4) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ void wc(FragmentModeSelector fragmentModeSelector) {
        if (fragmentModeSelector.f14440k.getAdapter() != null) {
            fragmentModeSelector.f14440k.getAdapter().notifyDataSetChanged();
        }
        int i10 = fragmentModeSelector.mCurrentMode;
        if (228 == i10) {
            fragmentModeSelector.Ih();
        } else if (fragmentModeSelector.b.v(i10)) {
            fragmentModeSelector.f14440k.f(fragmentModeSelector.mCurrentMode);
        }
    }

    @Override // V3.D0
    public final boolean C(MotionEvent motionEvent) {
        if (this.f14434c == null || ((Boolean) getCameraMainViewModel().c().map(new C0630u(1)).map(new H(26)).orElse(Boolean.FALSE)).booleanValue()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            return this.f14434c.p(motionEvent, true);
        }
        if (actionMasked == 1) {
            return this.f14434c.r(motionEvent, true);
        }
        if (actionMasked != 2) {
            return false;
        }
        return this.f14434c.q(motionEvent, true);
    }

    @Override // V3.D0
    public final boolean Dg() {
        DragLayout dragLayout;
        return h.B0() && (dragLayout = this.f14434c) != null && dragLayout.f16074n == 5;
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void E8(Z z4) {
    }

    @Override // V3.A0
    public final void Ga() {
        if (We(this.mCurrentMode, 2)) {
            InterfaceC1065d0.impl().ifPresent(new i(6));
        }
    }

    @Override // V3.D0
    public final boolean H3() {
        DragLayout dragLayout;
        return h.B0() && (dragLayout = this.f14434c) != null && dragLayout.f16074n == 2;
    }

    @Override // V3.InterfaceC1108z0
    public final void Ih() {
        if (h.B0()) {
            int curSelectMode = this.f14440k.getCurSelectMode();
            ub(this.b.v(curSelectMode) ? curSelectMode : 163, getString(R.string.fy_));
        } else if (h.C() == 0) {
            this.f14440k.f(163);
            ub(163, getString(R.string.fy_));
        }
        this.f14440k.i(this.mCurrentMode, false);
        Log.d(this.TAG, "resetToCommonMode: start : dragChild's VState: " + this.d.getVisibility() + " AlphaState: " + this.d.getAlpha(), new Object[0]);
    }

    @Override // V3.D0
    public final void J9() {
        DragLayout.getAnimationConfig().calDragLayoutHeight(getContext(), this.b.n().size());
        c1.impl().ifPresent(new C2621b(6));
        ModeSelectView modeSelectView = this.f14440k;
        if (modeSelectView != null) {
            modeSelectView.g(true);
        }
        DragLayout dragLayout = this.f14434c;
        if (dragLayout == null || dragLayout.f16074n != 5) {
            return;
        }
        Folme.useAt(dragLayout.getDragChildren()).state().setTo("child").to(new AnimState("child").add(ViewProperty.TRANSLATION_Y, -DragLayout.getAnimationConfig().getTotalDragDistance()), new AnimConfig().setEase(6, 500.0f).addListeners(new n(dragLayout)));
        DragLayout.g(new V1.p(18));
        dragLayout.setDragMode(true);
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final void L6(boolean z4) {
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            DragAnimationConfigCV.onDragStart(frameLayout, z4, false);
        }
    }

    @Override // V3.InterfaceC1108z0
    public final void N6(int i10) {
        this.f14440k.f(i10);
    }

    @Override // V3.A0
    public final void Oh(int i10, boolean z4) {
        int i11;
        if (i10 == 0 && ((i11 = this.mCurrentMode) == 164 || i11 == 224)) {
            return;
        }
        FrameLayout frameLayoutIe = ie();
        if (frameLayoutIe.getVisibility() == i10) {
            return;
        }
        Log.d(this.TAG, "setModeLayoutVisibility: " + i10 + ", isAnimator " + z4, new Object[0]);
        frameLayoutIe.setVisibility(i10);
        if (z4 && frameLayoutIe == this.f14439j) {
            if (A0.isVerType()) {
                e eVar = new e(frameLayoutIe);
                eVar.f5923j = 1.1f;
                eVar.f5924k = 1.0f;
                eVar.f5918g = new gd.i(frameLayoutIe, 2);
                eVar.f5916c = 400;
                eVar.f5925l = new Ui.g();
                Completable.create(eVar).subscribe();
            } else {
                e eVar2 = new e(frameLayoutIe);
                eVar2.f5921h = 1.1f;
                eVar2.f5922i = 1.0f;
                eVar2.f5918g = new W2(frameLayoutIe, 27);
                eVar2.f5916c = 400;
                eVar2.f5925l = new Ui.g();
                Completable.create(eVar2).subscribe();
            }
        }
        if (i10 != 0) {
            this.f14434c.f();
            this.f14440k.stopScroll();
            return;
        }
        r2(true);
        if (Z.a.g().f20609l) {
            int i12 = this.mCurrentMode;
            if (i12 == 163 || i12 == 171) {
                ModeSelectView modeSelectView = this.f14440k;
                boolean z7 = modeSelectView.f16426j;
                modeSelectView.f(i12);
                modeSelectView.i(i12, false);
            }
        }
    }

    @Override // V3.InterfaceC1108z0
    public final boolean S2() {
        DragLayout dragLayout = this.f14434c;
        if (dragLayout != null && !dragLayout.i() && !this.f14434c.h() && this.f14434c.f16074n != 5) {
            Log.w(this.TAG, "modeChanging: more mode popup is moving!", new Object[0]);
            return true;
        }
        ModeSelectView modeSelectView = this.f14440k;
        if (modeSelectView == null || modeSelectView.getScrollState() == 0) {
            return false;
        }
        Log.w(this.TAG, "modeChanging: mode selector is changing!", new Object[0]);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // V3.D0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Sf(boolean z4) {
        if (this.f14434c == null) {
            return false;
        }
        if (!z4) {
            if (Z.a.f().O()) {
                boolean z7 = C3593b.f29847h;
                boolean z10 = C3593b.C0436b.f29857a.e.Y6() && this.f14444o != null && o.i0(this.mCurrentMode) && this.f14444o.getIsBack() == 2;
                if (z10) {
                    DragAnimationConfigCV.onDragProgress((V9SuspendShutterButton) this.f14444o, 0, false, false);
                }
            }
        }
        return this.f14434c.t(z4);
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void T6(RunnableC0532a0 runnableC0532a0) {
    }

    public final void Td(View view, boolean z4) {
        String str = this.TAG;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getResources().getResourceEntryName(view.getId()));
        sb2.append(" set isVisibility = ");
        sb2.append(z4);
        Log.d(str, M.g(sb2, " alpha = ", z4 ? 1 : 0), new Object[0]);
        if (z4) {
            O.a.d(view);
        } else {
            b.e(view);
        }
    }

    @Override // V3.D0
    public final void U8() {
        c1.impl().ifPresent(new C2643b(2));
        DragLayout dragLayout = this.f14434c;
        if (dragLayout != null) {
            dragLayout.n();
        }
    }

    @Override // V3.D0
    public final void Y(InterfaceC3182c interfaceC3182c) {
        this.f14444o = interfaceC3182c;
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final void Z(int i10, boolean z4) {
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            DragAnimationConfigCV.onDragProgress(frameLayout, i10, z4, false);
        }
    }

    @Override // V3.A0
    public final void Z2(int i10) {
        ModeSelectView modeSelectView = this.f14440k;
        if (modeSelectView.f16426j) {
            return;
        }
        modeSelectView.f(i10);
        modeSelectView.i(i10, false);
    }

    @Override // V3.D0
    public final boolean c8() {
        DragLayout dragLayout = this.f14434c;
        if (dragLayout == null) {
            return false;
        }
        int i10 = dragLayout.f16074n;
        if (i10 == 3 || i10 == 2) {
            DragLayout.o(0.0f, -DragLayout.getAnimationConfig().getTotalDragDistance(), new i.d(dragLayout.f16065c));
            return true;
        }
        Log.w("DragLayout", "expand fail, state error. now state :" + dragLayout.f16074n, new Object[0]);
        return false;
    }

    @Override // V3.InterfaceC1062c
    public final void changeViewAccessibility(boolean z4) {
        if (isAdded() && ie() != null) {
            ie().setImportantForAccessibility(z4 ? 1 : 4);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void delayInflatingViews(View view) {
        super.delayInflatingViews(view);
        C1578i c1578i = (C1578i) inflateViewStub(view, R.id.bottom_external_mode_stub, R.id.bottom_external_mode);
        this.f14435f = c1578i;
        TextView textView = (TextView) c1578i.findViewById(R.id.bottom_external_mode_text);
        this.f14437h = textView;
        C2634a.g(textView);
        this.f14438i = (ImageView) this.f14435f.findViewById(R.id.bottom_external_mode_close);
        FrameLayout frameLayout = (FrameLayout) this.f14435f.findViewById(R.id.bottom_external_mode_capsule_layout);
        this.f14436g = frameLayout;
        frameLayout.setOnClickListener(this);
        rf();
        M.i.n(this.f14436g);
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // V3.A0
    public final void eh() {
        ModeSelectView modeSelectView = this.f14440k;
        if (modeSelectView != null) {
            modeSelectView.g(true);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 242;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final int getLayoutResourceId() {
        return MiThemeCompat.getImpl().getOperationTab().getFragmentModeSelectedLayout();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @androidx.annotation.NonNull
    public final String getLogTag() {
        return "FragmentModeSelector";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getPADLayoutResourceId() {
        return R.layout.ecg;
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void h7(boolean z4) {
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            if (z4) {
                frameLayout.setAlpha(0.0f);
                this.e.setVisibility(8);
            } else {
                frameLayout.setAlpha(1.0f);
                this.e.setVisibility(0);
            }
        }
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final boolean i8(int i10, int i11) {
        ModeSelectView modeSelectView = this.f14440k;
        if (modeSelectView == null || modeSelectView.getScrollState() == 0) {
            return Z3.a.e();
        }
        Log.w(this.TAG, "catch drag because mode selector is scrolling!", new Object[0]);
        return true;
    }

    public final FrameLayout ie() {
        C1578i c1578i = this.f14435f;
        if (c1578i == null || c1578i.getTag() == null || ((Integer) this.f14435f.getTag()).intValue() != 1) {
            EdgeHorizonScrollView edgeHorizonScrollView = this.f14439j;
            Log.d(this.TAG, "getTargetModeView mModeSelectRoot", new Object[0]);
            return edgeHorizonScrollView;
        }
        C1578i c1578i2 = this.f14435f;
        Log.d(this.TAG, "getTargetModeView mExternalModeTipLayout", new Object[0]);
        return c1578i2;
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final boolean ignoreAnimateElement(int i10, int i11, int i12, int i13) {
        return super.ignoreAnimateElement(i10, i11, i12, i13) || !We(i10, i12);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@androidx.annotation.NonNull View view) {
        this.f14433a = Z.a.f().M();
        this.b = (p) Z.a.f().v(p.class);
        this.f14434c = (DragLayout) view;
        this.d = (FrameLayout) view.findViewById(R.id.drag_layout_children);
        this.e = (FrameLayout) view.findViewById(R.id.mode_select_layout);
        this.f14439j = (EdgeHorizonScrollView) view.findViewById(R.id.mode_select_scrollview);
        ModeSelectView modeSelectView = (ModeSelectView) view.findViewById(R.id.mode_select_view);
        this.f14440k = modeSelectView;
        modeSelectView.setChangeColor(Y.a.f10219f.k());
        if (!this.b.v(this.mCurrentMode)) {
            Td(this.f14439j, false);
        }
        super.initView(view);
    }

    @Override // V3.D0
    public final boolean isExpanded() {
        DragLayout dragLayout;
        if (h.B0() && (dragLayout = this.f14434c) != null) {
            return dragLayout.h();
        }
        return false;
    }

    @Override // V3.A0
    public final boolean k3() {
        ModeSelectView modeSelectView = this.f14440k;
        if (modeSelectView == null) {
            return false;
        }
        return modeSelectView.f16426j;
    }

    public final boolean ke(int i10, String str, boolean z4) {
        f14432p.add(Integer.valueOf(c.b().f(1000, 8)));
        if (i10 == 166 && Z.a.f().K() && C3593b.C0436b.f29857a.X0()) {
            i10 = 176;
        }
        if (i10 == 205 && this.mCurrentMode != 188) {
            ((C2300b) Z.a.i().v(C2300b.class)).k(i10 == this.mCurrentMode);
        }
        v.j0();
        if (i10 == 167 && Z.a.a().g("pref_camera_from_pro_video_module", false)) {
            i10 = 180;
        }
        if (i10 == 184 && Z.a.f().g("pref_camera_from_mimoji_video_module", false)) {
            i10 = 203;
        }
        int i11 = this.mCurrentMode;
        if (i10 == i11) {
            Log.w(this.TAG, "The mode is not changed!", new Object[0]);
            return false;
        }
        if (i11 == 164) {
            Z.a.i().m("pref_pro_video_recording_simple", false);
        }
        if (i10 == 173 && Z.a.a().g("pref_camera_from_super_nigtht_video_module", false)) {
            i10 = C3299k.b() ? 173 : 214;
        }
        if (i10 == 162 && j.K()) {
            i10 = 169;
        }
        q qVar = ((C2784a.C0314a) Z.a.h()).b;
        if (i10 == 162 && j.S()) {
            i10 = 172;
        }
        Camera camera = (Camera) getContext();
        if (camera == null || camera.f11991m) {
            Log.w(this.TAG, "The activity is paused!", new Object[0]);
            return false;
        }
        J j10 = camera.Si().f18266i;
        if (j10 != null && j10.getCameraManager().i0() && j10.isDoingAction()) {
            Log.w(this.TAG, "The module is doing action!", new Object[0]);
            return false;
        }
        qVar.Y(i10);
        if (!z4) {
            C1439d.f().a();
        }
        StartControl needBlurAnimation = StartControl.create(i10).setResetType(8).setViewConfigType(2).setNeedBlurAnimation(true);
        if (camera.f12127x1 != null) {
            Log.w(camera.f12097W0, "change mode from ModeSelector, remove resume camera runnable.", new Object[0]);
            camera.f12015y0.removeCallbacks(camera.f12127x1);
        }
        camera.ac(needBlurAnimation);
        ModeSelectView modeSelectView = this.f14440k;
        if (modeSelectView != null) {
            modeSelectView.postDelayed(new Dd.c(9, this, str), 500L);
        }
        return true;
    }

    @Override // V3.D0
    public final boolean kf() {
        DragLayout dragLayout;
        if (h.B0() && (dragLayout = this.f14434c) != null) {
            return dragLayout.i();
        }
        return true;
    }

    @Override // V3.D0
    public final void lc() {
        DragLayout dragLayout = this.f14434c;
        if (dragLayout != null) {
            dragLayout.f();
        }
    }

    @Override // V3.D0
    public final void m4() {
        DragLayout.getAnimationConfig().calDragLayoutHeight(getContext(), this.b.n().size());
        c1.impl().ifPresent(new C2701c(5));
        ModeSelectView modeSelectView = this.f14440k;
        if (modeSelectView != null) {
            modeSelectView.g(true);
        }
        DragLayout dragLayout = this.f14434c;
        if (dragLayout != null) {
            dragLayout.s();
            this.f14434c.setDragMode(true);
        }
    }

    public final void mf(int i10, String str) {
        String str2 = this.TAG;
        StringBuilder sbG = f.g(i10, "onModeSelected mode = ", " mCurrentMode = ");
        sbG.append(this.mCurrentMode);
        Log.d(str2, sbG.toString(), new Object[0]);
        if (this.mCurrentMode == 180 && i10 == 167) {
            return;
        }
        if (i10 == 254) {
            G4.a.e("attr_enter_more_mode_type", "value_enter_more_mode_by_tab", "slide", "none");
        }
        ke(i10, str, true);
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final boolean na() {
        return true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        f14432p.clear();
        Log.d(this.TAG, "notifyAfterFrameAvailable: dragChild's VState: " + this.d.getVisibility() + " AlphaState: " + this.d.getAlpha() + " TransLationY: " + this.d.getTranslationY(), new Object[0]);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        int i12;
        super.notifyDataChanged(i10, i11);
        if (this.f14440k == null) {
            return;
        }
        boolean zM = Z.a.f().M();
        if (zM != this.f14433a) {
            this.f14433a = zM;
            this.f14440k.setItems(this.b.l());
            if (this.f14440k.getAdapter() != null) {
                this.f14440k.getAdapter().notifyDataSetChanged();
                this.f14440k.f(this.mCurrentMode);
            }
        }
        if (i10 == 5) {
            ((p) Z.a.f().v(p.class)).x(true);
        }
        p pVar = this.b;
        if (pVar.b) {
            pVar.b = false;
            this.f14440k.setItems(this.b.l());
            if (this.f14440k.getAdapter() != null) {
                this.f14440k.getAdapter().notifyDataSetChanged();
                this.f14440k.f(this.mCurrentMode);
            }
        }
        if (Z3.a.h() && ((i12 = this.mCurrentMode) == 183 || i12 == 190)) {
            Log.d(this.TAG, "onRecording dataChanged", new Object[0]);
        } else {
            r2(this.f14439j.getVisibility() == 0);
        }
        ModeSelectView modeSelectView = this.f14440k;
        modeSelectView.h(modeSelectView.b, new k(modeSelectView, 8));
        if (i10 == 4) {
            Y.a aVar = Y.a.f10219f;
            if (aVar.b) {
                this.f14440k.setChangeColor(aVar.k());
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        if (this.f14440k != null) {
            this.f14440k.setChangeColor(Y.a.f10219f.k() || C3290b.V());
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        this.f14440k.setChangeColor(Y.a.f10219f.k());
        ModeSelectView modeSelectView = this.f14440k;
        modeSelectView.h(modeSelectView.b, new k(modeSelectView, 8));
        MiThemeCompat.getImpl().getOperationTab().reInitViewBackground(this.f14436g, this.mCurrentMode, this.f14437h);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (!isEnableClick()) {
            Log.d(this.TAG, "onClick: disabled", new Object[0]);
            return;
        }
        if (((Boolean) getCameraMainViewModel().c().map(new C0630u(1)).map(new H(26)).orElse(Boolean.FALSE)).booleanValue()) {
            Log.w(this.TAG, "onClick: ignore click event, because module isn't ready", new Object[0]);
            return;
        }
        if (((Boolean) R0.impl().map(new C0627t1(27)).orElse(Boolean.TRUE)).booleanValue()) {
            Log.d(this.TAG, "onClick: is doing action", new Object[0]);
            return;
        }
        if (view.getId() == R.id.bottom_external_mode_capsule_layout) {
            LogU.i(this.TAG, String.format(Locale.ENGLISH, "onClick exit mode 0x%x", Integer.valueOf(this.mCurrentMode)));
            p pVar = (p) Z.a.f().v(p.class);
            int i10 = this.mCurrentMode;
            pVar.getClass();
            if (p.w(i10) || i10 == 219) {
                return;
            }
            Ih();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@androidx.annotation.NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        MiThemeCompat.getImpl().getOperationTab().reInitViewBackground(this.f14436g, this.mCurrentMode, this.f14437h);
        ModeSelectView modeSelectView = this.f14440k;
        if (modeSelectView != null) {
            modeSelectView.g(true);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f14440k.g(false);
        DragLayout dragLayout = this.f14434c;
        if (dragLayout != null) {
            dragLayout.s();
            r2(true);
            if (this.mCurrentMode != 183) {
                e1.impl().ifPresent(new C2831d(1));
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void onShot(X.h hVar) {
        if (this.mCurrentMode == 187) {
            return;
        }
        int iOrdinal = hVar.ordinal();
        InterfaceC1065d0.impl().ifPresent(new d2.f(this, iOrdinal != 0 ? (iOrdinal == 7 || iOrdinal == 4 || iOrdinal == 5) ? 20 : -1 : 21, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0129  */
    @Override // V3.InterfaceC1108z0
    @JacocoIgnore(ignore = false, key = "isSupportMimoji", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p1() {
        boolean z4;
        if (isVisible()) {
            Optional<U> map = InterfaceC1065d0.impl().map(new C3293e(1));
            Boolean bool = Boolean.FALSE;
            if (((Boolean) map.orElse(bool)).booleanValue()) {
                Log.w(this.TAG, "can't swipe cuz not visible", new Object[0]);
            } else if (((Boolean) g.a.f8386a.d(C0.class).map(new C2675b(4)).orElse(bool)).booleanValue()) {
                Log.w(this.TAG, "can't swipe cuz in edit mode", new Object[0]);
            } else {
                p pVar = this.b;
                if (pVar == null) {
                    Log.w(this.TAG, "can't swipe cuz module list is null", new Object[0]);
                } else if (pVar.v(this.mCurrentMode)) {
                    p pVar2 = this.b;
                    int i10 = this.mCurrentMode;
                    pVar2.getClass();
                    if (p.w(i10) || i10 == 219) {
                        Log.w(this.TAG, "can't swipe cuz micro film sub module", new Object[0]);
                    } else if (this.mCurrentMode == 226) {
                        Log.w(this.TAG, "can't swipe cuz friend display", new Object[0]);
                    } else {
                        InterfaceC1087o0 interfaceC1087o0A = InterfaceC1087o0.a();
                        z4 = true;
                        if ((interfaceC1087o0A == null || !interfaceC1087o0A.i3()) ? ((Boolean) InterfaceC1160a.impl().map(new H0(26)).orElse(bool)).booleanValue() : true) {
                            Log.w(this.TAG, "can't swipe cuz focus or zoom moving", new Object[0]);
                        } else if (Z3.a.i()) {
                            Log.w(this.TAG, "can't swipe cuz recording or paused", new Object[0]);
                        } else if (Z3.a.k()) {
                            Log.w(this.TAG, "can't swipe cuz saving", new Object[0]);
                        } else if (ie().getVisibility() != 0) {
                            Log.w(this.TAG, "can't swipe cuz target mode view not visible", new Object[0]);
                        } else if (((Boolean) InterfaceC1064d.impl().map(new e0.o(2)).orElse(bool)).booleanValue()) {
                            Log.w(this.TAG, "can't swipe cuz snap button downed", new Object[0]);
                        }
                    }
                } else {
                    Log.w(this.TAG, "can't swipe cuz not common mode", new Object[0]);
                }
            }
            z4 = false;
        }
        Optional<U> map2 = getCameraMainViewModel().c().map(new C0581k(1));
        if (map2.isPresent() && ((InterfaceC3314j) map2.get()).D() == 0) {
            Log.d(this.TAG, O.b("canSwipeChangeMode caz camera state stop. canSwipe = ", z4), new Object[0]);
            return z4;
        }
        if (!Z3.a.e()) {
            Log.d(this.TAG, O.b("canSwipeChangeMode: canSwipe = ", z4), new Object[0]);
            return z4;
        }
        Log.w(this.TAG, "canSwipeChangeMode: is null or doing action. mode = " + this.mCurrentMode, new Object[0]);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x007c A[SYNTHETIC] */
    @Override // V3.InterfaceC1108z0
    @SuppressLint({"RtlHardcoded"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p9(float f10) {
        int size;
        int i10;
        int i11;
        ModeSelectView modeSelectView;
        int iR;
        Optional<View> optionalA;
        byte b = f10 > 0.0f ? (byte) 3 : f10 < 0.0f ? (byte) 5 : (byte) -1;
        if (!p1()) {
            return false;
        }
        if ((this.f14440k.getLayoutManager() == null || !this.f14440k.getLayoutManager().canScrollVertically()) && b != -1) {
            if (I.b(getContext())) {
                if (b == 3) {
                    b = 8388613;
                } else if (b == 5) {
                    b = 8388611;
                }
                int iR2 = p.r(this.mCurrentMode);
                size = this.b.l().size();
                i10 = 0;
                while (true) {
                    if (i10 < size) {
                        i10 = 0;
                        break;
                    }
                    if (Integer.parseInt(this.b.getItems().get(i10).f12804p) == iR2) {
                        break;
                    }
                    i10++;
                }
                if (b == 8388611) {
                    if (b == 8388613 && i10 < size - 1) {
                        i10++;
                    }
                } else if (i10 > 0) {
                    i10--;
                }
                i11 = Integer.parseInt(this.b.getItems().get(i10).f12804p);
                if (ke(i11, getString(this.b.getItems().get(i10).f12799k), false) && this.b.v(i11)) {
                    modeSelectView = this.f14440k;
                    modeSelectView.getClass();
                    iR = p.r(i11);
                    if (modeSelectView.b != iR) {
                        modeSelectView.b = iR;
                        modeSelectView.f16421c = iR;
                    }
                    optionalA = modeSelectView.a(iR);
                    if (optionalA.isPresent()) {
                        int iD = modeSelectView.d(iR);
                        int iB = modeSelectView.b(modeSelectView.f16428l);
                        StringBuilder sbB = C0589l2.b(iD, iB, "smoothScrollPosition select pos = ", ", offset = ", ", mode = ");
                        sbB.append(iR);
                        Log.d("ModeSelectView", sbB.toString(), new Object[0]);
                        modeSelectView.e.scrollToPositionWithOffset(iD, iB);
                    } else {
                        Log.d("ModeSelectView", C0644w3.i("smoothScrollPosition  mode = ", iR), new Object[0]);
                        int[] iArrCalculateDistanceToFinalSnap = modeSelectView.f16422f.calculateDistanceToFinalSnap(modeSelectView.e, optionalA.get());
                        modeSelectView.smoothScrollBy(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1], new Ui.j(), 200);
                    }
                }
            } else {
                if (b != 3) {
                    if (b == 5) {
                    }
                }
                int iR22 = p.r(this.mCurrentMode);
                size = this.b.l().size();
                i10 = 0;
                while (true) {
                    if (i10 < size) {
                    }
                    i10++;
                }
                if (b == 8388611) {
                }
                i11 = Integer.parseInt(this.b.getItems().get(i10).f12804p);
                if (ke(i11, getString(this.b.getItems().get(i10).f12799k), false)) {
                    modeSelectView = this.f14440k;
                    modeSelectView.getClass();
                    iR = p.r(i11);
                    if (modeSelectView.b != iR) {
                    }
                    optionalA = modeSelectView.a(iR);
                    if (optionalA.isPresent()) {
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01e0, code lost:
    
        if (s0.C3290b.Z() != false) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0242  */
    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        byte b;
        ModeSelectView modeSelectView;
        p pVar;
        int i12;
        int iC;
        int i13 = 8;
        int i14 = 2;
        int i15 = this.mCurrentMode;
        int i16 = 4;
        boolean z4 = i11 == 4;
        ActivityBase activityBase = (ActivityBase) getContext();
        if (ignoreAnimateElement(this.mCurrentMode, i10, i11, activityBase != null ? activityBase.f11995o : 0)) {
            return;
        }
        super.provideAnimateElement(i10, list, i11);
        String str = this.TAG;
        StringBuilder sbB = C0589l2.b(i15, i10, "provideAnimateElement: lastMode = ", " newMode = ", ", resetType = ");
        sbB.append(i11);
        Log.d(str, sbB.toString(), new Object[0]);
        if (getContext() != null && (iC = h.C()) != this.f14441l) {
            this.f14441l = iC;
            if (this.f14440k.getAdapter() != null) {
                this.f14440k.getAdapter().notifyDataSetChanged();
            }
            Log.d(this.TAG, "switchModeSelectViewStyle f = " + this.b.l().size() + ", m = " + this.b.n().size(), new Object[0]);
        }
        ModeSelectView modeSelectView2 = this.f14440k;
        Y.a aVar = Y.a.f10219f;
        modeSelectView2.setChangeColor(aVar.k());
        MiThemeCompat.getImpl().getOperationTab().reInitViewBackground(this.f14436g, this.mCurrentMode, this.f14437h);
        int i17 = this.mCurrentMode;
        if (i15 == 228 && i17 != i15 && !Z.a.f().g("pref_camera_first_polaroid_mode_shown_key", false)) {
            ImagePrinterManger.f13154a.getClass();
            if (ImagePrinterManger.c()) {
                Log.d(this.TAG, "checkPolaroidTip: ", new Object[0]);
                c1.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.g(this, 9));
                q qVarF = Z.a.f();
                qVarF.f();
                qVarF.m("pref_camera_first_polaroid_mode_shown_key", true);
                qVarF.b();
            }
        }
        if (!d3.k.d() && h.B0() && i10 != p.s(i10)) {
            m.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.d(10));
        }
        Optional<U> map = InterfaceC1065d0.impl().map(new C0729t1(this, i14));
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
        if ((i10 == 183 || this.mCurrentMode == 190) && !z4 && !zBooleanValue) {
            Log.w(this.TAG, "provideAnimateElement: mi live running state is paused", new Object[0]);
            return;
        }
        if (i10 == 164) {
            Td(ie(), false);
            if (h.B0()) {
                r2(false);
            }
        } else if (i10 != 171) {
            if (i10 == 190) {
                LiveMasterProcessing liveMasterProcessing = (LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class);
                C2190c c2190c = (C2190c) Z.a.g().v(C2190c.class);
                List<d0.k> listA = c2190c.a(((ActivityBase) getActivity()).hashCode());
                if (((listA != null && !listA.isEmpty()) || liveMasterProcessing.isInWorkSpaceRecording()) && !c2190c.b) {
                    Td(this.f14435f, false);
                }
            } else if (i10 != 219) {
                if (i10 != 224) {
                    if (i10 != 226) {
                        if (i10 == 254) {
                            if (((Boolean) g.a.f8386a.d(C0.class).map(new C2675b(i16)).orElse(bool)).booleanValue()) {
                                FrameLayout frameLayoutIe = ie();
                                ie().setVisibility(4);
                                Log.d(this.TAG, getResources().getResourceEntryName(frameLayoutIe.getId()) + " set isVisibility = false", new Object[0]);
                            }
                        } else if (i10 == 203) {
                            b = ((Tc.v) Z.a.d().a(Tc.v.class)).c() ? (byte) -1 : (byte) 1;
                        } else {
                            if (i10 != 204) {
                                switch (i10) {
                                }
                            } else {
                                boolean z7 = C3593b.f29847h;
                                C3593b.C0436b.f29857a.n0();
                            }
                        }
                    }
                }
            }
        } else if (((Boolean) L.impl().map(new H(27)).orElse(bool)).booleanValue()) {
        }
        if (i11 == 16 && !h.k1()) {
            b = -1;
        }
        if (i11 == 64) {
            b = -1;
        }
        if (b == 1) {
            FrameLayout frameLayout = this.e;
            if (frameLayout != null) {
                frameLayout.setImportantForAccessibility(1);
            }
            if (!this.b.v(i10) || p.w(i10)) {
                Log.d(this.TAG, "to more mode", new Object[0]);
                Td(this.f14439j, false);
                this.f14434c.f();
                if (this.f14435f == null || this.f14437h == null || (pVar = (p) Z.a.f().v(p.class)) == null) {
                    return;
                }
                String strK = pVar.k(i10, true);
                if (TextUtils.isEmpty(strK)) {
                    this.f14435f.setTag(-1);
                    Td(this.f14435f, false);
                } else {
                    boolean zW = p.w(i10);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14437h.getLayoutParams();
                    FrameLayout frameLayout2 = this.f14436g;
                    StringBuilder sbI = H2.i(strK, ab.b);
                    sbI.append(getString(R.string.ere));
                    frameLayout2.setContentDescription(sbI.toString());
                    if (zW) {
                        this.f14437h.setTextColor(Y.d.f10231c.a(R.color.mode_selected_color, aVar.k()));
                        this.f14436g.setBackground(null);
                        this.f14438i.setVisibility(8);
                        layoutParams.setMarginEnd((int) getResources().getDimension(R.dimen.cvh));
                        this.f14436g.setPaddingRelative(0, 0, 0, 0);
                        this.f14436g.setContentDescription(strK);
                    } else if (C3593b.C0436b.f29857a.e.Q3()) {
                        this.f14436g.setPaddingRelative(0, 0, (int) getResources().getDimension(R.dimen.cvg), 0);
                        this.f14437h.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                        this.f14438i.setVisibility(0);
                        layoutParams.setMarginEnd((int) getResources().getDimension(R.dimen.cvc));
                    }
                    this.f14437h.setLayoutParams(layoutParams);
                    this.f14437h.setText(strK);
                    C1578i c1578i = this.f14435f;
                    StringBuilder sbI2 = H2.i(strK, ab.b);
                    sbI2.append(getString(R.string.ere));
                    c1578i.setContentDescription(sbI2.toString());
                    Object tag = this.f14435f.getTag();
                    if (list == null || tag == null || ((Integer) tag).intValue() == 1) {
                        i12 = 1;
                        Td(this.f14435f, true);
                    } else {
                        O.d dVar = new O.d(this.f14438i);
                        dVar.f5920h = -90;
                        dVar.d = new Ui.j();
                        dVar.f5916c = LongExposureModule.NEXT_UPDATE_DELAY;
                        list.add(Completable.create(dVar));
                        this.f14435f.start();
                        i12 = 1;
                    }
                    this.f14435f.setTag(Integer.valueOf(i12));
                }
            } else {
                Log.d(this.TAG, "to common mode", new Object[0]);
                C1578i c1578i2 = this.f14435f;
                if (c1578i2 != null) {
                    Td(c1578i2, false);
                    this.f14435f.setTag(-1);
                }
                Td(this.f14439j, true);
                this.f14440k.setEnabled(true);
                ModeSelectView modeSelectView3 = this.f14440k;
                modeSelectView3.h(modeSelectView3.b, new k(modeSelectView3, i13));
                r2(true);
                DragLayout dragLayout = this.f14434c;
                if (dragLayout != null) {
                    dragLayout.s();
                }
            }
            if (z4) {
                InterfaceC1065d0.impl().ifPresent(new C2288A(4));
                if (ie().getVisibility() != 0) {
                    s0(true);
                }
                if (this.f14440k.getAdapter() != null) {
                    this.f14440k.getAdapter().notifyDataSetChanged();
                }
                this.f14440k.f(i10);
            }
            if (i11 == 2) {
                this.f14440k.f(i10);
            }
        } else {
            FrameLayout frameLayout3 = this.e;
            if (frameLayout3 != null) {
                frameLayout3.setImportantForAccessibility(2);
            }
        }
        if ((i15 != 182 && i15 != 229) || i10 == i15 || (modeSelectView = this.f14440k) == null) {
            return;
        }
        modeSelectView.f(i10);
    }

    @Override // V3.InterfaceC1108z0
    @SuppressLint({"NotifyDataSetChanged"})
    public final void qi() {
        this.f14440k.setItems(this.b.l());
        if (this.f14440k.getAdapter() != null) {
            this.f14440k.getAdapter().notifyDataSetChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0108  */
    @Override // V3.D0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r2(boolean z4) {
        int i10;
        if (isAdded()) {
            DragLayout.getAnimationConfig().calDragLayoutHeight(getContext(), this.b.n().size());
            if (!A0.isVerType()) {
                ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).height = C3290b.i() + ((int) DragLayout.getAnimationConfig().getMaxDragDistance());
            }
            int iC = h.C();
            Log.d(this.TAG, "switchMoreMode open: " + z4 + ", type: " + iC + ", mCurrentMode: " + this.mCurrentMode, new Object[0]);
            if (iC != 1 || Z.a.f().M() || C1116f.l(Z.a.f().f21575t) || !this.b.v(this.mCurrentMode)) {
                FragmentMoreModePopup fragmentMoreModePopup = this.f14442m;
                if (fragmentMoreModePopup != null && fragmentMoreModePopup.isAdded()) {
                    u.c(getChildFragmentManager(), this.f14442m.getFragmentTag());
                    this.f14442m.unRegisterProtocol();
                }
                this.f14434c.f();
            } else {
                p pVar = this.b;
                int i11 = this.mCurrentMode;
                pVar.getClass();
                if (!p.w(i11) && i11 != 219 && (i10 = this.mCurrentMode) != 226 && i10 != 182 && z4) {
                    if (this.f14442m == null) {
                        FragmentMoreModePopup fragmentMoreModePopup2 = (FragmentMoreModePopup) getParentFragmentManager().getFragmentFactory().instantiate(getContext().getClassLoader(), FragmentMoreModePopup.class.getName());
                        this.f14442m = fragmentMoreModePopup2;
                        fragmentMoreModePopup2.setContainerType(getContainerType());
                    }
                    if (!this.f14442m.isAdded()) {
                        this.f14442m.registerProtocol();
                        FragmentManager childFragmentManager = getChildFragmentManager();
                        FragmentMoreModePopup fragmentMoreModePopup3 = this.f14442m;
                        u.b(childFragmentManager, R.id.popup_more_mode_layout, fragmentMoreModePopup3, fragmentMoreModePopup3.getFragmentTag());
                        DragLayout dragLayout = this.f14434c;
                        dragLayout.f16064a = (AbstractC1567a) dragLayout.findViewById(R.id.drag_bar);
                    }
                    Log.d(this.TAG, "popup more mode.", new Object[0]);
                    this.f14434c.setDragMode(true);
                }
            }
            if (iC != 1) {
                this.f14442m = null;
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        g gVar = (g) fVar;
        gVar.a(A0.class, this);
        gVar.a(InterfaceC1108z0.class, this);
        gVar.a(D0.class, this);
        InterfaceC2632a.P3(this.TAG, this);
    }

    public final void rf() {
        if (this.f14439j == null || this.f14435f == null || this.f14434c == null || this.d == null || C3290b.S() || C3290b.L()) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f14434c.findViewById(R.id.bottom_external_mode_layout);
        this.f14443n = frameLayout;
        if (frameLayout == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        layoutParams.gravity = 3;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        if (C3290b.N()) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f14439j.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = layoutParams3.height + layoutParams3.topMargin;
            layoutParams.topMargin = ((FrameLayout.LayoutParams) this.d.getLayoutParams()).topMargin;
            layoutParams2.gravity = 17;
        } else if (C3290b.U()) {
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = 81;
            layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d5j);
        } else if (C3290b.P()) {
            layoutParams.width = C3290b.l();
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = 81;
            layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.c25) + C3290b.i();
        }
        this.f14443n.requestLayout();
        this.f14435f.setLayoutParams(layoutParams2);
    }

    @Override // V3.InterfaceC1108z0
    @SuppressLint({"NotifyDataSetChanged"})
    public final void rg(boolean z4) {
        if (z4) {
            this.f14440k.setItems(this.b.l());
            if (this.f14440k.getAdapter() != null) {
                this.f14440k.getAdapter().notifyDataSetChanged();
            }
        }
        if (((Boolean) R0.impl().map(new C0627t1(27)).orElse(Boolean.TRUE)).booleanValue()) {
            return;
        }
        ub(228, getResources().getString(R.string.fyo));
    }

    @Override // V3.A0
    public final void s0(boolean z4) {
        if (isAdded()) {
            Log.d(this.TAG, O.b("switchModeOrExternalTipLayout: ", z4), new Object[0]);
            FrameLayout frameLayoutIe = ie();
            if (!z4) {
                if (frameLayoutIe == this.f14439j) {
                    this.f14434c.f();
                }
                Td(frameLayoutIe, false);
                return;
            }
            if (frameLayoutIe == this.f14439j) {
                r2(true);
            } else if (!this.f14435f.getAnimatorEnd().booleanValue()) {
                return;
            }
            if (frameLayoutIe.getVisibility() == 0 && frameLayoutIe.getAlpha() == 1.0f) {
                return;
            }
            Completable.create(new O.a(frameLayoutIe)).subscribe(new a(frameLayoutIe));
        }
    }

    @Override // V3.InterfaceC1108z0
    @SuppressLint({"NotifyDataSetChanged"})
    public final void t6() {
        l.u(CameraSchedulers.sMainThreadScheduler, new com.google.android.material.search.k(this, 14));
    }

    @Override // V3.InterfaceC1108z0
    public final void ub(int i10, String str) {
        if (ke(i10, str, false) && this.b.v(i10)) {
            this.f14440k.f(i10);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        g gVar = (g) fVar;
        gVar.b(A0.class, this);
        gVar.b(InterfaceC1108z0.class, this);
        gVar.b(D0.class, this);
        InterfaceC2632a.cg(this.TAG, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4LaptopMode(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams.gravity = 53;
        layoutParams.width = (int) ((C3294f.f28101g - ((C3294f.f28100f / 2.0f) * 1.7777777f)) / 2.0f);
        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.bon);
        layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.bom) + C3290b.l();
        layoutParams.topMargin = C3290b.G() + (((C3290b.g(2).height() - C3290b.G()) - layoutParams.height) / 2);
        layoutParams.rightMargin = 0;
        this.d.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -1;
        layoutParams2.bottomMargin = 0;
        layoutParams2.setMarginStart(0);
        layoutParams2.setMarginEnd(0);
        this.e.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f14439j.getLayoutParams();
        layoutParams3.width = -2;
        layoutParams3.height = -1;
        layoutParams3.topMargin = 0;
        this.f14439j.setLayoutParams(layoutParams3);
        this.f14439j.setEdgeFlags(10);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        DragLayout.getAnimationConfig().calDragLayoutHeight(getContext(), this.b.n().size());
        ((FrameLayout.LayoutParams) view.getLayoutParams()).height = -1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.width = -1;
        layoutParams.height = C3290b.n().b.J() + ((int) DragLayout.getAnimationConfig().getMaxDragDistance());
        layoutParams.topMargin = C3290b.s();
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = 0;
        this.d.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -2;
        layoutParams2.bottomMargin = C3290b.j();
        layoutParams2.setMarginStart(C3290b.n().b.F());
        layoutParams2.setMarginEnd(C3290b.n().b.k());
        this.e.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f14440k.getLayoutParams();
        layoutParams3.width = -2;
        layoutParams3.height = -1;
        this.f14440k.setLayoutParams(layoutParams3);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f14439j.getLayoutParams();
        layoutParams4.width = C3290b.n().b.h(getContext());
        layoutParams4.height = C3290b.w();
        this.f14439j.setLayoutParams(layoutParams4);
        if (this.f14434c.h()) {
            this.d.setTranslationY(-DragLayout.getAnimationConfig().getTotalDragDistance());
            DragLayout dragLayout = this.f14434c;
            dragLayout.f16077q = dragLayout.getDragChildren().getTranslationY();
        }
        this.f14439j.setEdgeFlags(5);
        rf();
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c() && iB != this.mCurrentMode) {
            this.mCurrentMode = iB;
            Log.w(this.TAG, "updateView: mCurrentMode error!", new Object[0]);
        }
        ModeSelectView modeSelectView = this.f14440k;
        p pVar = this.b;
        int i10 = this.mCurrentMode;
        int iH = C3290b.n().b.h(getContext());
        modeSelectView.f16423g = this;
        modeSelectView.f16420a = pVar.l();
        StringBuilder sbG = f.g(i10, "init: curMode = ", " mItems = ");
        sbG.append(modeSelectView.f16420a);
        Log.d("ModeSelectView", sbG.toString(), new Object[0]);
        int iR = p.r(i10);
        modeSelectView.b = iR;
        modeSelectView.f16421c = iR;
        modeSelectView.f16428l = iH;
        modeSelectView.f16429m = modeSelectView.getResources().getDimensionPixelSize(R.dimen.cuw);
        modeSelectView.setAdapter(null);
        ModeSelectView.ModeSelectAdapter<ModeSelectView.ModeSelectViewHolder> modeSelectAdapter = modeSelectView.new ModeSelectAdapter<>();
        modeSelectView.d = modeSelectAdapter;
        modeSelectView.setAdapter(modeSelectAdapter);
        if (modeSelectView.e == null) {
            modeSelectView.e = new ModeSelectView.ModeLayoutManager(modeSelectView.getContext());
        }
        if (ModeSelectView.e()) {
            modeSelectView.e.setOrientation(1);
            modeSelectView.setLayoutDirection(1);
        } else {
            modeSelectView.e.setOrientation(0);
            modeSelectView.setLayoutDirection(I.b(modeSelectView.getContext()) ? 1 : 0);
        }
        modeSelectView.setLayoutManager(modeSelectView.e);
        if (modeSelectView.f16422f == null) {
            ModeSelectView.ModeSnapHelper modeSnapHelper = modeSelectView.new ModeSnapHelper();
            modeSelectView.f16422f = modeSnapHelper;
            modeSnapHelper.attachToRecyclerView(modeSelectView);
        }
        modeSelectView.f16424h = false;
        modeSelectView.getViewTreeObserver().addOnGlobalLayoutListener(modeSelectView);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Flip(view, bundle, z4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (!z4) {
            layoutParams.height = -1;
        } else {
            layoutParams.height = C3290b.w() + C3290b.s();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        TextView textView;
        super.updateView4Pad(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        FrameLayout.LayoutParams layoutParamsA = C1056g.a(getContext(), C3290b.e() ? 2 : 4, C3294f.f28108n);
        layoutParams.width = -2;
        layoutParams.height = C3290b.w();
        layoutParams.rightMargin = layoutParamsA.rightMargin;
        if (C3294f.f28108n) {
            layoutParams.gravity = 53;
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.bp0) + (C3294f.f28100f / 2);
            int i10 = C3294f.f28100f - C3294f.i();
            int i11 = layoutParams.topMargin;
            if (layoutParams.height + i11 > i10) {
                layoutParams.height = i10 - i11;
            }
            layoutParams.bottomMargin = 0;
        } else {
            layoutParams.gravity = 85;
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.boz);
        }
        this.d.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        layoutParams2.bottomMargin = 0;
        layoutParams2.setMarginStart(getResources().getDimensionPixelOffset(R.dimen.d5l));
        layoutParams2.setMarginEnd(0);
        this.e.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f14439j.getLayoutParams();
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        layoutParams3.topMargin = 0;
        this.f14439j.setLayoutParams(layoutParams3);
        this.f14439j.setEdgeFlags(10);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f14440k.getLayoutParams();
        layoutParams4.width = -2;
        layoutParams4.height = -2;
        this.f14440k.setLayoutParams(layoutParams4);
        this.f14440k.setMinimumWidth(layoutParamsA.width);
        ModeSelectView modeSelectView = this.f14440k;
        String itemText = modeSelectView.getItemText(modeSelectView.d(163));
        Optional<View> optionalA = modeSelectView.a(163);
        int dimensionPixelSize = (!optionalA.isPresent() || (textView = (TextView) optionalA.get().findViewById(R.id.mode_select_item)) == null) ? modeSelectView.getResources().getDimensionPixelSize(R.dimen.cva) * itemText.length() : (int) textView.getPaint().measureText(itemText);
        int i12 = layoutParamsA.width;
        if (i12 > dimensionPixelSize) {
            this.f14440k.setPadding(0, 0, (i12 - dimensionPixelSize) / 2, 0);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4SecondScreen(View view, @Nullable Bundle bundle) {
        super.updateView4SecondScreen(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = C3290b.n().b.J() + ((int) DragLayout.getAnimationConfig().getMaxDragDistance());
        layoutParams.topMargin = C3290b.s();
        this.d.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -2;
        int i10 = C3290b.p(1).left;
        int i11 = C3294f.f28101g - C3290b.p(1).right;
        boolean zB = I.b(view.getContext());
        layoutParams2.setMarginStart(zB ? i11 : i10);
        if (!zB) {
            i10 = i11;
        }
        layoutParams2.setMarginEnd(i10);
        this.e.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f14440k.getLayoutParams();
        layoutParams3.height = getResources().getDimensionPixelSize(R.dimen.cv8);
        layoutParams3.gravity = 80;
        layoutParams3.bottomMargin = 0;
        this.f14440k.setLayoutParams(layoutParams3);
        this.f14439j.setEdgeFlags(5);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Simple(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Simple(view, bundle, z4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = C3290b.n().b.J() + ((int) DragLayout.getAnimationConfig().getMaxDragDistance());
        layoutParams.topMargin = C3290b.s();
        this.d.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -2;
        int iF = C3290b.n().b.F();
        int iK = C3290b.n().b.k();
        boolean zB = I.b(view.getContext());
        layoutParams2.setMarginStart(zB ? iK : iF);
        if (!zB) {
            iF = iK;
        }
        layoutParams2.setMarginEnd(iF);
        this.e.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f14440k.getLayoutParams();
        layoutParams3.height = getResources().getDimensionPixelSize(R.dimen.cv8);
        layoutParams3.gravity = 80;
        layoutParams3.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bpc);
        this.f14440k.setLayoutParams(layoutParams3);
        this.f14439j.setEdgeFlags(5);
    }
}
