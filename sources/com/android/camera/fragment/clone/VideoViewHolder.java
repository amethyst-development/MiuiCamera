package com.android.camera.fragment.clone;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.videoplayer.ui.VideoPlayerView;
import com.xiaomi.camera.basic.Global;
import java.lang.ref.WeakReference;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class VideoViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<VideoPlayerView> f13917a;
    public final FrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f13918c;
    public final TextView d;
    public final TextView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f13919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ViewGroup f13920g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f13921h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f13922i;

    public VideoViewHolder(View view) {
        super(view);
        this.f13917a = new WeakReference<>((VideoPlayerView) view.findViewById(R.id.clone_guide_texture_view));
        this.b = (FrameLayout) view.findViewById(R.id.clone_guide_texture_view_container);
        this.f13918c = (ImageView) view.findViewById(R.id.clone_guide_video_colver);
        this.d = (TextView) this.itemView.findViewById(R.id.clone_guide_tv1);
        this.e = (TextView) this.itemView.findViewById(R.id.clone_guide_tv2);
        this.f13919f = this.itemView.findViewById(R.id.clone_guide_tv3);
        this.f13920g = (ViewGroup) this.itemView.findViewById(R.id.clone_guide_tips_container);
        this.f13921h = (TextView) this.itemView.findViewById(R.id.clone_guide_tip_tv1);
        this.f13922i = this.itemView.findViewById(R.id.clone_guide_footer_view);
        c(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(View view) {
        Resources resources = Global.getApplication().getResources();
        boolean z4 = C3294f.f28108n;
        ((LinearLayout) view.findViewById(R.id.user_guide_item)).setOrientation(!z4 ? 1 : 0);
        ViewGroup viewGroup = this.f13920g;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
        if (z4) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                marginLayoutParams.width = resources.getDimensionPixelSize(R.dimen.bim);
                marginLayoutParams.leftMargin = resources.getDimensionPixelSize(R.dimen.biq);
            } else {
                marginLayoutParams.height = resources.getDimensionPixelSize(R.dimen.bim);
                marginLayoutParams.topMargin = resources.getDimensionPixelSize(R.dimen.biq);
            }
        }
        viewGroup.setLayoutParams(marginLayoutParams);
        if (C3294f.f28108n) {
            return;
        }
        this.b.setRotation(0.0f);
        this.d.setRotation(90.0f);
        this.e.setRotation(90.0f);
        this.f13919f.setRotation(90.0f);
    }
}
