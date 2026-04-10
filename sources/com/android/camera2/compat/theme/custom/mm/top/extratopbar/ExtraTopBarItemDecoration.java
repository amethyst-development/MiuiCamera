package com.android.camera2.compat.theme.custom.mm.top.extratopbar;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class ExtraTopBarItemDecoration extends RecyclerView.ItemDecoration {
    private int mCount;
    private Rect mExtraTopBarItemOffsets;

    public ExtraTopBarItemDecoration(int i10, Rect rect) {
        this.mCount = i10;
        this.mExtraTopBarItemOffsets = rect;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        if (this.mExtraTopBarItemOffsets == null) {
            return;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i10 = this.mCount;
        if (childAdapterPosition >= i10 && childAdapterPosition < i10 * 2) {
            rect.top = this.mExtraTopBarItemOffsets.top;
        }
        if ((childAdapterPosition + 1) % i10 != 0) {
            rect.right = this.mExtraTopBarItemOffsets.right;
        }
    }

    public void setCount(int i10) {
        this.mCount = i10;
    }

    public void setExtraTopBarItemOffsets(Rect rect) {
        this.mExtraTopBarItemOffsets = rect;
    }
}
