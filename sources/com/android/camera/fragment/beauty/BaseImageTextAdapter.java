package com.android.camera.fragment.beauty;

import A.C0628t2;
import A.C0644w3;
import A3.H2;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.log.Log;
import com.android.camera.ui.AdaptiveTextView;
import com.android.camera.ui.NormalRoundView;
import com.android.camera2.compat.theme.MiThemeCompat;
import j6.C2797b;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseImageTextAdapter<T> extends RecyclerView.Adapter<BaseImageTextAdapter<T>.BaseImageTextViewHolder> {
    private static final String TAG = "BaseImageTextAdapter";
    protected final Context mContext;
    private int mDegree;
    public List<T> mList;
    private int mNewPos;
    public a mOnItemSelectListener;
    protected z mPanelItemStyle;
    protected RecyclerView mRecyclerView;
    protected int mSelectedIndex;

    public abstract class BaseImageTextViewHolder extends CommonRecyclerViewHolder implements View.OnClickListener {
        protected int mDataPosition;
        protected ImageView mIndicator;
        protected ImageView mItemImageView;
        protected AdaptiveTextView mNameTextView;

        public BaseImageTextViewHolder(View view) {
            super(view);
            initRoundItemParent(view);
            this.mItemImageView = (ImageView) view.findViewById(R.id.item_image_view);
            this.mNameTextView = (AdaptiveTextView) view.findViewById(R.id.name_text_view);
            this.mIndicator = (ImageView) view.findViewById(R.id.item_selected_indicator);
            view.setOnClickListener(this);
            M.i.e(view);
        }

        private void initRoundItemParent(View view) {
            NormalRoundView normalRoundView = (NormalRoundView) view.findViewById(R.id.makeups_container_wrapper);
            if (normalRoundView == null) {
                return;
            }
            normalRoundView.setCornerRadius(BaseImageTextAdapter.this.mContext.getResources().getDimensionPixelSize(BaseImageTextAdapter.this.mPanelItemStyle.f13754a));
        }

        private void onItemHolderClick(BaseImageTextViewHolder baseImageTextViewHolder, boolean z4) {
            a aVar = BaseImageTextAdapter.this.mOnItemSelectListener;
            if (aVar != null) {
                aVar.d1(this.mDataPosition, z4, baseImageTextViewHolder.itemView);
            }
        }

        public View[] getRotateViews() {
            return new View[0];
        }

        public boolean isItemEnable() {
            return true;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BaseImageTextAdapter.this.mRecyclerView.isEnabled() && !Z3.a.b()) {
                BaseImageTextAdapter.this.mNewPos = this.mDataPosition;
                int i10 = BaseImageTextAdapter.this.mNewPos;
                BaseImageTextAdapter baseImageTextAdapter = BaseImageTextAdapter.this;
                int i11 = baseImageTextAdapter.mSelectedIndex;
                if (i10 == i11) {
                    onItemHolderClick(this, true);
                    return;
                }
                baseImageTextAdapter.mSelectedIndex = baseImageTextAdapter.mNewPos;
                onItemHolderClick(this, false);
                if (isItemEnable()) {
                    updateSelectedView(i11);
                } else {
                    BaseImageTextAdapter.this.mSelectedIndex = i11;
                }
            }
        }

        public abstract void setData(T t10, int i10);

        public void setDataToView(T t10, int i10) {
            this.itemView.setTag(t10);
            this.itemView.setActivated(i10 == BaseImageTextAdapter.this.mSelectedIndex);
            this.mDataPosition = i10;
            if (this.mIndicator != null) {
                BaseImageTextAdapter baseImageTextAdapter = BaseImageTextAdapter.this;
                Drawable drawable = AppCompatResources.getDrawable(baseImageTextAdapter.mContext, baseImageTextAdapter.mPanelItemStyle.b);
                BaseImageTextAdapter baseImageTextAdapter2 = BaseImageTextAdapter.this;
                z zVar = baseImageTextAdapter2.mPanelItemStyle;
                Context context = baseImageTextAdapter2.mContext;
                boolean zH = Y.a.f10219f.h();
                zVar.getClass();
                kotlin.jvm.internal.l.f(context, "context");
                drawable.setTint(zH ? com.android.camera.data.data.o.x() : ContextCompat.getColor(context, R.color.white));
                this.mIndicator.setImageDrawable(drawable);
                this.mIndicator.setVisibility(i10 != BaseImageTextAdapter.this.mSelectedIndex ? 8 : 0);
            }
            if (this.mItemImageView != null) {
                if (!com.android.camera.features.mode.capture.A.c() || Y.a.f10219f.h()) {
                    this.mItemImageView.setBackgroundResource(BaseImageTextAdapter.this.mPanelItemStyle.d.intValue());
                } else {
                    this.mItemImageView.setBackgroundResource(BaseImageTextAdapter.this.mPanelItemStyle.f13755c.intValue());
                }
            }
            setData(t10, i10);
            if (this.mNameTextView != null) {
                if (Y.a.f10219f.h()) {
                    this.mNameTextView.setTextColor(Y.d.f10231c.a(R.color.top_config_color_mm, true));
                    this.mNameTextView.setShadowLayer(0.0f, 0.0f, 0.0f, BaseImageTextAdapter.this.mContext.getColor(R.color.alpha24_black));
                } else {
                    z zVar2 = BaseImageTextAdapter.this.mPanelItemStyle;
                    AdaptiveTextView adaptiveTextView = this.mNameTextView;
                    this.itemView.isActivated();
                    zVar2.getClass();
                    z.a(adaptiveTextView);
                }
                BaseImageTextAdapter.this.setBoCnTextSpacing(this.mNameTextView);
            }
        }

        public void updateSelectedView(int i10) {
            BaseImageTextViewHolder baseImageTextViewHolder = (BaseImageTextViewHolder) BaseImageTextAdapter.this.mRecyclerView.findViewHolderForAdapterPosition(i10);
            BaseImageTextAdapter baseImageTextAdapter = BaseImageTextAdapter.this;
            BaseImageTextViewHolder baseImageTextViewHolder2 = (BaseImageTextViewHolder) baseImageTextAdapter.mRecyclerView.findViewHolderForAdapterPosition(baseImageTextAdapter.mSelectedIndex);
            if (baseImageTextViewHolder != null) {
                ImageView imageView = baseImageTextViewHolder.mIndicator;
                if (imageView != null) {
                    imageView.setVisibility(8);
                } else {
                    Log.e(BaseImageTextAdapter.TAG, C0644w3.i("pre.mIndicator is null for position: ", i10), new Object[0]);
                }
                baseImageTextViewHolder.itemView.setActivated(false);
                AdaptiveTextView adaptiveTextView = baseImageTextViewHolder.mNameTextView;
                if (adaptiveTextView != null) {
                    BaseImageTextAdapter.this.mPanelItemStyle.getClass();
                    z.a(adaptiveTextView);
                }
            }
            if (baseImageTextViewHolder2 != null) {
                ImageView imageView2 = baseImageTextViewHolder2.mIndicator;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                } else {
                    Log.e(BaseImageTextAdapter.TAG, "curr.mIndicator is null for position: " + BaseImageTextAdapter.this.mSelectedIndex, new Object[0]);
                }
                baseImageTextViewHolder2.itemView.setActivated(true);
                AdaptiveTextView adaptiveTextView2 = baseImageTextViewHolder2.mNameTextView;
                if (adaptiveTextView2 != null) {
                    BaseImageTextAdapter.this.mPanelItemStyle.getClass();
                    z.a(adaptiveTextView2);
                }
            }
            if (baseImageTextViewHolder == null) {
                BaseImageTextAdapter.this.notifyItemChanged(i10);
            }
        }
    }

    public static class ImageTextItemPadding extends RecyclerView.ItemDecoration {
        protected boolean mIsRTL;
        protected int mPadding;
        protected int mSize;
        protected int paddingStart;

        public ImageTextItemPadding(Context context) {
            this.mIsRTL = false;
            if (context != null) {
                this.paddingStart = context.getResources().getDimensionPixelSize(R.dimen.ddj);
                this.mPadding = context.getResources().getDimensionPixelSize(R.dimen.ddi);
                this.mIsRTL = Xb.I.b(context);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            this.mSize = state.getItemCount();
            itemOutRect(rect, childAdapterPosition, this.mPadding, this.mIsRTL);
        }

        public void itemOutRect(Rect rect, int i10, int i11, boolean z4) {
            if (!z4) {
                if (C3290b.U()) {
                    rect.set(i11, 0, 0, 0);
                    return;
                }
                int i12 = i10 == 0 ? this.paddingStart : 0;
                if (i10 == this.mSize - 1) {
                    i11 = this.paddingStart;
                }
                rect.set(i12, 0, i11, 0);
                return;
            }
            if (C3290b.U()) {
                if (i10 == 0) {
                    i11 = 0;
                }
                rect.set(0, 0, i11, 0);
            } else {
                if (i10 == this.mSize - 1) {
                    i11 = this.paddingStart;
                }
                rect.set(i11, 0, i10 == 0 ? this.paddingStart : 0, 0);
            }
        }
    }

    public interface a {
        void d1(int i10, boolean z4, View view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public BaseImageTextAdapter(Context context, List<T> list) {
        this(context, 0, list, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBoCnTextSpacing(TextView textView) {
        if (C2797b.d("bo")) {
            textView.setLineSpacing(1.0f, 1.2f);
            textView.setTextSize(0, textView.getResources().getDimensionPixelSize(R.dimen.ddn));
        }
    }

    public T getItemAt(int i10) {
        List<T> list = this.mList;
        if (list == null) {
            return null;
        }
        return list.get(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<T> list = this.mList;
        if (list != null) {
            return list.size();
        }
        Log.e(TAG, " getItems() = null ", new Object[0]);
        return 0;
    }

    public List<T> getItems() {
        return this.mList;
    }

    public int getLayoutResourceId(int i10) {
        return R.layout.egh;
    }

    public int getNewPos() {
        return this.mNewPos;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public boolean isAvailablePosition(int i10) {
        return this.mList != null && i10 < getItemCount() && i10 >= 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.mRecyclerView = recyclerView;
    }

    public abstract BaseImageTextAdapter<T>.BaseImageTextViewHolder onCreateBaseRecyclerViewHolder(@NonNull View view, int i10);

    public boolean scrollIfNeed(int i10) {
        int iMax;
        int dimensionPixelSize;
        RecyclerView.LayoutManager layoutManager = this.mRecyclerView.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return false;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        if (i10 == linearLayoutManager.findFirstVisibleItemPosition() || i10 == linearLayoutManager.findFirstCompletelyVisibleItemPosition()) {
            iMax = Math.max(0, i10 - 1);
            dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.ddi);
        } else {
            iMax = (i10 == linearLayoutManager.findLastVisibleItemPosition() || i10 == linearLayoutManager.findLastCompletelyVisibleItemPosition()) ? Math.min(i10 + 1, linearLayoutManager.getItemCount() - 1) : i10;
            dimensionPixelSize = 0;
        }
        if (dimensionPixelSize != 0) {
            linearLayoutManager.scrollToPositionWithOffset(iMax, dimensionPixelSize);
        } else {
            linearLayoutManager.scrollToPosition(iMax);
        }
        return iMax != i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setAccessible(View view, int i10, boolean z4) {
        setAccessible(view, i10, z4, false);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void setItems(List<T> list) {
        this.mList = list;
        notifyDataSetChanged();
    }

    public void setOnItemSelectListener(a aVar) {
        this.mOnItemSelectListener = aVar;
    }

    public void setRotation(int i10) {
        this.mDegree = i10;
    }

    public void setSelectedIndex(int i10) {
        this.mSelectedIndex = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public BaseImageTextAdapter(Context context, List<T> list, int i10) {
        this(context, i10, list, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull BaseImageTextViewHolder baseImageTextViewHolder, int i10) {
        if (this.mList == null || i10 > r0.size() - 1) {
            return;
        }
        T t10 = this.mList.get(i10);
        if (t10 == null) {
            Log.e(TAG, "data null error", new Object[0]);
        }
        if (baseImageTextViewHolder.getRotateViews() != null) {
            for (View view : baseImageTextViewHolder.getRotateViews()) {
                view.setRotation(this.mDegree);
            }
        }
        try {
            baseImageTextViewHolder.setDataToView(t10, i10);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseImageTextViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return onCreateBaseRecyclerViewHolder(LayoutInflater.from(this.mContext).inflate(getLayoutResourceId(i10), viewGroup, false), i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setAccessible(View view, int i10, boolean z4, boolean z7) {
        String string = view.getContext().getString(R.string.fow);
        if (i10 > 0) {
            string = view.getContext().getString(i10);
        }
        setAccessible(view, string, z4, z7);
    }

    public BaseImageTextAdapter(Context context, int i10, List<T> list, a aVar) {
        this.mContext = context;
        this.mList = list;
        this.mSelectedIndex = i10;
        this.mOnItemSelectListener = aVar;
        this.mPanelItemStyle = MiThemeCompat.getImpl().getOperationPopUpNewStyle().getPanelItemStyle();
    }

    public void setAccessible(View view, String str, boolean z4) {
        setAccessible(view, str, z4, false);
    }

    public void setAccessible(View view, String str, boolean z4, boolean z7) {
        if (view == null) {
            return;
        }
        if (z4) {
            StringBuilder sbI = H2.i(str, ", ");
            sbI.append(view.getContext().getString(R.string.eu1));
            view.setContentDescription(sbI.toString());
            if (C0628t2.f402f.d) {
                view.postDelayed(new V1.l(view, 1), z7 ? 500L : 100L);
                return;
            }
            return;
        }
        view.setContentDescription(str);
    }
}
