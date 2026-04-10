package com.xiaomi.microfilm.vlog.vv;

import A.b4;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.ui.TextureVideoView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.material.timepicker.TimeModel;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentVVPreviewItem extends BaseViewPagerFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18887a;
    public VVItem b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FragmentVVPreview f18888c;
    public TextureVideoView d;
    public ImageView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f18889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f18890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LottieAnimationView f18891h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ProgressBar f18892i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f18893j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f18894k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public RequestOptions f18895l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f18896m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f18897n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f18898o;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f18899a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(boolean z4) {
            this.f18899a = z4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentVVPreviewItem fragmentVVPreviewItem = FragmentVVPreviewItem.this;
            fragmentVVPreviewItem.b.setState(7);
            if (this.f18899a || !fragmentVVPreviewItem.f18898o) {
                return;
            }
            fragmentVVPreviewItem.a2();
        }
    }

    public final void Cf(boolean z4) {
        if (isAdded()) {
            if (this.b.isCloudItem() && this.b.getCurrentState() != 5 && this.b.getCurrentState() != 7) {
                int color = Color.parseColor(this.b.f18956i);
                this.e.setImageDrawable(null);
                this.e.setBackgroundColor(color);
            }
            if (TextUtils.isEmpty(this.b.f18957j)) {
                Glide.with(getContext()).load(this.b.f18952c).into(this.e);
            } else {
                Glide.with(getContext()).load(this.b.f18957j).apply((BaseRequestOptions<?>) this.f18895l).into(this.e);
            }
            int currentState = this.b.getCurrentState();
            if (currentState == 0) {
                this.f18889f.setVisibility(8);
                this.e.setOnClickListener(this);
                this.f18891h.setVisibility(0);
                this.f18891h.setImageResource(R.drawable.ic_vector_download_pro);
                this.f18892i.setVisibility(8);
                return;
            }
            if (currentState == 2) {
                this.f18891h.setVisibility(8);
                this.f18892i.setVisibility(0);
                return;
            }
            if (currentState == 7) {
                this.f18892i.setVisibility(8);
                this.f18891h.setVisibility(8);
                return;
            }
            if (currentState == 4) {
                b4.c(getContext(), R.string.fqc, false);
                return;
            }
            if (currentState != 5) {
                return;
            }
            this.f18889f.setOnClickListener(null);
            this.f18892i.setVisibility(8);
            if (this.b.isCloudItem()) {
                this.f18891h.setVisibility(0);
                this.f18891h.setAnimation(R.raw.resource_anim_finish);
                this.f18891h.setScaleType(ImageView.ScaleType.CENTER_CROP);
                this.f18891h.setProgress(1.0f);
                this.f18891h.playAnimation();
                M.i.b(this.f18891h, new a(z4));
            }
        }
    }

    public final void a2() {
        if (this.f18893j) {
            return;
        }
        if (!this.b.isCloudItem() || this.b.getCurrentState() == 7) {
            this.f18893j = true;
            this.d.setVideoPath(this.b.d);
            this.d.setVisibility(0);
            this.d.i();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eea;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentVVPreviewItem";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.vv_preview_item_image);
        this.e = imageView;
        imageView.setTag(Integer.valueOf(this.f18887a));
        this.f18890g = (ImageView) view.findViewById(R.id.vv_preview_item_collapsing);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.vv_preview_item_preview);
        this.f18889f = imageView2;
        imageView2.setOnClickListener(this);
        this.d = (TextureVideoView) view.findViewById(R.id.vv_preview_texture_video);
        this.f18891h = (LottieAnimationView) view.findViewById(R.id.vv_preview_item_state);
        this.f18892i = (ProgressBar) view.findViewById(R.id.vv_preview_item_loading);
        TextView textView = (TextView) view.findViewById(R.id.vv_preview_item_hint);
        view.setTag(Integer.valueOf(this.f18887a));
        this.f18890g.setTag(Integer.valueOf(this.f18887a));
        this.f18890g.setOnClickListener(this);
        if (this.f18896m > 0 && this.f18897n > 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
            marginLayoutParams.width = this.f18896m;
            marginLayoutParams.height = this.f18897n;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
            marginLayoutParams2.width = this.f18896m;
            marginLayoutParams2.height = this.f18897n;
        }
        ViewCompat.setTransitionName(this.e, this.b.f18951a);
        this.d.setVisibility(4);
        this.d.setOnClickListener(this);
        this.d.setLoop(true);
        RequestOptions requestOptions = new RequestOptions();
        this.f18895l = requestOptions;
        requestOptions.skipMemoryCache(false);
        this.f18895l.diskCacheStrategy(DiskCacheStrategy.RESOURCE);
        Cf(true);
        Resources resources = getResources();
        VVItem vVItem = this.b;
        String string = resources.getString(R.string.gwo, vVItem.f18951a, Integer.valueOf(vVItem.f18959l.size()), String.format(Locale.ENGLISH, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(Math.abs((int) Math.floor(this.b.f18961n / 1000.0f)))));
        textView.setText(string);
        this.d.setContentDescription(string);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.vv_preview_item_collapsing) {
            t();
            this.f18888c.onClick(view);
        } else {
            if (id2 != R.id.vv_preview_item_image) {
                return;
            }
            this.f18888c.onClick(view);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        t();
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (isAdded() && this.f18898o) {
            e0.q qVarF = Z.a.f();
            if (qVarF.B(qVarF.f21573r) == 209) {
                a2();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        t();
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndJumpOut() {
        super.onViewCreatedAndJumpOut();
        this.f18898o = false;
        t();
        this.f18890g.setVisibility(8);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndVisibleToUser(boolean z4) {
        super.onViewCreatedAndVisibleToUser(z4);
        this.f18898o = true;
        if (this.f18894k) {
            this.f18894k = false;
        }
        this.f18890g.setVisibility(0);
        a2();
    }

    public final void t() {
        TextureVideoView textureVideoView = this.d;
        if (textureVideoView != null) {
            if (this.f18893j || textureVideoView.c()) {
                this.f18893j = false;
                this.d.j();
                this.d.setVisibility(4);
            }
        }
    }
}
