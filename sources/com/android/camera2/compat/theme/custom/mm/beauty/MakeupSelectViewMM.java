package com.android.camera2.compat.theme.custom.mm.beauty;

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
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.beauty.MakeupSingleCheckAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.beauty.MakeupSingleCheckAdapterMM;
import j6.C2796a;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class MakeupSelectViewMM extends RecyclerView implements ViewTreeObserver.OnGlobalLayoutListener, MakeupSingleCheckAdapterMM.onScrollListener {
    private final RecyclerView.ItemAnimator animator;
    protected onBeautyChangeListener mBeautySelectedListener;
    protected int mCurIndex;
    protected boolean mInit;
    private boolean mIsOnclick;
    protected BeautySnapHelper mSnapHelper;

    public class BeautySnapHelper extends LinearSnapHelper {
        public BeautySnapHelper() {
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

    public interface onBeautyChangeListener {
        void closeExtraNoneBeauty();

        int getOnClickIndex();

        void onBeautyItemChange(int i10);

        void setAccessibleWhenStateIdle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MakeupSelectViewMM(@NonNull Context context) {
        super(context);
        this.mInit = false;
        this.mIsOnclick = false;
        this.animator = new DefaultItemAnimator();
    }

    @JacocoForceIgnore
    public int getSelectedIndex(int i10) {
        return this.mSnapHelper.findSnapView((LinearLayoutManager) getLayoutManager()) == null ? i10 : getChildAdapterPosition(r0) - 1;
    }

    public BeautySnapHelper getSnapHelper() {
        return this.mSnapHelper;
    }

    public void init(int i10, int i11, onBeautyChangeListener onbeautychangelistener) {
        this.mBeautySelectedListener = onbeautychangelistener;
        this.mCurIndex = i10;
        if (this.mSnapHelper == null) {
            BeautySnapHelper beautySnapHelper = new BeautySnapHelper();
            this.mSnapHelper = beautySnapHelper;
            beautySnapHelper.attachToRecyclerView(this);
        }
        this.animator.setChangeDuration(150L);
        this.animator.setMoveDuration(150L);
        this.animator.setAddDuration(150L);
        this.mInit = false;
        getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    public boolean isSameIndex(int i10, int i11) {
        return i10 == i11;
    }

    public void moveToPosition(boolean z4) {
        View childAt;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) getLayoutManager();
        if (linearLayoutManager == null || (childAt = getChildAt(this.mCurIndex)) == null) {
            return;
        }
        int[] iArrCalculateDistanceToFinalSnap = this.mSnapHelper.calculateDistanceToFinalSnap(linearLayoutManager, childAt);
        if (z4) {
            scroll(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1]);
        } else {
            scrollBy(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1]);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (this.mInit) {
            return;
        }
        moveToPosition(false);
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

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.mIsOnclick && getScrollState() == 2) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i10) {
        onBeautyChangeListener onbeautychangelistener;
        super.onScrollStateChanged(i10);
        if (this.mIsOnclick && i10 == 0 && this.mBeautySelectedListener != null) {
            if (getItemAnimator() == null) {
                setItemAnimator(this.animator);
            }
            this.mIsOnclick = false;
            this.mCurIndex = this.mBeautySelectedListener.getOnClickIndex() - 1;
            return;
        }
        if (i10 != 0 || (onbeautychangelistener = this.mBeautySelectedListener) == null) {
            return;
        }
        onbeautychangelistener.setAccessibleWhenStateIdle();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSingleCheckAdapterMM.onScrollListener
    public void onScrollToCenter(View view) {
        int[] iArrCalculateDistanceToFinalSnap = this.mSnapHelper.calculateDistanceToFinalSnap(getLayoutManager(), view);
        if (iArrCalculateDistanceToFinalSnap[0] != 0 || iArrCalculateDistanceToFinalSnap[1] != 0) {
            setOnclickStatus(true);
            if (getItemAnimator() != null) {
                setItemAnimator(null);
            }
        }
        scroll(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1]);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    @Override // androidx.recyclerview.widget.RecyclerView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onScrolled(int i10, int i11) {
        super.onScrolled(i10, i11);
        if (this.mInit && !this.mIsOnclick) {
            int selectedIndex = getSelectedIndex(this.mCurIndex);
            RecyclerView.Adapter adapter = getAdapter();
            if ((adapter instanceof MakeupSingleCheckAdapter) && ((MakeupSingleCheckAdapter) adapter).mSingleCheckList.get(selectedIndex + 1).f12827g) {
                return;
            }
            if (C3290b.S()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3594c.c()) {
                    if (!isSameIndex(selectedIndex, this.mCurIndex) && selectedIndex > 0) {
                        onBeautyChangeListener onbeautychangelistener = this.mBeautySelectedListener;
                        if (onbeautychangelistener != null) {
                            onbeautychangelistener.closeExtraNoneBeauty();
                        }
                    }
                }
            }
            if (isSameIndex(selectedIndex, this.mCurIndex)) {
                return;
            }
            C1439d.f().l();
            this.mCurIndex = selectedIndex;
            onBeautyChangeListener onbeautychangelistener2 = this.mBeautySelectedListener;
            if (onbeautychangelistener2 != null) {
                onbeautychangelistener2.onBeautyItemChange(selectedIndex);
            }
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
    }

    @Override // android.view.View
    @JacocoForceIgnore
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

    public void setCurrentIndex(int i10) {
        this.mCurIndex = i10;
    }

    public void setOnclickStatus(boolean z4) {
        this.mIsOnclick = z4;
    }

    public MakeupSelectViewMM(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInit = false;
        this.mIsOnclick = false;
        this.animator = new DefaultItemAnimator();
    }

    public MakeupSelectViewMM(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mInit = false;
        this.mIsOnclick = false;
        this.animator = new DefaultItemAnimator();
    }
}
