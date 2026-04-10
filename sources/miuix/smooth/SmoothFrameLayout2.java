package miuix.smooth;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class SmoothFrameLayout2 extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f26488a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f26489c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f26490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f26491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f26493i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SmoothFrameLayout2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setSmoothCornerEnable(boolean z4) {
        c.b(this, z4);
    }

    public final void a(Canvas canvas) {
        Path path = this.f26490f;
        path.reset();
        float f10 = this.d * 0.5f;
        float[] fArr = this.f26491g;
        RectF rectF = this.f26488a;
        if (fArr == null) {
            float f11 = rectF.left + f10;
            float f12 = rectF.top + f10;
            float f13 = rectF.right - f10;
            float f14 = rectF.bottom - f10;
            float f15 = this.b - f10;
            path.addRoundRect(f11, f12, f13, f14, f15, f15, Path.Direction.CW);
        } else {
            float[] fArr2 = (float[]) fArr.clone();
            float[] fArr3 = this.f26491g;
            fArr2[0] = fArr3[0] - f10;
            fArr2[1] = fArr3[1] - f10;
            fArr2[2] = fArr3[2] - f10;
            fArr2[3] = fArr3[3] - f10;
            path.addRoundRect(rectF.left + f10, rectF.top + f10, rectF.right - f10, rectF.bottom - f10, fArr2, Path.Direction.CW);
        }
        canvas.clipPath(path);
    }

    public final void b(Canvas canvas) {
        Path path = this.f26490f;
        path.reset();
        float f10 = this.d * 0.5f;
        float[] fArr = this.f26491g;
        RectF rectF = this.f26488a;
        if (fArr == null) {
            float f11 = rectF.left + f10;
            float f12 = rectF.top + f10;
            float f13 = rectF.right - f10;
            float f14 = rectF.bottom - f10;
            float f15 = this.b + f10;
            path.addRoundRect(f11, f12, f13, f14, f15, f15, Path.Direction.CW);
        } else {
            float[] fArr2 = (float[]) fArr.clone();
            float[] fArr3 = this.f26491g;
            fArr2[0] = fArr3[0] + f10;
            fArr2[1] = fArr3[1] + f10;
            fArr2[2] = fArr3[2] + f10;
            fArr2[3] = fArr3[3] + f10;
            path.addRoundRect(rectF.left + f10, rectF.top + f10, rectF.right - f10, rectF.bottom - f10, fArr2, Path.Direction.CW);
        }
        canvas.drawPath(path, this.f26489c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int iSave = canvas.save();
        if (!this.f26493i) {
            Path path = this.f26490f;
            path.reset();
            float[] fArr = this.f26491g;
            RectF rectF = this.f26488a;
            if (fArr == null) {
                float f10 = this.b;
                path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
            } else {
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
            }
            canvas.clipPath(path);
        }
        if (this.d > 0) {
            int iSave2 = canvas.save();
            a(canvas);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave2);
        } else {
            super.dispatchDraw(canvas);
        }
        if (!this.f26493i && this.d > 0) {
            b(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int iSave = canvas.save();
        Path path = this.f26490f;
        path.reset();
        float[] fArr = this.f26491g;
        RectF rectF = this.f26488a;
        if (fArr == null) {
            float f10 = this.b;
            path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
        } else {
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
        }
        canvas.clipPath(path);
        this.f26493i = true;
        if (this.d > 0) {
            int iSave2 = canvas.save();
            a(canvas);
            super.draw(canvas);
            canvas.restoreToCount(iSave2);
        } else {
            super.draw(canvas);
        }
        if (this.d > 0) {
            b(canvas);
        }
        this.f26493i = false;
        canvas.restoreToCount(iSave);
    }

    public float[] getCornerRadii() {
        return (float[]) this.f26491g.clone();
    }

    public float getCornerRadius() {
        return this.b;
    }

    public int getStrokeColor() {
        return this.e;
    }

    public int getStrokeWidth() {
        return this.d;
    }

    public boolean getUseSmooth() {
        return this.f26492h;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f26488a.set(0.0f, 0.0f, i10, i11);
    }

    public void setCornerRadii(float[] fArr) {
        this.f26491g = fArr;
        invalidateOutline();
        invalidate();
    }

    public void setCornerRadius(float f10) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        this.b = f10;
        this.f26491g = null;
        invalidateOutline();
        invalidate();
    }

    public void setStrokeColor(int i10) {
        this.e = i10;
        invalidateOutline();
        invalidate();
    }

    public void setStrokeWidth(int i10) {
        this.d = i10;
        invalidateOutline();
        invalidate();
    }

    public void setUseSmooth(boolean z4) {
        this.f26492h = z4;
        setSmoothCornerEnable(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public SmoothFrameLayout2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f26488a = new RectF();
        this.f26490f = new Path();
        this.f26493i = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.MiuixSmoothFrameLayout2);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.MiuixSmoothFrameLayout2_android_radius, 0);
        int i11 = a.MiuixSmoothFrameLayout2_android_topLeftRadius;
        if (typedArrayObtainStyledAttributes.hasValue(i11) || typedArrayObtainStyledAttributes.hasValue(a.MiuixSmoothFrameLayout2_android_topRightRadius) || typedArrayObtainStyledAttributes.hasValue(a.MiuixSmoothFrameLayout2_android_bottomRightRadius) || typedArrayObtainStyledAttributes.hasValue(a.MiuixSmoothFrameLayout2_android_bottomLeftRadius)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i11, 0);
            float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.MiuixSmoothFrameLayout2_android_topRightRadius, 0);
            float dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.MiuixSmoothFrameLayout2_android_bottomRightRadius, 0);
            float dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.MiuixSmoothFrameLayout2_android_bottomLeftRadius, 0);
            setCornerRadii(new float[]{dimensionPixelSize, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize4, dimensionPixelSize4});
        }
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.MiuixSmoothFrameLayout2_miuix_strokeWidth, 0);
        this.e = typedArrayObtainStyledAttributes.getColor(a.MiuixSmoothFrameLayout2_miuix_strokeColor, 0);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(a.MiuixSmoothContainerDrawable2_miuix_useSmooth, true);
        this.f26492h = z4;
        boolean z7 = c.f26496a;
        if (z4) {
            setSmoothCornerEnable(true);
        }
        typedArrayObtainStyledAttributes.recycle();
        new Paint().setFlags(1);
        Paint paint = new Paint();
        this.f26489c = paint;
        paint.setFlags(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.d);
        paint.setColor(this.e);
    }
}
