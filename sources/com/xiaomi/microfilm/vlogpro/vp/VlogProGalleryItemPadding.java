package com.xiaomi.microfilm.vlogpro.vp;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import s0.C3290b;

/* JADX INFO: loaded from: classes6.dex */
public class VlogProGalleryItemPadding extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19162a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19163c;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
        boolean zU = C3290b.U();
        int i10 = this.f19162a;
        if (zU) {
            rect.set(0, i10, 0, 0);
            return;
        }
        boolean z4 = this.f19163c;
        int i11 = this.b;
        if (z4) {
            if (childLayoutPosition != 0) {
                i11 = 0;
            }
            rect.set(i10, 0, i11, 0);
        } else {
            if (childLayoutPosition != 0) {
                i11 = 0;
            }
            rect.set(i11, 0, i10, 0);
        }
    }
}
