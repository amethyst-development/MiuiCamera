package com.android.camera.display.manager;

import F0.i;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Rect;
import com.android.camera.ActivityBase;
import com.android.camera.display.manager.b;
import com.android.camera.log.Log;
import com.android.camera.ui.C1576g;
import k3.g;
import k3.o;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f12906a;
    public final /* synthetic */ Rect b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b.a f12907c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ b e;

    public a(b bVar, g gVar, Rect rect, b.a aVar, Rect rect2) {
        this.e = bVar;
        this.f12906a = gVar;
        this.b = rect;
        this.f12907c = aVar;
        this.d = rect2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        i iVar = i.f2534a;
        b bVar = this.e;
        bVar.f12910c = iVar;
        Log.d("CamLayoutAnimationMgr", "preview animator cancel.", new Object[0]);
        bVar.f12909a = null;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        i iVar = i.f2534a;
        b bVar = this.e;
        bVar.f12910c = iVar;
        this.f12907c.onAnimationEnd(animator);
        bVar.f12909a = null;
        Log.d("CamLayoutAnimationMgr", "preview animator end.", new Object[0]);
        o oVar = o.f23228c;
        ActivityBase activityBase = bVar.d;
        Rect rect = this.d;
        if (activityBase != null) {
            activityBase.vb(this.f12906a, rect, 1.0f, oVar);
        }
        int iMin = Math.min(rect.width(), rect.height());
        int iMax = Math.max(rect.width(), rect.height());
        C1576g c1576g = activityBase.f11982f0;
        if (c1576g != null) {
            c1576g.getHolder().setFixedSize(iMin, iMax);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        o oVar = o.f23227a;
        Rect rect = this.b;
        ActivityBase activityBase = this.e.d;
        if (activityBase != null) {
            activityBase.vb(this.f12906a, rect, 0.0f, oVar);
        }
        this.f12907c.onAnimationStart(animator);
    }
}
