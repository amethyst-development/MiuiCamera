package G1;

import F1.A;
import F1.C0868g;
import F1.u;
import android.view.ViewTreeObserver;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentPolaroidReview f2985a;

    public i(FragmentPolaroidReview fragmentPolaroidReview) {
        this.f2985a = fragmentPolaroidReview;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        FragmentPolaroidReview fragmentPolaroidReview = this.f2985a;
        fragmentPolaroidReview.d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        C0868g c0868g = fragmentPolaroidReview.f13198p;
        A a10 = fragmentPolaroidReview.f13190h;
        u uVar = fragmentPolaroidReview.f13195m;
        c0868g.getClass();
        fragmentPolaroidReview.ke(C0868g.b(a10, uVar, false));
    }
}
