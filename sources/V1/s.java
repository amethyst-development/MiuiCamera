package V1;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ProgressBar;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.ui.FocusView;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8940a;
    public final /* synthetic */ View b;

    public /* synthetic */ s(View view, int i10) {
        this.f8940a = i10;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view = this.b;
        switch (this.f8940a) {
            case 0:
                int i10 = FragmentBottomAction.f13776r0;
                ((ProgressBar) view).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                int i11 = FocusView.f16219M0;
                ((FocusView) view).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
