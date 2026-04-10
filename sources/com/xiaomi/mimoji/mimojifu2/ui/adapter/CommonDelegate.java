package com.xiaomi.mimoji.mimojifu2.ui.adapter;

import android.view.View;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes6.dex */
public abstract class CommonDelegate<T> {
    public BaseListAdapter<T> mAdapter;

    public abstract void convert(int i10, BaseViewHolder baseViewHolder, T t10, int i11);

    public int getItemViewType(T t10, int i10) {
        return 0;
    }

    @JacocoForceIgnore
    public void onItemClickListener(View view, T t10, int i10) {
    }

    @JacocoForceIgnore
    public boolean onItemLongClickListener(View view, T t10, int i10) {
        return false;
    }
}
