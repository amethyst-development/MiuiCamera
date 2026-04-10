package O1;

import A.H2;
import V3.InterfaceC1065d0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.features.mode.street.ui.BaseFragmentEquipStreet;
import com.android.camera.log.Log;
import com.android.camera.ui.FlashHaloView;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5945a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m(Object obj, int i10) {
        this.f5945a = i10;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f5945a) {
            case 1:
                super.onAnimationCancel(animator);
                Log.d("FlashHaloView", "onAnimationCancel:   >AlphaHide< ", new Object[0]);
                FlashHaloView flashHaloView = (FlashHaloView) this.b;
                flashHaloView.setAlpha(0.0f);
                flashHaloView.setVisibility(0);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        switch (this.f5945a) {
            case 0:
                kotlin.jvm.internal.l.f(animation, "animation");
                super.onAnimationEnd(animation);
                animation.removeAllListeners();
                InterfaceC1065d0.impl().ifPresent(new H2(new F1.y((BaseFragmentEquipStreet) this.b, 1), 5));
                break;
            default:
                super.onAnimationEnd(animation);
                Log.d("FlashHaloView", "onAnimationEnd:   >AlphaHide< ", new Object[0]);
                FlashHaloView flashHaloView = (FlashHaloView) this.b;
                flashHaloView.setAlpha(0.0f);
                flashHaloView.setVisibility(4);
                break;
        }
    }
}
