package com.android.camera.fragment.softlight;

import A.C0628t2;
import A.C0644w3;
import A3.H2;
import M.i;
import O.b;
import V3.B;
import Y.a;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import c5.C1426a;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.TextureVideoView;
import com.android.camera2.compat.theme.custom.mm.top.T;
import f0.f0;
import hd.C2701c;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.List;
import r5.c;

/* JADX INFO: loaded from: classes2.dex */
public class LightingModeAdapter extends RecyclerView.Adapter<LightingModeHolder> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LayoutInflater f14646a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManagerWrapper f14647c;
    public int d;
    public f0 e;

    public static class LightingModeHolder extends CommonRecyclerViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImageView f14648a;
        public final TextureVideoView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f14649c;
        public final TextView d;

        public LightingModeHolder(@NonNull View view) {
            super(view);
            this.f14648a = (ImageView) view.findViewById(R.id.mode_item_image);
            this.f14649c = (ImageView) view.findViewById(R.id.mode_item_selected_indicator);
            this.b = (TextureVideoView) view.findViewById(R.id.mode_item_video);
            i.i(view);
            this.d = (TextView) view.findViewById(R.id.light_mode_item_text);
        }

        public final void c(int i10) {
            int i11 = a.f10219f.b ? R.drawable.effect_filter_item_selector_square_cv : R.drawable.effect_filter_item_selector_cv;
            ImageView imageView = this.f14649c;
            imageView.setImageResource(i11);
            imageView.setVisibility(i10);
            TextureVideoView textureVideoView = this.b;
            if (i10 != 0) {
                textureVideoView.j();
                b.d(textureVideoView);
            } else {
                Completable.create(new O.a(textureVideoView)).subscribe();
                textureVideoView.setLoop(true);
                textureVideoView.i();
            }
        }
    }

    public static class LightingModeItemPadding extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14650a;
        public boolean b;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            boolean z4 = this.b;
            int i10 = this.f14650a;
            if (z4) {
                rect.set(i10, 0, childAdapterPosition == 0 ? i10 : 0, 0);
            } else {
                rect.set(childAdapterPosition == 0 ? i10 : 0, 0, i10, 0);
            }
        }
    }

    public LightingModeAdapter() {
        throw null;
    }

    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(@NonNull LightingModeHolder lightingModeHolder, int i10) {
        d dVar = (d) this.b.get(i10);
        lightingModeHolder.getClass();
        lightingModeHolder.f14648a.setImageResource(dVar.f12793c);
        StringBuilder sb2 = new StringBuilder("android.resource://");
        TextureVideoView textureVideoView = lightingModeHolder.b;
        sb2.append(textureVideoView.getContext().getPackageName());
        sb2.append("/");
        sb2.append(dVar.d);
        textureVideoView.setVideoURI(Uri.parse(sb2.toString()));
        textureVideoView.setSoundMute(true);
        lightingModeHolder.d.setText(dVar.f12799k);
        lightingModeHolder.itemView.setTag(Integer.valueOf(i10));
        lightingModeHolder.itemView.setOnClickListener(this);
        int i11 = i10 == this.e.f21837f ? 0 : 8;
        lightingModeHolder.c(i11);
        g(i10, i11 == 0, lightingModeHolder.itemView);
        lightingModeHolder.itemView.setRotation(0);
    }

    public final void f(int i10, boolean z4) {
        int i11 = this.d;
        if (i11 != i10) {
            this.d = i10;
            if (!z4) {
                notifyDataSetChanged();
                return;
            }
            LinearLayoutManagerWrapper linearLayoutManagerWrapper = this.f14647c;
            if (i10 == linearLayoutManagerWrapper.findFirstVisibleItemPosition() || i10 == linearLayoutManagerWrapper.findFirstCompletelyVisibleItemPosition()) {
                linearLayoutManagerWrapper.scrollToPosition(Math.max(0, i10 - 1));
            } else if (i10 == linearLayoutManagerWrapper.findLastVisibleItemPosition() || i10 == linearLayoutManagerWrapper.findLastCompletelyVisibleItemPosition()) {
                linearLayoutManagerWrapper.scrollToPosition(Math.min(i10 + 1, getItemCount() - 1));
            }
            int i12 = this.d;
            if (i11 > -1) {
                notifyItemChanged(i11, Boolean.FALSE);
            }
            if (i12 > -1) {
                notifyItemChanged(i12, Boolean.TRUE);
            }
        }
    }

    public final void g(int i10, boolean z4, View view) {
        ArrayList arrayList;
        if (view == null || (arrayList = this.b) == null || arrayList.get(i10) == null) {
            return;
        }
        int i11 = ((d) arrayList.get(i10)).f12800l;
        Context context = view.getContext();
        if (i11 <= 0) {
            i11 = R.string.fow;
        }
        String string = context.getString(i11);
        if (!z4) {
            view.setContentDescription(string);
            return;
        }
        StringBuilder sbI = H2.i(string, ", ");
        sbI.append(view.getContext().getString(R.string.eu1));
        view.setContentDescription(sbI.toString());
        if (C0628t2.f402f.d) {
            view.postDelayed(new T(view, 1), 100L);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10;
        try {
            i10 = Integer.parseInt(view.getTag().toString());
        } catch (NumberFormatException unused) {
            Log.e("LightingModeAdapter", "Object can not cast to Integer", new Object[0]);
            i10 = 0;
        }
        String str = ((d) this.b.get(i10)).f12804p;
        f0 f0Var = this.e;
        if (i10 == f0Var.f21837f) {
            Log.d("LightingModeAdapter", "user touch the same item. do nothing.", new Object[0]);
            return;
        }
        f0Var.f21837f = i10;
        f(i10, true);
        LogU.i("LightingModeAdapter", "onClick: index=" + i10 + " key=" + str);
        String str2 = C1426a.f11683a;
        double dMax = (double) ((int) Math.max(0.0d, (double) i10));
        String[] strArr = C1426a.e;
        G4.a.f("click_loop", strArr[(int) Math.min(dMax, (double) (strArr.length - 1))], null, "none");
        B.impl().ifPresent(new C2701c(12));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        Log.d("LightingModeAdapter", C0644w3.i("onCreateViewHolder i = ", i10), new Object[0]);
        View viewInflate = this.f14646a.inflate(R.layout.eb5, viewGroup, false);
        LightingModeHolder lightingModeHolder = new LightingModeHolder(viewInflate);
        i.j(0.98f, viewInflate);
        return lightingModeHolder;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
        LightingModeHolder lightingModeHolder = (LightingModeHolder) viewHolder;
        if (list.isEmpty()) {
            onBindViewHolder(lightingModeHolder, i10);
            return;
        }
        if (list.get(0) instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) H2.g(1, list)).booleanValue();
            lightingModeHolder.itemView.setActivated(zBooleanValue);
            ImageView imageView = lightingModeHolder.f14649c;
            if (imageView != null) {
                c.o(imageView, zBooleanValue);
                c.g(lightingModeHolder.f14648a, zBooleanValue);
                lightingModeHolder.c(zBooleanValue ? 0 : 8);
            }
            g(i10, zBooleanValue, lightingModeHolder.itemView);
        }
    }
}
