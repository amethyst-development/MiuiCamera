package V;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.ViewPropertyAnimatorUpdateListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8834a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8835c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f8834a = i10;
        this.b = obj;
        this.f8835c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f8834a) {
            case 0:
                b bVar = (b) this.b;
                bVar.getClass();
                Float f10 = (Float) valueAnimator.getAnimatedValue();
                f10.floatValue();
                bVar.f8839g.put(Integer.valueOf(((g) this.f8835c).f8851a), f10);
                break;
            default:
                ((ViewPropertyAnimatorUpdateListener) this.b).onAnimationUpdate((View) this.f8835c);
                break;
        }
    }
}
