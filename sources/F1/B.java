package F1;

import android.animation.Animator;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public final class B implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f2553a;
    public final /* synthetic */ ViewGroup b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E f2554c;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public B(E e, ImageView imageView, ViewGroup viewGroup) {
        this.f2554c = e;
        this.f2553a = imageView;
        this.b = viewGroup;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NonNull Animator animator) {
        ViewGroup viewGroup = this.b;
        viewGroup.setAlpha(1.0f);
        viewGroup.setScaleX(1.0f);
        viewGroup.setScaleY(1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NonNull Animator animator) {
        this.f2553a.setVisibility(0);
        E e = this.f2554c;
        e.i(true);
        e.f2558B = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NonNull Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NonNull Animator animator) {
        E e = this.f2554c;
        e.f2561a.setVisibility(0);
        e.f2561a.setText(R.string.g4m);
    }
}
