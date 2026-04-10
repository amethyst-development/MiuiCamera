package X1;

import android.animation.ValueAnimator;
import com.android.camera.fragment.dialog.AutoHibernationFragment;
import h5.C2684a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10016a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f10016a = i10;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i10 = this.f10016a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                AutoHibernationFragment autoHibernationFragment = (AutoHibernationFragment) obj;
                autoHibernationFragment.getClass();
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                autoHibernationFragment.f13976x = iIntValue;
                autoHibernationFragment.f13957a.setRotation(iIntValue);
                break;
            default:
                C2684a c2684a = (C2684a) obj;
                c2684a.getClass();
                c2684a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue() * 360.0f;
                c2684a.invalidateSelf();
                break;
        }
    }
}
