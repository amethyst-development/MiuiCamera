package com.android.camera.fragment.top;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class MenuGridSnapHelper extends SnapHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OrientationHelper f14845a;
    public RecyclerView b;

    public class a extends LinearSmoothScroller {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 40.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
        public final void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
            MenuGridSnapHelper menuGridSnapHelper = MenuGridSnapHelper.this;
            RecyclerView.LayoutManager layoutManager = menuGridSnapHelper.b.getLayoutManager();
            Objects.requireNonNull(layoutManager);
            int[] iArrCalculateDistanceToFinalSnap = menuGridSnapHelper.calculateDistanceToFinalSnap(layoutManager, view);
            int i10 = iArrCalculateDistanceToFinalSnap[0];
            int i11 = iArrCalculateDistanceToFinalSnap[1];
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i10), Math.abs(i11)));
            if (iCalculateTimeForDeceleration > 0) {
                action.update(i10, i11, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
            }
        }
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        this.b = recyclerView;
        super.attachToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            if (this.f14845a == null) {
                this.f14845a = OrientationHelper.createHorizontalHelper(layoutManager);
            }
            OrientationHelper orientationHelper = this.f14845a;
            iArr[0] = orientationHelper.getDecoratedStart(view) - orientationHelper.getStartAfterPadding();
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    public final LinearSmoothScroller createSnapScroller(@NonNull RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) {
            return new a(this.b.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
        if (this.f14845a == null) {
            this.f14845a = OrientationHelper.createHorizontalHelper(layoutManager);
        }
        OrientationHelper orientationHelper = this.f14845a;
        boolean zB = Xb.I.b(this.b.getContext());
        int iFindLastVisibleItemPosition = zB ? ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() : ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        if (iFindLastVisibleItemPosition == -1 || ((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition() == layoutManager.getItemCount() - 1) {
            return null;
        }
        View viewFindViewByPosition = layoutManager.findViewByPosition(iFindLastVisibleItemPosition);
        if (orientationHelper.getDecoratedEnd(viewFindViewByPosition) < orientationHelper.getDecoratedMeasurement(viewFindViewByPosition) / 2 || orientationHelper.getDecoratedEnd(viewFindViewByPosition) <= 0) {
            return layoutManager.findViewByPosition(zB ? iFindLastVisibleItemPosition - 4 : iFindLastVisibleItemPosition + 4);
        }
        return viewFindViewByPosition;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r18v0, resolved type: androidx.recyclerview.widget.RecyclerView$LayoutManager */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ec  */
    @Override // androidx.recyclerview.widget.SnapHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i10, int i11) {
        int itemCount;
        View viewFindSnapView;
        int position;
        int i12;
        PointF pointFComputeScrollVectorForPosition;
        int i13;
        int i14;
        int iFloor;
        float f10;
        int i15;
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (itemCount = layoutManager.getItemCount()) == 0 || (viewFindSnapView = findSnapView(layoutManager)) == null || (position = layoutManager.getPosition(viewFindSnapView)) == -1 || (pointFComputeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return -1;
        }
        int width = layoutManager.getWidth();
        if (this.f14845a == null) {
            this.f14845a = OrientationHelper.createHorizontalHelper(layoutManager);
        }
        int decoratedMeasurement = width / this.f14845a.getDecoratedMeasurement(viewFindSnapView);
        int i16 = 0;
        if (layoutManager.canScrollHorizontally()) {
            if (this.f14845a == null) {
                this.f14845a = OrientationHelper.createHorizontalHelper(layoutManager);
            }
            OrientationHelper orientationHelper = this.f14845a;
            int[] iArrCalculateScrollDistance = calculateScrollDistance(i10, 0);
            int childCount = layoutManager.getChildCount();
            if (childCount == 0) {
                i13 = i12;
            } else {
                View view = null;
                int i17 = Integer.MIN_VALUE;
                int i18 = Integer.MAX_VALUE;
                View view2 = null;
                while (i16 < childCount) {
                    View childAt = layoutManager.getChildAt(i16);
                    int i19 = i12;
                    if (childAt != null && layoutManager.getPosition(childAt) != -1) {
                        int position2 = layoutManager.getPosition(childAt);
                        if (position2 < i18) {
                            i18 = position2;
                            view = childAt;
                        }
                        if (position2 > i17) {
                            i17 = position2;
                            view2 = childAt;
                        }
                    }
                    i16++;
                    i12 = i19;
                }
                i13 = i12;
                if (view == null || view2 == null) {
                    f10 = 1.0f;
                } else {
                    int iMax = Math.max(orientationHelper.getDecoratedEnd(view), orientationHelper.getDecoratedEnd(view2)) - Math.min(orientationHelper.getDecoratedStart(view), orientationHelper.getDecoratedStart(view2));
                    if (iMax != 0) {
                        f10 = (iMax * 1.0f) / ((i17 - i18) + 1);
                    }
                }
                if (f10 > 0.0f) {
                    iFloor = 0;
                    i14 = 0;
                } else {
                    i14 = 0;
                    iFloor = (int) (iArrCalculateScrollDistance[0] > 0 ? Math.floor(r0 / f10) : Math.ceil(r0 / f10));
                }
                if (iFloor > decoratedMeasurement) {
                    iFloor = decoratedMeasurement;
                }
                i15 = -decoratedMeasurement;
                if (iFloor < i15) {
                    iFloor = i15;
                }
                if (pointFComputeScrollVectorForPosition.x < 0.0f) {
                    iFloor = -iFloor;
                }
            }
            f10 = 1.0f;
            if (f10 > 0.0f) {
            }
            if (iFloor > decoratedMeasurement) {
            }
            i15 = -decoratedMeasurement;
            if (iFloor < i15) {
            }
            if (pointFComputeScrollVectorForPosition.x < 0.0f) {
            }
        } else {
            i13 = i12;
            i14 = 0;
            iFloor = 0;
        }
        if (iFloor == 0) {
            return -1;
        }
        int i20 = position + iFloor;
        int i21 = i20 < 0 ? i14 : i20;
        return i21 >= itemCount ? i13 : i21;
    }
}
