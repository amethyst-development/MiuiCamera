package F0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.ActivityBase;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k3.g f2525a;
    public final /* synthetic */ ActivityBase b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k3.g f2526c;

    public c(ActivityBase activityBase, k3.g gVar, k3.g gVar2) {
        this.f2525a = gVar;
        this.b = activityBase;
        this.f2526c = gVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        ((k3.a) this.f2525a).k(this.b, k3.h.f23194a, 1.0f, this.f2526c);
    }
}
