package com.android.camera.fragment.top;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseBooleanArray;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: renamed from: com.android.camera.fragment.top.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1515b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r2.g f14920a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LottieAnimationView f14921c;
    public final /* synthetic */ ExtraAdapter d;

    public C1515b(int i10, LottieAnimationView lottieAnimationView, ExtraAdapter extraAdapter, r2.g gVar) {
        this.d = extraAdapter;
        this.f14920a = gVar;
        this.b = i10;
        this.f14921c = lottieAnimationView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationCancel(Animator animator) {
        StringBuilder sb2 = new StringBuilder("onAnimationCancel configItem=");
        r2.g gVar = this.f14920a;
        sb2.append(gVar);
        Log.d("ExtraAdapter", sb2.toString(), new Object[0]);
        LottieAnimationView lottieAnimationView = this.f14921c;
        lottieAnimationView.clearAnimation();
        lottieAnimationView.removeAllAnimatorListeners();
        this.d.f14692n.delete(gVar.f27820c);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        StringBuilder sb2 = new StringBuilder("onAnimationEnd configItem=");
        r2.g gVar = this.f14920a;
        sb2.append(gVar);
        sb2.append(" animId = ");
        sb2.append(this.b);
        Log.d("ExtraAdapter", sb2.toString(), new Object[0]);
        LottieAnimationView lottieAnimationView = this.f14921c;
        lottieAnimationView.clearAnimation();
        lottieAnimationView.removeAllAnimatorListeners();
        this.d.f14692n.delete(gVar.f27820c);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        SparseBooleanArray sparseBooleanArray = this.d.f14692n;
        r2.g gVar = this.f14920a;
        sparseBooleanArray.put(gVar.f27820c, true);
        Log.d("ExtraAdapter", "onAnimationStart configItem=" + gVar + " animId = " + this.b, new Object[0]);
    }
}
