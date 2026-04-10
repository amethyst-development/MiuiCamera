package Tc;

import Tc.s;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s.a f8570a;

    public q(s.a aVar) {
        this.f8570a = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        s.a aVar = this.f8570a;
        s sVar = s.this;
        if (sVar.f8578j) {
            RelativeLayout.LayoutParams layoutParams = aVar.e;
            int[] iArr = aVar.b;
            layoutParams.setMargins(0, iArr[1] + sVar.f8573c + sVar.b, iArr[0], 0);
        } else {
            RelativeLayout.LayoutParams layoutParams2 = aVar.e;
            int[] iArr2 = aVar.b;
            layoutParams2.setMargins(iArr2[0], iArr2[1] + sVar.f8573c + sVar.b, 0, 0);
        }
        aVar.f8582g.setVisibility(4);
        aVar.f8582g.setLayoutParams(aVar.e);
        int[] iArr3 = aVar.b;
        iArr3[0] = -1;
        iArr3[1] = -1;
        iArr3[2] = -1;
        s.this.f8574f = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        s.a aVar = this.f8570a;
        RelativeLayout.LayoutParams layoutParams = aVar.e;
        double d = aVar.b[0];
        s sVar = s.this;
        layoutParams.setMarginStart((int) (d + sVar.d));
        RelativeLayout.LayoutParams layoutParams2 = aVar.e;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = aVar.b[1] + sVar.b;
        aVar.f8582g.setLayoutParams(layoutParams2);
        sVar.f8574f = true;
    }
}
