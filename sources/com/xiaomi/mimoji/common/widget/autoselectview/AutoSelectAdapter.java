package com.xiaomi.mimoji.common.widget.autoselectview;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.a;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;

/* JADX INFO: loaded from: classes6.dex */
public class AutoSelectAdapter<T> extends RecyclerView.Adapter<AutoSelectViewHolder> {
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        View viewD = a.d(viewGroup, R.layout.eh1, viewGroup, false);
        AutoSelectViewHolder autoSelectViewHolder = new AutoSelectViewHolder(viewD);
        return autoSelectViewHolder;
    }
}
