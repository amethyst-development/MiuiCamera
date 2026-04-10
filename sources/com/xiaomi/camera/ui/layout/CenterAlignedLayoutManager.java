package com.xiaomi.camera.ui.layout;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes3.dex */
public class CenterAlignedLayoutManager extends RecyclerView.LayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18569a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18570c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18571f;

    public final void a(@NonNull RecyclerView.Recycler recycler) {
        int childCount = getChildCount();
        int i10 = 0;
        int i11 = 0;
        boolean z4 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt != null) {
                if (getDecoratedRight(childAt) >= (getLayoutDirection() == 1 ? getPaddingEnd() : getPaddingStart()) && getDecoratedLeft(childAt) <= getParentRight() && getDecoratedBottom(childAt) >= getPaddingTop() && getDecoratedTop(childAt) <= getPaddingBottom()) {
                    if (!z4) {
                        i10 = i12;
                        z4 = true;
                    }
                    i11 = i12;
                }
            }
        }
        for (int i13 = childCount - 1; i13 > i11; i13--) {
            removeAndRecycleViewAt(i13, recycler);
        }
        for (int i14 = i10 - 1; i14 >= 0; i14--) {
            removeAndRecycleViewAt(i14, recycler);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return true;
    }

    public final void fill(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iMin;
        int width;
        int itemCount = state.getItemCount();
        if (itemCount == 0) {
            return;
        }
        int paddingTop = getPaddingTop();
        if (this.e * itemCount <= (getWidth() - getPaddingStart()) - getPaddingEnd()) {
            width = (((getWidth() - getPaddingStart()) - getPaddingEnd()) - (this.e * itemCount)) / 2;
            iMin = 0;
        } else {
            int i10 = this.f18569a;
            int i11 = this.d;
            iMin = i10 >= i11 ? Math.min((i10 - i11) / this.e, itemCount - 1) : 0;
            int i12 = this.f18569a;
            int i13 = this.d;
            width = i12 >= i13 ? -((i12 - i13) % this.e) : i13 - i12;
        }
        if (getLayoutDirection() == 1) {
            int i14 = (itemCount - iMin) - 1;
            int i15 = width;
            while (i14 >= 0 && i15 <= getParentRight()) {
                View viewForPosition = recycler.getViewForPosition(i14);
                addView(viewForPosition);
                measureChildWithMargins(viewForPosition, 0, 0);
                layoutDecoratedWithMargins(viewForPosition, i15, paddingTop, i15 + this.e, paddingTop + this.f18571f);
                i14--;
                i15 += this.e;
            }
            return;
        }
        int i16 = iMin;
        int i17 = width;
        while (i16 < itemCount && i17 <= getParentRight()) {
            View viewForPosition2 = recycler.getViewForPosition(i16);
            addView(viewForPosition2);
            measureChildWithMargins(viewForPosition2, 0, 0);
            layoutDecoratedWithMargins(viewForPosition2, i17, paddingTop, i17 + this.e, paddingTop + this.f18571f);
            i16++;
            i17 += this.e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @JacocoForceIgnore
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public final int getParentRight() {
        int width;
        int paddingEnd;
        if (getLayoutDirection() == 1) {
            width = getWidth();
            paddingEnd = getPaddingStart();
        } else {
            width = getWidth();
            paddingEnd = getPaddingEnd();
        }
        return width - paddingEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getItemCount() == 0) {
            detachAndScrapAttachedViews(recycler);
            return;
        }
        if (getChildCount() == 0) {
            View viewForPosition = recycler.getViewForPosition(0);
            addView(viewForPosition);
            measureChildWithMargins(viewForPosition, 0, 0);
            this.e = getDecoratedMeasuredWidth(viewForPosition);
            this.f18571f = getDecoratedMeasuredHeight(viewForPosition);
            detachAndScrapView(viewForPosition, recycler);
        }
        if (getChildCount() > 0) {
            detachAndScrapAttachedViews(recycler);
        }
        if (state.getItemCount() != 0) {
            if (this.f18570c != getItemCount()) {
                this.f18570c = getItemCount();
                int paddingStart = getPaddingStart();
                this.d = paddingStart;
                this.b = (getPaddingEnd() + ((state.getItemCount() * this.e) + paddingStart)) - getWidth();
                this.f18569a = 0;
                if (getLayoutDirection() == 1) {
                    this.f18569a = this.b;
                }
            }
            fill(recycler, state);
            a(recycler);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @JacocoForceIgnore
    public final int scrollHorizontallyBy(int i10, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() * this.e <= (getWidth() - getPaddingStart()) - getPaddingEnd()) {
            return 0;
        }
        int i11 = this.f18569a;
        this.f18569a = Math.min(Math.max(i10 + i11, 0), this.b);
        if (getChildCount() > 0) {
            detachAndScrapAttachedViews(recycler);
        }
        fill(recycler, state);
        a(recycler);
        return this.f18569a - i11;
    }
}
