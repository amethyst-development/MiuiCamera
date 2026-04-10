package c3;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.View;
import android.widget.TextView;
import com.android.camera.fragment.zoomring.FragmentZoomRing;
import com.android.camera.ui.B0;
import com.android.camera.ui.HorizontalScopeZoomView;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: c3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1418b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11651a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1418b(Object obj, int i10) {
        this.f11651a = i10;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        Object obj = this.b;
        switch (this.f11651a) {
            case 0:
                FragmentZoomRing.Ac((FragmentZoomRing) obj, animation);
                break;
            case 1:
                int i10 = HorizontalScopeZoomView.f16366r0;
                HorizontalScopeZoomView horizontalScopeZoomView = (HorizontalScopeZoomView) obj;
                horizontalScopeZoomView.getClass();
                horizontalScopeZoomView.f16375g0 = ((Float) animation.getAnimatedValue()).floatValue();
                horizontalScopeZoomView.invalidate();
                break;
            case 2:
                B0 b02 = (B0) obj;
                b02.getClass();
                float f10 = ((PointF) animation.getAnimatedValue()).x;
                float f11 = b02.f15947o;
                b02.c((int) ((f10 * f11 * 1.3f) + f11));
                break;
            default:
                View view = (View) obj;
                l.f(view, "$view");
                l.f(animation, "animation");
                Object animatedValue = animation.getAnimatedValue();
                l.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) animatedValue).intValue();
                if (view instanceof TextView) {
                    ((TextView) view).setTextColor(iIntValue);
                }
                break;
        }
    }
}
