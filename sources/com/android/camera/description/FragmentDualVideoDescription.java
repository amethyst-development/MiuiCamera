package com.android.camera.description;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentDualVideoDescription extends BaseDescriptionFragment {

    public static class DualVideoDescriptionItemDecoration extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f12861a;

        public DualVideoDescriptionItemDecoration(Context context) {
            this.f12861a = context;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            if (recyclerView.getAdapter() == null || recyclerView.getChildAdapterPosition(view) != recyclerView.getAdapter().getItemCount() - 1) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(0, 0, 0, this.f12861a.getResources().getDimensionPixelOffset(R.dimen.bm5));
            }
        }
    }

    @Override // com.android.camera.description.BaseDescriptionFragment
    public final void initView(View view) {
        super.initView(view);
        this.f12847a = "dualvideo_user_guide";
        this.b.addItemDecoration(new DualVideoDescriptionItemDecoration(getContext()));
        this.b.setAdapter(new DualVideoAdapter());
    }
}
