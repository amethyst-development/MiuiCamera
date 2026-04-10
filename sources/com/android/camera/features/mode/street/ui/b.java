package com.android.camera.features.mode.street.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseFragmentEquipStreet f13261a;
    public final /* synthetic */ boolean b;

    public b(BaseFragmentEquipStreet baseFragmentEquipStreet, boolean z4) {
        this.f13261a = baseFragmentEquipStreet;
        this.b = z4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        l.f(animation, "animation");
        super.onAnimationCancel(animation);
        this.f13261a.f13221u = 0;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        l.f(animation, "animation");
        super.onAnimationEnd(animation);
        BaseFragmentEquipStreet baseFragmentEquipStreet = this.f13261a;
        baseFragmentEquipStreet.f13221u = 0;
        BaseFragmentEquipStreet.ke(baseFragmentEquipStreet, this.b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        l.f(animation, "animation");
        super.onAnimationStart(animation);
        this.f13261a.f13221u = this.b ? 1 : 2;
    }
}
