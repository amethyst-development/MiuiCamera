package com.android.camera.ui;

import A.RunnableC0532a0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.ui.DragLayout;
import miuix.animation.Folme;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class PopupMenuLayout extends FrameLayout implements DragLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16490a;

    public PopupMenuLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void E8(A.Z z4) {
        setVisibility(0);
        AnimState animState = new AnimState("trans_start");
        ViewProperty viewProperty = ViewProperty.ALPHA;
        AnimState animStateAdd = animState.add(viewProperty, 0.0d);
        ViewProperty viewProperty2 = ViewProperty.TRANSLATION_Y;
        Folme.useAt(this).state().setTo(animStateAdd.add(viewProperty2, -100.0d)).to(K2.j.k("trans_end", viewProperty, 1.0d).add(viewProperty2, 0.0d), DragLayout.getAnimationConfig().getPromptAnimConfig());
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void L6(boolean z4) {
        if (z4) {
            setAlpha(1.0f);
        } else {
            setVisibility(0);
            setAlpha(0.0f);
        }
        this.f16490a = true;
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void T6(RunnableC0532a0 runnableC0532a0) {
        setVisibility(4);
        setAlpha(0.0f);
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void Z(int i10, boolean z4) {
        if (C3290b.V()) {
            return;
        }
        setTranslationY(i10);
        setAlpha(1.0f - Math.min(1.0f, Math.abs(Math.min(i10, 0)) / DragLayout.getAnimationConfig().getDisappearDistance()));
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void h7(boolean z4) {
        if (z4) {
            setAlpha(0.0f);
            setVisibility(8);
        } else {
            setAlpha(1.0f);
            setVisibility(0);
            setTranslationY(0.0f);
        }
        this.f16490a = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f16490a || super.onInterceptTouchEvent(motionEvent);
    }
}
