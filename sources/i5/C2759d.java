package i5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import w7.C3593b;

/* JADX INFO: renamed from: i5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2759d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f22595a;

    public C2759d(e eVar) {
        this.f22595a = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        boolean z4 = C3593b.f29847h;
        boolean zI1 = C3593b.C0436b.f29857a.e.I1();
        e eVar = this.f22595a;
        if (zI1) {
            eVar.d.e = 0;
            eVar.f22611g.e = 0;
        } else if (eVar.f(eVar.f22613i) || eVar.f(eVar.f22609c)) {
            animator.cancel();
        } else {
            eVar.d.e = 0;
            eVar.f22611g.e = 0;
        }
        eVar.invalidateSelf();
    }
}
