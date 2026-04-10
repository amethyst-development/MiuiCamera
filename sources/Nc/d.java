package Nc;

import Xb.I;
import android.animation.ValueAnimator;
import com.android.camera.ui.B0;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProPreview;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5772a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f5772a = i10;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i10 = this.f5772a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                FragmentVlogProPreview fragmentVlogProPreview = (FragmentVlogProPreview) obj;
                fragmentVlogProPreview.getClass();
                fragmentVlogProPreview.f19045c.setRadius(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                B0 b02 = (B0) obj;
                b02.getClass();
                b02.f15942j.setTranslationX((I.b(b02.f15945m) ? 1 : -1) * ((Float) valueAnimator.getAnimatedValue()).floatValue() * b02.f15947o * 1.3f);
                break;
            default:
                t2.d dVar = (t2.d) obj;
                dVar.getClass();
                dVar.f28483w.setImageAlpha((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f));
                break;
        }
    }
}
