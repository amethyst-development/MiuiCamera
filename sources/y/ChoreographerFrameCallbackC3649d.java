package y;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.material.color.utilities.Contrast;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import m.C2931c;
import m.C2932d;

/* JADX INFO: renamed from: y.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC3649d extends AbstractC3646a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public C2932d f30216j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f30211c = 1.0f;
    public boolean d = false;
    public long e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f30212f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30213g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f30214h = -2.14748365E9f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f30215i = 2.14748365E9f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @VisibleForTesting
    public boolean f30217k = false;

    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    public final float a() {
        C2932d c2932d = this.f30216j;
        if (c2932d == null) {
            return 0.0f;
        }
        float f10 = this.f30212f;
        float f11 = c2932d.f23913k;
        return (f10 - f11) / (c2932d.f23914l - f11);
    }

    public final float b() {
        C2932d c2932d = this.f30216j;
        if (c2932d == null) {
            return 0.0f;
        }
        float f10 = this.f30215i;
        return f10 == 2.14748365E9f ? c2932d.f23914l : f10;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public final void cancel() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        g(true);
    }

    public final float d() {
        C2932d c2932d = this.f30216j;
        if (c2932d == null) {
            return 0.0f;
        }
        float f10 = this.f30214h;
        return f10 == -2.14748365E9f ? c2932d.f23913k : f10;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        boolean z4 = false;
        if (this.f30217k) {
            g(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        C2932d c2932d = this.f30216j;
        if (c2932d == null || !this.f30217k) {
            return;
        }
        float fAbs = (this.e != 0 ? j10 - r2 : 0L) / ((1.0E9f / c2932d.f23915m) / Math.abs(this.f30211c));
        float f10 = this.f30212f;
        if (e()) {
            fAbs = -fAbs;
        }
        float f11 = f10 + fAbs;
        this.f30212f = f11;
        float fD = d();
        float fB = b();
        PointF pointF = f.f30219a;
        if (f11 >= fD && f11 <= fB) {
            z4 = true;
        }
        this.f30212f = f.b(this.f30212f, d(), b());
        this.e = j10;
        Iterator it = this.f30208a.iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
        if (!z4) {
            int repeatCount = getRepeatCount();
            CopyOnWriteArraySet copyOnWriteArraySet = this.b;
            if (repeatCount == -1 || this.f30213g < getRepeatCount()) {
                Iterator it2 = copyOnWriteArraySet.iterator();
                while (it2.hasNext()) {
                    ((Animator.AnimatorListener) it2.next()).onAnimationRepeat(this);
                }
                this.f30213g++;
                if (getRepeatMode() == 2) {
                    this.d = !this.d;
                    this.f30211c = -this.f30211c;
                } else {
                    this.f30212f = e() ? b() : d();
                }
                this.e = j10;
            } else {
                this.f30212f = this.f30211c < 0.0f ? d() : b();
                g(true);
                boolean zE = e();
                Iterator it3 = copyOnWriteArraySet.iterator();
                while (it3.hasNext()) {
                    ((Animator.AnimatorListener) it3.next()).onAnimationEnd(this, zE);
                }
            }
        }
        if (this.f30216j != null) {
            float f12 = this.f30212f;
            if (f12 < this.f30214h || f12 > this.f30215i) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f30214h), Float.valueOf(this.f30215i), Float.valueOf(this.f30212f)));
            }
        }
        C2931c.a();
    }

    public final boolean e() {
        return this.f30211c < 0.0f;
    }

    @MainThread
    public final void g(boolean z4) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z4) {
            this.f30217k = false;
        }
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    public final float getAnimatedFraction() {
        float fD;
        float fB;
        float fD2;
        if (this.f30216j == null) {
            return 0.0f;
        }
        if (e()) {
            fD = b() - this.f30212f;
            fB = b();
            fD2 = d();
        } else {
            fD = this.f30212f - d();
            fB = b();
            fD2 = d();
        }
        return fD / (fB - fD2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(a());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        C2932d c2932d = this.f30216j;
        if (c2932d == null) {
            return 0L;
        }
        return (long) c2932d.b();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.f30217k;
    }

    public final void k(float f10) {
        if (this.f30212f == f10) {
            return;
        }
        this.f30212f = f.b(f10, d(), b());
        this.e = 0L;
        Iterator it = this.f30208a.iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
    }

    public final void l(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException("minFrame (" + f10 + ") must be <= maxFrame (" + f11 + ")");
        }
        C2932d c2932d = this.f30216j;
        float f12 = c2932d == null ? -3.4028235E38f : c2932d.f23913k;
        float f13 = c2932d == null ? Float.MAX_VALUE : c2932d.f23914l;
        this.f30214h = f.b(f10, f12, f13);
        this.f30215i = f.b(f11, f12, f13);
        k((int) f.b(this.f30212f, f10, f11));
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 == 2 || !this.d) {
            return;
        }
        this.d = false;
        this.f30211c = -this.f30211c;
    }
}
