package com.android.camera2.compat.theme.custom.mm.manually.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.core.util.Pair;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.d;
import com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter;
import com.android.camera2.compat.theme.custom.mm.manually.adapter.PictureStyleAdapterMM;
import java.util.List;
import java.util.Map;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class PortraitStyleAdapterMM extends PictureStyleAdapterMM {
    public PortraitStyleAdapterMM(Context context, List<d> list, List<d> list2, int i10, c cVar, Map<String, Pair<c, c>> map, View.OnClickListener onClickListener) {
        super(context, list, list2, i10, cVar, map, onClickListener);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.PictureStyleAdapterMM, com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter
    public void initSubRecyclerView(DiverseAdapter<d>.DiverseViewHolder diverseViewHolder, int i10) {
        if (this.mFunctionAdapter != null) {
            return;
        }
        PortraitStyleFunctionAdapter portraitStyleFunctionAdapter = new PortraitStyleFunctionAdapter(this.mContext, this.mItemSide, this.mCurrentMode, this.mOnClickListener);
        this.mFunctionAdapter = portraitStyleFunctionAdapter;
        portraitStyleFunctionAdapter.setRotation(((PictureStyleAdapterMM) this).mDegree);
        PictureStyleAdapterMM.FunctionSideViewHolder functionSideViewHolder = (PictureStyleAdapterMM.FunctionSideViewHolder) diverseViewHolder;
        functionSideViewHolder.rootView.setGravity(this.mIsVertical ? 48 : GravityCompat.END);
        functionSideViewHolder.rootView.setOrientation(this.mIsVertical ? 1 : 0);
        functionSideViewHolder.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext, this.mIsVertical ? 1 : 0, false));
        if (!this.mIsVertical) {
            functionSideViewHolder.recyclerView.addItemDecoration(new PictureStyleAdapterMM.ItemPadding(this.mContext));
        }
        functionSideViewHolder.recyclerView.setAdapter(this.mFunctionAdapter);
        functionSideViewHolder.recyclerView.setHasFixedSize(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.PictureStyleAdapterMM, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        onBindViewHolder((DiverseAdapter.DiverseViewHolder) viewHolder, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.PictureStyleAdapterMM, com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter
    public void onBindViewHolder(DiverseAdapter.DiverseViewHolder diverseViewHolder, int i10) {
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 0) {
            diverseViewHolder.setDataToView((d) this.mItemList.get(i10), i10);
            diverseViewHolder.itemView.setOnClickListener(this.mOnClickListener);
            diverseViewHolder.itemView.setRotation(((PictureStyleAdapterMM) this).mDegree);
        } else if (itemViewType != 1) {
            if (itemViewType != 2) {
                return;
            }
            adjustLayoutParams(diverseViewHolder.itemView);
        } else {
            initSubRecyclerView(diverseViewHolder, i10);
            diverseViewHolder.setDataToView((d) this.mItemList.get(i10), i10);
            adjustLayoutParams(diverseViewHolder.itemView);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.PictureStyleAdapterMM, com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public DiverseAdapter<d>.DiverseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        if (i10 == 1 || i10 == 2) {
            return new PictureStyleAdapterMM.FunctionSideViewHolder(LayoutInflater.from(this.mContext).inflate(R.layout.e7a, viewGroup, false), this);
        }
        if (i10 != 0) {
            return new PictureStyleAdapterMM.StyleViewHolder(new Space(viewGroup.getContext()), this);
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        return new PictureStyleAdapterMM.StyleViewHolder(!C3290b.U() ? layoutInflaterFrom.inflate(R.layout.egf, viewGroup, false) : layoutInflaterFrom.inflate(R.layout.egg, viewGroup, false), this);
    }
}
