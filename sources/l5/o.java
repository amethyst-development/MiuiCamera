package l5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f23706a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f23707c;
    public final /* synthetic */ float d;
    public final /* synthetic */ boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C2882b f23708f;

    public o(C2882b c2882b, boolean z4, float f10, float f11, float f12, boolean z7, boolean z10) {
        this.f23708f = c2882b;
        this.f23706a = z4;
        this.b = f10;
        this.f23707c = f11;
        this.d = f12;
        this.e = z7;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        C2882b c2882b = this.f23708f;
        c2882b.f23657c.h();
        float f10 = this.d;
        boolean z4 = this.e;
        c2882b.a(this.b, 0.0f, 0.0f, this.f23706a, z4, this.f23707c, 0.0f, f10);
        w wVar = c2882b.d;
        wVar.m(wVar.f22348g);
        c2882b.d.h();
        c2882b.f23660h.h();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        C2882b c2882b = this.f23708f;
        p pVar = c2882b.f23658f;
        pVar.f23716Q = null;
        pVar.f22347f.setStyle(Paint.Style.FILL);
        c2882b.f23658f.s(0);
        p pVar2 = c2882b.f23658f;
        pVar2.b = false;
        pVar2.m(pVar2.f22348g);
        p pVar3 = c2882b.f23658f;
        pVar3.i(pVar3.f22350i);
        p pVar4 = c2882b.f23658f;
        pVar4.j(pVar4.f22351j);
        p pVar5 = c2882b.f23658f;
        pVar5.k(pVar5.f22349h);
        c2882b.f23658f.h();
        w wVar = c2882b.d;
        wVar.m(wVar.f22348g);
        c2882b.d.h();
    }
}
