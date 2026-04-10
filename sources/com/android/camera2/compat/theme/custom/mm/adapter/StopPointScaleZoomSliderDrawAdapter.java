package com.android.camera2.compat.theme.custom.mm.adapter;

import A.C0594m2;
import A.C0627t1;
import A.N;
import A.S;
import A.X;
import A3.H2;
import K2.j;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.util.Range;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.android.camera.data.data.h;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.StopPointValueListener;
import com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView;
import f0.k0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class StopPointScaleZoomSliderDrawAdapter extends BaseScaleZoomView.BaseScaleZoomDrawAdapter {
    protected static final int DAMPING_VALUE = 4;
    private static final String TAG = "StopPointScaleZoomSliderDrawAdapter";
    public static final float ZOOM_VALUE_IN_GAP = -1.0f;
    protected static boolean mIsLandScape = false;
    protected float mAngleUnit;
    protected int mCameraId;
    protected Context mContext;
    private float mCurrentAngle;
    protected int mCurrentMode;
    protected String mCurrentValue;
    protected Range<Float> mCurrentZoomRange;
    private boolean mEnable;
    protected List<Float> mIndexs;
    protected float mInitAngle;
    protected boolean mIsPartSlider;
    protected boolean mIsSuperMoon;
    protected boolean mIsSupportedCinemaster;
    protected boolean mIsSupportedEqualRatio;
    protected int mScaleLineUnitOneEnd;
    protected int mScaleRingStartPisition;
    private final StopPointValueListener mStopPointValueListener;
    protected Range<Float> mZoomRange = Range.create(Float.valueOf(Wb.g.f9889a), Float.valueOf(10.0f));
    protected List<Float> mZoomIndexs = new ArrayList();
    protected List<Integer> mZoomOnlyHighLight = new ArrayList();
    protected List<Integer> mRulerLines = new ArrayList();
    protected List<Float> mRulerLineZoom = new ArrayList();
    protected List<Float> mUnitRatios = new ArrayList();
    protected List<Float> mStopPointUnitRatios = new ArrayList();
    protected List<Float> mStopPointEquivalentFocalLengthZooms = new ArrayList();
    protected SparseArray<ZoomStopPoint> mZoomStopPoints = new SparseArray<>();
    protected List<Float> mZoomOnlyHighLightValue = new ArrayList();
    protected List<Float> mFocusLensOnlyHighLightValue = new ArrayList();
    protected final float FOCUS_LENS_35MM = 35.0f;
    protected final float FOCUS_LENS_28MM = 28.0f;
    protected final int RULER_COUNT_BETWEEN_1X_2x = 10;
    protected final float ZOOM_SCALE_BEFORE_RING = 0.1f;
    protected final int RULER_IN_RING = 1;
    protected float mFinalScaleRingStartAngle = 0.0f;
    protected boolean mInit = false;
    protected List<Float> mAngleItem = new ArrayList();
    protected List<Float> mStopPointsAngleItem = new ArrayList();
    protected float mAngleExtra = 0.0f;
    protected Boolean isSupportedStopPointZoomItemSlideOn = null;
    protected Boolean isSupportedStopPointZoomItemSlideOnNext = null;
    protected float mTotalAngle = 140.0f;

    public class ZoomStopPoint {
        private static final int LENS_AUX_FRONT = 6;
        private static final int LENS_FRONT = 5;
        private static final int LENS_T = 3;
        private static final int LENS_UT = 4;
        private static final int LENS_UW = 1;
        private static final int LENS_W = 2;
        private String actualFocalLens;
        private int cameraLens;
        private String focalLens;
        private boolean isShowFocalLens;
        private int zoomIndex;
        private float zoomRatio;

        public ZoomStopPoint() {
        }

        public String getActualFocalLens() {
            return this.actualFocalLens;
        }

        public int getCameraLens() {
            return this.cameraLens;
        }

        public String getFocalLens() {
            return this.focalLens;
        }

        public int getZoomIndex() {
            return this.zoomIndex;
        }

        public float getZoomRatio() {
            return this.zoomRatio;
        }

        public boolean isShowFocalLens() {
            return this.isShowFocalLens;
        }

        public void setActualFocalLens(String str) {
            this.actualFocalLens = str;
        }

        public void setCameraLens(int i10) {
            this.cameraLens = i10;
        }

        public void setFocalLens(String str) {
            this.focalLens = str;
        }

        public void setShowFocalLens(boolean z4) {
            this.isShowFocalLens = z4;
        }

        public void setZoomIndex(int i10) {
            this.zoomIndex = i10;
        }

        public void setZoomRatio(float f10) {
            this.zoomRatio = f10;
        }

        @NonNull
        public String toString() {
            return " zoomIndex = " + this.zoomIndex + " zoomRatio = " + this.zoomRatio + " cameraLens = " + this.cameraLens + " focalLens = " + this.focalLens + " isShowFocalLens = " + this.isShowFocalLens;
        }
    }

    public StopPointScaleZoomSliderDrawAdapter(Context context, boolean z4, int i10, StopPointValueListener stopPointValueListener, boolean z7, boolean z10, boolean z11) {
        this.mIsSupportedCinemaster = false;
        this.mStopPointValueListener = stopPointValueListener;
        this.mCurrentMode = i10;
        this.mIsSupportedCinemaster = i10 == 164;
        this.mIsSupportedEqualRatio = z7;
        this.mIsVerType = z10;
        this.mIsNonSAT = z11;
        this.mContext = context;
        this.mIsPartSlider = z4;
    }

    private void drawScaleView(Canvas canvas) {
        this.mMiddleBgPath.addArc(new RectF(this.mMiddleRectLeft, this.mOutterToMiddleGap, this.mMiddleRectRight, this.mMiddleRectBottom), this.mMiddleStartAngle, this.mMiddleSweepAngle);
        canvas.drawPath(this.mMiddleBgPath, this.mMiddleBgPaint);
    }

    private void fillContentByCameraId(ZoomStopPoint zoomStopPoint, List<Integer> list, List<String> list2, Map<Float, Float> map) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            int iIntValue = list.get(i10).intValue();
            if (F3.f.f0(iIntValue)) {
                if (zoomStopPoint.getZoomRatio() == this.mZoomRatioMin) {
                    zoomStopPoint.setCameraLens(1);
                    zoomStopPoint.setShowFocalLens(true);
                    zoomStopPoint.setFocalLens(Math.round(Ag.a.z(Float.parseFloat(list2.get(i10)))) + "mm");
                    zoomStopPoint.setActualFocalLens(list2.get(i10));
                }
            } else if (F3.f.c0(iIntValue)) {
                if (zoomStopPoint.getZoomRatio() == 1.0f) {
                    zoomStopPoint.setCameraLens(2);
                    zoomStopPoint.setShowFocalLens(true);
                    zoomStopPoint.setFocalLens(Math.round(Ag.a.z(Float.parseFloat(list2.get(i10)))) + "mm");
                    zoomStopPoint.setActualFocalLens(list2.get(i10));
                }
            } else if (F3.f.Z(iIntValue)) {
                if (zoomStopPoint.getZoomRatio() == Wb.g.d()) {
                    zoomStopPoint.setCameraLens(3);
                    zoomStopPoint.setShowFocalLens(true);
                    if (map == null || !map.containsKey(Float.valueOf(zoomStopPoint.getZoomRatio()))) {
                        zoomStopPoint.setFocalLens(Math.round(Ag.a.z(Float.parseFloat(list2.get(i10)))) + "mm");
                    } else {
                        zoomStopPoint.setFocalLens(Math.round(map.get(Float.valueOf(zoomStopPoint.getZoomRatio())).floatValue()) + "mm");
                    }
                    zoomStopPoint.setActualFocalLens(list2.get(i10));
                }
            } else if (!F3.f.e0(iIntValue)) {
                C3593b.C0436b.f29857a.I();
            } else if (zoomStopPoint.getZoomRatio() == Wb.g.e()) {
                zoomStopPoint.setCameraLens(4);
                zoomStopPoint.setShowFocalLens(true);
                zoomStopPoint.setFocalLens(Math.round(Ag.a.z(Float.parseFloat(list2.get(i10)))) + "mm");
                zoomStopPoint.setActualFocalLens(list2.get(i10));
            }
        }
    }

    private float getRulerEndZoom() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.a1() || F3.f.T().j() < 0) {
            c3593b.U0();
            return 2.0f;
        }
        c3593b.U0();
        return Wb.g.d();
    }

    private void initOnlyHighLightLine() {
        float f10 = 35.0f;
        this.mFocusLensOnlyHighLightValue.add(Float.valueOf(35.0f));
        k0 k0Var = (k0) Z.a.i().v(k0.class);
        ArrayList arrayListL = k0Var.l();
        if (k0Var.isSupportMode(this.mCurrentMode) && Z.a.f().I() && !arrayListL.isEmpty()) {
            this.mFocusLensOnlyHighLightValue.clear();
            this.mFocusLensOnlyHighLightValue.addAll(arrayListL);
        }
        for (int i10 = 0; i10 < this.mFocusLensOnlyHighLightValue.size(); i10++) {
            for (int i11 = 0; i11 < this.mZoomStopPoints.size(); i11++) {
                SparseArray<ZoomStopPoint> sparseArray = this.mZoomStopPoints;
                ZoomStopPoint zoomStopPoint = sparseArray.get(sparseArray.keyAt(i11));
                if (zoomStopPoint.isShowFocalLens() && zoomStopPoint.getFocalLens() != null && zoomStopPoint.getCameraLens() > 0) {
                    SparseArray<ZoomStopPoint> sparseArray2 = this.mZoomStopPoints;
                    float f11 = Float.parseFloat(sparseArray2.get(sparseArray2.keyAt(i11)).getFocalLens().replace("mm", ""));
                    if (this.mFocusLensOnlyHighLightValue.get(i10).floatValue() >= f11) {
                        f10 = f11;
                    }
                }
            }
            this.mZoomOnlyHighLightValue.add(Float.valueOf((float) (Math.round(((double) (this.mFocusLensOnlyHighLightValue.get(i10).floatValue() / f10)) * 10.0d) / 10.0d)));
        }
        Log.d(TAG, "initOnlyHighLightLine(): mZoomOnlyHighLightValue = " + this.mZoomOnlyHighLightValue + " mFocusLensOnlyHighLightValue = " + this.mFocusLensOnlyHighLightValue, new Object[0]);
        int iIntValue = this.mRulerLines.size() > 1 ? this.mRulerLines.get(1).intValue() + this.mRulerLines.get(0).intValue() : 0;
        int i12 = 0;
        int iIntValue2 = 0;
        for (int i13 = 0; i13 < this.mZoomIndexs.size() - 1 && i13 < this.mRulerLines.size(); i13++) {
            if (this.mZoomIndexs.get(i13).floatValue() < 2.0f) {
                int i14 = i13 + 1;
                float fFloatValue = (this.mZoomIndexs.get(i14).floatValue() - this.mZoomIndexs.get(i13).floatValue()) / this.mRulerLines.get(i13).intValue();
                while (i12 < iIntValue && i12 < this.mZoomOnlyHighLightValue.size() && this.mZoomOnlyHighLightValue.get(i12).floatValue() >= this.mZoomIndexs.get(i13).floatValue() && this.mZoomOnlyHighLightValue.get(i12).floatValue() <= this.mZoomIndexs.get(i14).floatValue()) {
                    this.mZoomOnlyHighLight.add(Integer.valueOf(Math.round((this.mZoomOnlyHighLightValue.get(i12).floatValue() - this.mZoomIndexs.get(i13).floatValue()) / fFloatValue) + iIntValue2));
                    i12++;
                }
                iIntValue2 = this.mRulerLines.get(i13).intValue() + iIntValue2;
            }
        }
    }

    private void initRulerLines() {
        float f10 = this.mZoomRatioMin;
        if (f10 < 1.0f) {
            int iRound = Math.round((1.0f - f10) / 0.1f);
            this.mRulerLines.add(Integer.valueOf(iRound));
            for (int i10 = 0; i10 < iRound; i10++) {
                float f11 = (i10 * 0.1f) + this.mZoomRatioMin;
                if (!this.mRulerLineZoom.contains(Float.valueOf(f11))) {
                    this.mRulerLineZoom.add(Float.valueOf(f11));
                }
            }
        }
        float f12 = this.mIsSuperMoon ? this.mZoomRatioMin : 1.0f;
        float rulerEndZoom = getRulerEndZoom();
        while (true) {
            float f13 = f12 + 1.0f;
            if (f13 > rulerEndZoom) {
                break;
            }
            this.mRulerLines.add(10);
            for (int i11 = 0; i11 < 10; i11++) {
                float f14 = (i11 * 0.1f) + f12;
                if (!this.mRulerLineZoom.contains(Float.valueOf(f14))) {
                    this.mRulerLineZoom.add(Float.valueOf(f14));
                }
            }
            if (f13 + 1.0f > rulerEndZoom && f13 != rulerEndZoom) {
                int iRound2 = Math.round((rulerEndZoom - f13) / 0.1f);
                this.mRulerLines.add(Integer.valueOf(iRound2));
                for (int i12 = 0; i12 < iRound2; i12++) {
                    float f15 = (i12 * 0.1f) + f13;
                    if (!this.mRulerLineZoom.contains(Float.valueOf(f15))) {
                        this.mRulerLineZoom.add(Float.valueOf(f15));
                    }
                }
            }
            f12 = f13;
        }
        this.mScaleRingStartPisition = Math.round((rulerEndZoom - this.mZoomRatioMin) / 0.1f);
        for (int i13 = 0; i13 < this.mIndexs.size(); i13++) {
            if (this.mIndexs.get(i13).floatValue() >= rulerEndZoom) {
                this.mRulerLines.add(1);
                if (!this.mRulerLineZoom.contains(this.mIndexs.get(i13))) {
                    this.mRulerLineZoom.add(this.mIndexs.get(i13));
                }
            }
        }
        Log.d(TAG, "initRulerLines(): mRulerLines = " + this.mRulerLines + " mRulerLineZoom = " + this.mRulerLineZoom, new Object[0]);
    }

    private void initStopPoints() {
        int iRound;
        int iKeyAt;
        float fD = Wb.g.d();
        C3593b.C0436b.f29857a.U0();
        float rulerEndZoom = getRulerEndZoom();
        int iRound2 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < this.mZoomIndexs.size() - 1; i11++) {
            if (this.mZoomIndexs.get(i11).floatValue() < 2.0f) {
                while (i10 < this.mIndexs.size() && this.mIndexs.get(i10).floatValue() >= this.mZoomIndexs.get(i11).floatValue() && this.mIndexs.get(i10).floatValue() <= this.mZoomIndexs.get(i11 + 1).floatValue()) {
                    iRound2 = Math.round((this.mIndexs.get(i10).floatValue() - this.mZoomRatioMin) / 0.1f);
                    ZoomStopPoint zoomStopPoint = new ZoomStopPoint();
                    zoomStopPoint.setZoomIndex(iRound2);
                    zoomStopPoint.setZoomRatio(this.mIndexs.get(i10).floatValue());
                    if (this.mIndexs.get(i10).floatValue() < 2.0f || fD == 2.0f) {
                        zoomStopPoint.setShowFocalLens(true);
                    }
                    this.mZoomStopPoints.put(iRound2, zoomStopPoint);
                    i10++;
                }
            }
        }
        int i12 = this.mZoomRatioMin >= 2.0f ? 0 : 2;
        if (this.mIsSuperMoon) {
            ZoomStopPoint zoomStopPoint2 = new ZoomStopPoint();
            zoomStopPoint2.setZoomIndex(0);
            zoomStopPoint2.setZoomRatio(this.mZoomRatioMin);
            zoomStopPoint2.setShowFocalLens(true);
            this.mZoomStopPoints.put(0, zoomStopPoint2);
        }
        if (this.mIsSuperMoon || !C3593b.C0436b.f29857a.a1() || F3.f.T().j() < 0) {
            iRound = iRound2;
        } else {
            ZoomStopPoint zoomStopPoint3 = new ZoomStopPoint();
            float fD2 = Wb.g.d();
            iRound = Math.round((fD2 - this.mZoomRatioMin) / 0.1f);
            zoomStopPoint3.setZoomRatio(fD2);
            zoomStopPoint3.setZoomIndex(iRound);
            this.mZoomStopPoints.put(iRound, zoomStopPoint3);
        }
        if (!this.mIsSuperMoon) {
            C3593b.C0436b.f29857a.U0();
        }
        if (this.mZoomStopPoints.size() == 0) {
            iKeyAt = 0;
        } else {
            SparseArray<ZoomStopPoint> sparseArray = this.mZoomStopPoints;
            iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
        }
        while (iRound2 < getItemCount()) {
            int i13 = 0;
            while (true) {
                if (i13 < this.mZoomStopPoints.size()) {
                    if (i12 < this.mIndexs.size()) {
                        SparseArray<ZoomStopPoint> sparseArray2 = this.mZoomStopPoints;
                        if (sparseArray2.get(sparseArray2.keyAt(i13)).getZoomRatio() == this.mIndexs.get(i12).floatValue()) {
                            i12++;
                            break;
                        }
                    }
                    i13++;
                } else {
                    if (!this.mZoomStopPoints.contains(iRound2) && i12 < this.mIndexs.size()) {
                        float fFloatValue = this.mIndexs.get(i12).floatValue();
                        int i14 = iRound + 1;
                        if (fFloatValue < rulerEndZoom) {
                            int iRound3 = Math.round((fFloatValue - this.mZoomRatioMin) / 0.1f);
                            ZoomStopPoint zoomStopPoint4 = new ZoomStopPoint();
                            zoomStopPoint4.setZoomIndex(iRound3);
                            zoomStopPoint4.setZoomRatio(fFloatValue);
                            this.mZoomStopPoints.put(iRound3, zoomStopPoint4);
                            i12++;
                        } else if (iRound2 > iKeyAt) {
                            ZoomStopPoint zoomStopPoint5 = new ZoomStopPoint();
                            zoomStopPoint5.setZoomIndex(i14);
                            zoomStopPoint5.setZoomRatio(fFloatValue);
                            this.mZoomStopPoints.put(i14, zoomStopPoint5);
                            i12++;
                            iRound = i14;
                        }
                    }
                    iRound2++;
                }
            }
        }
        Log.d(TAG, "initStopPoints(): mZoomStopPoints = " + this.mZoomStopPoints, new Object[0]);
    }

    private void initUnitRatioAndZoomIndex() {
        float f10;
        float f11 = this.mZoomRatioMin;
        Float fValueOf = Float.valueOf(1.0f);
        if (f11 < 1.0f) {
            this.mUnitRatios.add(fValueOf);
            this.mScaleLineUnitOneEnd = Math.round((1.0f - this.mZoomRatioMin) / 0.1f);
            this.mZoomIndexs.add(Float.valueOf(this.mZoomRatioMin));
            f11 = 1.0f;
        }
        this.mZoomIndexs.add(Float.valueOf(f11));
        while (true) {
            float f12 = 2.0f * f11;
            f10 = this.mZoomRatioMax;
            if (f12 > f10) {
                break;
            }
            this.mUnitRatios.add(fValueOf);
            this.mZoomIndexs.add(Float.valueOf(f12));
            f11 = f12;
        }
        if (this.mZoomIndexs.contains(Float.valueOf(f10))) {
            this.mUnitCount = this.mUnitRatios.size();
        } else {
            float f13 = (1.0f / f11) * (this.mZoomRatioMax - f11);
            this.mUnitCount = this.mUnitRatios.size() + f13;
            this.mUnitRatios.add(Float.valueOf(f13));
            this.mZoomIndexs.add(Float.valueOf(this.mZoomRatioMax));
        }
        Log.d(TAG, "initUnitRatioAndZoomIndex(): mUnitRatios = " + this.mUnitRatios + " mZoomIndexs = " + this.mZoomIndexs, new Object[0]);
    }

    private Float[] parseFocalLensZooms(int i10, boolean z4, boolean z7) {
        SparseArray<SparseArray<Float[]>> sparseArrayY0;
        boolean z10 = C3593b.f29847h;
        if (z7) {
            C3593b.C0436b.f29857a.e.getClass();
            sparseArrayY0 = null;
        } else {
            sparseArrayY0 = C3593b.C0436b.f29857a.e.Y0();
        }
        if (sparseArrayY0 == null || !sparseArrayY0.contains(i10)) {
            return new Float[0];
        }
        Float[] fArr = sparseArrayY0.get(i10).get(!z4 ? 1 : 0);
        return fArr == null ? new Float[0] : fArr;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void draw(Canvas canvas, Context context) {
        super.draw(canvas, context);
    }

    public void drawBgArcView(Canvas canvas) {
        canvas.drawArc(new RectF(this.mOutterRectLeft, this.mOutterRectTop, this.mOutterRectRight, this.mOutterRectBottom), this.mOutterStartAngle, this.mOutterSweepAngle, true, this.mOutterBgPaint);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getCurrentAngle() {
        return this.mCurrentAngle;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public Drawable getDrawable(int i10) {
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
        ZoomStopPoint zoomStopPoint;
        ZoomStopPoint zoomStopPoint2 = this.mZoomStopPoints.get(i10);
        String focalLens = (zoomStopPoint2 == null || !zoomStopPoint2.isShowFocalLens() || zoomStopPoint2.getFocalLens() == null) ? null : zoomStopPoint2.getFocalLens();
        return (focalLens != null || this.mFocalLensAnimeZoomIndex.size() <= 0 || (zoomStopPoint = this.mFocalLensAnimeZoomIndex.get(i10)) == null || !zoomStopPoint.isShowFocalLens() || zoomStopPoint.getFocalLens() == null) ? focalLens : zoomStopPoint.getFocalLens();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getInitAngle() {
        return this.mInitAngle;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getItemAngle(int i10) {
        return 0.0f;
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
        return i10 > this.mScaleRingStartPisition ? 1 : 0;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getMinRotateAngle() {
        return -this.mTotalAngle;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getNextAngle(boolean z4) {
        float fRound;
        if (Float.valueOf(mapAngleToValue(this.mCurrentAngle)).floatValue() != -1.0f) {
            fRound = Math.round((z4 ? r0 + 0.1f : r0 - 0.1f) * 10.0f) / 10.0f;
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
        ZoomStopPoint zoomStopPoint;
        if (!this.mZoomStopPoints.contains(i10) || (zoomStopPoint = this.mZoomStopPoints.get(i10)) == null) {
            return null;
        }
        return (zoomStopPoint.getZoomRatio() * 10.0f) % 10.0f == 0.0f ? String.valueOf((int) zoomStopPoint.getZoomRatio()) : String.valueOf(zoomStopPoint.getZoomRatio());
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getScaleViewDispalyWidth() {
        return ((float) this.mMiddleDisplayRadius) * 2.0f;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getScaleViewSweepAngle() {
        return this.mMiddleSweepAngle;
    }

    public float getStopPointAngle(float f10, float f11, List<Float> list) {
        if (f10 != 0.0f || f11 != 0.0f) {
            float f12 = this.mTotalAngle;
            if (f10 != (-f12) || f11 != (-f12)) {
                ArrayList arrayList = new ArrayList();
                boolean z4 = f10 - f11 > 0.0f;
                for (int i10 = 0; i10 < list.size(); i10++) {
                    if (z4) {
                        if (f10 >= list.get(i10).floatValue() && f11 <= list.get(i10).floatValue()) {
                            arrayList.add(list.get(i10));
                        }
                    } else if (f10 <= list.get(i10).floatValue() && f11 >= list.get(i10).floatValue()) {
                        arrayList.add(list.get(i10));
                    }
                }
                return arrayList.size() > 0 ? z4 ? ((Float) Collections.min(arrayList)).floatValue() : ((Float) Collections.max(arrayList)).floatValue() : f11;
            }
        }
        return f11;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a A[PHI: r1
      0x001a: PHI (r1v2 int) = (r1v0 int), (r1v3 int), (r1v3 int) binds: [B:14:0x0024, B:10:0x0017, B:7:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<Float> getSupportedFocalLensAnimeZoom(int i10) {
        boolean z4 = false;
        int i11 = 162;
        if (i10 != 162) {
            i11 = 163;
            if ((i10 != 163 && i10 != 186) || !Z.a.f().K()) {
                z4 = true;
            }
        } else if (!Z.a.f().K()) {
        }
        return Arrays.asList(parseFocalLensZooms(i11, z4, true));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019 A[PHI: r0
      0x0019: PHI (r0v1 int) = (r0v0 int), (r0v3 int) binds: [B:13:0x0023, B:10:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<Float> getSupportedFocalLensZoom(int i10) {
        int i11 = 162;
        boolean z4 = true;
        if (i10 != 162) {
            i11 = 163;
            if ((i10 == 163 || i10 == 186) && Z.a.f().K()) {
                z4 = false;
            }
        } else if (Z.a.f().K()) {
        }
        return Arrays.asList(parseFocalLensZooms(i11, z4, false));
    }

    public void getSupportedZoomInnerValues() {
        if (Z.a.f().I()) {
            int i10 = this.mCurrentMode;
            this.mIsSuperMoon = i10 == 188;
            this.mIndexs = h.R(this.mIsSuperMoon, h.y0(i10), Wb.g.b);
        } else {
            this.mIndexs = new ArrayList(Arrays.asList(Wb.g.l(false, 163, false, Wb.g.b)));
        }
        this.mStopPointEquivalentFocalLengthZooms = getSupportedFocalLensZoom(this.mCurrentMode);
        List<Float> supportedFocalLensAnimeZoom = getSupportedFocalLensAnimeZoom(this.mCurrentMode);
        this.mFocalLensAnimeZoom = supportedFocalLensAnimeZoom;
        if (supportedFocalLensAnimeZoom.isEmpty()) {
            return;
        }
        this.mMainAnimeZoom = Ag.a.z(this.mFocalLensAnimeZoom.get(0).floatValue());
        Collections.sort(this.mFocalLensAnimeZoom);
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

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoForceIgnore
    public float getZoomRatioByPosition(int i10) {
        ZoomStopPoint zoomStopPoint;
        ZoomStopPoint zoomStopPoint2;
        float zoomRatio = (!this.mZoomStopPoints.contains(i10) || (zoomStopPoint2 = this.mZoomStopPoints.get(i10)) == null) ? 0.0f : (zoomStopPoint2.getZoomRatio() * 10.0f) % 10.0f == 0.0f ? (int) zoomStopPoint2.getZoomRatio() : zoomStopPoint2.getZoomRatio();
        return (!this.mFocalLensAnimeZoomIndex.contains(i10) || (zoomStopPoint = this.mFocalLensAnimeZoomIndex.get(i10)) == null) ? zoomRatio : (zoomStopPoint.getZoomRatio() * 10.0f) % 10.0f == 0.0f ? (int) zoomStopPoint.getZoomRatio() : zoomStopPoint.getZoomRatio();
    }

    public List<Float> getmIndex() {
        return this.mIndexs;
    }

    public List<Float> getmStopPointsAngleItem() {
        return this.mStopPointsAngleItem;
    }

    public void indexAndZoomRangeFilter() {
        Log.d(TAG, "indexAndZoomRangeFilter(): before mIndexs = " + this.mIndexs, new Object[0]);
        for (int i10 = 0; i10 < this.mIndexs.size(); i10++) {
            float fFloatValue = this.mIndexs.get(i10).floatValue();
            float f10 = this.mZoomRatioMax;
            if (fFloatValue > f10) {
                this.mIndexs.set(i10, Float.valueOf(f10));
            } else {
                float fFloatValue2 = this.mIndexs.get(i10).floatValue();
                float f11 = this.mZoomRatioMin;
                if (fFloatValue2 < f11) {
                    this.mIndexs.set(i10, Float.valueOf(f11));
                }
            }
        }
        List<Float> list = (List) this.mIndexs.stream().distinct().collect(Collectors.toList());
        this.mIndexs = list;
        if (this.mZoomRatioMax > ((Float) H2.g(1, list)).floatValue()) {
            this.mZoomRatioMax = ((Float) H2.g(1, this.mIndexs)).floatValue();
        } else if (this.mZoomRatioMin < this.mIndexs.get(0).floatValue()) {
            this.mZoomRatioMin = this.mIndexs.get(0).floatValue();
        }
        Log.d(TAG, "indexAndZoomRangeFilter(): after mIndexs = " + this.mIndexs, new Object[0]);
    }

    public void initAngle() {
    }

    public void initStopPointUnitRatios(float f10, int i10, float f11, float f12) {
        while (true) {
            float f13 = f10 * 2.0f;
            if (f13 > this.mZoomRatioMax) {
                break;
            }
            if (this.mIndexs.get(i10).floatValue() <= f13) {
                if (this.mIndexs.get(i10).floatValue() == f13) {
                    f11 = 1.0f;
                } else if (this.mIndexs.get(i10).floatValue() != f13) {
                    f11 = (1.0f / (f13 - f10)) * (this.mIndexs.get(i10).floatValue() - f10);
                }
                this.mStopPointUnitRatios.add(Float.valueOf(f11 + f12));
                f12 += 1.0f;
                f10 = f13;
            } else {
                f12 += 1.0f;
                f10 = f13;
            }
        }
        float f14 = 2.0f * f10;
        if (f14 <= this.mZoomRatioMax || this.mIndexs.get(i10).floatValue() <= f10) {
            return;
        }
        this.mStopPointUnitRatios.add(Float.valueOf(f12 + ((this.mIndexs.get(i10).floatValue() - f10) * (1.0f / (f14 - f10)))));
    }

    public void initValue(boolean z4) {
        getSupportedZoomInnerValues();
        Range<Float> range = this.mCurrentZoomRange;
        if (range == null) {
            return;
        }
        this.mZoomRatioMax = ((Float) range.getUpper()).floatValue();
        this.mZoomRatioMin = ((Float) this.mCurrentZoomRange.getLower()).floatValue();
        if (this.mIndexs.get(this.mIndexs.size() - 1).floatValue() < this.mZoomRatioMax && !this.mIndexs.contains(this.mCurrentZoomRange.getUpper())) {
            this.mIndexs.add(Float.valueOf(this.mZoomRatioMax));
        }
        if (this.mIsSuperMoon) {
            this.mZoomRatioMin = 5.0f;
        } else {
            this.mZoomRatioMin = z4 ? 1.0f : ((Float) this.mCurrentZoomRange.getLower()).floatValue();
        }
        indexAndZoomRangeFilter();
        StringBuilder sb2 = new StringBuilder("ZOOM RATIO RANGE [");
        sb2.append(this.mZoomRatioMin);
        sb2.append(", ");
        Log.d(TAG, C0594m2.g(sb2, "]", this.mZoomRatioMax), new Object[0]);
        initUnitRatioAndZoomIndex();
        initRulerLines();
        initStopPoints();
        stopPointUnitRatios();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public boolean isEnable() {
        return this.mEnable;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public boolean isHighLightStopPoint(int i10) {
        return this.mZoomStopPoints.contains(i10) || this.mZoomOnlyHighLight.contains(Integer.valueOf(i10)) || this.mFocalLensAnimeZoomIndex.contains(i10);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void isLandScape(boolean z4) {
        mIsLandScape = z4;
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
    @JacocoForceIgnore
    public boolean isSATSwitchLensPoint(int i10) {
        ZoomStopPoint zoomStopPoint = this.mZoomStopPoints.get(i10);
        return (zoomStopPoint == null || zoomStopPoint.getCameraLens() == 0) ? false : true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public boolean isStopPoint(int i10) {
        return this.mZoomStopPoints.contains(i10);
    }

    public boolean isSupportedZoomItemSlideOn(float f10, float f11, List<Float> list) {
        if (f10 != 0.0f || f11 != 0.0f) {
            float f12 = this.mTotalAngle;
            if (f10 != (-f12) || f11 != (-f12)) {
                boolean z4 = f10 - f11 > 0.0f;
                for (int i10 = 0; i10 < list.size(); i10++) {
                    if (z4) {
                        if (f10 > list.get(i10).floatValue() && f11 <= list.get(i10).floatValue()) {
                            return true;
                        }
                    } else if (f10 < list.get(i10).floatValue() && f11 >= list.get(i10).floatValue()) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportFitZoomPanelCurve", type = 0)
    public double log(int i10, double d) {
        return Math.log(d) / Math.log(i10);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public String mapAngleToValue(float f10) {
        String strValueOf;
        float fAbs = (Math.abs(f10) / this.mTotalAngle) * this.mUnitCount;
        if (!h.S0(this.mCurrentMode)) {
            float fFloatValue = 0.0f;
            int i10 = 0;
            while (true) {
                if (i10 >= this.mUnitRatios.size()) {
                    strValueOf = null;
                    break;
                }
                if (fAbs <= this.mUnitRatios.get(i10).floatValue() + fFloatValue) {
                    float f11 = fAbs - fFloatValue;
                    float fFloatValue2 = f11 / this.mUnitRatios.get(i10).floatValue();
                    float fFloatValue3 = this.mZoomIndexs.get(i10 + 1).floatValue() - this.mZoomIndexs.get(i10).floatValue();
                    String strValueOf2 = String.valueOf((fFloatValue3 * fFloatValue2) + this.mZoomIndexs.get(i10).floatValue());
                    StringBuilder sbJ = j.j("mapAngleToValue currentUnit = ", fAbs, ", currentUnitRatios = ", fFloatValue, ", extraUnit = ");
                    sbJ.append(f11);
                    sbJ.append(", tempPercentage = ");
                    sbJ.append(fFloatValue2);
                    sbJ.append(", temp = ");
                    sbJ.append(fFloatValue3);
                    sbJ.append(", value = ");
                    sbJ.append(strValueOf2);
                    Log.d(TAG, sbJ.toString(), new Object[0]);
                    strValueOf = strValueOf2;
                    break;
                }
                fFloatValue += this.mUnitRatios.get(i10).floatValue();
                i10++;
            }
        } else {
            strValueOf = String.valueOf(mapAngleToValueFunction(Math.abs(f10)));
        }
        return strValueOf == null ? String.valueOf(this.mZoomRatioMin) : strValueOf;
    }

    @JacocoIgnore(ignore = false, key = "isSupportFitZoomPanelCurve", type = 0)
    public float mapAngleToValueFunction(float f10) {
        float f11;
        if (f10 == this.mTotalAngle) {
            return this.mZoomRatioMax;
        }
        if (f10 == 0.0f) {
            return this.mZoomRatioMin;
        }
        float fPow = (float) Math.pow(2.0d, (f10 / this.mAngleUnit) - 1.0f);
        if (this.mZoomRatioMin == 1.0f) {
            fPow = (float) Math.pow(2.0d, f10 / this.mAngleUnit);
            f11 = 1.0f;
        } else {
            f11 = 2.0f;
        }
        if (this.mZoomIndexs.size() - 2 >= 0) {
            float fFloatValue = ((Float) H2.g(2, this.mZoomIndexs)).floatValue();
            if (fPow > fFloatValue) {
                float fLog = ((float) log(2, f11 * fFloatValue)) * this.mAngleUnit;
                float f12 = this.mTotalAngle;
                float f13 = this.mZoomRatioMax;
                float f14 = (f12 - fLog) / (f13 - fFloatValue);
                return (f10 - (f12 - (f13 * f14))) / f14;
            }
        }
        if (fPow >= 1.0f) {
            return fPow;
        }
        float f15 = this.mZoomRatioMin;
        float f16 = 0.5f / (1.0f - f15);
        return (fPow - (0.5f - (f15 * f16))) / f16;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float mapValueToAngle(String str) {
        float f10;
        float fFloatValue;
        float f11;
        String str2 = this.mCurrentValue;
        float f12 = 0.0f;
        if (str2 == null) {
            return 0.0f;
        }
        if (!str2.equals(str)) {
            this.mCurrentValue = str;
        }
        float f13 = Float.parseFloat(str);
        if (h.S0(this.mCurrentMode)) {
            f10 = -mapValueToAngleFunction(f13);
        } else {
            float fFloatValue2 = 0.0f;
            float fFloatValue3 = 0.0f;
            int i10 = 0;
            while (i10 < this.mZoomIndexs.size() - 2) {
                int i11 = i10 + 1;
                fFloatValue3 = this.mZoomIndexs.get(i11).floatValue();
                if (f13 > 2.0f) {
                    if (f13 >= this.mZoomIndexs.get(i10).floatValue() && f13 <= this.mZoomIndexs.get(i11).floatValue()) {
                        fFloatValue = (((((f13 - this.mZoomIndexs.get(i10).floatValue()) * 10.0f) / (this.mZoomIndexs.get(i11).floatValue() - this.mZoomIndexs.get(i10).floatValue())) / 10.0f) + fFloatValue2) / this.mUnitCount;
                        f11 = this.mTotalAngle;
                        f12 = -(fFloatValue * f11);
                        break;
                    }
                    fFloatValue2 += this.mUnitRatios.get(i10).floatValue();
                    i10 = i11;
                } else {
                    if (f13 >= this.mZoomIndexs.get(i10).floatValue() && f13 <= this.mZoomIndexs.get(i11).floatValue()) {
                        fFloatValue = (((((f13 - this.mZoomIndexs.get(i10).floatValue()) * this.mRulerLines.get(i10).intValue()) / (this.mZoomIndexs.get(i11).floatValue() - this.mZoomIndexs.get(i10).floatValue())) / this.mRulerLines.get(i10).intValue()) + fFloatValue2) / this.mUnitCount;
                        f11 = this.mTotalAngle;
                        f12 = -(fFloatValue * f11);
                        break;
                    }
                    fFloatValue2 += this.mUnitRatios.get(i10).floatValue();
                    i10 = i11;
                }
            }
            f10 = (f13 <= fFloatValue3 || f13 > this.mZoomRatioMax) ? f12 : -((X.e(f13, fFloatValue3, fFloatValue3, fFloatValue2) / this.mUnitCount) * this.mTotalAngle);
        }
        Log.d(TAG, S.e(f10, "mapValueToAngle angle = "), new Object[0]);
        return f10;
    }

    @JacocoIgnore(ignore = false, key = "isSupportFitZoomPanelCurve", type = 0)
    public float mapValueToAngleFunction(float f10) {
        float f11 = this.mZoomRatioMax;
        if (f10 == f11) {
            return this.mTotalAngle;
        }
        float f12 = this.mZoomRatioMin;
        if (f10 == f12) {
            return 0.0f;
        }
        float f13 = f12 == 1.0f ? 1.0f : 2.0f;
        double dLog = log(2, f11);
        if (this.mZoomIndexs.size() - 2 >= 0 && dLog % 1.0d > 0.0d) {
            float fFloatValue = ((Float) H2.g(2, this.mZoomIndexs)).floatValue();
            if (f10 > fFloatValue) {
                float fLog = ((float) log(2, f13 * fFloatValue)) * this.mAngleUnit;
                float f14 = this.mTotalAngle;
                float f15 = this.mZoomRatioMax;
                float f16 = (f14 - fLog) / (f15 - fFloatValue);
                return (f10 * f16) + (f14 - (f15 * f16));
            }
        }
        if (f10 < 1.0f) {
            float f17 = this.mZoomRatioMin;
            float f18 = 0.5f / (1.0f - f17);
            f10 = (f10 * f18) + (0.5f - (f17 * f18));
        }
        double d = f13 * f10;
        return this.mZoomRatioMin == 1.0f ? ((float) log(2, d)) * this.mAngleUnit : ((float) log(2, d)) * this.mAngleUnit;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void onPositionSelect(float f10, int i10, int i11) {
        float f11 = this.mRotateAngle;
        if (f10 == f11) {
            Log.v(TAG, "onPositionSelect angle = " + f10 + ", same as mRotateAngle");
            return;
        }
        boolean zIsSupportedZoomItemSlideOn = isSupportedZoomItemSlideOn(f11, f10, this.mAngleItem);
        boolean zIsSupportedZoomItemSlideOn2 = isSupportedZoomItemSlideOn(this.mRotateAngle, f10, this.mStopPointsAngleItem);
        boolean z4 = this.mRotateAngle - f10 > 0.0f;
        this.mRotateAngle = f10;
        String strMapAngleToValue = mapAngleToValue(f10);
        StringBuilder sbI = N.i("onPositionSelect value = ", strMapAngleToValue, ", mCurrentValue = ");
        sbI.append(this.mCurrentValue);
        sbI.append(", mRotateAngle = ");
        sbI.append(this.mRotateAngle);
        sbI.append(" motionEvent ");
        sbI.append(i10);
        Log.d(TAG, sbI.toString(), new Object[0]);
        StopPointValueListener stopPointValueListener = this.mStopPointValueListener;
        if (stopPointValueListener == null || strMapAngleToValue == null) {
            return;
        }
        if (zIsSupportedZoomItemSlideOn && i10 != 1) {
            stopPointValueListener.onZoomItemSlideOn(zIsSupportedZoomItemSlideOn2);
        }
        this.mStopPointValueListener.onZoomDataChanged(strMapAngleToValue, i11, z4, zIsSupportedZoomItemSlideOn, i10 == 1);
    }

    public void setCurrentZoomRange(Range<Float> range) {
        Log.d(TAG, "setCurrentZoomRange(): zoomRange = " + range, new Object[0]);
        this.mCurrentZoomRange = range;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void setEnable(boolean z4) {
        this.mEnable = z4;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void setIsSpeedDown(boolean z4, boolean z7) {
        this.mStopPointValueListener.setIsSpeedDown(z4, z7);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void setIsSpeedUp(boolean z4) {
        this.mStopPointValueListener.setIsSpeedUp(z4);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoForceIgnore
    public void setStopPointEquivalentFocalLengthValue(Pair<List<String>, List<Integer>> pair) {
        List<Integer> list = (List) pair.second;
        Log.d(TAG, "setStopPointEquivalentFocalLengthValue(): cameraIds = " + list, new Object[0]);
        if (this.mZoomStopPoints.size() > 0) {
            Map<Float, Float> map = (Map) a4.c.impl().map(new C0627t1(13)).orElse(null);
            SparseArray<ZoomStopPoint> sparseArray = this.mZoomStopPoints;
            ZoomStopPoint zoomStopPoint = sparseArray.get(sparseArray.keyAt(0));
            for (int i10 = 0; i10 < this.mZoomStopPoints.size(); i10++) {
                SparseArray<ZoomStopPoint> sparseArray2 = this.mZoomStopPoints;
                ZoomStopPoint zoomStopPoint2 = sparseArray2.get(sparseArray2.keyAt(i10));
                fillContentByCameraId(zoomStopPoint2, list, (List) pair.first, map);
                Iterator<Float> it = this.mStopPointEquivalentFocalLengthZooms.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Float next = it.next();
                        if (map != null && map.containsKey(next) && next.floatValue() == zoomStopPoint2.getZoomRatio()) {
                            zoomStopPoint2.setShowFocalLens(true);
                            zoomStopPoint2.setFocalLens(Math.round(map.get(next).floatValue()) + "mm");
                            break;
                        }
                        if (next.floatValue() == zoomStopPoint2.getZoomRatio()) {
                            zoomStopPoint2.setShowFocalLens(true);
                            if (zoomStopPoint2.getFocalLens() != null && zoomStopPoint2.getCameraLens() > 0) {
                                zoomStopPoint = zoomStopPoint2;
                            }
                            if (zoomStopPoint2.getFocalLens() == null && zoomStopPoint != null && zoomStopPoint.getFocalLens() != null) {
                                Log.d(TAG, "setStopPointEquivalentFocalLengthValue(): lastLensZoomStopPoint = " + zoomStopPoint, new Object[0]);
                                String str = Math.round((next.floatValue() / zoomStopPoint.getZoomRatio()) * Float.parseFloat(zoomStopPoint.getFocalLens().replace("mm", ""))) + "mm";
                                if (Z.a.f().K()) {
                                    boolean z4 = C3593b.f29847h;
                                    C3593b.C0436b.f29857a.I();
                                }
                                zoomStopPoint2.setFocalLens(str);
                            }
                            Log.d(TAG, "setStopPointEquivalentFocalLengthValue(): zoomStopPoint = " + zoomStopPoint2, new Object[0]);
                        }
                    }
                }
            }
        }
        initOnlyHighLightLine();
    }

    public void startInit() {
        initStyle(this.mContext);
        initValue(this.mIsPartSlider);
        boolean z4 = F3.f.T().f2680a.f2662a == F3.f.T().J();
        if ((Z.a.f().K() && z4) || h.R0(this.mCurrentMode)) {
            this.mTotalAngle = this.mUnitCount * 36.0f;
        }
        init(this.mContext);
        Log.d(TAG, "initValue mZoomIndexs = " + this.mZoomIndexs + "\nmRulerLineZoom = " + this.mRulerLineZoom + "\nmUnitRatios = " + this.mUnitRatios + "\nmStopPointUnitRatios = " + this.mStopPointUnitRatios + "\nmAngleUnit = " + this.mAngleUnit + "\nmAngleItem = " + this.mAngleItem, new Object[0]);
    }

    public void stopPointUnitRatios() {
        float f10 = 1.0f;
        float f11 = 0.0f;
        for (int i10 = 0; i10 < this.mIndexs.size(); i10++) {
            if (this.mIndexs.get(i10).floatValue() >= 1.0f) {
                if (this.mIndexs.get(i10).floatValue() == 1.0f) {
                    this.mStopPointUnitRatios.add(Float.valueOf(1.0f));
                    f11 = 1.0f;
                } else if (this.mIsSuperMoon && this.mIndexs.get(i10).floatValue() == 5.0f) {
                    f10 = 5.0f;
                } else {
                    initStopPointUnitRatios(f10, i10, 0.0f, f11);
                }
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void updateAngleSelect(float f10) {
        this.mRotateAngle = f10;
        Log.d(TAG, "updateAngleSelect mRotateAngle = " + this.mRotateAngle, new Object[0]);
    }
}
