package com.android.camera.fragment.film;

import Z.a;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.android.camera.R;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.ui.TextureVideoView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import e0.q;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentFilmPreviewItem extends BaseViewPagerFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14228a;
    public FilmItem b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FragmentFilmPreview f14229c;
    public TextureVideoView d;
    public ImageView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RequestOptions f14232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f14235k;

    public final void Cf() {
        if (this.f14230f) {
            return;
        }
        this.f14230f = true;
        this.d.setVideoPath(this.b.d);
        this.d.setVisibility(0);
        this.d.i();
    }

    public final void Yf() {
        if (this.f14230f) {
            this.f14230f = false;
            this.d.j();
            this.d.setVisibility(4);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eea;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentFilmPreviewItem";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.vv_preview_item_image);
        this.e = (ImageView) view.findViewById(R.id.vv_preview_item_collapsing);
        ((ImageView) view.findViewById(R.id.vv_preview_item_preview)).setOnClickListener(this);
        TextureVideoView textureVideoView = (TextureVideoView) view.findViewById(R.id.vv_preview_texture_video);
        this.d = textureVideoView;
        textureVideoView.setImportantForAccessibility(2);
        TextView textView = (TextView) view.findViewById(R.id.vv_preview_item_hint);
        view.setTag(Integer.valueOf(this.f14228a));
        this.e.setTag(Integer.valueOf(this.f14228a));
        this.e.setOnClickListener(this);
        if (this.f14233i > 0 && this.f14234j > 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            marginLayoutParams.width = this.f14233i;
            marginLayoutParams.height = this.f14234j;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
            marginLayoutParams2.width = this.f14233i;
            marginLayoutParams2.height = this.f14234j;
        }
        ViewCompat.setTransitionName(imageView, this.b.f15870id);
        this.d.setVisibility(4);
        this.d.setOnClickListener(this);
        this.d.setLoop(true);
        RequestOptions requestOptions = new RequestOptions();
        this.f14232h = requestOptions;
        requestOptions.skipMemoryCache(false);
        this.f14232h.diskCacheStrategy(DiskCacheStrategy.NONE);
        Glide.with(getContext()).load(this.b.f14175c).apply((BaseRequestOptions<?>) this.f14232h).into(imageView);
        textView.setText(this.b.getName());
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() != R.id.vv_preview_item_collapsing) {
            return;
        }
        Yf();
        this.f14229c.onClick(view);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        Yf();
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.f14235k) {
            q qVarF = a.f();
            if (qVarF.B(qVarF.f21573r) == 211) {
                Cf();
            }
        }
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndJumpOut() {
        super.onViewCreatedAndJumpOut();
        this.f14235k = false;
        Yf();
        this.e.setVisibility(8);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndVisibleToUser(boolean z4) {
        super.onViewCreatedAndVisibleToUser(z4);
        this.f14235k = true;
        if (this.f14231g) {
            this.f14231g = false;
        }
        this.e.setVisibility(0);
        Cf();
    }
}
