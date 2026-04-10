package com.android.camera.fragment.manually.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.xiaomi.camera.basic.Global;
import i2.InterfaceC2752h;
import java.util.List;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;

/* JADX INFO: loaded from: classes2.dex */
public class ExtraRecyclerViewAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> implements View.OnClickListener {
    protected final BaseFragment mBaseFragment;
    protected final com.android.camera.data.data.c mComponentData;
    protected final int mCurrentMode;
    protected int mDegree;
    protected final int mItemWidth;
    protected final InterfaceC2752h mManuallyListener;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public ExtraRecyclerViewAdapter(com.android.camera.data.data.c cVar, int i10, InterfaceC2752h interfaceC2752h, int i11, int i12) {
        this(null, cVar, i10, interfaceC2752h, i11, i12);
    }

    public boolean couldNewValueTakeEffect(String str) {
        return (str == null || str.equals(this.mComponentData.getComponentValue(this.mCurrentMode))) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mComponentData.getItems().size();
    }

    public int getValuePosition() {
        String componentValue = this.mComponentData.getComponentValue(this.mCurrentMode);
        int itemCount = getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            if (componentValue.equals(this.mComponentData.getItems().get(i10).f12804p)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        BaseFragment baseFragment = this.mBaseFragment;
        if ((baseFragment == null || baseFragment.isEnableClick()) && !Z3.a.b()) {
            String str = (String) view.getTag();
            if (couldNewValueTakeEffect(str)) {
                String componentValue = this.mComponentData.getComponentValue(this.mCurrentMode);
                this.mComponentData.setComponentValue(this.mCurrentMode, str);
                int iFindIndexOfValue = this.mComponentData.findIndexOfValue(componentValue);
                int iFindIndexOfValue2 = this.mComponentData.findIndexOfValue(str);
                if (iFindIndexOfValue >= 0 && iFindIndexOfValue < getItemCount()) {
                    notifyItemChanged(iFindIndexOfValue, Boolean.FALSE);
                }
                if (iFindIndexOfValue2 >= 0 && iFindIndexOfValue2 < getItemCount()) {
                    notifyItemChanged(iFindIndexOfValue2, Boolean.TRUE);
                }
                InterfaceC2752h interfaceC2752h = this.mManuallyListener;
                if (interfaceC2752h != null) {
                    interfaceC2752h.onManuallyDataChanged(this.mComponentData, componentValue, str, false, this.mCurrentMode, 1);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public CommonRecyclerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.ebt, viewGroup, false);
        viewD.getLayoutParams().width = this.mItemWidth;
        return new CommonRecyclerViewHolder(viewD);
    }

    public void setDegree(int i10) {
        this.mDegree = i10;
    }

    public void updateItemSelectState(CommonRecyclerViewHolder commonRecyclerViewHolder, Boolean bool) {
        commonRecyclerViewHolder.itemView.setBackgroundResource(R.drawable.ic_bg_manully_extra_cv);
        commonRecyclerViewHolder.itemView.setActivated(bool.booleanValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ExtraRecyclerViewAdapter(BaseFragment baseFragment, com.android.camera.data.data.c cVar, int i10, InterfaceC2752h interfaceC2752h, int i11, int i12) {
        this.mBaseFragment = baseFragment;
        this.mComponentData = cVar;
        this.mCurrentMode = i10;
        this.mManuallyListener = interfaceC2752h;
        this.mItemWidth = i11;
        this.mDegree = i12;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10, List list) {
        onBindViewHolder((CommonRecyclerViewHolder) viewHolder, i10, (List<Object>) list);
    }

    public void onBindViewHolder(CommonRecyclerViewHolder commonRecyclerViewHolder, int i10, List<Object> list) {
        if (list != null && !list.isEmpty()) {
            if (list.get(0) instanceof Boolean) {
                updateItemSelectState(commonRecyclerViewHolder, (Boolean) list.get(0));
                return;
            }
            return;
        }
        onBindViewHolder(commonRecyclerViewHolder, i10);
    }

    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
        com.android.camera.data.data.d dVar = this.mComponentData.getItems().get(i10);
        String str = dVar.f12804p;
        commonRecyclerViewHolder.itemView.setOnClickListener(this);
        Folme.useAt(commonRecyclerViewHolder.itemView).touch().clearTintColor().handleTouchOf(commonRecyclerViewHolder.itemView, new AnimConfig[0]);
        commonRecyclerViewHolder.itemView.setTag(str);
        commonRecyclerViewHolder.itemView.setRotation(this.mDegree);
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.extra_item_text);
        ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.extra_item_image);
        if (dVar.f12793c != -1) {
            imageView.setVisibility(0);
            imageView.setImageResource(dVar.f12793c);
            imageView.setBackgroundResource(dVar.e);
        } else {
            imageView.setVisibility(8);
        }
        if (dVar.f12799k != -1) {
            textView.setVisibility(0);
            textView.setText(dVar.f12799k);
        } else {
            textView.setVisibility(8);
        }
        updateItemSelectState(commonRecyclerViewHolder, Boolean.valueOf(str.equals(this.mComponentData.getComponentValue(this.mCurrentMode))));
        if (dVar.f12801m > 0) {
            commonRecyclerViewHolder.itemView.setContentDescription(Global.getApplication().getString(dVar.f12801m));
        }
    }
}
