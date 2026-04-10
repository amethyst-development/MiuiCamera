package com.android.camera.fragment.top;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.ViewTreeObserver;
import com.android.camera.R;
import j6.C2797b;

/* JADX INFO: loaded from: classes2.dex */
public final class O implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TopExpendView f14857a;

    public O(TopExpendView topExpendView) {
        this.f14857a = topExpendView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int left;
        TopExpandAdapter topExpandAdapter;
        this.f14857a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        TopExpendView topExpendView = this.f14857a;
        int i10 = TopExpendView.f14870i;
        int i11 = 0;
        while (i11 < topExpendView.getChildCount()) {
            View childAt = topExpendView.getChildAt(i11);
            childAt.setRotation(topExpendView.f14874g);
            if (topExpendView.d) {
                childAt.animate().cancel();
                childAt.clearAnimation();
                long j10 = C2797b.f22998n * 200;
                PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f);
                if (Xb.I.b(topExpendView.getContext())) {
                    left = childAt.getRight();
                    topExpandAdapter = topExpendView.f14871a;
                } else {
                    left = childAt.getLeft();
                    topExpandAdapter = topExpendView.f14871a;
                }
                PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("translationX", -(left - topExpandAdapter.f14867f), 0.0f);
                LabelItemView labelItemView = (LabelItemView) childAt;
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(childAt, (labelItemView.d || i11 != topExpendView.f14871a.f14869h) ? new PropertyValuesHolder[]{propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2} : new PropertyValuesHolder[]{propertyValuesHolderOfFloat2});
                topExpendView.f14875h = objectAnimatorOfPropertyValuesHolder;
                objectAnimatorOfPropertyValuesHolder.setDuration(j10);
                topExpendView.f14875h.setInterpolator(new Ui.j());
                topExpendView.f14875h.addListener(new P(topExpendView, childAt));
                int iA = Y.d.f10231c.a(R.color.top_config_color_mm, true);
                labelItemView.setColorAndRefresh(iA);
                labelItemView.setColorFilter(Y.a.c(iA, true));
                if (i11 == topExpendView.f14871a.f14869h) {
                    if (topExpendView.b()) {
                        labelItemView.setColorAndRefresh(com.android.camera.data.data.o.x());
                        labelItemView.setColorFilter(Y.a.c(com.android.camera.data.data.o.x(), true));
                    } else {
                        topExpendView.getResources().getColor(R.color.white);
                        int iX = com.android.camera.data.data.o.x();
                        labelItemView.setColorAndRefresh(iX);
                        labelItemView.setColorFilter(Y.a.c(iX, true));
                    }
                }
                topExpendView.f14875h.start();
            }
            if (i11 == topExpendView.getChildCount() - 1) {
                topExpendView.b = childAt.getRight();
            } else if (i11 == 0) {
                topExpendView.f14872c = childAt.getLeft();
            }
            i11++;
        }
    }
}
