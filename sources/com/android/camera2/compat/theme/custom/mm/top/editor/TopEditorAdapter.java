package com.android.camera2.compat.theme.custom.mm.top.editor;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.log.Log;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0015J\u0014\u0010\u0016\u001a\u00020\u00112\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/android/camera2/compat/theme/custom/mm/top/editor/TopEditorAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/android/camera2/compat/theme/custom/mm/top/editor/TopEditorViewHolder;", "data", "", "Lcom/android/camera/data/data/ComponentDataItem;", "<init>", "(Ljava/util/List;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemCount", "getItemViewType", "position", "onBindViewHolder", "", "holder", "setItemViewSize", "isBar", "", "updateData", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TopEditorAdapter extends RecyclerView.Adapter<TopEditorViewHolder> {
    public static final String TAG = "TopEditorAdapter";
    private List<? extends com.android.camera.data.data.d> data;

    public TopEditorAdapter(List<? extends com.android.camera.data.data.d> data) {
        l.f(data, "data");
        this.data = data;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return TopEditorHelperKt.isPlaceHolder(position) ? 1 : 0;
    }

    public final void setItemViewSize(TopEditorViewHolder holder, boolean isBar) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        l.f(holder, "holder");
        View itemView = holder.itemView;
        l.e(itemView, "itemView");
        LottieAnimationView icon = holder.getIcon();
        holder.getText().setVisibility(isBar ? 4 : 0);
        int dimensionPixelSize3 = itemView.getResources().getDimensionPixelSize(R.dimen.dny);
        int dimensionPixelSize4 = itemView.getResources().getDimensionPixelSize(R.dimen.do3);
        if (isBar) {
            dimensionPixelSize3 = itemView.getResources().getDimensionPixelSize(R.dimen.dnz);
            dimensionPixelSize2 = itemView.getResources().getDimensionPixelSize(R.dimen.dnw);
            dimensionPixelSize = itemView.getResources().getDimensionPixelSize(R.dimen.dnx);
            TopEditorHelperKt.updateItemBackground(icon, false);
        } else {
            TopEditorHelperKt.updateItemBackground(icon, true);
            dimensionPixelSize = dimensionPixelSize4;
            dimensionPixelSize2 = 0;
        }
        ViewGroup.LayoutParams layoutParams = icon.getLayoutParams();
        l.d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.width = dimensionPixelSize3;
        layoutParams2.height = dimensionPixelSize3;
        layoutParams2.setMargins(0, dimensionPixelSize2, 0, dimensionPixelSize2);
        icon.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        Log.d(TAG, "setItemViewSize: holder = " + holder + " isBar = " + isBar, new Object[0]);
    }

    public final void updateData(List<? extends com.android.camera.data.data.d> data) {
        l.f(data, "data");
        Log.d(TAG, "updateData: data = " + data, new Object[0]);
        this.data = data;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(TopEditorViewHolder holder, int position) {
        l.f(holder, "holder");
        Log.d(TAG, "onBindViewHolder: position = " + position, new Object[0]);
        if (TopEditorHelperKt.isPlaceHolder(position)) {
            return;
        }
        boolean zIsPosInBar = TopEditorHelperKt.isPosInBar(position);
        com.android.camera.data.data.d dVar = this.data.get(position);
        String str = dVar.f12804p;
        View itemView = holder.itemView;
        l.e(itemView, "itemView");
        itemView.setTag(str);
        LottieAnimationView icon = holder.getIcon();
        TextView text = holder.getText();
        text.setVisibility(zIsPosInBar ? 8 : 0);
        setItemViewSize(holder, zIsPosInBar);
        int i10 = dVar.f12796h;
        if (i10 != 0) {
            icon.setAnimation(i10);
            icon.setProgress(1.0f);
        } else {
            int i11 = dVar.f12793c;
            if (i11 != -1) {
                icon.setImageResource(i11);
            }
        }
        if (dVar.f12799k != -1) {
            text.setText(itemView.getResources().getString(dVar.f12799k));
        }
        l.c(str);
        itemView.setVisibility(TopEditorHelperKt.isBlank(str) ? 4 : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public TopEditorViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        l.f(parent, "parent");
        Log.d(TAG, "onCreateViewHolder: viewType = " + viewType, new Object[0]);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        View viewInflate = viewType == 1 ? layoutInflaterFrom.inflate(R.layout.efw, parent, false) : layoutInflaterFrom.inflate(R.layout.efv, parent, false);
        l.c(viewInflate);
        return new TopEditorViewHolder(viewInflate);
    }
}
