package com.xiaomi.mimoji.common.widget.autoselectview;

import Xb.I;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes6.dex */
public class AutoSelectHorizontalView extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f19445a;
    public AutoSelectAdapter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f19446c;
    public LinearLayoutManagerWrapper d;
    public int e;

    public class a extends RecyclerView.AdapterDataObserver {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            super.onChanged();
            AutoSelectHorizontalView autoSelectHorizontalView = AutoSelectHorizontalView.this;
            autoSelectHorizontalView.f19445a.notifyDataSetChanged();
            if (autoSelectHorizontalView.b != null) {
                throw null;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i10, int i11) {
            super.onItemRangeChanged(i10, i11);
            AutoSelectHorizontalView.this.f19445a.notifyItemRangeChanged(i10 + 1, i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i10, int i11) {
            AutoSelectHorizontalView.this.f19445a.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i10, int i11) {
            AutoSelectHorizontalView.this.f19445a.notifyDataSetChanged();
        }
    }

    public class b extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f19448a;
        public RecyclerView.Adapter b;

        public class a extends RecyclerView.ViewHolder {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.b.getItemCount() + 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final long getItemId(int i10) {
            if (i10 > 0) {
                RecyclerView.Adapter adapter = this.b;
                if (i10 <= adapter.getItemCount()) {
                    return adapter.getItemId(i10 - 1);
                }
            }
            return -1L;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i10) {
            if (i10 == 0 || i10 == getItemCount() - 1) {
                return -1;
            }
            return this.b.getItemViewType(i10 - 1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
            super.onAttachedToRecyclerView(recyclerView);
            this.b.onAttachedToRecyclerView(recyclerView);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
            if (i10 == 0 || i10 == getItemCount() - 1) {
                return;
            }
            this.b.onBindViewHolder(viewHolder, i10 - 1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
            if (i10 != -1) {
                return this.b.onCreateViewHolder(viewGroup, i10);
            }
            View view = new View(this.f19448a);
            view.setLayoutParams(new RecyclerView.LayoutParams(viewGroup.getMeasuredWidth() / 2, -1));
            return new a(view);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
            super.onDetachedFromRecyclerView(recyclerView);
            this.b.onDetachedFromRecyclerView(recyclerView);
        }
    }

    private int getRealPosition() {
        AutoSelectAdapter autoSelectAdapter = this.b;
        if (autoSelectAdapter == null) {
            return 0;
        }
        autoSelectAdapter.getClass();
        return 0;
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i10, int i11) {
        super.fling(i10, i11);
        AutoSelectAdapter autoSelectAdapter = this.b;
        if (autoSelectAdapter == null || this.f19445a == null) {
            return false;
        }
        autoSelectAdapter.getClass();
        int i12 = (i10 / 1000) * (I.b(getContext()) ? -1 : 1);
        int i13 = i12 >= 0 ? i12 : 0;
        this.b.getClass();
        if (i13 >= 0) {
            this.b.getClass();
        }
        synchronized (this.b) {
        }
        throw null;
    }

    public int getItemWidthMargin() {
        return this.e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AutoSelectAdapter autoSelectAdapter = this.b;
        if (autoSelectAdapter != null) {
            autoSelectAdapter.unregisterAdapterDataObserver(this.f19446c);
            this.b = null;
        }
        b bVar = this.f19445a;
        if (bVar != null) {
            bVar.f19448a = null;
            this.f19445a = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrollStateChanged(int i10) {
        AutoSelectAdapter autoSelectAdapter;
        super.onScrollStateChanged(i10);
        if (i10 != 0 || this.f19445a == null || (autoSelectAdapter = this.b) == null) {
            return;
        }
        autoSelectAdapter.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrolled(int i10, int i11) {
        super.onScrolled(i10, i11);
        this.b.getClass();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (!(adapter instanceof AutoSelectAdapter)) {
            Log.e("AutoSelectHorizontalVie", "mAutoSelectAdapter must extends AutoSelectAdapter<T extends SelectItemBean> ", new Object[0]);
            return;
        }
        this.b = (AutoSelectAdapter) adapter;
        Context context = getContext();
        b bVar = new b();
        bVar.b = adapter;
        bVar.f19448a = context;
        this.f19445a = bVar;
        bVar.setHasStableIds(true);
        a aVar = new a();
        this.f19446c = aVar;
        adapter.registerAdapterDataObserver(aVar);
        this.b.getClass();
        this.e = getResources().getDimensionPixelSize(R.dimen.cfg);
        if (this.d == null) {
            this.d = new LinearLayoutManagerWrapper(getContext(), "autoselect");
        }
        this.d.setOrientation(0);
        super.setLayoutManager(this.d);
        super.setAdapter(this.f19445a);
    }

    public void setInitScroll(boolean z4) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof LinearLayoutManagerWrapper) {
            this.d = (LinearLayoutManagerWrapper) layoutManager;
        } else {
            Log.e("View", "The LayoutManager here must be LinearLayoutManager!", new Object[0]);
        }
    }
}
