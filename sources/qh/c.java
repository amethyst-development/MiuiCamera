package qh;

import android.view.View;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import miuix.animation.utils.EaseManager;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    public static void a(View view, AnimConfig animConfig) {
        int width = view.getWidth();
        AnimState animState = new AnimState();
        ViewProperty viewProperty = ViewProperty.TRANSLATION_X;
        Folme.useAt(view).state().setTo(viewProperty, 0).to(animState.add(viewProperty, width), animConfig);
    }

    public static void b(View view) {
        AnimState animState = new AnimState();
        ViewProperty viewProperty = ViewProperty.TRANSLATION_X;
        Folme.useAt(view).state().setTo(viewProperty, Integer.valueOf(view.getWidth())).to(animState.add(viewProperty, 0.0d), c(0));
    }

    public static AnimConfig c(int i10) {
        AnimConfig animConfig = new AnimConfig();
        if (i10 == 1) {
            animConfig.setEase(EaseManager.getStyle(-2, 0.85f, 0.3f));
        } else if (i10 != 2) {
            animConfig.setEase(EaseManager.getStyle(-2, 1.0f, 0.46f));
        } else {
            animConfig.setEase(EaseManager.getStyle(-2, 0.95f, 0.3f));
        }
        return animConfig;
    }
}
