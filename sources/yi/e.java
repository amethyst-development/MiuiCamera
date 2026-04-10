package yi;

import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import miuix.recyclerview.card.CardTouchHelperCallback;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f30534a;
    public final /* synthetic */ CardTouchHelperCallback b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public e(CardTouchHelperCallback cardTouchHelperCallback, RecyclerView recyclerView) {
        this.b = cardTouchHelperCallback;
        this.f30534a = recyclerView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
        RecyclerView recyclerView = this.f30534a;
        if (recyclerView != null) {
            this.b.f26417m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            recyclerView.invalidate();
        }
    }
}
