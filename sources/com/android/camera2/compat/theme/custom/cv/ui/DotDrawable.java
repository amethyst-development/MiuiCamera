package com.android.camera2.compat.theme.custom.cv.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public class DotDrawable extends Drawable {
    private final int RADIUS;
    private int mBaseHeight;
    private int mBaseWidth;
    private int mH;
    private Paint mPaint;
    private float mRadius;
    private ValueAnimator mValueAnimator;
    private int mW;

    public DotDrawable(Context context) {
        this.RADIUS = context.getResources().getDimensionPixelOffset(R.dimen.dgm);
        this.mBaseWidth = context.getResources().getDimensionPixelOffset(R.dimen.dgl);
        this.mBaseHeight = context.getResources().getDimensionPixelOffset(R.dimen.dgl);
        setBoundScale(1.0f);
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setColor(o.x());
        this.mPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mValueAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.mValueAnimator.setInterpolator(new Interpolator() { // from class: T5.a
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f10) {
                return this.f8508a.lambda$new$0(f10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ float lambda$new$0(float f10) {
        float f11 = f10 != 1.0f ? (float) ((-Math.pow(2.0d, f10 * (-10.0f))) + 1.0d) : 1.0f;
        this.mRadius = this.RADIUS * f11;
        this.mPaint.setAlpha((int) (255.0f * f11));
        invalidateSelf();
        return f11;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawCircle(this.mW / 2.0f, this.mH / 2.0f, this.mRadius, this.mPaint);
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public int getOpacity() {
        return -1;
    }

    public void hide() {
        if (this.mValueAnimator.isStarted()) {
            this.mValueAnimator.cancel();
        }
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public void setAlpha(int i10) {
    }

    public void setBoundScale(float f10) {
        int i10 = (int) (this.mBaseWidth * f10);
        this.mW = i10;
        int i11 = (int) (this.mBaseHeight * f10);
        this.mH = i11;
        setBounds(0, 0, i10 + 2, i11 + 2);
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void show() {
        if (this.mValueAnimator.isStarted()) {
            return;
        }
        this.mValueAnimator.start();
    }
}
