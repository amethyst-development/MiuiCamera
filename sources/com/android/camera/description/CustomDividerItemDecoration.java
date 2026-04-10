package com.android.camera.description;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;

/* JADX INFO: loaded from: classes.dex */
public class CustomDividerItemDecoration extends DividerItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f12850a;

    public CustomDividerItemDecoration(Context context) {
        super(context, 1);
        this.f12850a = new Rect();
    }

    @Override // androidx.recyclerview.widget.DividerItemDecoration, androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        Resources resources = view.getResources();
        if (recyclerView.getAdapter() == null || recyclerView.getChildAdapterPosition(view) != recyclerView.getAdapter().getItemCount() - 1) {
            rect.set(0, 0, 0, getDrawable().getIntrinsicHeight());
        } else {
            rect.set(0, 0, 0, resources.getDimensionPixelOffset(R.dimen.bm5));
        }
    }

    @Override // androidx.recyclerview.widget.DividerItemDecoration, androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int width;
        int paddingLeft;
        if (recyclerView.getLayoutManager() == null || getDrawable() == null) {
            return;
        }
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount - 1; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            Rect rect = this.f12850a;
            recyclerView.getDecoratedBoundsWithMargins(childAt, rect);
            int iRound = Math.round(childAt.getTranslationY()) + rect.bottom;
            getDrawable().setBounds(paddingLeft, iRound - getDrawable().getIntrinsicHeight(), width, iRound);
            getDrawable().draw(canvas);
        }
        canvas.restore();
    }
}
