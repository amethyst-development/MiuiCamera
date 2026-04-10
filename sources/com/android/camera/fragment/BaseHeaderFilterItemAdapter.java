package com.android.camera.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.BaseFilterItemAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import f0.u0;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseHeaderFilterItemAdapter extends BaseFilterItemAdapter {
    private static final String TAG = "EffectItemAdapter";
    public static final int TYPE_FOOTER = 3;
    public static final int TYPE_HEADER = 2;
    public static final int TYPE_HEADER_FOOTER = 1;
    public static final int TYPE_NORMAL = 0;
    protected int mRotation;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public BaseHeaderFilterItemAdapter(Context context, com.android.camera.data.data.c cVar) {
        super(context, cVar);
        this.mRotation = 0;
    }

    public int getHeaderSize() {
        if (!supportRealtimeEffect()) {
            e0.q qVarF = Z.a.f();
            if (qVarF.B(qVarF.f21573r) == 228) {
                return ((C3290b.l() - getItemSize()) - (this.mContext.getResources().getDimensionPixelSize(R.dimen.dvv) / 2)) / 2;
            }
        }
        if (isVerType()) {
            return androidx.appcompat.widget.a.c(R.dimen.ddh, this.mContext, this.mContext.getResources().getDimensionPixelSize(R.dimen.d65));
        }
        if (C3290b.Y()) {
            return (C3290b.k() - getItemSize()) / 2;
        }
        e0.q qVarF2 = Z.a.f();
        return ((qVarF2.B(qVarF2.f21573r) == 229 ? ((u0) Z.a.i().v(u0.class)).b.d().height() : C3290b.l()) - getItemSize()) / 2;
    }

    @Override // com.android.camera.fragment.BaseFilterItemAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    @JacocoForceIgnore
    public int getItemCount() {
        List<com.android.camera.data.data.d> list = this.mComponentDataList;
        if (list != null) {
            return list.size() + 2;
        }
        Log.e(TAG, " getItems() = null ", new Object[0]);
        return 0;
    }

    public int getItemSize() {
        if (isVerType()) {
            return androidx.appcompat.widget.a.c(R.dimen.ddh, this.mContext, this.mContext.getResources().getDimensionPixelSize(R.dimen.d65));
        }
        return C3290b.Y() ? this.mContext.getResources().getDimensionPixelSize(R.dimen.df6) : this.mContext.getResources().getDimensionPixelSize(R.dimen.ddo);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        if (!isVerType()) {
            return (i10 < 1 || i10 >= getItemCount() - 1) ? 1 : 0;
        }
        if (i10 < 1) {
            return 2;
        }
        return i10 >= getItemCount() - 1 ? 3 : 0;
    }

    public boolean isVerType() {
        return C3290b.U();
    }

    @Override // com.android.camera.fragment.BaseFilterItemAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        ((BaseFilterItemAdapter.EffectItemHolder) viewHolder).itemView.setTag(Integer.valueOf(i10));
        Resources resources = viewHolder.itemView.getContext().getResources();
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 0) {
            Log.d(TAG, "onBindViewHolder TYPE_NORMAL", new Object[0]);
            onBindViewNormalHolder(viewHolder, i10);
            return;
        }
        if (itemViewType == 1) {
            Log.d(TAG, "onBindViewHolder TYPE_HEADER_FOOTER", new Object[0]);
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-2, -2);
            if (C3290b.Y()) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = 1;
                ((ViewGroup.MarginLayoutParams) layoutParams).height = getHeaderSize();
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = getHeaderSize();
                ((ViewGroup.MarginLayoutParams) layoutParams).height = 1;
            }
            viewHolder.itemView.setLayoutParams(layoutParams);
            return;
        }
        if (itemViewType == 2) {
            Log.d(TAG, "onBindViewHolder TYPE_HEADER", new Object[0]);
            RecyclerView.LayoutParams layoutParams2 = new RecyclerView.LayoutParams(-2, -2);
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 1;
            if (isVerType()) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = resources.getDimensionPixelSize(R.dimen.ddh) + resources.getDimensionPixelSize(R.dimen.d65);
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = resources.getDimensionPixelSize(R.dimen.ddo);
            }
            viewHolder.itemView.setLayoutParams(layoutParams2);
            return;
        }
        if (itemViewType != 3) {
            return;
        }
        Log.d(TAG, "onBindViewHolder TYPE_FOOTER", new Object[0]);
        RecyclerView.LayoutParams layoutParams3 = new RecyclerView.LayoutParams(-2, -2);
        ((ViewGroup.MarginLayoutParams) layoutParams3).width = 1;
        if (isVerType()) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).height = (resources.getDimensionPixelSize(R.dimen.ddh) + resources.getDimensionPixelSize(R.dimen.d65)) * 3;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams3).height = resources.getDimensionPixelSize(R.dimen.ddo) * 3;
        }
        viewHolder.itemView.setLayoutParams(layoutParams3);
    }

    public abstract void onBindViewNormalHolder(RecyclerView.ViewHolder viewHolder, int i10);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @JacocoForceIgnore
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return onHeaderOrFooterHolder(viewGroup);
        }
        return onCustomCreateViewHolder(this.mLayoutInflater.inflate(isVerType() ? R.layout.e9h : C3290b.Y() ? R.layout.e9i : R.layout.e9g, viewGroup, false));
    }

    public abstract RecyclerView.ViewHolder onCustomCreateViewHolder(View view);

    public RecyclerView.ViewHolder onHeaderOrFooterHolder(ViewGroup viewGroup) {
        Space space = new Space(viewGroup.getContext());
        Log.d(TAG, "[onCreateViewHolder] h&f", new Object[0]);
        return new BaseFilterItemAdapter.EffectStillItemHolder(this, space);
    }

    public boolean supportRealtimeEffect() {
        return false;
    }

    public BaseHeaderFilterItemAdapter(Context context, com.android.camera.data.data.c cVar, boolean z4, boolean z7) {
        super(context, cVar, z4, z7);
        this.mRotation = 0;
    }
}
