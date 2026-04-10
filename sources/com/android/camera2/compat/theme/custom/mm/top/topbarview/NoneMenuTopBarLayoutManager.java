package com.android.camera2.compat.theme.custom.mm.top.topbarview;

import android.view.View;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView;

/* JADX INFO: loaded from: classes2.dex */
public class NoneMenuTopBarLayoutManager extends TopBarView.TopBarLayoutManager {
    private static final String TAG = "TopBarView";

    private void layoutChunk(TopBarView.Recycler recycler, TopBarView.TopBarLayoutManager.LayoutState layoutState, TopBarView.TopBarLayoutManager.LayoutChunkResult layoutChunkResult, TopBarView.State state) {
        int i10;
        int i11;
        Log.d("TopBarView", "layoutChunk", new Object[0]);
        View view = layoutState.next(recycler).itemView;
        if (view == null) {
            layoutChunkResult.mFinished = true;
            return;
        }
        addView(view);
        measureChildWithMargins(view);
        int measurementWithMargins = getMeasurementWithMargins(view);
        int itemCount = state.getItemCount() - 1;
        if (itemCount != 0) {
            layoutChunkResult.mItemSpaceSize = (int) ((((this.mTopBarView.getMeasuredWidth() - (getPaddingRight() + getPaddingLeft())) - (state.getItemCount() * measurementWithMargins)) - (this.mTopBarView.getStartLayoutItemMarginStart() * 2.0f)) / itemCount);
        }
        layoutChunkResult.mConsumed = measurementWithMargins;
        Log.d("TopBarView", "layoutChunk: mLayoutDirection=" + layoutState.mLayoutDirection, new Object[0]);
        int measurementHeightMargins = getMeasurementHeightMargins(view);
        int measuredHeight = ((getTopBarView().getMeasuredHeight() - measurementHeightMargins) / 2) + getPaddingTop();
        int i12 = measuredHeight + measurementHeightMargins;
        if (layoutState.mLayoutDirection == -1) {
            int i13 = layoutState.mOffset;
            int i14 = layoutChunkResult.mConsumed;
            int i15 = i13 - i14;
            i11 = i15;
            i10 = i14 + i15;
        } else {
            int paddingLeft = getPaddingLeft() + layoutState.mOffset;
            i10 = layoutChunkResult.mConsumed + paddingLeft;
            i11 = paddingLeft;
        }
        if (TopBarView.DEBUG_LOG) {
            StringBuilder sb2 = new StringBuilder("layoutChunk: getDecoratedMeasurement=");
            sb2.append(layoutChunkResult.mConsumed);
            sb2.append(",mOffset: ");
            sb2.append(layoutState.mOffset);
            sb2.append(",mItemSpaceSize: ");
            androidx.concurrent.futures.a.h(sb2, layoutChunkResult.mItemSpaceSize, ",left=", i11, ",top=");
            androidx.concurrent.futures.a.h(sb2, measuredHeight, ",right=", i10, ",bottom=");
            sb2.append(i12);
            sb2.append(",view=");
            sb2.append(view);
            Log.d("TopBarView", sb2.toString(), new Object[0]);
        }
        layoutWithMargins(view, i11, measuredHeight, i10, i12);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.TopBarLayoutManager
    public void fillViews(TopBarView.Recycler recycler, TopBarView.State state) {
        Log.d("TopBarView", "fill child view", new Object[0]);
        this.mLayoutState.mIsPreLayout = state.isPreLayout();
        resetLayoutState();
        TopBarView.TopBarLayoutManager.LayoutChunkResult layoutChunkResult = this.mLayoutChunkResult;
        if (state.getItemCount() == 1) {
            int measuredWidth = getTopBarView().getMeasuredWidth();
            TopBarView.TopBarViewHolder viewForPosition = recycler.getViewForPosition(0);
            measureChildWithMargins(viewForPosition.itemView);
            if (viewForPosition.getConfigItem() == 217) {
                if (isLayoutRTL()) {
                    this.mLayoutState.mOffset = (int) (this.mTopBarView.getStartLayoutItemMarginStart() + r4.getMeasuredWidth());
                } else {
                    this.mLayoutState.mOffset = (int) ((measuredWidth - r4.getMeasuredWidth()) - this.mTopBarView.getStartLayoutItemMarginStart());
                }
            }
        }
        this.mLayoutState.mCurrentPosition = 0;
        while (this.mLayoutState.hasMore(state)) {
            layoutChunkResult.resetInternal();
            layoutChunk(recycler, this.mLayoutState, layoutChunkResult, state);
            if (layoutChunkResult.mFinished) {
                return;
            }
            TopBarView.TopBarLayoutManager.LayoutState layoutState = this.mLayoutState;
            int i10 = layoutState.mOffset;
            int i11 = layoutChunkResult.mConsumed;
            int i12 = layoutState.mLayoutDirection;
            layoutState.mOffset = (layoutChunkResult.mItemSpaceSize * i12) + (i11 * i12) + i10;
        }
    }
}
