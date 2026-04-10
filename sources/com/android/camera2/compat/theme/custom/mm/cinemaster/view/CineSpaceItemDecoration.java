package com.android.camera2.compat.theme.custom.mm.cinemaster.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class CineSpaceItemDecoration extends RecyclerView.ItemDecoration {
    private boolean mIsRTL;
    private int mSpace;

    public CineSpaceItemDecoration(int i10, boolean z4) {
        this.mSpace = i10;
        this.mIsRTL = z4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (this.mIsRTL) {
            rect.right = this.mSpace;
        } else {
            rect.left = this.mSpace;
        }
        if (recyclerView.getChildLayoutPosition(view) % 2 == 0) {
            if (this.mIsRTL) {
                rect.left = this.mSpace;
                rect.right = 0;
            } else {
                rect.right = this.mSpace;
                rect.left = 0;
            }
        }
    }
}
