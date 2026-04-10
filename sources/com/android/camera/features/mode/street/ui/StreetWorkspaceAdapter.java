package com.android.camera.features.mode.street.ui;

import O1.B;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.xiaomi.mimoji.common.widget.baseview.BaseNoScrollGridLayoutManager;
import java.util.List;
import miuix.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class StreetWorkspaceAdapter extends BaseWorkspaceAdapter<B> {

    public class a extends GridLayoutManager.SpanSizeLookup {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f13255a;

        public a(int i10) {
            this.f13255a = i10;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public final int getSpanSize(int i10) {
            int i11 = this.f13255a;
            if (i10 - (i11 - 3) >= 0) {
                return 2;
            }
            if (i11 == 4) {
                return 6;
            }
            if (i10 == i11 - 4) {
                return 6 - i10;
            }
            return 1;
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter
    public final void bindGridPanelItemLayout(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, BaseWorkspaceItem.SpaceDataItem spaceDataItem) {
        commonRecyclerViewHolder.itemView.setEnabled(false);
        if (!TextUtils.isEmpty(spaceDataItem.mContentDescription)) {
            commonRecyclerViewHolder.itemView.setContentDescription(spaceDataItem.mContentDescription);
        }
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.manual_workspace_parameter_title);
        TextView textView2 = (TextView) commonRecyclerViewHolder.getView(R.id.manual_workspace_parameter_value);
        if (TextUtils.isEmpty(spaceDataItem.mValueName)) {
            return;
        }
        String[] strArrSplit = spaceDataItem.mValueName.split("\n");
        textView.setText(strArrSplit[1]);
        textView2.setText(strArrSplit[0]);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        if (i10 == 0) {
            return 170;
        }
        if (i10 != 1) {
            return i10 != 2 ? 174 : 173;
        }
        return 171;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter
    public final int getStartIndex() {
        return 3;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter
    public final void setPanelGridRecyclerView(RecyclerView recyclerView, BaseWorkspaceItem baseWorkspaceItem) {
        recyclerView.removeItemDecoration(this.mItemPadding);
        recyclerView.addItemDecoration(this.mItemPadding);
        BaseNoScrollGridLayoutManager baseNoScrollGridLayoutManager = new BaseNoScrollGridLayoutManager(recyclerView.getContext(), 6);
        List<BaseWorkspaceItem.SpaceDataItem> list = baseWorkspaceItem.getpanelGridDataList(this.mCurrentMode);
        if (list == null) {
            Log.e("StreetWorkspaceAdapter", "setPanelGridRecyclerView list is null", new Object[0]);
            return;
        }
        baseNoScrollGridLayoutManager.setSpanSizeLookup(new a(list.size()));
        recyclerView.setLayoutManager(baseNoScrollGridLayoutManager);
        recyclerView.setAdapter(new BaseWorkspaceAdapter.GridPanelAdapter(this.mActivity.getBaseContext(), list));
    }
}
