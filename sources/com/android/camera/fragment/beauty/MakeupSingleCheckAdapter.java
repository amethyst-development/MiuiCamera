package com.android.camera.fragment.beauty;

import A.C0628t2;
import A.RunnableC0616r0;
import A3.H2;
import V3.InterfaceC1092r0;
import V3.e1;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.AdaptiveTextView;
import com.android.camera.ui.ColorImageView;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.beauty.BeautyProcessRing;
import f0.d0;
import j6.C2797b;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MakeupSingleCheckAdapter extends RecyclerView.Adapter<SingleCheckViewHolder> {
    private static final String TAG = "MakeupSingleCheckAdapter";
    protected static boolean mIsGallery = false;
    protected static boolean mIsLaptop = false;
    protected static boolean mIsVertical = false;
    protected d0 mComponentRunningShine;
    public Context mContext;
    protected int mDegree;
    protected LinearLayout mMakeupItem;
    protected int mPositionFirstItem;
    protected int mPositionLastItem;
    public RecyclerView mRecyclerView;
    public List<com.android.camera.data.data.w> mSingleCheckList;
    private AdapterView.OnItemClickListener onItemClickListener;
    public int mSelectedItem = 0;
    public int mPreSelectedItem = 0;
    private int mTextCount = 1;

    public abstract class SingleCheckViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        protected boolean isActive;
        public View itemView;
        public MakeupSingleCheckAdapter mAdapter;
        public ColorImageView mBase;
        public BeautyProcessRing mBeautyProcessRing;
        public AdaptiveTextView mText;

        public SingleCheckViewHolder(View view, MakeupSingleCheckAdapter makeupSingleCheckAdapter) {
            super(view);
            this.mAdapter = makeupSingleCheckAdapter;
            this.itemView = view;
            this.mText = (AdaptiveTextView) view.findViewById(R.id.makeup_item_name);
            this.mBase = (ColorImageView) view.findViewById(R.id.makeup_item_icon);
            this.mBeautyProcessRing = (BeautyProcessRing) view.findViewById(R.id.makeup_process);
            view.setOnClickListener(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setDataToView$0() {
            int height = this.mText.getHeight();
            int dimensionPixelSize = MakeupSingleCheckAdapter.this.mTextCount * this.mText.getResources().getDimensionPixelSize(R.dimen.ddl);
            if (height < dimensionPixelSize) {
                this.mText.setHeight(dimensionPixelSize);
            }
        }

        private void setBoCnTextSpacing(TextView textView) {
            if (C2797b.d("bo")) {
                textView.setLineSpacing(1.0f, 1.2f);
                textView.setTextSize(0, textView.getResources().getDimensionPixelSize(R.dimen.ddn));
            }
        }

        public boolean isEnable() {
            AdaptiveTextView adaptiveTextView;
            ColorImageView colorImageView = this.mBase;
            return colorImageView != null && colorImageView.getAlpha() == 1.0f && (adaptiveTextView = this.mText) != null && adaptiveTextView.getAlpha() == 1.0f;
        }

        public boolean isSelected(int i10) {
            return i10 == MakeupSingleCheckAdapter.this.mSelectedItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int adapterPosition = getAdapterPosition();
            boolean z4 = view.getTag() instanceof com.android.camera.data.data.w ? ((com.android.camera.data.data.w) view.getTag()).f12827g : false;
            MakeupSingleCheckAdapter makeupSingleCheckAdapter = MakeupSingleCheckAdapter.this;
            int i10 = makeupSingleCheckAdapter.mSelectedItem;
            if (adapterPosition == i10 || z4) {
                makeupSingleCheckAdapter.onItemHolderClick(this);
                return;
            }
            makeupSingleCheckAdapter.mPreSelectedItem = i10;
            makeupSingleCheckAdapter.mSelectedItem = adapterPosition;
            SingleCheckViewHolder singleCheckViewHolder = (SingleCheckViewHolder) makeupSingleCheckAdapter.mRecyclerView.findViewHolderForAdapterPosition(i10);
            MakeupSingleCheckAdapter makeupSingleCheckAdapter2 = MakeupSingleCheckAdapter.this;
            SingleCheckViewHolder singleCheckViewHolder2 = (SingleCheckViewHolder) makeupSingleCheckAdapter2.mRecyclerView.findViewHolderForAdapterPosition(makeupSingleCheckAdapter2.mSelectedItem);
            if (singleCheckViewHolder != null) {
                MakeupSingleCheckAdapter makeupSingleCheckAdapter3 = MakeupSingleCheckAdapter.this;
                if (makeupSingleCheckAdapter3.normalItem(makeupSingleCheckAdapter3.mPreSelectedItem)) {
                    AdaptiveTextView adaptiveTextView = singleCheckViewHolder.mText;
                    MakeupSingleCheckAdapter makeupSingleCheckAdapter4 = MakeupSingleCheckAdapter.this;
                    adaptiveTextView.setContentDescription(makeupSingleCheckAdapter4.mContext.getString(makeupSingleCheckAdapter4.mSingleCheckList.get(makeupSingleCheckAdapter4.mPreSelectedItem).b));
                    MakeupSingleCheckAdapter makeupSingleCheckAdapter5 = MakeupSingleCheckAdapter.this;
                    makeupSingleCheckAdapter5.notifyItemChanged(makeupSingleCheckAdapter5.mPreSelectedItem);
                }
            }
            if (singleCheckViewHolder2 != null) {
                MakeupSingleCheckAdapter makeupSingleCheckAdapter6 = MakeupSingleCheckAdapter.this;
                if (makeupSingleCheckAdapter6.normalItem(makeupSingleCheckAdapter6.mSelectedItem)) {
                    MakeupSingleCheckAdapter makeupSingleCheckAdapter7 = MakeupSingleCheckAdapter.this;
                    String string = makeupSingleCheckAdapter7.mContext.getString(makeupSingleCheckAdapter7.mSingleCheckList.get(makeupSingleCheckAdapter7.mSelectedItem).b);
                    AdaptiveTextView adaptiveTextView2 = singleCheckViewHolder2.mText;
                    StringBuilder sbI = H2.i(string, ", ");
                    sbI.append(MakeupSingleCheckAdapter.this.mContext.getString(R.string.eu1));
                    adaptiveTextView2.setContentDescription(sbI.toString());
                    MakeupSingleCheckAdapter makeupSingleCheckAdapter8 = MakeupSingleCheckAdapter.this;
                    makeupSingleCheckAdapter8.notifyItemChanged(makeupSingleCheckAdapter8.mSelectedItem);
                }
            }
            if (singleCheckViewHolder == null) {
                MakeupSingleCheckAdapter makeupSingleCheckAdapter9 = MakeupSingleCheckAdapter.this;
                makeupSingleCheckAdapter9.notifyItemChanged(makeupSingleCheckAdapter9.mPreSelectedItem);
            }
            MakeupSingleCheckAdapter.this.onItemHolderClick(this);
            onItemClick(view);
        }

        public void onItemClick(View view) {
        }

        public void setDataToView(com.android.camera.data.data.w wVar, int i10) {
            this.itemView.setTag(wVar);
            this.isActive = i10 == MakeupSingleCheckAdapter.this.mSelectedItem;
            if (C2797b.d("bo")) {
                this.mText.setCustomText(this.itemView.getResources().getString(wVar.b));
            } else {
                this.mText.setText(this.itemView.getResources().getString(wVar.b));
            }
            this.mText.post(new RunnableC0616r0(this, 18));
            setBoCnTextSpacing(this.mText);
            this.mText.setTextColor(MakeupSingleCheckAdapter.this.mContext.getColor(R.color.white));
            this.mBase.setImageResource(wVar.f12824a);
            MakeupSingleCheckAdapter.this.setAccessible(this.itemView, wVar.b, isSelected(i10));
            if (wVar.f12827g) {
                this.mBase.setAlpha(0.5f);
                this.mText.setAlpha(0.5f);
            } else if (this.mBase.getAlpha() < 1.0f) {
                this.mBase.setAlpha(1.0f);
                this.mText.setAlpha(1.0f);
            }
            this.mBeautyProcessRing.updateProcessColor(MakeupSingleCheckAdapter.this.mContext.getColor(R.color.alpha24_black));
            if ("NONE".equals(wVar.f12825c) || "RESET".equals(wVar.f12825c) || "AI_BEAUTY".equals(wVar.f12825c)) {
                this.mBeautyProcessRing.setTag(Integer.valueOf(MiThemeCompat.getImpl().getOperationPopUpNewStyle().getBeautyProcessRingTag()));
            } else {
                this.mBeautyProcessRing.setTag(Integer.valueOf(BeautyProcessRing.NORMAL));
            }
            if (!com.android.camera.features.mode.capture.A.c() || Y.a.f10219f.b) {
                this.mBeautyProcessRing.updateProcessColor(MakeupSingleCheckAdapter.this.mContext.getColor(R.color.alpha24_black));
            } else {
                this.mBeautyProcessRing.updateProcessColor(MakeupSingleCheckAdapter.this.mContext.getColor(R.color.white_alpha_12));
            }
            Y.a aVar = Y.a.f10219f;
            int iA = Y.d.f10231c.a(R.color.top_config_color_mm, aVar.h());
            this.mBase.setColorFilter(Y.a.c(iA, true));
            if (aVar.b) {
                this.mText.setTextColor(iA);
                this.mText.setShadowLayer(0.0f, 0.0f, 0.0f, MakeupSingleCheckAdapter.this.mContext.getColor(R.color.alpha24_black));
            } else {
                this.mText.setTextColor(MakeupSingleCheckAdapter.this.mContext.getColor(R.color.top_config_color_mm));
                this.mText.setShadowLayer(MakeupSingleCheckAdapter.this.mContext.getResources().getFloat(R.dimen.ddx), 0.0f, 0.0f, MakeupSingleCheckAdapter.this.mContext.getColor(R.color.alpha70_black));
            }
        }

        @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
        public void updateItemView(View view, int i10) {
            if (i10 < 0 || i10 >= MakeupSingleCheckAdapter.this.mSingleCheckList.size()) {
                return;
            }
            try {
                com.android.camera.data.data.w wVar = MakeupSingleCheckAdapter.this.mSingleCheckList.get(i10);
                if (this.mBeautyProcessRing == null) {
                    this.mBeautyProcessRing = (BeautyProcessRing) view.findViewById(R.id.makeup_process);
                }
                setDataToView(wVar, i10);
            } catch (Exception unused) {
            }
        }
    }

    public MakeupSingleCheckAdapter(Context context, List<com.android.camera.data.data.w> list, int i10, int i11) {
        this.mContext = context;
        this.mSingleCheckList = list;
        this.mPositionFirstItem = i10;
        this.mPositionLastItem = i11;
        mIsGallery = C3290b.N();
        mIsVertical = C3290b.U() || C3290b.Y();
        mIsLaptop = C3290b.P();
        this.mComponentRunningShine = InterfaceC1092r0.a().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onItemHolderClick$0(e1 e1Var) {
        e1Var.updateConfigItem(208);
    }

    public void bindNormalView(SingleCheckViewHolder singleCheckViewHolder, int i10) {
        this.mMakeupItem = (LinearLayout) singleCheckViewHolder.itemView.findViewById(R.id.ege);
        com.android.camera.data.data.w wVar = this.mSingleCheckList.get(i10);
        if (wVar.d && this.mComponentRunningShine.f21796c0) {
            M.i.m(singleCheckViewHolder.itemView);
        }
        try {
            singleCheckViewHolder.setDataToView(wVar, i10);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<com.android.camera.data.data.w> list = this.mSingleCheckList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public int getSelectedItem() {
        return this.mSelectedItem;
    }

    public boolean normalItem(int i10) {
        int i11 = this.mPositionFirstItem;
        return (i11 >= 0 && i10 >= i11 && i10 <= this.mPositionLastItem) || (i10 >= 0 && i10 < this.mSingleCheckList.size() && (TextUtils.equals(this.mSingleCheckList.get(i10).f12825c, "NONE") || TextUtils.equals(this.mSingleCheckList.get(i10).f12825c, "AI_BEAUTY")));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.mRecyclerView = recyclerView;
    }

    public void onItemHolderClick(SingleCheckViewHolder singleCheckViewHolder) {
        AdapterView.OnItemClickListener onItemClickListener = this.onItemClickListener;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(null, singleCheckViewHolder.itemView, singleCheckViewHolder.getAdapterPosition(), singleCheckViewHolder.getItemId());
            e1.impl().ifPresent(new Zc.c(5));
        }
    }

    public void setAccessible(View view, int i10, boolean z4) {
        if (view == null) {
            return;
        }
        if (z4) {
            view.setContentDescription(view.getContext().getString(i10) + ", " + view.getContext().getString(R.string.eu1));
            if (C0628t2.f402f.d) {
                view.postDelayed(new y(view, 0), 100L);
            }
        } else {
            view.setContentDescription(view.getContext().getString(i10));
        }
        view.setSelected(z4);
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

    public void setTextCount(int i10) {
        this.mTextCount = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
        onBindViewHolder((SingleCheckViewHolder) viewHolder, i10, (List<Object>) list);
    }

    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull SingleCheckViewHolder singleCheckViewHolder, int i10) {
        mIsGallery = C3290b.N();
        mIsVertical = C3290b.U() || C3290b.Y();
        mIsLaptop = C3290b.P();
    }

    public void onBindViewHolder(@NonNull SingleCheckViewHolder singleCheckViewHolder, int i10, @NonNull List<Object> list) {
        if (list.isEmpty()) {
            super.onBindViewHolder(singleCheckViewHolder, i10, list);
        } else {
            onBindViewHolder(singleCheckViewHolder, i10);
        }
    }
}
