package com.android.camera.fragment.manually;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class ManuallyDecoration extends RecyclerView.ItemDecoration {
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, int i10, RecyclerView recyclerView) {
        int i11 = 0 / 0;
        int i12 = (i10 % 0) * (0 - i11);
        int i13 = i11 - i12;
        if (i10 == 0) {
            i12 = 0;
        }
        rect.set(i12, 0, i13, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            childAt.getLeft();
            childAt.getRight();
            childAt.getBottom();
            int i11 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            childAt.getTop();
            childAt.getBottom();
            childAt.getRight();
        }
    }
}
