package com.xiaomi.camera.mode.doc.ui.widgets;

import K2.g;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Rect;
import com.xiaomi.camera.mode.doc.ui.widgets.DocTransitionView;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f18544a;
    public final /* synthetic */ float[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DocTransitionView f18545c;
    public final /* synthetic */ DocTransitionView.a d;

    public a(g gVar, float[] fArr, DocTransitionView docTransitionView, DocTransitionView.a aVar) {
        this.f18544a = gVar;
        this.b = fArr;
        this.f18545c = docTransitionView;
        this.d = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        l.f(animation, "animation");
        DocTransitionView.a(this.f18545c, this.d.b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        l.f(animation, "animation");
        float[] fArr = this.b;
        this.f18544a.invoke(new Rect(Math.round(fArr[0]), Math.round(fArr[1]), Math.round(fArr[4]), Math.round(fArr[5])));
    }
}
