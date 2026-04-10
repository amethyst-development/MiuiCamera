package com.android.camera.fragment;

import A.A1;
import A.C0628t2;
import A.C0630u;
import A.C0635v;
import A.N2;
import A.RunnableC0616r0;
import A.RunnableC0648x2;
import A.W2;
import A3.C0671c2;
import S3.g;
import V3.I0;
import V3.InterfaceC1069f0;
import V3.InterfaceC1088p;
import V3.Y;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.TextureVideoView;
import f0.u0;
import java.util.Optional;
import miuix.animation.Folme;
import miuix.animation.IVisibleStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import miuix.animation.utils.EaseManager;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentBottomIntentDone extends BaseFragment implements View.OnClickListener, Y, N, InterfaceC1069f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageView f13320a;
    public ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f13321c;
    public ImageView d;
    public ImageView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f13322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f13323g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f13324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextureVideoView f13325i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f13326j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f13327k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13328l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f13329m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Handler f13330n;

    public class a implements View.OnLongClickListener {
        public a() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            FragmentBottomIntentDone fragmentBottomIntentDone = FragmentBottomIntentDone.this;
            boolean zIsEmpty = TextUtils.isEmpty(fragmentBottomIntentDone.f13329m);
            boolean z4 = !zIsEmpty;
            if (!zIsEmpty) {
                fragmentBottomIntentDone.f13330n.post(new RunnableC0616r0(fragmentBottomIntentDone, 17));
            }
            return z4;
        }
    }

    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            FragmentBottomIntentDone fragmentBottomIntentDone;
            TextureVideoView textureVideoView;
            if (motionEvent.getAction() != 1 || (textureVideoView = (fragmentBottomIntentDone = FragmentBottomIntentDone.this).f13325i) == null || !textureVideoView.c()) {
                return false;
            }
            fragmentBottomIntentDone.rf();
            return false;
        }
    }

    public class c extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("");
        }
    }

    public static float Gd(View view) {
        if (view.getTag().equals(3)) {
            return 1.0f;
        }
        if (!C3290b.b()) {
            return 1.4615384f;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return C3593b.T() ? 1.1538461f : 1.4615384f;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float Td(View view) {
        int width;
        if (C3290b.b()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            width = C3593b.T() ? -view.getWidth() : view.getWidth() * 3;
        }
        return width / 13.0f;
    }

    public static float ie(View view, boolean z4) {
        if (C3290b.b()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                return (-view.getWidth()) / 13.0f;
            }
        }
        int width = view.getWidth();
        if (z4) {
            width = -width;
        }
        return (width * 3) / 13.0f;
    }

    public static void ke(boolean z4, View... viewArr) {
        for (View view : viewArr) {
            Y.d.f10231c.c(view, z4 ? R.drawable.bg_thumbnail_background_half : R.drawable.bg_thumbnail_background_full, view.getTag().equals(2) ? z4 ? R.color.halfscreen_prime : R.color.fullscreen_prime : R.color.prime_apply, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void mf(float f10, float f11, View... viewArr) {
        for (View view : viewArr) {
            AnimState animState = new AnimState(IVisibleStyle.VisibleType.HIDE);
            AnimState animState2 = new AnimState(IVisibleStyle.VisibleType.SHOW);
            if (C3290b.b()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.T()) {
                    ViewProperty viewProperty = ViewProperty.TRANSLATION_Y;
                    animState.add(viewProperty, f10);
                    animState2.add(viewProperty, f11);
                } else {
                    ViewProperty viewProperty2 = ViewProperty.TRANSLATION_X;
                    animState.add(viewProperty2, f10);
                    animState2.add(viewProperty2, f11);
                }
            }
            float fGd = Gd(view);
            if (view.getTag().equals(2) || view.getTag().equals(3)) {
                ViewProperty viewProperty3 = ViewProperty.SCALE_X;
                double d = 0.0f;
                AnimState animStateAdd = animState.add(viewProperty3, d);
                ViewProperty viewProperty4 = ViewProperty.SCALE_Y;
                animStateAdd.add(viewProperty4, d);
                double d10 = fGd;
                animState2.add(viewProperty3, d10).add(viewProperty4, d10);
            }
            ViewProperty viewProperty5 = ViewProperty.ALPHA;
            animState.add(viewProperty5, 0.0f);
            animState2.add(viewProperty5, 1.0d);
            Folme.useAt(view).state().fromTo(animState, animState2, new AnimConfig().setEase(EaseManager.getStyle(-2, 0.9f, 0.3f)).setEase(EaseManager.getStyle(18, 200.0f)));
        }
    }

    public static void wc(FragmentBottomIntentDone fragmentBottomIntentDone) {
        fragmentBottomIntentDone.f13325i.setVisibility(0);
        fragmentBottomIntentDone.f13327k.setVisibility(8);
        if (fragmentBottomIntentDone.f13325i != null) {
            Log.d(fragmentBottomIntentDone.TAG, "playLivephotoMp4", new Object[0]);
            fragmentBottomIntentDone.f13325i.setVideoPath(fragmentBottomIntentDone.f13329m);
            fragmentBottomIntentDone.f13325i.setMediaPlayerCallback(new t(fragmentBottomIntentDone));
            fragmentBottomIntentDone.f13325i.setLoop(false);
            fragmentBottomIntentDone.f13325i.i();
        }
    }

    @Override // V3.InterfaceC1069f0
    public final void A(String str) {
        Log.d(this.TAG, N2.g("setResultLivephotoVideo videoPath = ", str), new Object[0]);
        this.f13329m = str;
        this.f13330n.post(new A3.F(this, 17));
    }

    public final void We(View... viewArr) {
        for (View view : viewArr) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int iCeil = (int) Math.ceil(getResources().getDimensionPixelSize(R.dimen.bed) * Gd(view));
            layoutParams.width = iCeil;
            layoutParams.height = iCeil;
            view.setLayoutParams(layoutParams);
            view.invalidate();
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 4083;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e_4;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentBottomIntentDone";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getPADLayoutResourceId() {
        return R.layout.e_5;
    }

    @Override // V3.InterfaceC1069f0
    public final void hide() {
        if (isAdded()) {
            getActivity().runOnUiThread(new W2(this, 13));
            if (C0628t2.f402f.d) {
                changeCaptureViewViewAccessibility(true);
            }
        }
    }

    @Override // V3.InterfaceC1069f0
    @SuppressLint({"ClickableViewAccessibility"})
    public final void i0(Bitmap bitmap) {
        if (!isAdded() || bitmap == null || this.f13324h == null) {
            return;
        }
        getActivity().runOnUiThread(new A1(5, this, bitmap));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13330n = new Handler(Looper.getMainLooper());
        this.f13323g = view.findViewById(R.id.intent_bottom);
        this.f13320a = (ImageView) view.findViewById(R.id.intent_done_retry_ic);
        this.b = (ImageView) view.findViewById(R.id.intent_done_retry_bg);
        this.f13321c = view.findViewById(R.id.intent_done_retry);
        this.b.setTag(2);
        this.f13320a.setTag(3);
        this.f13321c.setTag(1);
        this.d = (ImageView) view.findViewById(R.id.done_button_ic);
        this.e = (ImageView) view.findViewById(R.id.done_button_bg);
        this.f13322f = view.findViewById(R.id.done_button);
        this.e.setTag(5);
        this.d.setTag(6);
        this.f13322f.setTag(4);
        this.f13324h = (ImageView) view.findViewById(R.id.result_image_view);
        this.f13325i = (TextureVideoView) view.findViewById(R.id.result_image_surfaceview);
        ImageView imageView = (ImageView) view.findViewById(R.id.v6_video_btn_play);
        this.f13326j = imageView;
        imageView.setOnClickListener(this);
        this.f13327k = (ImageView) view.findViewById(R.id.result_image_view_livephoto_icon);
        Y.d.f10231c.f(this.f13320a, R.color.vector_picker, false);
        Y.d.f10231c.f(this.d, R.color.black, false);
        this.f13321c.setOnClickListener(this);
        this.f13322f.setOnClickListener(this);
        M.i.m(this.f13321c, this.f13322f);
        view.setClickable(true);
        this.f13328l = Z.a.f().M();
    }

    @Override // androidx.fragment.app.Fragment, V3.InterfaceC1069f0
    public final boolean isShowing() {
        View view = getView();
        return view != null && view.getVisibility() == 0;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        boolean zM = Z.a.f().M();
        if (zM != this.f13328l) {
            this.f13328l = zM;
            hide();
        }
        if (i10 == 3) {
            baseUpdateView(getView(), getArguments());
        }
        if (i10 == 4 && Y.a.f10219f.b) {
            Y.d.f10231c.f(this.f13320a, R.color.vector_picker, false);
            Y.d.f10231c.f(this.d, R.color.black, false);
            ke(C0671c2.C(((u0) Z.a.i().v(u0.class)).b.clone().e, true), this.b, this.e);
        }
        if (i10 == 2 || i10 == 3) {
            ke(C0671c2.C(((u0) Z.a.i().v(u0.class)).b.clone().e, true), this.b, this.e);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onAttach(@NonNull Context context) {
        super.onAttach(context);
        Log.d(this.TAG, "onAttach", new Object[0]);
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (i10 != 1 || !canProvide()) {
            return false;
        }
        Optional<InterfaceC1088p> optionalImpl = InterfaceC1088p.impl();
        if (optionalImpl.isPresent()) {
            getBaseModule().ifPresent(new com.android.camera.features.mode.capture.p(2));
            optionalImpl.get().onReviewCancelClicked();
            Y.a aVar = Y.a.f10219f;
            int i11 = this.mCurrentMode;
            aVar.getClass();
            Y.a.n(i11, false, false, false, false);
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Optional<InterfaceC1088p> optionalImpl = InterfaceC1088p.impl();
        if (optionalImpl.isPresent()) {
            int id2 = view.getId();
            if (id2 == R.id.done_button) {
                LogU.i(this.TAG, "onClick: done_button");
                optionalImpl.get().onReviewDoneClicked();
                return;
            }
            if (id2 != R.id.intent_done_retry) {
                if (id2 != R.id.v6_video_btn_play) {
                    return;
                }
                g.a.f8386a.d(I0.class).ifPresent(new a2.e(8));
                return;
            }
            LogU.i(this.TAG, "onClick: intent_done_retry");
            Y.a aVar = Y.a.f10219f;
            int i10 = this.mCurrentMode;
            aVar.getClass();
            Y.a.n(i10, false, false, false, false);
            getBaseModule().ifPresent(new a2.d(6));
            optionalImpl.get().onReviewCancelClicked();
            getBaseModule().ifPresent(new s(0, (byte) 0));
            rf();
            this.f13327k.setVisibility(8);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        Log.d(this.TAG, "onDetach", new Object[0]);
        TextureVideoView textureVideoView = this.f13325i;
        if (textureVideoView != null) {
            textureVideoView.j();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment
    @JacocoForceIgnore
    public final Animation provideEnterAnimation(int i10) {
        return M.j.a(-1, -1);
    }

    @Override // com.android.camera.fragment.BaseFragment
    @JacocoForceIgnore
    public final Animation provideExitAnimation(int i10) {
        return M.j.a(-1, -1);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(InterfaceC1069f0.class, this);
        registerBackStack(this);
    }

    public final void rf() {
        if (TextUtils.isEmpty(this.f13329m)) {
            return;
        }
        Log.d(this.TAG, "stopLivephotoMp4", new Object[0]);
        this.f13325i.j();
        this.f13330n.post(new RunnableC0648x2(this, 13));
    }

    @Override // V3.InterfaceC1069f0
    @MainThread
    public final void show() {
        if (isAdded()) {
            if (C0628t2.f402f.d) {
                changeCaptureViewViewAccessibility(false);
                this.f13324h.sendAccessibilityEvent(128);
            }
            if (getView() != null) {
                if (getView().getVisibility() == 0) {
                    return;
                } else {
                    getView().setVisibility(0);
                }
            }
            boolean zB = Xb.I.b(getContext());
            if (C3290b.b()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.T()) {
                    ke(C0671c2.C(((u0) Z.a.i().v(u0.class)).b.clone().e, true), this.b, this.e);
                    We(this.f13321c, this.b);
                    mf(Td(this.f13320a), ie(this.f13320a, zB), this.f13321c);
                    We(this.f13322f, this.e, this.d);
                    mf(((this.f13323g.getHeight() / 2.0f) - this.f13322f.getTop()) - (this.f13322f.getHeight() / 2.0f), 0.0f, this.f13322f);
                    return;
                }
            }
            if (C3290b.f()) {
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.k0();
            }
            ke(C0671c2.C(((u0) Z.a.i().v(u0.class)).b.clone().e, true), this.b, this.e);
            We(this.f13321c);
            mf(Td(this.b), ie(this.b, zB), this.b, this.f13320a);
            We(this.f13322f, this.e, this.d);
            mf(((this.f13323g.getWidth() / 2.0f) - this.f13322f.getLeft()) - (this.f13322f.getWidth() / 2.0f), 0.0f, this.f13322f);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(InterfaceC1069f0.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        super.updateView4Normal(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13323g.getLayoutParams();
        layoutParams.gravity = 48;
        layoutParams.height = Math.round(C3290b.h() * 0.7f);
        layoutParams.bottomMargin = C3290b.j();
        layoutParams.topMargin = C3290b.s() + Math.round(C3290b.h() * 0.3f);
        getView().setBackgroundColor(getResources().getColor(R.color.black));
        if (C3290b.f()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.k0();
        }
        ke(C0671c2.C(((u0) Z.a.i().v(u0.class)).b.clone().e, true), this.b, this.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0074  */
    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        super.updateView4Pad(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13323g.getLayoutParams();
        layoutParams.height = (C3294f.f28101g - C3290b.v()) - C3290b.u();
        layoutParams.gravity = 21;
        if (C3290b.e()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.f29859c) {
                if (C3294f.f28108n) {
                    layoutParams.width = K2.j.b(4, C3290b.p(0).width(), 2);
                    layoutParams.rightMargin = this.f13323g.getResources().getDimensionPixelSize(R.dimen.d4v) + K2.j.b(0, C3294f.f28101g, 4);
                } else {
                    layoutParams.width = K2.j.b(5, C3290b.p(1).width(), 2);
                    layoutParams.rightMargin = K2.j.b(1, C3294f.f28101g, 2);
                }
            } else if (C3290b.d()) {
                if (C3294f.f28108n) {
                    layoutParams.width = K2.j.b(4, C3290b.p(0).width(), 2);
                    layoutParams.rightMargin = K2.j.b(0, C3294f.f28101g, 2);
                } else {
                    layoutParams.width = K2.j.b(1, C3290b.p(0).width(), 2);
                    layoutParams.rightMargin = K2.j.b(0, C3294f.f28101g, 2);
                }
            } else if (C3294f.f28108n) {
                layoutParams.width = androidx.constraintlayout.core.a.d(1, C3290b.p(0).height(), 2);
                layoutParams.rightMargin = K2.j.b(4, C3294f.f28101g, 2);
            } else {
                layoutParams.width = K2.j.b(1, C3290b.p(0).width(), 2);
                layoutParams.rightMargin = K2.j.b(0, C3294f.f28101g, 2);
            }
        }
        int fatAlignHorizontal = getFatAlignHorizontal();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f13322f.getLayoutParams();
        layoutParams2.gravity = 17;
        layoutParams2.topMargin = 0;
        layoutParams2.bottomMargin = fatAlignHorizontal - this.f13322f.getResources().getDimensionPixelSize(R.dimen.d3w);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f13321c.getLayoutParams();
        layoutParams3.gravity = 17;
        layoutParams3.topMargin = fatAlignHorizontal - this.f13321c.getResources().getDimensionPixelSize(R.dimen.d61);
        layoutParams3.bottomMargin = 0;
        ke(C0671c2.C(((u0) Z.a.i().v(u0.class)).b.clone().e, true), this.b, this.e);
        layoutParams.topMargin = getResources().getDimensionPixelOffset(R.dimen.bdq) / 2;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    public final void updateView4Simple(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Simple(view, bundle, z4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13323g.getLayoutParams();
        int iIntValue = ((Integer) Optional.ofNullable(getActivity()).map(new A3.H(4)).map(new C0630u(2)).map(new C0635v(1)).orElse(0)).intValue();
        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.bex);
        layoutParams.width = C3294f.f28101g - iIntValue;
        layoutParams.gravity = z4 ? 83 : 85;
        layoutParams.bottomMargin = C3294f.i();
        this.f13323g.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f13321c.getLayoutParams();
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f13322f.getLayoutParams();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.be4);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.be3);
        if (z4) {
            layoutParams2.setMarginStart(dimensionPixelSize);
            layoutParams3.setMarginEnd(dimensionPixelSize2);
        } else {
            layoutParams2.setMarginStart(dimensionPixelSize2);
            layoutParams3.setMarginEnd(dimensionPixelSize);
        }
        this.f13321c.setLayoutParams(layoutParams2);
        this.f13322f.setLayoutParams(layoutParams3);
        Rect rectF = com.android.camera.data.data.v.f();
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f13324h.getLayoutParams();
        layoutParams4.width = rectF.width();
        layoutParams4.height = rectF.height();
        layoutParams4.topMargin = rectF.top;
        layoutParams4.leftMargin = rectF.left;
        this.f13324h.setLayoutParams(layoutParams4);
        this.f13325i.setLayoutParams(layoutParams4);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.dxe);
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f13326j.getLayoutParams();
        int i10 = dimensionPixelSize3 / 2;
        layoutParams5.topMargin = ((rectF.height() / 2) + rectF.top) - i10;
        layoutParams5.leftMargin = ((rectF.width() / 2) + rectF.left) - i10;
        layoutParams5.gravity = 51;
    }
}
