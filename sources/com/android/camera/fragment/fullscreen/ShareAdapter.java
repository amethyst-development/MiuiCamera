package com.android.camera.fragment.fullscreen;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.a;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public class ShareAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewD = a.d(viewGroup, R.layout.ebd, viewGroup, false);
        viewD.getLayoutParams().width = 0;
        return new CommonRecyclerViewHolder(viewD);
    }
}
