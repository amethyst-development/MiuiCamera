package com.android.camera2.compat.theme.custom.mm.top.topbarview;

import A.N;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SimpleItemAnimator extends TopBarView.ItemAnimator {
    private static final boolean DEBUG = false;
    private static final String TAG = "SimpleItemAnimator";
    boolean mSupportsChangeAnimations = true;

    public abstract boolean animateAdd(TopBarView.TopBarViewHolder topBarViewHolder);

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.ItemAnimator
    public boolean animateAppearance(@NonNull TopBarView.TopBarViewHolder topBarViewHolder, @Nullable TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        if (itemHolderInfo == null || (itemHolderInfo.left == itemHolderInfo2.left && itemHolderInfo.top == itemHolderInfo2.top)) {
            Log.d(TopBarView.TAG, N.f(topBarViewHolder, new StringBuilder("TopBarView_inserted_item::SimpleItemAnimator:animateAppearance:animateAdd: holder=")), new Object[0]);
            return animateAdd(topBarViewHolder);
        }
        Log.d(TopBarView.TAG, N.f(topBarViewHolder, new StringBuilder("TopBarView_inserted_item::SimpleItemAnimator:animateAppearance:animateMove: holder=")), new Object[0]);
        return animateMove(topBarViewHolder, itemHolderInfo.left, itemHolderInfo.top, itemHolderInfo2.left, itemHolderInfo2.top);
    }

    public abstract boolean animateChange(TopBarView.TopBarViewHolder topBarViewHolder, TopBarView.TopBarViewHolder topBarViewHolder2, int i10, int i11, int i12, int i13);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.ItemAnimator
    public boolean animateChange(@NonNull TopBarView.TopBarViewHolder topBarViewHolder, @NonNull TopBarView.TopBarViewHolder topBarViewHolder2, @NonNull TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        int i10;
        int i11;
        int i12 = itemHolderInfo.left;
        int i13 = itemHolderInfo.top;
        if (topBarViewHolder2.shouldIgnore()) {
            int i14 = itemHolderInfo.left;
            i11 = itemHolderInfo.top;
            i10 = i14;
        } else {
            i10 = itemHolderInfo2.left;
            i11 = itemHolderInfo2.top;
        }
        return animateChange(topBarViewHolder, topBarViewHolder2, i12, i13, i10, i11);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.ItemAnimator
    public boolean animateDisappearance(@NonNull TopBarView.TopBarViewHolder topBarViewHolder, @NonNull TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo, @Nullable TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        int i10 = itemHolderInfo.left;
        int i11 = itemHolderInfo.top;
        View view = topBarViewHolder.itemView;
        int left = itemHolderInfo2 == null ? view.getLeft() : itemHolderInfo2.left;
        int top = itemHolderInfo2 == null ? view.getTop() : itemHolderInfo2.top;
        if (topBarViewHolder.isRemoved() || (i10 == left && i11 == top)) {
            Log.d("TopBarView_removed_item", N.f(topBarViewHolder, new StringBuilder("SimpleItemAnimator:animateDisappearance:animateRemove,")), new Object[0]);
            return animateRemove(topBarViewHolder);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        Log.d("TopBarView_removed_item", N.f(topBarViewHolder, new StringBuilder("SimpleItemAnimator:animateDisappearance:animateMove,")), new Object[0]);
        return animateMove(topBarViewHolder, i10, i11, left, top);
    }

    public abstract boolean animateMove(TopBarView.TopBarViewHolder topBarViewHolder, int i10, int i11, int i12, int i13);

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.ItemAnimator
    public boolean animatePersistence(@NonNull TopBarView.TopBarViewHolder topBarViewHolder, @NonNull TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        if (itemHolderInfo.left != itemHolderInfo2.left || itemHolderInfo.top != itemHolderInfo2.top) {
            Log.d("TopBarView_moved_item", N.f(topBarViewHolder, new StringBuilder("SimpleItemAnimator:animatePersistence:animateMove, ")), new Object[0]);
            return animateMove(topBarViewHolder, itemHolderInfo.left, itemHolderInfo.top, itemHolderInfo2.left, itemHolderInfo2.top);
        }
        Log.d("TopBarView_moved_item", N.f(topBarViewHolder, new StringBuilder("SimpleItemAnimator:animatePersistence, dispatchMoveFinished")), new Object[0]);
        dispatchMoveFinished(topBarViewHolder);
        return false;
    }

    public abstract boolean animateRemove(TopBarView.TopBarViewHolder topBarViewHolder);

    public final void dispatchAddFinished(TopBarView.TopBarViewHolder topBarViewHolder, String str) {
        onAddFinished(topBarViewHolder);
        dispatchAnimationFinished(topBarViewHolder, false, str);
    }

    public final void dispatchAddStarting(TopBarView.TopBarViewHolder topBarViewHolder) {
        onAddStarting(topBarViewHolder);
    }

    public final void dispatchChangeFinished(TopBarView.TopBarViewHolder topBarViewHolder, boolean z4, String str) {
        onChangeFinished(topBarViewHolder, z4);
        dispatchAnimationFinished(topBarViewHolder, z4, str);
    }

    public final void dispatchChangeStarting(TopBarView.TopBarViewHolder topBarViewHolder, boolean z4) {
        onChangeStarting(topBarViewHolder, z4);
    }

    public final void dispatchMoveFinished(TopBarView.TopBarViewHolder topBarViewHolder) {
        onMoveFinished(topBarViewHolder);
    }

    public final void dispatchMoveStarting(TopBarView.TopBarViewHolder topBarViewHolder) {
        onMoveStarting(topBarViewHolder);
    }

    public final void dispatchRemoveFinished(TopBarView.TopBarViewHolder topBarViewHolder, String str) {
        onRemoveFinished(topBarViewHolder);
        dispatchAnimationFinished(topBarViewHolder, true, str);
    }

    public final void dispatchRemoveStarting(TopBarView.TopBarViewHolder topBarViewHolder) {
        onRemoveStarting(topBarViewHolder);
    }

    public boolean getSupportsChangeAnimations() {
        return this.mSupportsChangeAnimations;
    }

    public void onAddFinished(TopBarView.TopBarViewHolder topBarViewHolder) {
    }

    public void onAddStarting(TopBarView.TopBarViewHolder topBarViewHolder) {
    }

    public void onChangeFinished(TopBarView.TopBarViewHolder topBarViewHolder, boolean z4) {
    }

    public void onChangeStarting(TopBarView.TopBarViewHolder topBarViewHolder, boolean z4) {
    }

    public void onMoveFinished(TopBarView.TopBarViewHolder topBarViewHolder) {
    }

    public void onMoveStarting(TopBarView.TopBarViewHolder topBarViewHolder) {
    }

    public void onRemoveFinished(TopBarView.TopBarViewHolder topBarViewHolder) {
    }

    public void onRemoveStarting(TopBarView.TopBarViewHolder topBarViewHolder) {
    }

    public void setSupportsChangeAnimations(boolean z4) {
        this.mSupportsChangeAnimations = z4;
    }
}
