package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class L extends View {
    public static int THEME_COLOR = Y.d.f10231c.a(R.color.mode_icon_bg, true);
    protected RectF mArcRectF;
    protected int mHeight;
    protected int mOffset;
    private Paint mPaint;
    protected int mProgress;
    protected int mWidth;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public L(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        this.mArcRectF = new RectF();
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.cuj);
        this.mOffset = dimensionPixelSize;
        this.mPaint.setStrokeWidth(dimensionPixelSize);
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setColor(THEME_COLOR);
    }

    @IntRange(from = 0, to = 100)
    public int getProgress() {
        return this.mProgress;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPaint.setColor(THEME_COLOR);
        int iRound = Math.round((this.mProgress / 100.0f) * 360.0f);
        this.mPaint.setStyle(Paint.Style.FILL);
        RectF rectF = this.mArcRectF;
        int i10 = this.mOffset;
        rectF.set(i10, i10, this.mWidth - i10, this.mHeight - i10);
        canvas.drawArc(this.mArcRectF, -90.0f, iRound, true, this.mPaint);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            super.onMeasure(i10, i11);
            return;
        }
        this.mWidth = View.MeasureSpec.getSize(i10);
        int size = View.MeasureSpec.getSize(i11);
        this.mHeight = size;
        setMeasuredDimension(this.mWidth, size);
    }

    public void setProgress(@IntRange(from = 0, to = 100) int i10) {
        this.mProgress = i10;
        invalidate();
    }

    public L(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public L(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init(context);
    }
}
