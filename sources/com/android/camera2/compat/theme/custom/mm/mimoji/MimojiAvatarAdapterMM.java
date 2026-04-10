package com.android.camera2.compat.theme.custom.mm.mimoji;

import A.C0628t2;
import A.RunnableC0621s0;
import A.b4;
import A3.H2;
import M.i;
import P5.RunnableC1011n0;
import S3.g;
import Tc.t;
import Tc.v;
import Tc.x;
import Y.a;
import Y.d;
import Yc.e;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.features.mode.capture.A;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.signature.ObjectKey;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import java.io.File;
import java.util.List;
import r5.c;

/* JADX INFO: loaded from: classes2.dex */
public class MimojiAvatarAdapterMM extends BaseImageTextAdapter<AvatarItem> {
    private final String TAG;
    private final RequestOptions mGlideOptions;
    private int mLastSelectPosition;
    private final e mMimojiListData;
    private final v mMimojiProcessing;

    public class AvatarViewViewHolder extends BaseImageTextAdapter<AvatarItem>.BaseImageTextViewHolder {
        protected String mAdapterSelectState;
        protected View mDotIndicator;
        private final FrameLayout mMimojiItem;
        protected View mMultiIndicator;
        protected ProgressBar mProgressBar;
        protected LottieAnimationView mStateImage;

