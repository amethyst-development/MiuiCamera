package com.android.camera2.compat.theme.custom.mm.top.topbarview;

import A3.C0681f0;
import S0.g;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MenuTopBarLayoutManager extends TopBarView.TopBarLayoutManager {
    private static final String TAG = "TopBarView";
    List<TopBarView.TopBarViewHolder> mLeftViewHolderList = new ArrayList();
    List<TopBarView.TopBarViewHolder> mRightViewHolderList = new ArrayList();

    private void fillLeftViews(List<TopBarView.TopBarViewHolder> list) {
        setReverseLayout(false);
        resetLayoutState();
        TopBarView.TopBarLayoutManager.LayoutChunkResult layoutChunkResult = this.mLayoutChunkResult;
        if (list.size() <= 0) {
            return;
        }
        list.stream().forEach(new g(2, this, layoutChunkResult));
    }

    private void fillRightViews(List<TopBarView.TopBarViewHolder> list) {
        setReverseLayout(true);
        resetLayoutState();
        TopBarView.TopBarLayoutManager.LayoutChunkResult layoutChunkResult = this.mLayoutChunkResult;
        if (list.size() <= 0) {
            return;
        }
        list.stream().forEach(new C0681f0(5, this, layoutChunkResult));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fillLeftViews$0(TopBarView.TopBarLayoutManager.LayoutChunkResult layoutChunkResult, TopBarView.TopBarViewHolder topBarViewHolder) {
        Log.d("TopBarView", "fillLeftViews: viewHolder=" + topBarViewHolder, new Object[0]);
        layoutChunkResult.resetInternal();
        layoutChunk(topBarViewHolder, this.mLayoutState, layoutChunkResult);
        if (layoutChunkResult.mFinished) {
            return;
        }
        TopBarView.TopBarLayoutManager.LayoutState layoutState = this.mLayoutState;
        int i10 = (layoutChunkResult.mConsumed * layoutState.mLayoutDirection) + layoutState.mOffset;
        layoutState.mOffset = i10;
        layoutState.mOffset = (int) ((this.mTopBarView.getStartLayoutItemMarginStart() * this.mLayoutState.mLayoutDirection) + i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fillRightViews$1(TopBarView.TopBarLayoutManager.LayoutChunkResult layoutChunkResult, TopBarView.TopBarViewHolder topBarViewHolder) {
        Log.d("TopBarView", "fillRightViews: viewHolder=" + topBarViewHolder, new Object[0]);
        layoutChunkResult.resetInternal();
        layoutChunk(topBarViewHolder, this.mLayoutState, layoutChunkResult);
        if (layoutChunkResult.mFinished) {
            return;
        }
        TopBarView.TopBarLayoutManager.LayoutState layoutState = this.mLayoutState;
        int i10 = (layoutChunkResult.mConsumed * layoutState.mLayoutDirection) + layoutState.mOffset;
        layoutState.mOffset = i10;
        layoutState.mOffset = (int) ((this.mTopBarView.getEndLayoutItemMarginStart() * this.mLayoutState.mLayoutDirection) + i10);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.TopBarLayoutManager
    public void detachAndScrapAttachedViews(@NonNull TopBarView.Recycler recycler) {
        super.detachAndScrapAttachedViews(recycler);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.TopBarLayoutManager
    public void fillViews(TopBarView.Recycler recycler, TopBarView.State state) {
        this.mLayoutState.mIsPreLayout = state.isPreLayout();
        this.mLayoutState.mCurrentPosition = 0;
        this.mLeftViewHolderList.clear();
        this.mRightViewHolderList.clear();
        while (this.mLayoutState.hasMore(state)) {
            TopBarView.TopBarViewHolder next = this.mLayoutState.next(recycler);
            if (next.getGravity() == 8388611) {
                this.mLeftViewHolderList.add(next);
            } else if (next.getGravity() == 8388613) {
                this.mRightViewHolderList.add(next);
            } else {
                Log.w("TopBarView", "View has not been assigned a layout position！", new Object[0]);
            }
        }
        fillLeftViews(this.mLeftViewHolderList);
        fillRightViews(this.mRightViewHolderList);
    }

    public void layoutChunk(TopBarView.TopBarViewHolder topBarViewHolder, TopBarView.TopBarLayoutManager.LayoutState layoutState, TopBarView.TopBarLayoutManager.LayoutChunkResult layoutChunkResult) {
        int i10;
        int i11;
        Log.d("TopBarView", "layoutChunk", new Object[0]);
        View view = topBarViewHolder.itemView;
        if (view == null) {
            layoutChunkResult.mFinished = true;
            return;
        }
        addView(view);
        measureChildWithMargins(view);
        int measurementWithMargins = getMeasurementWithMargins(view);
        int measurementHeightMargins = getMeasurementHeightMargins(view);
        layoutChunkResult.mConsumed = measurementWithMargins;
        int measuredHeight = ((getTopBarView().getMeasuredHeight() - measurementHeightMargins) / 2) + getPaddingTop();
        int i12 = measuredHeight + measurementHeightMargins;
        if (layoutState.mLayoutDirection == -1) {
            int i13 = layoutState.mOffset;
            i11 = layoutChunkResult.mConsumed;
            i10 = i13 - i11;
        } else {
            i10 = layoutState.mOffset;
            i11 = layoutChunkResult.mConsumed;
        }
        int i14 = i11 + i10;
        int i15 = i10;
        if (TopBarView.DEBUG_LOG) {
            StringBuilder sb2 = new StringBuilder("layoutChunk: getDecoratedMeasurement=");
            sb2.append(layoutChunkResult.mConsumed);
            sb2.append(",mOffset: ");
            androidx.concurrent.futures.a.h(sb2, layoutState.mOffset, ",left=", i15, ",top=");
            androidx.concurrent.futures.a.h(sb2, measuredHeight, ",right=", i14, ",bottom=");
            sb2.append(i12);
            sb2.append(",view=");
            sb2.append(view);
            Log.d("TopBarView", sb2.toString(), new Object[0]);
        }
        layoutWithMargins(view, i15, measuredHeight, i14, i12);
    }
}
