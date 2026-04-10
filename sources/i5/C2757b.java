package i5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import w7.C3593b;

/* JADX INFO: renamed from: i5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2757b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2758c f22587a;

    public C2757b(C2758c c2758c) {
        this.f22587a = c2758c;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        boolean z4 = C3593b.f29847h;
        boolean zI1 = C3593b.C0436b.f29857a.e.I1();
        C2758c c2758c = this.f22587a;
        if (zI1) {
            c2758c.d.e = 0;
        } else if (c2758c.f(c2758c.f22613i) || c2758c.f(c2758c.f22609c)) {
            animator.cancel();
        } else {
            c2758c.d.e = 0;
        }
        c2758c.invalidateSelf();
    }
}
