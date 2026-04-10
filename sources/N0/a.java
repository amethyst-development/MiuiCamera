package N0;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.android.camera.ui.FocusView;
import com.android.camera2.compat.theme.custom.mm.top.MenuIndicatorView;
import l5.C2882b;
import l5.w;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5580a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f5580a = i10;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.b;
        switch (this.f5580a) {
            case 0:
                b bVar = (b) obj;
                bVar.getClass();
                bVar.b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                for (View view : bVar.f5581a) {
                    if (view != null) {
                        view.setRotation(bVar.b);
                    }
                }
                break;
            case 1:
                ((Drawable) obj).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 2:
                int i10 = FocusView.f16219M0;
                ((View) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                ((MenuIndicatorView) obj).lambda$update$0(valueAnimator);
                break;
            default:
                C2882b c2882b = (C2882b) obj;
                c2882b.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c2882b.f23658f.n(fFloatValue);
                w wVar = c2882b.d;
                if (wVar.f22356o != wVar.f22360s) {
                    int iRound = Math.round(((r2 - r1) * fFloatValue) + wVar.f22364w);
                    wVar.f22356o = iRound;
                    wVar.f22347f.setAlpha(iRound);
                }
                c2882b.invalidateSelf();
                break;
        }
    }
}
