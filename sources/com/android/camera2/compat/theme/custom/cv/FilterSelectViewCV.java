package com.android.camera2.compat.theme.custom.cv;

import A.C0576j;
import A.C0644w3;
import Ui.g;
import V3.R0;
import android.annotation.SuppressLint;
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
import androidx.recyclerview.widget.RecyclerView;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.d;
import com.android.camera.fragment.BaseHeaderFilterItemAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.BasePanelSnapHelper;
import j6.C2796a;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FilterSelectViewCV extends RecyclerView implements ViewTreeObserver.OnGlobalLayoutListener {
    protected static final String TAG = "FilterSelectViewCV";
    protected int mCurIndex;
    protected onFilterChangeListener mFilterSelectedListener;
    protected boolean mInit;
    private boolean mIsOnclick;
    protected List<d> mItems;
    private int mScrollState;
    protected BasePanelSnapHelper mSnapHelper;

    public interface onFilterChangeListener {
        default boolean canFilterViewScroll() {
            return true;
        }

        int getOnClickIndex();

        void onFilterItemChange(int i10, boolean z4);

        default void onFilterStatsTracked(int i10, boolean z4) {
        }

        void setAccessibleWhenStateIdle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public FilterSelectViewCV(@NonNull Context context) {
        this(context, null, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$onScrolled$0(R0 r02) {
        return Boolean.valueOf(r02.isPrepareRecording() || r02.isRecording() || r02.isRecorderStopping());
    }

    @JacocoForceIgnore
    public String getItemText(int i10) {
        if (i10 <= 0) {
            Log.w(TAG, C0644w3.i("getItemText fail, pos is ", i10), new Object[0]);
            return "";
        }
        List<d> list = this.mItems;
        if (list == null || list.isEmpty()) {
            Log.w(TAG, "getItemText fail, items is " + this.mItems, new Object[0]);
            return "";
        }
        d dVar = this.mItems.get(i10 - 1);
        if (dVar.f12799k != -1) {
            return getContext().getString(dVar.f12799k);
        }
        String str = dVar.f12802n;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("can't find mode text.");
    }

    @JacocoForceIgnore
    public int getSelectedIndex(int i10) {
        View viewFindSnapView = this.mSnapHelper.findSnapView(getLayoutManager());
        if (viewFindSnapView == null) {
            Log.d(TAG, "target is null???", new Object[0]);
            return i10;
        }
        if (viewFindSnapView.getTag() instanceof Integer) {
            return Math.max(((Integer) r2).intValue() - 1, 0);
        }
        return 0;
    }

    public BasePanelSnapHelper getSnapHelper() {
        return this.mSnapHelper;
    }

    public void init(c cVar, int i10, onFilterChangeListener onfilterchangelistener) {
        this.mFilterSelectedListener = onfilterchangelistener;
        this.mItems = cVar.getItems();
        this.mCurIndex = i10;
        this.mInit = false;
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        Log.d(TAG, "init mItems = " + this.mItems + "mCurIndex = " + this.mCurIndex, new Object[0]);
    }

    public boolean isSameIndex(int i10, int i11) {
        return i10 == i11;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (this.mInit) {
            return;
        }
        Log.d(TAG, "onGlobalLayout mCurIndex " + this.mCurIndex, new Object[0]);
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) getLayoutManager();
        BaseHeaderFilterItemAdapter baseHeaderFilterItemAdapter = (BaseHeaderFilterItemAdapter) getAdapter();
        if (linearLayoutManager != null && baseHeaderFilterItemAdapter != null) {
            linearLayoutManager.scrollToPositionWithOffset(this.mCurIndex, baseHeaderFilterItemAdapter.getHeaderSize() - baseHeaderFilterItemAdapter.getItemSize());
        }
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
        if ((motionEvent.getAction() & 255) == 5) {
            return true;
        }
        if (this.mIsOnclick && getScrollState() == 2) {
            return false;
        }
        onFilterChangeListener onfilterchangelistener = this.mFilterSelectedListener;
        if (onfilterchangelistener == null || onfilterchangelistener.canFilterViewScroll()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i10) {
        super.onScrollStateChanged(i10);
        Log.d(TAG, C0644w3.i("onScrollStateChanged state = ", i10), new Object[0]);
        int i11 = this.mScrollState;
        this.mScrollState = i10;
        boolean z4 = i10 == 0 && this.mFilterSelectedListener != null;
        if (this.mIsOnclick && z4) {
            this.mIsOnclick = false;
            int onClickIndex = this.mFilterSelectedListener.getOnClickIndex() - 1;
            this.mCurIndex = onClickIndex;
            if (i11 == 2 && i10 == 0) {
                this.mFilterSelectedListener.onFilterStatsTracked(onClickIndex, this.mIsOnclick);
                return;
            }
            return;
        }
        if (z4) {
            this.mFilterSelectedListener.setAccessibleWhenStateIdle();
            if (i11 == 2 && i10 == 0) {
                this.mFilterSelectedListener.onFilterStatsTracked(this.mCurIndex, this.mIsOnclick);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int i10, int i11) {
        super.onScrolled(i10, i11);
        if (this.mInit && !this.mIsOnclick) {
            int selectedIndex = getSelectedIndex(this.mCurIndex);
            if (isSameIndex(selectedIndex, this.mCurIndex)) {
                return;
            }
            if (((Boolean) R0.impl().map(new C0576j(12)).orElse(Boolean.FALSE)).booleanValue()) {
                Log.w(TAG, "ignore change video filter while RECORDER BUSY!", new Object[0]);
                return;
            }
            C1439d.f().l();
            this.mCurIndex = selectedIndex;
            onFilterChangeListener onfilterchangelistener = this.mFilterSelectedListener;
            if (onfilterchangelistener != null) {
                onfilterchangelistener.onFilterItemChange(selectedIndex, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 5) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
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

    public void releaseListener() {
        this.mFilterSelectedListener = null;
    }

    public void scroll(@Px int i10, @Px int i11) {
        smoothScrollBy(i10, i11, new g());
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(@Nullable RecyclerView.LayoutManager layoutManager) {
        super.setLayoutManager(layoutManager);
        if (this.mSnapHelper == null) {
            BasePanelSnapHelper basePanelSnapHelper = new BasePanelSnapHelper(C3290b.U() ? (getResources().getDimensionPixelSize(R.dimen.ddh) + getResources().getDimensionPixelSize(R.dimen.d65)) * 3 : C3290b.Y() ? -1 : getResources().getDimensionPixelOffset(R.dimen.bv2) * 3);
            this.mSnapHelper = basePanelSnapHelper;
            basePanelSnapHelper.attachToRecyclerView(this);
        }
    }

    public void setOnclickStatus(boolean z4) {
        this.mIsOnclick = z4;
    }

    public void updateCurrentIndex(int i10) {
        this.mCurIndex = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FilterSelectViewCV(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public FilterSelectViewCV(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mInit = false;
        this.mIsOnclick = false;
    }
}
