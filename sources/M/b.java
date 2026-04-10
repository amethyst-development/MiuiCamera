package M;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.ExpandCollapseAnimationHelper;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5046a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5047c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f5046a = i10;
        this.b = obj;
        this.f5047c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.appbar.AppBarLayout.a(com.google.android.material.appbar.AppBarLayout, com.google.android.material.shape.MaterialShapeDrawable, android.animation.ValueAnimator):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.internal.ExpandCollapseAnimationHelper.a(com.google.android.material.internal.ExpandCollapseAnimationHelper, android.graphics.Rect, android.animation.ValueAnimator):void */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f5046a) {
            case 0:
                g gVar = (g) this.b;
                gVar.getClass();
                gVar.f5061i = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                for (View view : (ArrayList) this.f5047c) {
                    if (view != null) {
                        view.setRotation(gVar.f5061i);
                    }
                }
                break;
            case 1:
                ((AppBarLayout) this.b).lambda$initializeLiftOnScrollWithElevation$1((MaterialShapeDrawable) this.f5047c, valueAnimator);
                break;
            default:
                ((ExpandCollapseAnimationHelper) this.b).lambda$getExpandCollapseAnimator$0((Rect) this.f5047c, valueAnimator);
                break;
        }
    }
}
