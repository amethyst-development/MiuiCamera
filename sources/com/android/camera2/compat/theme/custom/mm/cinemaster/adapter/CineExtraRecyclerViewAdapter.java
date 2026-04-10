package com.android.camera2.compat.theme.custom.mm.cinemaster.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.a;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.d;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.fragment.manually.adapter.ExtraRecyclerViewAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.ui.ColorImageView;
import i2.InterfaceC2752h;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class CineExtraRecyclerViewAdapter extends ExtraRecyclerViewAdapter {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public CineExtraRecyclerViewAdapter(c cVar, int i10, InterfaceC2752h interfaceC2752h, int i11, int i12) {
        this(null, cVar, i10, interfaceC2752h, i11, i12);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // com.android.camera.fragment.manually.adapter.ExtraRecyclerViewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    @JacocoForceIgnore
    public CommonRecyclerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        CommonRecyclerViewHolder commonRecyclerViewHolder = new CommonRecyclerViewHolder(a.d(viewGroup, R.layout.e_d, viewGroup, false));
        Folme.useAt(commonRecyclerViewHolder.itemView).touch().clearTintColor().handleTouchOf(commonRecyclerViewHolder.itemView, new AnimConfig[0]);
        return commonRecyclerViewHolder;
    }

    @Override // com.android.camera.fragment.manually.adapter.ExtraRecyclerViewAdapter
    @JacocoForceIgnore
    public void updateItemSelectState(CommonRecyclerViewHolder commonRecyclerViewHolder, Boolean bool) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.v1()) {
            commonRecyclerViewHolder.itemView.setBackgroundResource(R.drawable.ic_bg_cine_manually_extra_item);
        } else {
            commonRecyclerViewHolder.itemView.setBackgroundResource(R.drawable.ic_bg_cine_manually_extra_item_yellow);
        }
        commonRecyclerViewHolder.itemView.setActivated(bool.booleanValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @JacocoForceIgnore
    public CineExtraRecyclerViewAdapter(BaseFragment baseFragment, c cVar, int i10, InterfaceC2752h interfaceC2752h, int i11, int i12) {
        super(baseFragment, cVar, i10, interfaceC2752h, i11, i12);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // com.android.camera.fragment.manually.adapter.ExtraRecyclerViewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    @JacocoForceIgnore
    public void onBindViewHolder(CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
        d dVar = this.mComponentData.getItems().get(i10);
        String str = dVar.f12804p;
        commonRecyclerViewHolder.itemView.setOnClickListener(this);
        commonRecyclerViewHolder.itemView.setTag(str);
        if (BaseFragment.isRightLandScape(this.mDegree) || BaseFragment.isFlipRotate(this.mDegree)) {
            commonRecyclerViewHolder.itemView.setRotation(180.0f);
        } else {
            commonRecyclerViewHolder.itemView.setRotation(0.0f);
        }
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.cine_extra_item_text);
        ColorImageView colorImageView = (ColorImageView) commonRecyclerViewHolder.getView(R.id.cine_extra_item_image);
        if (this.mComponentData.getDisplayTitleString() == R.string.gbw || this.mComponentData.getDisplayTitleString() == R.string.gbx || dVar.f12793c == -1) {
            colorImageView.setVisibility(8);
        } else {
            colorImageView.setVisibility(0);
            colorImageView.setImageResource(dVar.f12793c);
            int i11 = dVar.e;
            if (i11 != -1) {
                colorImageView.setBackgroundResource(i11);
            } else {
                colorImageView.setBackground(null);
            }
        }
        if (dVar.f12799k != -1) {
            textView.setVisibility(0);
            textView.setText(dVar.f12799k);
        } else {
            String str2 = dVar.f12802n;
            if (str2 == null || str2.isEmpty()) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(dVar.f12802n);
            }
        }
        if (dVar.f12807s) {
            textView.setAlpha(0.5f);
            commonRecyclerViewHolder.itemView.setClickable(false);
        }
        updateItemSelectState(commonRecyclerViewHolder, Boolean.valueOf(str.equals(this.mComponentData.getComponentValue(this.mCurrentMode))));
        if (dVar.f12801m > 0) {
            View view = commonRecyclerViewHolder.itemView;
            view.setContentDescription(view.getContext().getString(dVar.f12801m));
        }
    }
}
