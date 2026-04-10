package com.android.camera2.compat.theme.custom.mm.adapter;

import A.C0542c0;
import A.P;
import A.X;
import K2.j;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.util.Range;
import b0.C1311m0;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.ApertureStopPointValueListener;
import com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public class StopPointScaleApertureSliderDrawAdapter extends BaseScaleZoomView.BaseScaleZoomDrawAdapter {
    public static final int APERTURE_INTERVAL_COUNT = 5;
    public static final float APERTURE_VALUE_IN_GAP = -1.0f;
    protected static final float AUTO_TO_FIRST_ANGLE = 20.0f;
    protected static final float SCALE_START_TO_END_ANGLE = 120.0f;
    private static final String TAG = "StopPointScaleApertureSliderDrawAdapter";
    protected Range<Float> mApertureRange;
    private Context mContext;
    private float mCurrentAngle;
    protected int mCurrentMode;
    protected String mCurrentValue;
    private boolean mEnable;
    protected List<Float> mIndexes;
    protected float mInitAngle;
    protected boolean mIsSupportedCinemaster;
    protected boolean mIsSupportedEqualRatio;
    private ApertureStopPointValueListener mListener;
    protected int mScaleRingStartPosition;
    protected float mStep;
    private ApertureStopPointValueListener mStopPointValueListener;
    protected List<Float> mApertureIndexes = new ArrayList();
    protected List<Integer> mApertureStops = new ArrayList();
    protected List<Integer> mRulerLines = new ArrayList();
    protected List<Float> mUnitRatios = new ArrayList();
    protected List<Float> mStopPointUnitRatios = new ArrayList();
    protected List<String> mStopPointScaleValues = new ArrayList();
    protected boolean mIsLandScape = false;
    protected float mFinalScaleRingStartAngle = 0.0f;
    protected boolean mInit = false;
    protected List<Float> mAngleItem = new ArrayList();
    protected List<Float> mStopPointsAngleItem = new ArrayList();
    protected Boolean isSupportedStopPointZoomItemSlideOn = null;
    private boolean mCurSupportAutoAperture = false;

    public StopPointScaleApertureSliderDrawAdapter(Context context, int i10, ApertureStopPointValueListener apertureStopPointValueListener, boolean z4, boolean z7, boolean z10) {
        this.mIsSupportedCinemaster = true;
        this.mStopPointValueListener = apertureStopPointValueListener;
        this.mCurrentMode = i10;
        this.mIsSupportedCinemaster = i10 == 164;
        this.mIsSupportedEqualRatio = z4;
        this.mIsVerType = z7;
        this.mIsNonSAT = z10;
        this.mContext = context;
        initStyle(context);
        initValue();
        init(context);
        this.mListener = apertureStopPointValueListener;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void draw(Canvas canvas, Context context) {
        if ((this.mIsSupportedCinemaster && !this.mIsLandScape) || this.mIsVerType) {
            drawBgArcView(canvas);
        }
        super.draw(canvas, context);
    }

    public void drawBgArcView(Canvas canvas) {
        canvas.drawArc(new RectF(this.mOutterRectLeft, this.mOutterRectTop, this.mOutterRectRight, this.mOutterRectBottom), this.mOutterStartAngle, this.mOutterSweepAngle, true, this.mOutterBgPaint);
    }

    public float getAutoRangeAngle() {
        if (this.mCurSupportAutoAperture) {
            return AUTO_TO_FIRST_ANGLE;
        }
        return -1.0f;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getCurrentAngle() {
        return this.mCurrentAngle;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public Drawable getDrawable(int i10) {
        if (i10 == 0 && Float.compare(-1.0f, this.mIndexes.get(i10).floatValue()) == 0) {
            return this.mContext.getDrawable(R.drawable.ic_manually_extra_scale_auto);
        }
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public Rect getDrawableDestRect(int i10) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public Rect getDrawableSrcRect(int i10) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public Bitmap getDrawableView(int i10) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public String getFocusLengthTextView(int i10) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getInitAngle() {
        return this.mInitAngle;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getItemAngle(int i10) {
        float fIntValue;
        float f10;
        float fIntValue2;
        if (i10 == 0) {
            fIntValue = getRotateAngle();
        } else if (this.mCurSupportAutoAperture && i10 == 1) {
            fIntValue = AUTO_TO_FIRST_ANGLE / this.mRulerLines.get(0).intValue();
        } else {
            List<Integer> list = this.mRulerLines;
            if (list == null || list.size() < 2) {
                fIntValue = 0.0f;
            } else {
                if (i10 > this.mRulerLines.get(0).intValue() || this.mScaleRingStartPosition == 0) {
                    f10 = this.mStep;
                    fIntValue2 = 5.0f;
                } else {
                    f10 = this.mStep;
                    fIntValue2 = this.mRulerLines.get(0).intValue();
                }
                fIntValue = f10 / fIntValue2;
            }
        }
        if (this.mInit && i10 > 0 && i10 <= this.mScaleRingStartPosition) {
            this.mFinalScaleRingStartAngle = Math.abs(fIntValue) + this.mFinalScaleRingStartAngle;
        }
        return this.mIsVerType ? -fIntValue : fIntValue;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public int getItemCount() {
        Iterator<Integer> it = this.mRulerLines.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public int getItemType(int i10) {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getMinRotateAngle() {
        return -120.0f;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getNextAngle(boolean z4) {
        float fRound;
        if (Float.parseFloat(mapAngleToValue(this.mCurrentAngle)) != -1.0f) {
            fRound = Math.round((z4 ? r0 + 0.1f : r0 - 0.1f) * 100.0f) / 100.0f;
        } else {
            fRound = 1.0f;
        }
        return mapValueToAngle(String.valueOf(fRound));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public int getOutterRectRadius() {
        return this.mOutterRectRadius;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float[] getPositionXY() {
        return new float[]{this.mRotateX, this.mRotateY};
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getRotateAngle() {
        float f10 = this.mRotateAngle;
        if (f10 != -1.0f) {
            this.mCurrentAngle = f10;
            return f10;
        }
        float f11 = this.mInitAngle;
        this.mCurrentAngle = f11;
        return f11;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public int[] getScaleLineViewCirclePoint() {
        return new int[]{C3290b.l() / 2, this.mOutterRectRadius};
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public int getScaleLineViewRadius() {
        return this.mMiddleRectRadius;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public String getScaleTextValue(int i10) {
        String str = null;
        if (i10 == 0 && Float.compare(-1.0f, this.mIndexes.get(i10).floatValue()) == 0) {
            return null;
        }
        for (int i11 = 0; i11 < this.mApertureStops.size(); i11++) {
            if (i10 == this.mApertureStops.get(i11).intValue()) {
                str = this.mStopPointScaleValues.get(i11);
            }
        }
        return str;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getScaleViewDispalyWidth() {
        return ((float) this.mMiddleDisplayRadius) * 2.0f;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getScaleViewSweepAngle() {
        return this.mMiddleSweepAngle;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float[] getTranslate(int i10) {
        float[] fArr = new float[2];
        if (getItemType(i10) == 1) {
            fArr[0] = 0.0f;
            fArr[1] = this.mScaleRingWidth / 2;
        }
        if (getDrawableView(i10) != null) {
            fArr[0] = 0.0f;
            fArr[1] = this.mScaleRingWidth / 2;
        }
        return fArr;
    }

    public List<Float> getmIndex() {
        return this.mIndexes;
    }

    public List<Float> getmStopPointsAngleItem() {
        return this.mStopPointsAngleItem;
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
            this.mOutterRectLeft = dimensionPixelSize - (i11 * 2);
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
            int i14 = this.mOutterRectRadius - dimensionPixelSize2;
            this.mMiddleRectRadius = i14;
            this.mMiddleRectWidth = i14 * 2;
            int i15 = this.mOutterArcViewHeight;
            double dSqrt = Math.sqrt((i14 * i14) - ((r4 - i15) * (r4 - i15)));
            this.mMiddleDisplayRadius = dSqrt;
            int i16 = this.mOutterArcViewHeight;
            int i17 = this.mOutterToMiddleGap;
            int i18 = this.mMiddleRectWidth;
            this.mMiddleRectLeft = (i16 - i17) - i18;
            float f10 = this.mOutterRectTop + i17;
            this.mMiddleRectTop = f10;
            this.mMiddleRectRight = i16 - i17;
            this.mMiddleRectBottom = f10 + i18;
            double d10 = dSqrt / ((double) (this.mOutterRectRadius - i16));
            this.mMiddleTan = d10;
            double dAbs2 = Math.abs(C0542c0.b(d10, 3.141592653589793d, 180.0d));
            this.mMiddleHalfSweepAngle = dAbs2;
            this.mMiddleSweepAngle = (float) (dAbs2 * 2.0d);
            this.mMiddleStartAngle = (float) ((90.0d - dAbs2) + 270.0d);
            this.mLineWidth = resources.getDimensionPixelSize(R.dimen.dcy);
            this.mLineHeight = resources.getDimensionPixelSize(R.dimen.dcw);
            this.mLineRadius = resources.getDimensionPixelSize(R.dimen.dcx);
            this.mSelectedLineExtra = resources.getDimensionPixelSize(R.dimen.dd2);
            this.mEachUnitAngle = SCALE_START_TO_END_ANGLE / this.mUnitCount;
            int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.dcw);
            this.mScaleRingWidth = dimensionPixelSize3;
            this.mScaleRingPaint.setStrokeWidth(dimensionPixelSize3);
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
            int i19 = this.mOutterDisplayRadius;
            int i20 = this.mLineWidth;
            this.mScaleLineTop = i19 - (i20 / 2.0f);
            this.mScaleLineRight = f11;
            this.mScaleLineBottom = (i20 / 2.0f) + i19;
            this.mScaleLineRect = new RectF(this.mScaleLineLeft, this.mScaleLineTop, this.mScaleLineRight, this.mScaleLineBottom);
            float f12 = this.mScaleLineLeft;
            int i21 = this.mSelectedLineExtra;
            this.mSelectedLineRect = new RectF(f12 - i21, this.mScaleLineTop - i21, this.mScaleLineRight + i21, this.mScaleLineBottom + i21);
            float f13 = this.mScaleRingWidth / 2;
            this.mMiddleRectF = new RectF(this.mMiddleRectLeft + f13, this.mMiddleRectTop + f13, this.mMiddleRectRight - f13, this.mMiddleRectBottom - f13);
            this.mRotateX = this.mOutterArcViewHeight - this.mOutterRectRadius;
            this.mRotateY = this.mOutterDisplayRadius;
            this.mDrawArcStartAngle = 0.0f;
        } else {
            this.mOutterDisplayRadius = C3290b.l() / 2;
            int dimensionPixelSize4 = this.mIsSupportedEqualRatio ? resources.getDimensionPixelSize(R.dimen.dcu) : resources.getDimensionPixelSize(R.dimen.dct);
            this.mOutterArcViewHeight = dimensionPixelSize4;
            int i22 = this.mOutterDisplayRadius;
            int i23 = ((dimensionPixelSize4 * dimensionPixelSize4) + (i22 * i22)) / (dimensionPixelSize4 * 2);
            this.mOutterRectRadius = i23;
            int i24 = i23 * 2;
            this.mOutterRectWidth = i24;
            this.mOutterRectTop = 0;
            int i25 = i22 - i23;
            this.mOutterRectLeft = i25;
            this.mOutterRectRight = i24 - Math.abs(i25);
            this.mOutterRectBottom = this.mOutterRectTop + this.mOutterRectWidth;
            double d11 = ((double) this.mOutterDisplayRadius) / ((double) (this.mOutterRectRadius - this.mOutterArcViewHeight));
            this.mOutterTan = d11;
            double dAbs3 = Math.abs(C0542c0.b(d11, 3.141592653589793d, 180.0d));
            this.mOutterHalfSweepAngle = dAbs3;
            this.mOutterSweepAngle = (float) (dAbs3 * 2.0d);
            this.mOutterStartAngle = (float) ((90.0d - dAbs3) + 180.0d);
            int dimensionPixelSize5 = resources.getDimensionPixelSize(R.dimen.dcs);
            this.mOutterToMiddleGap = dimensionPixelSize5;
            this.mMiddleRectTop = dimensionPixelSize5;
            int i26 = this.mOutterRectRadius - dimensionPixelSize5;
            this.mMiddleRectRadius = i26;
            this.mMiddleRectWidth = i26 * 2;
            int i27 = this.mOutterArcViewHeight;
            double dSqrt2 = Math.sqrt((i26 * i26) - ((r4 - i27) * (r4 - i27)));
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
            this.mSelectedLineExtra = resources.getDimensionPixelSize(R.dimen.dd2);
            this.mEachUnitAngle = SCALE_START_TO_END_ANGLE / this.mUnitCount;
            int dimensionPixelSize6 = resources.getDimensionPixelSize(R.dimen.dcw);
            this.mScaleRingWidth = dimensionPixelSize6;
            this.mScaleRingPaint.setStrokeWidth(dimensionPixelSize6);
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
            float f14 = this.mOutterToMiddleGap;
            this.mScaleLineTop = f14;
            this.mScaleLineRight = fAbs + this.mLineWidth;
            this.mScaleLineBottom = f14 + this.mLineHeight;
            this.mScaleLineRect = new RectF(this.mScaleLineLeft, this.mScaleLineTop, this.mScaleLineRight, this.mScaleLineBottom);
            float f15 = this.mScaleLineLeft;
            int i30 = this.mSelectedLineExtra;
            this.mSelectedLineRect = new RectF(f15 - i30, this.mScaleLineTop - i30, this.mScaleLineRight + i30, this.mScaleLineBottom + i30);
            float f16 = this.mScaleRingWidth / 2;
            this.mMiddleRectF = new RectF(this.mMiddleRectLeft + f16, this.mMiddleRectTop + f16, this.mMiddleRectRight - f16, this.mMiddleRectBottom - f16);
            this.mRotateX = C3290b.l() / 2.0f;
            this.mRotateY = this.mOutterRectRadius;
            this.mDrawArcStartAngle = 270.0f;
        }
        initAngle();
        Log.d(TAG, "initHorizontal mInitAngle = " + this.mInitAngle + ", mMiddleSweepAngle = " + this.mMiddleSweepAngle + ", mUnitCount = " + this.mUnitCount + ", mCurrentValue = " + this.mCurrentValue, new Object[0]);
    }

    public void initAngle() {
        this.mAngleItem.clear();
        this.mStopPointsAngleItem.clear();
        float itemAngle = 0.0f;
        this.mInitAngle = 0.0f;
        this.mCurrentValue = mapAngleToValue(0.0f);
        if (!this.mInit) {
            this.mFinalScaleRingStartAngle = 0.0f;
            this.mInit = true;
            for (int i10 = 0; i10 < getItemCount(); i10++) {
                itemAngle += getItemAngle(i10);
                if (this.mIsVerType) {
                    this.mAngleItem.add(Float.valueOf(itemAngle));
                    if (this.mApertureStops.contains(Integer.valueOf(i10))) {
                        this.mStopPointsAngleItem.add(Float.valueOf(itemAngle));
                    }
                } else {
                    float f10 = -itemAngle;
                    this.mAngleItem.add(Float.valueOf(f10));
                    if (this.mApertureStops.contains(Integer.valueOf(i10))) {
                        this.mStopPointsAngleItem.add(Float.valueOf(f10));
                    }
                }
            }
            this.mInit = false;
        }
        Log.d(TAG, "initAngle mStopPointsAngleItem = " + this.mStopPointsAngleItem, new Object[0]);
    }

    public void initValue() {
        int i10;
        C1311m0 c1311m0 = (C1311m0) Z.a.a().v(C1311m0.class);
        ArrayList arrayList = c1311m0.f21882q0;
        this.mCurSupportAutoAperture = ((Float) arrayList.get(0)).floatValue() == -1.0f;
        Float fValueOf = Float.valueOf(c1311m0.f21855c[0]);
        float[] fArr = c1311m0.f21855c;
        this.mApertureRange = Range.create(fValueOf, Float.valueOf(fArr[fArr.length - 1]));
        this.mIndexes = arrayList;
        this.mStopPointScaleValues.clear();
        this.mRulerLines.clear();
        this.mStopPointUnitRatios.clear();
        int i11 = 0;
        while (true) {
            if (i11 >= arrayList.size()) {
                break;
            }
            Float f10 = this.mIndexes.get(i11);
            this.mStopPointScaleValues.add(f10 + "");
            if (i11 == 0 && f10.floatValue() == -1.0f) {
                this.mRulerLines.add(1);
                this.mStopPointUnitRatios.add(Float.valueOf(1.0f));
            } else if (i11 == this.mIndexes.size() - 2) {
                this.mRulerLines.add(6);
                this.mStopPointUnitRatios.add(Float.valueOf(1.0f));
            } else if (i11 < this.mIndexes.size() - 1) {
                this.mRulerLines.add(5);
                this.mStopPointUnitRatios.add(Float.valueOf(1.0f));
            }
            i11++;
        }
        this.mApertureStops.clear();
        int iIntValue = 0;
        for (int i12 = 0; i12 < this.mRulerLines.size(); i12++) {
            this.mApertureStops.add(Integer.valueOf(iIntValue));
            iIntValue += this.mRulerLines.get(i12).intValue();
            if (i12 == this.mRulerLines.size() - 1) {
                this.mApertureStops.add(Integer.valueOf(iIntValue - 1));
            }
        }
        this.mUnitRatios.clear();
        if (this.mCurSupportAutoAperture) {
            float size = 100.0f / (this.mIndexes.size() - 2);
            this.mStep = size;
            this.mUnitRatios.add(Float.valueOf(AUTO_TO_FIRST_ANGLE / size));
            for (i10 = 2; i10 < this.mIndexes.size(); i10++) {
                this.mUnitRatios.add(Float.valueOf(1.0f));
            }
        } else {
            this.mStep = SCALE_START_TO_END_ANGLE / (this.mIndexes.size() - 1);
            for (int i13 = 1; i13 < this.mIndexes.size(); i13++) {
                this.mUnitRatios.add(Float.valueOf(1.0f));
            }
        }
        this.mUnitCount = 0.0f;
        for (int i14 = 0; i14 < this.mUnitRatios.size(); i14++) {
            this.mUnitCount = this.mUnitRatios.get(i14).floatValue() + this.mUnitCount;
        }
        this.mApertureIndexes = this.mIndexes;
        for (int i15 = 0; i15 < this.mRulerLines.size(); i15++) {
            this.mScaleRingStartPosition = this.mRulerLines.get(i15).intValue() + this.mScaleRingStartPosition;
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public boolean isEnable() {
        return this.mEnable;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void isLandScape(boolean z4) {
        this.mIsLandScape = z4;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public boolean isMajorTickMarkSelected(float f10, int i10) {
        if (i10 == 1 || i10 == 3) {
            this.isSupportedStopPointZoomItemSlideOn = null;
        } else {
            this.isSupportedStopPointZoomItemSlideOn = Boolean.valueOf(isSupportedZoomItemSlideOn(this.mRotateAngle, f10, this.mStopPointsAngleItem));
        }
        return this.isSupportedStopPointZoomItemSlideOn.booleanValue();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public boolean isStopPoint(int i10) {
        return this.mApertureStops.contains(Integer.valueOf(i10));
    }

    public boolean isSupportAutoAperture() {
        return this.mCurSupportAutoAperture;
    }

    public boolean isSupportedZoomItemSlideOn(float f10, float f11, List<Float> list) {
        float minRotateAngle = getMinRotateAngle();
        if ((f10 == 0.0f && f11 == 0.0f) || (f10 == minRotateAngle && f11 == minRotateAngle)) {
            return false;
        }
        boolean z4 = f10 - f11 > 0.0f;
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (z4) {
                if (f10 >= list.get(i10).floatValue() && f11 <= list.get(i10).floatValue()) {
                    return true;
                }
            } else if (f10 <= list.get(i10).floatValue() && f11 >= list.get(i10).floatValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public String mapAngleToValue(float f10) {
        float fAbs = Math.abs(f10);
        float f11 = this.mUnitCount;
        float f12 = (fAbs / (this.mStep * f11)) * f11;
        float fFloatValue = 0.0f;
        for (int i10 = 0; i10 < this.mUnitRatios.size(); i10++) {
            if (f12 <= this.mUnitRatios.get(i10).floatValue() + fFloatValue) {
                float f13 = f12 - fFloatValue;
                float fFloatValue2 = f13 / this.mUnitRatios.get(i10).floatValue();
                float fFloatValue3 = this.mApertureIndexes.get(i10 + 1).floatValue() - this.mApertureIndexes.get(i10).floatValue();
                String strValueOf = String.valueOf((fFloatValue3 * fFloatValue2) + this.mApertureIndexes.get(i10).floatValue());
                StringBuilder sbJ = j.j("mapAngleToValue currentUnit = ", f12, ", currentUnitRatios = ", fFloatValue, ", extraUnit = ");
                sbJ.append(f13);
                sbJ.append(", tempPercentage = ");
                sbJ.append(fFloatValue2);
                sbJ.append(", temp = ");
                sbJ.append(fFloatValue3);
                sbJ.append(", value = ");
                sbJ.append(strValueOf);
                Log.d(TAG, sbJ.toString(), new Object[0]);
                return strValueOf;
            }
            fFloatValue += this.mUnitRatios.get(i10).floatValue();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        r7 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a7, code lost:
    
        r1 = r3;
     */
    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float mapValueToAngle(String str) {
        float fFloatValue;
        String str2 = this.mCurrentValue;
        float fFloatValue2 = 0.0f;
        if (str2 == null) {
            return 0.0f;
        }
        if (!str2.equals(str)) {
            this.mCurrentValue = str;
        }
        float f10 = Float.parseFloat(str);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= this.mApertureIndexes.size()) {
                i11 = 0;
                break;
            }
            if (Float.compare(this.mApertureIndexes.get(i11).floatValue(), f10) == 0) {
                break;
            }
            if (Float.compare(this.mApertureIndexes.get(i11).floatValue(), f10) > 0) {
                int i12 = i11 == 0 ? 0 : i11 - 1;
                fFloatValue = (f10 - this.mApertureIndexes.get(i12).floatValue()) / (this.mApertureIndexes.get(i11).floatValue() - this.mApertureIndexes.get(i12).floatValue());
            } else {
                i11++;
            }
        }
        if (i11 != 0) {
            float fFloatValue3 = 0.0f;
            while (true) {
                if (i10 >= this.mUnitRatios.size()) {
                    break;
                }
                if (i10 != i11 - 1) {
                    fFloatValue3 += this.mUnitRatios.get(i10).floatValue();
                    i10++;
                } else if (fFloatValue == 0.0f) {
                    fFloatValue2 = this.mUnitRatios.get(i10).floatValue() + fFloatValue3;
                }
            }
        }
        return (-(fFloatValue2 + fFloatValue)) * this.mStep;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public void onCustomWheelScroll(boolean z4) {
        onPositionSelect(mapValueToAngle(((C1311m0) Z.a.a().v(C1311m0.class)).getComponentNextValue(this.mCurrentMode, z4)), 8, 5);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void onPositionSelect(float f10, int i10, int i11) {
        float fSnapHelperTransform = snapHelperTransform(f10);
        float fSnapHelperTransform2 = snapHelperTransform(-this.mFinalScaleRingStartAngle);
        boolean zIsSupportedZoomItemSlideOn = isSupportedZoomItemSlideOn(this.mRotateAngle, f10, this.mAngleItem);
        boolean z4 = this.mRotateAngle - f10 > 0.0f;
        if (i10 != 1 && i10 != 3) {
            this.mRotateAngle = f10;
        }
        String strMapAngleToValue = mapAngleToValue(this.mRotateAngle);
        String strMapAngleToValue2 = mapAngleToValue(fSnapHelperTransform);
        String strMapAngleToValue3 = mapAngleToValue(fSnapHelperTransform2);
        StringBuilder sbG = P.g("onPositionSelect value = ", strMapAngleToValue, ", tempValue = ", strMapAngleToValue2, ", mCurrentValue = ");
        X.o(sbG, this.mCurrentValue, ", scaleRingStartValue = ", strMapAngleToValue3, ", mRotateAngle = ");
        sbG.append(this.mRotateAngle);
        Log.d(TAG, sbG.toString(), new Object[0]);
        if (this.mStopPointValueListener == null || strMapAngleToValue2 == null || strMapAngleToValue == null || strMapAngleToValue3 == null) {
            return;
        }
        if (zIsSupportedZoomItemSlideOn && i10 != 1) {
            this.mCurrentValue = strMapAngleToValue2;
            float f11 = Float.parseFloat(strMapAngleToValue2);
            float f12 = Float.parseFloat(strMapAngleToValue3);
            boolean zContains = this.mIndexes.contains(Float.valueOf(f11));
            if (f11 <= f12) {
                this.mStopPointValueListener.onApertureItemSlideOn(zContains);
            } else if (zIsSupportedZoomItemSlideOn) {
                this.mStopPointValueListener.onApertureItemSlideOn(true);
            }
        }
        this.mStopPointValueListener.onApertureDataChanged(strMapAngleToValue, i10, z4, zIsSupportedZoomItemSlideOn);
    }

    @JacocoIgnore(ignore = false, key = "!isSupportedOpticalZoom", type = 0)
    public void onPositionSelectWithoutSetting(float f10, int i10, int i11) {
        float fSnapHelperTransform = snapHelperTransform(f10);
        float fSnapHelperTransform2 = snapHelperTransform(-this.mFinalScaleRingStartAngle);
        float f11 = this.mRotateAngle;
        boolean z4 = f11 - f10 > 0.0f;
        boolean zIsSupportedZoomItemSlideOn = isSupportedZoomItemSlideOn(f11, f10, this.mAngleItem);
        if (i10 == 1 || i10 == 3) {
            this.mRotateAngle = fSnapHelperTransform;
        } else {
            this.mRotateAngle = f10;
        }
        String strMapAngleToValue = mapAngleToValue(this.mRotateAngle);
        String strMapAngleToValue2 = mapAngleToValue(fSnapHelperTransform);
        String strMapAngleToValue3 = mapAngleToValue(fSnapHelperTransform2);
        StringBuilder sbG = P.g("onPositionSelectWithoutSetting value = ", strMapAngleToValue, ", tempValue = ", strMapAngleToValue2, ", mCurrentValue = ");
        X.o(sbG, this.mCurrentValue, ", scaleRingStartValue = ", strMapAngleToValue3, ", mRotateAngle = ");
        sbG.append(this.mRotateAngle);
        Log.d(TAG, sbG.toString(), new Object[0]);
        if (this.mListener == null || strMapAngleToValue2 == null || strMapAngleToValue == null || strMapAngleToValue3 == null) {
            return;
        }
        if (zIsSupportedZoomItemSlideOn) {
            this.mCurrentValue = strMapAngleToValue2;
            float f12 = Float.parseFloat(strMapAngleToValue2);
            float f13 = Float.parseFloat(strMapAngleToValue3);
            boolean zContains = this.mIndexes.contains(Float.valueOf(f12));
            if (f12 <= f13) {
                this.mListener.onApertureItemSlideOn(zContains);
            } else if (zIsSupportedZoomItemSlideOn) {
                this.mListener.onApertureItemSlideOn(true);
            }
        }
        if (i10 == 1) {
            this.mListener.onApertureDataChanged(String.valueOf(Math.round(Float.parseFloat(strMapAngleToValue2) * 100.0f) / 100.0f), i10, z4, zIsSupportedZoomItemSlideOn);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void setEnable(boolean z4) {
        this.mEnable = z4;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void setIsSpeedDown(boolean z4, boolean z7) {
        this.mStopPointValueListener.setApertureIsSpeedDown(z4, z7);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void setIsSpeedUp(boolean z4) {
        this.mStopPointValueListener.setApertureIsSpeedUp(z4);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void setStopPointEquivalentFocalLengthValue(Pair<List<String>, List<Integer>> pair) {
    }

    public float snapHelperTransform(float f10) {
        int iFloatValue;
        int i10;
        float fAbs = Math.abs(f10);
        float f11 = this.mUnitCount;
        float f12 = (fAbs / (this.mStep * f11)) * f11;
        int i11 = 0;
        float fFloatValue = 0.0f;
        int i12 = 0;
        while (i12 < this.mUnitRatios.size()) {
            if (f12 <= this.mUnitRatios.get(i12).floatValue() + fFloatValue) {
                if (i12 >= 1 || this.mScaleRingStartPosition == 0) {
                    List<Float> list = this.mApertureIndexes;
                    iFloatValue = (list == null || i12 >= list.size() || (i10 = i12 + 1) >= this.mApertureIndexes.size()) ? 5 : (int) ((this.mApertureIndexes.get(i10).floatValue() - this.mApertureIndexes.get(i12).floatValue()) * 10.0f);
                } else {
                    iFloatValue = this.mRulerLines.get(i12).intValue();
                }
                float fFloatValue2 = this.mUnitRatios.get(i12).floatValue() / iFloatValue;
                while (true) {
                    if (i11 >= iFloatValue) {
                        break;
                    }
                    float f13 = (i11 * fFloatValue2) + fFloatValue;
                    if (f12 >= f13) {
                        float f14 = ((i11 + 1) * fFloatValue2) + fFloatValue;
                        if (f12 <= f14) {
                            f12 = f12 <= (fFloatValue2 / 2.0f) + f13 ? f13 : f14;
                        }
                    }
                    i11++;
                }
                float f15 = this.mUnitCount;
                return f15 * this.mStep * (f12 / f15) * (-1.0f);
            }
            fFloatValue += this.mUnitRatios.get(i12).floatValue();
            i12++;
        }
        return 0.0f;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void updateAngleSelect(float f10) {
        this.mRotateAngle = f10;
        Log.d(TAG, "updateAngleSelect mRotateAngle = " + this.mRotateAngle, new Object[0]);
    }
}
