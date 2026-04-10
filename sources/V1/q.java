package V1;

import android.animation.ValueAnimator;
import android.widget.ProgressBar;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.motion.MaterialMainContainerBackHelper;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8938a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i10) {
        this.f8938a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.motion.MaterialMainContainerBackHelper.a(com.google.android.material.internal.ClippableRoundedCornerLayout, android.animation.ValueAnimator):void */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.b;
        switch (this.f8938a) {
            case 0:
                int i10 = FragmentBottomAction.f13776r0;
                Float f10 = (Float) valueAnimator.getAnimatedValue();
                ProgressBar progressBar = (ProgressBar) obj;
                progressBar.setAlpha(f10.floatValue());
                progressBar.setScaleX((f10.floatValue() * 0.1f) + 0.9f);
                progressBar.setScaleY((f10.floatValue() * 0.1f) + 0.9f);
                break;
            case 1:
                ((FragmentTopMenu) obj).f14777c.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                MaterialMainContainerBackHelper.lambda$createCornerAnimator$0((ClippableRoundedCornerLayout) obj, valueAnimator);
                break;
            default:
                ((i5.h) obj).invalidateSelf();
                break;
        }
    }
}
