package i5;

import A.C0542c0;
import A.X;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import com.android.camera.R;
import com.android.camera.ui.C1583n;
import h5.AbstractC2686c;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends AbstractC2686c {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final int f22669Y = C3294f.b(25.0f);

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final int f22670Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int f22671a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int f22672b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int f22673c0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public float f22674I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public float f22675J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final int f22676K;
    public final int L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Paint f22677M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public Paint f22678N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f22679O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f22680P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f22681Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public Rect f22682R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public ValueAnimator f22683S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f22684T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f22685U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final VectorDrawable f22686V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final int f22687W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public ValueAnimator f22688X;

    static {
        int iB = C3294f.b(24.73f);
        f22670Z = iB;
        f22671a0 = iB / 2;
        f22672b0 = C3294f.b(24.0f);
        f22673c0 = C3294f.b(12.37f);
    }

    public v(Context context) {
        super(context);
        this.f22679O = true;
        this.f22681Q = false;
        this.f22683S = null;
        this.f22684T = 127;
        this.f22685U = 0;
        this.f22676K = C3294f.b(C3294f.w() ? 88.24f : 110.3f);
        this.f22687W = X.f(R.dimen.bwp) - C3294f.b(0.665f);
        this.L = C3294f.b(2.0f);
        this.f22686V = (VectorDrawable) AppCompatResources.getDrawable(context, R.drawable.ic_vector_focus_flower);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    @Override // h5.AbstractC2686c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas) {
        canvas.rotate(this.f22344H + 90.0f, this.f22366y, this.f22367z);
        boolean z4 = true;
        float f10 = f22670Z >> 1;
        Rect rect = this.f22682R;
        int i10 = this.f22687W;
        int i11 = f22672b0;
        boolean z7 = false;
        if (rect != null) {
            int iWidth = rect.width();
            int iHeight = this.f22682R.height();
            int i12 = this.f22680P;
            int i13 = (i12 / 90) % 2;
            int i14 = f22669Y;
            if (i13 == 0) {
                boolean z10 = this.f22681Q;
                boolean z11 = !(z10 && i12 == 0) && (z10 || i12 != 180) ? ((((float) iHeight) - this.f22367z) - ((float) i10)) - ((float) i11) < ((float) i14) : (this.f22367z - ((float) i10)) - ((float) i11) >= ((float) i14);
                if (i12 == 0) {
                    z4 = z11;
                } else if (z11) {
                    z4 = false;
                }
                z7 = z4;
            } else if (i12 == 90) {
                if ((this.f22366y - i10) - i11 >= i14) {
                }
                z7 = z4;
            } else if (i12 == 270) {
                if (((iWidth - this.f22366y) - i10) - i11 >= i14) {
                }
                z7 = z4;
            }
        }
        float f11 = (z7 ? (this.f22366y - i10) - i11 : (this.f22366y + i10) + i11) - f10;
        this.f22678N.setAlpha(this.f22685U);
        float f12 = (this.f22367z - this.f22675J) + this.f22674I;
        canvas.save();
        float f13 = f11 + f10;
        canvas.translate(f13, f12);
        canvas.rotate(270.0f);
        int i15 = (int) (f22673c0 * this.f22354m);
        int i16 = -i15;
        VectorDrawable vectorDrawable = this.f22686V;
        vectorDrawable.setBounds(i16, i16, i15, i15);
        vectorDrawable.draw(canvas);
        canvas.restore();
        float f14 = this.f22676K / 2.0f;
        float f15 = this.f22367z - f14;
        float fB = C3294f.b(1.46f);
        this.f22678N.setAlpha(this.f22685U);
        boolean z12 = this.f22679O;
        int i17 = this.L;
        int i18 = f22671a0;
        if (z12) {
            float f16 = f12 - i18;
            float f17 = i17;
            if (f16 - f15 > f17) {
                float f18 = f16 - f17;
                float f19 = fB / 2.0f;
                canvas.drawRect((f13 - f19) - 1.0f, f15 - 1.0f, f19 + f13 + 1.0f, f18 + 1.0f, this.f22678N);
                this.f22677M.setColor(this.f22355n);
                this.f22677M.setAlpha(this.f22684T);
                this.f22677M.setStrokeWidth(fB);
                canvas.drawLine(f13, f15, f13, f18, this.f22677M);
            }
        }
        if (this.f22679O) {
            float f20 = f14 + this.f22367z;
            float f21 = i17;
            float f22 = f12 + i18;
            if (f20 - f21 > f22) {
                float f23 = f22 + f21;
                float f24 = fB / 2.0f;
                canvas.drawRect((f13 - f24) - 1.0f, f23 - 1.0f, f24 + f13 + 1.0f, f20 + 1.0f, this.f22678N);
                this.f22677M.setColor(this.f22355n);
                this.f22677M.setAlpha(this.f22684T);
                this.f22677M.setStrokeWidth(fB);
                canvas.drawLine(f13, f23, f13, f20, this.f22677M);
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
        this.f22677M = paint2;
        paint2.setAntiAlias(true);
        this.f22677M.setStyle(style);
        this.f22677M.setColor(Color.argb(102, 255, 255, 255));
        Paint paint3 = new Paint();
        this.f22678N = paint3;
        paint3.setAntiAlias(true);
        this.f22678N.setStyle(Paint.Style.STROKE);
        this.f22678N.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.f22678N.setStrokeWidth(2.0f);
    }

    @Override // h5.AbstractC2686c
    public final void n(float f10) {
        super.n(f10);
        this.f22675J = 0.0f - (f10 * 0.0f);
    }

    public final void o(final Drawable drawable, boolean z4) {
        boolean z7 = this.f22679O;
        if (z7 == z4) {
            this.f22684T = z7 ? 127 : 0;
            return;
        }
        if (z4) {
            this.f22679O = true;
            if (this.f22688X == null) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 127);
                this.f22688X = valueAnimatorOfInt;
                valueAnimatorOfInt.setDuration(300L);
                this.f22688X.setInterpolator(new Ui.f());
                this.f22688X.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: i5.t
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        v vVar = this.f22667a;
                        vVar.getClass();
                        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        vVar.f22684T = iIntValue;
                        vVar.f22685U = (int) ((iIntValue / 127.0f) * 33.0f);
                        drawable.invalidateSelf();
                    }
                });
            }
            if (this.f22688X.isRunning()) {
                return;
            }
            this.f22688X.start();
            return;
        }
        if (this.f22683S == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f22683S = valueAnimator;
            valueAnimator.setIntValues(127, 0);
            this.f22683S.setDuration(200L);
            C0542c0.p(this.f22683S);
            this.f22683S.addUpdateListener(new C1583n(1, this, drawable));
            this.f22683S.addListener(new u(this));
        }
        if (this.f22683S.isRunning()) {
            return;
        }
        this.f22683S.start();
    }
}
