package i5;

import A.C0542c0;
import A.X;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.core.view.ViewCompat;
import com.android.camera.R;
import h5.AbstractC2686c;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends AbstractC2686c {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final int f22639Z = C3294f.b(25.0f);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int f22640a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int f22641b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int f22642c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int f22643d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int f22644e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final int f22645f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final int f22646g0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public float f22647I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public float f22648J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final int f22649K;
    public final int L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Paint f22650M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public Paint f22651N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public Paint f22652O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f22653P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f22654Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f22655R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public Rect f22656S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public ValueAnimator f22657T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f22658U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f22659V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public RectF f22660W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final int f22661X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public ValueAnimator f22662Y;

    static {
        int iB = C3294f.b(24.73f);
        f22640a0 = iB;
        f22641b0 = iB / 2;
        f22642c0 = C3294f.b(24.0f);
        f22643d0 = C3294f.b(4.36f);
        f22644e0 = C3294f.b(1.46f);
        f22645f0 = C3294f.b(2.55f);
        f22646g0 = C3294f.b(1.82f);
    }

    public r(Context context) {
        super(context);
        this.f22653P = true;
        this.f22655R = false;
        this.f22657T = null;
        this.f22658U = 127;
        this.f22659V = 0;
        this.f22649K = C3294f.b(C3294f.w() ? 88.24f : 110.3f);
        this.L = C3294f.b(2.0f);
        this.f22661X = X.f(R.dimen.bwp) - C3294f.b(0.665f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0170  */
    @Override // h5.AbstractC2686c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas) {
        int i10;
        canvas.rotate(this.f22344H, this.f22366y, this.f22367z);
        boolean z4 = true;
        float f10 = f22640a0 >> 1;
        Rect rect = this.f22656S;
        int i11 = this.f22661X;
        int i12 = f22642c0;
        if (rect != null) {
            int iWidth = rect.width();
            int iHeight = this.f22656S.height();
            int i13 = this.f22654Q;
            int i14 = (i13 / 90) % 2;
            int i15 = f22639Z;
            if (i14 != 0) {
                z4 = i13 == 90 ? false : false;
            } else if ((r8 = this.f22655R)) {
                boolean z7 = false;
                if (i13 != 0) {
                    z4 = z7;
                } else if (z7) {
                }
            } else {
                boolean z72 = false;
                if (i13 != 0) {
                }
            }
        }
        float f11 = (z4 ? (this.f22366y - i11) - i12 : (this.f22366y + i11) + i12) - f10;
        this.f22651N.setAlpha(this.f22659V);
        float f12 = (this.f22367z - this.f22648J) + this.f22647I;
        canvas.save();
        float f13 = f11 + f10;
        canvas.translate(f13, f12);
        this.f22650M.setColor(this.f22355n);
        this.f22650M.setAlpha(this.f22356o);
        float f14 = f22643d0 * this.f22354m;
        for (int i16 = 0; i16 < 8; i16++) {
            if (i16 > 0) {
                canvas.rotate(45);
            }
            float f15 = -(f22646g0 + f14);
            this.f22660W.set((-r3) / 2.0f, f15 - f22645f0, f22644e0 / 2.0f, f15);
            canvas.drawRoundRect(this.f22660W, 1.0f, 1.0f, this.f22650M);
            float f16 = -1;
            this.f22660W.inset(f16, f16);
            canvas.drawRoundRect(this.f22660W, 2.0f, 2.0f, this.f22652O);
        }
        canvas.drawCircle(0.0f, 0.0f, f14, this.f22650M);
        canvas.drawCircle(0.0f, 0.0f, f14 + 1.0f, this.f22652O);
        canvas.restore();
        float f17 = this.f22649K / 2.0f;
        float f18 = this.f22367z - f17;
        float fB = C3294f.b(1.46f);
        this.f22651N.setAlpha(this.f22659V);
        boolean z10 = this.f22653P;
        int i17 = this.L;
        int i18 = f22641b0;
        if (z10) {
            float f19 = f12 - i18;
            float f20 = i17;
            if (f19 - f18 > f20) {
                float f21 = f19 - f20;
                float f22 = fB / 2.0f;
                i10 = i18;
                canvas.drawRect((f13 - f22) - 1.0f, f18 - 1.0f, f22 + f13 + 1.0f, f21 + 1.0f, this.f22651N);
                this.f22650M.setColor(this.f22355n);
                this.f22650M.setAlpha(this.f22658U);
                this.f22650M.setStrokeWidth(fB);
                canvas.drawLine(f13, f18, f13, f21, this.f22650M);
            } else {
                i10 = i18;
            }
        }
        if (this.f22653P) {
            float f23 = f17 + this.f22367z;
            float f24 = i17;
            float f25 = f12 + i10;
            if (f23 - f24 > f25) {
                float f26 = f25 + f24;
                float f27 = fB / 2.0f;
                canvas.drawRect((f13 - f27) - 1.0f, f26 - 1.0f, f27 + f13 + 1.0f, f23 + 1.0f, this.f22651N);
                this.f22650M.setColor(this.f22355n);
                this.f22650M.setAlpha(this.f22658U);
                this.f22650M.setStrokeWidth(fB);
                canvas.drawLine(f13, f26, f13, f23, this.f22650M);
            }
        }
    }

    @Override // h5.AbstractC2686c
    public final void c(Context context) {
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.f22347f;
        paint.setStyle(style);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f22650M = paint2;
        paint2.setAntiAlias(true);
        this.f22650M.setStyle(style);
        this.f22650M.setColor(Color.argb(102, 255, 255, 255));
        Paint paint3 = new Paint();
        this.f22651N = paint3;
        paint3.setAntiAlias(true);
        this.f22651N.setStyle(Paint.Style.STROKE);
        this.f22651N.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.f22651N.setStrokeWidth(2.0f);
        Paint paint4 = new Paint(this.f22651N);
        this.f22652O = paint4;
        paint4.setAlpha(39);
        this.f22660W = new RectF();
    }

    @Override // h5.AbstractC2686c
    public final void n(float f10) {
        super.n(f10);
        this.f22648J = 0.0f - (f10 * 0.0f);
    }

    public final void o(final Drawable drawable, boolean z4) {
        boolean z7 = this.f22653P;
        if (z7 == z4) {
            this.f22658U = z7 ? 127 : 0;
            return;
        }
        if (z4) {
            this.f22653P = true;
            if (this.f22662Y == null) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 127);
                this.f22662Y = valueAnimatorOfInt;
                valueAnimatorOfInt.setDuration(300L);
                this.f22662Y.setInterpolator(new Ui.f());
                this.f22662Y.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: i5.p
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        r rVar = this.f22637a;
                        rVar.getClass();
                        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        rVar.f22658U = iIntValue;
                        rVar.f22659V = (int) ((iIntValue / 127.0f) * 33.0f);
                        drawable.invalidateSelf();
                    }
                });
            }
            if (this.f22662Y.isRunning()) {
                return;
            }
            this.f22662Y.start();
            return;
        }
        if (this.f22657T == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f22657T = valueAnimator;
            valueAnimator.setIntValues(127, 0);
            this.f22657T.setDuration(200L);
            C0542c0.p(this.f22657T);
            this.f22657T.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: i5.o
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    r rVar = this.f22636a;
                    rVar.getClass();
                    int iIntValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                    rVar.f22658U = iIntValue;
                    rVar.f22659V = (int) ((iIntValue / 127.0f) * 33.0f);
                    drawable.invalidateSelf();
                }
            });
            this.f22657T.addListener(new q(this));
        }
        if (this.f22657T.isRunning()) {
            return;
        }
        this.f22657T.start();
    }
}
