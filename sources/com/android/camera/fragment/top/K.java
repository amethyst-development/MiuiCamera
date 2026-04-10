package com.android.camera.fragment.top;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.fragment.top.L;

/* JADX INFO: loaded from: classes2.dex */
public final class K extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L.b f14830a;
    public final /* synthetic */ L b;

    public K(L l8, L.b bVar) {
        this.b = l8;
        this.f14830a = bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.b.f14832c.setRotation(this.f14830a.f14841a);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.b.f14832c.setRotation(this.f14830a.f14841a);
    }
}
