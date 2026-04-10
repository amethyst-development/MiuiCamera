package com.xiaomi.milive.ui;

import A.b4;
import Sc.h;
import Y.d;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.log.Log;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xiaomi.milive.data.EffectItem;
import miuix.animation.Folme;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public class LiveEffectAdapter extends BaseImageTextAdapter<EffectItem> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FragmentLiveTemplate f19333a;

    public class EffectItemHolder extends BaseImageTextAdapter<EffectItem>.BaseImageTextViewHolder implements View.OnClickListener {
        public EffectItemHolder(View view) {
            super(view);
        }

        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder, android.view.View.OnClickListener
        public final void onClick(View view) {
            if (getItemViewType() == 0) {
                Log.d("LiveEffectAdapter", "line item click", new Object[0]);
            } else {
                super.onClick(view);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int] */
        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
        public final void setData(EffectItem effectItem, int i10) {
            EffectItem effectItem2 = effectItem;
            if (getItemViewType() == 0) {
                return;
            }
            Integer num = Oc.a.f6193n.get(effectItem2.f15870id);
            int iIntValue = num != null ? num.intValue() : 0;
            this.mNameTextView.setText(iIntValue);
            if (getItemViewType() == 3) {
                if ((!C3290b.U() || C3294f.f28108n) && !C3290b.Q()) {
                    this.mItemImageView.setBackgroundResource(R.drawable.makeup_item_bg_mm);
                } else {
                    this.mItemImageView.setBackgroundResource(R.drawable.makeup_item_bg_white);
                }
                this.mItemImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            } else {
                this.mItemImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            ImageView imageView = this.mItemImageView;
            LiveEffectAdapter liveEffectAdapter = LiveEffectAdapter.this;
            liveEffectAdapter.k(imageView, effectItem2);
            liveEffectAdapter.setAccessible(this.itemView, iIntValue, i10 == ((BaseImageTextAdapter) liveEffectAdapter).mSelectedIndex);
            LiveEffectAdapter.i(liveEffectAdapter, this, effectItem2, i10);
        }
    }

    public interface a {
    }

    public static void i(LiveEffectAdapter liveEffectAdapter, EffectItemHolder effectItemHolder, EffectItem effectItem, int i10) {
        liveEffectAdapter.getClass();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) effectItemHolder.getView(R.id.live_item_state);
        ProgressBar progressBar = (ProgressBar) effectItemHolder.getView(R.id.live_item_loading);
        int iA = d.f10231c.a(R.color.top_config_color_mm, Y.a.f10219f.h());
        lottieAnimationView.setColorFilter(Y.a.c(iA, true));
        lottieAnimationView.cancelAnimation();
        Folme.clean(lottieAnimationView);
        int currentState = effectItem.getCurrentState();
        if (currentState == 0) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setImageResource(R.drawable.ic_vector_download_cv);
            progressBar.setVisibility(8);
            return;
        }
        if (currentState == 2) {
            lottieAnimationView.setVisibility(8);
            Drawable drawable = ResourcesCompat.getDrawable(liveEffectAdapter.mContext.getResources(), R.drawable.vv_download_progress, null);
            if (drawable != null) {
                drawable.setColorFilter(Y.a.c(iA, true));
                progressBar.setIndeterminateDrawable(drawable);
            }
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
            lottieAnimationView.setImageResource(R.drawable.ic_vector_download_cv);
            progressBar.setVisibility(8);
            b4.c(liveEffectAdapter.mContext, R.string.fqc, false);
            return;
        }
        if (currentState != 5) {
            Log.e("LiveEffectAdapter", "unknown state", new Object[0]);
            return;
        }
        progressBar.setVisibility(8);
        lottieAnimationView.setVisibility(8);
        if (effectItem.isCloudItem()) {
            effectItem.setState(7);
            lottieAnimationView.post(new h(liveEffectAdapter, i10, 0, effectItem));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        if (i10 < 0) {
            return 0;
        }
        return ((EffectItem) this.mList.get(i10)).getType();
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public final int getLayoutResourceId(int i10) {
        return i10 != 0 ? R.layout.eg1 : R.layout.eg2;
    }

    public final void k(ImageView imageView, EffectItem effectItem) {
        String iconUrl = effectItem.getIconUrl();
        if (effectItem.isCloudItem()) {
            Glide.with(this.mContext).load(iconUrl).placeholder(imageView.getDrawable()).skipMemoryCache(false).diskCacheStrategy(DiskCacheStrategy.RESOURCE).into(imageView);
        } else {
            Glide.with(this.mContext).load(Integer.valueOf(this.mContext.getResources().getIdentifier(iconUrl, "drawable", this.mContext.getApplicationInfo().packageName))).skipMemoryCache(false).diskCacheStrategy(DiskCacheStrategy.RESOURCE).into(imageView);
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public final BaseImageTextAdapter<EffectItem>.BaseImageTextViewHolder onCreateBaseRecyclerViewHolder(@NonNull View view, int i10) {
        return new EffectItemHolder(view);
    }
}
