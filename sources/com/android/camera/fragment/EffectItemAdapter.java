package com.android.camera.fragment;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class EffectItemAdapter extends RecyclerView.Adapter {

    public static abstract class EffectItemHolder extends RecyclerView.ViewHolder {
    }

    public static class EffectItemPadding extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13297a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f13298c;
        public final int d;

        public EffectItemPadding(Context context, int i10) {
            this.f13298c = false;
            if (context != null) {
                this.f13297a = context.getResources().getDimensionPixelSize(R.dimen.ddi);
                this.f13298c = Xb.I.b(context);
                this.d = context.getResources().getDimensionPixelSize(R.dimen.b_j);
            }
            this.b = i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int itemCount = recyclerView.getAdapter().getItemCount();
            view.getContext();
            int i10 = this.f13297a;
            int i11 = this.b;
            boolean z4 = this.f13298c;
            int i12 = this.d;
            if (z4) {
                rect.set(childAdapterPosition == itemCount + (-1) ? i12 + i10 : i10, 0, childAdapterPosition == 0 ? i11 + i10 : 0, 0);
                return;
            }
            int i13 = childAdapterPosition == 0 ? i11 + i10 : 0;
            if (childAdapterPosition == itemCount - 1) {
                i10 += i12;
            }
            rect.set(i13, 0, i10, 0);
        }
    }

    public class EffectStillItemHolder extends EffectItemHolder {
    }

    public static class PadItemPadding extends RecyclerView.ItemDecoration {
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        @JacocoForceIgnore
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            recyclerView.getChildAdapterPosition(view);
            recyclerView.getAdapter().getItemCount();
            if (C3290b.U()) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(0, 0, 0, 0);
            }
        }
    }

    public interface a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f13299a;
        public final int b;

        public b(boolean z4, int i10) {
            this.f13299a = z4;
            this.b = i10;
        }

        @JacocoForceIgnore
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ItemChangeData{select=");
            sb2.append(this.f13299a);
            sb2.append(", index=");
            return A.N.h(sb2, this.b, '}');
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @JacocoForceIgnore
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
        if (list.isEmpty()) {
            throw null;
        }
        if (viewHolder instanceof EffectItemHolder) {
            EffectItemHolder effectItemHolder = (EffectItemHolder) viewHolder;
            if (list.get(0) instanceof b) {
                effectItemHolder.itemView.setActivated(((b) list.get(0)).f13299a);
            }
        }
    }
}
