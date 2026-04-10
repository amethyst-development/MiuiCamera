package com.android.camera.features.mode.cosmeticmirror.ui;

import A.C0564g2;
import A.C0644w3;
import A3.S;
import A3.m2;
import M.i;
import P5.C0998h;
import V3.B;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.Y;
import V3.c1;
import X1.k;
import X3.f;
import Xb.I;
import Y.a;
import Y.d;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Range;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentTransaction;
import b0.D;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.features.mode.capture.A;
import com.android.camera.features.mode.capture.p;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenu1;
import com.android.camera.fragment.softlight.FragmentSoftlight;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.ui.SeekBarCompat;
import com.android.camera.ui.ViewOnClickListenerC1579j;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.dualcam.mode.g;
import f0.C2320w;
import f0.f0;
import h1.InterfaceC2673a;
import hd.C2701c;
import i1.e;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import miuix.animation.Folme;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCosmeticMirror extends BaseFragment implements InterfaceC2673a, Y, Consumer<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f13110a;
    public ViewGroup b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ZoomSeekBarCompat f13111c;
    public Disposable d;
    public FlowableEmitter<Integer> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f13113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f13114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageView f13115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f13116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ViewGroup f13117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ViewGroup f13118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FragmentSoftlight f13119m;

    public static void Ac(FragmentCosmeticMirror fragmentCosmeticMirror, D d) {
        fragmentCosmeticMirror.getClass();
        boolean zH = a.f10219f.h();
        int iA = d.f10231c.a(R.color.vector_picker_cv, true);
        ImageView imageView = fragmentCosmeticMirror.f13115i;
        if (imageView != null) {
            imageView.setColorFilter(a.e(iA, !zH));
        }
        ImageView imageView2 = fragmentCosmeticMirror.f13113g;
        if (imageView2 != null) {
            imageView2.setColorFilter(a.e(iA, !zH));
            fragmentCosmeticMirror.f13113g.setBackgroundResource(We());
        }
        if (fragmentCosmeticMirror.f13114h != null) {
            fragmentCosmeticMirror.f13114h.setColorFilter(a.e(d.z(fragmentCosmeticMirror.mCurrentMode) ? o.x() : d.f10231c.a(R.color.vector_picker_cv, true), !zH));
        }
    }

    public static /* synthetic */ void Gd(FragmentCosmeticMirror fragmentCosmeticMirror) {
        fragmentCosmeticMirror.getClass();
        B.impl().ifPresent(new p(28));
        LogU.i(fragmentCosmeticMirror.TAG, "flat selfie clicked!");
    }

    @DrawableRes
    public static int We() {
        return (!C3290b.L() || a.f10219f.b) ? R.drawable.bg_panle_entrance : R.drawable.bg_panle_entrance_selected_mm;
    }

    public static void Zc(FragmentCosmeticMirror fragmentCosmeticMirror, B b) {
        fragmentCosmeticMirror.getClass();
        D d = (D) Z.a.a().v(D.class);
        String componentValue = d.getComponentValue(fragmentCosmeticMirror.mCurrentMode);
        String strN = d.n(fragmentCosmeticMirror.mCurrentMode);
        a aVar = a.f10219f;
        int i10 = fragmentCosmeticMirror.mCurrentMode;
        aVar.getClass();
        a.n(i10, false, false, false, false);
        b.Nh(componentValue, strN, false);
        if (fragmentCosmeticMirror.f13114h != null) {
            Z.a.a().t(D.class).ifPresent(new g(fragmentCosmeticMirror, 7));
        }
        LogU.i(fragmentCosmeticMirror.TAG, "flash mode is switched to " + strN);
    }

    public static void ud(FragmentCosmeticMirror fragmentCosmeticMirror, D d) {
        fragmentCosmeticMirror.f13114h.setImageResource(d.v(fragmentCosmeticMirror.mCurrentMode));
        fragmentCosmeticMirror.f13114h.setColorFilter(a.c(d.z(fragmentCosmeticMirror.mCurrentMode) ? o.x() : d.f10231c.a(R.color.vector_picker_cv, true), true));
        fragmentCosmeticMirror.f13114h.setContentDescription(fragmentCosmeticMirror.getString(d.w(fragmentCosmeticMirror.mCurrentMode)));
    }

    public static void wc(FragmentCosmeticMirror fragmentCosmeticMirror, View view) {
        LogU.i(fragmentCosmeticMirror.TAG, "onScreenshotClick: " + fragmentCosmeticMirror.getResources().getResourceEntryName(view.getId()));
        InterfaceC1088p.impl().ifPresent(new C2701c(1));
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjustSetting", type = 2)
    public final void Af(int i10) {
        if (C0998h.T1() && this.f13116j != null) {
            Resources resources = getResources();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13116j.getLayoutParams();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bjz);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.bk0);
            int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.bjx);
            if (i10 % 180 == 0) {
                layoutParams.setMarginStart(0);
                layoutParams.topMargin = dimensionPixelSize2;
            } else {
                if (i10 != 90) {
                    dimensionPixelSize = -dimensionPixelSize;
                }
                layoutParams.setMarginStart(dimensionPixelSize);
                layoutParams.topMargin = dimensionPixelSize3;
            }
            this.f13116j.setLayoutParams(layoutParams);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjustSetting", type = 2)
    public final void Cf() {
        if (this.f13118l == null) {
            return;
        }
        FragmentSoftlight fragmentSoftlight = this.f13119m;
        if (fragmentSoftlight != null) {
            if (fragmentSoftlight.isShowing()) {
                ie();
                this.f13113g.setVisibility(0);
                this.f13118l.setVisibility(8);
                this.f13119m.dismiss(2, 6);
            } else {
                G4.a.f("click_torch_menu", null, null, "none");
                this.f13119m.show();
                this.f13116j.setVisibility(8);
                this.f13113g.setVisibility(8);
                this.f13118l.setVisibility(0);
            }
            Yf(getDegree(), false);
            return;
        }
        int i10 = ((C3290b.i() - ((int) getResources().getDimension(R.dimen.cuz))) - C3290b.p(3).bottom) + C3290b.p(1).bottom;
        FragmentSoftlight fragmentSoftlight2 = new FragmentSoftlight();
        this.f13119m = fragmentSoftlight2;
        fragmentSoftlight2.setContainerType(getContainerType());
        this.f13119m.registerProtocol();
        FragmentBottomMenu1 fragmentBottomMenu1 = new FragmentBottomMenu1(new C0564g2(this, 7));
        fragmentBottomMenu1.Ac(((f0) Z.a.i().v(f0.class)).f21835a, SessionDescription.SUPPORTED_SDP_VERSION, f.class);
        FragmentTransaction fragmentTransactionBeginTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.softlight_setting_menu, fragmentBottomMenu1);
        fragmentTransactionBeginTransaction.replace(R.id.softlight_setting_view, this.f13119m);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        float f10 = i10;
        this.f13117k.setTranslationY(f10);
        this.f13118l.setTranslationY(f10);
        this.f13116j.setVisibility(8);
        this.f13113g.setVisibility(8);
        Yf(getDegree(), true);
    }

    @Override // h1.InterfaceC2673a
    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjustSetting", type = 2)
    public final void T3(boolean z4) {
        ImageView imageView = this.f13116j;
        if (imageView != null) {
            imageView.setVisibility(z4 ? 0 : 8);
            this.f13113g.setVisibility(0);
            if (this.f13119m != null) {
                this.f13118l.setVisibility(8);
                this.f13119m.dismiss(2, 6);
            }
        }
        Yf(getDegree(), false);
    }

    public final void Yf(int i10, boolean z4) {
        FragmentSoftlight fragmentSoftlight = this.f13119m;
        this.f13111c.setVisibility((fragmentSoftlight == null || !(fragmentSoftlight.isShowing() || z4) || i10 % 180 == 0) ? 0 : 8);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // io.reactivex.functions.Consumer
    public final /* bridge */ /* synthetic */ void accept(@NonNull Integer num) throws Exception {
    }

    @Override // V3.InterfaceC1062c
    public final void changeViewAccessibility(boolean z4) {
        View view;
        if (isAdded() && (view = this.f13110a) != null) {
            view.setImportantForAccessibility(z4 ? 1 : 4);
        }
    }

    @Override // h1.InterfaceC2673a
    public final void g7(float f10) {
        ZoomSeekBarCompat zoomSeekBarCompat = this.f13111c;
        if (zoomSeekBarCompat != null) {
            zoomSeekBarCompat.setProgress(ke(f10));
            v.t0(this.mCurrentMode, true);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 268435445;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e_q;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentCosmeticMirror";
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjustSetting", type = 2)
    public final void ie() {
        D d;
        if (this.f13116j == null || (d = (D) Z.a.a().v(D.class)) == null) {
            return;
        }
        if ("107".equals(d.getComponentValue(this.mCurrentMode))) {
            this.f13116j.setVisibility(0);
        } else {
            this.f13116j.setVisibility(8);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        int i10 = 1;
        super.initView(view);
        this.f13110a = view;
        this.b = (ViewGroup) view.findViewById(R.id.view_container);
        this.f13111c = (ZoomSeekBarCompat) view.findViewById(R.id.zoom_adjust_seekbar);
        this.f13113g = (ImageView) view.findViewById(R.id.cosmetic_mirror_screenshot);
        animateViews(1, false, (View) this.f13111c);
        if (this.d == null) {
            this.f13111c.setNeedShadow(false);
            this.f13111c.setChangeColor(a.f10219f.h());
            this.d = Flowable.create(new m2(this), BackpressureStrategy.DROP).observeOn(CameraSchedulers.sCameraSetupScheduler).onBackpressureDrop(new S(2)).subscribe(this);
            this.f13111c.setMax(100);
            this.f13111c.setProgress(ke(h.J(this.mCurrentMode)));
            this.f13111c.setProgressDrawable(ResourcesCompat.getDrawable(getResources(), R.drawable.seekbar_style, null));
            this.f13111c.setOnSeekBarChangeListener(new e(this));
        }
        this.f13113g.setImageResource(R.drawable.ic_cosmetic_mirror_screenshot_mm);
        a aVar = a.f10219f;
        this.f13113g.setColorFilter(a.e(d.f10231c.a(R.color.vector_picker_cv, true), !aVar.h()));
        this.f13113g.setBackgroundResource(We());
        this.f13113g.setOnClickListener(new J2.a(this, 4));
        if (C3294f.t()) {
            this.f13113g.setRotation(getDegree());
        }
        i.j(0.98f, this.f13113g);
        if (this.f13113g.getVisibility() != 0) {
            Completable.create(new O.a(this.f13113g)).subscribe();
        }
        mf();
        if (C3294f.t()) {
            ImageView imageView = (ImageView) this.f13110a.findViewById(R.id.cosmetic_mirror_flash_halo_switcher);
            this.f13114h = imageView;
            if (imageView != null) {
                Z.a.a().t(D.class).ifPresent(new g(this, 7));
            }
            this.f13114h.setOnClickListener(new H1.f(this, 5));
            this.f13114h.setRotation(getDegree());
            i.j(0.98f, this.f13114h);
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G()) {
            ImageView imageView2 = (ImageView) this.f13110a.findViewById(R.id.cosmetic_mirror_flat_selfie_switcher);
            this.f13115i = imageView2;
            imageView2.setImageResource(R.drawable.ic_vector_enter_flat_selfie);
            this.f13115i.setColorFilter(a.e(d.f10231c.a(R.color.vector_picker_cv, true), !aVar.h()));
            this.f13115i.setOnClickListener(new ViewOnClickListenerC1579j(this, i10));
            this.f13115i.setRotation(getDegree());
            i.j(0.98f, this.f13115i);
        }
    }

    public final int ke(final float f10) {
        return ((Integer) getBaseModule().map(new Function() { // from class: i1.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                FragmentCosmeticMirror fragmentCosmeticMirror = this.f22564a;
                fragmentCosmeticMirror.getClass();
                Range<Float> rangeF = ((BaseModule) obj).getZoomManager().F();
                float fFloatValue = ((Float) rangeF.getLower()).floatValue();
                float fFloatValue2 = ((Float) rangeF.getUpper()).floatValue();
                fragmentCosmeticMirror.animateViews(fFloatValue != fFloatValue2 ? 1 : -1, false, fragmentCosmeticMirror.f13110a);
                return Integer.valueOf((int) Math.max(Math.min(((f10 - fFloatValue) / (fFloatValue2 - fFloatValue)) * 100.0f, 100.0f), fragmentCosmeticMirror.f13111c.getMin()));
            }
        }).orElse(0)).intValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjustSetting", type = 2)
    public final void mf() {
        if (C0998h.T1()) {
            this.f13116j = (ImageView) this.f13110a.findViewById(R.id.softlight_setting);
            this.f13117k = (ViewGroup) this.f13110a.findViewById(R.id.softlight_setting_view);
            this.f13118l = (ViewGroup) this.f13110a.findViewById(R.id.softlight_setting_menu);
            this.f13116j.setOnClickListener(new k(this, 2));
            this.f13116j.setRotation(getDegree());
            i.j(0.98f, this.f13116j);
            this.f13116j.setImageResource(R.drawable.ic_softlight_setting_mm);
            A.g(this.f13116j, true);
            A.e(this.f13116j);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        View view;
        super.notifyAfterFrameAvailable(i10);
        if (this.f13112f != 1 && (view = this.f13110a) != null) {
            this.f13112f = 1;
            view.setVisibility(0);
        }
        C2320w c2320w = (C2320w) Z.a.i().v(C2320w.class);
        if (c2320w.f21981a) {
            Optional<c1> optionalImpl = c1.impl();
            Optional<InterfaceC1087o0> optionalImpl2 = InterfaceC1087o0.impl();
            if (optionalImpl.isPresent() && optionalImpl2.isPresent()) {
                optionalImpl.get().alertRecommendTipHint(0, getString(R.string.fea), 4000L);
                optionalImpl2.get().P9(-1);
                c2320w.f21981a = false;
            }
        }
        if (this.f13116j == null && C0998h.T1()) {
            mf();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        ie();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        ImageView imageView = this.f13113g;
        if (imageView != null) {
            imageView.setBackgroundResource(We());
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        ZoomSeekBarCompat zoomSeekBarCompat = this.f13111c;
        if (zoomSeekBarCompat != null) {
            zoomSeekBarCompat.setChangeColor(a.f10219f.h());
        }
        Z.a.a().t(D.class).ifPresent(new com.xiaomi.microfilm.vlog.mode.a(this, 5));
    }

    @Override // h1.InterfaceC2673a
    public final void ob(boolean z4) {
        this.f13113g.setEnabled(z4);
        ImageView imageView = this.f13114h;
        if (imageView != null) {
            imageView.setEnabled(z4);
        }
        ImageView imageView2 = this.f13115i;
        if (imageView2 != null) {
            imageView2.setEnabled(z4);
        }
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        FragmentSoftlight fragmentSoftlight = this.f13119m;
        if (fragmentSoftlight != null && fragmentSoftlight.isShowing()) {
            Cf();
        }
        ie();
        Yf(getDegree(), false);
        return false;
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ZoomSeekBarCompat zoomSeekBarCompat = this.f13111c;
        if (zoomSeekBarCompat != null) {
            zoomSeekBarCompat.getClass();
            Folme.clean(zoomSeekBarCompat);
            this.f13111c.setOnSeekBarChangeListener((SeekBarCompat.d) null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        onBackEvent(9);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        Log.d(this.TAG, C0644w3.i("provideRotateItem: ", i10), new Object[0]);
        if (C3294f.t()) {
            list.add(this.f13113g);
            list.add(this.f13114h);
            return;
        }
        list.add(this.b);
        list.add(this.f13115i);
        rf(i10);
        Af(i10);
        sf(i10);
    }

    @Override // h1.InterfaceC2673a
    public final void qh(float f10) {
        ZoomSeekBarCompat zoomSeekBarCompat = this.f13111c;
        if (zoomSeekBarCompat != null) {
            zoomSeekBarCompat.c(ke(f10));
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(InterfaceC2673a.class, this);
        registerBackStack(this);
    }

    public final void rf(int i10) {
        int i11;
        int dimensionPixelSize;
        if (this.f13110a == null) {
            return;
        }
        if (!C3294f.t() || i10 == 0) {
            this.b.setRotation(i10);
            Resources resources = getResources();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f13111c.getLayoutParams();
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f13113g.getLayoutParams();
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.e27);
            int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.dc0);
            int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.e14);
            int dimensionPixelSize5 = resources.getDimensionPixelSize(R.dimen.bjq);
            int dimensionPixelSize6 = resources.getDimensionPixelSize(R.dimen.bjr);
            int dimensionPixelSize7 = resources.getDimensionPixelSize(R.dimen.bvm);
            int dimensionPixelSize8 = resources.getDimensionPixelSize(R.dimen.dbw);
            int dimensionPixelSize9 = resources.getDimensionPixelSize(R.dimen.bjy);
            int dimensionPixelSize10 = resources.getDimensionPixelSize(R.dimen.bvo);
            int dimensionPixelSize11 = resources.getDimensionPixelSize(R.dimen.dby);
            int dimensionPixelSize12 = resources.getDimensionPixelSize(R.dimen.bjx);
            int i12 = i10 % 180;
            if (i12 == 0) {
                dimensionPixelSize6 = resources.getDimensionPixelSize(R.dimen.bjs);
            }
            if (!C3290b.L()) {
                dimensionPixelSize7 = dimensionPixelSize6;
                i11 = dimensionPixelSize2;
            } else if (i10 == 0) {
                if (!C3290b.V()) {
                    dimensionPixelSize9 = dimensionPixelSize10;
                    i11 = dimensionPixelSize2;
                }
                dimensionPixelSize7 = dimensionPixelSize8;
                dimensionPixelSize9 = dimensionPixelSize11;
                i11 = dimensionPixelSize3;
            } else {
                if (i10 != 180) {
                    if (C3290b.Q()) {
                        dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bvn);
                    } else {
                        if (C3290b.V()) {
                            dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.dbx);
                        }
                        dimensionPixelSize7 = dimensionPixelSize6;
                        i11 = dimensionPixelSize2;
                    }
                    dimensionPixelSize7 = dimensionPixelSize + dimensionPixelSize6;
                    i11 = dimensionPixelSize2;
                }
                dimensionPixelSize7 = dimensionPixelSize8;
                dimensionPixelSize9 = dimensionPixelSize11;
                i11 = dimensionPixelSize3;
            }
            if (i12 == 0) {
                if (i10 != 0) {
                    dimensionPixelSize5 = -dimensionPixelSize5;
                }
                layoutParams.setMarginStart(dimensionPixelSize5);
                if (i10 != 0) {
                    dimensionPixelSize7 = -dimensionPixelSize7;
                }
                layoutParams.topMargin = dimensionPixelSize7;
                layoutParams2.width = i11;
                layoutParams3.topMargin = dimensionPixelSize9;
            } else {
                layoutParams.setMarginStart(0);
                layoutParams.topMargin = dimensionPixelSize7;
                layoutParams2.width = dimensionPixelSize4;
                layoutParams3.topMargin = dimensionPixelSize12;
            }
            this.b.setLayoutParams(layoutParams);
            this.f13111c.setLayoutParams(layoutParams2);
            this.f13113g.setLayoutParams(layoutParams3);
            Yf(i10, false);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFlatSelfie", type = 0)
    public final void sf(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!C3593b.G() || getContext() == null || this.f13115i == null) {
            return;
        }
        Resources resources = getResources();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13115i.getLayoutParams();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bjt);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.bju);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.bjv);
        if (C3290b.L()) {
            dimensionPixelSize2 += resources.getDimensionPixelSize(R.dimen.bvn);
        }
        if (C3290b.V() && i10 % 180 != 0) {
            dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.dbx) + resources.getDimensionPixelSize(R.dimen.bju);
        }
        if (i10 == 180) {
            dimensionPixelSize2 = (-dimensionPixelSize2) + dimensionPixelSize3;
        }
        layoutParams.topMargin = dimensionPixelSize2;
        if (I.b(getContext())) {
            if (i10 != 0 && i10 != 270) {
                dimensionPixelSize = -dimensionPixelSize;
            }
            layoutParams.setMarginStart(dimensionPixelSize);
        } else {
            if (i10 != 0 && i10 != 90) {
                dimensionPixelSize = -dimensionPixelSize;
            }
            layoutParams.setMarginStart(dimensionPixelSize);
        }
        this.f13115i.setLayoutParams(layoutParams);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(InterfaceC2673a.class, this);
        unRegisterBackStack(this);
        FragmentSoftlight fragmentSoftlight = this.f13119m;
        if (fragmentSoftlight != null) {
            fragmentSoftlight.unRegisterProtocol();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        rf(getDegree());
        Af(getDegree());
        sf(getDegree());
        int i10 = -1;
        animateViews(C3294f.t() ? 1 : -1, false, (View) this.f13114h);
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G() && !C3294f.t()) {
            i10 = 1;
        }
        animateViews(i10, false, (View) this.f13115i);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public final void updateView4Simple(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Simple(view, bundle, z4);
        Resources resources = getResources();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f13111c.getLayoutParams();
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f13113g.getLayoutParams();
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f13114h.getLayoutParams();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.dhg);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.dh4);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.dh1);
        int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.dh0);
        layoutParams2.width = dimensionPixelSize;
        layoutParams3.topMargin = dimensionPixelSize2;
        boolean zB = I.b(view.getContext());
        if (z4) {
            layoutParams.topMargin = resources.getDimensionPixelSize(R.dimen.dc2);
            int dimensionPixelSize5 = resources.getDimensionPixelSize(R.dimen.dc1);
            if (zB) {
                layoutParams.setMarginStart(dimensionPixelSize5);
                layoutParams.setMarginEnd(0);
                layoutParams4.gravity = 8388659;
                layoutParams4.setMarginStart(dimensionPixelSize3);
                layoutParams4.setMarginEnd(0);
            } else {
                layoutParams.setMarginStart(0);
                layoutParams.setMarginEnd(dimensionPixelSize5);
                layoutParams4.gravity = 8388661;
                layoutParams4.setMarginStart(0);
                layoutParams4.setMarginEnd(dimensionPixelSize3);
            }
            layoutParams4.topMargin = dimensionPixelSize4;
        } else {
            int dimensionPixelSize6 = resources.getDimensionPixelSize(R.dimen.dgy);
            layoutParams.topMargin = resources.getDimensionPixelSize(R.dimen.dgz);
            if (zB) {
                layoutParams.setMarginStart(0);
                layoutParams.setMarginEnd(dimensionPixelSize6);
                layoutParams4.gravity = 8388693;
                layoutParams4.setMarginStart(0);
                layoutParams4.setMarginEnd(dimensionPixelSize3);
            } else {
                layoutParams.setMarginStart(dimensionPixelSize6);
                layoutParams.setMarginEnd(0);
                layoutParams4.gravity = 8388691;
                layoutParams4.setMarginStart(dimensionPixelSize3);
                layoutParams4.setMarginEnd(0);
            }
            layoutParams4.bottomMargin = dimensionPixelSize4;
        }
        this.b.setLayoutParams(layoutParams);
        this.f13111c.setLayoutParams(layoutParams2);
        this.f13113g.setLayoutParams(layoutParams3);
        this.f13114h.setLayoutParams(layoutParams4);
        sf(getDegree());
    }
}
