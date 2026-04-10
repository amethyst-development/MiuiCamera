package com.xiaomi.microfilm.ui;

import A.C0628t2;
import A.H1;
import A.X;
import A3.H2;
import Fc.b;
import M.i;
import Y.a;
import Y.d;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.module.LongExposureModule;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.xiaomi.microfilm.vlogpro.vp.VPItem;
import com.xiaomi.microfilm.vlogpro.vp.VlogProGalleryItemPadding;
import g6.C2634a;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.List;
import miuix.animation.Folme;
import r5.c;

/* JADX INFO: loaded from: classes6.dex */
public class MicroFilmGalleryAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f18848a;
    public FragmentMicroFilm b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f18849c;
    public int d;
    public RequestOptions e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinearLayoutManagerWrapper f18850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public VlogProGalleryItemPadding f18851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f18852h;

    public MicroFilmGalleryAdapter() {
        throw null;
    }

    public final void configItemState(CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
        VPItem vPItem = (VPItem) this.f18848a.get(i10);
        ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.vlog_pro_gallery_item_image);
        ImageView imageView2 = (ImageView) commonRecyclerViewHolder.getView(R.id.vlog_pro_gallery_item_indicator);
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.vlog_pro_gallery_item_text);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) commonRecyclerViewHolder.getView(R.id.vlog_pro_gallery_item_state);
        ProgressBar progressBar = (ProgressBar) commonRecyclerViewHolder.getView(R.id.vlog_pro_gallery_item_loading);
        d.e(textView, a.f10219f.b ? R.style.h_z : R.style.h_w);
        C2634a.i(textView, Typeface.create("sans-serif-medium", 0), LongExposureModule.NEXT_UPDATE_DELAY);
        textView.setText(vPItem.f19133a);
        textView.setSelected(true);
        boolean z4 = this.d == i10 && vPItem.getCurrentState() == 7;
        c.g(imageView, z4);
        if (z4) {
            Completable.create(new O.a(imageView2)).subscribe();
        } else {
            O.b.e(imageView2);
        }
        View view = commonRecyclerViewHolder.itemView;
        String str = vPItem.f19133a;
        long j10 = vPItem.f19142m;
        if (z4) {
            int iFloor = (int) Math.floor(j10 / 1000.0f);
            StringBuilder sbI = H2.i(str, ", ");
            sbI.append(view.getResources().getQuantityString(R.plurals.eop, iFloor, Integer.valueOf(iFloor)));
            sbI.append(", ");
            sbI.append(view.getContext().getString(R.string.eu1));
            view.setContentDescription(sbI.toString());
            if (C0628t2.f402f.d) {
                view.postDelayed(new H1(view, 7), 100L);
            }
        } else {
            view.setContentDescription(str);
        }
        ViewCompat.setTransitionName(imageView, vPItem.f19133a);
        lottieAnimationView.cancelAnimation();
        Folme.clean(lottieAnimationView);
        int currentState = vPItem.getCurrentState();
        if (currentState == 0) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAlpha(1.0f);
            lottieAnimationView.setImageResource(R.drawable.ic_vector_download_cv);
            progressBar.setVisibility(8);
            return;
        }
        if (currentState == 2) {
            lottieAnimationView.setVisibility(8);
            progressBar.setVisibility(0);
            return;
        }
        if (currentState == 7) {
            progressBar.setVisibility(8);
            lottieAnimationView.setVisibility(8);
            return;
        }
        if (currentState == 4) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAlpha(1.0f);
            lottieAnimationView.setImageResource(R.drawable.ic_vector_download_cv);
            progressBar.setVisibility(8);
            return;
        }
        if (currentState != 5) {
            throw new RuntimeException("unknown state");
        }
        progressBar.setVisibility(8);
        if (vPItem.isCloudItem()) {
            lottieAnimationView.setVisibility(8);
            vPItem.setState(7);
            lottieAnimationView.post(new Lc.d(this, i10));
        }
    }

    public final void e(int i10, boolean z4, View view) {
        if (this.d != i10) {
            X.k(i10, "onSelected newIndex=", "VlogProGalleryAdapter");
            int i11 = this.d;
            this.d = i10;
            VPItem vPItem = (VPItem) this.f18848a.get(i10);
            ((FragmentMicroFilm) this.f18849c.b).f18842o = vPItem;
            FragmentMicroFilm.ah(vPItem);
            if (z4) {
                LinearLayoutManagerWrapper linearLayoutManagerWrapper = this.f18850f;
                if (i10 == linearLayoutManagerWrapper.findFirstVisibleItemPosition() || i10 == linearLayoutManagerWrapper.findFirstCompletelyVisibleItemPosition()) {
                    VlogProGalleryItemPadding vlogProGalleryItemPadding = this.f18851g;
                    int width = vlogProGalleryItemPadding.f19162a;
                    View viewFindViewByPosition = linearLayoutManagerWrapper.findViewByPosition(i10);
                    if (i10 > 0 && viewFindViewByPosition != null) {
                        width = viewFindViewByPosition.getWidth() + (vlogProGalleryItemPadding.f19162a * 2);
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
            } else {
                notifyDataSetChanged();
            }
            if (view != null) {
                this.b.onClick(view);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f18848a;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        return i10 < this.f18852h ? 1 : 0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        int itemViewType = getItemViewType(iIntValue);
        VPItem vPItem = (VPItem) this.f18848a.get(iIntValue);
        FragmentMicroFilm fragmentMicroFilm = this.b;
        if (itemViewType == 1) {
            fragmentMicroFilm.onClick(view);
            return;
        }
        int currentState = vPItem.getCurrentState();
        if (currentState == 0) {
            fragmentMicroFilm.onClick(view);
            view = null;
        } else if (currentState != 7) {
            return;
        }
        e(iIntValue, true, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new CommonRecyclerViewHolder(i10 == 1 ? androidx.appcompat.widget.a.d(viewGroup, R.layout.ec6, viewGroup, false) : androidx.appcompat.widget.a.d(viewGroup, R.layout.edy, viewGroup, false));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
        CommonRecyclerViewHolder commonRecyclerViewHolder = (CommonRecyclerViewHolder) viewHolder;
        if (list.isEmpty()) {
            onBindViewHolder(commonRecyclerViewHolder, i10);
        } else if (list.get(0) instanceof Boolean) {
            configItemState(commonRecyclerViewHolder, i10);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
        View viewFindViewById = commonRecyclerViewHolder.itemView.findViewById(R.id.vlog_pro_gallery_item_root);
        viewFindViewById.setTag(Integer.valueOf(i10));
        viewFindViewById.setOnClickListener(this);
        i.i(viewFindViewById);
        VPItem vPItem = (VPItem) this.f18848a.get(i10);
        ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.vlog_pro_gallery_item_image);
        int itemViewType = getItemViewType(i10);
        RequestOptions requestOptions = this.e;
        if (itemViewType == 1) {
            imageView.setBackground(null);
            vPItem.setState(7);
            Glide.with(commonRecyclerViewHolder.itemView).load(vPItem.f19144o).apply((BaseRequestOptions<?>) requestOptions).into(imageView);
        } else if (vPItem.isCloudItem() && vPItem.getCurrentState() != 5 && vPItem.getCurrentState() != 7) {
            int color = Color.parseColor(vPItem.f19137h);
            imageView.setImageDrawable(null);
            imageView.setBackgroundColor(color);
            if (!TextUtils.isEmpty(vPItem.f19138i)) {
                Glide.with(commonRecyclerViewHolder.itemView).load(vPItem.f19138i).apply((BaseRequestOptions<?>) requestOptions).into(imageView);
            }
        } else {
            imageView.setBackground(null);
            Glide.with(commonRecyclerViewHolder.itemView).load(vPItem.f19134c).apply((BaseRequestOptions<?>) requestOptions).into(imageView);
        }
        configItemState(commonRecyclerViewHolder, i10);
    }
}
