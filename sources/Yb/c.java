package Yb;

import android.animation.ValueAnimator;
import android.view.View;
import kotlin.jvm.internal.l;
import t2.i;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10300a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f10300a = i10;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        switch (this.f10300a) {
            case 0:
                l.f(anim, "anim");
                Object animatedValue = anim.getAnimatedValue();
                l.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                View[] viewArr = ((a) this.b).d;
                l.f(viewArr, "<this>");
                for (View view : viewArr) {
                    if (view != null) {
                        view.setAlpha(fFloatValue);
                    }
                }
                break;
            default:
                i iVar = (i) this.b;
                iVar.getClass();
                iVar.f28498h.setImageAlpha((int) ((1.0f - ((Float) anim.getAnimatedValue()).floatValue()) * 255.0f));
                break;
        }
    }
}
