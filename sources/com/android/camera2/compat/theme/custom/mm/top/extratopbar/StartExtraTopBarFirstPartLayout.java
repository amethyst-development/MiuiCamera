package com.android.camera2.compat.theme.custom.mm.top.extratopbar;

import A.P1;
import android.annotation.SuppressLint;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView;
import java.util.ArrayList;
import java.util.List;
import r2.g;
import s0.C3290b;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class StartExtraTopBarFirstPartLayout implements IExtraTopBarLayout {
    private ExtraTopBarAdapter mAdapter;
    private ExtraTopBarItemDecoration mItemDecoration;
    private TopBarGridLayoutManager mLayoutManager;
    private TopBarRecyclerView mStartExtraRecycleView;

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$updateData$0(List list, g gVar) {
        if (gVar.f27819a == 8388611) {
            list.add(gVar);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout
    public void getViews(List<StrikethroughImageView> list) {
        TopBarRecyclerView topBarRecyclerView = this.mStartExtraRecycleView;
        if (topBarRecyclerView == null || topBarRecyclerView.getChildCount() <= 0) {
            return;
        }
        for (int i10 = 0; i10 < this.mStartExtraRecycleView.getChildCount(); i10++) {
            StrikethroughImageView strikethroughImageView = (StrikethroughImageView) this.mStartExtraRecycleView.getChildAt(i10);
            if (strikethroughImageView.getTag() != null) {
                list.add(strikethroughImageView);
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout
    public void initView(View view) {
        TopBarRecyclerView topBarRecyclerView = (TopBarRecyclerView) view.findViewById(R.id.start_extra_topbar_first_part);
        this.mStartExtraRecycleView = topBarRecyclerView;
        topBarRecyclerView.setItemAnimator(new TopBarItemAnimator());
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout
    public void notifyItemChanged(int i10) {
        ExtraTopBarAdapter extraTopBarAdapter = this.mAdapter;
        if (extraTopBarAdapter != null) {
            extraTopBarAdapter.notifyTopBarItemChanged(i10);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout
    @SuppressLint({"notifyDataSetChanged"})
    public void notifyThemeChanged() {
        ExtraTopBarAdapter extraTopBarAdapter = this.mAdapter;
        if (extraTopBarAdapter != null) {
            extraTopBarAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout
    @SuppressLint({"notifyDataSetChanged"})
    public void updateData(int i10, List<g> list, View.OnClickListener onClickListener, IExtraTopBarUIConfig iExtraTopBarUIConfig) {
        if (this.mAdapter == null) {
            ExtraTopBarAdapter extraTopBarAdapter = new ExtraTopBarAdapter(onClickListener);
            this.mAdapter = extraTopBarAdapter;
            this.mStartExtraRecycleView.setAdapter(extraTopBarAdapter);
        }
        TopBarGridLayoutManager topBarGridLayoutManager = this.mLayoutManager;
        if (topBarGridLayoutManager == null || topBarGridLayoutManager.getSpanCount() != iExtraTopBarUIConfig.getStartSnapCount()) {
            TopBarGridLayoutManager topBarGridLayoutManager2 = new TopBarGridLayoutManager(this.mStartExtraRecycleView.getContext(), iExtraTopBarUIConfig.getStartSnapCount());
            this.mLayoutManager = topBarGridLayoutManager2;
            this.mStartExtraRecycleView.setLayoutManager(topBarGridLayoutManager2);
        }
        ExtraTopBarItemDecoration extraTopBarItemDecoration = this.mItemDecoration;
        if (extraTopBarItemDecoration == null) {
            ExtraTopBarItemDecoration extraTopBarItemDecoration2 = new ExtraTopBarItemDecoration(iExtraTopBarUIConfig.getStartSnapCount(), iExtraTopBarUIConfig.getExtraTopBarItemOffsets(this.mStartExtraRecycleView.getContext()));
            this.mItemDecoration = extraTopBarItemDecoration2;
            this.mStartExtraRecycleView.addItemDecoration(extraTopBarItemDecoration2);
        } else {
            extraTopBarItemDecoration.setCount(iExtraTopBarUIConfig.getStartSnapCount());
            this.mItemDecoration.setExtraTopBarItemOffsets(iExtraTopBarUIConfig.getExtraTopBarItemOffsets(this.mStartExtraRecycleView.getContext()));
        }
        if (list == null || list.size() <= 0) {
            this.mAdapter.setData(null, false);
            this.mStartExtraRecycleView.removeAllViews();
            this.mStartExtraRecycleView.getAdapter().notifyDataSetChanged();
            return;
        }
        ArrayList arrayList = new ArrayList();
        list.stream().forEach(new P1(arrayList, 20));
        if (arrayList.size() > 0) {
            this.mAdapter.setData(arrayList, false);
            this.mAdapter.setMode(i10);
        } else {
            this.mAdapter.setData(null, false);
            this.mStartExtraRecycleView.removeAllViews();
            this.mStartExtraRecycleView.getAdapter().notifyDataSetChanged();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout
    @SuppressLint({"RtlHardcoded"})
    public void updateLayout() {
        super.updateLayout();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mStartExtraRecycleView.getLayoutParams();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3594c.c() || C3299k.c()) {
            layoutParams.setMargins(this.mStartExtraRecycleView.getContext().getResources().getDimensionPixelSize(R.dimen.btz), this.mStartExtraRecycleView.getContext().getResources().getDimensionPixelSize(R.dimen.bu1), 0, 0);
        } else if (C3290b.N()) {
            layoutParams.setMargins(this.mStartExtraRecycleView.getContext().getResources().getDimensionPixelSize(R.dimen.bxv), getMarginTopRelativeMainTopBar(this.mStartExtraRecycleView.getResources()), 0, 0);
        } else if (C3290b.U()) {
            layoutParams.setMargins(getMarginRelateAppBound(this.mStartExtraRecycleView.getContext()), C3290b.D(this.mStartExtraRecycleView.getContext()), 0, 0);
        } else {
            layoutParams.setMargins(this.mStartExtraRecycleView.getContext().getResources().getDimensionPixelSize(R.dimen.btz), getMarginTopRelativeMainTopBar(this.mStartExtraRecycleView.getResources()), 0, 0);
        }
        c3593b.getClass();
        if (C3594c.c()) {
            layoutParams.gravity = GravityCompat.START;
        } else if (C3290b.O() && Z.a.f().K()) {
            layoutParams.gravity = 5;
        } else {
            layoutParams.gravity = 3;
        }
        this.mStartExtraRecycleView.setLayoutParams(layoutParams);
    }
}
