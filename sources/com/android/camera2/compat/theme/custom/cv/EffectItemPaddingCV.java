package com.android.camera2.compat.theme.custom.cv;

import Xb.I;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.EffectItemPadding;

/* JADX INFO: loaded from: classes2.dex */
public class EffectItemPaddingCV extends EffectItemPadding {
    private boolean mIsRTL;
    private int mLastRightPadding;

    public EffectItemPaddingCV(Context context) {
        super(context);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.bcr);
        this.mEffectListLeft = dimensionPixelSize;
        this.mHorizontalPadding = dimensionPixelSize;
        this.mLastRightPadding = context.getResources().getDimensionPixelSize(R.dimen.b_j);
        this.mIsRTL = I.b(context);
    }

    @Override // com.android.camera.fragment.EffectItemPadding, androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
        int itemCount = recyclerView.getAdapter().getItemCount();
        int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R.dimen.bcq);
        if (this.mIsRTL) {
            int i10 = childLayoutPosition == itemCount + (-1) ? this.mHorizontalPadding + this.mLastRightPadding : this.mHorizontalPadding;
            int i11 = this.mVerticalPadding;
            rect.set(i10, i11, childLayoutPosition == 0 ? dimensionPixelSize + this.mEffectListLeft : 0, i11);
        } else {
            int i12 = childLayoutPosition == 0 ? dimensionPixelSize + this.mEffectListLeft : 0;
            int i13 = this.mVerticalPadding;
            rect.set(i12, i13, childLayoutPosition == itemCount + (-1) ? this.mHorizontalPadding + this.mLastRightPadding : this.mHorizontalPadding, i13);
        }
    }
}
