package Tc;

import Tc.s;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s.a f8569a;

    public p(s.a aVar) {
        this.f8569a = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        s.a aVar = this.f8569a;
        s sVar = s.this;
        if (sVar.f8578j) {
            RelativeLayout.LayoutParams layoutParams = aVar.d;
            int[] iArr = aVar.b;
            layoutParams.setMargins(0, iArr[1] + sVar.f8573c + sVar.b, iArr[0], 0);
        } else {
            RelativeLayout.LayoutParams layoutParams2 = aVar.d;
            int[] iArr2 = aVar.b;
            layoutParams2.setMargins(iArr2[0], iArr2[1] + sVar.f8573c + sVar.b, 0, 0);
        }
        aVar.f8583h.setLayoutParams(aVar.d);
        aVar.f8583h.setVisibility(4);
        s.this.f8575g = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        s.a aVar = this.f8569a;
        RelativeLayout.LayoutParams layoutParams = aVar.d;
        double d = aVar.b[0];
        s sVar = s.this;
        layoutParams.setMarginStart((int) (d + sVar.f8572a));
        RelativeLayout.LayoutParams layoutParams2 = aVar.d;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = aVar.b[1] + sVar.b;
        aVar.f8583h.setLayoutParams(layoutParams2);
        aVar.f8583h.setVisibility(0);
        sVar.f8575g = true;
    }
}
