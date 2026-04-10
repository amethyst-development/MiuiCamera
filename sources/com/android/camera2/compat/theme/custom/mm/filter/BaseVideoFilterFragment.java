package com.android.camera2.compat.theme.custom.mm.filter;

import V3.B;
import V3.e1;
import a2.i;
import android.view.View;
import androidx.annotation.NonNull;
import b0.AbstractC1286a;
import b0.W0;
import com.android.camera.R;
import com.android.camera.fragment.beauty.F;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.cv.FilterSelectViewCV;
import e0.q;
import f0.d0;
import f0.s0;
import g0.C2619b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseVideoFilterFragment extends BaseFilterFragment {
    public static final int STATE_HIDE = -1;
    public static final int STATE_SHOW = 1;
    private boolean mChangingFilter;
    protected W0 mDataItemConfig;
    protected s0 mDataItemRunning;
    private Integer mPendingFilterId;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onFilterItemChange$0(e1 e1Var) {
        e1Var.updateConfigItem(208);
    }

    private void updateCurrentIndex() {
        FilterSelectViewCV filterSelectViewCV;
        int index = getIndex();
        AbstractC1286a abstractC1286a = this.mComponentFilter;
        if (abstractC1286a != null && (filterSelectViewCV = this.mRecyclerView) != null) {
            filterSelectViewCV.init(abstractC1286a, index, this);
        }
        this.mCurrentIndex = index + 1;
    }

    private void updateFilterStatus() {
        Integer num = this.mPendingFilterId;
        if (num == null || !this.mChangingFilter) {
            return;
        }
        int iIntValue = num.intValue();
        this.mPendingFilterId = null;
        B bA = B.a();
        if (bA != null) {
            this.mChangingFilter = true;
            try {
                bA.J8(iIntValue);
            } catch (IndexOutOfBoundsException | NumberFormatException e) {
                Log.e(this.TAG, "notifyDataChanged invalid filter id: " + e.getMessage(), new Object[0]);
            }
            this.mChangingFilter = false;
        }
    }

    public abstract int getFilterCategory();

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public int getFilterNone() {
        return P9.B.d(getFilterCategory(), 0);
    }

    public abstract int getMuxerFilterCategory();

    @Override // com.android.camera.fragment.AbstractFragment
    public int getPADLayoutResourceId() {
        return R.layout.eaq;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public void initView(@NonNull View view) {
        super.initView(view);
        this.mRecyclerView.setContentDescription(getString(R.string.f44));
        updateCurrentIndex();
    }

    public boolean isChangingFilter() {
        return this.mChangingFilter;
    }

    public abstract boolean isNeedPersistent();

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public boolean isSupportCloudFilter() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.d7();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public boolean isSupportFilterOff() {
        return isCinematicLUTs();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        updateFilterStatus();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.ui.AbstractC1571c.e
    public /* bridge */ /* synthetic */ void onClickViewScaleValue(float f10, int i10) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mRecyclerView.releaseListener();
        unRegisterProtocol();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera2.compat.theme.custom.cv.FilterSelectViewCV.onFilterChangeListener
    public void onFilterItemChange(int i10, boolean z4) {
        super.onFilterItemChange(i10, z4);
        e1.impl().ifPresent(new i(19));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.ui.AbstractC1571c.e
    public /* bridge */ /* synthetic */ boolean onInterceptOtherAction() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.ui.AbstractC1571c.e
    public /* bridge */ /* synthetic */ void onTouchDownState(int i10) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BaseViewPagerFragment
    @JacocoIgnore(ignore = false, key = "supportVideoCloudFilter", type = 0)
    public void onViewCreatedAndVisibleToUser(boolean z4) {
        String strL;
        super.onViewCreatedAndVisibleToUser(z4);
        if (isAdded()) {
            boolean z7 = ((d0) Z.a.i().v(d0.class)).f21797d0;
            if (!z7) {
                updateFilterStatus();
            }
            updateCurrentIndex();
            this.mSupportCloudFilter = isSupportCloudFilter();
            if (z7) {
                B bA = B.a();
                if (bA == null) {
                    this.mChangingFilter = false;
                    Log.e(this.TAG, "onViewCreatedAndVisibleToUser: configChanges = null, set filterId to HAL", new Object[0]);
                    return;
                }
                this.mChangingFilter = true;
                try {
                    q qVarF = Z.a.f();
                    this.mCurrentMode = qVarF.B(qVarF.f21573r);
                    boolean zIsNeedPersistent = isNeedPersistent();
                    AbstractC1286a componentConfigFilter = getComponentConfigFilter();
                    this.mComponentFilter = componentConfigFilter;
                    String componentValue = componentConfigFilter.getComponentValue(this.mCurrentMode);
                    this.mDataItemConfig = Z.a.a();
                    this.mDataItemRunning = Z.a.i();
                    if ((Integer.valueOf(componentValue).intValue() >> 8) == getMuxerFilterCategory()) {
                        String strZ = C2619b.z(this.mCurrentMode);
                        String strValueOf = String.valueOf(getFilterNone());
                        if (zIsNeedPersistent) {
                            strL = this.mDataItemConfig.l(strZ, strValueOf);
                            this.mDataItemConfig.q(C2619b.z(this.mCurrentMode), componentValue);
                        } else {
                            strL = this.mDataItemRunning.l(strZ, strValueOf);
                            this.mDataItemRunning.q(C2619b.z(this.mCurrentMode), componentValue);
                        }
                        componentValue = strL;
                    }
                    bA.J8(Integer.parseInt(componentValue));
                } catch (IndexOutOfBoundsException | NumberFormatException e) {
                    Log.e(this.TAG, "onViewCreatedAndVisibleToUser invalid filter id: " + e.getMessage(), new Object[0]);
                }
                this.mChangingFilter = false;
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public void setEffect(int i10, int i11) {
        F.c(false);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public void setFilter(String str, int i10, boolean z4) {
        super.setFilter(str, i10, z4);
        int i11 = Integer.parseInt(str);
        selectItem(i10 + 1);
        this.mPendingFilterId = Integer.valueOf(i11);
        B bA = B.a();
        if (bA == null || !bA.X7()) {
            this.mChangingFilter = true;
            Log.e(this.TAG, "setFilter: configChanges = null, set filterId to HAL", new Object[0]);
            return;
        }
        this.mChangingFilter = true;
        try {
            bA.J8(i11);
        } catch (IndexOutOfBoundsException | NumberFormatException e) {
            Log.e(this.TAG, "setFilter invalid filter id: " + e.getMessage(), new Object[0]);
        }
        this.mChangingFilter = false;
    }
}
