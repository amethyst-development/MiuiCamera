package Tc;

import Tc.s;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8567a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s.a f8568c;

    public o(s.a aVar, int i10, int i11) {
        this.f8568c = aVar;
        this.f8567a = i10;
        this.b = i11;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        s.a aVar = this.f8568c;
        aVar.b[2] = 1;
        aVar.f8584i.setVisibility(0);
        s.this.getClass();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        s.a aVar = this.f8568c;
        RelativeLayout.LayoutParams layoutParams = aVar.f8581f;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.f8567a;
        layoutParams.setMarginStart(this.b);
        aVar.f8584i.setLayoutParams(aVar.f8581f);
        aVar.f8584i.setVisibility(0);
    }
}
