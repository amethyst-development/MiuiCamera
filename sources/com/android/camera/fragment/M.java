package com.android.camera.fragment;

import android.animation.ValueAnimator;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.DrawerLayoutUtils;
import miuix.appcompat.app.ScrollBarAnimationDrawable;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class M implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13491a;
    public final /* synthetic */ Object b;

    public /* synthetic */ M(Object obj, int i10) {
        this.f13491a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.FragmentViewPagerContainer.ah(com.android.camera.fragment.FragmentViewPagerContainer, android.animation.ValueAnimator):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.navigation.DrawerLayoutUtils.a(androidx.drawerlayout.widget.DrawerLayout, android.animation.ValueAnimator):void */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.b;
        switch (this.f13491a) {
            case 0:
                ((FragmentViewPagerContainer) obj).onAlphaAnimationProcessing(valueAnimator);
                break;
            case 1:
                DrawerLayoutUtils.lambda$getScrimCloseAnimatorUpdateListener$0((DrawerLayout) obj, valueAnimator);
                break;
            default:
                int i10 = ScrollBarAnimationDrawable.f24624k;
                ScrollBarAnimationDrawable scrollBarAnimationDrawable = (ScrollBarAnimationDrawable) obj;
                scrollBarAnimationDrawable.getClass();
                scrollBarAnimationDrawable.e = valueAnimator.getAnimatedFraction();
                scrollBarAnimationDrawable.invalidateSelf();
                break;
        }
    }
}
