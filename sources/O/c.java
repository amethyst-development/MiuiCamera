package O;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements CompletableOnSubscribe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f5915a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5916c = 200;
    public Interpolator d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f5917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f5918g;

    public class a implements ViewPropertyAnimatorListener {
        public a() {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationCancel(View view) {
            Runnable runnable = c.this.f5918g;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationEnd(View view) {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationStart(View view) {
        }
    }

    public c(View view) {
        this.f5915a = view;
    }

    public static final void c(int i10, View view) {
        ViewCompat.animate(view).cancel();
        if (view == null || view.getVisibility() == i10) {
            return;
        }
        view.setVisibility(i10);
    }

    public abstract ViewPropertyAnimatorCompat a();

    public void b() {
        Runnable runnable = this.f5917f;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // io.reactivex.CompletableOnSubscribe
    public final void subscribe(CompletableEmitter completableEmitter) throws Exception {
        ViewPropertyAnimatorCompat duration = a().setStartDelay(this.b).setDuration(this.f5916c);
        Interpolator interpolator = this.d;
        if (interpolator == null) {
            interpolator = M.a.f5045a;
        }
        duration.setInterpolator(interpolator).withEndAction(new I.a(1, this, completableEmitter)).setListener(new a()).start();
    }
}
