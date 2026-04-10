package com.android.camera2.compat.theme.custom.mm.cinemaster;

import A.C0624s3;
import A.C0628t2;
import A.H2;
import A3.C0685g0;
import A3.C0690h1;
import A3.C0741x1;
import S3.g;
import V3.B;
import V3.G0;
import V3.InterfaceC1095t;
import V3.InterfaceC1098u0;
import V3.N0;
import V3.Y;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import b0.A0;
import b0.B0;
import b0.C1299g0;
import b0.C1301h0;
import b0.C1311m0;
import b0.D0;
import b0.E0;
import b0.F0;
import b0.U0;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.ApertureStopPointValueListener;
import com.android.camera2.compat.theme.custom.mm.cinemaster.adapter.CineExtraRecyclerViewAdapter;
import com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView;
import com.android.camera2.compat.theme.custom.mm.zoom.HorizontalCineMasterSliderApertureDrawAdapter;
import com.android.camera2.compat.theme.custom.mm.zoom.HorizontalScaleZoomView;
import com.faceunity.core.camera.FUCameraConstants;
import f0.C2308j;
import i2.C2745a;
import i2.InterfaceC2752h;
import io.reactivex.Completable;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCineManuallyExtra extends BaseFragment implements N0, InterfaceC2752h, Y, View.OnClickListener {
    public static final int FRAGMENT_INFO = -7;
    private static final int HIDE_SCALE = 2;
    private static final long HIDE_SCALE_DELAY = 3000;
    private static final int SEND_ACCESS = 1;
    private static final long SEND_ACCESS_DELAY = 500;
    private com.android.camera.data.data.c mData;
    private RecyclerView mExtraList;
    private LinearLayout mListLayout;
    private boolean mNeedAnimation;
    private View mRootView;
    private LinearLayout mScaleLayout;
    private HorizontalScaleZoomView mScaleView;
    private String mScaleViewContentDescription;
    private View mTargetView;
    private int mCurrentTitle = -1;
    private final Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (FragmentCineManuallyExtra.this.isAdded()) {
                int i10 = message.what;
                if (i10 == 1) {
                    FragmentCineManuallyExtra.this.mScaleView.setContentDescription(FragmentCineManuallyExtra.this.mScaleViewContentDescription);
                    FragmentCineManuallyExtra.this.mScaleView.announceForAccessibility(FragmentCineManuallyExtra.this.mScaleViewContentDescription);
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    InterfaceC1095t.impl().ifPresent(new com.android.camera.features.mode.capture.p(14));
                }
            }
        }
    };
    ApertureStopPointValueListener apertureStopPointValueListener = new AnonymousClass2();

    /* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra$2, reason: invalid class name */
    public class AnonymousClass2 implements ApertureStopPointValueListener {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onApertureDataChanged$1(B b) {
            b.a6();
            b.Ah(false);
        }

        @Override // com.android.camera2.compat.theme.custom.mm.ApertureStopPointValueListener
        public void onApertureDataChanged(String str, final int i10, boolean z4, boolean z7) {
            FragmentCineManuallyExtra.this.mHandler.removeMessages(2);
            final String str2 = (Math.round(Float.parseFloat(str) * 100.0f) / 100.0f) + "";
            C1311m0 c1311m0 = (C1311m0) Z.a.a().v(C1311m0.class);
            c1311m0.setComponentValue(((BaseFragment) FragmentCineManuallyExtra.this).mCurrentMode, str2);
            c1311m0.I(((BaseFragment) FragmentCineManuallyExtra.this).mCurrentMode, str2);
            InterfaceC1098u0.impl().ifPresent(new Consumer() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.f
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    String str3 = str2;
                    ((InterfaceC1098u0) obj).Pe(i10, str3, str3);
                }
            });
            B.impl().ifPresent(new g(0));
            if (C0628t2.f402f.d) {
                String string = c1311m0.f21876n0 ? FragmentCineManuallyExtra.this.getContext().getString(R.string.gef) : c1311m0.b(((BaseFragment) FragmentCineManuallyExtra.this).mCurrentMode);
                FragmentCineManuallyExtra.this.mScaleViewContentDescription = FragmentCineManuallyExtra.this.getString(O9.f.parameter_aperture_title) + " " + string;
            }
            FragmentCineManuallyExtra.this.mHandler.sendEmptyMessageDelayed(2, 3000L);
        }

        @Override // com.android.camera2.compat.theme.custom.mm.ApertureStopPointValueListener
        public void onApertureItemSlideOn(boolean z4) {
            if (!FragmentCineManuallyExtra.this.mScaleView.isIgnoreVibrator() && FragmentCineManuallyExtra.this.isAdded()) {
                if (C0624s3.c()) {
                    C0624s3.a().j(8);
                }
                if (z4) {
                    C1439d.f().n();
                } else {
                    C1439d.f().d();
                }
            }
        }

        @Override // com.android.camera2.compat.theme.custom.mm.ApertureStopPointValueListener
        public void setApertureIsSpeedDown(final boolean z4, boolean z7) {
            if (z7) {
                InterfaceC1098u0.impl().ifPresent(new Consumer() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.i
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((InterfaceC1098u0) obj).q1(z4);
                    }
                });
            }
        }

        @Override // com.android.camera2.compat.theme.custom.mm.ApertureStopPointValueListener
        public void setApertureIsSpeedUp(final boolean z4) {
            InterfaceC1098u0.impl().ifPresent(new Consumer() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.h
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((InterfaceC1098u0) obj).Jh(z4);
                }
            });
        }
    }

    public static class ItemPadding extends RecyclerView.ItemDecoration {
        private int mPadding;

        public ItemPadding(int i10) {
            this.mPadding = i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int i10 = this.mPadding;
            rect.set(0, i10, 0, i10);
        }
    }

    private void checkExtraListRecyclerPadding() {
        if (this.mScaleLayout == this.mTargetView) {
            return;
        }
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), "cine_manually_extra_list");
        linearLayoutManagerWrapper.setOrientation(1);
        linearLayoutManagerWrapper.setScrollEnabled(false);
        this.mExtraList.setLayoutManager(linearLayoutManagerWrapper);
        if (this.mExtraList.getItemDecorationCount() != 0) {
            this.mExtraList.removeItemDecorationAt(0);
        }
        this.mExtraList.addItemDecoration(new ItemPadding(getResources().getDimensionPixelSize(R.dimen.bfx)));
    }

    private static int[] getCineManuallySupportParam() {
        return new int[]{R.string.g70, R.string.gbx, R.string.gbw, R.string.gd6, R.string.g_d, R.string.geb, R.string.g_w, R.string.gf7, R.string.g5x};
    }

    private void hideView() {
        View view = this.mTargetView;
        if (view != null) {
            view.clearAnimation();
            M.i.d(this.mTargetView);
            this.mTargetView.setVisibility(8);
        }
    }

    private void initAdapter(com.android.camera.data.data.c cVar) {
        if (!isAdded() || isDetached()) {
            return;
        }
        this.mHandler.removeMessages(2);
        int displayTitleString = cVar.getDisplayTitleString();
        if (displayTitleString == R.string.gbw || displayTitleString == R.string.gbx) {
            initRecyclerView(cVar);
        } else {
            initScaleView(cVar);
        }
        updateExtraLayout();
        this.mHandler.sendEmptyMessageDelayed(2, 3000L);
    }

    private void initLandscapeCineExtraListLayout(View view) {
        if (view == null) {
            Log.d(this.TAG, "initLandscapeCineExtraListLayout view is null!", new Object[0]);
            return;
        }
        Optional.of((FrameLayout.LayoutParams) this.mRootView.getLayoutParams()).ifPresent(new C0741x1(this, 23));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            Log.d(this.TAG, "params is null!", new Object[0]);
            return;
        }
        if (view == this.mListLayout) {
            layoutParams.topMargin = 0;
            layoutParams.leftMargin = 0;
            layoutParams.bottomMargin = 0;
            layoutParams.rightMargin = 0;
            layoutParams.gravity = 16;
            view.setLayoutParams(layoutParams);
            view.setRotation(90.0f);
            float f10 = (-C3290b.k()) / 2;
            view.setTranslationX(C3294f.f28101g / 2.0f);
            view.setTranslationY(f10);
        }
        if (view == this.mScaleLayout) {
            layoutParams.height = view.getResources().getDimensionPixelSize(R.dimen.bg0);
            view.setLayoutParams(layoutParams);
            view.setRotation(180.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
    }

    private void initPortraitCineExtraListLayout(View view) {
        if (view == null) {
            Log.d(this.TAG, "initPortaraitCineExtraListLayout view is null!", new Object[0]);
            return;
        }
        Optional.of((FrameLayout.LayoutParams) this.mRootView.getLayoutParams()).ifPresent(new E3.b(this, 18));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            Log.d(this.TAG, "params is null!", new Object[0]);
            return;
        }
        if (view == this.mListLayout) {
            layoutParams.topMargin = 0;
            layoutParams.leftMargin = view.getResources().getDimensionPixelSize(R.dimen.bfu);
            layoutParams.bottomMargin = 0;
            layoutParams.rightMargin = 0;
            layoutParams.gravity = 16;
            view.setLayoutParams(layoutParams);
            view.setRotation(0.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
        if (view == this.mScaleLayout) {
            int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.bg0);
            view.setVisibility(0);
            layoutParams.height = dimensionPixelSize;
            view.setLayoutParams(layoutParams);
            view.setRotation(90.0f);
            view.setTranslationX((-(C3294f.f28101g - dimensionPixelSize)) / 2.0f);
            view.setTranslationY(((C3294f.f28100f - C3290b.E()) - C3290b.h()) / 2.0f);
        }
        view.requestLayout();
    }

    private void initRecyclerView(com.android.camera.data.data.c cVar) {
        hideView();
        this.mTargetView = this.mListLayout;
        this.mExtraList.setAdapter(new CineExtraRecyclerViewAdapter(null, cVar, this.mCurrentMode, this, 0, getDegree()));
        this.mTargetView.setVisibility(0);
    }

    private void initScaleView(com.android.camera.data.data.c cVar) {
        BaseScaleZoomView.BaseScaleZoomDrawAdapter horizontalCineMasterSliderApertureDrawAdapter;
        if (!isAdded() || isDetached()) {
            return;
        }
        C2308j c2308j = (C2308j) Z.a.i().v(C2308j.class);
        switch (cVar.getDisplayTitleString()) {
            case R.string.g5x /* 2132020073 */:
                horizontalCineMasterSliderApertureDrawAdapter = !c2308j.C() ? new HorizontalCineMasterSliderApertureDrawAdapter(getContext(), this.mCurrentMode, this.apertureStopPointValueListener, C3290b.U()) : new com.android.camera.fragment.manually.adapter.c(getContext(), cVar, this.mCurrentMode, this);
                break;
            case R.string.g70 /* 2132020174 */:
                horizontalCineMasterSliderApertureDrawAdapter = new C2745a(getContext(), cVar, this.mCurrentMode, this);
                break;
            case R.string.g_d /* 2132020335 */:
                horizontalCineMasterSliderApertureDrawAdapter = new com.android.camera.fragment.manually.adapter.l(getContext(), cVar, this.mCurrentMode, this);
                break;
            case R.string.g_w /* 2132020370 */:
                horizontalCineMasterSliderApertureDrawAdapter = new com.android.camera.fragment.manually.adapter.h(getContext(), cVar, this.mCurrentMode, this);
                break;
            case R.string.gd6 /* 2132020638 */:
                horizontalCineMasterSliderApertureDrawAdapter = new com.android.camera.fragment.manually.adapter.m(getContext(), cVar, this.mCurrentMode, this);
                break;
            case R.string.geb /* 2132020734 */:
                horizontalCineMasterSliderApertureDrawAdapter = new com.android.camera.fragment.manually.adapter.g(getContext(), cVar, this.mCurrentMode, this);
                break;
            case R.string.gf7 /* 2132020789 */:
                horizontalCineMasterSliderApertureDrawAdapter = new com.android.camera.fragment.manually.adapter.j(getContext(), cVar, this.mCurrentMode, this);
                break;
            default:
                Log.e(this.TAG, "Unexpected value: " + getString(cVar.getDisplayTitleString()), new Object[0]);
                return;
        }
        this.mScaleView.setContentDescription(getString(cVar.getDisplayTitleString()));
        this.mScaleView.setDrawAdapter(horizontalCineMasterSliderApertureDrawAdapter);
        this.mScaleView.setVerType(getContext(), false, true);
        this.mScaleView.setRotate((isRightLandScape() || isFlipRotate()) ? 90 : FUCameraConstants.FRONT_CAMERA_ORIENTATION, false);
        if (cVar.getDisplayTitleString() == R.string.g5x && !c2308j.C()) {
            this.mScaleView.setSelection(horizontalCineMasterSliderApertureDrawAdapter.mapValueToAngle(cVar.getComponentValue(this.mCurrentMode)));
        }
        updateExtraScale(cVar);
    }

    private boolean isCompentDataValid(com.android.camera.data.data.c cVar) {
        return cVar != null && cVar.getItems() != null && cVar.getItems().size() > 0 && Arrays.stream(getCineManuallySupportParam()).anyMatch(new e(cVar, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initLandscapeCineExtraListLayout$3(FrameLayout.LayoutParams layoutParams) {
        layoutParams.height = (C3294f.f28105k - C3290b.H()) - C3290b.E();
        layoutParams.width = C3294f.f28101g;
        layoutParams.topMargin = C3290b.H() + C3290b.E();
        this.mRootView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initPadOrFlodingCineExtraListLayout$2(FrameLayout.LayoutParams layoutParams) {
        layoutParams.height = C3294f.f28105k;
        layoutParams.width = C3294f.f28101g;
        this.mRootView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initPortraitCineExtraListLayout$4(FrameLayout.LayoutParams layoutParams) {
        layoutParams.height = (C3294f.f28105k - C3290b.H()) - C3290b.E();
        layoutParams.width = C3294f.f28101g;
        layoutParams.topMargin = C3290b.H() + C3290b.E();
        this.mRootView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isCompentDataValid$1(com.android.camera.data.data.c cVar, int i10) {
        return i10 == cVar.getDisplayTitleString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onHiddenChanged$5(boolean z4, G0 g02) {
        g02.j8(!z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onManuallyDataChanged$6(B b) {
        b.a6();
        b.Ah(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateView$0(InterfaceC1095t interfaceC1095t) {
        com.android.camera.data.data.c selectComponentData = interfaceC1095t.getSelectComponentData();
        this.mData = selectComponentData;
        if (isCompentDataValid(selectComponentData)) {
            initAdapter(this.mData);
            this.mCurrentTitle = this.mData.getDisplayTitleString();
        }
    }

    private void setAnimation() {
        AnimState animState = new AnimState("fromscale");
        ViewProperty viewProperty = ViewProperty.SCALE_X;
        AnimState animStateAdd = animState.add(viewProperty, 0.8500000238418579d);
        ViewProperty viewProperty2 = ViewProperty.SCALE_Y;
        AnimState animStateAdd2 = animStateAdd.add(viewProperty2, 0.8500000238418579d);
        AnimState animStateAdd3 = K2.j.k("toscale", viewProperty, 1.0d).add(viewProperty2, 1.0d);
        AnimState animState2 = new AnimState("fromAlpha");
        ViewProperty viewProperty3 = ViewProperty.ALPHA;
        Folme.useAt(this.mScaleView).state().fromTo(animState2.add(viewProperty3, 0.0d), K2.j.k("toAlpha", viewProperty3, 1.0d), new AnimConfig().setEase(7, 200.0f)).fromTo(animStateAdd2, animStateAdd3, new AnimConfig().setEase(-2, 0.9f, 0.3f));
    }

    private void updateExtraLayout() {
        if (C3290b.U()) {
            initPadOrFlodingCineExtraListLayout(this.mTargetView);
            checkExtraListRecyclerPadding();
        } else {
            if (isLandScape()) {
                initLandscapeCineExtraListLayout(this.mTargetView);
            } else {
                initPortraitCineExtraListLayout(this.mTargetView);
            }
            checkExtraListRecyclerPadding();
        }
    }

    private void updateExtraScale(com.android.camera.data.data.c cVar) {
        hideView();
        this.mTargetView = this.mScaleLayout;
        String string = getString(cVar.getContentDescriptionString());
        this.mScaleLayout.setContentDescription(string);
        this.mScaleView.setContentDescription(string);
        this.mTargetView.setVisibility(0);
    }

    public int getCurrentTitle() {
        return this.mCurrentTitle;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return -7;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.e_c;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "FragmentCineManuallyExtra";
    }

    public void initPadOrFlodingCineExtraListLayout(View view) {
        FrameLayout.LayoutParams layoutParams;
        int i10 = 16;
        if (view == null || (layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        Optional.of((FrameLayout.LayoutParams) this.mRootView.getLayoutParams()).ifPresent(new C0690h1(this, i10));
        if (view == this.mListLayout) {
            layoutParams.topMargin = 0;
            layoutParams.leftMargin = view.getResources().getDimensionPixelSize(R.dimen.bfu) + K2.j.b(1, C3294f.f28101g, 2);
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            int i11 = C3594c.f29859c ? C3294f.f28105k / 8 : C3294f.f28105k / 16;
            if (!C3294f.f28108n) {
                i11 = 0;
            }
            layoutParams.bottomMargin = i11;
            layoutParams.rightMargin = 0;
            layoutParams.gravity = 16;
            view.setLayoutParams(layoutParams);
            view.setRotation(0.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
        if (view == this.mScaleLayout) {
            int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.bg0);
            view.setVisibility(0);
            layoutParams.height = dimensionPixelSize;
            view.setLayoutParams(layoutParams);
            view.setRotation(90.0f);
            float f10 = (-(C3294f.f28101g - dimensionPixelSize)) / 2.0f;
            float f11 = (C3294f.f28100f - dimensionPixelSize) / 2.0f;
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            int dimensionPixelSize2 = C3594c.d() ? C3294f.f28108n ? view.getResources().getDimensionPixelSize(R.dimen.bfy) : view.getResources().getDimensionPixelSize(R.dimen.bfz) : C3294f.f28108n ? view.getResources().getDimensionPixelSize(R.dimen.bg1) : view.getResources().getDimensionPixelSize(R.dimen.bg2);
            view.setTranslationX(f10);
            view.setTranslationY(f11 + dimensionPixelSize2);
        }
        view.requestLayout();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.mRootView = view;
        this.mListLayout = (LinearLayout) view.findViewById(R.id.cine_manually_extra_layout);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.cine_manually_extra_list);
        this.mExtraList = recyclerView;
        recyclerView.setFocusable(false);
        this.mScaleLayout = (LinearLayout) view.findViewById(R.id.cine_extra_scale_layout);
        this.mScaleView = (HorizontalScaleZoomView) view.findViewById(R.id.cine_extra_horizontal_view);
        this.mTargetView = this.mListLayout;
        setAnimation();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void notifyDataChanged(int i10, int i11) {
        RecyclerView.Adapter adapter;
        super.notifyDataChanged(i10, i11);
        RecyclerView recyclerView = this.mExtraList;
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    @Override // V3.Y
    public boolean onBackEvent(int i10) {
        if (i10 == 8) {
            setExtraVisibility(false);
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!isEnableClick()) {
            Log.d(this.TAG, "ignore click due to disabled", new Object[0]);
        } else if (Z3.a.b()) {
            Log.d(this.TAG, "ignore click due to doing action", new Object[0]);
        }
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerVisibilityChange(int i10, int i11, boolean z4) {
    }

    @Override // V3.N0
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public void onCustomWheelScroll(com.android.camera.data.data.c cVar, boolean z4) {
        BaseScaleZoomView.BaseScaleZoomDrawAdapter drawAdapter;
        HorizontalScaleZoomView horizontalScaleZoomView = this.mScaleView;
        if (horizontalScaleZoomView == null || (drawAdapter = horizontalScaleZoomView.getDrawAdapter()) == null) {
            return;
        }
        drawAdapter.onCustomWheelScroll(z4);
        resetData(cVar);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z4) {
        if (this.mListLayout.getVisibility() == 0) {
            G0.impl().ifPresent(new C0685g0(z4, 1));
        }
        super.onHiddenChanged(z4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // i2.InterfaceC2752h
    public void onManuallyDataChanged(com.android.camera.data.data.c cVar, String str, String str2, boolean z4, int i10, int i11) {
        String valueDisplayStringNotFromResource;
        boolean z7 = false;
        if (!isEnableClick() || i10 != this.mCurrentMode) {
            Log.d(this.TAG, "onManuallyDataChanged ignored", new Object[0]);
            return;
        }
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        int moduleIndex = interfaceC1098u0A.getModuleIndex();
        int i12 = this.mCurrentMode;
        if (moduleIndex != i12) {
            Log.w(this.TAG, "onManuallyDataChanged canceled receiver %d sender %d", Integer.valueOf(interfaceC1098u0A.getModuleIndex()), Integer.valueOf(this.mCurrentMode));
            return;
        }
        boolean zEquals = cVar.getComponentValue(i12).equals(cVar.getDefaultValue(this.mCurrentMode));
        switch (cVar.getDisplayTitleString()) {
            case R.string.g5x /* 2132020073 */:
                C1311m0 c1311m0 = (C1311m0) cVar;
                c1311m0.I(i10, str2);
                interfaceC1098u0A.Tb(c1311m0, str, str2, i11);
                valueDisplayStringNotFromResource = (!zEquals || !c1311m0.f21876n0) ? !cVar.mIsDisplayStringFromResourceId ? cVar.getValueDisplayStringNotFromResource(this.mCurrentMode) : getContext().getString(cVar.getValueDisplayString(this.mCurrentMode)) : getContext().getString(R.string.gef);
                break;
            case R.string.g70 /* 2132020174 */:
                D0 d02 = (D0) cVar;
                d02.m(this.mCurrentMode);
                interfaceC1098u0A.fe(d02, str, str2);
                valueDisplayStringNotFromResource = (!zEquals || !cVar.getComponentValue(this.mCurrentMode).equals((byte) 0)) ? !cVar.mIsDisplayStringFromResourceId ? cVar.getValueDisplayStringNotFromResource(this.mCurrentMode) : getContext().getString(cVar.getValueDisplayString(this.mCurrentMode)) : getContext().getString(R.string.geg);
                break;
            case R.string.g_d /* 2132020335 */:
                ((F0) cVar).h(this.mCurrentMode, str2);
                interfaceC1098u0A.k5(i11, str, str2);
                valueDisplayStringNotFromResource = zEquals ? getContext().getString(R.string.gef) : cVar.mIsDisplayStringFromResourceId ? getContext().getString(cVar.getValueDisplayString(this.mCurrentMode)) : cVar.getValueDisplayStringNotFromResource(this.mCurrentMode);
                z7 = true;
                break;
            case R.string.g_w /* 2132020370 */:
                interfaceC1098u0A.ge(i11, str2);
                valueDisplayStringNotFromResource = cVar.getValueDisplayStringNotFromResource(this.mCurrentMode);
                break;
            case R.string.gbw /* 2132020553 */:
                interfaceC1098u0A.T5((C1299g0) cVar, str, str2);
                valueDisplayStringNotFromResource = null;
                break;
            case R.string.gbx /* 2132020555 */:
                interfaceC1098u0A.c6((C1301h0) cVar, str, str2);
                valueDisplayStringNotFromResource = null;
                break;
            case R.string.gd6 /* 2132020638 */:
                ((U0) cVar).k(this.mCurrentMode, str2);
                interfaceC1098u0A.e7(i11, str2, z4);
                valueDisplayStringNotFromResource = !zEquals ? androidx.concurrent.futures.a.g(cVar.getValueDisplayStringNotFromResource(this.mCurrentMode), "K") : getContext().getString(R.string.geh);
                break;
            case R.string.geb /* 2132020734 */:
                A0 a02 = (A0) cVar;
                a02.o(this.mCurrentMode, str2);
                interfaceC1098u0A.Oa(a02, str, str2, i11);
                valueDisplayStringNotFromResource = zEquals ? getContext().getString(R.string.gef) : cVar.mIsDisplayStringFromResourceId ? getContext().getString(cVar.getValueDisplayString(this.mCurrentMode)) : cVar.getValueDisplayStringNotFromResource(this.mCurrentMode);
                z7 = true;
                break;
            case R.string.gf7 /* 2132020789 */:
                E0 e02 = (E0) cVar;
                e02.g(this.mCurrentMode, str2);
                interfaceC1098u0A.Jd(e02, str, str2, i11);
                valueDisplayStringNotFromResource = !zEquals ? getContext().getString(R.string.gee) : getContext().getString(R.string.gec);
                break;
            default:
                valueDisplayStringNotFromResource = null;
                break;
        }
        this.mHandler.removeMessages(2);
        InterfaceC1095t interfaceC1095t = (InterfaceC1095t) g.a.f8386a.c(InterfaceC1095t.class);
        if (interfaceC1095t != null) {
            interfaceC1095t.updateEVState(i10);
        }
        B.impl().ifPresent(new V1.p(20));
        if (interfaceC1095t != null) {
            interfaceC1095t.notifySpecifyDataSetChange(cVar.getDisplayTitleString());
            if (z7) {
                ((B0) Z.a.a().v(B0.class)).getClass();
                interfaceC1095t.notifySpecifyDataSetChange(O9.f.pref_camera_manually_exposure_value_abbr);
            }
        }
        if (C0628t2.f402f.d && cVar.getDisplayTitleString() != R.string.gbx && cVar.getDisplayTitleString() != R.string.gbw) {
            this.mScaleViewContentDescription = getString(cVar.getContentDescriptionString()) + " " + valueDisplayStringNotFromResource;
            this.mHandler.removeMessages(1);
            this.mHandler.sendEmptyMessageDelayed(1, 500L);
        }
        this.mHandler.sendEmptyMessageDelayed(2, 3000L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.mHandler.removeMessages(2);
        this.mHandler.removeMessages(1);
        View view = this.mTargetView;
        if (view != null) {
            view.clearAnimation();
            M.i.d(this.mTargetView);
        }
        if (getView() != null) {
            M.i.d(getView());
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.mNeedAnimation) {
            this.mNeedAnimation = false;
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        updateExtraLayout();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        updateExtraLayout();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(N0.class, this);
        registerBackStack(this);
    }

    @Override // V3.N0
    public /* bridge */ /* synthetic */ void removeExtra() {
    }

    @Override // V3.N0
    public void resetData(com.android.camera.data.data.c cVar) {
        this.mData = cVar;
        if (cVar == null) {
            return;
        }
        initAdapter(cVar);
        this.mCurrentTitle = this.mData.getDisplayTitleString();
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public void setClickEnable(boolean z4) {
        super.setClickEnable(z4);
    }

    public boolean setExtraVisibility(boolean z4) {
        View view = this.mTargetView;
        if (view == null || ((z4 && view.getVisibility() == 0) || !(z4 || this.mTargetView.getVisibility() == 0))) {
            return false;
        }
        this.mTargetView.setVisibility(z4 ? 0 : 8);
        return true;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(N0.class, this);
        unRegisterBackStack(this);
    }

    @Override // V3.N0
    public void updateData() {
        e0.q qVarF = Z.a.f();
        this.mCurrentMode = qVarF.B(qVarF.f21573r);
        com.android.camera.data.data.c cVar = this.mData;
        if (cVar == null) {
            return;
        }
        initAdapter(cVar);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        InterfaceC1095t.impl().ifPresent(new H2(this, 19));
    }

    @Override // V3.N0
    public /* bridge */ /* synthetic */ void updateWithNewValue(int i10, String str) {
    }
}
