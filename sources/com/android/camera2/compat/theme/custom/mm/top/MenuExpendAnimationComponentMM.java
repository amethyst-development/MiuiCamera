package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;
import com.android.camera.jacoco.JacocoIgnore;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;

/* JADX INFO: loaded from: classes2.dex */
public class MenuExpendAnimationComponentMM extends MenuExpendBaseAnimationComponent {
    @Override // com.android.camera2.compat.theme.custom.mm.top.MenuExpendBaseAnimationComponent
    public void addHorizontalTopBarItemInAnimator(int i10, View view) {
        if (view == null) {
            return;
        }
        Folme.clean(view);
        AnimState animState = new AnimState(TtmlNode.START);
        ViewProperty viewProperty = ViewProperty.TRANSLATION_X;
        Folme.useAt(view).state().fromTo(animState.add(viewProperty, i10), K2.j.k(TtmlNode.END, viewProperty, 0.0d), new AnimConfig().setEase(-2, 0.9f, 0.3f));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.MenuExpendBaseAnimationComponent
    public void addHorizontalTopBarItemOutAnimator(int i10, View view) {
        if (view == null) {
            return;
        }
        Folme.clean(view);
        AnimState animState = new AnimState(TtmlNode.START);
        ViewProperty viewProperty = ViewProperty.TRANSLATION_X;
        Folme.useAt(view).state().fromTo(animState.add(viewProperty, 0.0d), new AnimState(TtmlNode.END).add(viewProperty, i10), new AnimConfig().setEase(-2, 0.9f, 0.3f));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.MenuExpendBaseAnimationComponent
    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public void addVerticalTopBarItemInAnimator(int i10, View view) {
        if (view == null) {
            return;
        }
        Folme.clean(view);
        AnimState animState = new AnimState(TtmlNode.START);
        ViewProperty viewProperty = ViewProperty.TRANSLATION_Y;
        Folme.useAt(view).state().fromTo(animState.add(viewProperty, i10), K2.j.k(TtmlNode.END, viewProperty, 0.0d), new AnimConfig().setEase(-2, 0.9f, 0.3f));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.MenuExpendBaseAnimationComponent
    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public void addVerticalTopBarItemOutAnimator(int i10, View view) {
        if (view == null) {
            return;
        }
        Folme.clean(view);
        AnimState animState = new AnimState(TtmlNode.START);
        ViewProperty viewProperty = ViewProperty.TRANSLATION_Y;
        Folme.useAt(view).state().fromTo(animState.add(viewProperty, 0.0d), new AnimState(TtmlNode.END).add(viewProperty, i10), new AnimConfig().setEase(-2, 0.9f, 0.3f));
    }
}
