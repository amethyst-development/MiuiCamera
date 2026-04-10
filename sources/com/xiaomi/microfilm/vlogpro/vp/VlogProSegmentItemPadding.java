package com.xiaomi.microfilm.vlogpro.vp;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import s0.C3290b;

/* JADX INFO: loaded from: classes6.dex */
public class VlogProSegmentItemPadding extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19174a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19175c;
    public int d;
    public boolean e;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childPosition = recyclerView.getChildPosition(view);
        int itemCount = state.getItemCount();
        if (C3290b.U()) {
            rect.set(0, 0, 0, childPosition == 0 ? 0 : this.d);
            return;
        }
        boolean z4 = this.e;
        int i10 = this.f19175c;
        int i11 = this.b;
        if (z4) {
            if (itemCount == childPosition + 1) {
                i10 = i11;
            }
            rect.set(i10, 0, childPosition == 0 ? this.f19174a : 0, 0);
        } else {
            int i12 = childPosition == 0 ? this.f19174a : 0;
            if (itemCount == childPosition + 1) {
                i10 = i11;
            }
            rect.set(i12, 0, i10, 0);
        }
    }
}
