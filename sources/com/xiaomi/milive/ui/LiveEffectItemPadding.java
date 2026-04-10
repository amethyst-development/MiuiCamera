package com.xiaomi.milive.ui;

import Pc.a;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import s0.C3290b;

/* JADX INFO: loaded from: classes6.dex */
public class LiveEffectItemPadding extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f19335a;
    public final int b;

    public LiveEffectItemPadding(Context context, a aVar) {
        this.f19335a = aVar;
        this.b = context.getResources().getDimensionPixelSize(R.dimen.ddi);
    }

    public final boolean a(int i10) {
        a aVar = this.f19335a;
        int i11 = aVar.d;
        int i12 = aVar.e;
        if (i10 != 0 && i10 != i11 && i10 != i11 + 1) {
            int i13 = i11 + i12;
            if (i10 != i13 + 1 && i10 != i13 + 2) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
        boolean zU = C3290b.U();
        int i10 = this.b;
        if (zU) {
            if (!a(childLayoutPosition)) {
                i10 = 0;
            }
            rect.set(0, 0, 0, i10);
        } else {
            if (!a(childLayoutPosition)) {
                i10 = 0;
            }
            rect.set(i10, 0, childLayoutPosition == state.getItemCount() + (-1) ? view.getResources().getDimensionPixelSize(R.dimen.ddj) : 0, 0);
        }
    }
}
