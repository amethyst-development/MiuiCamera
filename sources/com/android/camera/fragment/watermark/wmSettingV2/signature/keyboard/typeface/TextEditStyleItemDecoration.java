package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class TextEditStyleItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15356a;
    public int b;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
        int i10 = this.f15356a;
        int i11 = this.b;
        rect.left = ((childLayoutPosition % i10) * i11) / i10;
        if (childLayoutPosition >= i10) {
            rect.top = i11;
        }
    }
}
