package com.android.camera.ui;

import M.i;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: renamed from: com.android.camera.ui.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1586q extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i.c f16981a;

    public C1586q(i.c cVar) {
        this.f16981a = cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        i.c cVar = this.f16981a;
        if (cVar != null) {
            cVar.onCancel();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        i.c cVar = this.f16981a;
        if (cVar != null) {
            cVar.b();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        i.c cVar = this.f16981a;
        if (cVar != null) {
            cVar.onStart();
        }
    }
}
