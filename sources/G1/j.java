package G1;

import android.view.ViewTreeObserver;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentPolaroidReview f2986a;

    public j(FragmentPolaroidReview fragmentPolaroidReview) {
        this.f2986a = fragmentPolaroidReview;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        FragmentPolaroidReview fragmentPolaroidReview = this.f2986a;
        fragmentPolaroidReview.f13186a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (fragmentPolaroidReview.f13190h.f2539g.d) {
            fragmentPolaroidReview.f13186a.setEnabled(false);
            fragmentPolaroidReview.b.setEnabled(false);
        }
    }
}
