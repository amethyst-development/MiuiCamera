package com.android.camera.fragment.mode.more;

import A.C0644w3;
import A.W;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.a;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.fragment.mode.FragmentMoreModeBase;
import com.android.camera.log.Log;
import j2.InterfaceC2787a;
import java.util.ArrayList;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class BaseEditCommonModeAdapter extends RecyclerView.Adapter<BaseModeSelectViewHolder> implements InterfaceC2787a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f14396a;
    public FragmentMoreModeBase b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f14397c;
    public String d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14398f;

    public class BaseModeSelectViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f14399a;
        public final View b;

        public BaseModeSelectViewHolder(@NonNull BaseEditCommonModeAdapter baseEditCommonModeAdapter, View view, int i10) {
            super(view);
            if (i10 != 0 && i10 != 10) {
                baseEditCommonModeAdapter.g(i10, view);
            } else {
                this.b = view.findViewById(R.id.mode_select_edit_item);
                this.f14399a = (TextView) view.findViewById(R.id.mode_select_edit_item_text);
            }
        }
    }

    public BaseEditCommonModeAdapter() {
        throw null;
    }

    @Override // j2.InterfaceC2787a
    public final void a(int i10, @NonNull d dVar) {
        this.f14396a.add(i10 - 1, dVar);
        notifyItemInserted(i10);
        if (C3290b.U()) {
            notifyItemChanged(0);
        }
    }

    @Override // j2.InterfaceC2787a
    public final boolean b(int i10, int i11) {
        int i12;
        ArrayList arrayList = this.f14396a;
        int i13 = i11 - 1;
        if (arrayList.size() <= i13 || arrayList.size() <= i10 - 1 || i13 < 0 || i12 < 0) {
            return false;
        }
        arrayList.add(i13, (d) arrayList.remove(i12));
        notifyItemMoved(i10, i11);
        return true;
    }

    @Override // j2.InterfaceC2787a
    public final void c(int i10) {
        this.f14396a.remove(i10 - 1);
        notifyItemRemoved(i10);
        if (C3290b.U()) {
            notifyItemChanged(0);
        }
    }

    @Override // j2.InterfaceC2787a
    public final void d(String str) {
        this.d = str;
    }

    public final int e(int i10) {
        Context context = this.f14397c;
        return ((context.getResources().getDimensionPixelSize(R.dimen.cu_) + context.getResources().getDimensionPixelSize(R.dimen.cwv)) * 2) + ((int) ((TextView) LayoutInflater.from(context).inflate(R.layout.ejv, (ViewGroup) null, false).findViewById(R.id.mode_select_edit_item_text)).getPaint().measureText(getItemText(i10 - 1)));
    }

    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public BaseModeSelectViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        if (i10 == 1 || i10 == 2) {
            View view = new View(this.f14397c);
            Log.d("BaseEditCommonModeAdapter", "[onCreateViewHolder] h&f", new Object[0]);
            return new BaseModeSelectViewHolder(this, view, i10);
        }
        View viewD = a.d(viewGroup, R.layout.ejv, viewGroup, false);
        viewD.setOnLongClickListener(this.b);
        return new BaseModeSelectViewHolder(this, viewD, i10);
    }

    public final void g(int i10, View view) {
        Context context = this.f14397c;
        boolean z4 = this.f14398f;
        if (i10 == 1) {
            if (!C3290b.U() || z4) {
                view.setLayoutParams(new RecyclerView.LayoutParams((C3290b.x().width() / 2) - (e(1) / 2), -1));
                return;
            }
            view.setLayoutParams(new RecyclerView.LayoutParams(-1, (context.getResources().getDimensionPixelSize(R.dimen.d5g) - (context.getResources().getDimensionPixelSize(R.dimen.d5i) * (getItemCount() - 2))) - context.getResources().getDimensionPixelSize(R.dimen.d5h)));
            return;
        }
        if (i10 != 2) {
            return;
        }
        if (C3290b.U() && !z4) {
            view.setLayoutParams(new RecyclerView.LayoutParams(-1, context.getResources().getDimensionPixelSize(R.dimen.d5h)));
        } else {
            view.setLayoutParams(new RecyclerView.LayoutParams((C3290b.x().width() / 2) - (e(this.f14396a.size()) / 2), -1));
        }
    }

    @Override // j2.InterfaceC2787a
    public final d getItem(int i10) {
        int i11 = i10 - 1;
        ArrayList arrayList = this.f14396a;
        if (arrayList == null || i11 < 0 || i11 >= arrayList.size()) {
            return null;
        }
        return (d) arrayList.get(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f14396a.size() + 2;
    }

    public final String getItemText(int i10) {
        if (i10 < 0) {
            Log.w("BaseEditCommonModeAdapter", C0644w3.i("getItemText fail, pos is ", i10), new Object[0]);
            return "";
        }
        d dVar = (d) this.f14396a.get(i10);
        int i11 = dVar.f12799k;
        if (i11 != -1) {
            return this.f14397c.getString(i11);
        }
        String str = dVar.f12802n;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("can't find mode text.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == getItemCount() - 1) {
            return 2;
        }
        int i11 = Integer.parseInt(getItem(i10).f12804p);
        if (i11 == 163 || i11 == 162 || i11 == 228) {
            return 10;
        }
        return super.getItemViewType(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
        BaseModeSelectViewHolder baseModeSelectViewHolder = (BaseModeSelectViewHolder) viewHolder;
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 1 || itemViewType == 2) {
            g(getItemViewType(i10), baseModeSelectViewHolder.itemView);
            Log.d("BaseEditCommonModeAdapter", "onBindViewHolder h&f", new Object[0]);
            return;
        }
        baseModeSelectViewHolder.f14399a.setText(getItemText(i10 - 1));
        d item = getItem(i10);
        Log.d("BaseEditCommonModeAdapter", "onBindViewHolder , value : " + item.f12804p + " , ViewType: " + getItemViewType(i10), new Object[0]);
        String str = this.d;
        if (str == null || item.f12804p != str) {
            Log.d("BaseEditCommonModeAdapter", W.h(new StringBuilder("onBindViewHolder , mSelectValue "), item.f12804p, " setVisible"), new Object[0]);
            baseModeSelectViewHolder.itemView.setVisibility(0);
        } else {
            Log.d("BaseEditCommonModeAdapter", W.h(new StringBuilder("onBindViewHolder , mSelectValue "), item.f12804p, " setINVisible"), new Object[0]);
            baseModeSelectViewHolder.itemView.setVisibility(4);
        }
    }
}
