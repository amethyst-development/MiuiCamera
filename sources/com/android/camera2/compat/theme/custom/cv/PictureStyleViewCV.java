package com.android.camera2.compat.theme.custom.cv;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.ui.PictureStyleView;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class PictureStyleViewCV extends PictureStyleView {
    private int mBreakpointWidth;
    private Paint mClearPaint;
    private float mNormalCircleRadius;
    private Paint mSliderPaint;

    public PictureStyleViewCV(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInnerMarginHorizontal = getContext().getResources().getDimensionPixelSize(R.dimen.cce);
        this.mMiniSmallRadius = getContext().getResources().getDimensionPixelSize(R.dimen.d86);
        this.mNormalCircleRadius = getContext().getResources().getDimensionPixelSize(R.dimen.ccj) - (getContext().getResources().getDimensionPixelSize(R.dimen.cca) / 2);
        this.mBreakpointWidth = getContext().getResources().getDimensionPixelSize(R.dimen.d87);
        this.mMiniSmallColor = getContext().getColor(R.color.white);
        updateBackgroundColor();
        Paint paint = new Paint();
        this.mDrawBackgroundPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mDrawBackgroundPaint.setStrokeWidth(getContext().getResources().getDimensionPixelSize(R.dimen.cca));
        this.mDrawBackgroundPaint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.mSliderPaint = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.mSliderPaint.setColor(-1);
        this.mSliderPaint.setAntiAlias(true);
        this.mSliderPaint.setStrokeWidth(getContext().getResources().getDimensionPixelSize(R.dimen.cca));
        Paint paint3 = new Paint();
        this.mClearPaint = paint3;
        paint3.setAntiAlias(true);
        this.mClearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        setLayerType(1, null);
    }

    @Override // com.android.camera.ui.PictureStyleView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mComponentData == null || this.mPointsXList.size() == 0 || this.mPointsXList.size() != this.mPointCount) {
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        this.mDrawBackgroundPaint.setColor(this.mBackgroundColor);
        canvas.drawLine(this.mInnerMarginHorizontal, this.mPointsY, getWidth() - this.mInnerMarginHorizontal, this.mPointsY, this.mDrawBackgroundPaint);
        for (int i10 = 0; i10 < this.mPointCount; i10++) {
            if (i10 == this.mCurrentPointIndex) {
                canvas.drawRect(((this.mPointsXList.get(i10).floatValue() - this.mNormalCircleRadius) - this.mSliderPaint.getStrokeWidth()) - this.mBreakpointWidth, (this.mPointsY - this.mNormalCircleRadius) - this.mSliderPaint.getStrokeWidth(), this.mSliderPaint.getStrokeWidth() + this.mPointsXList.get(i10).floatValue() + this.mNormalCircleRadius + this.mBreakpointWidth, this.mSliderPaint.getStrokeWidth() + this.mPointsY + this.mNormalCircleRadius, this.mClearPaint);
                canvas.drawCircle(this.mPointsXList.get(i10).floatValue(), this.mPointsY, this.mNormalCircleRadius, this.mSliderPaint);
                canvas.restoreToCount(iSaveLayer);
            } else {
                this.mDrawBackgroundPaint.setColor(this.mMiniSmallColor);
                canvas.drawCircle(this.mPointsXList.get(i10).floatValue(), this.mPointsY, this.mMiniSmallRadius, this.mDrawBackgroundPaint);
            }
        }
    }

    @Override // com.android.camera.ui.PictureStyleView, android.view.View
    public void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        this.mPointsY = getHeight() / 2;
        if (this.mComponentData == null || this.mPointCount <= 0) {
            return;
        }
        float width = (getWidth() - (this.mInnerMarginHorizontal * 2)) / (this.mPointCount - 1);
        this.mPointsXList.clear();
        for (int i14 = 0; i14 < this.mPointCount; i14++) {
            this.mPointsXList.add(Float.valueOf((i14 * width) + this.mInnerMarginHorizontal));
        }
    }

    @Override // com.android.camera.ui.PictureStyleView
    public void setData(c cVar) {
        super.setData(cVar);
        invalidate();
    }

    @Override // com.android.camera.ui.PictureStyleView
    public void updateBackgroundColor() {
        if (C3290b.f()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.k0();
        }
        this.mBackgroundColor = getContext().getColor(R.color.picture_style_view_slider);
    }
}
