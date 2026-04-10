package com.xiaomi.microfilm.vlog.vv.page;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;

/* JADX INFO: loaded from: classes6.dex */
public class PagerGridSnapHelper extends SnapHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f19018a;

    @Override // androidx.recyclerview.widget.SnapHelper
    public final void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        super.attachToRecyclerView(recyclerView);
        this.f19018a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    public final int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view) {
        return layoutManager instanceof PagerGridLayoutManager ? ((PagerGridLayoutManager) layoutManager).d(layoutManager.getPosition(view)) : new int[2];
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final LinearSmoothScroller createSnapScroller(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) {
            return new PagerGridSmoothScroller(this.f19018a);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof PagerGridLayoutManager)) {
            return null;
        }
        PagerGridLayoutManager pagerGridLayoutManager = (PagerGridLayoutManager) layoutManager;
        if (pagerGridLayoutManager.getFocusedChild() != null) {
            return pagerGridLayoutManager.getFocusedChild();
        }
        if (pagerGridLayoutManager.getChildCount() <= 0) {
            return null;
        }
        int iC = pagerGridLayoutManager.c() * pagerGridLayoutManager.f19003f;
        for (int i10 = 0; i10 < pagerGridLayoutManager.getChildCount(); i10++) {
            if (pagerGridLayoutManager.getPosition(pagerGridLayoutManager.getChildAt(i10)) == iC) {
                return pagerGridLayoutManager.getChildAt(i10);
            }
        }
        return pagerGridLayoutManager.getChildAt(0);
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i10, int i11) {
        int i12;
        int i13;
        int iE;
        int i14;
        if (layoutManager == null || !(layoutManager instanceof PagerGridLayoutManager)) {
            return -1;
        }
        PagerGridLayoutManager pagerGridLayoutManager = (PagerGridLayoutManager) layoutManager;
        if (pagerGridLayoutManager.canScrollHorizontally()) {
            if (i10 > 1000) {
                iE = pagerGridLayoutManager.f19015r + 1;
                if (iE >= pagerGridLayoutManager.e()) {
                    iE = pagerGridLayoutManager.e() - 1;
                }
                i14 = pagerGridLayoutManager.f19003f;
                return iE * i14;
            }
            if (i10 >= -1000) {
                return -1;
            }
            int i15 = pagerGridLayoutManager.f19015r - 1;
            i12 = i15 >= 0 ? i15 : 0;
            i13 = pagerGridLayoutManager.f19003f;
            return i13 * i12;
        }
        if (!pagerGridLayoutManager.canScrollVertically()) {
            return -1;
        }
        if (i11 > 1000) {
            iE = pagerGridLayoutManager.f19015r + 1;
            if (iE >= pagerGridLayoutManager.e()) {
                iE = pagerGridLayoutManager.e() - 1;
            }
            i14 = pagerGridLayoutManager.f19003f;
            return iE * i14;
        }
        if (i11 >= -1000) {
            return -1;
        }
        int i16 = pagerGridLayoutManager.f19015r - 1;
        i12 = i16 >= 0 ? i16 : 0;
        i13 = pagerGridLayoutManager.f19003f;
        return i13 * i12;
    }

    @Override // androidx.recyclerview.widget.SnapHelper, androidx.recyclerview.widget.RecyclerView.OnFlingListener
    public final boolean onFling(int i10, int i11) {
        LinearSmoothScroller linearSmoothScrollerCreateSnapScroller;
        int iFindTargetSnapPosition;
        RecyclerView.LayoutManager layoutManager = this.f19018a.getLayoutManager();
        RecyclerView.Adapter adapter = this.f19018a.getAdapter();
        if (layoutManager != null && adapter != null && (Math.abs(i11) > 1000 || Math.abs(i10) > 1000)) {
            boolean z4 = false;
            if ((layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) && (linearSmoothScrollerCreateSnapScroller = createSnapScroller(layoutManager)) != null && (iFindTargetSnapPosition = findTargetSnapPosition(layoutManager, i10, i11)) != -1) {
                linearSmoothScrollerCreateSnapScroller.setTargetPosition(iFindTargetSnapPosition);
                layoutManager.startSmoothScroll(linearSmoothScrollerCreateSnapScroller);
                z4 = true;
            }
            if (z4) {
                return true;
            }
        }
        return false;
    }
}
