package l5;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import androidx.core.view.ViewCompat;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import f0.v0;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class G extends C2882b {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public r f23640Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public r f23641a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public r f23642b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public C f23643c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public ValueAnimator f23644d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ValueAnimator f23645e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f23646f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f23647g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ValueAnimator f23648h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f23649i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f23650j0;

    public class a extends Ui.g {
        public a() {
        }

        @Override // Ui.g, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            G g2 = G.this;
            g2.f23657c.n(interpolation);
            g2.d.n(interpolation);
            g2.f23658f.n(interpolation);
            g2.invalidateSelf();
            return interpolation;
        }
    }

    public final void A(boolean z4, boolean z7) {
        ValueAnimator valueAnimator = this.f23648h0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f23648h0.cancel();
        }
        if (this.f23650j0) {
            float f10 = z4 ? 0.4f : 1.0f;
            this.f23657c.i((int) (r3.f22350i * f10));
            this.d.i((int) (r3.f22350i * f10));
            this.f23658f.i((int) (r3.f22350i * f10));
            if (z7) {
                this.f23657c.h();
                this.f23658f.h();
                this.f23658f.h();
                return;
            }
        } else {
            int i10 = z4 ? 102 : 255;
            this.f23649i0 = i10;
            this.f23658f.i(i10);
            if (z7) {
                this.f23658f.h();
                return;
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f23648h0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new a());
        this.f23648h0.setDuration(300L).start();
    }

    public final void B(long j10) {
        ValueAnimator valueAnimator = this.f23644d0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f23644d0.cancel();
            this.f23644d0 = null;
        }
        if (this.f23650j0) {
            r rVar = this.f23657c;
            rVar.k(rVar.f22349h);
            w wVar = this.d;
            if (wVar.f23787R) {
                wVar.m(0.21f);
            } else {
                wVar.m(wVar.f22348g);
            }
            w wVar2 = this.d;
            wVar2.t(wVar2.f23794Y);
        } else {
            r rVar2 = this.f23657c;
            rVar2.m(rVar2.f22348g);
            r rVar3 = this.f23657c;
            rVar3.k(rVar3.f22349h);
            w wVar3 = this.d;
            wVar3.m(wVar3.f22348g);
            w wVar4 = this.d;
            wVar4.t(wVar4.f23794Y);
            p pVar = this.f23658f;
            if (pVar.f22356o != 0) {
                pVar.m(pVar.f22348g);
            }
            r rVar4 = this.f23640Z;
            rVar4.m(rVar4.f22348g);
            rVar4.k(rVar4.f22349h);
            r rVar5 = this.f23641a0;
            rVar5.m(rVar5.f22348g);
            rVar5.k(rVar5.f22349h);
            r rVar6 = this.f23642b0;
            rVar6.m(rVar6.f22348g);
            rVar6.k(rVar6.f22349h);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f23645e0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setStartDelay(j10);
        this.f23645e0.setDuration(this.f23646f0 ? 50L : 400L);
        this.f23645e0.setInterpolator(new F(this));
        this.f23645e0.setupEndValues();
        this.f23645e0.start();
        invalidateSelf();
    }

    public final void C(float f10, boolean z4) {
        r rVar = this.f23657c;
        rVar.m(rVar.f22348g * f10);
        w wVar = this.d;
        wVar.m(wVar.f22348g * f10);
        w wVar2 = this.d;
        wVar2.t(wVar2.f23794Y * f10);
        p pVar = this.f23658f;
        pVar.m(pVar.f22348g * f10);
        C c6 = this.f23661i;
        c6.m(c6.f22348g * f10);
        if (z4) {
            this.f23657c.h();
            this.d.h();
            this.f23658f.h();
            c6.h();
            invalidateSelf();
        }
    }

    @Override // l5.C2882b, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        canvas.save();
        this.f23658f.b(canvas);
        canvas.restore();
        canvas.save();
        float f10 = this.f23656a;
        y yVar = this.e;
        canvas.rotate(f10, yVar.f22366y, yVar.f22367z);
        yVar.b(canvas);
        canvas.restore();
        canvas.save();
        this.f23657c.b(canvas);
        canvas.restore();
        canvas.save();
        this.d.b(canvas);
        canvas.restore();
        canvas.save();
        this.f23640Z.b(canvas);
        canvas.restore();
        canvas.save();
        this.f23641a0.b(canvas);
        canvas.restore();
        canvas.save();
        this.f23642b0.b(canvas);
        canvas.restore();
        canvas.save();
        this.f23643c0.b(canvas);
        canvas.restore();
    }

    @Override // l5.C2882b
    public final void h() {
        Log.d("SuspendShutterAnimateDrawable", "hideStickyPaint", new Object[0]);
        this.f23643c0.e = 8;
        invalidateSelf();
    }

    @Override // l5.C2882b
    public final void i(v0 v0Var) {
        b();
        int i10 = Y.c.f10229c.f10230a;
        if (L.a(v0Var.f21978a)) {
            int i11 = i10 == 1 ? 3355443 : -1;
            this.f23662j = 0.625f;
            if (this.f23650j0) {
                this.f23657c.l(0.71f, C3294f.b(2.2f), i11, 255);
                this.d.r(0.735f, 0);
                this.d.l(this.f23662j, 15.0f, i11, 255);
                this.d.w(this.f23662j);
                p pVar = this.f23658f;
                pVar.e = 0;
                pVar.l(0.75f, 3.0f, ViewCompat.MEASURED_STATE_MASK, 25);
                float fB = C3294f.b(1.0f);
                y yVar = this.e;
                yVar.l(0.735f, fB, -1, 0);
                yVar.p();
            } else {
                this.d.q();
                this.f23657c.l(0.71f, 2.0f, ViewCompat.MEASURED_STATE_MASK, 25);
                this.d.i(0);
                this.f23658f.l(0.71f, 3.0f, i11, this.f23649i0);
                float f10 = this.f23662j;
                C c6 = this.f23643c0;
                c6.l(f10, 3.0f, i11, 255);
                c6.e = 8;
            }
        } else if (L.a(v0Var.f21978a)) {
            return;
        }
        this.f23647g0 = this.f23657c.f22348g;
    }

    @Override // l5.C2882b
    public final void j(v0 v0Var) {
        i(v0Var);
        this.f23657c.h();
        this.d.h();
        this.f23658f.h();
        this.f23640Z.h();
        this.f23641a0.h();
        this.f23642b0.h();
        this.f23643c0.h();
    }

    @Override // l5.C2882b
    public final void o(float f10, int i10, int i11) {
        C c6 = this.f23643c0;
        c6.f23628M = i10;
        c6.f23629N = i11;
        c6.f23630O = f10;
        c6.h();
        c6.p();
        invalidateSelf();
    }

    @Override // l5.C2882b
    public final void p() {
        Log.d("SuspendShutterAnimateDrawable", "showStickyPaint", new Object[0]);
        C c6 = this.f23643c0;
        if (c6.e != 0) {
            c6.f23625I = null;
            c6.f23626J = null;
            c6.f23636U = true;
            c6.e = 0;
            invalidateSelf();
        }
    }
}
