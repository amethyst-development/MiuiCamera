package com.android.camera.ui;

import android.graphics.PointF;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public class BasePanelSnapHelper extends SnapHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public OrientationHelper f15952a;

    @Nullable
    public OrientationHelper b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15953c = -1;
    public final int d;

    public BasePanelSnapHelper(int i10) {
        this.d = i10;
    }

    public static int a(@NonNull View view, OrientationHelper orientationHelper, int i10) {
        int decoratedStart;
        int startAfterPadding;
        if (i10 == -1) {
            decoratedStart = (orientationHelper.getDecoratedMeasurement(view) / 2) + orientationHelper.getDecoratedStart(view);
            i10 = orientationHelper.getStartAfterPadding();
            startAfterPadding = orientationHelper.getTotalSpace() / 2;
        } else {
            decoratedStart = orientationHelper.getDecoratedStart(view);
            startAfterPadding = orientationHelper.getStartAfterPadding();
        }
        return decoratedStart - (startAfterPadding + i10);
    }

    @Nullable
    public static View c(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper, int i10) {
        boolean z4 = i10 == -1;
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int startAfterPadding = orientationHelper.getStartAfterPadding();
        if (z4) {
            i10 = orientationHelper.getTotalSpace() / 2;
        }
        int i11 = startAfterPadding + i10;
        int i12 = Integer.MAX_VALUE;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = layoutManager.getChildAt(i13);
            int iAbs = Math.abs((orientationHelper.getDecoratedStart(childAt) + (z4 ? orientationHelper.getDecoratedMeasurement(childAt) / 2 : 0)) - i11);
            if (iAbs < i12) {
                view = childAt;
                i12 = iAbs;
            }
        }
        return view;
    }

    public final int b(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper, int i10, int i11) {
        int[] iArrCalculateScrollDistance = calculateScrollDistance(i10, i11);
        int childCount = layoutManager.getChildCount();
        float f10 = 1.0f;
        if (childCount != 0) {
            View view = null;
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            View view2 = null;
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = layoutManager.getChildAt(i14);
                int position = layoutManager.getPosition(childAt);
                if (position != -1) {
                    if (position < i13) {
                        view = childAt;
                        i13 = position;
                    }
                    if (position > i12) {
                        view2 = childAt;
                        i12 = position;
                    }
                }
            }
            if (view != null && view2 != null) {
                int iMax = Math.max(orientationHelper.getDecoratedEnd(view), orientationHelper.getDecoratedEnd(view2)) - Math.min(orientationHelper.getDecoratedStart(view), orientationHelper.getDecoratedStart(view2));
                if (iMax != 0) {
                    f10 = (iMax * 1.0f) / ((i12 - i13) + 1);
                }
            }
        }
        if (f10 <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrCalculateScrollDistance[0]) > Math.abs(iArrCalculateScrollDistance[1]) ? iArrCalculateScrollDistance[0] : iArrCalculateScrollDistance[1]) / f10);
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = a(view, d(layoutManager), this.f15953c);
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iArr[1] = a(view, getVerticalHelper(layoutManager), this.d);
        } else {
            iArr[1] = 0;
        }
        Log.d("BasePanelSnapHelper", V1.A.g(new StringBuilder("calculateDistanceToFinalSnap "), iArr), new Object[0]);
        return iArr;
    }

    @NonNull
    public final OrientationHelper d(@NonNull RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.b;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.b = OrientationHelper.createHorizontalHelper(layoutManager);
        }
        return this.b;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.canScrollVertically()) {
            return c(layoutManager, getVerticalHelper(layoutManager), this.d);
        }
        if (layoutManager.canScrollHorizontally()) {
            return c(layoutManager, d(layoutManager), this.f15953c);
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: androidx.recyclerview.widget.RecyclerView$LayoutManager */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.SnapHelper
    public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i10, int i11) {
        int itemCount;
        View viewFindSnapView;
        int position;
        int i12;
        PointF pointFComputeScrollVectorForPosition;
        int iB;
        int iB2;
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (itemCount = layoutManager.getItemCount()) == 0 || (viewFindSnapView = findSnapView(layoutManager)) == null || (position = layoutManager.getPosition(viewFindSnapView)) == -1 || (pointFComputeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return -1;
        }
        if (layoutManager.canScrollHorizontally()) {
            iB = b(layoutManager, d(layoutManager), i10, 0);
            if (pointFComputeScrollVectorForPosition.x < 0.0f) {
                iB = -iB;
            }
        } else {
            iB = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iB2 = b(layoutManager, getVerticalHelper(layoutManager), 0, i11);
            if (pointFComputeScrollVectorForPosition.y < 0.0f) {
                iB2 = -iB2;
            }
        } else {
            iB2 = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iB = iB2;
        }
        if (iB == 0) {
            return -1;
        }
        int i13 = position + iB;
        int i14 = i13 >= 0 ? i13 : 0;
        return i14 >= itemCount ? i12 : i14;
    }

    @NonNull
    public final OrientationHelper getVerticalHelper(@NonNull RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.f15952a;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.f15952a = OrientationHelper.createVerticalHelper(layoutManager);
        }
        return this.f15952a;
    }
}
