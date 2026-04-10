package i5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.camera.R;
import com.android.camera.fragment.top.C1523j;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.C1581l;
import h5.AbstractC2686c;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.LinkedList;
import m.C2933e;
import m.C2938j;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h extends Drawable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f22606n = C3294f.b(0.727f);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f22607o = C3294f.b(13.1f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22608a;
    public w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ValueAnimator f22609c;
    public final r d;
    public final s e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f22610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v f22611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f22613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ValueAnimator f22614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f22615k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f22616l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedList f22617m = new LinkedList();

    public class a extends Ui.g {
        public a() {
        }

        @Override // Ui.g, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            h hVar = h.this;
            hVar.b.n(interpolation);
            hVar.invalidateSelf();
            return interpolation;
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            h hVar = h.this;
            ValueAnimator valueAnimator = hVar.f22613i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                hVar.f22613i = null;
            }
            int i10 = hVar.f22612h;
            if (i10 == 1) {
                hVar.l(hVar.f22615k, hVar.f22616l);
                return;
            }
            if (i10 == 3) {
                hVar.k();
                return;
            }
            hVar.getClass();
            Log.d("CameraFocusCommonAnimateDrawable", "startFocusingAnimation: ", new Object[0]);
            hVar.a();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(255, 166);
            hVar.f22609c = valueAnimatorOfInt;
            valueAnimatorOfInt.setInterpolator(new Ui.u());
            hVar.f22609c.setDuration(300L);
            hVar.f22609c.setRepeatMode(2);
            hVar.f22609c.setRepeatCount(-1);
            hVar.f22609c.addUpdateListener(new X1.a(hVar, 2));
            hVar.f22609c.addListener(new f(hVar));
            hVar.f22609c.start();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            h hVar = h.this;
            w wVar = hVar.b;
            wVar.f22354m = 1.52f;
            wVar.m(1.0f);
            w wVar2 = hVar.b;
            wVar2.e(0);
            wVar2.i(255);
        }
    }

    public class c extends Ui.g {
        public c() {
        }

        @Override // Ui.g, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            h hVar = h.this;
            hVar.b.n(interpolation);
            hVar.invalidateSelf();
            return interpolation;
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            h hVar = h.this;
            ValueAnimator valueAnimator = hVar.f22614j;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                hVar.f22614j = null;
            }
            hVar.c();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            h.this.b.m(1.0f);
        }
    }

    public static class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SoftReference<h> f22623a;

        public f(h hVar) {
            this.f22623a = new SoftReference<>(hVar);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        @JacocoForceIgnore
        public final void onAnimationEnd(Animator animator) {
            h hVar = this.f22623a.get();
            if (hVar == null) {
                Log.w("FocusAnimatorListenerAdapter", "onAnimationEnd: res recycled, returning.", new Object[0]);
                return;
            }
            int i10 = hVar.f22612h;
            if (i10 == 2) {
                hVar.l(hVar.f22615k, hVar.f22616l);
            } else {
                if (i10 != 4) {
                    return;
                }
                hVar.k();
            }
        }
    }

    public h(Context context) {
        float fB = C3294f.b(1.33f);
        int i10 = f22606n;
        int i11 = f22607o;
        w wVar = new w(context);
        float f10 = i11;
        wVar.f22379U = f10;
        wVar.f22380V = f10;
        wVar.f22381W = f10;
        wVar.f22382X = f10;
        wVar.L = f10;
        wVar.f22371M = f10;
        wVar.f22357p = fB;
        wVar.f22368I = i10;
        wVar.q();
        this.b = wVar;
        this.d = new r(context);
        this.e = new s(context);
        this.f22611g = new v(context);
        this.f22610f = new n(context);
        this.f22608a = Y.d.f10231c.a(R.color.focus_view_color, true);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.f22609c;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.f22609c.cancel();
    }

    public abstract void b();

    public final void c() {
        if (f(this.f22614j)) {
            return;
        }
        this.b.h();
        invalidateSelf();
    }

    public n d() {
        return this.f22610f;
    }

    public void e(Context context) {
        n nVarD = d();
        Context applicationContext = context.getApplicationContext();
        if (nVarD.f22634N == null) {
            C2938j c2938j = new C2938j();
            if (!c2938j.f23936m) {
                c2938j.f23936m = true;
                if (c2938j.b != null) {
                    c2938j.b();
                }
            }
            c2938j.i(C2933e.d(applicationContext.getApplicationContext(), R.raw.focus_lock).f23988a);
            c2938j.u(applicationContext.getResources().getDimensionPixelSize(R.dimen.bwr) / c2938j.getBounds().width());
            nVarD.f22634N = c2938j;
            c2938j.f23928c.addUpdateListener(new V1.q(this, 3));
        }
    }

    public boolean f(Animator animator) {
        return animator != null && animator.isRunning();
    }

    public final void g(float f10) {
        Iterator it = this.f22617m.iterator();
        while (it.hasNext()) {
            ((AbstractC2686c) it.next()).f22344H = f10;
        }
        invalidateSelf();
    }

    public Animator h() {
        w wVar = this.b;
        wVar.f(-12778);
        wVar.j(-12778);
        w wVar2 = this.b;
        wVar2.f22348g = 1.0f;
        wVar2.m(1.417f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new C1581l(this, 1));
        duration.setInterpolator(new Ui.g());
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration2.setInterpolator(new Ui.g());
        duration2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: i5.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f22604a.b.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        duration2.addListener(new e());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(duration, duration2);
        animatorSet.start();
        return animatorSet;
    }

    public final void i() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.176f);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.setRepeatCount(1);
        valueAnimatorOfFloat.addUpdateListener(new C1523j(this, 1));
        valueAnimatorOfFloat.start();
    }

    public final void j() {
        a();
        b();
        if (f(this.f22614j)) {
            this.f22614j.end();
            this.f22614j = null;
        }
        w wVar = this.b;
        int i10 = this.f22608a;
        wVar.f(i10);
        wVar.j(i10);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f22614j = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f22614j.setInterpolator(new c());
        this.f22614j.addListener(new d());
        this.f22614j.start();
    }

    public void k() {
        int i10 = 0;
        Log.d("CameraFocusCommonAnimateDrawable", "startFocusFailAnimation() called E", new Object[0]);
        a();
        if (f(this.f22613i)) {
            this.f22612h = 3;
            return;
        }
        if (f(this.f22609c)) {
            this.f22612h = 4;
            return;
        }
        w wVar = this.b;
        wVar.f22348g = 1.0f;
        wVar.f22354m = 1.0f;
        wVar.m(1.21f);
        wVar.i(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new Ui.g());
        valueAnimatorOfFloat.addUpdateListener(new g(this, i10));
        valueAnimatorOfFloat.start();
        Log.d("CameraFocusCommonAnimateDrawable", "startFocusFailAnimation() called X", new Object[0]);
    }

    public abstract void l(int i10, boolean z4);

    public void m() {
        this.f22612h = -1;
        a();
        b();
        if (f(this.f22613i)) {
            this.f22613i.cancel();
            this.f22613i = null;
        }
        w wVar = this.b;
        int i10 = this.f22608a;
        wVar.f(i10);
        wVar.j(i10);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f22613i = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.f22613i.setInterpolator(new a());
        this.f22613i.addListener(new b());
        this.f22613i.start();
    }
}
