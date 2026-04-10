package i5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f22626a;

    public k(l lVar) {
        this.f22626a = lVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationEnd(Animator animator) {
        this.f22626a.f22627a.e(255);
    }
}
