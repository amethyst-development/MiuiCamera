package com.android.camera2.compat.theme.custom.mm.zoom;

import A.C0542c0;
import Y.d;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.StopPointValueListener;
import com.android.camera2.compat.theme.custom.mm.adapter.HorizontalManuallyDualLensSliderDrawAdapter;
import com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class HorizontalCineMasterSliderDrawAdapter extends HorizontalManuallyDualLensSliderDrawAdapter {
    private static final String TAG = "HorizontalCineMasterSliderDrawAdapter";

    public HorizontalCineMasterSliderDrawAdapter(Context context, int i10, StopPointValueListener stopPointValueListener, boolean z4) {
        super(context, i10, stopPointValueListener, false, z4, false);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.HorizontalManuallyDualLensSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.adapter.HorizontalStopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getItemAngle(int i10) {
        return !this.mIsVerType ? super.getItemAngle(i10) : -super.getItemAngle(i10);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.HorizontalStopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void init(Context context) {
        Resources resources = context.getResources();
        if (this.mIsVerType) {
            this.mOutterDisplayRadius = resources.getDimensionPixelSize(R.dimen.bg4);
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bg6);
            this.mOutterArcViewHeight = dimensionPixelSize;
            int i10 = this.mOutterDisplayRadius;
            int i11 = ((dimensionPixelSize * dimensionPixelSize) + (i10 * i10)) / (dimensionPixelSize * 2);
            this.mOutterRectRadius = i11;
            int i12 = i11 * 2;
            this.mOutterRectWidth = i12;
            int i13 = i10 - i11;
            this.mOutterRectTop = i13;
            this.mOutterRectLeft = 0;
            this.mOutterRectRight = i12;
            this.mOutterRectBottom = i13 + i12;
            double d = ((double) i10) / ((double) (i11 - dimensionPixelSize));
            this.mOutterTan = d;
            double dAbs = Math.abs(C0542c0.b(d, 3.141592653589793d, 180.0d));
            this.mOutterHalfSweepAngle = dAbs;
            this.mOutterSweepAngle = (float) (dAbs * 2.0d);
            this.mOutterStartAngle = (float) ((90.0d - dAbs) + 90.0d);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.bgu);
            this.mOutterToMiddleGap = dimensionPixelSize2;
            int i14 = this.mOutterRectRadius - dimensionPixelSize2;
            this.mMiddleRectRadius = i14;
            this.mMiddleRectWidth = i14 * 2;
            int i15 = this.mOutterArcViewHeight;
            double dSqrt = Math.sqrt((i14 * i14) - ((r3 - i15) * (r3 - i15)));
            this.mMiddleDisplayRadius = dSqrt;
            int i16 = this.mOutterToMiddleGap;
            this.mMiddleRectLeft = i16;
            int i17 = this.mMiddleRectWidth;
            this.mMiddleRectRight = i16 + i17;
            float f10 = this.mOutterRectTop + i16;
            this.mMiddleRectTop = f10;
            this.mMiddleRectBottom = f10 + i17;
            double d10 = dSqrt / ((double) (this.mOutterRectRadius - this.mOutterArcViewHeight));
            this.mMiddleTan = d10;
            double dAbs2 = Math.abs(C0542c0.b(d10, 3.141592653589793d, 180.0d));
            this.mMiddleHalfSweepAngle = dAbs2;
            this.mMiddleSweepAngle = (float) (2.0d * dAbs2);
            this.mMiddleStartAngle = (float) ((90.0d - dAbs2) + 90.0d);
        } else {
            if (StopPointScaleZoomSliderDrawAdapter.mIsLandScape) {
                this.mOutterArcViewHeight = resources.getDimensionPixelSize(R.dimen.bg7);
            } else {
                this.mOutterArcViewHeight = resources.getDimensionPixelSize(R.dimen.bg6);
            }
            int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.bg4);
            this.mOutterRectRadius = dimensionPixelSize3;
            this.mOutterRectWidth = dimensionPixelSize3 * 2;
            int i18 = this.mOutterArcViewHeight;
            this.mOutterDisplayRadius = (int) Math.sqrt((dimensionPixelSize3 * dimensionPixelSize3) - ((dimensionPixelSize3 - i18) * (dimensionPixelSize3 - i18)));
            this.mOutterRectTop = 0;
            this.mOutterRectLeft = (C3290b.l() / 2) - this.mOutterRectRadius;
            int iL = C3290b.l() / 2;
            int i19 = this.mOutterRectRadius;
            this.mOutterRectRight = iL + i19;
            this.mOutterRectBottom = this.mOutterRectTop + this.mOutterRectWidth;
            double d11 = ((double) this.mOutterDisplayRadius) / ((double) (i19 - this.mOutterArcViewHeight));
            this.mOutterTan = d11;
            double dAbs3 = Math.abs(C0542c0.b(d11, 3.141592653589793d, 180.0d));
            this.mOutterHalfSweepAngle = dAbs3;
            this.mOutterSweepAngle = (float) (dAbs3 * 2.0d);
            this.mOutterStartAngle = (float) ((90.0d - dAbs3) + 180.0d);
            int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.bgu);
            this.mOutterToMiddleGap = dimensionPixelSize4;
            int i20 = this.mOutterRectRadius - dimensionPixelSize4;
            this.mMiddleRectRadius = i20;
            this.mMiddleRectWidth = i20 * 2;
            int i21 = this.mOutterArcViewHeight;
            this.mMiddleDisplayRadius = Math.sqrt((i20 * i20) - ((r3 - i21) * (r3 - i21)));
            this.mMiddleRectLeft = (C3290b.l() / 2) - this.mMiddleRectRadius;
            this.mMiddleRectRight = (C3290b.l() / 2) + this.mMiddleRectRadius;
            this.mMiddleRectTop = this.mOutterToMiddleGap;
            this.mMiddleRectBottom = r2 + this.mMiddleRectWidth;
            double d12 = this.mMiddleDisplayRadius / ((double) (this.mOutterRectRadius - this.mOutterArcViewHeight));
            this.mMiddleTan = d12;
            double dAbs4 = Math.abs(C0542c0.b(d12, 3.141592653589793d, 180.0d));
            this.mMiddleHalfSweepAngle = dAbs4;
            this.mMiddleSweepAngle = (float) (2.0d * dAbs4);
            this.mMiddleStartAngle = (float) ((90.0d - dAbs4) + 180.0d);
        }
        this.mLineWidth = resources.getDimensionPixelSize(R.dimen.dcy);
        this.mLineHeight = resources.getDimensionPixelSize(R.dimen.dcw);
        this.mLineRadius = resources.getDimensionPixelSize(R.dimen.dcx);
        this.mSelectedLineExtra = resources.getDimensionPixelSize(R.dimen.dd2);
        this.mEachUnitAngle = 140.0f / this.mUnitCount;
        int dimensionPixelSize5 = resources.getDimensionPixelSize(R.dimen.dcw);
        this.mScaleRingWidth = dimensionPixelSize5;
        this.mScaleRingPaint.setStrokeWidth(dimensionPixelSize5);
        this.mScaleLineToScaleValueGap = resources.getDimensionPixelSize(R.dimen.dcz);
        this.mScaleLineToFocusLengthGap = resources.getDimensionPixelSize(R.dimen.dd5);
        this.mFocusLengthHeight = resources.getDimensionPixelSize(R.dimen.bh6);
        this.mScaleValueTextSize = resources.getDimensionPixelSize(R.dimen.dd1);
        this.mFocusLengthValueSize = resources.getDimensionPixelSize(R.dimen.bh5);
        this.mScaleValueTextColor = d.f10231c.a(R.color.scale_zoom_view_stop_point_line_color, true);
        this.mFocusLengthValuePaint.setTextSize(this.mFocusLengthValueSize);
        this.mFocusLengthValuePaint.setColor(d.f10231c.a(R.color.scale_zoom_view_focus_length_value_color, true));
        if (this.mIsVerType) {
            this.mScaleLineLeft = this.mOutterToMiddleGap;
            int i22 = this.mOutterDisplayRadius;
            int i23 = this.mLineWidth;
            this.mScaleLineTop = i22 - (i23 / 2.0f);
            this.mScaleLineRight = r1 + this.mLineHeight;
            this.mScaleLineBottom = (i23 / 2.0f) + i22;
            this.mScaleLineRect = new RectF(this.mScaleLineLeft, this.mScaleLineTop, this.mScaleLineRight, this.mScaleLineBottom);
            float f11 = this.mScaleLineLeft;
            int i24 = this.mSelectedLineExtra;
            this.mSelectedLineRect = new RectF(f11 - i24, this.mScaleLineTop - i24, this.mScaleLineRight + i24, this.mScaleLineBottom + i24);
            float f12 = this.mScaleRingWidth / 2;
            this.mMiddleRectF = new RectF(this.mMiddleRectLeft + f12, this.mMiddleRectTop + f12, this.mMiddleRectRight - f12, this.mMiddleRectBottom - f12);
            this.mRotateX = this.mOutterRectRadius;
            this.mRotateY = this.mOutterDisplayRadius;
            this.mDrawArcStartAngle = 180.0f;
        } else {
            this.mScaleLineLeft = C3290b.l() / 2;
            float dimensionPixelSize6 = resources.getDimensionPixelSize(R.dimen.bh4);
            this.mScaleLineTop = dimensionPixelSize6;
            this.mScaleLineRight = this.mScaleLineLeft + this.mLineWidth;
            this.mScaleLineBottom = dimensionPixelSize6 + this.mLineHeight;
            this.mScaleLineRect = new RectF(this.mScaleLineLeft, this.mScaleLineTop, this.mScaleLineRight, this.mScaleLineBottom);
            float f13 = this.mScaleLineLeft;
            int i25 = this.mSelectedLineExtra;
            this.mSelectedLineRect = new RectF(f13 - i25, this.mScaleLineTop - i25, this.mScaleLineRight + i25, this.mScaleLineBottom + i25);
            float f14 = this.mScaleRingWidth / 2;
            this.mMiddleRectF = new RectF(this.mMiddleRectLeft + f14, this.mMiddleRectTop + f14, this.mMiddleRectRight - f14, this.mMiddleRectBottom - f14);
            this.mRotateX = C3290b.l() / 2;
            this.mRotateY = this.mOutterRectRadius;
            this.mDrawArcStartAngle = 270.0f;
        }
        initAngle();
        Log.d(TAG, "initHorizontal mInitAngle = " + this.mInitAngle + ", mMiddleSweepAngle = " + this.mMiddleSweepAngle + ", mUnitCount = " + this.mUnitCount + ", mCurrentValue = " + this.mCurrentValue, new Object[0]);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.HorizontalManuallyDualLensSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.adapter.HorizontalStopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter
    public void initAngle() {
        float itemAngle = 0.0f;
        this.mInitAngle = 0.0f;
        this.mAngleUnit = this.mTotalAngle / this.mUnitCount;
        this.mCurrentValue = mapAngleToValue(0.0f);
        if (!this.mInit) {
            this.mFinalScaleRingStartAngle = 0.0f;
            this.mInit = true;
            for (int i10 = 0; i10 < getItemCount(); i10++) {
                itemAngle += getItemAngle(i10);
                float f10 = -itemAngle;
                this.mAngleItem.add(Float.valueOf(f10));
                if (this.mZoomStopPoints.contains(i10)) {
                    this.mStopPointsAngleItem.add(Float.valueOf(f10));
                }
            }
            this.mInit = false;
        }
        Log.d(TAG, "initAngle mStopPointsAngleItem = " + this.mStopPointsAngleItem, new Object[0]);
    }
}
