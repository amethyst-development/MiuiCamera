package com.android.camera2.compat.theme.custom.mm.filter;

import Nc.f;
import P9.B;
import Ui.g;
import Xb.I;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import b0.AbstractC1286a;
import b0.J;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.fragment.BaseFilterItemAdapter;
import com.android.camera.fragment.BaseHeaderFilterItemAdapter;
import com.android.camera.fragment.O;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.cv.FilterSelectViewCV;
import e0.q;
import f0.W;
import g0.C2619b;
import java.lang.reflect.GenericDeclaration;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentMasterFilterMM extends BaseVideoFilterFragment {
    private boolean mIsScrollIdle = true;
    private O mOriginEffectName;
    private LinearLayout mOriginFrameLayout;
    private ImageView mOriginImageView;

    private void hideOriginalView() {
        this.mOriginImageView.setVisibility(4);
        this.mOriginEffectName.a().setVisibility(C3290b.Y() ? 8 : 4);
        this.mOriginFrameLayout.setClickable(false);
    }

    private void initOriginView(View view, com.android.camera.data.data.c cVar) {
        this.mOriginFrameLayout = (LinearLayout) view.findViewById(R.id.filter_original);
        this.mOriginImageView = (ImageView) view.findViewById(R.id.effect_item_image);
        this.mOriginEffectName = MiThemeCompat.getImpl().getOperationPopUpNewStyle().initEffectNameItemView(this.mOriginFrameLayout);
        this.mOriginFrameLayout.setImportantForAccessibility(0);
        this.mOriginFrameLayout.setOnClickListener(new f(this, 1));
        if (!cVar.getItems().isEmpty()) {
            d dVar = cVar.getItems().get(0);
            if (P0.f.f(dVar.f12804p)) {
                this.mEffectItemAdapter.setImageDrawable(this.mOriginImageView, cVar.getItems().get(0).f12811w);
            } else {
                this.mOriginImageView.setImageResource(dVar.f12793c);
            }
            this.mOriginEffectName.b(this.mFilterDataList, P0.f.f(dVar.f12804p));
        }
        this.mEffectItemAdapter.updateEffectNameSelectState(this.mOriginEffectName, false);
        hideOriginalView();
    }

    private boolean isNeedShowOriginalView() {
        if (this.mLayoutManager.findFirstVisibleItemPosition() == 0) {
            View viewFindViewByPosition = this.mLayoutManager.findViewByPosition(0);
            if (viewFindViewByPosition == null) {
                return false;
            }
            Rect rectG = C3290b.g(7);
            if (C3290b.U() || C3290b.Y() || viewFindViewByPosition.getLeft() > (-((rectG.width() - getResources().getDimensionPixelSize(R.dimen.dhp)) / 2))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initOriginView$1(View view) {
        selectOriginalFilter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view, int i10, int i11, int i12, int i13) {
        setFilterEdgeFlags();
    }

    private void selectOriginalFilter() {
        AbstractC1286a abstractC1286a;
        RecyclerView.LayoutManager layoutManager;
        View viewFindSnapView;
        if (this.mIsScrollIdle && this.mRecyclerView.isEnabled() && (abstractC1286a = this.mComponentFilter) != null) {
            abstractC1286a.getItems();
            if (Z3.a.b() || !Z3.a.g() || (layoutManager = this.mRecyclerView.getLayoutManager()) == null || (viewFindSnapView = this.mRecyclerView.getSnapHelper().findSnapView(layoutManager)) == null) {
                return;
            }
            int childAdapterPosition = this.mRecyclerView.getChildAdapterPosition(viewFindSnapView);
            this.mRecyclerView.setOnclickStatus(true);
            if (isVerType() || C3290b.Y()) {
                this.mRecyclerView.smoothScrollBy(0, (childAdapterPosition - 1) * (getResources().getDimensionPixelSize(R.dimen.ddh) + getResources().getDimensionPixelSize(R.dimen.d65)), new g());
            } else {
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ddo);
                FilterSelectViewCV filterSelectViewCV = this.mRecyclerView;
                int i10 = childAdapterPosition - 1;
                if (!I.b(getContext())) {
                    i10 = -i10;
                }
                filterSelectViewCV.smoothScrollBy(i10 * dimensionPixelSize, 0, new g());
            }
            onFilterItemChange(0, true);
        }
    }

    private void setFilterEdgeFlags() {
        if (this.mRecyclerView.getSnapHelper() != null) {
            int edgeFlags = this.mSpringBackLayout.getEdgeFlags();
            if (isNeedShowOriginalView()) {
                showOriginalView();
                this.mSpringBackLayout.setEdgeFlags((C3290b.U() || C3290b.Y()) ? 8 : I.b(getContext()) ? 4 : 1);
            } else {
                hideOriginalView();
                this.mSpringBackLayout.setEdgeFlags(0);
            }
            if (this.mSpringBackLayout.getEdgeFlags() != edgeFlags) {
                this.mSpringBackLayout.invalidate();
            }
        }
    }

    private void showOriginalView() {
        this.mOriginEffectName.a().setVisibility(C3290b.Y() ? 8 : 0);
        this.mOriginImageView.setVisibility(0);
        this.mOriginFrameLayout.setClickable(true);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public AbstractC1286a getComponentConfigFilter() {
        T9.b bVarI;
        GenericDeclaration genericDeclaration;
        if (J.j(this.mCurrentMode)) {
            bVarI = Z.a.a();
            genericDeclaration = J.class;
        } else {
            bVarI = Z.a.i();
            genericDeclaration = W.class;
        }
        return (AbstractC1286a) bVarI.v(genericDeclaration);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseVideoFilterFragment
    public int getFilterCategory() {
        return 7;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public String getFilterValue() {
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        this.mCurrentMode = iB;
        boolean zJ = J.j(iB);
        String componentValue = this.mComponentFilter.getComponentValue(this.mCurrentMode);
        this.mDataItemConfig = Z.a.a();
        this.mDataItemRunning = Z.a.i();
        if ((P0.f.f(componentValue) ? Integer.valueOf(componentValue).intValue() >> 12 : Integer.valueOf(componentValue).intValue() >> 8) != 18) {
            return componentValue;
        }
        String strZ = C2619b.z(this.mCurrentMode);
        String strValueOf = String.valueOf(B.d(7, 0));
        return zJ ? this.mDataItemConfig.l(strZ, strValueOf) : this.mDataItemRunning.l(strZ, strValueOf);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return 16777207;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "FragmentMasterFilterMM";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseVideoFilterFragment
    public int getMuxerFilterCategory() {
        return 18;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseVideoFilterFragment, com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        initOriginView(view, this.mComponentFilter);
        this.mSpringBackLayout.setScrollOrientation(isVerType() ? 2 : 1);
        this.mSpringBackLayout.E(new float[]{0.0f, 0.8f, 0.9f, 1.0f}, new int[]{ViewCompat.MEASURED_STATE_MASK, ViewCompat.MEASURED_STATE_MASK, -1728053248, 0});
        this.mRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.android.camera2.compat.theme.custom.mm.filter.FragmentMasterFilterMM.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
                super.onScrollStateChanged(recyclerView, i10);
                FragmentMasterFilterMM.this.mIsScrollIdle = i10 == 0;
            }
        });
        this.mRecyclerView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.android.camera2.compat.theme.custom.mm.filter.c
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view2, int i10, int i11, int i12, int i13) {
                this.f17301a.lambda$initView$0(view2, i10, i11, i12, i13);
            }
        });
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseVideoFilterFragment
    public boolean isNeedPersistent() {
        return J.j(this.mCurrentMode);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public void notifyItemChanged(int i10, int i11) {
        super.notifyItemChanged(i10, i11);
        FilterSelectViewCV filterSelectViewCV = this.mRecyclerView;
        if (filterSelectViewCV == null || this.mEffectItemAdapter == null) {
            return;
        }
        BaseFilterItemAdapter.EffectItemHolder effectItemHolder = (BaseFilterItemAdapter.EffectItemHolder) filterSelectViewCV.findViewHolderForAdapterPosition(i10 + 1);
        if (effectItemHolder != null) {
            this.mEffectItemAdapter.updateEffectNameSelectState(effectItemHolder.mEffectName, false);
        }
        BaseFilterItemAdapter.EffectItemHolder effectItemHolder2 = (BaseFilterItemAdapter.EffectItemHolder) this.mRecyclerView.findViewHolderForAdapterPosition(i11 + 1);
        if (effectItemHolder2 != null) {
            this.mEffectItemAdapter.updateEffectNameSelectState(effectItemHolder2.mEffectName, true);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        BaseHeaderFilterItemAdapter baseHeaderFilterItemAdapter = this.mEffectItemAdapter;
        if (baseHeaderFilterItemAdapter != null) {
            baseHeaderFilterItemAdapter.updateEffectNameColor(this.mOriginEffectName);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseVideoFilterFragment, com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.ui.AbstractC1571c.e
    public /* bridge */ /* synthetic */ void onClickViewScaleValue(float f10, int i10) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseVideoFilterFragment, com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseVideoFilterFragment, com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.ui.AbstractC1571c.e
    public /* bridge */ /* synthetic */ boolean onInterceptOtherAction() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseVideoFilterFragment, com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.ui.AbstractC1571c.e
    public /* bridge */ /* synthetic */ void onTouchDownState(int i10) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.BaseViewPagerFragment
    public void toRightOrLeftSlideView(boolean z4) {
        super.toRightOrLeftSlideView(z4);
        if (isAdded()) {
            this.mOriginFrameLayout.startAnimation(AnimationUtils.loadAnimation(getContext(), z4 ? R.anim.bn : R.anim.bo));
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4GalleryMode(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mOriginFrameLayout.getLayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.ddh);
        this.mOriginFrameLayout.setLayoutParams(layoutParams);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4LaptopMode(view, bundle);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public void updateSelectFilter(int i10) {
        FilterSelectViewCV filterSelectViewCV;
        if (!this.mIsScrollIdle || (filterSelectViewCV = this.mRecyclerView) == null || filterSelectViewCV.getLayoutManager() == null) {
            return;
        }
        super.updateSelectFilter(i10);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.AbstractFragment
    public void updateView4Normal(View view, @Nullable Bundle bundle) {
        super.updateView4Normal(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mOriginFrameLayout.getLayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.ddh);
        this.mOriginFrameLayout.setLayoutParams(layoutParams);
        setFilterEdgeFlags();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public void updateView4Pad(View view, @Nullable Bundle bundle) {
        super.updateView4Pad(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mOriginFrameLayout.getLayoutParams();
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = 0;
        this.mOriginFrameLayout.setLayoutParams(layoutParams);
        setFilterEdgeFlags();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public void updateView4SecondScreen(View view, @Nullable Bundle bundle) {
        super.updateView4SecondScreen(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mOriginFrameLayout.getLayoutParams();
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.dfc);
        this.mOriginFrameLayout.setLayoutParams(layoutParams);
        setFilterEdgeFlags();
    }
}
