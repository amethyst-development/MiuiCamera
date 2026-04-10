package com.android.camera2.compat.theme.custom.mm.manually.adapter;

import M.i;
import Xb.I;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.d;
import com.android.camera.data.data.o;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera2.compat.theme.MiThemeCompat;
import g6.C2634a;
import j6.C2796a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class PictureStyleTextAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {
    protected Map<String, c> mChildComponentDataPairMap;
    protected Context mContext;
    protected int mCurrentMode;
    public boolean mIsVertical;
    private int mItemWidth;
    protected List<d> mList;
    private int mMargin;
    protected View.OnClickListener mOnClickListener;
    private int mPadding;
    private boolean mRTL;
    protected int mSelectIndex;
    protected boolean mShowDisplayString;
    private int mVerticalPadding;

    public PictureStyleTextAdapter(Context context, int i10, List<d> list, Map<String, c> map, View.OnClickListener onClickListener, boolean z4) {
        Resources resources;
        int i11;
        this.mList = new ArrayList();
        this.mRTL = I.b(context);
        this.mList = list;
        this.mContext = context;
        this.mChildComponentDataPairMap = map;
        this.mCurrentMode = i10;
        this.mOnClickListener = onClickListener;
        this.mShowDisplayString = z4;
        if (C3290b.U()) {
            resources = context.getResources();
            i11 = R.dimen.d5d;
        } else {
            resources = context.getResources();
            i11 = R.dimen.d7h;
        }
        this.mItemWidth = resources.getDimensionPixelSize(i11);
        this.mVerticalPadding = context.getResources().getDimensionPixelSize(R.dimen.bbv);
        int size = this.mList.size();
        if (size == 3) {
            this.mPadding = this.mContext.getResources().getDimensionPixelSize(R.dimen.d7e);
            this.mMargin = this.mContext.getResources().getDimensionPixelSize(R.dimen.d7b);
        } else if (size == 4) {
            this.mPadding = this.mContext.getResources().getDimensionPixelSize(R.dimen.d7f);
            this.mMargin = this.mContext.getResources().getDimensionPixelSize(R.dimen.d7c);
        } else if (C3290b.U()) {
            this.mPadding = this.mContext.getResources().getDimensionPixelSize(R.dimen.d5c);
            this.mMargin = this.mContext.getResources().getDimensionPixelSize(R.dimen.d5b);
        } else {
            this.mPadding = this.mContext.getResources().getDimensionPixelSize(R.dimen.d7g);
            this.mMargin = this.mContext.getResources().getDimensionPixelSize(R.dimen.d7d);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mList.size();
    }

    public int getSelectedPosition() {
        return this.mSelectIndex;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public CommonRecyclerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new CommonRecyclerViewHolder(androidx.appcompat.widget.a.d(viewGroup, R.layout.ecs, viewGroup, false));
    }

    public void setSelectedPosition(int i10) {
        this.mSelectIndex = i10;
    }

    public void setVertical(boolean z4) {
        this.mIsVertical = z4;
    }

    public void updateViewPadding(int i10, View view, int i11) {
        Resources resources;
        int i12;
        if (C3290b.U()) {
            resources = view.getResources();
            i12 = R.dimen.d5d;
        } else {
            resources = view.getResources();
            i12 = R.dimen.d7h;
        }
        this.mItemWidth = resources.getDimensionPixelSize(i12);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.mItemWidth, -1);
        if (this.mIsVertical) {
            view.setPadding(this.mVerticalPadding, 0, 0, 0);
            if (i11 == 0) {
                view.setPadding(0, 0, 0, this.mMargin);
                layoutParams.height = this.mItemWidth + this.mMargin;
            } else if (i11 == i10 - 1) {
                view.setPadding(0, 0, 0, view.getResources().getDimensionPixelSize(R.dimen.d56));
                layoutParams.height = view.getResources().getDimensionPixelSize(R.dimen.d56) + this.mItemWidth;
            } else {
                view.setPadding(0, 0, 0, this.mPadding);
                layoutParams.height = this.mItemWidth + this.mPadding;
            }
        } else if (this.mRTL) {
            if (i11 == 0) {
                view.setPadding(0, 0, this.mMargin, 0);
                layoutParams.width = this.mItemWidth + this.mMargin;
            } else {
                view.setPadding(0, 0, this.mPadding, 0);
                layoutParams.width = this.mItemWidth + this.mPadding;
            }
        } else if (i11 == 0) {
            view.setPadding(this.mMargin, 0, 0, 0);
            layoutParams.width = this.mItemWidth + this.mMargin;
        } else {
            view.setPadding(this.mPadding, 0, 0, 0);
            layoutParams.width = this.mItemWidth + this.mPadding;
        }
        view.setLayoutParams(layoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, final int i10) {
        updateViewPadding(getItemCount(), commonRecyclerViewHolder.itemView, i10);
        final d dVar = this.mList.get(i10);
        commonRecyclerViewHolder.itemView.setTag(dVar);
        commonRecyclerViewHolder.itemView.setOnClickListener(this.mOnClickListener);
        i.j(0.98f, commonRecyclerViewHolder.itemView);
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.pic_style_key);
        TextView textView2 = (TextView) commonRecyclerViewHolder.getView(R.id.pic_style_value);
        C2634a.d(textView2, MiThemeCompat.getImpl().getOperationCommon().getCustomFont());
        if (this.mSelectIndex == i10) {
            textView.setSelected(true);
            textView.setTextColor(o.x());
            textView2.setTextColor(o.x());
        } else {
            textView.setSelected(false);
            textView.setTextColor(this.mContext.getColor(R.color.white));
            textView2.setTextColor(this.mContext.getColor(R.color.white));
        }
        textView.setText(dVar.f12799k);
        final String valueDisplayStringNotFromResource = this.mShowDisplayString ? this.mChildComponentDataPairMap.get(dVar.f12804p).getValueDisplayStringNotFromResource(this.mCurrentMode) : this.mChildComponentDataPairMap.get(dVar.f12804p).getComponentValue(this.mCurrentMode);
        textView2.setText(valueDisplayStringNotFromResource);
        commonRecyclerViewHolder.itemView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.camera2.compat.theme.custom.mm.manually.adapter.PictureStyleTextAdapter.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
                accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, -1.0f, PictureStyleTextAdapter.this.mList.size(), i10));
                C2796a.f(accessibilityNodeInfo, PictureStyleTextAdapter.this.mContext.getString(dVar.f12799k) + valueDisplayStringNotFromResource);
            }
        });
    }
}
