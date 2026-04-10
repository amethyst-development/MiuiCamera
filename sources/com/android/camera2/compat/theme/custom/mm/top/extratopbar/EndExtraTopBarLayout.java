package com.android.camera2.compat.theme.custom.mm.top.extratopbar;

import A3.C0740x0;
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
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class EndExtraTopBarLayout implements IExtraTopBarLayout {
    private ExtraTopBarAdapter mAdapter;
    private TopBarRecyclerView mEndExtraRecycleView;
    private ExtraTopBarItemDecoration mItemDecoration;
    private EndTopBarGridLayoutManager mLayoutManager;

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$updateData$0(List list, g gVar) {
        if (gVar.f27819a == 8388613) {
            list.add(gVar);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout
    public void getViews(List<StrikethroughImageView> list) {
        TopBarRecyclerView topBarRecyclerView = this.mEndExtraRecycleView;
        if (topBarRecyclerView == null || topBarRecyclerView.getChildCount() <= 0) {
            return;
        }
        for (int i10 = 0; i10 < this.mEndExtraRecycleView.getChildCount(); i10++) {
            StrikethroughImageView strikethroughImageView = (StrikethroughImageView) this.mEndExtraRecycleView.getChildAt(i10);
            if (strikethroughImageView.getTag() != null) {
                list.add(strikethroughImageView);
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout
    public void initView(View view) {
        TopBarRecyclerView topBarRecyclerView = (TopBarRecyclerView) view.findViewById(R.id.end_extra_top_bar_rv);
        this.mEndExtraRecycleView = topBarRecyclerView;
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
            this.mEndExtraRecycleView.setAdapter(extraTopBarAdapter);
        }
        if (this.mLayoutManager == null || iExtraTopBarUIConfig.getEndSnapCount() != this.mLayoutManager.getSpanCount()) {
            EndTopBarGridLayoutManager endTopBarGridLayoutManager = new EndTopBarGridLayoutManager(this.mEndExtraRecycleView.getContext(), iExtraTopBarUIConfig.getEndSnapCount());
            this.mLayoutManager = endTopBarGridLayoutManager;
            this.mEndExtraRecycleView.setLayoutManager(endTopBarGridLayoutManager);
        }
        ExtraTopBarItemDecoration extraTopBarItemDecoration = this.mItemDecoration;
        if (extraTopBarItemDecoration == null) {
            ExtraTopBarItemDecoration extraTopBarItemDecoration2 = new ExtraTopBarItemDecoration(iExtraTopBarUIConfig.getEndSnapCount(), null);
            this.mItemDecoration = extraTopBarItemDecoration2;
            this.mEndExtraRecycleView.addItemDecoration(extraTopBarItemDecoration2);
        } else {
            extraTopBarItemDecoration.setCount(iExtraTopBarUIConfig.getEndSnapCount());
            this.mItemDecoration.setExtraTopBarItemOffsets(null);
        }
        if (list == null || list.size() <= 0) {
            this.mAdapter.setData(null, false);
            this.mEndExtraRecycleView.removeAllViews();
            this.mEndExtraRecycleView.getAdapter().notifyDataSetChanged();
            return;
        }
        ArrayList arrayList = new ArrayList();
        list.stream().forEach(new C0740x0(arrayList, 25));
        if (arrayList.size() > 0) {
            this.mAdapter.setData(arrayList, false);
            this.mAdapter.setMode(i10);
        } else {
            this.mAdapter.setData(null, false);
            this.mEndExtraRecycleView.removeAllViews();
            this.mEndExtraRecycleView.getAdapter().notifyDataSetChanged();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout
    @SuppressLint({"RtlHardcoded"})
    public void updateLayout() {
        super.updateLayout();
        TopBarRecyclerView topBarRecyclerView = this.mEndExtraRecycleView;
        if (topBarRecyclerView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) topBarRecyclerView.getLayoutParams();
            layoutParams.setMargins(0, this.mEndExtraRecycleView.getResources().getDimensionPixelSize(R.dimen.bu1), this.mEndExtraRecycleView.getResources().getDimensionPixelSize(R.dimen.bu0), 0);
            if (C3290b.U()) {
                layoutParams.rightMargin = getMarginRelateAppBound(this.mEndExtraRecycleView.getContext());
            }
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.c()) {
                layoutParams.gravity = GravityCompat.END;
            } else {
                layoutParams.gravity = 5;
            }
            this.mEndExtraRecycleView.setLayoutParams(layoutParams);
        }
    }
}
