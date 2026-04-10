package com.android.camera2.compat.theme.custom.mm.manually;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.xiaomi.mimoji.common.widget.baseview.BaseNoScrollGridLayoutManager;
import g6.C2634a;
import java.util.List;
import miuix.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class ManualWorkspaceAdapter extends BaseWorkspaceAdapter<ManualWorkspaceItem> {
    private final String TAG;

    public ManualWorkspaceAdapter(Activity activity, int i10, List<ManualWorkspaceItem> list, View.OnClickListener onClickListener) {
        super(activity, i10, list, onClickListener);
        this.TAG = "ManualWorkspaceAdapter";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter
    public void bindGridPanelItemLayout(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, BaseWorkspaceItem.SpaceDataItem spaceDataItem) {
        commonRecyclerViewHolder.itemView.setEnabled(false);
        if (!TextUtils.isEmpty(spaceDataItem.mContentDescription)) {
            commonRecyclerViewHolder.itemView.setContentDescription(spaceDataItem.mContentDescription);
        }
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.manual_workspace_parameter_title);
        TextView textView2 = (TextView) commonRecyclerViewHolder.getView(R.id.manual_workspace_parameter_value);
        C2634a.d(textView, MiThemeCompat.getImpl().getOperationCommon().getCustomFont());
        C2634a.d(textView2, MiThemeCompat.getImpl().getOperationCommon().getCustomFont());
        if (TextUtils.isEmpty(spaceDataItem.mValueName)) {
            return;
        }
        String[] strArrSplit = spaceDataItem.mValueName.split("\n");
        textView.setText(strArrSplit[1]);
        textView2.setText(strArrSplit[0]);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter
    public void setPanelGridRecyclerView(RecyclerView recyclerView, BaseWorkspaceItem baseWorkspaceItem) {
        recyclerView.removeItemDecoration(this.mItemPadding);
        recyclerView.addItemDecoration(this.mItemPadding);
        BaseNoScrollGridLayoutManager baseNoScrollGridLayoutManager = new BaseNoScrollGridLayoutManager(recyclerView.getContext(), 3);
        List<BaseWorkspaceItem.SpaceDataItem> list = baseWorkspaceItem.getpanelGridDataList(this.mCurrentMode);
        if (list == null) {
            Log.e("ManualWorkspaceAdapter", "setPanelGridRecyclerView list is null", new Object[0]);
        } else {
            recyclerView.setLayoutManager(baseNoScrollGridLayoutManager);
            recyclerView.setAdapter(new BaseWorkspaceAdapter.GridPanelAdapter(recyclerView.getContext(), list));
        }
    }
}
