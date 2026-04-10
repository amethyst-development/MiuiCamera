package M;

import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static AnimationSet a(int... iArr) {
        Animation alphaAnimation;
        AnimationSet animationSet = new AnimationSet(true);
        for (int i10 : iArr) {
            if (i10 == 161) {
                alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            } else if (i10 == 162) {
                alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            } else if (i10 == 167) {
                alphaAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
            } else {
                if (i10 != 168) {
                    return null;
                }
                alphaAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
            }
            alphaAnimation.setDuration(200L);
            alphaAnimation.setInterpolator(a.f5045a);
            animationSet.addAnimation(alphaAnimation);
        }
        return animationSet;
    }
}
