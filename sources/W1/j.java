package W1;

import A3.C0671c2;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.AssetFileDescriptor;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.camera.fragment.clone.VideoViewHolder;
import o5.C3093i;
import s0.C3294f;
import v5.InterfaceC3486b;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f9770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f9771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f9772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f9773i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f9774j;

    public j(AssetFileDescriptor assetFileDescriptor, InterfaceC3486b<C3093i> interfaceC3486b, int i10, String str, String str2, String str3, boolean z4) {
        super(assetFileDescriptor, interfaceC3486b, i10);
        this.f9770f = str;
        this.f9771g = str2;
        this.f9772h = str3;
        this.f9773i = z4;
        this.f9774j = str + ", " + str2 + ", " + str3;
    }

    public static void d(TextView textView, String str) {
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
    }

    @Override // W1.b
    public final String a() {
        return this.f9774j;
    }

    @Override // W1.b
    public final void b(int i10, VideoViewHolder videoViewHolder) {
        if (a.e) {
            C0671c2.G("AssetVideoItem", "update, position " + i10);
        }
        videoViewHolder.f13918c.setVisibility(0);
        videoViewHolder.f13918c.setImageResource(this.d);
        d(videoViewHolder.d, this.f9770f);
        d(videoViewHolder.e, this.f9771g);
        TextView textView = videoViewHolder.f13921h;
        ((LinearLayout.LayoutParams) textView.getLayoutParams()).width = -2;
        d(textView, this.f9772h);
        String str = C3294f.f28108n ? "translationX" : "translationY";
        FrameLayout frameLayout = videoViewHolder.b;
        ObjectAnimator duration = ObjectAnimator.ofFloat(frameLayout, str, 200.0f, 0.0f).setDuration(500L);
        duration.setInterpolator(new Ui.g());
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(frameLayout, "alpha", 0.0f, 1.0f).setDuration(500L);
        duration2.setInterpolator(new Ui.g());
        ViewGroup viewGroup = videoViewHolder.f13920g;
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(viewGroup, str, 200.0f, 0.0f).setDuration(500L);
        duration3.setInterpolator(new Ui.g());
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(viewGroup, "alpha", 0.0f, 1.0f).setDuration(500L);
        duration4.setInterpolator(new Ui.g());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(duration, duration2, duration3, duration4);
        animatorSet.play(duration).with(duration2).after(100L).with(duration3).with(duration4);
        animatorSet.start();
        boolean z4 = this.f9773i;
        View view = videoViewHolder.f13922i;
        if (z4) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    @Override // W1.b, B5.a
    public final void c(int i10, View view) {
        super.c(i10, view);
        ((VideoViewHolder) view.getTag()).e.setSelected(true);
    }
}
