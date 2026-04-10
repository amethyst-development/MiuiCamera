package com.android.camera.ui;

import android.animation.Animator;
import androidx.annotation.NonNull;
import com.android.camera.ui.AbstractC1571c;

/* JADX INFO: loaded from: classes2.dex */
public final class E implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HorizontalScopeZoomView f16079a;

    public E(HorizontalScopeZoomView horizontalScopeZoomView) {
        this.f16079a = horizontalScopeZoomView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NonNull Animator animator) {
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: com.android.camera.ui.c$a */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NonNull Animator animator) {
        AbstractC1571c.a aVar = this.f16079a.b;
        if (aVar == 0 || !(aVar instanceof AbstractC1571c.InterfaceC0218c)) {
            return;
        }
        ((AbstractC1571c.InterfaceC0218c) aVar).onChangeValue(aVar.mCurrentValue, 3);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NonNull Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NonNull Animator animator) {
    }
}
