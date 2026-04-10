package Tc;

import Tc.s;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8563a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s.a f8564c;

    public m(s.a aVar, int i10, int i11) {
        this.f8564c = aVar;
        this.f8563a = i10;
        this.b = i11;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        s.a aVar = this.f8564c;
        aVar.f8583h.setVisibility(0);
        s.this.f8575g = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        s.a aVar = this.f8564c;
        RelativeLayout.LayoutParams layoutParams = aVar.d;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.f8563a;
        layoutParams.setMarginStart(this.b);
        aVar.f8583h.setLayoutParams(aVar.d);
        aVar.f8583h.setVisibility(0);
        s.this.f8575g = true;
    }
}
