package com.xiaomi.microfilm.vlog.vv;

import A.C0628t2;
import A.X;
import A3.H2;
import android.graphics.Color;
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
import com.android.camera2.compat.theme.custom.cv.EffectItemPaddingCV;
import com.android.camera2.compat.theme.custom.mm.top.N;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import io.reactivex.Completable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import miuix.animation.Folme;

/* JADX INFO: loaded from: classes6.dex */
public class VVGalleryAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f18947a;
    public FragmentVVGallery b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Nf.j f18948c;
    public int d;
    public RequestOptions e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinearLayoutManagerWrapper f18949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EffectItemPaddingCV f18950g;

    public final void e(CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
        VVItem vVItemB = this.f18947a.b(i10);
        ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_image);
        ImageView imageView2 = (ImageView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_play);
        ImageView imageView3 = (ImageView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_indicator);
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_text);
        TextView textView2 = (TextView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_duration);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_state);
        ProgressBar progressBar = (ProgressBar) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_loading);
        textView.setText(vVItemB.f18951a);
        textView.setSelected(true);
        boolean z4 = this.d == i10 && vVItemB.getCurrentState() == 7;
        r5.c.g(imageView, z4);
        if (z4) {
            textView2.setText(String.format(Locale.ENGLISH, "00:%02d", Integer.valueOf(Math.abs((int) Math.floor(vVItemB.f18961n / 1000.0f)))));
            Completable.create(new O.a(textView2)).subscribe();
            Completable.create(new O.a(imageView2)).subscribe();
            Completable.create(new O.a(imageView3)).subscribe();
        } else {
            O.b.e(textView2);
            O.b.e(imageView2);
            O.b.e(imageView3);
        }
        View view = commonRecyclerViewHolder.itemView;
        String str = vVItemB.f18951a;
        long j10 = vVItemB.f18961n;
        if (z4) {
            int iFloor = (int) Math.floor(j10 / 1000.0f);
            StringBuilder sbI = H2.i(str, ", ");
            sbI.append(view.getResources().getQuantityString(R.plurals.eop, iFloor, Integer.valueOf(iFloor)));
            sbI.append(", ");
            sbI.append(view.getContext().getString(R.string.eu1));
            view.setContentDescription(sbI.toString());
            if (C0628t2.f402f.d) {
                view.postDelayed(new N(view, 1), 100L);
            }
        } else {
            view.setContentDescription(str);
        }
        ViewCompat.setTransitionName(imageView, vVItemB.f18951a);
        lottieAnimationView.cancelAnimation();
        Folme.clean(lottieAnimationView);
        int currentState = vVItemB.getCurrentState();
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
        if (vVItemB.isCloudItem()) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAlpha(0.85f);
            lottieAnimationView.setScale(0.34f);
            lottieAnimationView.setAnimation(R.raw.resource_anim_finish_cv);
            lottieAnimationView.setProgress(1.0f);
            lottieAnimationView.playAnimation();
            M.i.b(lottieAnimationView, new o(this, vVItemB));
        }
    }

    public final void f(int i10, boolean z4, View view) {
        p pVar = this.f18947a;
        String str = pVar.b(i10).f18951a;
        if (this.d == i10) {
            if (view != null) {
                this.b.onClick(view);
                if (i10 == 0) {
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_vlog";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.c("value_vv_click_play_template: " + str, "attr_vv_template_name_click");
                    iVar.d();
                    return;
                }
                return;
            }
            return;
        }
        X.k(i10, "onSelected newIndex=", "VVGalleryAdapter");
        int i11 = this.d;
        this.d = i10;
        VVItem vVItemB = pVar.b(i10);
        ((FragmentVVGallery) this.f18948c.f5872a).f18879n = vVItemB;
        FragmentVVGallery.ah(vVItemB);
        if (z4) {
            LinearLayoutManagerWrapper linearLayoutManagerWrapper = this.f18949f;
            if (i10 == linearLayoutManagerWrapper.findFirstVisibleItemPosition() || i10 == linearLayoutManagerWrapper.findFirstCompletelyVisibleItemPosition()) {
                EffectItemPaddingCV effectItemPaddingCV = this.f18950g;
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
        } else {
            notifyDataSetChanged();
        }
        Ib.i iVar2 = new Ib.i();
        iVar2.f3746a = "key_vlog";
        Ib.g gVar2 = new Ib.g();
        gVar2.f3742a = new LinkedHashMap();
        gVar2.b = new LinkedHashMap();
        gVar2.e = new LinkedHashMap();
        iVar2.b = gVar2;
        iVar2.c(str, "attr_vv_template_name_click");
        iVar2.d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        p pVar = this.f18947a;
        if (pVar != null) {
            return pVar.b.size();
        }
        return 0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        int currentState = this.f18947a.b(iIntValue).getCurrentState();
        if (currentState == 0) {
            this.b.onClick(view);
            view = null;
        } else if (currentState != 7) {
            return;
        }
        f(iIntValue, true, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new CommonRecyclerViewHolder(androidx.appcompat.widget.a.d(viewGroup, R.layout.ee9, viewGroup, false));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
        CommonRecyclerViewHolder commonRecyclerViewHolder = (CommonRecyclerViewHolder) viewHolder;
        if (list.isEmpty()) {
            onBindViewHolder(commonRecyclerViewHolder, i10);
        } else if (list.get(0) instanceof Boolean) {
            e(commonRecyclerViewHolder, i10);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
        View viewFindViewById = commonRecyclerViewHolder.itemView.findViewById(R.id.vv_gallery_item_layout);
        viewFindViewById.setTag(Integer.valueOf(i10));
        viewFindViewById.setOnClickListener(this);
        M.i.i(viewFindViewById);
        VVItem vVItemB = this.f18947a.b(i10);
        ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.vv_gallery_item_image);
        boolean zIsCloudItem = vVItemB.isCloudItem();
        RequestOptions requestOptions = this.e;
        if (zIsCloudItem && vVItemB.getCurrentState() != 5 && vVItemB.getCurrentState() != 7) {
            int color = Color.parseColor(vVItemB.f18956i);
            imageView.setImageDrawable(null);
            imageView.setBackgroundColor(color);
            if (!TextUtils.isEmpty(vVItemB.f18957j)) {
                Glide.with(commonRecyclerViewHolder.itemView).load(vVItemB.f18957j).apply((BaseRequestOptions<?>) requestOptions).into(imageView);
            }
        } else {
            imageView.setBackground(null);
            Glide.with(commonRecyclerViewHolder.itemView).load(vVItemB.f18952c).apply((BaseRequestOptions<?>) requestOptions).into(imageView);
        }
        e(commonRecyclerViewHolder, i10);
    }
}
