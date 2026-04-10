package com.android.camera2.compat.theme.custom.mm.manually.adapter;

import A.C0628t2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.log.Log;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DiverseAdapter<E> extends RecyclerView.Adapter {
    public static final String TAG = "DiverseAdapter";
    public static final int TYPE_FOOTER = 2;
    public static final int TYPE_HEADER = 1;
    public static final int TYPE_NORMAL = 0;
    public Context mContext;
    private int mDegree;
    protected List<E> mItemList;
    protected List<E> mItemSide;
    public RecyclerView mRecyclerView;
    private AdapterView.OnItemClickListener onItemClickListener;
    public int mSelectedItem = 0;
    public int mPreSelectedItem = 0;

    public abstract class DiverseViewHolder extends RecyclerView.ViewHolder {
        public View itemView;
        public DiverseAdapter<E> mAdapter;

        public DiverseViewHolder(View view, DiverseAdapter diverseAdapter) {
            super(view);
            this.mAdapter = diverseAdapter;
            this.itemView = view;
        }

        public abstract boolean isEnable();

        public void setDataToView(E e, int i10) {
            this.itemView.setTag(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DiverseAdapter(Context context, List<E> list) {
        this.mContext = context;
        this.mItemList = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mItemList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        if (i10 < 1) {
            return 1;
        }
        return i10 >= getItemCount() - 1 ? 2 : 0;
    }

    public abstract void initSubRecyclerView(DiverseAdapter<E>.DiverseViewHolder diverseViewHolder, int i10);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.mRecyclerView = recyclerView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void onBindViewHolder(DiverseViewHolder diverseViewHolder, int i10) {
        int itemViewType = getItemViewType(i10);
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                return;
            }
            initSubRecyclerView(diverseViewHolder, i10);
        } else {
            try {
                diverseViewHolder.setDataToView(this.mItemList.get(i10), i10);
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
    }

    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public abstract DiverseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10);

    public void onItemHolderClick(DiverseViewHolder diverseViewHolder) {
        AdapterView.OnItemClickListener onItemClickListener = this.onItemClickListener;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(null, diverseViewHolder.itemView, diverseViewHolder.getAdapterPosition(), diverseViewHolder.getItemId());
        }
    }

    public void setAccessible(View view, int i10, boolean z4) {
        if (view == null) {
            return;
        }
        if (!z4) {
            view.setContentDescription(view.getContext().getString(i10));
            return;
        }
        view.setContentDescription(view.getContext().getString(i10) + ", " + view.getContext().getString(R.string.eu1));
        if (C0628t2.f402f.d) {
            view.postDelayed(new a(view, 0), 100L);
        }
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }

    public void setRotation(int i10) {
        this.mDegree = i10;
    }

    public void setSelectedPosition(int i10) {
        this.mSelectedItem = i10;
    }

    public DiverseAdapter(Context context, List<E> list, List<E> list2) {
        this.mContext = context;
        this.mItemList = list;
        if (list2 == null || list2.size() == 0) {
            return;
        }
        this.mItemSide = list2;
    }

    public void onBindViewHolder(DiverseAdapter<E>.DiverseViewHolder diverseViewHolder, int i10, @NonNull List<Object> list) {
        if (list.isEmpty()) {
            super.onBindViewHolder(diverseViewHolder, i10, list);
        } else {
            onBindViewHolder((DiverseViewHolder) diverseViewHolder, i10);
        }
    }
}
