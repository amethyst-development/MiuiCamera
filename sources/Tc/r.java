package Tc;

import Tc.s;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s.a f8571a;

    public r(s.a aVar) {
        this.f8571a = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        s.a aVar = this.f8571a;
        RelativeLayout.LayoutParams layoutParams = aVar.f8581f;
        int[] iArr = aVar.b;
        int i10 = iArr[0];
        int i11 = iArr[1];
        s sVar = s.this;
        layoutParams.setMargins(i10, i11 + sVar.f8573c + sVar.b, 0, 0);
        aVar.f8584i.setVisibility(4);
        aVar.f8584i.setLayoutParams(aVar.f8581f);
        int[] iArr2 = aVar.b;
        iArr2[0] = -1;
        iArr2[1] = -1;
        iArr2[2] = -1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        s.a aVar = this.f8571a;
        RelativeLayout.LayoutParams layoutParams = aVar.f8581f;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = aVar.b[1] + s.this.b;
        aVar.f8584i.setLayoutParams(layoutParams);
    }
}
