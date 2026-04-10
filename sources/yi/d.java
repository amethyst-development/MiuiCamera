package yi;

import android.animation.Animator;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import miuix.recyclerview.card.CardTouchHelperCallback;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f30532a;
    public final /* synthetic */ RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CardTouchHelperCallback f30533c;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public d(CardTouchHelperCallback cardTouchHelperCallback, View view, RecyclerView recyclerView) {
        this.f30533c = cardTouchHelperCallback;
        this.f30532a = view;
        this.b = recyclerView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NonNull Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NonNull Animator animator) {
        RecyclerView recyclerView;
        View view = this.f30532a;
        if (view == null || (recyclerView = this.b) == null) {
            return;
        }
        this.f30533c.f26417m = f.a(view.getContext(), g.cardGroupItemDragShadowBackground);
        recyclerView.invalidate();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NonNull Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NonNull Animator animator) {
    }
}
