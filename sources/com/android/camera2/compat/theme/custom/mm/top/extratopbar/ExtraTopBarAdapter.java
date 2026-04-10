package com.android.camera2.compat.theme.custom.mm.top.extratopbar;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.BaseExtraTopBarAdapter;
import java.util.List;
import r2.g;
import r2.h;

/* JADX INFO: loaded from: classes2.dex */
public class ExtraTopBarAdapter extends BaseExtraTopBarAdapter {
    public ExtraTopBarAdapter(View.OnClickListener onClickListener) {
        super(onClickListener);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.BaseExtraTopBarAdapter
    public String getTag() {
        return "ExtraTopBarAdapter";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public ExtraTopBarViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new ExtraTopBarImageViewHolder(androidx.appcompat.widget.a.d(viewGroup, R.layout.ena, viewGroup, false));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // com.android.camera2.compat.theme.custom.mm.top.BaseExtraTopBarAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull ExtraTopBarViewHolder extraTopBarViewHolder, int i10) {
        int i11;
        super.onBindViewHolder(extraTopBarViewHolder, i10);
        List<g> list = this.mChangeTopItems;
        if (list == null || list.isEmpty()) {
            Log.w(this.TAG, "support config is null!", new Object[0]);
            return;
        }
        if (i10 >= this.mChangeTopItems.size()) {
            Log.w(this.TAG, "position is larger than the supported config！", new Object[0]);
            return;
        }
        h hVarUpdateResource = this.mChangeTopItems.get(i10).f27822g.updateResource(this.mCurrentMode);
        if (hVarUpdateResource != null && (i11 = hVarUpdateResource.d) >= 0) {
            extraTopBarViewHolder.itemView.setBackgroundResource(i11);
        }
    }
}
