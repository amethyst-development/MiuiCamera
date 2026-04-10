package com.android.camera.description;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import dc.b;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public class DualVideoAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12860a;

    public DualVideoAdapter() {
        this.f12860a = b.a() ? 4 : 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f12860a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        View viewD;
        if (i10 == 0) {
            viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.e8u, viewGroup, false);
            if (b.a()) {
                ((TextView) viewD.findViewById(R.id.function_description)).setText(R.string.fhm);
            } else {
                ((TextView) viewD.findViewById(R.id.function_description)).setText(R.string.fhl);
            }
        } else if (i10 == 1) {
            viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.e8v, viewGroup, false);
            if (b.a()) {
                ((TextView) viewD.findViewById(R.id.function_description)).setText(R.string.fhp);
            } else {
                ((TextView) viewD.findViewById(R.id.function_description)).setText(R.string.fho);
            }
        } else if (i10 == 2) {
            viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.e8t, viewGroup, false);
            if (b.a()) {
                ((TextView) viewD.findViewById(R.id.function_description)).setText(R.string.fht);
            } else {
                ((TextView) viewD.findViewById(R.id.function_description)).setText(R.string.fhs);
            }
        } else if (i10 != 3) {
            viewD = null;
        } else {
            String str = String.format(viewGroup.getResources().getString(R.string.fhr), 1);
            String str2 = String.format(viewGroup.getResources().getString(R.string.fhr), 2);
            viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.e8w, viewGroup, false);
            ((TextView) viewD.findViewById(R.id.remote_p1)).setText(str);
            ((TextView) viewD.findViewById(R.id.remote_p2)).setText(str2);
            ((TextView) viewD.findViewById(R.id.remote_p11)).setText(str);
            ((TextView) viewD.findViewById(R.id.remote_p22)).setText(str2);
        }
        if (viewD != null && i10 == this.f12860a - 1) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewD.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = C3294f.b(54.54f);
            viewD.setLayoutParams(layoutParams);
        }
        return new CommonRecyclerViewHolder(viewD);
    }
}
