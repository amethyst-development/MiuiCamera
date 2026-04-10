package com.android.camera.fragment;

import A.C0628t2;
import A.S;
import A.b4;
import A3.H2;
import P5.RunnableC1011n0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.AdaptiveTextView;
import com.android.camera.ui.NormalRoundView;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import j6.C2797b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import miuix.animation.Folme;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseFilterItemAdapter extends RecyclerView.Adapter {
    private static final String TAG = "EffectItemAdapter";
    private boolean isFlashHaloEnable;
    protected List<com.android.camera.data.data.d> mComponentDataList;
    protected final Context mContext;
    protected int mDisplayRotation;
    protected c mEffectItemListener;
    protected LayoutInflater mLayoutInflater;
    protected View.OnClickListener mOnClickListener;
    private com.android.camera.fragment.beauty.z mPanelItemStyle;
    protected boolean mSupportFilterLUTs;
    protected boolean mSupportFilterOff;

    public abstract class EffectItemHolder extends RecyclerView.ViewHolder {
        public O mEffectName;
        protected ImageView mIvFilterTypeIcon;
        protected ProgressBar mProgressBar;
        protected LottieAnimationView mStateImage;

        public EffectItemHolder(View view) {
            super(view);
            initRoundItemParent(view);
            this.mEffectName = MiThemeCompat.getImpl().getOperationPopUpNewStyle().initEffectNameItemView(view);
            this.mStateImage = (LottieAnimationView) view.findViewById(R.id.filter_gallery_item_state);
            this.mProgressBar = (ProgressBar) view.findViewById(R.id.filter_gallery_item_loading);
            this.mIvFilterTypeIcon = (ImageView) view.findViewById(R.id.iv_filter_type_icon);
        }

        private void initRoundItemParent(View view) {
            NormalRoundView normalRoundView = (NormalRoundView) view.findViewById(R.id.filter_still_parent);
            if (normalRoundView == null) {
                return;
            }
            normalRoundView.setCornerRadius(BaseFilterItemAdapter.this.mContext.getResources().getDimensionPixelSize(BaseFilterItemAdapter.this.mPanelItemStyle.f13754a));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bindEffectIndex$0(int i10, String str) {
            BaseFilterItemAdapter baseFilterItemAdapter = BaseFilterItemAdapter.this;
            View view = this.itemView;
            c cVar = baseFilterItemAdapter.mEffectItemListener;
            baseFilterItemAdapter.setCloudAccessible(view, str, cVar != null && cVar.getCurrentIndex() == i10);
        }

        private void setCloudFilterIcon(com.android.camera.data.data.d dVar) {
            com.android.camera.data.data.b bVar = dVar.f12792a;
            if (TextUtils.isEmpty(bVar.f12787i) || bVar.f12787i.equalsIgnoreCase("NORMAL")) {
                this.mIvFilterTypeIcon.setVisibility(8);
            } else {
                this.mIvFilterTypeIcon.setVisibility(0);
                Glide.with(BaseFilterItemAdapter.this.mContext).load(bVar.f12788j).skipMemoryCache(false).diskCacheStrategy(DiskCacheStrategy.RESOURCE).into(this.mIvFilterTypeIcon);
            }
        }

        private void setLocalFilterIcon(com.android.camera.data.data.d dVar) {
            if (TextUtils.isEmpty(dVar.f12813y) || dVar.f12813y.equalsIgnoreCase("NORMAL")) {
                this.mIvFilterTypeIcon.setVisibility(8);
                return;
            }
            this.mIvFilterTypeIcon.setVisibility(0);
            if (dVar.f12813y.equalsIgnoreCase("LEICA")) {
                this.mIvFilterTypeIcon.setImageResource(R.drawable.ic_vector_leica);
            } else if (dVar.f12813y.equalsIgnoreCase("FILM")) {
                this.mIvFilterTypeIcon.setImageResource(R.drawable.ic_vector_film);
            }
        }

        public void bindEffectIndex(final int i10, com.android.camera.data.data.d dVar) {
            boolean z4 = false;
            if (P0.f.f(dVar.f12804p)) {
                com.android.camera.data.data.b bVar = dVar.f12792a;
                if (i10 != 0) {
                    BaseFilterItemAdapter.this.updateItemDownloadState(bVar.f12782a, this);
                } else {
                    this.mProgressBar.setVisibility(8);
                    this.mStateImage.setVisibility(8);
                }
                if (this.mEffectName.a() != null) {
                    BaseFilterItemAdapter.setCloudItemStringRes(this.itemView, this.mEffectName.a(), bVar, new b() { // from class: com.android.camera.fragment.c
                        @Override // com.android.camera.fragment.BaseFilterItemAdapter.b
                        public final void c(String str) {
                            this.lambda$bindEffectIndex$0(i10, str);
                        }
                    });
                }
            } else {
                this.mProgressBar.setVisibility(8);
                this.mStateImage.setVisibility(8);
                this.mEffectName.f(dVar);
                BaseFilterItemAdapter baseFilterItemAdapter = BaseFilterItemAdapter.this;
                View view = this.itemView;
                int i11 = dVar.f12799k;
                c cVar = baseFilterItemAdapter.mEffectItemListener;
                baseFilterItemAdapter.setAccessible(view, i11, cVar != null && cVar.getCurrentIndex() == i10, false);
            }
            if (P0.f.f(dVar.f12804p)) {
                setCloudFilterIcon(dVar);
            } else {
                setLocalFilterIcon(dVar);
            }
            c cVar2 = BaseFilterItemAdapter.this.mEffectItemListener;
            if (cVar2 != null && cVar2.getCurrentIndex() == i10) {
                z4 = true;
            }
            this.itemView.setActivated(z4);
            boolean zIsNeedChangeColor = BaseFilterItemAdapter.this.isNeedChangeColor();
            int iA = Y.d.f10231c.a(R.color.top_config_color_mm, zIsNeedChangeColor);
            this.mEffectName.c(iA, zIsNeedChangeColor, z4);
            this.mStateImage.setColorFilter(Y.a.c(iA, true));
            Drawable drawable = ResourcesCompat.getDrawable(BaseFilterItemAdapter.this.mContext.getResources(), R.drawable.vv_download_progress, null);
            if (drawable != null) {
                drawable.setColorFilter(Y.a.c(iA, true));
                this.mProgressBar.setIndeterminateDrawable(drawable);
            }
        }
    }

    public class EffectStillItemHolder extends EffectItemHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImageView f13269a;
        public final /* synthetic */ BaseHeaderFilterItemAdapter b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EffectStillItemHolder(BaseHeaderFilterItemAdapter baseHeaderFilterItemAdapter, View view) {
            super(view);
            this.b = baseHeaderFilterItemAdapter;
            this.f13269a = (ImageView) view.findViewById(R.id.effect_item_image);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
        @Override // com.android.camera.fragment.BaseFilterItemAdapter.EffectItemHolder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void bindEffectIndex(int i10, com.android.camera.data.data.d dVar) {
            super.bindEffectIndex(i10, dVar);
            if (P0.f.f(dVar.f12804p)) {
                com.android.camera.data.data.b bVar = dVar.f12792a;
                if (i10 == 0 && this.b.mSupportFilterOff) {
                    this.f13269a.setImageResource(R.drawable.ic_effect_off);
                } else {
                    this.b.setImageDrawable(this.f13269a, bVar.f12783c);
                }
            } else {
                this.f13269a.setImageResource(dVar.f12793c);
            }
            if (i10 == 0) {
                BaseHeaderFilterItemAdapter baseHeaderFilterItemAdapter = this.b;
                if (baseHeaderFilterItemAdapter.mSupportFilterOff) {
                    this.f13269a.setColorFilter(Y.a.c(Y.d.f10231c.a(R.color.top_config_color_mm, baseHeaderFilterItemAdapter.isNeedChangeColor()), true));
                } else {
                    this.f13269a.clearColorFilter();
                }
            }
            if (C3290b.S()) {
                if (!com.android.camera.features.mode.capture.A.c() || this.b.isNeedChangeColor()) {
                    this.f13269a.setBackgroundResource(R.drawable.makeup_item_bg_mm);
                    return;
                } else {
                    this.f13269a.setBackgroundResource(R.drawable.makeup_item_bg_white);
                    return;
                }
            }
            if ((!C3294f.f28108n || C3290b.R()) && !this.b.isNeedChangeColor()) {
                this.f13269a.setBackgroundResource(R.drawable.effect_item_bg_pad_portrait);
            } else {
                this.f13269a.setBackgroundResource(R.drawable.makeup_item_bg_mm);
            }
        }
    }

    public class a implements RequestListener<Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ImageView f13270a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(ImageView imageView) {
            this.f13270a = imageView;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Drawable> target, boolean z4) {
            BaseFilterItemAdapter baseFilterItemAdapter = BaseFilterItemAdapter.this;
            Drawable drawable = AppCompatResources.getDrawable(baseFilterItemAdapter.mContext, R.drawable.ic_default_cloud_filter_bg);
            boolean zS = C3290b.S();
            ImageView imageView = this.f13270a;
            if (zS) {
                imageView.setBackgroundResource(R.drawable.makeup_item_bg_mm);
            } else if ((!C3294f.f28108n || C3290b.R()) && !baseFilterItemAdapter.isNeedChangeColor()) {
                imageView.setBackgroundResource(R.drawable.effect_item_bg_pad_portrait);
            } else {
                imageView.setBackgroundResource(R.drawable.makeup_item_bg_mm);
            }
            imageView.setImageDrawable(drawable);
            Log.e(BaseFilterItemAdapter.TAG, "onLoadFailed:\n", glideException);
            return true;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, com.bumptech.glide.request.target.Target, com.bumptech.glide.load.DataSource, boolean] */
        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z4) {
            this.f13270a.setImageDrawable(drawable);
            return true;
        }
    }

    public interface b {
        void c(@Nullable String str);
    }

    public interface c {
        int getCurrentIndex();

        boolean isAdded();
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f13271a;

        @JacocoForceIgnore
        public final String toString() {
            return S.j(new StringBuilder("ItemChangeData{select="), this.f13271a, ", index=0}");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public BaseFilterItemAdapter(Context context, com.android.camera.data.data.c cVar) {
        this(context, cVar, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isNeedChangeColor() {
        return this.isFlashHaloEnable && Y.a.f10219f.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAccessible$0(View view) {
        c cVar = this.mEffectItemListener;
        if (cVar == null || !cVar.isAdded()) {
            return;
        }
        view.sendAccessibilityEvent(128);
        view.setFocusable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCloudAccessible$1(View view) {
        c cVar = this.mEffectItemListener;
        if (cVar == null || !cVar.isAdded()) {
            return;
        }
        view.sendAccessibilityEvent(128);
        view.setFocusable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setCloudItemStringRes$2(b bVar, com.android.camera.data.data.b bVar2, String str) {
        if (bVar != null) {
            bVar.c(str);
        }
        bVar2.f12789k = str;
    }

    public static void setCloudItemStringRes(@NonNull View view, @NonNull TextView textView, @NonNull com.android.camera.data.data.b bVar, @Nullable b bVar2) {
        if (!TextUtils.isEmpty(bVar.f12789k)) {
            if (C2797b.d("bo") && (textView instanceof AdaptiveTextView)) {
                ((AdaptiveTextView) textView).setCustomText(bVar.f12789k);
            } else {
                textView.setText(bVar.f12789k);
            }
            if (bVar2 != null) {
                bVar2.c(bVar.f12789k);
                return;
            }
            return;
        }
        a8.d dVarA = Z7.a.a(view).a(bVar.b);
        String identifier = bVar.d;
        kotlin.jvm.internal.l.f(identifier, "identifier");
        dVarA.e = identifier;
        String str = bVar.f12785g;
        kotlin.jvm.internal.l.f(str, "default");
        dVarA.d = str;
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.l.f(locale, "locale");
        dVarA.f10776c = locale;
        dVarA.f10777f = new C1481b(bVar2, bVar);
        dVarA.a(textView);
    }

    @ColorInt
    public int getIndicatorColor(boolean z4) {
        com.android.camera.fragment.beauty.z zVar = this.mPanelItemStyle;
        Context context = this.mContext;
        zVar.getClass();
        kotlin.jvm.internal.l.f(context, "context");
        return z4 ? com.android.camera.data.data.o.x() : ContextCompat.getColor(context, R.color.white);
    }

    public int getIndicatorDrawable() {
        return this.mPanelItemStyle.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<com.android.camera.data.data.d> list = this.mComponentDataList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @JacocoForceIgnore
    public String getItemText(int i10) {
        List<com.android.camera.data.data.d> list = this.mComponentDataList;
        if (list == null) {
            Log.w(TAG, "getItemText fail, getItem is null", new Object[0]);
            return "";
        }
        if (i10 <= 0 || i10 > list.size() || this.mComponentDataList.isEmpty()) {
            StringBuilder sbG = Mf.f.g(i10, "getItemText fail, pos is ", ", list size = ");
            sbG.append(this.mComponentDataList.size());
            Log.w(TAG, sbG.toString(), new Object[0]);
            return "";
        }
        com.android.camera.data.data.d dVar = this.mComponentDataList.get(i10 - 1);
        Log.d(TAG, "getItemText mItems = " + Arrays.toString(this.mComponentDataList.toArray()), new Object[0]);
        int i11 = dVar.f12799k;
        if (i11 != -1) {
            return this.mContext.getString(i11);
        }
        String str = dVar.f12802n;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("can't find mode text.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        com.android.camera.data.data.d dVar = this.mComponentDataList.get(i10);
        EffectItemHolder effectItemHolder = (EffectItemHolder) viewHolder;
        effectItemHolder.itemView.setTag(Integer.valueOf(i10));
        effectItemHolder.bindEffectIndex(i10, dVar);
    }

    public void setAccessible(View view, int i10, boolean z4, boolean z7) {
        if (view == null) {
            return;
        }
        String string = view.getContext().getString(R.string.fow);
        if (i10 > 0) {
            string = view.getContext().getString(i10);
        }
        if (!z4) {
            view.setContentDescription(string);
            return;
        }
        StringBuilder sbI = H2.i(string, ", ");
        sbI.append(view.getContext().getString(R.string.eu1));
        view.setContentDescription(sbI.toString());
        if (C0628t2.f402f.d) {
            view.postDelayed(new Be.i(2, this, view), z7 ? 500L : 100L);
        }
    }

    public void setCloudAccessible(View view, String str, boolean z4) {
        if (view == null) {
            return;
        }
        String string = view.getContext().getString(R.string.fow);
        if (str == null) {
            str = string;
        }
        if (!z4) {
            view.setContentDescription(str);
            return;
        }
        StringBuilder sbI = H2.i(str, ", ");
        sbI.append(view.getContext().getString(R.string.eu1));
        view.setContentDescription(sbI.toString());
        if (C0628t2.f402f.d) {
            view.postDelayed(new RunnableC1011n0(2, this, view), 100L);
        }
    }

    public void setDisplayRotation(int i10) {
        this.mDisplayRotation = i10;
    }

    public void setFlashHaloEnable(boolean z4) {
        this.isFlashHaloEnable = z4;
    }

    public void setImageDrawable(ImageView imageView, String str) {
        Glide.with(this.mContext).load(str).dontAnimate().listener(new a(imageView)).placeholder(R.drawable.ic_default_cloud_filter_bg).preload();
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    public void setOnEffectItemListener(c cVar) {
        this.mEffectItemListener = cVar;
    }

    public void setTextColor(TextView textView) {
        boolean zIsNeedChangeColor = isNeedChangeColor();
        textView.setTextColor(Y.d.f10231c.a(R.color.top_config_color_mm, zIsNeedChangeColor));
        if (zIsNeedChangeColor) {
            textView.setShadowLayer(0.0f, 0.0f, 0.0f, this.mContext.getColor(R.color.alpha24_black));
        } else {
            textView.setShadowLayer(this.mContext.getResources().getFloat(R.dimen.ddx), 0.0f, 0.0f, this.mContext.getColor(R.color.alpha70_black));
        }
    }

    @JacocoForceIgnore
    @SuppressLint({"NotifyDataSetChanged"})
    public void updateData(com.android.camera.data.data.c cVar) {
        this.mComponentDataList = new ArrayList(cVar.getItems());
        notifyDataSetChanged();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void updateDataItem(com.android.camera.data.data.c cVar, int i10) {
        this.mComponentDataList = new ArrayList(cVar.getItems());
        notifyItemChanged(i10);
    }

    public void updateEffectNameColor(O o10) {
        boolean zIsNeedChangeColor = isNeedChangeColor();
        o10.d(Y.d.f10231c.a(R.color.top_config_color_mm, zIsNeedChangeColor), zIsNeedChangeColor);
    }

    public void updateEffectNameSelectState(O o10, boolean z4) {
        boolean zIsNeedChangeColor = isNeedChangeColor();
        o10.c(Y.d.f10231c.a(R.color.top_config_color_mm, zIsNeedChangeColor), zIsNeedChangeColor, z4);
    }

    public void updateItemDownloadState(int i10, EffectItemHolder effectItemHolder) {
        if (effectItemHolder == null) {
        }
        LottieAnimationView lottieAnimationView = effectItemHolder.mStateImage;
        ProgressBar progressBar = effectItemHolder.mProgressBar;
        lottieAnimationView.cancelAnimation();
        Folme.clean(lottieAnimationView);
        if (i10 == 0 || i10 == 17) {
            progressBar.setVisibility(8);
            lottieAnimationView.setVisibility(8);
            return;
        }
        switch (i10) {
            case 19:
                lottieAnimationView.setVisibility(8);
                progressBar.setVisibility(0);
                break;
            case 20:
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setImageResource(R.drawable.ic_vector_download_cv);
                progressBar.setVisibility(8);
                break;
            case 21:
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setImageResource(R.drawable.ic_vector_download_cv);
                progressBar.setVisibility(8);
                b4.c(this.mContext, R.string.fqc, false);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public BaseFilterItemAdapter(Context context, com.android.camera.data.data.c cVar, boolean z4, boolean z7) {
        this.mContext = context;
        this.mComponentDataList = new ArrayList(cVar.getItems());
        this.mLayoutInflater = LayoutInflater.from(context);
        this.mSupportFilterLUTs = z4;
        this.mSupportFilterOff = z7;
        this.mPanelItemStyle = MiThemeCompat.getImpl().getOperationPopUpNewStyle().getPanelItemStyle();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
        c cVar;
        c cVar2;
        if (list.isEmpty()) {
            onBindViewHolder(viewHolder, i10);
            return;
        }
        EffectItemHolder effectItemHolder = (EffectItemHolder) viewHolder;
        if (list.get(0) instanceof d) {
            d dVar = (d) list.get(0);
            if (dVar.f13271a && (cVar2 = this.mEffectItemListener) != null && cVar2.getCurrentIndex() != 0) {
                dVar.f13271a = false;
            } else if (!dVar.f13271a && (cVar = this.mEffectItemListener) != null && cVar.getCurrentIndex() == 0) {
                dVar.f13271a = true;
            }
            effectItemHolder.itemView.setActivated(dVar.f13271a);
            effectItemHolder.mEffectName.e(dVar.f13271a);
        }
    }
}
