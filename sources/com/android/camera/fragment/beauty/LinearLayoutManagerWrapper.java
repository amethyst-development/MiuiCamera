package com.android.camera.fragment.beauty;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public class LinearLayoutManagerWrapper extends LinearLayoutManager {
    private static final String TAG = "LinearLayoutManagerWrapper";
    private boolean isScrollEnabled;
    private String mRecycleViewFrom;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LinearLayoutManagerWrapper(Context context, String str) {
        super(context);
        this.isScrollEnabled = true;
        this.mRecycleViewFrom = str;
    }

    public boolean canScroll() {
        return canScrollHorizontally() || canScrollVertically();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return this.isScrollEnabled && super.canScrollHorizontally();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this.isScrollEnabled && super.canScrollVertically();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    @JacocoForceIgnore
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            Log.e(TAG, "onLayoutChildren Exception from bussiness: " + this.mRecycleViewFrom, new Object[0]);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    @JacocoForceIgnore
    public int scrollHorizontallyBy(int i10, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollHorizontallyBy(i10, recycler, state);
        } catch (IndexOutOfBoundsException unused) {
            Log.e(TAG, "scrollHorizontallyBy IndexOutOfBoundsException from bussiness: " + this.mRecycleViewFrom, new Object[0]);
            return 0;
        }
    }

    public void setScrollEnabled(boolean z4) {
        this.isScrollEnabled = z4;
    }

    public LinearLayoutManagerWrapper(Context context, int i10, boolean z4, String str) {
        super(context, i10, z4);
        this.isScrollEnabled = true;
        this.mRecycleViewFrom = str;
    }

    @JacocoForceIgnore
    public LinearLayoutManagerWrapper(Context context, AttributeSet attributeSet, int i10, int i11, String str) {
        super(context, attributeSet, i10, i11);
        this.isScrollEnabled = true;
        this.mRecycleViewFrom = str;
    }
}
