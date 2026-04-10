package com.android.camera.features.mode.street.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseFragmentEquipStreet f13259a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13260c;

    public a(BaseFragmentEquipStreet baseFragmentEquipStreet, boolean z4, int i10) {
        this.f13259a = baseFragmentEquipStreet;
        this.b = z4;
        this.f13260c = i10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        l.f(animation, "animation");
        super.onAnimationEnd(animation);
        BaseFragmentEquipStreet.We(this.f13259a, this.b, this.f13260c);
        animation.removeAllListeners();
    }
}
