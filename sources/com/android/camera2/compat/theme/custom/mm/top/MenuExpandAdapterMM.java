package com.android.camera2.compat.theme.custom.mm.top;

import A.C0628t2;
import A3.C0673d0;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import j0.C2784a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MenuExpandAdapterMM extends RecyclerView.Adapter<CommonRecyclerViewHolder> implements View.OnClickListener {
    private int mAnchorViewX;
    private int mAnchorViewY;
    private com.android.camera.data.data.c mComponentData;
    private int mCurrentMode;
    private String mCurrentValue;
    private List<com.android.camera.data.data.d> mDatas;
    private int mDefaultSelectPosition;
    private ExpandListener mExpandListener;
    private int mSelectPosition = -1;
    private int mConfigItem = 176;

    public interface ExpandListener {
        void onExpandValueChange(com.android.camera.data.data.c cVar, String str, String str2, int i10);
    }

    public MenuExpandAdapterMM(com.android.camera.data.data.c cVar, ExpandListener expandListener) {
        this.mComponentData = cVar;
        this.mDatas = new ArrayList(cVar.getItems());
        this.mExpandListener = expandListener;
        e0.q qVar = ((C2784a.C0314a) Z.a.h()).b;
        this.mCurrentMode = qVar.B(qVar.f21573r);
        refreshValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onBindViewHolder$0(LabelItemViewMM labelItemViewMM, String str, String str2) {
        labelItemViewMM.setContentDescription(str + ", " + str2);
        labelItemViewMM.sendAccessibilityEvent(128);
    }

    public int getAnchorViewX() {
        return this.mAnchorViewX;
    }

    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public int getAnchorViewY() {
        return this.mAnchorViewY;
    }

    public com.android.camera.data.data.c getComponentData() {
        return this.mComponentData;
    }

    public int getCount() {
        return this.mDatas.size();
    }

    public List<com.android.camera.data.data.d> getDatas() {
        return this.mDatas;
    }

    public int getDefaultSelectPosition() {
        return this.mDefaultSelectPosition;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @JacocoForceIgnore
    public int getItemCount() {
        List<com.android.camera.data.data.d> list = this.mDatas;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @JacocoForceIgnore
    public int getItemViewType(int i10) {
        if (this.mDatas == null) {
            return 0;
        }
        return this.mComponentData.getDisplayTitleString();
    }

    public com.android.camera.data.data.d getSelectComponentDataItem() {
        return this.mDatas.get(getSelectPosition());
    }

    public int getSelectPosition() {
        int i10 = this.mSelectPosition;
        return i10 == -1 ? this.mDefaultSelectPosition : i10;
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NotifyDataSetChanged"})
    public void onClick(View view) {
        String str = (String) view.getTag(R.integer.e3o);
        Integer num = (Integer) view.getTag(R.integer.e3n);
        if (this.mDatas.get(num.intValue()).f12807s) {
            String disableReasonString = this.mComponentData.getDisableReasonString(view.getContext());
            if (disableReasonString != null) {
                V3.c1.impl().ifPresent(new C0673d0(disableReasonString, 9));
                return;
            }
            return;
        }
        this.mSelectPosition = num.intValue();
        ExpandListener expandListener = this.mExpandListener;
        if (expandListener != null && str != null) {
            expandListener.onExpandValueChange(this.mComponentData, this.mCurrentValue, str, this.mConfigItem);
        }
        this.mCurrentValue = str;
        notifyDataSetChanged();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public CommonRecyclerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new CommonRecyclerViewHolder(androidx.appcompat.widget.a.d(viewGroup, R.layout.emz, viewGroup, false));
    }

    public void refreshValue() {
        this.mCurrentValue = this.mComponentData.getComponentValue(this.mCurrentMode);
    }

    public void setAnchorViewX(int i10) {
        this.mAnchorViewX = i10;
    }

    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public void setAnchorViewY(int i10) {
        this.mAnchorViewY = i10;
    }

    public void setConfigItem(int i10) {
        this.mConfigItem = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(CommonRecyclerViewHolder commonRecyclerViewHolder, @SuppressLint({"RecyclerView"}) int i10) {
        String string;
        com.android.camera.data.data.d dVar = this.mDatas.get(i10);
        LabelItemViewMM labelItemViewMM = (LabelItemViewMM) commonRecyclerViewHolder.itemView;
        if (dVar.f12801m != 0) {
            string = labelItemViewMM.getResources().getString(dVar.f12801m);
        } else {
            string = dVar.f12802n;
            if (string == null) {
                string = labelItemViewMM.getResources().getString(dVar.f12799k);
            }
        }
        labelItemViewMM.setTag(R.integer.e3o, dVar.f12804p);
        labelItemViewMM.setTag(R.integer.e3n, Integer.valueOf(i10));
        labelItemViewMM.initView(this.mComponentData.isShowText(), dVar);
        labelItemViewMM.setOnClickListener(this);
        M.i.n(labelItemViewMM);
        if (this.mCurrentValue.equals(dVar.f12804p)) {
            this.mDefaultSelectPosition = i10;
        }
        if (!C0628t2.f402f.d) {
            labelItemViewMM.setContentDescription(string);
            labelItemViewMM.setEnabled(!dVar.f12807s);
            return;
        }
        if (this.mCurrentValue.equals(dVar.f12804p)) {
            labelItemViewMM.postDelayed(new RunnableC1619l(0, commonRecyclerViewHolder.itemView.getResources().getString(R.string.eu1), labelItemViewMM, string), 100L);
        } else if (dVar.f12807s) {
            labelItemViewMM.setImportantForAccessibility(2);
        } else {
            labelItemViewMM.setContentDescription(string);
        }
        labelItemViewMM.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.camera2.compat.theme.custom.mm.top.MenuExpandAdapterMM.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setEnabled(true);
            }
        });
    }
}
