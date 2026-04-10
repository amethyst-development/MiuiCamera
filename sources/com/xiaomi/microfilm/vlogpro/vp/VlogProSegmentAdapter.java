package com.xiaomi.microfilm.vlogpro.vp;

import A.C0644w3;
import A3.V;
import M.i;
import Mf.f;
import V3.R0;
import Y.d;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.log.Log;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.xiaomi.microfilm.vlogpro.vp.a;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public class VlogProSegmentAdapter extends RecyclerView.Adapter<DurationSegmentItemHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FragmentActivity f19164a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19165c;
    public FragmentVlogProProcess d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f19166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RequestOptions f19167g;

    public class DurationSegmentItemHolder extends CommonRecyclerViewHolder implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final FrameLayout f19168a;
        public final ImageView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f19169c;
        public final ImageView d;
        public final ImageView e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final TextView f19170f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final TextView f19171g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final FrameLayout f19172h;

        public DurationSegmentItemHolder(View view) {
            super(view);
            this.f19168a = (FrameLayout) view.findViewById(R.id.vp_segment_item_root);
            view.setOnClickListener(this);
            i.e(view);
            this.d = (ImageView) view.findViewById(R.id.vp_long_item_selected_bg);
            this.e = (ImageView) view.findViewById(R.id.vp_long_item_selected_more);
            this.f19169c = (ImageView) view.findViewById(R.id.vp_item_selected_indicator);
            this.b = (ImageView) view.findViewById(R.id.dv_segment_cover);
            this.f19170f = (TextView) view.findViewById(R.id.vp_segment_duration);
            this.f19171g = (TextView) view.findViewById(R.id.vp_segment_index);
            this.f19172h = (FrameLayout) view.findViewById(R.id.vp_segment_item_content);
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int i10;
            if (((Boolean) R0.impl().map(new V(20)).orElse(Boolean.FALSE)).booleanValue()) {
                Log.d("VlogProSegmentAdapter", "onSelectedItem ignore is recording: ", new Object[0]);
                return;
            }
            try {
                i10 = Integer.parseInt(view.getTag().toString());
            } catch (NumberFormatException unused) {
                Log.e("VlogProSegmentAdapter", "Object can not cast to Integer", new Object[0]);
                i10 = 0;
            }
            VlogProSegmentAdapter vlogProSegmentAdapter = VlogProSegmentAdapter.this;
            int i11 = vlogProSegmentAdapter.f19165c;
            if (i10 != i11) {
                vlogProSegmentAdapter.f19165c = i10;
                Log.d("VlogProSegmentAdapter", "onClick: mSelectIndex : " + vlogProSegmentAdapter.f19165c, new Object[0]);
                vlogProSegmentAdapter.d.ri(i10, true);
                Boolean bool = Boolean.TRUE;
                vlogProSegmentAdapter.notifyItemChanged(i11, bool);
                vlogProSegmentAdapter.notifyItemChanged(i10, bool);
                return;
            }
            if (!this.e.isShown()) {
                vlogProSegmentAdapter.notifyItemChanged(i10, Boolean.TRUE);
                vlogProSegmentAdapter.d.ri(i10, true);
            } else if (vlogProSegmentAdapter.f19166f.c(i10) != null) {
                int[] iArr = new int[2];
                FrameLayout frameLayout = this.f19168a;
                frameLayout.getLocationInWindow(iArr);
                vlogProSegmentAdapter.d.si(frameLayout.getWidth(), frameLayout.getHeight(), iArr);
            }
        }
    }

    public VlogProSegmentAdapter() {
        throw null;
    }

    public final void e(int i10) {
        Log.d("VlogProSegmentAdapter", C0644w3.i("moveNextSegmentItem next: ", i10), new Object[0]);
        int i11 = this.f19165c;
        this.f19165c = i10;
        Boolean bool = Boolean.FALSE;
        notifyItemChanged(i11, bool);
        notifyItemChanged(this.f19165c, bool);
    }

    public final int f() {
        int size = this.b.size();
        StringBuilder sbG = f.g(size, "moveNextUnRecordSegmentItem: segmentSize: ", " mSelectIndex: ");
        sbG.append(this.f19165c);
        Log.d("VlogProSegmentAdapter", sbG.toString(), new Object[0]);
        if (this.f19166f.e() != size) {
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                }
                int i11 = this.f19165c + i10;
                if (i11 >= size) {
                    i11 -= size;
                }
                if (this.f19166f.c(i11) == null) {
                    this.f19165c = i11;
                    break;
                }
                i10++;
            }
            notifyItemChanged(this.f19165c);
            this.d.ri(this.f19165c, false);
        }
        return this.f19165c;
    }

    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(@NonNull DurationSegmentItemHolder durationSegmentItemHolder, int i10) {
        a.b bVarC = this.f19166f.c(i10);
        float f10 = this.e;
        durationSegmentItemHolder.f19170f.setRotation(f10);
        durationSegmentItemHolder.f19171g.setRotation(f10);
        durationSegmentItemHolder.e.setRotation(f10);
        durationSegmentItemHolder.f19171g.setText(String.valueOf(i10 + 1));
        durationSegmentItemHolder.f19171g.setVisibility(0);
        durationSegmentItemHolder.f19170f.setText(String.format(Locale.ENGLISH, "%.1f%s", Double.valueOf(((Long) this.b.get(i10)).longValue() / 1000.0d), "s"));
        durationSegmentItemHolder.f19170f.setSelected(true);
        TextView textView = durationSegmentItemHolder.f19170f;
        boolean z4 = bVarC != null;
        if (z4) {
            String str = bVarC.b;
            ImageView imageView = durationSegmentItemHolder.b;
            if (!TextUtils.isEmpty(str)) {
                File file = new File(str);
                if (file.exists() && file.length() >= 50) {
                    Object tag = imageView.getTag();
                    if (tag != null && (tag instanceof Disposable)) {
                        ((Disposable) tag).dispose();
                        imageView.setTag(null);
                    }
                    Glide.with((Context) this.f19164a).load(str).apply((BaseRequestOptions<?>) this.f19167g).into(imageView);
                }
            }
            durationSegmentItemHolder.b.setVisibility(0);
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            durationSegmentItemHolder.b.setVisibility(8);
        }
        int i11 = this.f19165c;
        int i12 = R.color.vp_segment_item_index_color;
        if (i10 == i11) {
            durationSegmentItemHolder.f19169c.setVisibility(0);
            durationSegmentItemHolder.f19169c.setImageResource(R.drawable.vp_segment_item_selector);
            durationSegmentItemHolder.f19171g.setTextColor(d.f10231c.a(R.color.vp_segment_item_index_color, true));
        } else {
            durationSegmentItemHolder.f19169c.setVisibility(8);
            TextView textView2 = durationSegmentItemHolder.f19171g;
            d dVar = d.f10231c;
            if (z4) {
                i12 = R.color.vp_segment_item_record_index_color;
            }
            textView2.setTextColor(dVar.a(i12, true));
        }
        durationSegmentItemHolder.d.setVisibility(4);
        durationSegmentItemHolder.e.setVisibility(4);
        d.e(durationSegmentItemHolder.f19171g, R.style.hh_);
        if (C3290b.b()) {
            if (C3294f.f28108n) {
                durationSegmentItemHolder.f19172h.setBackgroundColor(z4 ? 0 : this.f19164a.getResources().getColor(R.color.vp_segment_item_bg, null));
            } else {
                durationSegmentItemHolder.f19172h.setBackgroundColor(z4 ? 0 : this.f19164a.getResources().getColor(R.color.mode_icon_bg, null));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new DurationSegmentItemHolder(androidx.appcompat.widget.a.d(viewGroup, R.layout.eno, viewGroup, false));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
        DurationSegmentItemHolder durationSegmentItemHolder = (DurationSegmentItemHolder) viewHolder;
        durationSegmentItemHolder.itemView.setTag(Integer.valueOf(i10));
        if (list.isEmpty()) {
            onBindViewHolder(durationSegmentItemHolder, i10);
            return;
        }
        if (list.get(0) instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) list.get(0)).booleanValue();
            float f10 = this.e;
            durationSegmentItemHolder.f19170f.setRotation(f10);
            durationSegmentItemHolder.f19171g.setRotation(f10);
            durationSegmentItemHolder.e.setRotation(f10);
            boolean z4 = this.f19166f.c(i10) != null;
            int i11 = this.f19165c;
            int i12 = R.color.vp_segment_item_index_color;
            if (i10 == i11) {
                durationSegmentItemHolder.d.setVisibility(z4 ? 0 : 4);
                durationSegmentItemHolder.e.setVisibility(z4 ? 0 : 4);
                durationSegmentItemHolder.f19169c.setVisibility(0);
                durationSegmentItemHolder.f19169c.setImageResource(R.drawable.vp_segment_item_selector);
                durationSegmentItemHolder.f19171g.setTextColor(d.f10231c.a(R.color.vp_segment_item_index_color, true));
            } else {
                durationSegmentItemHolder.d.setVisibility(4);
                durationSegmentItemHolder.e.setVisibility(4);
                durationSegmentItemHolder.f19169c.setVisibility(8);
                TextView textView = durationSegmentItemHolder.f19171g;
                d dVar = d.f10231c;
                if (z4) {
                    i12 = R.color.vp_segment_item_record_index_color;
                }
                textView.setTextColor(dVar.a(i12, true));
            }
            if (zBooleanValue) {
                return;
            }
            durationSegmentItemHolder.d.setVisibility(4);
            durationSegmentItemHolder.e.setVisibility(4);
        }
    }
}
