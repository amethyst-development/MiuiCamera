package com.android.camera2.compat.theme.custom.mm.top.topbarview;

import android.view.View;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultTopBarLayoutManager extends TopBarView.TopBarLayoutManager {
    private static final String TAG = "TopBarView";

    public DefaultTopBarLayoutManager(boolean z4) {
        super(z4);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.TopBarLayoutManager
    public void fillViews(TopBarView.Recycler recycler, TopBarView.State state) {
        Log.d("TopBarView", "fill child view", new Object[0]);
        this.mLayoutState.mIsPreLayout = state.isPreLayout();
        this.mLayoutState.mOffset = getReverseLayout() ^ isLayoutRTL() ? getWidth() - getPaddingRight() : 0;
        this.mLayoutState.mLayoutDirection = getReverseLayout() ^ isLayoutRTL() ? -1 : 1;
        TopBarView.TopBarLayoutManager.LayoutChunkResult layoutChunkResult = this.mLayoutChunkResult;
        this.mLayoutState.mCurrentPosition = 0;
        while (this.mLayoutState.hasMore(state)) {
            layoutChunkResult.resetInternal();
            layoutChunk(recycler, this.mLayoutState, layoutChunkResult);
            if (layoutChunkResult.mFinished) {
                return;
            }
            TopBarView.TopBarLayoutManager.LayoutState layoutState = this.mLayoutState;
            layoutState.mOffset = (layoutChunkResult.mConsumed * layoutState.mLayoutDirection) + layoutState.mOffset;
        }
    }

    public void layoutChunk(TopBarView.Recycler recycler, TopBarView.TopBarLayoutManager.LayoutState layoutState, TopBarView.TopBarLayoutManager.LayoutChunkResult layoutChunkResult) {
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
        layoutChunkResult.mConsumed = getMeasurementWithMargins(view);
        int paddingTop = getPaddingTop();
        int measuredHeight = view.getMeasuredHeight() + paddingTop;
        if (layoutState.mLayoutDirection == -1) {
            Log.d("TopBarView", "layoutChunk: mLayoutDirection=" + layoutState.mLayoutDirection, new Object[0]);
            int i12 = layoutState.mOffset;
            int i13 = layoutChunkResult.mConsumed;
            int i14 = i12 - i13;
            i11 = i14;
            i10 = i13 + i14;
        } else {
            Log.d("TopBarView", "layoutChunk: mLayoutDirection=" + layoutState.mLayoutDirection, new Object[0]);
            int paddingLeft = getPaddingLeft() + layoutState.mOffset;
            i10 = layoutChunkResult.mConsumed + paddingLeft;
            i11 = paddingLeft;
        }
        if (TopBarView.DEBUG_LOG) {
            StringBuilder sb2 = new StringBuilder("layoutChunk: getDecoratedMeasurement=");
            sb2.append(layoutChunkResult.mConsumed);
            sb2.append(",mOffset: ");
            androidx.concurrent.futures.a.h(sb2, layoutState.mOffset, ",left=", i11, ",top=");
            androidx.concurrent.futures.a.h(sb2, paddingTop, ",right=", i10, ",bottom=");
            sb2.append(measuredHeight);
            sb2.append(",view=");
            sb2.append(view);
            Log.d("TopBarView", sb2.toString(), new Object[0]);
        }
        layoutWithMargins(view, i11, paddingTop, i10, measuredHeight);
    }
}
