package com.xiaomi.mimoji.common.widget.baseview;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes6.dex */
public class BaseLinearSmoothScroller extends RecyclerView.SmoothScroller {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PointF f19452c;
    public final DisplayMetrics d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f19453f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearInterpolator f19451a = new LinearInterpolator();
    public final DecelerateInterpolator b = new DecelerateInterpolator();
    public boolean e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19454g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19455h = 0;

    public BaseLinearSmoothScroller(Context context) {
        this.d = context.getResources().getDisplayMetrics();
    }

    public final int calculateDtToFit(int i10, int i11, int i12, int i13, int i14) {
        if (i14 == -1) {
            return i12 - i10;
        }
        if (i14 != 0) {
            if (i14 == 1) {
                return i13 - i11;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i15 = i12 - i10;
        if (i15 > 0) {
            return i15;
        }
        int i16 = i13 - i11;
        if (i16 < 0) {
            return i16;
        }
        return 0;
    }

    public final int calculateTimeForScrolling(int i10) {
        float fAbs = Math.abs(i10);
        if (!this.e) {
            this.f19453f = 160.0f / this.d.densityDpi;
            this.e = true;
        }
        return (int) Math.ceil(fAbs * this.f19453f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    @JacocoForceIgnore
    public final void onSeekTargetStep(int i10, int i11, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
        if (getChildCount() == 0) {
            stop();
            return;
        }
        int i12 = this.f19454g;
        int i13 = i12 - i10;
        if (i12 * i13 <= 0) {
            i13 = 0;
        }
        this.f19454g = i13;
        int i14 = this.f19455h;
        int i15 = i14 - i11;
        int i16 = i14 * i15 > 0 ? i15 : 0;
        this.f19455h = i16;
        if (i13 == 0 && i16 == 0) {
            PointF pointFComputeScrollVectorForPosition = computeScrollVectorForPosition(getTargetPosition());
            if (pointFComputeScrollVectorForPosition == null || (pointFComputeScrollVectorForPosition.x == 0.0f && pointFComputeScrollVectorForPosition.y == 0.0f)) {
                action.jumpTo(getTargetPosition());
                stop();
                return;
            }
            normalize(pointFComputeScrollVectorForPosition);
            this.f19452c = pointFComputeScrollVectorForPosition;
            this.f19454g = (int) (pointFComputeScrollVectorForPosition.x * 10000.0f);
            this.f19455h = (int) (pointFComputeScrollVectorForPosition.y * 10000.0f);
            action.update((int) (this.f19454g * 1.2f), (int) (this.f19455h * 1.2f), (int) (calculateTimeForScrolling(10000) * 1.2f), this.f19451a);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final void onStart() {
        Log.d("BaseLinearSmoothScrolle", "onStart: ", new Object[0]);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final void onStop() {
        this.f19455h = 0;
        this.f19454g = 0;
        this.f19452c = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
        int i10;
        int iCalculateDtToFit;
        int i11;
        PointF pointF = this.f19452c;
        int iCalculateDtToFit2 = 0;
        if (pointF != null) {
            float f10 = pointF.x;
            if (f10 == 0.0f) {
                i10 = 0;
            } else {
                i10 = f10 > 0.0f ? 1 : -1;
            }
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager == null || !layoutManager.canScrollHorizontally()) {
            iCalculateDtToFit = 0;
        } else {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            iCalculateDtToFit = calculateDtToFit(layoutManager.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, layoutManager.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, layoutManager.getPaddingLeft(), layoutManager.getWidth() - layoutManager.getPaddingRight(), i10);
        }
        PointF pointF2 = this.f19452c;
        if (pointF2 != null) {
            float f11 = pointF2.y;
            if (f11 == 0.0f) {
                i11 = 0;
            } else {
                i11 = f11 > 0.0f ? 1 : -1;
            }
        }
        RecyclerView.LayoutManager layoutManager2 = getLayoutManager();
        if (layoutManager2 != null && layoutManager2.canScrollVertically()) {
            RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) view.getLayoutParams();
            iCalculateDtToFit2 = calculateDtToFit(layoutManager2.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin, layoutManager2.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin, layoutManager2.getPaddingTop(), layoutManager2.getHeight() - layoutManager2.getPaddingBottom(), i11);
        }
        int iCeil = (int) Math.ceil(((double) calculateTimeForScrolling((int) Math.sqrt((iCalculateDtToFit2 * iCalculateDtToFit2) + (iCalculateDtToFit * iCalculateDtToFit)))) / 0.3356d);
        if (iCeil > 0) {
            action.update(-iCalculateDtToFit, -iCalculateDtToFit2, iCeil, this.b);
        }
    }
}
