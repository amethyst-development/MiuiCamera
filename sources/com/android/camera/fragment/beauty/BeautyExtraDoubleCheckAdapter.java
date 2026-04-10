package com.android.camera.fragment.beauty;

import A.C0628t2;
import A.E2;
import A3.H2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.CircleImageView;
import com.android.camera.ui.ColorImageView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BeautyExtraDoubleCheckAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13589a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<com.android.camera.data.data.w> f13590c;
    public FragmentActivity d;
    public C1485d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RecyclerView f13591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13592g;

    public class a extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BeautyExtraDoubleCheckAdapter f13593a;
        public final View b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ColorImageView f13594c;
        public final TextView d;

        public a(View view, BeautyExtraDoubleCheckAdapter beautyExtraDoubleCheckAdapter) {
            super(view);
            this.f13593a = beautyExtraDoubleCheckAdapter;
            this.b = view;
            this.d = (TextView) view.findViewById(R.id.makeup_item_name);
            this.f13594c = (ColorImageView) view.findViewById(R.id.makeup_item_icon);
            view.setOnClickListener(this);
            M.i.e(view);
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f13593a.e(this);
        }

        public final void setDataToView(com.android.camera.data.data.w wVar, int i10) {
            this.b.setTag(wVar);
            if (com.android.camera.data.data.j.T()) {
                Y.d.f10231c.c(this.b, R.drawable.makeup_item_bg_square, R.color.beauty_panel_bg_square, true);
            } else {
                this.b.setBackgroundResource(R.drawable.makeup_item_bg);
            }
            this.d.setText(wVar.b);
            this.d.setTextColor(BeautyExtraDoubleCheckAdapter.this.d.getColor(R.color.beautycamera_beauty_advanced_item_text_normal));
            BeautyExtraDoubleCheckAdapter beautyExtraDoubleCheckAdapter = BeautyExtraDoubleCheckAdapter.this;
            beautyExtraDoubleCheckAdapter.setAccessible(this.b, wVar.b, i10 == beautyExtraDoubleCheckAdapter.f13589a);
            this.f13594c.setImageResource(wVar.f12824a);
            this.f13594c.setColor(-1);
        }
    }

    public class b extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BeautyExtraDoubleCheckAdapter f13595a;
        public final View b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CircleImageView f13596c;
        public final TextView d;
        public final ImageView e;

        public b(View view, BeautyExtraDoubleCheckAdapter beautyExtraDoubleCheckAdapter) {
            super(view);
            this.f13595a = beautyExtraDoubleCheckAdapter;
            this.b = view;
            this.d = (TextView) view.findViewById(R.id.skincolor_item_name);
            this.f13596c = (CircleImageView) view.findViewById(R.id.skincolor_item_icon);
            this.e = (ImageView) view.findViewById(R.id.skincolor_item_selected_indicator);
            view.setOnClickListener(this);
            M.i.e(view);
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int adapterPosition = getAdapterPosition();
            BeautyExtraDoubleCheckAdapter beautyExtraDoubleCheckAdapter = BeautyExtraDoubleCheckAdapter.this;
            int i10 = beautyExtraDoubleCheckAdapter.f13589a;
            BeautyExtraDoubleCheckAdapter beautyExtraDoubleCheckAdapter2 = this.f13595a;
            if (adapterPosition == i10) {
                beautyExtraDoubleCheckAdapter2.e(this);
                return;
            }
            beautyExtraDoubleCheckAdapter.b = i10;
            beautyExtraDoubleCheckAdapter.f13589a = adapterPosition;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = beautyExtraDoubleCheckAdapter.f13591f.findViewHolderForAdapterPosition(i10);
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = beautyExtraDoubleCheckAdapter.f13591f.findViewHolderForAdapterPosition(beautyExtraDoubleCheckAdapter.f13589a);
            if (viewHolderFindViewHolderForAdapterPosition != null && beautyExtraDoubleCheckAdapter.b != 0 && beautyExtraDoubleCheckAdapter.f13589a != 0) {
                b bVar = (b) viewHolderFindViewHolderForAdapterPosition;
                bVar.e.setVisibility(8);
                bVar.d.setContentDescription(beautyExtraDoubleCheckAdapter.d.getString(beautyExtraDoubleCheckAdapter.f13590c.get(beautyExtraDoubleCheckAdapter.b).b));
            }
            if (viewHolderFindViewHolderForAdapterPosition2 != null && beautyExtraDoubleCheckAdapter.b != 0 && beautyExtraDoubleCheckAdapter.f13589a != 0) {
                b bVar2 = (b) viewHolderFindViewHolderForAdapterPosition2;
                bVar2.e.setVisibility(0);
                String string = beautyExtraDoubleCheckAdapter.d.getString(beautyExtraDoubleCheckAdapter.f13590c.get(beautyExtraDoubleCheckAdapter.f13589a).b);
                StringBuilder sbI = H2.i(string, ", ");
                sbI.append(beautyExtraDoubleCheckAdapter.d.getString(R.string.eu1));
                bVar2.d.setContentDescription(sbI.toString());
                LogU.i("SkinColorSingleCheckAdapter", "onClick position=" + beautyExtraDoubleCheckAdapter.f13589a + ", name=" + string);
            }
            if (viewHolderFindViewHolderForAdapterPosition == null) {
                beautyExtraDoubleCheckAdapter2.notifyItemChanged(beautyExtraDoubleCheckAdapter.b);
            }
            beautyExtraDoubleCheckAdapter2.e(this);
        }

        public final void setDataToView(com.android.camera.data.data.w wVar, int i10) {
            this.b.setTag(wVar);
            if (com.android.camera.data.data.j.T()) {
                Y.d.f10231c.c(this.b, R.drawable.makeup_item_bg_square, R.color.beauty_panel_bg_square, true);
            } else {
                this.b.setBackgroundResource(R.drawable.makeup_item_bg);
            }
            BeautyExtraDoubleCheckAdapter beautyExtraDoubleCheckAdapter = BeautyExtraDoubleCheckAdapter.this;
            beautyExtraDoubleCheckAdapter.setAccessible(this.b, wVar.b, i10 == beautyExtraDoubleCheckAdapter.f13589a);
            this.d.setText(wVar.b);
            this.d.setTextSize(0, this.b.getResources().getDimension(R.dimen.bv4));
            CircleImageView circleImageView = this.f13596c;
            int color = this.b.getResources().getColor(wVar.e, this.b.getContext().getTheme());
            circleImageView.getClass();
            circleImageView.f16015a.setColor(color);
            circleImageView.b.setColor(color);
            circleImageView.invalidate();
            this.e.setImageResource(R.drawable.effect_filter_item_selector);
            this.e.setVisibility(i10 != BeautyExtraDoubleCheckAdapter.this.f13589a ? 8 : 0);
        }
    }

    public BeautyExtraDoubleCheckAdapter() {
        throw null;
    }

    public final void e(RecyclerView.ViewHolder viewHolder) {
        C1485d c1485d = this.e;
        if (c1485d != null) {
            c1485d.onItemClick(null, viewHolder.itemView, viewHolder.getAdapterPosition(), viewHolder.getItemId());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f13590c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        return i10 == 0 ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f13591f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        com.android.camera.data.data.w wVar = this.f13590c.get(i10);
        try {
            if (viewHolder instanceof b) {
                ((b) viewHolder).setDataToView(wVar, i10);
            } else {
                M.i.m(viewHolder.itemView);
                ((a) viewHolder).setDataToView(wVar, i10);
            }
        } catch (Exception e) {
            Log.w("SkinColorSingleCheckAdapter", e);
        }
        viewHolder.itemView.findViewById(R.id.container_wrapper).setRotation(this.f13592g);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.d);
        return i10 == 0 ? new b(layoutInflaterFrom.inflate(R.layout.emc, viewGroup, false), this) : new a(layoutInflaterFrom.inflate(R.layout.ege, viewGroup, false), this);
    }

    public final void setAccessible(View view, int i10, boolean z4) {
        if (view == null) {
            return;
        }
        if (!z4) {
            view.setContentDescription(view.getContext().getString(i10));
            return;
        }
        view.setContentDescription(view.getContext().getString(i10) + ", " + view.getContext().getString(R.string.eu1));
        if (C0628t2.f402f.d) {
            view.postDelayed(new E2(view, 13), 100L);
        }
    }
}
