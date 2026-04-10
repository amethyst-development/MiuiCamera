package Tc;

import Tc.s;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8565a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s.a f8566c;

    public n(s.a aVar, int i10, int i11) {
        this.f8566c = aVar;
        this.f8565a = i10;
        this.b = i11;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        s.a aVar = this.f8566c;
        aVar.b[2] = 1;
        aVar.f8582g.setVisibility(0);
        s.this.f8574f = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        s.a aVar = this.f8566c;
        RelativeLayout.LayoutParams layoutParams = aVar.e;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.f8565a;
        layoutParams.setMarginStart(this.b);
        aVar.f8582g.setLayoutParams(aVar.e);
        aVar.f8582g.setVisibility(0);
        s.this.f8574f = true;
    }
}
