package com.android.camera.fragment.film;

import M.i;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.a;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import c2.C1416a;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera2.compat.theme.custom.cv.EffectItemPaddingCV;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import java.util.List;
import o5.C3085a;
import r5.c;

/* JADX INFO: loaded from: classes2.dex */
public class FilmGalleryAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1416a f14169a;
    public FragmentFilmGallery b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C3085a f14170c;
    public int d;
    public RequestOptions e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinearLayoutManagerWrapper f14171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EffectItemPaddingCV f14172g;

    public final void e(int i10, boolean z4, View view) {
        int i11 = this.d;
        if (i11 == i10) {
            if (view != null) {
                this.b.onClick(view);
                return;
            }
            return;
        }
        this.d = i10;
        ((FragmentFilmGallery) this.f14170c.f27113a).f14223m = this.f14169a.b(i10);
        if (!z4) {
            notifyDataSetChanged();
            return;
        }
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = this.f14171f;
        if (i10 == linearLayoutManagerWrapper.findFirstVisibleItemPosition() || i10 == linearLayoutManagerWrapper.findFirstCompletelyVisibleItemPosition()) {
            EffectItemPaddingCV effectItemPaddingCV = this.f14172g;
            int width = effectItemPaddingCV.mHorizontalPadding;
            View viewFindViewByPosition = linearLayoutManagerWrapper.findViewByPosition(i10);
            if (i10 > 0 && viewFindViewByPosition != null) {
                width = viewFindViewByPosition.getWidth() + (effectItemPaddingCV.mHorizontalPadding * 2);
            }
            linearLayoutManagerWrapper.scrollToPositionWithOffset(Math.max(0, i10), width);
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

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        C1416a c1416a = this.f14169a;
        if (c1416a != null) {
            return c1416a.b.size();
        }
        return 0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e(((Integer) view.getTag()).intValue(), true, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new CommonRecyclerViewHolder(a.d(viewGroup, R.layout.ee9, viewGroup, false));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
        CommonRecyclerViewHolder commonRecyclerViewHolder = (CommonRecyclerViewHolder) viewHolder;
        if (list.isEmpty()) {
            onBindViewHolder(commonRecyclerViewHolder, i10);
            return;
        }
        if (list.get(0) instanceof Boolean) {
            ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_image);
            ImageView imageView2 = (ImageView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_play);
            ImageView imageView3 = (ImageView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_indicator);
            TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_duration);
            ((TextView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_text)).setSelected(true);
            textView.setVisibility(8);
            this.f14169a.b(i10);
            boolean zBooleanValue = ((Boolean) list.get(0)).booleanValue();
            commonRecyclerViewHolder.itemView.setActivated(zBooleanValue);
            c.o(imageView3, zBooleanValue);
            c.g(imageView, zBooleanValue);
            if (zBooleanValue) {
                imageView2.setVisibility(0);
            } else {
                imageView2.setVisibility(8);
            }
        }
    }

    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
        FilmItem filmItemB = this.f14169a.b(i10);
        View viewFindViewById = commonRecyclerViewHolder.itemView.findViewById(R.id.vv_gallery_item_layout);
        viewFindViewById.setTag(Integer.valueOf(i10));
        viewFindViewById.setOnClickListener(this);
        i.i(viewFindViewById);
        ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_image);
        ImageView imageView2 = (ImageView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_play);
        ImageView imageView3 = (ImageView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_indicator);
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_text);
        ((TextView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_duration)).setVisibility(8);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        marginLayoutParams.rightMargin = marginLayoutParams.leftMargin;
        textView.setMaxWidth(Integer.MAX_VALUE);
        textView.setText(filmItemB.getName());
        textView.setSelected(true);
        boolean z4 = this.d == i10;
        c.g(imageView, z4);
        if (z4) {
            imageView2.setVisibility(0);
            imageView3.setVisibility(0);
            imageView3.setAlpha(1.0f);
        } else {
            imageView2.setVisibility(8);
            imageView3.setVisibility(8);
        }
        ViewCompat.setTransitionName(imageView, filmItemB.f15870id);
        Glide.with(commonRecyclerViewHolder.itemView).load(filmItemB.f14175c).apply((BaseRequestOptions<?>) this.e).into(imageView);
    }
}
