package com.android.camera.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public final class A0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B0 f15889a;

    public A0(B0 b02) {
        this.f15889a = b02;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationCancel(Animator animator) {
        B0 b02 = this.f15889a;
        b02.f15944l = false;
        b02.b();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        B0 b02 = this.f15889a;
        b02.f15944l = false;
        b02.b();
    }
}
