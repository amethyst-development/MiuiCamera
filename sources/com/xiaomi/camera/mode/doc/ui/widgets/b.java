package com.xiaomi.camera.mode.doc.ui.widgets;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.xiaomi.camera.mode.doc.ui.widgets.DocTransitionView;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DocTransitionView f18546a;
    public final /* synthetic */ DocTransitionView.a b;

    public b(DocTransitionView docTransitionView, DocTransitionView.a aVar) {
        this.f18546a = docTransitionView;
        this.b = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        l.f(animation, "animation");
        onAnimationEnd(animation);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        l.f(animation, "animation");
        DocTransitionView.a(this.f18546a, this.b.b);
    }
}
