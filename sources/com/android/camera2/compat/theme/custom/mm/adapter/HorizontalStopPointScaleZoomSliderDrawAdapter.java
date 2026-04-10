package com.android.camera2.compat.theme.custom.mm.adapter;

import A.C0542c0;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.RectF;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.StopPointValueListener;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class HorizontalStopPointScaleZoomSliderDrawAdapter extends StopPointScaleZoomSliderDrawAdapter {
    private static final String TAG = "HorizontalStopPointScaleZoomSliderDrawAdapter";
    private StopPointValueListener mListener;
    private int mPreMotionEvent;
    private float mPreZoomRatio;
    private float mPreZoomValue;

    public HorizontalStopPointScaleZoomSliderDrawAdapter(Context context, boolean z4, int i10, StopPointValueListener stopPointValueListener, boolean z7, boolean z10, boolean z11) {
        super(context, z4, i10, stopPointValueListener, z7, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$initAngle$0(float f10, Float f11) {
        return f11.floatValue() == f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$initAngle$1(float f10, Float f11) {
        return f11.floatValue() == f10;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void draw(Canvas canvas, Context context) {
        if ((this.mIsSupportedCinemaster && !StopPointScaleZoomSliderDrawAdapter.mIsLandScape) || this.mIsVerType) {
            drawBgArcView(canvas);
        }
        super.draw(canvas, context);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ed  */
    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float getItemAngle(int i10) {
        float fFloatValue;
        int iIntValue;
        float f10 = this.mTotalAngle / this.mUnitCount;
        if (i10 == 0) {
            fFloatValue = getRotateAngle();
        } else if (h.S0(this.mCurrentMode)) {
            float fFloatValue2 = this.mRulerLineZoom.get(i10).floatValue();
            float fFloatValue3 = this.mRulerLineZoom.get(i10 - 1).floatValue();
            fFloatValue = fFloatValue2 == this.mZoomRatioMax ? this.mTotalAngle - mapValueToAngleFunction(fFloatValue3) : mapValueToAngleFunction(fFloatValue2) - mapValueToAngleFunction(fFloatValue3);
        } else {
            List<Integer> list = this.mRulerLines;
            if (list == null || list.size() <= 2) {
                fFloatValue = 0.0f;
            } else {
                if (i10 <= this.mRulerLines.get(0).intValue()) {
                    iIntValue = this.mRulerLines.get(0).intValue();
                } else {
                    if (this.mRulerLines.get(1).intValue() > 1 && this.mRulerLines.get(0).intValue() < i10) {
                        if (i10 <= this.mRulerLines.get(1).intValue() + this.mRulerLines.get(0).intValue()) {
                            iIntValue = this.mRulerLines.get(1).intValue();
                        }
                    }
                    int i11 = this.mScaleRingStartPisition;
                    if (i10 > i11) {
                        int i12 = i10 - i11;
                        if (this.mIsSuperMoon) {
                            i12 = i10 - 2;
                        }
                        List<Float> list2 = this.mStopPointUnitRatios;
                        if (list2 != null && i12 < list2.size() - 1) {
                            fFloatValue = f10 * (this.mStopPointUnitRatios.get(i12 + 1).floatValue() - this.mStopPointUnitRatios.get(i12).floatValue());
                        }
                    }
                }
                fFloatValue = f10 / iIntValue;
            }
        }
        if (this.mInit && i10 > 0 && i10 <= this.mScaleRingStartPisition) {
            this.mFinalScaleRingStartAngle = Math.abs(fFloatValue) + this.mFinalScaleRingStartAngle;
        }
        return (this.mIsVerType || isRtl()) ? -fFloatValue : fFloatValue;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void init(Context context) {
        Resources resources = context.getResources();
        if (this.mIsVerType) {
            this.mOutterDisplayRadius = resources.getDimensionPixelSize(R.dimen.d63) / 2;
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.d64);
            this.mOutterArcViewHeight = dimensionPixelSize;
            int i10 = this.mOutterDisplayRadius;
            int i11 = ((dimensionPixelSize * dimensionPixelSize) + (i10 * i10)) / (dimensionPixelSize * 2);
            this.mOutterRectRadius = i11;
            int i12 = i11 * 2;
            this.mOutterRectWidth = i12;
            this.mOutterRectLeft = dimensionPixelSize - i12;
            int i13 = i10 - i11;
            this.mOutterRectTop = i13;
            this.mOutterRectRight = dimensionPixelSize;
            this.mOutterRectBottom = i13 + i12;
            double d = ((double) i10) / ((double) (i11 - dimensionPixelSize));
            this.mOutterTan = d;
            double dAbs = Math.abs(C0542c0.b(d, 3.141592653589793d, 180.0d));
            this.mOutterHalfSweepAngle = dAbs;
            this.mOutterSweepAngle = (float) (dAbs * 2.0d);
            this.mOutterStartAngle = (float) ((90.0d - dAbs) + 270.0d);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.dcs);
            this.mOutterToMiddleGap = dimensionPixelSize2;
            int i14 = this.mOutterRectRadius;
            int i15 = i14 - dimensionPixelSize2;
            this.mMiddleRectRadius = i15;
            this.mMiddleRectWidth = i15 * 2;
            int i16 = i14 - this.mOutterArcViewHeight;
            double dSqrt = Math.sqrt((i15 * i15) - (i16 * i16));
            this.mMiddleDisplayRadius = dSqrt;
            int i17 = this.mOutterArcViewHeight;
            int i18 = this.mOutterToMiddleGap;
            int i19 = this.mMiddleRectWidth;
            this.mMiddleRectLeft = r5 - i19;
            float f10 = this.mOutterRectTop + i18;
            this.mMiddleRectTop = f10;
            this.mMiddleRectRight = i17 - i18;
            this.mMiddleRectBottom = f10 + i19;
            double d10 = dSqrt / ((double) (this.mOutterRectRadius - i17));
            this.mMiddleTan = d10;
            double dAbs2 = Math.abs(C0542c0.b(d10, 3.141592653589793d, 180.0d));
            this.mMiddleHalfSweepAngle = dAbs2;
            this.mMiddleSweepAngle = (float) (dAbs2 * 2.0d);
            this.mMiddleStartAngle = (float) ((90.0d - dAbs2) + 270.0d);
            this.mLineWidth = resources.getDimensionPixelSize(R.dimen.dcy);
            this.mLineHeight = resources.getDimensionPixelSize(R.dimen.dcw);
            this.mLineRadius = resources.getDimensionPixelSize(R.dimen.dcx);
            this.mStopPointLineHeight = resources.getDimensionPixelSize(R.dimen.dd4);
            this.mSelectedLineExtra = resources.getDimensionPixelSize(R.dimen.dd2);
            this.mSelectedLineHeight = resources.getDimensionPixelSize(R.dimen.dd3);
            this.mEachUnitAngle = this.mTotalAngle / this.mUnitCount;
            this.mScaleRingWidth = resources.getDimensionPixelSize(R.dimen.dcw);
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            int i20 = this.mSelectedLineHeight;
            this.mLineHeight = i20;
            this.mStopPointLineHeight = i20;
            this.mScaleRingWidth = i20;
            this.mScaleRingPaint.setStrokeWidth(i20);
            this.mScaleLineToScaleValueGap = resources.getDimensionPixelSize(R.dimen.dcz);
            this.mScaleLineToFocusLengthGap = resources.getDimensionPixelSize(R.dimen.dd5);
            this.mFocusLengthHeight = resources.getDimensionPixelSize(R.dimen.dd0);
            this.mScaleValueTextSize = resources.getDimensionPixelSize(R.dimen.dd1);
            this.mFocusLengthValueSize = resources.getDimensionPixelSize(R.dimen.dcv);
            this.mScaleValueTextColor = Y.d.f10231c.a(R.color.scale_zoom_view_stop_point_line_color, true);
            this.mFocusLengthValuePaint.setTextSize(this.mFocusLengthValueSize);
            this.mFocusLengthValuePaint.setColor(Y.d.f10231c.a(R.color.scale_zoom_view_focus_length_value_color, true));
            float f11 = this.mMiddleRectRight;
            this.mScaleLineLeft = f11 - this.mLineHeight;
            float f12 = this.mOutterDisplayRadius;
            float f13 = this.mLineWidth / 2.0f;
            this.mScaleLineTop = f12 - f13;
            this.mScaleLineRight = f11;
            this.mScaleLineBottom = f13 + f12;
            this.mScaleLineRect = new RectF(this.mScaleLineLeft, this.mScaleLineTop, this.mScaleLineRight, this.mScaleLineBottom);
            this.mScaleStopPointLineRect = new RectF(this.mScaleLineLeft, this.mScaleLineTop, this.mScaleLineRight, this.mScaleLineBottom + (this.mStopPointLineHeight - this.mLineHeight));
            float f14 = this.mScaleLineLeft;
            float f15 = this.mSelectedLineExtra;
            this.mSelectedLineRect = new RectF(f14 - f15, this.mScaleLineTop - f15, this.mScaleLineRight + f15, this.mScaleLineBottom + (this.mSelectedLineHeight - this.mLineHeight) + f15);
            float f16 = this.mOutterRectLeft;
            float f17 = this.mOutterRectTop;
            float f18 = this.mScaleStrokeWidth;
            this.mStrokeArcLineRect = new RectF(f16, f17 + f18, this.mOutterRectRight, this.mOutterRectBottom + f18);
            float f19 = this.mScaleRingWidth / 2;
            this.mMiddleRectF = new RectF(this.mMiddleRectLeft + f19, this.mMiddleRectTop + f19, this.mMiddleRectRight - f19, this.mMiddleRectBottom - f19);
            this.mRotateX = this.mOutterArcViewHeight - this.mOutterRectRadius;
            this.mRotateY = this.mOutterDisplayRadius;
            this.mDrawArcStartAngle = 0.0f;
        } else {
            this.mOutterDisplayRadius = C3290b.l() / 2;
            int dimensionPixelSize3 = this.mIsSupportedEqualRatio ? resources.getDimensionPixelSize(R.dimen.dcu) : resources.getDimensionPixelSize(R.dimen.dct);
            this.mOutterArcViewHeight = dimensionPixelSize3;
            int i21 = this.mOutterDisplayRadius;
            int i22 = ((dimensionPixelSize3 * dimensionPixelSize3) + (i21 * i21)) / (dimensionPixelSize3 * 2);
            this.mOutterRectRadius = i22;
            int i23 = i22 * 2;
            this.mOutterRectWidth = i23;
            this.mOutterRectTop = 0;
            int i24 = i21 - i22;
            this.mOutterRectLeft = i24;
            this.mOutterRectRight = i23 - Math.abs(i24);
            this.mOutterRectBottom = this.mOutterRectTop + this.mOutterRectWidth;
            double d11 = ((double) this.mOutterDisplayRadius) / ((double) (this.mOutterRectRadius - this.mOutterArcViewHeight));
            this.mOutterTan = d11;
            double dAbs3 = Math.abs(C0542c0.b(d11, 3.141592653589793d, 180.0d));
            this.mOutterHalfSweepAngle = dAbs3;
            this.mOutterSweepAngle = (float) (dAbs3 * 2.0d);
            this.mOutterStartAngle = (float) ((90.0d - dAbs3) + 180.0d);
            int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.dcs);
            this.mOutterToMiddleGap = dimensionPixelSize4;
            this.mMiddleRectTop = dimensionPixelSize4;
            int i25 = this.mOutterRectRadius;
            int i26 = i25 - dimensionPixelSize4;
            this.mMiddleRectRadius = i26;
            this.mMiddleRectWidth = i26 * 2;
            int i27 = i25 - this.mOutterArcViewHeight;
            double dSqrt2 = Math.sqrt((i26 * i26) - (i27 * i27));
            this.mMiddleDisplayRadius = dSqrt2;
            int i28 = this.mOutterDisplayRadius;
            int i29 = this.mMiddleRectRadius;
            this.mMiddleRectLeft = i28 - i29;
            this.mMiddleRectRight = i28 + i29;
            this.mMiddleRectBottom = this.mOutterToMiddleGap + this.mMiddleRectWidth;
            double d12 = dSqrt2 / ((double) (this.mOutterRectRadius - this.mOutterArcViewHeight));
            this.mMiddleTan = d12;
            double dAbs4 = Math.abs(C0542c0.b(d12, 3.141592653589793d, 180.0d));
            this.mMiddleHalfSweepAngle = dAbs4;
            this.mMiddleSweepAngle = (float) (dAbs4 * 2.0d);
            this.mMiddleStartAngle = (float) ((90.0d - dAbs4) + 180.0d);
            this.mLineWidth = resources.getDimensionPixelSize(R.dimen.dcy);
            this.mLineHeight = resources.getDimensionPixelSize(R.dimen.dcw);
            this.mLineRadius = resources.getDimensionPixelSize(R.dimen.dcx);
            this.mStopPointLineHeight = resources.getDimensionPixelSize(R.dimen.dd4);
            this.mSelectedLineExtra = resources.getDimensionPixelSize(R.dimen.dd2);
            this.mSelectedLineHeight = resources.getDimensionPixelSize(R.dimen.dd3);
            this.mEachUnitAngle = this.mTotalAngle / this.mUnitCount;
            this.mScaleRingWidth = resources.getDimensionPixelSize(R.dimen.dcw);
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            int i30 = this.mSelectedLineHeight;
            this.mLineHeight = i30;
            this.mStopPointLineHeight = i30;
            this.mScaleRingWidth = i30;
            this.mScaleRingPaint.setStrokeWidth(i30);
            this.mScaleLineToScaleValueGap = resources.getDimensionPixelSize(R.dimen.dcz);
            this.mScaleLineToFocusLengthGap = resources.getDimensionPixelSize(R.dimen.dd5);
            this.mFocusLengthHeight = resources.getDimensionPixelSize(R.dimen.dd0);
            this.mScaleValueTextSize = resources.getDimensionPixelSize(R.dimen.dd1);
            this.mFocusLengthValueSize = resources.getDimensionPixelSize(R.dimen.dcv);
            this.mScaleValueTextColor = Y.d.f10231c.a(R.color.scale_zoom_view_stop_point_line_color, true);
            this.mFocusLengthValuePaint.setTextSize(this.mFocusLengthValueSize);
            this.mFocusLengthValuePaint.setColor(Y.d.f10231c.a(R.color.scale_zoom_view_focus_length_value_color, true));
            float fAbs = this.mOutterRectRadius - Math.abs(this.mOutterRectLeft);
            this.mScaleLineLeft = fAbs;
            float f20 = this.mOutterToMiddleGap;
            this.mScaleLineTop = f20;
            this.mScaleLineRight = fAbs + this.mLineWidth;
            this.mScaleLineBottom = f20 + this.mLineHeight;
            this.mScaleLineRect = new RectF(this.mScaleLineLeft, this.mScaleLineTop, this.mScaleLineRight, this.mScaleLineBottom);
            this.mScaleStopPointLineRect = new RectF(this.mScaleLineLeft, this.mScaleLineTop, this.mScaleLineRight, this.mScaleLineBottom + (this.mStopPointLineHeight - this.mLineHeight));
            float f21 = this.mScaleLineLeft;
            float f22 = this.mSelectedLineExtra;
            this.mSelectedLineRect = new RectF(f21 - f22, this.mScaleLineTop - f22, this.mScaleLineRight + f22, this.mScaleLineBottom + (this.mSelectedLineHeight - this.mLineHeight) + f22);
            float f23 = this.mOutterRectLeft;
            float f24 = this.mOutterRectTop;
            float f25 = this.mScaleStrokeWidth;
            this.mStrokeArcLineRect = new RectF(f23, f24 + f25, this.mOutterRectRight, this.mOutterRectBottom + f25);
            float f26 = this.mScaleRingWidth / 2;
            this.mMiddleRectF = new RectF(this.mMiddleRectLeft + f26, this.mMiddleRectTop + f26, this.mMiddleRectRight - f26, this.mMiddleRectBottom - f26);
            this.mRotateX = C3290b.l() / 2.0f;
            this.mRotateY = this.mOutterRectRadius;
            this.mDrawArcStartAngle = 270.0f;
        }
        initAngle();
        Log.d(TAG, "initHorizontal mInitAngle = " + this.mInitAngle + ", mMiddleSweepAngle = " + this.mMiddleSweepAngle + ", mUnitCount = " + this.mUnitCount + ", mCurrentValue = " + this.mCurrentValue, new Object[0]);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter
    public void initAngle() {
        this.mInitAngle = 0.0f;
        float f10 = this.mTotalAngle / this.mUnitCount;
        this.mAngleUnit = f10;
        if (this.mZoomRatioMin < 1.0f) {
            this.mInitAngle = -f10;
        }
        this.mCurrentValue = mapAngleToValue(this.mInitAngle);
        float itemAngle = (this.mIsVerType || isRtl()) ? this.mInitAngle : -this.mInitAngle;
        String str = this.mCurrentValue;
        if (str != null) {
            float fFloatValue = Float.valueOf(str).floatValue();
            this.mPreZoomValue = fFloatValue;
            this.mPreZoomRatio = fFloatValue;
        }
        if (!this.mInit) {
            this.mFinalScaleRingStartAngle = 0.0f;
            this.mInit = true;
            for (int i10 = 0; i10 < getItemCount(); i10++) {
                itemAngle += getItemAngle(i10);
                final float f11 = (this.mIsVerType || isRtl()) ? itemAngle : -itemAngle;
                if (this.mAngleItem.stream().noneMatch(new Predicate() { // from class: com.android.camera2.compat.theme.custom.mm.adapter.f
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return HorizontalStopPointScaleZoomSliderDrawAdapter.lambda$initAngle$0(f11, (Float) obj);
                    }
                })) {
                    this.mAngleItem.add(Float.valueOf(f11));
                }
                if (this.mZoomStopPoints.contains(i10) && this.mStopPointsAngleItem.stream().noneMatch(new Predicate() { // from class: com.android.camera2.compat.theme.custom.mm.adapter.g
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return HorizontalStopPointScaleZoomSliderDrawAdapter.lambda$initAngle$1(f11, (Float) obj);
                    }
                })) {
                    this.mStopPointsAngleItem.add(Float.valueOf(f11));
                }
            }
            this.mInit = false;
            this.mAngleItem.sort((this.mIsVerType || isRtl()) ? Comparator.naturalOrder() : Comparator.reverseOrder());
            this.mStopPointsAngleItem.sort((this.mIsVerType || isRtl()) ? Comparator.naturalOrder() : Comparator.reverseOrder());
        }
        Log.d(TAG, "initAngle mStopPointsAngleItem = " + this.mStopPointsAngleItem + " mAngleItem = " + this.mAngleItem, new Object[0]);
    }

    public boolean isActionUp() {
        return this.mPreMotionEvent == 1;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float mapValueToAngle(String str) {
        String str2 = this.mCurrentValue;
        if (str2 == null) {
            return 0.0f;
        }
        if (!str2.equals(str)) {
            this.mCurrentValue = str;
            this.mPreZoomValue = Float.parseFloat(str);
        }
        return super.mapValueToAngle(str);
    }
}
