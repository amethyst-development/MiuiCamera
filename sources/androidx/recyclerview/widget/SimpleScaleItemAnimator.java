package androidx.recyclerview.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public abstract class SimpleScaleItemAnimator extends SimpleItemAnimator {
    @Override // androidx.recyclerview.widget.SimpleItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean animateAppearance(@NonNull RecyclerView.ViewHolder viewHolder, @Nullable RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        if (itemHolderInfo != null) {
            int i10 = itemHolderInfo.left;
            int i11 = itemHolderInfo.top;
            int i12 = itemHolderInfo2.left;
            int i13 = itemHolderInfo2.top;
            int i14 = itemHolderInfo.right - i10;
            int i15 = itemHolderInfo.bottom - i11;
            int i16 = itemHolderInfo2.right - i12;
            int i17 = itemHolderInfo2.bottom - i13;
            if (i10 != i12 || i11 != i13 || i14 != i16 || i15 != i17) {
                return animateMove(viewHolder, i10, i11, i12, i13, i14, i16, i15, i17);
            }
        }
        return animateAdd(viewHolder);
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean animateDisappearance(@NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, @Nullable RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        int i10 = itemHolderInfo.left;
        int i11 = itemHolderInfo.top;
        View view = viewHolder.itemView;
        int left = itemHolderInfo2 == null ? view.getLeft() : itemHolderInfo2.left;
        int top = itemHolderInfo2 == null ? view.getTop() : itemHolderInfo2.top;
        int right = itemHolderInfo2 == null ? view.getRight() : itemHolderInfo2.right;
        int bottom = itemHolderInfo2 == null ? view.getBottom() : itemHolderInfo2.bottom;
        int width = itemHolderInfo2 == null ? view.getWidth() : itemHolderInfo.right - itemHolderInfo.left;
        int height = itemHolderInfo2 == null ? view.getHeight() : itemHolderInfo.bottom - itemHolderInfo.top;
        int width2 = itemHolderInfo2 == null ? view.getWidth() : itemHolderInfo2.right - itemHolderInfo2.left;
        int height2 = itemHolderInfo2 == null ? view.getHeight() : itemHolderInfo2.bottom - itemHolderInfo2.top;
        if (viewHolder.isRemoved() || (i10 == left && i11 == top && width == width2 && height == height2)) {
            return animateRemove(viewHolder);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return animateMove(viewHolder, i10, i11, left, top, itemHolderInfo.right - itemHolderInfo.left, right - left, itemHolderInfo.bottom - itemHolderInfo.top, bottom - top);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateMove(RecyclerView.ViewHolder viewHolder, int i10, int i11, int i12, int i13) {
        int width = viewHolder.itemView.getWidth();
        int height = viewHolder.itemView.getHeight();
        return animateMove(viewHolder, i10, i11, i12, i13, width, width, height, height);
    }

    public abstract boolean animateMove(RecyclerView.ViewHolder viewHolder, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17);

    @Override // androidx.recyclerview.widget.SimpleItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean animatePersistence(@NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        int i10 = itemHolderInfo.left;
        int i11 = itemHolderInfo.top;
        int i12 = itemHolderInfo2.left;
        int i13 = itemHolderInfo2.top;
        int i14 = itemHolderInfo.right - i10;
        int i15 = itemHolderInfo.bottom - i11;
        int i16 = itemHolderInfo2.right - i12;
        int i17 = itemHolderInfo2.bottom - i13;
        if (i10 != i12 || i11 != i13 || i14 != i16 || i15 != i17) {
            return animateMove(viewHolder, i10, i11, i12, i13, i14, i16, i15, i17);
        }
        dispatchMoveFinished(viewHolder);
        return false;
    }
}
