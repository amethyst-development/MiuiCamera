package com.xiaomi.mimoji.common.widget.baseview;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes6.dex */
public class BaseGirdLayoutManager extends GridLayoutManager {
    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            Log.i("BaseLinearLayoutManager", "Exception ", new Object[0]);
        }
    }
}
