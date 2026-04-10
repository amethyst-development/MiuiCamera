package com.android.camera2.compat.theme.custom.mm.manually.view;

import Ui.g;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import j6.C2796a;
import miuix.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DiverseRecyclerView extends RecyclerView implements ViewTreeObserver.OnGlobalLayoutListener {
    protected int mCurIndex;
    protected boolean mInit;
    protected boolean mIsOnclick;
    protected CenterSnapHelper mSnapHelper;

    public class CenterSnapHelper extends LinearSnapHelper {
        public CenterSnapHelper() {
        }

        @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
        public int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view) {
            return super.calculateDistanceToFinalSnap(layoutManager, view);
        }

        @Override // androidx.recyclerview.widget.SnapHelper
        public int[] calculateScrollDistance(int i10, int i11) {
            return super.calculateScrollDistance(i10, i11);
        }

        @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
        public View findSnapView(RecyclerView.LayoutManager layoutManager) {
            return super.findSnapView(layoutManager);
        }

        @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
        public int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i10, int i11) {
            return super.findTargetSnapPosition(layoutManager, i10, i11);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DiverseRecyclerView(@NonNull Context context) {
        super(context);
        this.mInit = false;
        this.mIsOnclick = false;
    }

    @JacocoForceIgnore
    public int getSelectedIndex(int i10) {
        return this.mSnapHelper.findSnapView((LinearLayoutManager) getLayoutManager()) == null ? i10 : getChildAdapterPosition(r0) - 1;
    }

    public CenterSnapHelper getSnapHelper() {
        return this.mSnapHelper;
    }

    public void initializeRecyclerView(int i10) {
        this.mCurIndex = i10;
        if (this.mSnapHelper == null) {
            CenterSnapHelper centerSnapHelper = new CenterSnapHelper();
            this.mSnapHelper = centerSnapHelper;
            centerSnapHelper.attachToRecyclerView(this);
        }
        this.mInit = false;
        getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    public boolean isSameIndex(int i10, int i11) {
        return i10 == i11;
    }

    public void moveToPosition() {
        View viewFindSnapView;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) getLayoutManager();
        if (linearLayoutManager == null || (viewFindSnapView = this.mSnapHelper.findSnapView(linearLayoutManager)) == null) {
            return;
        }
        int[] iArrCalculateDistanceToFinalSnap = this.mSnapHelper.calculateDistanceToFinalSnap(linearLayoutManager, viewFindSnapView);
        scroll(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1]);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (this.mInit) {
            return;
        }
        moveToPosition();
        this.mInit = true;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (getAdapter() == null) {
            return;
        }
        accessibilityNodeInfo.setScrollable(true);
        int i10 = this.mCurIndex;
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, -1.0f, getAdapter().getItemCount(), i10));
        C2796a.f(accessibilityNodeInfo, getContext().getString(R.string.eu1));
    }

    @Override // androidx.recyclerview.widget.SpringRecyclerView, androidx.recyclerview.widget.RemixRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.mIsOnclick && getScrollState() == 2) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // miuix.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.SpringRecyclerView, androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i10) {
        super.onScrollStateChanged(i10);
    }

    @Override // miuix.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int i10, int i11) {
        super.onScrolled(i10, i11);
        if (this.mInit && !this.mIsOnclick) {
            int selectedIndex = getSelectedIndex(this.mCurIndex);
            if (isSameIndex(selectedIndex, this.mCurIndex)) {
                return;
            }
            C1439d.f().l();
            this.mCurIndex = selectedIndex;
        }
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        int minFlingVelocity;
        if (!isEnabled()) {
            return false;
        }
        if (i10 == 4096) {
            minFlingVelocity = (-getMinFlingVelocity()) - 1;
        } else {
            if (i10 != 8192) {
                return super.performAccessibilityAction(i10, bundle);
            }
            minFlingVelocity = getMinFlingVelocity() + 1;
        }
        if (minFlingVelocity == 0) {
            return false;
        }
        smoothScrollBy(minFlingVelocity, 0, null, Integer.MIN_VALUE);
        return true;
    }

    public void scroll(@Px int i10, @Px int i11) {
        smoothScrollBy(i10, i11, new g());
    }

    public abstract void scrollToCenter(View view);

    public void setOnclickStatus(boolean z4) {
        this.mIsOnclick = z4;
    }

    public DiverseRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInit = false;
        this.mIsOnclick = false;
    }

    public DiverseRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mInit = false;
        this.mIsOnclick = false;
    }
}
