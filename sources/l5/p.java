package l5;

import A.C0542c0;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import androidx.annotation.IntRange;
import com.android.camera.R;
import com.android.camera.module.LongExposureModule;
import com.android.camera2.compat.theme.MiThemeCompat;
import g6.C2634a;
import h5.AbstractC2686c;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends AbstractC2686c {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public RectF f23709I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public RectF f23710J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public RectF f23711K;
    public RectF L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Matrix f23712M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public Paint f23713N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public float f23714O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final Paint f23715P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f23716Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final Rect f23717R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f23718S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f23719T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f23720U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f23721V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f23722W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f23723X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final int f23724Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final int f23725Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f23726a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f23727b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f23728c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Paint f23729d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f23730e0;

    public p(Context context) {
        super(context);
        this.f23727b0 = 1.0f;
        this.f23730e0 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.h_v, new int[]{android.R.attr.textSize, android.R.attr.textColor});
        int color = typedArrayObtainStyledAttributes.getColor(typedArrayObtainStyledAttributes.getIndex(1), -1);
        this.f23725Z = color;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(typedArrayObtainStyledAttributes.getIndex(0), 0);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f23715P = paint;
        paint.setColor(color);
        paint.setStyle(Paint.Style.FILL);
        C2634a.e(paint, MiThemeCompat.getImpl().getOperationCommon().getCustomFont(), LongExposureModule.NEXT_UPDATE_DELAY);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dwk);
        this.f23724Y = dimensionPixelSize;
        paint.setTextSize(dimensionPixelSize);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setAntiAlias(true);
        paint.setAlpha(255);
        this.f23717R = new Rect();
    }

    @Override // h5.AbstractC2686c
    public final void a(Canvas canvas) {
        float f10 = this.f22337A * this.f22354m;
        float f11 = this.f22366y;
        RectF rectF = this.L;
        float f12 = (f11 - f10) - rectF.left;
        float f13 = f11 + f10 + rectF.right;
        float f14 = this.f22367z;
        float f15 = (f14 - f10) - rectF.top;
        float f16 = f14 + f10 + rectF.bottom;
        this.f23709I.set(f12, f15, f13, f16);
        if (this.f23729d0 != null) {
            float f17 = 1;
            this.f23709I.set(f12 - f17, f15 - f17, f13 + f17, f17 + f16);
            canvas.drawRoundRect(this.f23709I, f10, f10, this.f23729d0);
        }
        canvas.drawRoundRect(this.f23709I, f10, f10, this.f22347f);
        if (this.b) {
            boolean z4 = this.f22346c;
            float f18 = (z4 ? 0.0f : this.f22345a) - 90.0f;
            float fMax = Math.max(0.0f, z4 ? this.f22345a : 360.0f - this.f22345a);
            if (this.f23729d0 != null) {
                float f19 = -((int) (this.f23713N.getStrokeWidth() + 1.0f));
                this.f23709I.set(f12 - f19, f15 - f19, f13 + f19, f19 + f16);
                canvas.drawRoundRect(this.f23709I, f10, f10, this.f23729d0);
            }
            RectF rectF2 = this.f23710J;
            float f20 = this.f23714O;
            rectF2.set((f20 / 2.0f) + f12, (f20 / 2.0f) + f15, f13 - (f20 / 2.0f), f16 - (f20 / 2.0f));
            canvas.drawArc(this.f23710J, f18, fMax, false, this.f23713N);
        }
        if (TextUtils.isEmpty(this.f23716Q)) {
            return;
        }
        Paint paint = this.f23715P;
        paint.setColor(this.f23725Z);
        paint.setAlpha(this.f23719T);
        paint.setTextSize(this.f23724Y * this.f23727b0);
        String str = this.f23716Q;
        paint.getTextBounds(str, 0, str.length(), this.f23717R);
        canvas.drawText(this.f23716Q, this.f22366y - (paint.measureText(this.f23716Q) / 2.0f), this.f22367z + (r5.height() / 2), paint);
    }

    @Override // h5.AbstractC2686c
    public final void c(Context context) {
        this.f22347f.setAntiAlias(true);
        this.f22347f.setStyle(Paint.Style.FILL);
        this.f23709I = new RectF();
        this.f23710J = new RectF();
        this.f23711K = new RectF();
        this.L = new RectF();
        this.f23712M = new Matrix();
        Paint paint = new Paint();
        this.f23713N = paint;
        paint.setAntiAlias(true);
        float fB = C3294f.b(4.0f);
        this.f23714O = fB;
        this.f23713N.setStrokeWidth(fB);
        this.f23713N.setStyle(Paint.Style.STROKE);
        this.f23713N.setColor(Y.d.f10231c.a(R.color.menu_text_normal, this.f23730e0));
        this.f23713N.setAlpha(255);
        this.f23723X = 255;
    }

    @Override // h5.AbstractC2686c
    public final void h() {
        super.h();
        this.f23713N.setColor(Y.d.f10231c.a(R.color.menu_text_normal, this.f23730e0));
        int i10 = this.f23720U;
        this.f23718S = i10;
        this.f23719T = i10;
        float f10 = this.f23728c0;
        this.f23726a0 = f10;
        this.f23727b0 = f10;
        int i11 = this.f23723X;
        this.f23721V = i11;
        this.f23722W = i11;
    }

    @Override // h5.AbstractC2686c
    public final void n(float f10) {
        super.n(f10);
        this.f23719T = (int) (((this.f23720U - r0) * f10) + this.f23718S);
        float f11 = this.f23726a0;
        this.f23727b0 = C0542c0.d(this.f23728c0, f11, f10, f11);
        int i10 = (int) (((this.f23723X - r0) * f10) + this.f23721V);
        this.f23722W = i10;
        this.f23713N.setAlpha(i10);
    }

    public final void o(int i10) {
        if (this.f23729d0 == null) {
            Paint paint = new Paint();
            this.f23729d0 = paint;
            paint.setAntiAlias(true);
            this.f23729d0.setStyle(Paint.Style.STROKE);
            this.f23729d0.setStrokeWidth(2.0f);
        }
        this.f23729d0.setColor(i10);
    }

    public final void p(int i10) {
        this.f23722W = i10;
        this.f23713N.setAlpha(i10);
    }

    public final void q(float f10) {
        this.f23714O = f10;
        this.f23713N.setStrokeWidth(f10);
    }

    public final void r(int i10) {
        this.f23721V = this.f23722W;
        this.f23723X = i10;
    }

    public final void s(@IntRange(from = 0, to = 100) int i10) {
        this.f22345a = Math.round((i10 / 100.0f) * 360.0f);
    }
}
