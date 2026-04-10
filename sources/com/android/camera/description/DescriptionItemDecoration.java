package com.android.camera.description;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;

/* JADX INFO: loaded from: classes.dex */
public class DescriptionItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12858a;

    public DescriptionItemDecoration(Context context) {
        this.f12858a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        Context context = this.f12858a;
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.bm4);
        if (recyclerView.getAdapter() == null || recyclerView.getChildAdapterPosition(view) != recyclerView.getAdapter().getItemCount() - 1) {
            rect.set(0, dimensionPixelOffset, 0, dimensionPixelOffset);
        } else {
            rect.set(0, dimensionPixelOffset, 0, context.getResources().getDimensionPixelOffset(R.dimen.bm5));
        }
    }
}
