package com.android.camera2.compat.theme.custom.mm.zoom;

import A.C0542c0;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class HorizontalScaleZoomMaskCoverView extends ScaleZoomMaskCoverView {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HorizontalScaleZoomMaskCoverView(Context context) {
        this(context, null, -1, -1);
    }

    private void drawHorizontalScaleZoomMaskCoverView(Canvas canvas) {
        if (this.mIsSupportedCinemaster) {
            if (this.mIsLandScape) {
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bg7);
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.bg4);
                double dAbs = Math.abs((Math.atan(((double) ((getResources().getDimensionPixelSize(R.dimen.bg3) + dimensionPixelSize) - dimensionPixelSize2)) / ((double) ((int) Math.sqrt((dimensionPixelSize2 * dimensionPixelSize2) - (r6 * r6))))) / 3.141592653589793d) * 180.0d);
                this.mRectWidth = dimensionPixelSize2 * 2;
                this.mRectLeft = (C3290b.l() / 2) - dimensionPixelSize2;
                this.mRectBottom = (C3290b.l() / 2) + dimensionPixelSize2;
                this.mSweepAngle = ((float) (2.0d * dAbs)) + 180.0f;
                this.mStartAngle = (float) (180.0d - dAbs);
                canvas.drawArc(new RectF(this.mRectLeft, 0.0f, this.mRectBottom, this.mRectWidth), this.mStartAngle, this.mSweepAngle, false, this.mPaint);
                return;
            }
            return;
        }
        int iL = C3290b.l();
        this.mDisplayWidth = iL;
        this.mDisplayRadius = iL / 2;
        int dimensionPixelSize3 = this.mIsSupportedEqualRatio ? getResources().getDimensionPixelSize(R.dimen.dcu) : getResources().getDimensionPixelSize(R.dimen.dct);
        this.mArcViewHeight = dimensionPixelSize3;
        int i10 = this.mDisplayRadius;
        int i11 = ((dimensionPixelSize3 * dimensionPixelSize3) + (i10 * i10)) / (dimensionPixelSize3 * 2);
        this.mRrectRadius = i11;
        int i12 = i11 * 2;
        this.mRectWidth = i12;
        int i13 = i10 - i11;
        this.mRectLeft = i13;
        this.mRectBottom = i12 - Math.abs(i13);
        double d = ((double) this.mDisplayRadius) / ((double) (this.mRrectRadius - this.mArcViewHeight));
        this.mTan = d;
        double dAbs2 = Math.abs(C0542c0.b(d, 3.141592653589793d, 180.0d));
        this.mHalfSweepAngle = dAbs2;
        this.mSweepAngle = (float) (2.0d * dAbs2);
        this.mStartAngle = (float) ((90.0d - dAbs2) + 180.0d);
        RectF rectF = new RectF(this.mRectLeft, 0.0f, this.mRectBottom, this.mRectWidth);
        if (!this.mIsSupportedScaleZoomView) {
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, this.mPaint);
            return;
        }
        this.mIsSupportedScaleZoomView = false;
        this.mPath.addArc(rectF, 180.0f, 180.0f);
        this.mPath.lineTo(this.mRectBottom, getHeight());
        this.mPath.lineTo(this.mRectLeft, getHeight());
        this.mPath.lineTo(this.mRectLeft, this.mArcViewHeight);
        canvas.drawPath(this.mPath, this.mPaint);
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    private void drawVerticalScaleZoomMaskCoverView(Canvas canvas) {
        this.mArcViewHeight = getResources().getDimensionPixelSize(R.dimen.d64);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.d63) / 2;
        this.mDisplayRadius = dimensionPixelSize;
        int i10 = this.mArcViewHeight;
        int i11 = ((i10 * i10) + (dimensionPixelSize * dimensionPixelSize)) / (i10 * 2);
        this.mRrectRadius = i11;
        this.mRectWidth = i11 * 2;
        double d = ((double) dimensionPixelSize) / ((double) (i11 - i10));
        this.mTan = d;
        this.mHalfSweepAngle = Math.abs(C0542c0.b(d, 3.141592653589793d, 180.0d));
        RectF rectF = new RectF(getWidth() - this.mRectWidth, (getHeight() / 2) - this.mRrectRadius, getWidth(), (getHeight() / 2) + this.mRrectRadius);
        if (!this.mIsSupportedScaleZoomView) {
            canvas.drawRoundRect(new RectF(0.0f, (getHeight() / 2) - this.mDisplayRadius, getWidth(), (getHeight() / 2) + this.mDisplayRadius), 0.0f, 0.0f, this.mPaint);
        } else {
            this.mIsSupportedScaleZoomView = false;
            canvas.drawArc(rectF, 0.0f, 360.0f, false, this.mPaint);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.ScaleZoomMaskCoverView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPath.reset();
        if (this.mIsVertical) {
            drawVerticalScaleZoomMaskCoverView(canvas);
        } else {
            drawHorizontalScaleZoomMaskCoverView(canvas);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HorizontalScaleZoomMaskCoverView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1, -1);
    }

    public HorizontalScaleZoomMaskCoverView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    public HorizontalScaleZoomMaskCoverView(Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }
}