        public AvatarViewViewHolder(@NonNull View view) {
            super(view);
            if (TtmlNode.TAG_BODY.equals(MimojiAvatarAdapterMM.this.mMimojiProcessing.f8617r)) {
                this.mItemImageView = (ImageView) view.findViewById(R.id.mimoji_item_body_image);
            } else {
                this.mItemImageView = (ImageView) view.findViewById(R.id.item_image_view);
            }
            this.mDotIndicator = view.findViewById(R.id.mimoji_long_item_selected_indicator);
            this.mMultiIndicator = view.findViewById(R.id.mimoji_item_cartoon_switch);
            this.mStateImage = (LottieAnimationView) view.findViewById(R.id.mimoji_gallery_item_state);
            this.mProgressBar = (ProgressBar) view.findViewById(R.id.vv_gallery_item_loading);
            this.mMimojiItem = (FrameLayout) view.findViewById(R.id.mimoji_item);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$updateItemDownloadState$0() {
            this.itemView.sendAccessibilityEvent(128);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$updateItemDownloadState$1(AvatarItem avatarItem) {
            MimojiAvatarAdapterMM.this.notifyItemChanged(avatarItem.f19354f);
        }

        private void updateContentDescription(AvatarItem avatarItem, boolean z4) {
            int iIntValue;
            boolean zEquals = TtmlNode.TAG_HEAD.equals(MimojiAvatarAdapterMM.this.mMimojiProcessing.f8617r);
            String str = avatarItem.f15870id;
            String str2 = t.f8588a;
            if (str.contains("MIMOJI_CREATE")) {
                iIntValue = R.string.fup;
            } else {
                Integer num = (zEquals ? t.f8600p : t.f8601q).get(str);
                iIntValue = num != null ? num.intValue() : 0;
            }
            if (iIntValue == 0) {
                Log.d("AvatarAdapterMM", "updateContentDescription: " + avatarItem.f15870id, new Object[0]);
                return;
            }
            String string = this.itemView.getContext().getString(iIntValue);
            if (!z4) {
                this.itemView.setContentDescription(string);
                return;
            }
            View view = this.itemView;
            StringBuilder sbI = H2.i(string, ", ");
            sbI.append(this.itemView.getContext().getString(R.string.eu1));
            view.setContentDescription(sbI.toString());
        }

        private void updateImageView(AvatarItem avatarItem, String str) {
            if ("close_state".equals(str)) {
                this.mItemImageView.setImageResource(R.drawable.ic_effect_off);
                avatarItem.setState(7);
                this.mStateImage.setVisibility(8);
            } else if ("add_state".equals(str)) {
                this.mItemImageView.setImageResource(R.drawable.ic_mimoji_add_cv);
            } else {
                String strKe = MimojiAvatarAdapterMM.this.mMimojiListData.Ke(avatarItem);
                if (strKe != null) {
                    Glide.with(this.itemView.getContext()).load(strKe).dontAnimate().signature(new ObjectKey(Long.valueOf(new File(strKe).lastModified()))).apply((BaseRequestOptions<?>) MimojiAvatarAdapterMM.this.mGlideOptions).into(this.mItemImageView);
                }
            }
            int iA = d.f10231c.a(R.color.top_config_color_mm, a.f10219f.h());
            if ("close_state".equals(str) || "add_state".equals(str)) {
                this.mItemImageView.setColorFilter(a.c(iA, true));
            } else {
                this.mItemImageView.clearColorFilter();
            }
            this.mStateImage.setColorFilter(a.c(iA, true));
        }

        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder, android.view.View.OnClickListener
        public void onClick(View view) {
            if (MimojiAvatarAdapterMM.this.mOnItemSelectListener != null) {
                MimojiAvatarAdapterMM.this.mOnItemSelectListener.d1(getBindingAdapterPosition(), false, this.itemView);
            }
        }

        @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
        public void updateItemDownloadState(AvatarItem avatarItem) {
            this.mStateImage.cancelAnimation();
            i.d(this.mStateImage);
            int currentState = avatarItem.getCurrentState();
            if (currentState == 0) {
                this.mStateImage.setVisibility(0);
                this.mStateImage.setImageResource(R.drawable.ic_vector_download_cv);
                this.mProgressBar.setVisibility(8);
                return;
            }
            if (currentState == 2) {
                this.mStateImage.setVisibility(8);
                Drawable drawable = ResourcesCompat.getDrawable(this.mItemImageView.getContext().getResources(), R.drawable.vv_download_progress, null);
                if (drawable != null) {
                    drawable.setColorFilter(a.c(d.f10231c.a(R.color.top_config_color_mm, a.f10219f.h()), true));
                    this.mProgressBar.setIndeterminateDrawable(drawable);
                }
                if (C0628t2.f402f.d) {
                    this.itemView.postDelayed(new RunnableC0621s0(this, 20), 100L);
                }
                this.mProgressBar.setVisibility(0);
                return;
            }
            if (currentState == 7) {
                this.mProgressBar.setVisibility(8);
                this.mStateImage.setVisibility(8);
                return;
            }
            if (currentState == 4) {
                this.mStateImage.setVisibility(0);
                this.mStateImage.setImageResource(R.drawable.ic_vector_download_cv);
                this.mProgressBar.setVisibility(8);
                b4.c(this.mItemImageView.getContext(), R.string.fhb, false);
                return;
            }
            if (currentState != 5) {
                throw new RuntimeException("unknown state");
            }
            this.mProgressBar.setVisibility(8);
            if (!TextUtils.isEmpty(avatarItem.f19356h) || "add_state".equals(avatarItem.f19358j)) {
                this.mStateImage.setVisibility(0);
                avatarItem.setState(7);
                this.mStateImage.post(new RunnableC1011n0(5, this, avatarItem));
            }
        }

        @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
        public void updateSelectIndicator(AvatarItem avatarItem, boolean z4) {
            boolean z7;
            if (!z4) {
                this.mMultiIndicator.setVisibility(8);
                MimojiAvatarAdapterMM.this.alphaGone(this.mIndicator, this.mDotIndicator);
                c.g(this.mItemImageView, false);
                return;
            }
            if (!avatarItem.e() || this.mAdapterSelectState.equals("close_state")) {
                MimojiAvatarAdapterMM.this.alphaGone(this.mDotIndicator);
                z7 = false;
            } else {
                MimojiAvatarAdapterMM.this.alphaShow(this.mDotIndicator);
                z7 = true;
            }
            MimojiAvatarAdapterMM.this.alphaShow(this.mIndicator);
            c.g(this.mItemImageView, z7);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: setData(Ljava/lang/Object;I)V */
        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
        public void setData(AvatarItem avatarItem, int i10) {
            if (!A.c() || a.f10219f.b) {
                this.mMimojiItem.setBackgroundResource(R.drawable.makeup_item_bg_mm);
            } else {
                this.mMimojiItem.setBackgroundResource(R.drawable.makeup_item_bg_white);
            }
            this.mItemImageView.setBackground(null);
            AvatarItem avatarItem2 = (AvatarItem) MimojiAvatarAdapterMM.this.mMimojiProcessing.a(1);
            this.mAdapterSelectState = avatarItem2 == null ? "close_state" : avatarItem2.f19358j;
            this.mMultiIndicator.setVisibility(8);
            if (avatarItem == null) {
                return;
            }
            String str = avatarItem.f19358j;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            updateImageView(avatarItem, str);
            boolean z4 = TextUtils.equals(this.mAdapterSelectState, str) && !str.equals("add_state");
            this.itemView.setSelected(z4);
            updateContentDescription(avatarItem, z4);
            updateItemDownloadState(avatarItem);
            if (avatarItem.getCurrentState() != 7) {
                MimojiAvatarAdapterMM.this.alphaGone(this.mIndicator, this.mDotIndicator);
            } else {
                updateSelectIndicator(avatarItem, z4);
            }
        }
    }

    public MimojiAvatarAdapterMM(Context context, List<AvatarItem> list) {
        super(context, list);
        this.TAG = "AvatarAdapterMM";
        this.mLastSelectPosition = 0;
        this.mGlideOptions = RequestOptions.bitmapTransform(new x());
        this.mMimojiProcessing = (v) Z.a.d().a(v.class);
        this.mMimojiListData = (e) g.a.f8386a.d(e.class).get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alphaGone(View... viewArr) {
        if (viewArr == null) {
            return;
        }
        for (View view : viewArr) {
            if (view != null) {
                c.o(view, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alphaShow(View... viewArr) {
        if (viewArr == null) {
            return;
        }
        for (View view : viewArr) {
            if (view != null && (view.getVisibility() != 0 || view.getAlpha() != 1.0f)) {
                c.o(view, true);
            }
        }
    }

    public int getLastSelectPosition() {
        return this.mLastSelectPosition;
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public int getLayoutResourceId(int i10) {
        return R.layout.ecc;
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public BaseImageTextAdapter<AvatarItem>.BaseImageTextViewHolder onCreateBaseRecyclerViewHolder(@NonNull View view, int i10) {
        return new AvatarViewViewHolder(view);
    }

    public void setLastSelectPosition(int i10) {
        this.mLastSelectPosition = i10;
    }

    public void setSelectState(int i10) {
        if (this.mLastSelectPosition == i10 && isAvailablePosition(i10)) {
            notifyItemChanged(i10, Boolean.FALSE);
            return;
        }
        if (isAvailablePosition(this.mLastSelectPosition)) {
            AvatarItem avatarItem = (AvatarItem) this.mList.get(this.mLastSelectPosition);
            if (TextUtils.isEmpty(avatarItem.f19356h) || avatarItem.getCurrentState() == 7) {
                notifyItemChanged(this.mLastSelectPosition, Boolean.FALSE);
            }
        }
        if (isAvailablePosition(i10)) {
            notifyItemChanged(i10, Boolean.FALSE);
            this.mLastSelectPosition = i10;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getItemAt(I)Ljava/lang/Object; */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public AvatarItem getItemAt(int i10) {
        List<T> list = this.mList;
        if (list == 0 || i10 < 0 || i10 >= list.size()) {
            return null;
        }
        return (AvatarItem) this.mList.get(i10);
    }
}
