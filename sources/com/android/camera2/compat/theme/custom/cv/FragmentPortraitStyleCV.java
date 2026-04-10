package com.android.camera2.compat.theme.custom.cv;

import A.C0534a2;
import A.X;
import P0.d;
import V3.B;
import V3.InterfaceC1098u0;
import a6.C1164c;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.AbstractC1286a;
import b0.Q;
import b0.S;
import c5.C1426a;
import com.android.camera.R;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment;
import e0.q;
import f0.C2311m;
import f0.N;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentPortraitStyleCV extends BaseFilterFragment {
    public static final int FRAGMENT_INFO = 206;

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public N getComponentFilterSlide() {
        return (N) Z.a.a().v(S.class);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public int getFilterNone() {
        return d.f6466Y;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public String getFilterValue() {
        AbstractC1286a abstractC1286a = this.mComponentFilter;
        q qVarF = Z.a.f();
        return abstractC1286a.getComponentValue(qVarF.B(qVarF.f21573r));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.ed3;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "FragmentPortraitStyleCV";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BasePanelFragment
    public View getSeekbarView() {
        return this.mCombineSlideView;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    @JacocoIgnore(ignore = false, key = "isPortraitStyleSlideNeeded", type = 0)
    public boolean isNeedShowSlideView() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public boolean isSupportCloudFilter() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.C1();
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public boolean isSupportFilterOff() {
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.ui.AbstractC1571c.e
    public /* bridge */ /* synthetic */ void onClickViewScaleValue(float f10, int i10) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera2.compat.theme.custom.cv.FilterSelectViewCV.onFilterChangeListener
    public void onFilterItemChange(int i10, boolean z4) {
        super.onFilterItemChange(i10, z4);
        updateCarPanningMutual();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.ui.AbstractC1571c.e
    public /* bridge */ /* synthetic */ boolean onInterceptOtherAction() {
        return false;
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    @JacocoIgnore(ignore = false, key = "supportPictureCloudFilter", type = 0)
    public void onResume() {
        super.onResume();
        setSelectedIndicatorBackground();
        this.mRecyclerView.init(this.mComponentFilter, getIndex(), this);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.ui.AbstractC1571c.e
    public /* bridge */ /* synthetic */ void onTouchDownState(int i10) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public void setEffect(int i10, int i11) {
        EffectController.q().R(i11, 0, 0, i10);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public void setFilter(String str, int i10, boolean z4) {
        super.setFilter(str, i10, z4);
        q qVarF = Z.a.f();
        ((Q) this.mComponentFilter).j(qVarF.B(qVarF.f21573r), false);
        selectItem(i10 + 1);
        int i11 = Integer.parseInt(str);
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.x1()) {
            C1164c.a(i11);
        }
        this.mComponentFilter.setComponentValue(this.mCurrentMode, str);
        ((Q) this.mComponentFilter).getClass();
        Q.h(i11);
        InterfaceC1098u0.impl().ifPresent(new C0534a2(24));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public void trackCloudFilterChanged(String str, boolean z4) {
        G4.a.e("attr_click_portrait_style", str, "click", "none");
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public void trackFilterChanged(int i10, boolean z4) {
        G4.a.e("attr_click_portrait_style", C1426a.l(i10), "click", "none");
    }

    @JacocoIgnore(ignore = false, key = "isSupportCarPanningCapture", type = 2)
    public void updateCarPanningMutual() {
        C2311m c2311m = (C2311m) Z.a.i().v(C2311m.class);
        if (c2311m != null) {
            q qVarF = Z.a.f();
            if (c2311m.isSwitchOn(qVarF.B(qVarF.f21573r))) {
                B.impl().ifPresent(new P.a(27));
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.AbstractFragment
    public void updateView4Normal(View view, @Nullable Bundle bundle) {
        super.updateView4Normal(view, bundle);
        if (this.mCurrentMode != 229) {
            this.mSpringBackLayout.getLayoutParams().height = -2;
        } else {
            this.mSpringBackLayout.getLayoutParams().height = X.f(R.dimen.dd_);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getComponentConfigFilter()Lb0/a; */
    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public Q getComponentConfigFilter() {
        return (Q) Z.a.a().v(Q.class);
    }
}
