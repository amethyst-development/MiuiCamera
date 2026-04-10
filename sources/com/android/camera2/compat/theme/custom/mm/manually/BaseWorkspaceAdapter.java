package com.android.camera2.compat.theme.custom.mm.manually;

import Xb.I;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseWorkspaceAdapter<I extends BaseWorkspaceItem> extends RecyclerView.Adapter<CommonRecyclerViewHolder> implements View.OnClickListener {
    public static final int MENU_CLOSE = 189;
    public static final int MENU_DELETE = 188;
    public static final int MENU_RENAME = 186;
    public static final int MENU_SHARE = 187;
    public static final int OPERATION_NUM = 3;
    public static final int OPERATION_NUM_END = 2;
    public static final int OPERATION_NUM_START = 1;
    public static final int TYPE_ADD = 171;
    public static final int TYPE_DEFAULT = 170;
    public static final int TYPE_IMPORT = 173;
    public static final int TYPE_ITEM = 174;
    protected Activity mActivity;

    @DrawableRes
    private int mBackGround = R.drawable.makeup_item_bg;
    protected int mCurrentMode;
    private I mDefaultItem;
    private View mDefaultView;
    public boolean mIsGallery;
    public boolean mIsLaptop;
    public boolean mIsVertical;
    protected ItemPadding mItemPadding;
    private View.OnClickListener mOnClickListener;
    private List<I> mWorkspaceList;

    public class GridPanelAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {
        private Context mContext;
        private List<BaseWorkspaceItem.SpaceDataItem> mItems;

        public GridPanelAdapter(Context context, List<BaseWorkspaceItem.SpaceDataItem> list) {
            this.mContext = context;
            this.mItems = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.mItems.size();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
            onBindViewHolder((CommonRecyclerViewHolder) viewHolder, i10, (List<Object>) list);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public CommonRecyclerViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new CommonRecyclerViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(BaseWorkspaceAdapter.this.getSecondItemLayout(), viewGroup, false));
        }

        /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
            BaseWorkspaceAdapter.this.bindGridPanelItemLayout(commonRecyclerViewHolder, this.mItems.get(i10));
        }

        public void onBindViewHolder(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, int i10, @NonNull List<Object> list) {
            if (list.isEmpty()) {
                onBindViewHolder(commonRecyclerViewHolder, i10);
            } else if (list.get(0) instanceof Boolean) {
                BaseWorkspaceAdapter.this.bindGridPanelItemLayout(commonRecyclerViewHolder, this.mItems.get(i10));
            }
        }
    }

    public static class ItemPadding extends RecyclerView.ItemDecoration {
        boolean mIsRTL;

        public ItemPadding(Context context) {
            this.mIsRTL = I.b(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if ((this.mIsRTL || childAdapterPosition != recyclerView.getChildCount() - 1) && !(this.mIsRTL && childAdapterPosition == 0)) {
                rect.set(0, 0, recyclerView.getResources().getDimensionPixelSize(R.dimen.d7y), 0);
            } else {
                rect.set(0, 0, 0, 0);
            }
        }
    }

    public BaseWorkspaceAdapter(Activity activity, int i10, List<I> list, View.OnClickListener onClickListener) {
        this.mActivity = activity;
        this.mCurrentMode = i10;
        this.mWorkspaceList = list;
        this.mOnClickListener = onClickListener;
        this.mItemPadding = new ItemPadding(activity);
    }

    private void configItemState(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 170 || itemViewType == 171 || itemViewType == 173) {
            loadOperation(commonRecyclerViewHolder, itemViewType, i10);
        } else {
            loadUserItem(commonRecyclerViewHolder, itemViewType, i10);
        }
    }

    private void loadOperation(CommonRecyclerViewHolder commonRecyclerViewHolder, int i10, int i11) {
        commonRecyclerViewHolder.itemView.setBackgroundResource(this.mBackGround);
        commonRecyclerViewHolder.itemView.setOnClickListener(this);
        commonRecyclerViewHolder.itemView.setTag(Integer.valueOf(i11));
        ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.style_item_image);
        View view = commonRecyclerViewHolder.getView(R.id.style_item_selected_indicator);
        view.setVisibility(8);
        if (i10 == 170) {
            imageView.setImageResource(R.drawable.ic_pro_ugc_default);
            this.mDefaultView = view;
            if (this.mDefaultItem.isActive()) {
                view.setVisibility(0);
            }
            View view2 = commonRecyclerViewHolder.itemView;
            view2.setContentDescription(view2.getResources().getString(R.string.gaj));
            return;
        }
        if (i10 == 171) {
            imageView.setImageResource(MiThemeCompat.getImpl().getOperationManual().getUgceOperationRes(R.drawable.ic_pro_ugc_add));
            View view3 = commonRecyclerViewHolder.itemView;
            view3.setContentDescription(view3.getResources().getString(R.string.eq0));
        } else {
            if (i10 != 173) {
                return;
            }
            imageView.setImageResource(MiThemeCompat.getImpl().getOperationManual().getUgceOperationRes(R.drawable.ic_pro_ugc_import));
            View view4 = commonRecyclerViewHolder.itemView;
            view4.setContentDescription(view4.getResources().getString(R.string.fsb));
        }
    }

    public abstract void bindGridPanelItemLayout(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, BaseWorkspaceItem.SpaceDataItem spaceDataItem);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mWorkspaceList.size() + 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        if (i10 == 0) {
            return 170;
        }
        if (i10 == 1) {
            return 171;
        }
        return i10 == 2 ? 173 : 174;
    }

    public int getSecondItemLayout() {
        return MiThemeCompat.getImpl().getOperationManual().getManualSecondItemLayout();
    }

    public int getStartIndex() {
        return 3;
    }

    public int getUserItemLayout() {
        return MiThemeCompat.getImpl().getOperationManual().getWorkSpacemanualItemLayout();
    }

    public void loadUserItem(CommonRecyclerViewHolder commonRecyclerViewHolder, int i10, int i11) {
        I i12 = this.mWorkspaceList.get(i11 - getStartIndex());
        commonRecyclerViewHolder.itemView.setContentDescription("");
        View view = commonRecyclerViewHolder.getView(R.id.style_item_data_layout);
        view.setBackgroundResource(this.mBackGround);
        view.setOnClickListener(this);
        view.setTag(Integer.valueOf(i11));
        loadUserItemByItem(commonRecyclerViewHolder, i12);
    }

    public void loadUserItemByItem(CommonRecyclerViewHolder commonRecyclerViewHolder, I i10) {
        setPanelGridRecyclerView((miuix.recyclerview.widget.RecyclerView) commonRecyclerViewHolder.getView(R.id.manual_item_recyclerview), i10);
        ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.style_item_name_space);
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.style_item_name);
        textView.setText(i10.mDisplayName);
        View view = commonRecyclerViewHolder.getView(R.id.style_item_indicator_layout);
        if (!i10.isActive()) {
            imageView.clearColorFilter();
            view.setVisibility(8);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            return;
        }
        if (i10.mShowMenu) {
            imageView.setColorFilter(com.android.camera.data.data.o.x());
        } else {
            imageView.clearColorFilter();
        }
        view.setVisibility(0);
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        View view2 = this.mDefaultView;
        if (view2 == null || view2.getVisibility() != 0) {
            return;
        }
        this.mDefaultView.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.mOnClickListener.onClick(view);
    }

    public void setDefaultItem(I i10) {
        this.mDefaultItem = i10;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void setItemBackgroundResource(int i10) {
        if (this.mBackGround != i10) {
            this.mBackGround = i10;
            notifyDataSetChanged();
        }
    }

    public void setOperationLayoutParams(View view) {
        ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).width = view.getResources().getDimensionPixelSize(R.dimen.dju);
    }

    public abstract void setPanelGridRecyclerView(miuix.recyclerview.widget.RecyclerView recyclerView, BaseWorkspaceItem baseWorkspaceItem);

    @SuppressLint({"NotifyDataSetChanged"})
    public void updateDisplayChanged() {
        notifyDataSetChanged();
    }

    public boolean updateDisplayStatus(boolean z4, boolean z7, boolean z10) {
        if (this.mIsGallery == z4 && this.mIsLaptop == z7 && this.mIsVertical == z10) {
            return false;
        }
        this.mIsGallery = z4;
        this.mIsLaptop = z7;
        this.mIsVertical = z10;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
        onBindViewHolder((CommonRecyclerViewHolder) viewHolder, i10, (List<Object>) list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public CommonRecyclerViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        View viewInflate;
        if (i10 == 170 || i10 == 171 || i10 == 173) {
            View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(MiThemeCompat.getImpl().getOperationManual().getWorkSpaceOperationItemLayout(), viewGroup, false);
            if (this.mIsVertical) {
                setOperationLayoutParams(viewInflate2);
            }
            viewInflate = viewInflate2;
        } else {
            viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(getUserItemLayout(), viewGroup, false);
        }
        M.i.i(viewInflate);
        return new CommonRecyclerViewHolder(viewInflate);
    }

    public void onBindViewHolder(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, int i10, @NonNull List<Object> list) {
        if (list.isEmpty()) {
            onBindViewHolder(commonRecyclerViewHolder, i10);
        } else if (list.get(0) instanceof Boolean) {
            configItemState(commonRecyclerViewHolder, i10);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
        commonRecyclerViewHolder.itemView.setOnClickListener(this);
        commonRecyclerViewHolder.itemView.setTag(Integer.valueOf(i10));
        commonRecyclerViewHolder.itemView.setContentDescription("");
        configItemState(commonRecyclerViewHolder, i10);
    }
}
