package com.android.camera.display.manager;

import F0.i;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.android.camera.ActivityBase;
import k3.g;
import k3.h;
import k3.k;
import k3.o;
import l3.C2872i;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f12908f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2872i f12909a;
    public ValueAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f12910c = i.f2534a;
    public final ActivityBase d;

    public static class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ActivityBase f12911a;
        public g b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public g f12912c;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ((k3.a) this.f12912c).k(this.f12911a, h.b, 1.0f, this.b);
        }
    }

    /* JADX INFO: renamed from: com.android.camera.display.manager.b$b, reason: collision with other inner class name */
    public interface InterfaceC0204b {
        void vb(g gVar, Rect rect, float f10, o oVar);
    }

    static {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        e = 300;
        c3593b.e.getClass();
        f12908f = 300;
    }

    public b(ActivityBase activityBase) {
        this.d = activityBase;
    }

    public static boolean a(g gVar, g gVar2) {
        k kVarS = gVar.s();
        k kVar = k.f23206g;
        k kVar2 = k.d;
        if (kVarS == kVar && gVar2.s() == kVar2) {
            return false;
        }
        if (gVar.s() == kVar2 && gVar2.s() == kVar) {
            return false;
        }
        k kVarS2 = gVar.s();
        k kVar3 = k.e;
        k kVar4 = k.f23205f;
        if (kVarS2 == kVar3 && gVar2.s() == kVar4) {
            return false;
        }
        if ((gVar.s() == kVar4 && gVar2.s() == kVar3) || gVar.e(gVar2)) {
            return false;
        }
        return !gVar.equals(gVar2);
    }
}
