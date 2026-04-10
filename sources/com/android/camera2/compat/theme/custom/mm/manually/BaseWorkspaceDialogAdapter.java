package com.android.camera2.compat.theme.custom.mm.manually;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BaseWorkspaceDialogAdapter<I extends BaseWorkspaceItem> extends RecyclerView.Adapter<CommonRecyclerViewHolder> {
    private Activity mActivity;
    private List<I> mWorkspaceList;

    public BaseWorkspaceDialogAdapter(Activity activity, int i10, List<I> list, View.OnClickListener onClickListener) {
        this.mActivity = activity;
        this.mWorkspaceList = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public CommonRecyclerViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
        this.mWorkspaceList.get(i10);
    }
}
