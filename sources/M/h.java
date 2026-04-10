package M;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.annotation.NonNull;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;

/* JADX INFO: loaded from: classes.dex */
public final class h implements CompletableOnSubscribe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Animator f5063a;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CompletableEmitter f5064a;

        public a(CompletableEmitter completableEmitter) {
            this.f5064a = completableEmitter;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            h.this.f5063a.removeAllListeners();
            this.f5064a.onComplete();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            h.this.f5063a.removeAllListeners();
            this.f5064a.onComplete();
        }
    }

    public h(Animator animator) {
        this.f5063a = animator;
    }

    @Override // io.reactivex.CompletableOnSubscribe
    public final void subscribe(@NonNull CompletableEmitter completableEmitter) throws Exception {
        a aVar = new a(completableEmitter);
        Animator animator = this.f5063a;
        animator.addListener(aVar);
        animator.start();
    }
}
