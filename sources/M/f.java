package M;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5054a;
    public final /* synthetic */ ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f5055c;

    public f(g gVar, int i10, ArrayList arrayList) {
        this.f5055c = gVar;
        this.f5054a = i10;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        onAnimationEnd(animator);
        g gVar = this.f5055c;
        int i10 = this.f5054a;
        gVar.f5061i = i10;
        for (View view : this.b) {
            if (view != null) {
                view.setRotation(i10);
            }
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        g gVar = this.f5055c;
        ValueAnimator valueAnimator = gVar.f5059g;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            gVar.f5059g.removeAllListeners();
            gVar.f5059g = null;
        }
    }
}
