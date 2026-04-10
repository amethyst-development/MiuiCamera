package ti;

import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.ScaleAnimation;
import miuix.popupwidget.internal.widget.ArrowPopupView;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrowPopupView f28592a;

    public c(ArrowPopupView arrowPopupView) {
        this.f28592a = arrowPopupView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrowPopupView arrowPopupView = this.f28592a;
        arrowPopupView.getViewTreeObserver().removeOnPreDrawListener(this);
        AnimationSet animationSet = arrowPopupView.f26130b0;
        if (animationSet != null) {
            animationSet.cancel();
        }
        arrowPopupView.f26130b0 = new AnimationSet(true);
        float[] fArr = new float[2];
        arrowPopupView.b(fArr);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.6f, 1.0f, 0.6f, 1.0f, 0, fArr[0], 0, fArr[1]);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(100L);
        scaleAnimation.setDuration(280L);
        arrowPopupView.f26130b0.addAnimation(scaleAnimation);
        if (arrowPopupView.f26160r0) {
            arrowPopupView.f26130b0.addAnimation(alphaAnimation);
        }
        arrowPopupView.f26130b0.setAnimationListener(arrowPopupView.f26146k0);
        arrowPopupView.f26130b0.setInterpolator(new DecelerateInterpolator(1.5f));
        arrowPopupView.startAnimation(arrowPopupView.f26130b0);
        return true;
    }
}
