package com.android.camera.ui.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.Keep;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class PanoramaArrowAnimateDrawable extends Drawable {
    public static final float LEFT_ARROW_RATIO = 0.0f;
    public static final float RIGHT_ARROW_RATIO = 2.0f;
    private Paint mPaint;
    private float mTransformationRatio;

    public PanoramaArrowAnimateDrawable() {
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mPaint.setColor(-1);
        this.mPaint.setAntiAlias(true);
        setTransformationRatio(2.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        Path path = new Path();
        float f10 = iHeight;
        path.moveTo(0.0f, ((2.0f - this.mTransformationRatio) * f10) / 4.0f);
        path.lineTo(0.0f, ((this.mTransformationRatio + 2.0f) * f10) / 4.0f);
        float f11 = iWidth;
        path.lineTo(f11, (((2.0f - this.mTransformationRatio) + 2.0f) * f10) / 4.0f);
        path.lineTo(f11, ((2.0f - (2.0f - this.mTransformationRatio)) * f10) / 4.0f);
        path.lineTo(0.0f, ((2.0f - this.mTransformationRatio) * f10) / 4.0f);
        path.close();
        canvas.drawPath(path, this.mPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    public float getTransformationRatio() {
        return this.mTransformationRatio;
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void setTransformationRatio(float f10) {
        this.mTransformationRatio = f10;
        invalidateSelf();
    }
}
