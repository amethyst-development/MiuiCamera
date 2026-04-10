package i5;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenu1;
import com.xiaomi.camera.features.ocr.ui.widgets.OCRContentView;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22605a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f22605a = i10;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f22605a) {
            case 0:
                h hVar = (h) this.b;
                hVar.getClass();
                hVar.b.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                hVar.invalidateSelf();
                break;
            case 1:
                FragmentBottomMenu1 fragmentBottomMenu1 = (FragmentBottomMenu1) this.b;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fragmentBottomMenu1.f14464a.getLayoutParams();
                layoutParams.bottomMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fragmentBottomMenu1.f14464a.setLayoutParams(layoutParams);
                break;
            default:
                OCRContentView oCRContentView = (OCRContentView) this.b;
                oCRContentView.e.setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                oCRContentView.invalidate();
                break;
        }
    }
}
