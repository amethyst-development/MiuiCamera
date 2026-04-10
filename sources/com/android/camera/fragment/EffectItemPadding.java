package com.android.camera.fragment;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public class EffectItemPadding extends RecyclerView.ItemDecoration {
    public int mEffectListLeft;
    public int mHorizontalPadding;
    public int mVerticalPadding;

    public EffectItemPadding(Context context) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dw2);
        this.mEffectListLeft = dimensionPixelSize;
        this.mHorizontalPadding = dimensionPixelSize;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    @JacocoForceIgnore
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i10 = recyclerView.getChildPosition(view) == 0 ? this.mEffectListLeft : 0;
        int i11 = this.mVerticalPadding;
        rect.set(i10, i11, this.mHorizontalPadding, i11);
    }
}
