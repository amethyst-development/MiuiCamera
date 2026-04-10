package com.android.camera.features.mode.cosmeticmirror.ui;

import A3.B2;
import A3.C0671c2;
import Bg.l;
import F1.k;
import M.i;
import M.j;
import V3.InterfaceC1069f0;
import V3.InterfaceC1088p;
import V3.Y;
import X1.f;
import Xb.I;
import Y.d;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.C1504h;
import com.android.camera.fragment.N;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.dualcam.mode.g;
import f0.u0;
import i1.c;
import java.util.List;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentBottomReviewDone extends BaseFragment implements Y, N, InterfaceC1069f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageView f13106a;
    public ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f13107c;
    public View d;
    public View e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f13108f;

    public class a extends i.b {
        public a() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            FragmentBottomReviewDone fragmentBottomReviewDone = FragmentBottomReviewDone.this;
            fragmentBottomReviewDone.f13107c.setVisibility(0);
            fragmentBottomReviewDone.f13106a.setVisibility(0);
            fragmentBottomReviewDone.b.setVisibility(0);
            i.a(fragmentBottomReviewDone.f13107c);
            fragmentBottomReviewDone.f13106a.setRotation(fragmentBottomReviewDone.getDegree());
            fragmentBottomReviewDone.b.setRotation(fragmentBottomReviewDone.getDegree());
            if (C3290b.b()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.T()) {
                    C1504h.f(false, fragmentBottomReviewDone.f13106a, fragmentBottomReviewDone.b);
                    return;
                }
            }
            if (C3290b.f()) {
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.k0();
            }
            if (((BaseFragment) fragmentBottomReviewDone).mCurrentMode != 224) {
                C1504h.f(C0671c2.C(((u0) Z.a.i().v(u0.class)).b.clone().e, false), fragmentBottomReviewDone.f13106a, fragmentBottomReviewDone.b);
                return;
            }
            int iE = C1504h.e(true, false);
            fragmentBottomReviewDone.f13106a.setBackgroundResource(iE);
            fragmentBottomReviewDone.b.setBackgroundResource(iE);
        }
    }

    public static void Ac(FragmentBottomReviewDone fragmentBottomReviewDone, InterfaceC1088p interfaceC1088p) {
        fragmentBottomReviewDone.getClass();
        Y.a aVar = Y.a.f10219f;
        int i10 = fragmentBottomReviewDone.mCurrentMode;
        aVar.getClass();
        Y.a.n(i10, false, false, false, false);
        interfaceC1088p.onReviewCancelClicked();
        fragmentBottomReviewDone.getBaseModule().ifPresent(new d3.i(4));
        fragmentBottomReviewDone.i0(null);
        fragmentBottomReviewDone.hide();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void wc(FragmentBottomReviewDone fragmentBottomReviewDone, View view) {
        Float fValueOf;
        Float fValueOf2;
        LogU.i(fragmentBottomReviewDone.TAG, "onApplyClick: " + fragmentBottomReviewDone.getResources().getResourceEntryName(view.getId()));
        if (fragmentBottomReviewDone.isAdded() && view.isShown()) {
            fragmentBottomReviewDone.f13107c.setVisibility(4);
            fragmentBottomReviewDone.f13106a.setVisibility(4);
            fragmentBottomReviewDone.b.setVisibility(4);
            fragmentBottomReviewDone.f13108f.clearAnimation();
            Rect rectA = I.a(fragmentBottomReviewDone.f13108f);
            RectF rectF = new RectF(rectA.left, rectA.top, rectA.right, rectA.bottom);
            Rect rect = new Rect();
            fragmentBottomReviewDone.f13108f.getGlobalVisibleRect(rect);
            Rect rectP = C3290b.p(3);
            RectF rectF2 = new RectF(rect);
            float fWidth = rectF2.width();
            float fHeight = rectF2.height();
            int degree = fragmentBottomReviewDone.getDegree();
            Float fValueOf3 = null;
            if (degree != 90) {
                if (degree == 180) {
                    float f10 = fWidth / 20.0f;
                    float f11 = rectF2.left + f10;
                    rectF2.left = f11;
                    rectF2.right = (fWidth / 4.0f) + f11;
                    float f12 = rectF2.bottom - f10;
                    rectF2.bottom = f12;
                    rectF2.top = f12 - (fHeight / 4.0f);
                    fValueOf2 = Float.valueOf(rectP.bottom - rectF.top);
                } else if (degree != 270) {
                    float f13 = fWidth / 20.0f;
                    float f14 = rectF2.right - f13;
                    rectF2.right = f14;
                    rectF2.left = f14 - (fWidth / 4.0f);
                    float f15 = rectF2.top + f13;
                    rectF2.top = f15;
                    rectF2.bottom = (fHeight / 4.0f) + f15;
                    fValueOf2 = Float.valueOf(-rectF.bottom);
                } else {
                    float f16 = fWidth / 20.0f;
                    float f17 = rectF2.left + f16;
                    rectF2.left = f17;
                    rectF2.right = (fWidth / 4.0f) + f17;
                    float f18 = rectF2.top + f16;
                    rectF2.top = f18;
                    rectF2.bottom = (fHeight / 4.0f) + f18;
                    fValueOf = Float.valueOf(-rectF.right);
                }
                float fWidth2 = rectF2.width() / Math.min(rectF.width(), rectF.height());
                float x2 = fragmentBottomReviewDone.f13108f.getX();
                float y10 = fragmentBottomReviewDone.f13108f.getY();
                float fWidth3 = rectF.right - (rectF.width() / 2.0f);
                float fHeight2 = (rectF.height() / 2.0f) + rectF.top;
                float fWidth4 = (rectF2.width() / 2.0f) + rectF2.left;
                float fHeight3 = (rectF2.height() / 2.0f) + rectF2.top;
                Log.d(fragmentBottomReviewDone.TAG, "showDocumentReviewViews: startViewBounds = " + rectF + ", endViewBounds = " + rectF2 + ", scale = " + fWidth2 + ", startCenter = " + fWidth3 + "x" + fHeight2 + ", endCenter = " + fWidth4 + "x" + fHeight3, new Object[0]);
                float f19 = fWidth4 - fWidth3;
                float f20 = fHeight3 - fHeight2;
                if (fValueOf3 == null) {
                    fValueOf3 = Float.valueOf(f19);
                }
                if (fValueOf2 == null) {
                    fValueOf2 = Float.valueOf(f20);
                }
                AnimState animState = new AnimState();
                ViewProperty viewProperty = ViewProperty.TRANSLATION_X;
                AnimState animStateAdd = animState.add(viewProperty, 0.0d);
                ViewProperty viewProperty2 = ViewProperty.TRANSLATION_Y;
                AnimState animStateAdd2 = animStateAdd.add(viewProperty2, 0.0d);
                ViewProperty viewProperty3 = ViewProperty.SCALE_X;
                AnimState animStateAdd3 = animStateAdd2.add(viewProperty3, 1.0d);
                ViewProperty viewProperty4 = ViewProperty.SCALE_Y;
                double d = fWidth2;
                Folme.useAt(fragmentBottomReviewDone.f13108f).state().fromTo(animStateAdd3.add(viewProperty4, 1.0d), new AnimState().add(viewProperty, f19).add(viewProperty2, f20).add(viewProperty3, d).add(viewProperty4, d), new AnimConfig().setEase(-2, 0.9f, 0.3f).addListeners(new i1.a(fragmentBottomReviewDone))).then(new AnimState().add(viewProperty, fValueOf3.floatValue()).add(viewProperty2, fValueOf2.floatValue()).add(viewProperty3, d).add(viewProperty4, d), new AnimConfig().setEase(-2, 0.9f, 0.3f).setDelay(50L).addListeners(new c(fragmentBottomReviewDone, x2, y10)));
            }
            float f21 = fWidth / 20.0f;
            float f22 = rectF2.right - f21;
            rectF2.right = f22;
            rectF2.left = f22 - (fWidth / 4.0f);
            float f23 = rectF2.bottom - f21;
            rectF2.bottom = f23;
            rectF2.top = f23 - (fHeight / 4.0f);
            fValueOf = Float.valueOf(rectP.right - rectF.left);
            fValueOf3 = fValueOf;
            fValueOf2 = null;
            float fWidth22 = rectF2.width() / Math.min(rectF.width(), rectF.height());
            float x22 = fragmentBottomReviewDone.f13108f.getX();
            float y102 = fragmentBottomReviewDone.f13108f.getY();
            float fWidth32 = rectF.right - (rectF.width() / 2.0f);
            float fHeight22 = (rectF.height() / 2.0f) + rectF.top;
            float fWidth42 = (rectF2.width() / 2.0f) + rectF2.left;
            float fHeight32 = (rectF2.height() / 2.0f) + rectF2.top;
            Log.d(fragmentBottomReviewDone.TAG, "showDocumentReviewViews: startViewBounds = " + rectF + ", endViewBounds = " + rectF2 + ", scale = " + fWidth22 + ", startCenter = " + fWidth32 + "x" + fHeight22 + ", endCenter = " + fWidth42 + "x" + fHeight32, new Object[0]);
            float f192 = fWidth42 - fWidth32;
            float f202 = fHeight32 - fHeight22;
            if (fValueOf3 == null) {
            }
            if (fValueOf2 == null) {
            }
            AnimState animState2 = new AnimState();
            ViewProperty viewProperty5 = ViewProperty.TRANSLATION_X;
            AnimState animStateAdd4 = animState2.add(viewProperty5, 0.0d);
            ViewProperty viewProperty22 = ViewProperty.TRANSLATION_Y;
            AnimState animStateAdd22 = animStateAdd4.add(viewProperty22, 0.0d);
            ViewProperty viewProperty32 = ViewProperty.SCALE_X;
            AnimState animStateAdd32 = animStateAdd22.add(viewProperty32, 1.0d);
            ViewProperty viewProperty42 = ViewProperty.SCALE_Y;
            double d10 = fWidth22;
            Folme.useAt(fragmentBottomReviewDone.f13108f).state().fromTo(animStateAdd32.add(viewProperty42, 1.0d), new AnimState().add(viewProperty5, f192).add(viewProperty22, f202).add(viewProperty32, d10).add(viewProperty42, d10), new AnimConfig().setEase(-2, 0.9f, 0.3f).addListeners(new i1.a(fragmentBottomReviewDone))).then(new AnimState().add(viewProperty5, fValueOf3.floatValue()).add(viewProperty22, fValueOf2.floatValue()).add(viewProperty32, d10).add(viewProperty42, d10), new AnimConfig().setEase(-2, 0.9f, 0.3f).setDelay(50L).addListeners(new c(fragmentBottomReviewDone, x22, y102)));
        }
    }

    public final void Gd(View view) {
        LogU.i(this.TAG, "onRetryClick: " + getResources().getResourceEntryName(view.getId()));
        if (isAdded() && view.isShown()) {
            InterfaceC1088p.impl().ifPresent(new g(this, 6));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final void alignSnapBottom(int i10, View... viewArr) {
        for (View view : viewArr) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.gravity = 17;
            layoutParams.topMargin = i10;
            layoutParams.bottomMargin = 0;
        }
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final void alignSnapTop(int i10, View... viewArr) {
        for (View view : viewArr) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.gravity = 17;
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = i10;
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 268435446;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e__;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentBottomReviewDone";
    }

    @Override // V3.InterfaceC1069f0
    public final void hide() {
        if (isAdded()) {
            changeCaptureViewViewAccessibility(true);
            this.e.setVisibility(4);
        }
    }

    @Override // V3.InterfaceC1069f0
    public final void i0(Bitmap bitmap) {
        if (isAdded() && this.f13108f != null) {
            l.u(CameraSchedulers.sMainThreadScheduler, new Be.i(8, this, bitmap));
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.e = view;
        this.f13107c = view.findViewById(R.id.review_bottom);
        this.f13106a = (ImageView) view.findViewById(R.id.review_done_retry);
        this.b = (ImageView) view.findViewById(R.id.review_done_button);
        this.f13108f = (ImageView) view.findViewById(R.id.review_image_view);
        this.d = view.findViewById(R.id.image_masking);
        d.f10231c.f(this.f13106a, R.color.vector_picker, false);
        d.f10231c.f(this.b, R.color.vector_picker, false);
        this.f13106a.setOnClickListener(new f(this, 3));
        this.b.setOnClickListener(new k(this, 6));
        i.m(this.f13106a, this.b);
    }

    @Override // androidx.fragment.app.Fragment, V3.InterfaceC1069f0
    public final boolean isShowing() {
        return this.e.getVisibility() == 0;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (i10 == 3) {
            baseUpdateView(this.e, getArguments());
        }
        if (i10 == 2 || i10 == 3) {
            ud();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        d.f10231c.f(this.f13106a, R.color.vector_picker, false);
        d.f10231c.f(this.b, R.color.vector_picker, false);
        ud();
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (isHidden() || !isShowing() || 1 != i10 || !canProvide()) {
            return false;
        }
        Gd(this.f13106a);
        return true;
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final Animation provideEnterAnimation(int i10) {
        return j.a(-1, -1);
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final Animation provideExitAnimation(int i10) {
        return j.a(-1, -1);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        list.add(this.f13106a);
        list.add(this.b);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(InterfaceC1069f0.class, this);
        registerBackStack(this);
    }

    @Override // V3.InterfaceC1069f0
    public final void show() {
        if (isAdded()) {
            changeCaptureViewViewAccessibility(false);
            l.u(CameraSchedulers.sMainThreadScheduler, new B2(this, 24));
        }
    }

    public final void ud() {
        int iB = ((u0) Z.a.i().v(u0.class)).b();
        if (iB == 1 || iB == 3 || iB == 5) {
            d.f10231c.c(this.b, R.drawable.bg_thumbnail_background_full, R.color.fullscreen_prime, false);
            d.f10231c.c(this.f13106a, R.drawable.bg_thumbnail_background_full, R.color.fullscreen_prime, false);
        } else {
            d.f10231c.c(this.b, R.drawable.bg_thumbnail_background_half, R.color.halfscreen_prime, false);
            d.f10231c.c(this.f13106a, R.drawable.bg_thumbnail_background_half, R.color.halfscreen_prime, false);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(InterfaceC1069f0.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13107c.getLayoutParams();
        layoutParams.gravity = 48;
        layoutParams.height = Math.round(C3290b.h() * 0.7f);
        layoutParams.bottomMargin = C3290b.j();
        layoutParams.topMargin = C3290b.s() + Math.round(C3290b.h() * 0.3f);
        this.f13107c.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f13106a.getLayoutParams();
        layoutParams2.setMarginStart(getResources().getDimensionPixelSize(R.dimen.bjw));
        layoutParams2.setMarginEnd(0);
        this.f13106a.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams3.setMarginStart(0);
        layoutParams3.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.bjw));
        this.b.setLayoutParams(layoutParams3);
        this.e.setBackgroundColor(d.f10231c.a(R.color.black, false));
        Rect rectF = v.f();
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f13108f.getLayoutParams();
        layoutParams4.width = rectF.width();
        layoutParams4.height = rectF.height();
        layoutParams4.topMargin = rectF.top;
        layoutParams4.leftMargin = rectF.left;
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams5.width = rectF.width();
        layoutParams5.height = rectF.height();
        layoutParams5.topMargin = rectF.top;
        layoutParams5.leftMargin = rectF.left;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Simple(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Simple(view, bundle, z4);
        if (getContext() == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13107c.getLayoutParams();
        layoutParams.height = C3290b.h();
        layoutParams.topMargin = C3290b.s();
        boolean zB = I.b(getContext());
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dh3);
        if (z4) {
            layoutParams.setMarginStart(zB ? dimensionPixelSize : 0);
            if (zB) {
                dimensionPixelSize = 0;
            }
            layoutParams.setMarginEnd(dimensionPixelSize);
        } else {
            layoutParams.setMarginStart(zB ? 0 : dimensionPixelSize);
            if (!zB) {
                dimensionPixelSize = 0;
            }
            layoutParams.setMarginEnd(dimensionPixelSize);
        }
        this.f13107c.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f13106a.getLayoutParams();
        layoutParams2.setMarginStart(getResources().getDimensionPixelSize(R.dimen.dh2));
        layoutParams2.setMarginEnd(0);
        this.f13106a.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams3.setMarginStart(0);
        layoutParams3.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.dh2));
        this.b.setLayoutParams(layoutParams3);
    }
}
