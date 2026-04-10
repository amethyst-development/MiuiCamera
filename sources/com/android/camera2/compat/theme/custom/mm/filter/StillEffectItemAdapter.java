package com.android.camera2.compat.theme.custom.mm.filter;

import M.i;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.fragment.BaseFilterItemAdapter;
import com.android.camera.fragment.BaseHeaderFilterItemAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public class StillEffectItemAdapter extends BaseHeaderFilterItemAdapter {
    public StillEffectItemAdapter(Context context, com.android.camera.data.data.c cVar, boolean z4, boolean z7) {
        super(context, cVar, z4, z7);
    }

    @Override // com.android.camera.fragment.BaseHeaderFilterItemAdapter
    public void onBindViewNormalHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        int i11 = i10 - 1;
        ((BaseFilterItemAdapter.EffectStillItemHolder) viewHolder).bindEffectIndex(i11, this.mComponentDataList.get(i11));
    }

    @Override // com.android.camera.fragment.BaseHeaderFilterItemAdapter
    @JacocoForceIgnore
    public RecyclerView.ViewHolder onCustomCreateViewHolder(View view) {
        BaseFilterItemAdapter.EffectStillItemHolder effectStillItemHolder = new BaseFilterItemAdapter.EffectStillItemHolder(this, view);
        view.setOnClickListener(this.mOnClickListener);
        i.e(view);
        return effectStillItemHolder;
    }
}
