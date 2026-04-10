package l5;

import A.C0542c0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import h5.AbstractC2686c;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends AbstractC2686c {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public float f23779I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public float f23780J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public float f23781K;
    public float L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f23782M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public float f23783N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public RectF f23784O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f23785P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f23786Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f23787R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final float f23788S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public x f23789T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f23790U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f23791V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Paint f23792W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f23793X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public float f23794Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public float f23795Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f23796a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f23797b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f23798c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f23799d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f23800e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f23801f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f23802g0;

    public w(Context context) {
        super(context);
        this.f23779I = 1.0f;
        this.f23780J = 1.0f;
        this.f23781K = 1.0f;
        this.L = 0.65f;
        this.f23782M = 0.65f;
        this.f23783N = 0.65f;
        this.f23788S = 0.32f;
    }

    @Override // h5.AbstractC2686c
    public final void a(Canvas canvas) {
        if (this.f23792W != null) {
            float f10 = this.f22337A * this.f23795Z;
            float f11 = this.f22366y;
            float f12 = this.f22367z;
            this.f23784O.set((f11 - f10) - 1.0f, (f12 - f10) - 1.0f, f11 + f10 + 1.0f, f12 + f10 + 1.0f);
            canvas.drawRoundRect(this.f23784O, f10, f10, this.f23792W);
        }
        boolean z4 = this.b;
        Paint paint = this.f22347f;
        if (!z4) {
            canvas.drawCircle(this.f22366y, this.f22367z, this.f22337A * this.f22354m, paint);
            x xVar = this.f23789T;
            if (xVar == null || !this.f23790U) {
                return;
            }
            xVar.c(canvas);
            return;
        }
        if (this.f23786Q) {
            return;
        }
        if (this.f23785P) {
            canvas.drawCircle(this.f22366y, this.f22367z, this.f22337A * 0.55f, paint);
            return;
        }
        float f13 = this.f22337A * this.f23783N;
        float f14 = this.f22366y;
        float f15 = this.f22367z;
        RectF rectF = this.f23784O;
        rectF.set(f14 - f13, f15 - f13, f14 + f13, f15 + f13);
        RectF rectF2 = this.f23784O;
        float f16 = f13 * this.f23779I;
        canvas.drawRoundRect(rectF2, f16, f16, paint);
    }

    @Override // h5.AbstractC2686c
    public final void c(Context context) {
        Paint paint = this.f22347f;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.f23784O = new RectF();
    }

    @Override // h5.AbstractC2686c
    public final void d() {
        super.d();
        this.b = false;
        this.f23785P = false;
        this.f23786Q = false;
        this.f23787R = false;
        this.f23802g0 = false;
    }

    @Override // h5.AbstractC2686c
    public final void h() {
        super.h();
        int i10 = this.f23801f0;
        this.f23799d0 = i10;
        this.f23800e0 = i10;
        float f10 = this.f23797b0;
        this.f23796a0 = f10;
        this.f23795Z = f10;
        Paint paint = this.f23792W;
        if (paint != null) {
            paint.setAlpha(i10);
        }
    }

    @Override // h5.AbstractC2686c
    public final AbstractC2686c m(float f10) {
        super.m(f10);
        if (this.f23802g0) {
            float f11 = this.f23783N;
            this.L = f11;
            this.f23782M = (f10 / this.f22354m) * f11;
        } else {
            boolean z4 = this.f23787R;
            if (z4) {
                this.L = this.f23783N;
                this.f23782M = this.f22358q;
            } else {
                this.L = this.f23783N;
                this.f23782M = this.f22358q;
            }
            if (z4) {
                this.f23780J = this.f23779I;
                this.f23781K = 0.35f;
            } else {
                this.f23780J = this.f23779I;
                this.f23781K = 1.0f;
            }
        }
        return this;
    }

    @Override // h5.AbstractC2686c
    public final void n(float f10) {
        super.n(f10);
        x xVar = this.f23789T;
        if (xVar != null) {
            xVar.f(f10);
        }
        float f11 = this.f23780J;
        this.f23779I = C0542c0.d(this.f23781K, f11, f10, f11);
        float f12 = this.L;
        this.f23783N = C0542c0.d(this.f23782M, f12, f10, f12);
        float f13 = this.f23796a0;
        this.f23795Z = C0542c0.d(this.f23797b0, f13, f10, f13);
        if (this.f23800e0 != this.f23801f0) {
            int iRound = Math.round(((r1 - r0) * f10) + this.f23799d0);
            this.f23800e0 = iRound;
            Paint paint = this.f23792W;
            if (paint != null) {
                paint.setAlpha(iRound);
            }
        }
    }

    public final void o() {
        this.f23791V = 0;
        x xVar = this.f23789T;
        if (xVar != null) {
            Bitmap bitmap = xVar.b;
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            this.f23789T = null;
        }
    }

    public final void p(float f10, boolean z4) {
        this.f23787R = z4;
        if (f10 <= 0.0f) {
            f10 = this.f22354m;
        }
        float f11 = this.f23788S;
        if (z4) {
            this.L = this.f23783N;
            this.f23782M = f10 * f11;
        } else {
            this.L = this.f23783N;
            this.f23782M = this.f22354m;
        }
        if (z4) {
            this.f23780J = this.f23779I;
            this.f23781K = 0.35f;
        } else {
            this.f23780J = this.f23779I;
            this.f23781K = 1.0f;
        }
    }

    public final void q() {
        this.f23802g0 = false;
        this.f23779I = 1.0f;
        this.f23780J = 1.0f;
        this.f23781K = 1.0f;
        this.L = 0.65f;
        this.f23782M = 0.65f;
        this.f23783N = 0.65f;
    }

    public final void r(float f10, @ColorInt int i10) {
        this.f23793X = i10;
        if (i10 == 0) {
            this.f23792W = null;
            this.f23794Y = 0.0f;
            this.f23795Z = 0.0f;
            this.f23796a0 = 0.0f;
            this.f23797b0 = 0.0f;
            this.f23798c0 = 0;
            this.f23799d0 = 0;
            this.f23800e0 = 0;
            this.f23801f0 = 0;
            return;
        }
        if (this.f23792W == null) {
            Paint paint = new Paint();
            this.f23792W = paint;
            paint.setAntiAlias(true);
            this.f23792W.setStyle(Paint.Style.FILL);
        }
        this.f23794Y = f10;
        this.f23795Z = f10;
        this.f23796a0 = f10;
        this.f23797b0 = f10;
        this.f23792W.setColor(i10);
        this.f23798c0 = 255;
        this.f23799d0 = 255;
        this.f23800e0 = 255;
        this.f23801f0 = 255;
    }

    public final void s(int i10) {
        this.f23799d0 = this.f23800e0;
        this.f23801f0 = i10;
    }

    public final void t(float f10) {
        this.f23796a0 = this.f23795Z;
        this.f23797b0 = f10;
    }

    public final void u(float f10) {
        this.f23802g0 = true;
        this.L = f10;
        this.f23782M = f10;
    }

    public final void v(float f10) {
        this.f23802g0 = true;
        this.f23780J = f10;
        this.f23781K = f10;
    }

    public final void w(float f10) {
        this.L = this.f23783N;
        this.f23782M = f10;
    }
}
