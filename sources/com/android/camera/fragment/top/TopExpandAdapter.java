package com.android.camera.fragment.top;

import A.C0628t2;
import A3.q2;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class TopExpandAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.android.camera.data.data.c f14865a;
    public FragmentTopConfig b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14866c;
    public int d;
    public ArrayList e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14869h;

    public class a extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @JacocoForceIgnore
    public final int getItemCount() {
        ArrayList arrayList = this.e;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @JacocoForceIgnore
    public final int getItemViewType(int i10) {
        if (this.e == null) {
            return 0;
        }
        return this.f14865a.getDisplayTitleString();
    }

    public final int getSelectPosition() {
        int i10 = this.f14868g;
        return i10 == -1 ? this.f14869h : i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str = (String) view.getTag(R.integer.e3o);
        Integer num = (Integer) view.getTag(R.integer.e3n);
        if (num != null) {
            this.f14868g = num.intValue();
        }
        com.android.camera.data.data.c cVar = this.f14865a;
        if (str != null && !str.equals(this.f14866c)) {
            cVar.setComponentValue(this.d, str);
        }
        FragmentTopConfig fragmentTopConfig = this.b;
        if (fragmentTopConfig != null && str != null) {
            fragmentTopConfig.sf(cVar, this.f14866c, str);
        }
        this.f14866c = str;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new CommonRecyclerViewHolder(androidx.appcompat.widget.a.d(viewGroup, R.layout.emy, viewGroup, false));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(CommonRecyclerViewHolder commonRecyclerViewHolder, @SuppressLint({"RecyclerView"}) int i10) {
        com.android.camera.data.data.d dVar = (com.android.camera.data.data.d) this.e.get(i10);
        LabelItemView labelItemView = (LabelItemView) commonRecyclerViewHolder.itemView;
        String string = dVar.f12802n;
        if (string == null) {
            string = labelItemView.getResources().getString(dVar.f12799k);
        }
        labelItemView.setTag(R.integer.e3o, dVar.f12804p);
        labelItemView.setTag(R.integer.e3n, Integer.valueOf(i10));
        labelItemView.b(this.f14865a.getDisplayTitleString() == R.string.fep, dVar);
        labelItemView.setOnClickListener(this);
        M.i.n(labelItemView);
        if (this.f14866c.equals(dVar.f12804p)) {
            this.f14869h = i10;
        }
        if (!C0628t2.f402f.d) {
            labelItemView.setContentDescription(string);
            return;
        }
        if (this.f14866c.equals(dVar.f12804p)) {
            labelItemView.postDelayed(new q2(3, string, labelItemView, commonRecyclerViewHolder.itemView.getResources().getString(R.string.eu1)), 100L);
        } else {
            labelItemView.setContentDescription(string);
        }
        labelItemView.setAccessibilityDelegate(new a());
    }
}
