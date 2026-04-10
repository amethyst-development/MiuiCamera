package com.xiaomi.mimoji.mimojifu2.ui.adapter;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class BaseViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f19517a;
    public final View b;

    public BaseViewHolder(View view) {
        super(view);
        this.f19517a = new SparseArray();
        this.b = view;
    }

    public final <T extends View> T getView(int i10) {
        SparseArray sparseArray = this.f19517a;
        T t10 = (T) sparseArray.get(i10);
        if (t10 != null) {
            return t10;
        }
        T t11 = (T) this.itemView.findViewById(i10);
        sparseArray.put(i10, t11);
        return t11;
    }
}
