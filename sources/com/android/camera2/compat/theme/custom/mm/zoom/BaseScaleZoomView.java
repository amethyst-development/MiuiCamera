package com.android.camera2.compat.theme.custom.mm.zoom;

import A.C0542c0;
import A.C0644w3;
import Ag.a;
import Y.d;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.LongExposureModule;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter;
import g6.C2634a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseScaleZoomView extends View {
    protected static final int DAMPING_VALUE = 18;
    protected static final int PIXELS_PER_SECOND = 1000;
    private static final String TAG = "BaseScaleZoomView";
    public static final int TOUCH_STATE_CLICK = 1;
    public static final int TOUCH_STATE_IDLE = 0;
    public static final int TOUCH_STATE_SCROLL = 2;
    private ValueAnimator mAnimator;
    private float mCenterPoint;
    protected float mCheckedAt;
    protected float mCheckedAtX;
    protected float mCheckedAtY;
    protected float mCurrentAngle;
    protected int mCurrentMode;
    protected float mDelta;
    protected float mDistance;
    protected float mDown;
    private float mDownAngle;
    protected float mDownX;
    protected float mDownY;
    protected BaseScaleZoomDrawAdapter mDrawAdapter;
    protected boolean mIsInRecording;
    protected boolean mIsMajorTickMarkSelected;
    protected boolean mIsRLT;
    protected boolean mIsSupportZoomPanelInRecording;
    protected boolean mIsSupportedTouchEvent;
    protected boolean mIsVertical;
    private boolean mIsZoomPanelExpanding;
    protected boolean mIsZoomPanelZooming;
    protected float mMinRotateAngle;
    protected float mPreTemp;
    protected float mScaleViewDisplayWidth;
    protected float mScaleViewSweepAngle;
    protected float mSpeedupCoef;
    protected float mTotalDistance;
    protected AbstractC1571c.e mTouchUpStateListener;
    protected VelocityTracker mVelocityTracker;

    public static abstract class BaseScaleZoomDrawAdapter {
        protected float mDegree;
        protected float mDrawArcStartAngle;
        protected int mDrawableHeight;
        protected Paint mDrawablePaint;
        protected int mDrawableWidth;
        protected float mEachUnitAngle;
        protected TextPaint mFocusLengthValueAndDotPaint;
        protected TextPaint mFocusLengthValuePaint;
        protected float mFocusLengthValueSize;
        protected boolean mIsShowStrokeArc;
        protected float mLatestDegree;
        protected int mLineHeight;
        protected int mLineRadius;
        protected int mLineWidth;
        protected Paint mMiddleBgPaint;
        protected Path mMiddleBgPath;
        protected double mMiddleDisplayRadius;
        protected double mMiddleHalfSweepAngle;
        protected float mMiddleRectBottom;
        protected RectF mMiddleRectF;
        protected float mMiddleRectLeft;
        protected int mMiddleRectRadius;
        protected float mMiddleRectRight;
        protected float mMiddleRectTop;
        protected int mMiddleRectWidth;
        protected float mMiddleStartAngle;
        protected float mMiddleSweepAngle;
        protected double mMiddleTan;
        protected Paint mNormalLinePaint;
        protected int mOutterArcViewHeight;
        protected Paint mOutterBgPaint;
        protected Path mOutterBgPath;
        protected int mOutterDisplayRadius;
        protected double mOutterHalfSweepAngle;
        protected int mOutterRectBottom;
        protected int mOutterRectLeft;
        protected int mOutterRectRadius;
        protected int mOutterRectRight;
        protected int mOutterRectTop;
        protected int mOutterRectWidth;
        protected float mOutterStartAngle;
        protected float mOutterSweepAngle;
        protected double mOutterTan;
        protected int mOutterToMiddleGap;
        protected float mRotateX;
        protected float mRotateY;
        protected float mScaleLineBottom;
        protected float mScaleLineLeft;
        protected RectF mScaleLineRect;
        protected float mScaleLineRight;
        protected int mScaleLineToFocusLengthGap;
        protected int mScaleLineToFocusLensGap;
        protected int mScaleLineToScaleValueGap;
        protected float mScaleLineTop;
        protected Paint mScaleRingPaint;
        protected int mScaleRingWidth;
        protected RectF mScaleStopPointLineRect;
        protected Paint mScaleStorkePaint;
        protected float mScaleStrokeWidth;
        protected float mScaleValueBottom;
        protected float mScaleValueLeft;
        protected TextPaint mScaleValuePaint;
        protected int mScaleValueTextColor;
        protected float mScaleValueTextSize;
        protected int mSelectedLineExtra;
        protected int mSelectedLineHeight;
        protected Paint mSelectedLinePaint;
        protected RectF mSelectedLineRect;
        protected int mSelectedLineWidth;
        protected Paint mStopPoinLinetPaint;
        protected int mStopPointLineHeight;
        protected int mStopPointLineWidth;
        protected RectF mStrokeArcLineRect;
        protected float mUnitCount;
        protected float mZoomRatioMax;
        protected float mZoomRatioMin;
        protected int mScaleValueHeight = 37;
        protected int mFocusLengthHeight = 32;
        protected float mRotateAngle = -1.0f;
        protected int mRotateAlpha = 255;
        protected boolean mIsVerType = false;
        protected boolean mIsRtl = false;
        protected boolean mIsVerClockwise = false;
        protected boolean mIsSmallSize = false;
        protected boolean mIsVerSmallSize = false;
        protected final float SCALE_START_TO_END_ANGLE = 140.0f;
        private SparseArray<Bitmap> mBitmaps = new SparseArray<>();
        protected List<Float> mFocalLensAnimeZoom = new ArrayList();
        protected SparseArray<StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint> mFocalLensAnimeZoomIndex = new SparseArray<>();
        protected float mMainAnimeZoom = 1.0f;
        protected int mGapLineIndex = -1;
        public boolean mIsNonSAT = false;
        protected HashMap<String, Matrix> mScaleTextCoordinate = new HashMap<>();
        protected Rect textRect = new Rect();
        protected float mTouchHalfWidth = 30.0f;
        protected float mTouchHalfHeight = 30.0f * 2.0f;
        protected boolean mIsZoomPanelExpanding = false;

        private void drawArc(Canvas canvas, int i10) {
            if (i10 != 0) {
                canvas.drawArc(this.mMiddleRectF, this.mDrawArcStartAngle, getItemAngle(i10), false, this.mScaleRingPaint);
            }
            canvas.rotate(getItemAngle(i10), this.mRotateX, this.mRotateY);
            if (isStopPoint(i10)) {
                RectF rectF = this.mScaleStopPointLineRect;
                int i11 = this.mLineRadius;
                canvas.drawRoundRect(rectF, i11, i11, this.mStopPoinLinetPaint);
            } else {
                RectF rectF2 = this.mScaleLineRect;
                int i12 = this.mLineRadius;
                canvas.drawRoundRect(rectF2, i12, i12, isHighLightStopPoint(i10) ? this.mStopPoinLinetPaint : this.mNormalLinePaint);
            }
        }

        private void drawDrawable(Canvas canvas, int i10) {
            Drawable drawable = getDrawable(i10);
            if (drawable != null) {
                if (this.mIsVerType) {
                    int iCenterY = (int) this.mScaleLineRect.centerY();
                    int i11 = this.mDrawableHeight;
                    int i12 = iCenterY - (i11 / 2);
                    int i13 = ((int) this.mScaleLineRect.left) - this.mScaleLineToScaleValueGap;
                    int i14 = this.mDrawableWidth;
                    int i15 = i13 - i14;
                    int i16 = i14 + i15;
                    drawable.setBounds(i15, i12, i16, i11 + i12);
                    canvas.save();
                    canvas.rotate(90.0f, (i15 + i16) / 2.0f, (i12 + r1) / 2.0f);
                    drawable.draw(canvas);
                    canvas.restore();
                    return;
                }
                RectF rectF = this.mScaleLineRect;
                int i17 = ((int) rectF.bottom) + this.mScaleLineToScaleValueGap;
                int i18 = this.mDrawableHeight + i17;
                int i19 = (int) rectF.left;
                int i20 = this.mDrawableWidth;
                int i21 = i19 - (i20 / 2);
                drawable.setBounds(i21, i17, i20 + i21, i18);
                canvas.save();
                drawable.setAlpha(getRotateAlpha());
                canvas.rotate(this.mDegree, (i21 + r3) / 2, (i17 + i18) / 2);
                drawable.draw(canvas);
                canvas.restore();
            }
        }

        private void drawNormalPhoneScaleValue(Canvas canvas, int i10, String str, float f10, float f11, String str2, float f12, float f13) {
            int iMax;
            int iMax2;
            int i11 = (((int) this.mDegree) << 10) | i10;
            Bitmap bitmapCreateBitmap = this.mBitmaps.get(i11);
            float f14 = this.mDegree;
            if (f14 == 0.0f || f14 == 180.0f) {
                iMax = Math.max((int) f10, (int) f12);
                iMax2 = (int) (f11 + f13);
            } else {
                iMax = (int) (str2 != null ? (this.mScaleLineToFocusLengthGap * 1.5f) + f12 : f10);
                iMax2 = Math.max((int) f11, (int) f13);
            }
            if (bitmapCreateBitmap == null || !this.mFocalLensAnimeZoom.isEmpty()) {
                bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
                this.mBitmaps.put(i11, bitmapCreateBitmap);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                if (str != null) {
                    int i12 = (int) this.mDegree;
                    if (i12 == 0) {
                        canvas2.drawText(str, (bitmapCreateBitmap.getWidth() / 2) - (f10 / 2.0f), Math.abs(this.mScaleValuePaint.getFontMetricsInt().top), this.mScaleValuePaint);
                        if (str2 != null) {
                            float width = (bitmapCreateBitmap.getWidth() / 2) - (f12 / 2.0f);
                            float fAbs = (Math.abs(this.mFocusLengthValuePaint.ascent() - this.mFocusLengthValuePaint.descent()) / 2.0f) + this.mScaleLineToFocusLengthGap;
                            if (!this.mFocalLensAnimeZoom.isEmpty()) {
                                int focusLengthAlpha = getFocusLengthAlpha(i10, false);
                                if (isPositionSupportFocalAnime(i10)) {
                                    this.mFocusLengthValuePaint.setAlpha(focusLengthAlpha);
                                } else {
                                    this.mFocusLengthValuePaint.setAlpha(100);
                                }
                            }
                            canvas2.drawText(str2, width, fAbs, this.mFocusLengthValuePaint);
                        }
                    } else if (i12 == 90) {
                        canvas2.drawText(str, 0.0f, ((bitmapCreateBitmap.getHeight() / 2) - ((this.mScaleValuePaint.getFontMetricsInt().bottom - this.mScaleValuePaint.getFontMetricsInt().top) / 2)) - this.mScaleValuePaint.getFontMetricsInt().top, this.mScaleValuePaint);
                        if (str2 != null) {
                            float f15 = this.mScaleLineToFocusLengthGap * 1.5f;
                            float height = ((bitmapCreateBitmap.getHeight() / 2) - ((this.mFocusLengthValuePaint.getFontMetricsInt().bottom - this.mFocusLengthValuePaint.getFontMetricsInt().top) / 2)) - this.mFocusLengthValuePaint.getFontMetricsInt().top;
                            if (!this.mFocalLensAnimeZoom.isEmpty()) {
                                int focusLengthAlpha2 = getFocusLengthAlpha(i10, false);
                                if (isPositionSupportFocalAnime(i10)) {
                                    this.mFocusLengthValuePaint.setAlpha(focusLengthAlpha2);
                                } else {
                                    this.mFocusLengthValuePaint.setAlpha(100);
                                }
                            }
                            canvas2.drawText(str2, f15, height, this.mFocusLengthValuePaint);
                        }
                    } else if (i12 != 180) {
                        if (i12 == 270) {
                            if (str2 != null) {
                                float height2 = ((bitmapCreateBitmap.getHeight() / 2) - ((this.mFocusLengthValuePaint.getFontMetricsInt().bottom - this.mFocusLengthValuePaint.getFontMetricsInt().top) / 2)) - this.mFocusLengthValuePaint.getFontMetricsInt().top;
                                if (!this.mFocalLensAnimeZoom.isEmpty()) {
                                    int focusLengthAlpha3 = getFocusLengthAlpha(i10, false);
                                    if (isPositionSupportFocalAnime(i10)) {
                                        this.mFocusLengthValuePaint.setAlpha(focusLengthAlpha3);
                                    } else {
                                        this.mFocusLengthValuePaint.setAlpha(100);
                                    }
                                }
                                canvas2.drawText(str2, 0.0f, height2, this.mFocusLengthValuePaint);
                                canvas2.drawText(str, bitmapCreateBitmap.getWidth() - f10, ((bitmapCreateBitmap.getHeight() / 2) - ((this.mScaleValuePaint.getFontMetricsInt().bottom - this.mScaleValuePaint.getFontMetricsInt().top) / 2)) - this.mScaleValuePaint.getFontMetricsInt().top, this.mScaleValuePaint);
                            } else {
                                canvas2.drawText(str, 0.0f, ((bitmapCreateBitmap.getHeight() / 2) - ((this.mScaleValuePaint.getFontMetricsInt().bottom - this.mScaleValuePaint.getFontMetricsInt().top) / 2)) - this.mScaleValuePaint.getFontMetricsInt().top, this.mScaleValuePaint);
                            }
                        }
                    } else if (str2 != null) {
                        float width2 = (bitmapCreateBitmap.getWidth() / 2) - (f12 / 2.0f);
                        float fAbs2 = Math.abs(this.mFocusLengthValuePaint.getFontMetricsInt().top);
                        if (!this.mFocalLensAnimeZoom.isEmpty()) {
                            int focusLengthAlpha4 = getFocusLengthAlpha(i10, false);
                            if (isPositionSupportFocalAnime(i10)) {
                                this.mFocusLengthValuePaint.setAlpha(focusLengthAlpha4);
                            } else {
                                this.mFocusLengthValuePaint.setAlpha(100);
                            }
                        }
                        canvas2.drawText(str2, width2, fAbs2, this.mFocusLengthValuePaint);
                        canvas2.drawText(str, (bitmapCreateBitmap.getWidth() / 2) - (f10 / 2.0f), (Math.abs(this.mFocusLengthValuePaint.ascent() - this.mFocusLengthValuePaint.descent()) / 2.0f) + this.mScaleLineToFocusLengthGap, this.mScaleValuePaint);
                    } else {
                        canvas2.drawText(str, (bitmapCreateBitmap.getWidth() / 2) - (f10 / 2.0f), Math.abs(this.mScaleValuePaint.getFontMetricsInt().top), this.mScaleValuePaint);
                    }
                }
            }
            Matrix matrix = new Matrix();
            float f16 = iMax / 2.0f;
            this.mScaleValueLeft = this.mScaleLineLeft - f16;
            this.mScaleValueBottom = this.mScaleLineTop + this.mLineHeight + this.mScaleLineToScaleValueGap;
            matrix.postRotate(this.mDegree, iMax / 2, iMax2 / 2);
            float f17 = this.mDegree;
            if (f17 == 0.0f || f17 == 180.0f) {
                matrix.postTranslate(this.mScaleValueLeft, this.mScaleValueBottom);
            } else {
                matrix.postTranslate(this.mScaleValueLeft, this.mScaleValueBottom + ((iMax - iMax2) / 2));
            }
            this.mDrawablePaint.setAlpha(getRotateAlpha());
            float f18 = this.mScaleValueLeft + f16;
            if (str != null && !ismIsZoomPanelExpanding()) {
                Rect rect = this.textRect;
                float f19 = this.mTouchHalfWidth;
                float f20 = this.mScaleValueBottom;
                float f21 = this.mTouchHalfHeight;
                rect.set((int) (f18 - f19), (int) (f20 - f21), (int) (f18 + f19), (int) (f20 + f21));
                Matrix matrix2 = new Matrix();
                matrix2.set(canvas.getMatrix());
                this.mScaleTextCoordinate.put(str, matrix2);
            }
            canvas.drawBitmap(bitmapCreateBitmap, matrix, this.mDrawablePaint);
        }

        private void drawScaleLine(Canvas canvas, int i10, RectF rectF) {
            canvas.rotate(getItemAngle(i10), this.mRotateX, this.mRotateY);
            if (i10 == this.mGapLineIndex - 1) {
                return;
            }
            int i11 = this.mLineRadius;
            canvas.drawRoundRect(rectF, i11, i11, isHighLightStopPoint(i10) ? this.mStopPoinLinetPaint : this.mNormalLinePaint);
        }

        private void drawStopPointScaleLine(Canvas canvas, int i10, RectF rectF) {
            canvas.rotate(getItemAngle(i10), this.mRotateX, this.mRotateY);
            if (i10 == this.mGapLineIndex - 1) {
                return;
            }
            int i11 = this.mLineRadius;
            canvas.drawRoundRect(rectF, i11, i11, this.mStopPoinLinetPaint);
        }

        public void draw(Canvas canvas, Context context) {
            canvas.save();
            for (int i10 = 0; i10 < getItemCount(); i10++) {
                if (getItemType(i10) == 1) {
                    drawArc(canvas, i10);
                } else if (isStopPoint(i10)) {
                    drawStopPointScaleLine(canvas, i10, this.mScaleStopPointLineRect);
                } else {
                    drawScaleLine(canvas, i10, this.mScaleLineRect);
                }
                drawDrawable(canvas, i10);
                drawScaleValue(canvas, i10);
            }
            canvas.restore();
            RectF rectF = this.mSelectedLineRect;
            int i11 = this.mLineRadius;
            canvas.drawRoundRect(rectF, i11, i11, this.mSelectedLinePaint);
            if (this.mIsShowStrokeArc) {
                drawStrokeArcLine(canvas);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0081  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drawScaleValue(Canvas canvas, int i10) {
            float f10;
            float f11;
            StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint zoomStopPoint;
            float fMeasureText;
            int i11;
            int i12;
            float fMeasureText2;
            float f12;
            String scaleTextValue = getScaleTextValue(i10);
            String focusLengthTextView = getFocusLengthTextView(i10);
            if (scaleTextValue == null && focusLengthTextView == null) {
                return;
            }
            if (scaleTextValue != null) {
                fMeasureText = this.mScaleValuePaint.measureText(scaleTextValue);
                i11 = this.mScaleValuePaint.getFontMetricsInt().bottom;
                i12 = this.mScaleValuePaint.getFontMetricsInt().top;
            } else {
                if (this.mFocalLensAnimeZoom.isEmpty() || !isPositionSupportFocalAnime(i10) || (zoomStopPoint = this.mFocalLensAnimeZoomIndex.get(i10)) == null) {
                    f10 = 0.0f;
                    f11 = 0.0f;
                    if (focusLengthTextView == null) {
                        fMeasureText2 = this.mFocusLengthValuePaint.measureText(focusLengthTextView);
                        f12 = this.mFocusLengthValuePaint.getFontMetricsInt().bottom - this.mFocusLengthValuePaint.getFontMetricsInt().top;
                    } else {
                        fMeasureText2 = 0.0f;
                        f12 = 0.0f;
                    }
                    if (!this.mIsVerType || this.mIsVerSmallSize || this.mIsSmallSize) {
                        drawVerTypeOrSmallSizeScaleValue(canvas, i10, scaleTextValue, f10, f11, focusLengthTextView, fMeasureText2, f12);
                    } else {
                        drawNormalPhoneScaleValue(canvas, i10, scaleTextValue, f10, f11, focusLengthTextView, fMeasureText2, f12);
                        return;
                    }
                }
                fMeasureText = this.mScaleValuePaint.measureText(String.valueOf(zoomStopPoint.getZoomRatio()));
                i11 = this.mScaleValuePaint.getFontMetricsInt().bottom;
                i12 = this.mScaleValuePaint.getFontMetricsInt().top;
            }
            float f13 = i11 - i12;
            f10 = fMeasureText;
            f11 = f13;
            if (focusLengthTextView == null) {
            }
            if (this.mIsVerType) {
            }
            drawVerTypeOrSmallSizeScaleValue(canvas, i10, scaleTextValue, f10, f11, focusLengthTextView, fMeasureText2, f12);
        }

        public void drawStrokeArcLine(Canvas canvas) {
            canvas.drawArc(this.mStrokeArcLineRect, this.mOutterStartAngle, this.mOutterSweepAngle, false, this.mScaleStorkePaint);
        }

        public void drawVerTypeOrSmallSizeScaleValue(Canvas canvas, int i10, String str, float f10, float f11, String str2, float f12, float f13) {
            Bitmap bitmapCreateBitmap = this.mBitmaps.get(i10);
            int i11 = f10 > f12 ? (int) f10 : (int) f12;
            int i12 = (int) (f13 + f11);
            this.mScaleValueLeft = this.mScaleLineLeft - (i11 / 2.0f);
            float f14 = this.mScaleLineTop + this.mLineHeight;
            int i13 = this.mScaleLineToScaleValueGap;
            this.mScaleValueBottom = f14 + i13;
            if (this.mIsSmallSize || this.mIsVerType) {
                int i14 = (int) (f10 + f12);
                i11 = i14 + i13;
                i12 = i14 + i13;
                if (this.mScaleLineToFocusLengthGap == 0) {
                    i11 = f10 < f11 ? (int) f11 : (int) f10;
                    i12 = f10 < f11 ? (int) f11 : (int) f10;
                }
            }
            if (bitmapCreateBitmap == null || !this.mFocalLensAnimeZoom.isEmpty()) {
                bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
                this.mBitmaps.put(i10, bitmapCreateBitmap);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                float width = 0.0f;
                if (str != null) {
                    float width2 = (bitmapCreateBitmap.getWidth() / 2) - (f10 / 2.0f);
                    float fAbs = Math.abs(this.mScaleValuePaint.getFontMetricsInt().top);
                    if (this.mIsVerType) {
                        width2 = bitmapCreateBitmap.getWidth() - f10;
                        fAbs = (Math.abs(this.mScaleValuePaint.getFontMetricsInt().top) / 2) + (bitmapCreateBitmap.getHeight() / 2);
                    }
                    if (this.mIsVerSmallSize) {
                        width2 = 0.0f;
                    }
                    if (this.mIsSmallSize) {
                        canvas2.rotate(this.mDegree, bitmapCreateBitmap.getWidth() / 2, bitmapCreateBitmap.getHeight() / 2);
                        fAbs = (Math.abs(this.mFocusLengthValuePaint.getFontMetricsInt().top) / 2) + (bitmapCreateBitmap.getHeight() / 2);
                        width2 = 0.0f;
                    }
                    canvas2.drawText(str, width2, fAbs, this.mScaleValuePaint);
                }
                if (str2 != null) {
                    float width3 = (bitmapCreateBitmap.getWidth() / 2) - (f12 / 2.0f);
                    float fAbs2 = (Math.abs(this.mFocusLengthValuePaint.ascent() - this.mFocusLengthValuePaint.descent()) / 2.0f) + this.mScaleLineToFocusLengthGap;
                    if (this.mIsVerType) {
                        fAbs2 = (Math.abs(this.mFocusLengthValuePaint.getFontMetricsInt().top) / 2) + (bitmapCreateBitmap.getHeight() / 2);
                    } else {
                        width = width3;
                    }
                    if (this.mIsVerSmallSize) {
                        width = bitmapCreateBitmap.getWidth() - f12;
                    }
                    if (this.mIsSmallSize) {
                        width = f10 + this.mScaleLineToScaleValueGap;
                        fAbs2 = (Math.abs(this.mFocusLengthValuePaint.getFontMetricsInt().top) / 2) + (bitmapCreateBitmap.getHeight() / 2);
                    }
                    if (!this.mFocalLensAnimeZoom.isEmpty()) {
                        int focusLengthAlpha = getFocusLengthAlpha(i10, false);
                        if (isPositionSupportFocalAnime(i10)) {
                            this.mFocusLengthValuePaint.setAlpha(focusLengthAlpha);
                        } else {
                            this.mFocusLengthValuePaint.setAlpha(100);
                        }
                    }
                    canvas2.drawText(str2, width, fAbs2, this.mFocusLengthValuePaint);
                }
            }
            if (this.mIsVerType) {
                this.mScaleValueLeft = (this.mScaleLineLeft - this.mScaleLineToScaleValueGap) - bitmapCreateBitmap.getWidth();
                this.mScaleValueBottom = this.mScaleLineRect.centerY() - (bitmapCreateBitmap.getHeight() / 2.0f);
            }
            if (this.mIsVerSmallSize) {
                this.mScaleValueLeft = this.mScaleLineLeft + this.mLineHeight + this.mScaleLineToScaleValueGap;
            }
            if (this.mIsSmallSize) {
                this.mScaleValueLeft = this.mScaleLineLeft - (i11 / 2.0f);
            }
            float f15 = (f10 / 2.0f) + (i11 / 2.0f) + this.mScaleValueLeft;
            float f16 = (i12 / 2.0f) + this.mScaleValueBottom;
            if (str != null) {
                Rect rect = this.textRect;
                float f17 = this.mTouchHalfHeight;
                float f18 = this.mTouchHalfWidth;
                rect.set((int) (f15 - f17), (int) (f16 - f18), (int) (f15 + f17), (int) (f16 + f18));
                Matrix matrix = new Matrix();
                matrix.set(canvas.getMatrix());
                this.mScaleTextCoordinate.put(str, matrix);
            }
            canvas.drawBitmap(bitmapCreateBitmap, this.mScaleValueLeft, this.mScaleValueBottom, this.mDrawablePaint);
        }

        public abstract float getCurrentAngle();

        public abstract Drawable getDrawable(int i10);

        public abstract Rect getDrawableDestRect(int i10);

        public abstract Rect getDrawableSrcRect(int i10);

        public abstract Bitmap getDrawableView(int i10);

        /* JADX WARN: Removed duplicated region for block: B:86:0x01be  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x01e1  */
        @JacocoForceIgnore
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int getFocusLengthAlpha(int i10, boolean z4) {
            int iAbs;
            int i11;
            int i12 = 100;
            if (!isPositionSupportFocalAnime(i10)) {
                return z4 ? 0 : 100;
            }
            float f10 = this.mMainAnimeZoom;
            float fZ = a.z(this.mFocalLensAnimeZoom.get(0).floatValue());
            int i13 = 1;
            float fZ2 = a.z(this.mFocalLensAnimeZoom.get(1).floatValue());
            float fMapValueToAngle = mapValueToAngle(String.valueOf(fZ));
            float fMapValueToAngle2 = mapValueToAngle(String.valueOf(fZ2));
            boolean z7 = f10 != fZ;
            while (true) {
                if (i13 >= this.mFocalLensAnimeZoom.size()) {
                    break;
                }
                float f11 = Float.parseFloat(mapAngleToValue(this.mRotateAngle));
                if (f11 >= a.z(this.mFocalLensAnimeZoom.get(i13).floatValue()) && f11 <= a.z(this.mFocalLensAnimeZoom.get(i13).floatValue()) && i13 + 1 < this.mFocalLensAnimeZoom.size()) {
                    fZ = a.z(this.mFocalLensAnimeZoom.get(i13 - 1).floatValue());
                    fZ2 = a.z(this.mFocalLensAnimeZoom.get(i13).floatValue());
                    fMapValueToAngle = mapValueToAngle(String.valueOf(fZ));
                    fMapValueToAngle2 = mapValueToAngle(String.valueOf(fZ2));
                    break;
                }
                i13++;
            }
            float f12 = this.mRotateAngle;
            if (f12 > fMapValueToAngle || f12 <= fMapValueToAngle2) {
                if (!z7 && f12 <= fMapValueToAngle2) {
                    float f13 = fMapValueToAngle2 - fMapValueToAngle;
                    if (f12 > fMapValueToAngle2 + f13) {
                        iAbs = (int) ((Math.abs(f12 - fMapValueToAngle2) / Math.abs(f13)) * 100);
                        if (Float.parseFloat(getScaleTextValue(i10)) == fZ2) {
                            if (iAbs >= 50) {
                                if (!z4) {
                                    return 0;
                                }
                                return i12;
                            }
                            i11 = (int) (iAbs * 2.0f);
                            if (z4) {
                                return i11;
                            }
                            return 100 - i11;
                        }
                        if (Float.parseFloat(getScaleTextValue(i10)) == fZ) {
                            if (iAbs >= 50) {
                                if (z4) {
                                    return 0;
                                }
                                return i12;
                            }
                            i11 = (int) (iAbs * 2.0f);
                            if (!z4) {
                                return i11;
                            }
                            return 100 - i11;
                        }
                    }
                }
                if (z7) {
                    float f14 = fMapValueToAngle2 - fMapValueToAngle;
                    float f15 = fMapValueToAngle - f14;
                    if (f12 > f15 || f12 <= fMapValueToAngle) {
                        for (int i14 = 0; i14 < this.mFocalLensAnimeZoom.size(); i14++) {
                            float fFloatValue = this.mFocalLensAnimeZoom.get(i14).floatValue();
                            if (Float.parseFloat(getScaleTextValue(i10)) == f10) {
                                if (z4) {
                                    i12 = 0;
                                }
                            } else if (Float.parseFloat(getScaleTextValue(i10)) != fFloatValue || z4) {
                            }
                        }
                    } else {
                        iAbs = (int) ((Math.abs(f12 - f15) / Math.abs(f14)) * 100);
                        if (Float.parseFloat(getScaleTextValue(i10)) == fZ) {
                            if (iAbs > 50) {
                                i11 = (int) ((iAbs * 2.0f) - 100.0f);
                                if (!z4) {
                                    return i11;
                                }
                                return 100 - i11;
                            }
                            if (!z4) {
                                return 0;
                            }
                        } else if (Float.parseFloat(getScaleTextValue(i10)) == fZ2) {
                            if (iAbs > 50) {
                                i11 = (int) ((iAbs * 2.0f) - 100.0f);
                                if (z4) {
                                    return i11;
                                }
                                return 100 - i11;
                            }
                            if (z4) {
                                return 0;
                            }
                        }
                    }
                }
                return i12;
            }
            iAbs = (int) ((Math.abs(f12 - fMapValueToAngle) / Math.abs(fMapValueToAngle2 - fMapValueToAngle)) * 100);
            if (Float.parseFloat(getScaleTextValue(i10)) == fZ) {
                if (z4) {
                    if (iAbs <= 25) {
                        return 0;
                    }
                    return (int) ((((double) iAbs) * 1.5d) - 37.0d);
                }
                if (iAbs >= 50) {
                    return 0;
                }
                return 100 - ((int) (iAbs * 2.0f));
            }
            if (Float.parseFloat(getScaleTextValue(i10)) == fZ2) {
                if (z4) {
                    if (iAbs >= 50) {
                        return 0;
                    }
                    return 100 - ((int) (iAbs * 2.0f));
                }
                if (iAbs <= 25) {
                    return 0;
                }
                return (int) ((((double) iAbs) * 1.5d) - 37.0d);
            }
            return iAbs;
        }

        public abstract String getFocusLengthTextView(int i10);

        public abstract float getInitAngle();

        public abstract float getItemAngle(int i10);

        public abstract int getItemCount();

        public abstract int getItemType(int i10);

        public float getLatestRotate() {
            return this.mLatestDegree;
        }

        public abstract float getMinRotateAngle();

        public abstract float getNextAngle(boolean z4);

        public abstract int getOutterRectRadius();

        public abstract float[] getPositionXY();

        public float getRotate() {
            return this.mDegree;
        }

        public int getRotateAlpha() {
            return this.mRotateAlpha;
        }

        public abstract float getRotateAngle();

        public abstract int[] getScaleLineViewCirclePoint();

        public abstract int getScaleLineViewRadius();

        public abstract String getScaleTextValue(int i10);

        public abstract float getScaleViewDispalyWidth();

        public abstract float getScaleViewSweepAngle();

        public boolean getSmallSize() {
            return this.mIsSmallSize;
        }

        public abstract float[] getTranslate(int i10);

        public boolean getVerSmallSize() {
            return this.mIsVerSmallSize;
        }

        public float getZoomRatioByPosition(int i10) {
            return 0.0f;
        }

        public void init(Context context) {
        }

        public void initStyle(Context context) {
            Resources resources = context.getResources();
            this.mOutterBgPath = new Path();
            this.mMiddleBgPath = new Path();
            Paint paint = new Paint(1);
            this.mOutterBgPaint = paint;
            paint.setColor(d.f10231c.a(R.color.scale_zoom_view_bg_color, true));
            Paint paint2 = this.mOutterBgPaint;
            Paint.Style style = Paint.Style.FILL;
            paint2.setStyle(style);
            Paint paint3 = new Paint(1);
            this.mMiddleBgPaint = paint3;
            paint3.setColor(d.f10231c.a(R.color.mimoji_blue_bg, true));
            this.mMiddleBgPaint.setStyle(style);
            Paint paint4 = new Paint(1);
            this.mNormalLinePaint = paint4;
            paint4.setColor(d.f10231c.a(R.color.scale_zoom_view_normal_line_color, true));
            this.mNormalLinePaint.setStyle(style);
            Paint paint5 = new Paint(1);
            this.mSelectedLinePaint = paint5;
            paint5.setColor(o.x());
            this.mSelectedLinePaint.setStyle(style);
            Paint paint6 = new Paint(1);
            this.mStopPoinLinetPaint = paint6;
            paint6.setColor(MiThemeCompat.getImpl().getOperationZoom().getStopPointLinetPaintColor());
            this.mStopPoinLinetPaint.setStyle(style);
            Paint paint7 = new Paint(1);
            this.mScaleRingPaint = paint7;
            paint7.setColor(MiThemeCompat.getImpl().getOperationZoom().getScaleRingPaintColor());
            Paint paint8 = this.mScaleRingPaint;
            Paint.Style style2 = Paint.Style.STROKE;
            paint8.setStyle(style2);
            this.mScaleStrokeWidth = context.getResources().getDimensionPixelSize(R.dimen.e1j);
            Paint paint9 = new Paint(1);
            this.mScaleStorkePaint = paint9;
            paint9.setColor(d.f10231c.a(R.color.scale_zoom_view_scale_stroke_color, true));
            this.mScaleStorkePaint.setStyle(style2);
            this.mScaleStorkePaint.setStrokeWidth(this.mScaleStrokeWidth);
            Paint paint10 = new Paint(1);
            this.mDrawablePaint = paint10;
            paint10.setFilterBitmap(true);
            this.mDrawablePaint.setDither(true);
            TextPaint textPaint = new TextPaint(1);
            this.mScaleValuePaint = textPaint;
            textPaint.setAntiAlias(true);
            this.mScaleValuePaint.setTextSize(resources.getDimensionPixelSize(R.dimen.dd1));
            this.mScaleValuePaint.setColor(d.f10231c.a(R.color.scale_zoom_view_stop_point_line_color, true));
            C2634a.e(this.mScaleValuePaint, MiThemeCompat.getImpl().getOperationCommon().getCustomFont(), LongExposureModule.NEXT_UPDATE_DELAY);
            TextPaint textPaint2 = new TextPaint(1);
            this.mFocusLengthValuePaint = textPaint2;
            textPaint2.setAntiAlias(true);
            this.mFocusLengthValuePaint.setTextSize(resources.getDimensionPixelSize(R.dimen.dcv));
            this.mFocusLengthValuePaint.setColor(d.f10231c.a(R.color.scale_zoom_view_stop_point_line_color, true));
            C2634a.e(this.mFocusLengthValuePaint, MiThemeCompat.getImpl().getOperationCommon().getCustomFont(), 700);
            TextPaint textPaint3 = new TextPaint(1);
            this.mFocusLengthValueAndDotPaint = textPaint3;
            textPaint3.setAntiAlias(true);
            this.mFocusLengthValueAndDotPaint.setTextSize(resources.getDimensionPixelSize(R.dimen.dcv));
            this.mFocusLengthValueAndDotPaint.setColor(d.f10231c.a(R.color.scale_zoom_view_stop_point_line_color, true));
            C2634a.h(this.mFocusLengthValueAndDotPaint, null);
            this.mDrawableHeight = context.getResources().getDimensionPixelSize(R.dimen.cct);
            this.mDrawableWidth = context.getResources().getDimensionPixelSize(R.dimen.ccu);
            this.mTouchHalfWidth = context.getResources().getDimensionPixelSize(R.dimen.e19);
            this.mTouchHalfHeight = context.getResources().getDimensionPixelSize(R.dimen.e18);
        }

        public abstract boolean isEnable();

        public boolean isHighLightStopPoint(int i10) {
            return false;
        }

        public boolean isIsVerClockwise() {
            return this.mIsVerClockwise;
        }

        public abstract void isLandScape(boolean z4);

        public abstract boolean isMajorTickMarkSelected(float f10, int i10);

        public boolean isNonSAT() {
            return this.mIsNonSAT;
        }

        @JacocoForceIgnore
        public boolean isPositionSupportFocalAnime(int i10) {
            for (Float f10 : this.mFocalLensAnimeZoom) {
                String scaleTextValue = getScaleTextValue(i10);
                if (scaleTextValue != null && scaleTextValue.equals(String.valueOf((int) f10.floatValue()))) {
                    return true;
                }
            }
            return false;
        }

        public boolean isRtl() {
            return this.mIsRtl;
        }

        public boolean isSATSwitchLensPoint(int i10) {
            return false;
        }

        public void isSmallSize(boolean z4) {
            this.mIsSmallSize = z4;
        }

        public abstract boolean isStopPoint(int i10);

        public void isVerSmallSize(boolean z4) {
            this.mIsVerSmallSize = z4;
        }

        public boolean isVerType() {
            return this.mIsVerType;
        }

        public boolean ismIsZoomPanelExpanding() {
            return this.mIsZoomPanelExpanding;
        }

        public abstract String mapAngleToValue(float f10);

        public abstract float mapValueToAngle(String str);

        public void onCustomWheelScroll(boolean z4) {
        }

        public abstract void onPositionSelect(float f10, int i10, int i11);

        public abstract void setEnable(boolean z4);

        public void setIsRtl(boolean z4) {
            this.mIsRtl = z4;
        }

        public void setIsShowStrokeArc(boolean z4) {
            this.mIsShowStrokeArc = z4;
        }

        public abstract void setIsSpeedDown(boolean z4, boolean z7);

        public abstract void setIsSpeedUp(boolean z4);

        public void setLatestRotate(int i10) {
            if (((int) this.mLatestDegree) != i10) {
                this.mLatestDegree = i10;
                Log.d(BaseScaleZoomView.TAG, C0644w3.i("setLatestRotate: ", i10), new Object[0]);
            }
        }

        public void setRotate(int i10) {
            if (((int) this.mDegree) != i10) {
                this.mDegree = i10;
                Log.d(BaseScaleZoomView.TAG, C0644w3.i("setRotate: ", i10), new Object[0]);
            }
        }

        public void setRotateAlpha(int i10) {
            this.mRotateAlpha = i10;
        }

        public void setStopPointEquivalentFocalLengthValue(Pair<List<String>, List<Integer>> pair) {
        }

        public void setVerType(Context context, boolean z4, boolean z7) {
            this.mIsVerType = z4;
            this.mIsVerClockwise = z7;
            init(context);
        }

        public void setmIsZoomPanelExpanding(boolean z4) {
            this.mIsZoomPanelExpanding = z4;
        }

        public abstract void updateAngleSelect(float f10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public BaseScaleZoomView(Context context) {
        this(context, null, -1, -1);
    }

    private double calcArcAngle(double d) {
        return (d * 180.0d) / 3.141592653589793d;
    }

    private int getOutterRectRadius() {
        BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter = this.mDrawAdapter;
        if (baseScaleZoomDrawAdapter != null) {
            return baseScaleZoomDrawAdapter.getOutterRectRadius();
        }
        return 0;
    }

    private float[] getPositionXY() {
        float[] fArr = new float[2];
        BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter = this.mDrawAdapter;
        return baseScaleZoomDrawAdapter != null ? baseScaleZoomDrawAdapter.getPositionXY() : fArr;
    }

    public boolean canPositionScroll() {
        return (this.mIsInRecording && this.mIsSupportZoomPanelInRecording) || !Z3.a.b();
    }

    public float computeAngle(float f10, float f11, int i10, int i11) {
        double dPow = Math.pow(f10 - i10, 2.0d);
        return (float) calcArcAngle(Math.asin(((double) (i11 - f11)) / Math.sqrt(Math.pow(f11 - r5, 2.0d) + dPow)));
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.mIsSupportedTouchEvent) {
            return false;
        }
        if ((motionEvent.getAction() == 2 || motionEvent.getAction() == 1 || isTouchInPanelRegion(motionEvent)) && motionEvent.getPointerCount() <= 1) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public float getCurrentAngle() {
        BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter = this.mDrawAdapter;
        if (baseScaleZoomDrawAdapter != null) {
            return baseScaleZoomDrawAdapter.getCurrentAngle();
        }
        return 0.0f;
    }

    public BaseScaleZoomDrawAdapter getDrawAdapter() {
        return this.mDrawAdapter;
    }

    public boolean isIdle() {
        return true;
    }

    public boolean isIgnoreVibrator() {
        return false;
    }

    public void isLandScape(boolean z4) {
        BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter = this.mDrawAdapter;
        if (baseScaleZoomDrawAdapter != null) {
            baseScaleZoomDrawAdapter.isLandScape(z4);
        }
    }

    public void isSmallSize(boolean z4) {
        BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter = this.mDrawAdapter;
        if (baseScaleZoomDrawAdapter != null) {
            baseScaleZoomDrawAdapter.isSmallSize(z4);
        }
    }

    public void isSupportedTouchEvent(boolean z4) {
        this.mIsSupportedTouchEvent = z4;
    }

    public boolean isTouchInPanelGlobalRegion(MotionEvent motionEvent) {
        float y10 = motionEvent.getY();
        float x2 = motionEvent.getX();
        float[] positionXY = getPositionXY();
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        float f10 = y10 - rect.top;
        int outterRectRadius = getOutterRectRadius();
        Log.d(TAG, "isTouchInPanelGlobalRegion(): rotateXY = " + Arrays.toString(positionXY) + " eventX = " + x2 + " eventY = " + f10 + " radius = " + outterRectRadius + " rect = " + rect, new Object[0]);
        if (f10 > 0.0f) {
            return false;
        }
        float f11 = positionXY[0];
        float f12 = positionXY[1];
        double dSqrt = Math.sqrt(C0542c0.d(f10, f12, f10 - f12, (x2 - f11) * (x2 - f11)));
        Log.d(TAG, "isTouchInPanelGlobalRegion(): temp = " + dSqrt, new Object[0]);
        return dSqrt <= ((double) outterRectRadius);
    }

    public boolean isTouchInPanelRegion(MotionEvent motionEvent) {
        float y10 = motionEvent.getY();
        float x2 = motionEvent.getX();
        float[] positionXY = getPositionXY();
        int outterRectRadius = getOutterRectRadius();
        float f10 = positionXY[0];
        float f11 = (x2 - f10) * (x2 - f10);
        float f12 = positionXY[1];
        return Math.sqrt((double) C0542c0.d(y10, f12, y10 - f12, f11)) <= ((double) outterRectRadius);
    }

    public void isVerSmallSize(boolean z4) {
        BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter = this.mDrawAdapter;
        if (baseScaleZoomDrawAdapter != null) {
            baseScaleZoomDrawAdapter.isVerSmallSize(z4);
        }
    }

    public boolean isZoomPanelExpanding() {
        return this.mIsZoomPanelExpanding;
    }

    public boolean isZoomPanelZooming() {
        return this.mIsZoomPanelZooming;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    public void onTouch(MotionEvent motionEvent) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((this.mTouchUpStateListener == null || motionEvent.getAction() != 0) ? false : this.mTouchUpStateListener.onInterceptOtherAction()) {
            return true;
        }
        if ((motionEvent.getAction() != 0 && motionEvent.getAction() != 2) || (canPositionScroll() && motionEvent.getPointerCount() <= 1)) {
            return true;
        }
        Log.d(TAG, "cannot scroll to apply zoom value, do not process the down event.", new Object[0]);
        return false;
    }

    public abstract void resetDownAction();

    public void selectByAngle(float f10, int i10, int i11) {
        this.mDrawAdapter.onPositionSelect(f10, i10, i11);
    }

    public abstract void setDrawAdapter(BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter);

    public void setInRecording(boolean z4) {
        this.mIsInRecording = z4;
    }

    public void setIsSupportZoomPanelInRecording(boolean z4) {
        this.mIsSupportZoomPanelInRecording = z4;
    }

    public void setIsZoomPanelExpanding(boolean z4) {
        this.mIsZoomPanelExpanding = z4;
        this.mDrawAdapter.setmIsZoomPanelExpanding(z4);
        invalidate();
    }

    public abstract void setPanelSpeedThreshold(List<Integer[]> list);

    public void setRotate(final int i10, boolean z4) {
        BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter = this.mDrawAdapter;
        if (baseScaleZoomDrawAdapter == null || i10 == baseScaleZoomDrawAdapter.getLatestRotate()) {
            return;
        }
        this.mDrawAdapter.setLatestRotate(i10);
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mAnimator.cancel();
        }
        if (getVisibility() != 0 || !z4 || this.mIsVertical || this.mDrawAdapter.getSmallSize() || this.mDrawAdapter.getVerSmallSize()) {
            this.mDrawAdapter.setRotate(i10);
            invalidate();
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(255, 0, 255);
        this.mAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(400L);
        this.mAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator2) {
                if (BaseScaleZoomView.this.mDrawAdapter != null) {
                    if (((Integer) valueAnimator2.getAnimatedValue()).intValue() > BaseScaleZoomView.this.mDrawAdapter.getRotateAlpha()) {
                        BaseScaleZoomView.this.mDrawAdapter.setRotate(i10);
                    }
                    BaseScaleZoomView.this.mDrawAdapter.setRotateAlpha(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                    BaseScaleZoomView.this.invalidate();
                }
            }
        });
        C0542c0.p(this.mAnimator);
        this.mAnimator.start();
    }

    public abstract void setSelection(float f10);

    public void setStopPointEquivalentFocalLengthValue(Pair<List<String>, List<Integer>> pair) {
        BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter = this.mDrawAdapter;
        if (baseScaleZoomDrawAdapter != null) {
            baseScaleZoomDrawAdapter.setStopPointEquivalentFocalLengthValue(pair);
            invalidate();
        }
    }

    public void setTouchUpListener(AbstractC1571c.e eVar) {
        this.mTouchUpStateListener = eVar;
    }

    public boolean setVerType(Context context, boolean z4, boolean z7) {
        BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter;
        this.mIsVertical = z4;
        BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter2 = this.mDrawAdapter;
        boolean z10 = (baseScaleZoomDrawAdapter2 == null || (baseScaleZoomDrawAdapter2.isVerType() == z4 && this.mDrawAdapter.isIsVerClockwise() == z7)) ? false : true;
        if (z10 && (baseScaleZoomDrawAdapter = this.mDrawAdapter) != null) {
            baseScaleZoomDrawAdapter.setVerType(context, z4, z7);
            invalidate();
        }
        return z10;
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        ValueAnimator valueAnimator;
        super.setVisibility(i10);
        if (i10 == 0 || (valueAnimator = this.mAnimator) == null || !valueAnimator.isRunning()) {
            return;
        }
        this.mAnimator.cancel();
    }

    public void setZoomPanelZooming(boolean z4) {
        this.mIsZoomPanelZooming = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public BaseScaleZoomView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1, -1);
    }

    public BaseScaleZoomView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    public BaseScaleZoomView(Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.mDownX = -1.0f;
        this.mDownY = -1.0f;
        this.mDown = -1.0f;
        this.mIsSupportedTouchEvent = true;
        this.mIsZoomPanelZooming = false;
        this.mSpeedupCoef = 1.0f;
        this.mCheckedAtX = 0.0f;
        this.mCheckedAtY = 0.0f;
        this.mCheckedAt = 0.0f;
        this.mDistance = 0.0f;
        this.mTotalDistance = 0.0f;
        this.mPreTemp = 0.0f;
        this.mDelta = 0.0f;
        this.mIsZoomPanelExpanding = false;
    }
}
