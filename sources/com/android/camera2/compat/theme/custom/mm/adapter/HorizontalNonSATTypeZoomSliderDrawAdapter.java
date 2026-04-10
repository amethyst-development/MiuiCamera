package com.android.camera2.compat.theme.custom.mm.adapter;

import A.C0594m2;
import A.N;
import A.P;
import A.S;
import A.X;
import K2.j;
import N5.r;
import android.content.Context;
import android.util.Range;
import android.util.SparseArray;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.StopPointValueListener;
import com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter;
import f0.k0;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class HorizontalNonSATTypeZoomSliderDrawAdapter extends HorizontalStopPointScaleZoomSliderDrawAdapter {
    private static final String TAG = "HorizontalNonSATTypeZoomSliderDrawAdapter";
    private Range<Float> mCurrentZoomRange;
    private boolean mIsGapType;
    private StopPointValueListener mListener;
    private int mPreMotionEvent;
    private float mPreZoomRatio;
    private float mPreZoomValue;

    public HorizontalNonSATTypeZoomSliderDrawAdapter(Context context, boolean z4, int i10, StopPointValueListener stopPointValueListener, boolean z7, boolean z10) {
        super(context, z4, i10, stopPointValueListener, z7, z10, true);
        this.mIsGapType = true;
        this.mListener = stopPointValueListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$initAngle$0(float f10, Float f11) {
        return f11.floatValue() == f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$initAngle$1(float f10, Float f11) {
        return f11.floatValue() == f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$mapAngleToValue$2(float f10, Float f11) {
        return f11.floatValue() == f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$mapAngleToValue$3(float f10, Float f11) {
        return f11.floatValue() == f10;
    }

    private void onPreZoomValueInGap(float f10, float f11, int i10, int i11) {
        float f12 = this.mPreZoomValue;
        if (f12 < 1.0f && f10 >= 1.0f) {
            this.mPreZoomValue = f10;
            return;
        }
        if (f12 >= 1.0f && f10 < 1.0f) {
            this.mPreZoomValue = -1.0f;
            onPositionSelectWithoutSetting(f11, i10, i11);
        } else {
            onPositionSelectOrigin(f11, i10, i11);
            this.mPreZoomValue = f10;
            this.mPreZoomRatio = f10;
        }
    }

    private void onPreZoomValueNotInGap(float f10, float f11, int i10, int i11) {
        if (f10 >= 1.0f) {
            this.mPreZoomValue = f10;
            return;
        }
        if (i10 == 1) {
            onPositionSelectWithoutSetting(f11, i10, i11);
            this.mPreZoomValue = f10;
            return;
        }
        onPositionSelectWithoutSetting(f11, i10, i11);
        this.mPreZoomValue = -1.0f;
        if (this.mPreZoomRatio < 1.0f) {
            onPositionSelectOrigin(f11, i10, i11);
            this.mPreZoomValue = f10;
            this.mPreZoomRatio = f10;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b0  */
    @Override // com.android.camera2.compat.theme.custom.mm.adapter.HorizontalStopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float getItemAngle(int i10) {
        float fFloatValue;
        int iIntValue;
        float f10 = this.mTotalAngle / this.mUnitCount;
        if (i10 == 0) {
            fFloatValue = getRotateAngle();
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

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.HorizontalStopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter
    public void initAngle() {
        this.mInitAngle = 0.0f;
        this.mAngleUnit = this.mTotalAngle / this.mUnitCount;
        this.mCurrentValue = mapAngleToValue(0.0f);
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
                if (!isNonSAT() || this.mZoomRatioMin >= 1.0f || i10 != this.mRulerLines.get(0).intValue() - 1) {
                    float f10 = (this.mIsVerType || isRtl()) ? itemAngle : -itemAngle;
                    if (this.mAngleItem.stream().noneMatch(new r(f10, 1))) {
                        if (f10 < getMinRotateAngle()) {
                            this.mAngleItem.add(Float.valueOf(getMinRotateAngle()));
                        } else {
                            this.mAngleItem.add(Float.valueOf(f10));
                        }
                    }
                    if (this.mZoomStopPoints.contains(i10) && this.mStopPointsAngleItem.stream().noneMatch(new c(f10, 0))) {
                        this.mStopPointsAngleItem.add(Float.valueOf(f10));
                    }
                }
            }
            this.mInit = false;
        }
        Log.d(TAG, "initAngle mStopPointsAngleItem = " + this.mStopPointsAngleItem, new Object[0]);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter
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
            if (isNonSAT()) {
                this.mZoomRatioMin = ((Float) this.mCurrentZoomRange.getLower()).floatValue();
            }
        }
        indexAndZoomRangeFilter();
        StringBuilder sb2 = new StringBuilder("ZOOM RATIO RANGE [");
        sb2.append(this.mZoomRatioMin);
        sb2.append(", ");
        StringBuilder sbJ = N.j(TAG, C0594m2.g(sb2, "]", this.mZoomRatioMax), new Object[0], "mIndexs = ");
        sbJ.append(this.mIndexs);
        Log.d(TAG, sbJ.toString(), new Object[0]);
        float f10 = this.mZoomRatioMin;
        if (f10 < 1.0f) {
            this.mUnitRatios.add(Float.valueOf(1.0f));
            this.mScaleLineUnitOneEnd = Math.round((1.0f - this.mZoomRatioMin) / 0.1f);
            this.mZoomIndexs.add(Float.valueOf(this.mZoomRatioMin));
            if (isNonSAT()) {
                this.mIndexs.add(0, Float.valueOf(this.mZoomRatioMin));
                this.mRulerLines.add(Integer.valueOf(Math.round((1.0f - this.mZoomRatioMin) / 0.1f) + 1));
                this.mGapLineIndex = this.mRulerLines.get(0).intValue();
            } else {
                this.mRulerLines.add(Integer.valueOf(Math.round((1.0f - this.mZoomRatioMin) / 0.1f)));
                int iRound = Math.round((1.0f - this.mZoomRatioMin) / 0.1f);
                for (int i10 = 0; i10 < iRound; i10++) {
                    float f11 = (i10 * 0.1f) + this.mZoomRatioMin;
                    if (!this.mRulerLineZoom.contains(Float.valueOf(f11))) {
                        this.mRulerLineZoom.add(Float.valueOf(f11));
                    }
                }
            }
            f10 = 1.0f;
        }
        this.mZoomIndexs.add(Float.valueOf(f10));
        while (true) {
            float f12 = f10 * 2.0f;
            if (f12 > this.mZoomRatioMax) {
                break;
            }
            if (f12 == 2.0f) {
                this.mRulerLines.add(10);
                for (int i11 = 0; i11 < 10; i11++) {
                    float f13 = (i11 * 0.1f) + f10;
                    if (!this.mRulerLineZoom.contains(Float.valueOf(f13))) {
                        this.mRulerLineZoom.add(Float.valueOf(f13));
                    }
                }
            }
            this.mUnitRatios.add(Float.valueOf(1.0f));
            this.mZoomIndexs.add(Float.valueOf(f12));
            f10 = f12;
        }
        for (int i12 = 0; i12 < this.mRulerLines.size(); i12++) {
            this.mScaleRingStartPisition = this.mRulerLines.get(i12).intValue() + this.mScaleRingStartPisition;
        }
        for (int i13 = 0; i13 < this.mIndexs.size(); i13++) {
            if (this.mIndexs.get(i13).floatValue() >= 2.0f) {
                this.mRulerLines.add(1);
                if (!this.mRulerLineZoom.contains(this.mIndexs.get(i13))) {
                    this.mRulerLineZoom.add(this.mIndexs.get(i13));
                }
            }
        }
        if (this.mZoomIndexs.contains(Float.valueOf(this.mZoomRatioMax))) {
            this.mUnitCount = this.mUnitRatios.size();
        } else {
            float f14 = (1.0f / f10) * (this.mZoomRatioMax - f10);
            this.mUnitCount = this.mUnitRatios.size() + f14;
            this.mUnitRatios.add(Float.valueOf(f14));
            this.mZoomIndexs.add(Float.valueOf(this.mZoomRatioMax));
        }
        this.mFocusLensOnlyHighLightValue.add(Float.valueOf(35.0f));
        k0 k0Var = (k0) Z.a.i().v(k0.class);
        ArrayList arrayListL = k0Var.l();
        if (k0Var.isSupportMode(this.mCurrentMode) && Z.a.f().I() && !arrayListL.isEmpty()) {
            this.mFocusLensOnlyHighLightValue.clear();
            this.mFocusLensOnlyHighLightValue.addAll(arrayListL);
        }
        float fD = Wb.g.d();
        C3593b.C0436b.f29857a.U0();
        int iIntValue = 0;
        int i14 = 0;
        int iIntValue2 = 0;
        for (int i15 = 0; i15 < this.mZoomIndexs.size() - 1; i15++) {
            if (this.mZoomIndexs.get(i15).floatValue() < 2.0f) {
                int i16 = i15 + 1;
                float fFloatValue = (this.mZoomIndexs.get(i16).floatValue() - this.mZoomIndexs.get(i15).floatValue()) / this.mRulerLines.get(i15).intValue();
                while (i14 < this.mIndexs.size() && this.mIndexs.get(i14).floatValue() >= this.mZoomIndexs.get(i15).floatValue() && this.mIndexs.get(i14).floatValue() <= this.mZoomIndexs.get(i16).floatValue()) {
                    StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint zoomStopPoint = new StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint();
                    zoomStopPoint.setZoomIndex(Math.round((this.mIndexs.get(i14).floatValue() - this.mZoomIndexs.get(i15).floatValue()) / fFloatValue) + iIntValue2);
                    zoomStopPoint.setZoomRatio(this.mIndexs.get(i14).floatValue());
                    if (this.mIndexs.get(i14).floatValue() < 2.0f || fD == 2.0f) {
                        zoomStopPoint.setShowFocalLens(true);
                    }
                    this.mZoomStopPoints.put(Math.round((this.mIndexs.get(i14).floatValue() - this.mZoomIndexs.get(i15).floatValue()) / fFloatValue) + iIntValue2, zoomStopPoint);
                    i14++;
                }
                iIntValue2 += this.mRulerLines.get(i15).intValue();
                iIntValue += this.mRulerLines.get(i15).intValue();
            }
        }
        int i17 = this.mZoomRatioMin >= 2.0f ? 0 : 2;
        if (this.mIsSuperMoon) {
            StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint zoomStopPoint2 = new StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint();
            zoomStopPoint2.setZoomIndex(0);
            zoomStopPoint2.setZoomRatio(this.mZoomRatioMin);
            zoomStopPoint2.setShowFocalLens(true);
            this.mZoomStopPoints.put(0, zoomStopPoint2);
        }
        if (!this.mIsSuperMoon && C3593b.C0436b.f29857a.a1() && F3.f.T().j() >= 0 && this.mRulerLines.size() > 3) {
            StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint zoomStopPoint3 = new StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint();
            zoomStopPoint3.setZoomIndex(this.mRulerLines.get(3).intValue() + iIntValue);
            float fD2 = Wb.g.d();
            if (i14 < this.mIndexs.size()) {
                fD2 = this.mIndexs.get(i14).floatValue();
            }
            zoomStopPoint3.setZoomRatio(fD2);
            this.mZoomStopPoints.put(this.mRulerLines.get(3).intValue() + iIntValue, zoomStopPoint3);
        }
        if (!this.mIsSuperMoon) {
            C3593b.C0436b.f29857a.U0();
        }
        float f15 = (Z.a.f().K() && F3.f.T().f2680a.f2662a == F3.f.T().J()) ? 1.0f : 2.0f;
        int i18 = 0;
        while (true) {
            if (i18 >= this.mZoomStopPoints.size()) {
                i18 = i17;
                break;
            }
            SparseArray<StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint> sparseArray = this.mZoomStopPoints;
            if (sparseArray.get(sparseArray.keyAt(i18)).getZoomRatio() == f15) {
                break;
            } else {
                i18++;
            }
        }
        Log.d(TAG, "initValue mRulerLines = " + this.mRulerLines, new Object[0]);
        while (iIntValue2 < getItemCount()) {
            int i19 = 0;
            while (true) {
                if (i19 < this.mZoomStopPoints.size()) {
                    if (i17 < this.mIndexs.size()) {
                        SparseArray<StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint> sparseArray2 = this.mZoomStopPoints;
                        if (sparseArray2.get(sparseArray2.keyAt(i19)).getZoomRatio() == this.mIndexs.get(i17).floatValue()) {
                            i17++;
                            break;
                        }
                    }
                    i19++;
                } else {
                    if (!this.mZoomStopPoints.contains(iIntValue2) && i17 < this.mIndexs.size()) {
                        StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint zoomStopPoint4 = new StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint();
                        zoomStopPoint4.setZoomIndex(iIntValue2);
                        zoomStopPoint4.setZoomRatio(this.mIndexs.get(i17).floatValue());
                        this.mZoomStopPoints.put(iIntValue2, zoomStopPoint4);
                        i17++;
                    }
                    iIntValue2 += this.mRulerLines.get(i18).intValue();
                    i18++;
                }
            }
        }
        stopPointUnitRatios();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.HorizontalStopPointScaleZoomSliderDrawAdapter
    public boolean isActionUp() {
        return this.mPreMotionEvent == 1;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public String mapAngleToValue(final float f10) {
        String strValueOf;
        int iIndexOf;
        int i10;
        float fAbs = (Math.abs(f10) / this.mTotalAngle) * this.mUnitCount;
        String strValueOf2 = null;
        float fFloatValue = 0.0f;
        if (isNonSAT() && this.mZoomRatioMin < 1.0f) {
            if (this.mStopPointsAngleItem.stream().anyMatch(new d(f10, 0)) && (iIndexOf = this.mStopPointsAngleItem.indexOf(Float.valueOf(f10))) > 0 && iIndexOf - 1 < this.mStopPointUnitRatios.size()) {
                fAbs = this.mStopPointUnitRatios.get(i10).floatValue();
            }
            int i11 = 0;
            while (true) {
                if (i11 >= this.mUnitRatios.size()) {
                    break;
                }
                if (fAbs > this.mUnitRatios.get(i11).floatValue() + fFloatValue) {
                    fFloatValue += this.mUnitRatios.get(i11).floatValue();
                    i11++;
                } else if (i11 != 0 || fAbs >= this.mUnitRatios.get(i11).floatValue()) {
                    float f11 = fAbs - fFloatValue;
                    float fFloatValue2 = f11 / this.mUnitRatios.get(i11).floatValue();
                    float fFloatValue3 = this.mZoomIndexs.get(i11 + 1).floatValue() - this.mZoomIndexs.get(i11).floatValue();
                    strValueOf = String.valueOf((fFloatValue3 * fFloatValue2) + this.mZoomIndexs.get(i11).floatValue());
                    StringBuilder sbJ = j.j("mapAngleToValue currentUnit = ", fAbs, ", currentUnitRatios = ", fFloatValue, ", extraUnit = ");
                    sbJ.append(f11);
                    sbJ.append(", tempPercentage = ");
                    sbJ.append(fFloatValue2);
                    sbJ.append(", temp = ");
                    sbJ.append(fFloatValue3);
                    sbJ.append(", value = ");
                    sbJ.append(strValueOf);
                    Log.d(TAG, sbJ.toString(), new Object[0]);
                } else {
                    float fFloatValue4 = this.mZoomIndexs.get(i11 + 1).floatValue() - this.mZoomIndexs.get(i11).floatValue();
                    float fFloatValue5 = this.mUnitRatios.get(i11).floatValue() - (this.mUnitRatios.get(i11).floatValue() / ((int) Math.round((((double) fFloatValue4) / 0.1d) + 1.0d)));
                    strValueOf2 = fAbs <= fFloatValue5 ? String.valueOf(((fAbs / fFloatValue5) * fFloatValue4) + this.mZoomIndexs.get(i11).floatValue()) : String.valueOf(-1.0f);
                    StringBuilder sbJ2 = j.j("mapAngleToValue currentUnit = ", fAbs, ", currentUnitRatios = ", fFloatValue, ", temp = ");
                    sbJ2.append(fFloatValue4);
                    sbJ2.append(", value = ");
                    sbJ2.append(strValueOf2);
                    Log.d(TAG, sbJ2.toString(), new Object[0]);
                }
            }
        } else {
            if (this.mStopPointsAngleItem.stream().anyMatch(new Predicate() { // from class: com.android.camera2.compat.theme.custom.mm.adapter.e
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return HorizontalNonSATTypeZoomSliderDrawAdapter.lambda$mapAngleToValue$3(f10, (Float) obj);
                }
            }) && (-f10) == this.mTotalAngle) {
                return String.valueOf(this.mZoomRatioMax);
            }
            for (int i12 = 0; i12 < this.mUnitRatios.size(); i12++) {
                if (fAbs <= this.mUnitRatios.get(i12).floatValue() + fFloatValue) {
                    float f12 = fAbs - fFloatValue;
                    float fFloatValue6 = f12 / this.mUnitRatios.get(i12).floatValue();
                    float fFloatValue7 = this.mZoomIndexs.get(i12 + 1).floatValue() - this.mZoomIndexs.get(i12).floatValue();
                    strValueOf = String.valueOf((fFloatValue7 * fFloatValue6) + this.mZoomIndexs.get(i12).floatValue());
                    StringBuilder sbJ3 = j.j("mapAngleToValue currentUnit = ", fAbs, ", currentUnitRatios = ", fFloatValue, ", extraUnit = ");
                    sbJ3.append(f12);
                    sbJ3.append(", tempPercentage = ");
                    sbJ3.append(fFloatValue6);
                    sbJ3.append(", temp = ");
                    sbJ3.append(fFloatValue7);
                    sbJ3.append(", value = ");
                    sbJ3.append(strValueOf);
                    Log.d(TAG, sbJ3.toString(), new Object[0]);
                    strValueOf2 = strValueOf;
                    break;
                }
                fFloatValue += this.mUnitRatios.get(i12).floatValue();
            }
        }
        return strValueOf2 == null ? String.valueOf(this.mZoomRatioMin) : strValueOf2;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.HorizontalStopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float mapValueToAngle(String str) {
        float fFloatValue;
        float f10;
        String str2 = this.mCurrentValue;
        float f11 = 0.0f;
        if (str2 == null) {
            return 0.0f;
        }
        if (!str2.equals(str)) {
            this.mCurrentValue = str;
        }
        float fZ = Float.parseFloat(str);
        if (isNonSAT() && fZ != -1.0f) {
            fZ = Ag.a.z(fZ);
        }
        int i10 = 0;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        while (i10 < this.mZoomIndexs.size() - 2) {
            int i11 = i10 + 1;
            fFloatValue3 = this.mZoomIndexs.get(i11).floatValue();
            if (fZ > 2.0f) {
                if (fZ >= this.mZoomIndexs.get(i10).floatValue() && fZ <= this.mZoomIndexs.get(i11).floatValue()) {
                    fFloatValue = (((((fZ - this.mZoomIndexs.get(i10).floatValue()) * 10.0f) / (this.mZoomIndexs.get(i11).floatValue() - this.mZoomIndexs.get(i10).floatValue())) / 10.0f) + fFloatValue2) / this.mUnitCount;
                    f10 = this.mTotalAngle;
                    f11 = -(fFloatValue * f10);
                    break;
                }
                fFloatValue2 += this.mUnitRatios.get(i10).floatValue();
                i10 = i11;
            } else {
                if (fZ >= this.mZoomIndexs.get(i10).floatValue() && fZ <= this.mZoomIndexs.get(i11).floatValue()) {
                    if (!isNonSAT() || fZ >= 1.0f) {
                        fFloatValue = (((((fZ - this.mZoomIndexs.get(i10).floatValue()) * this.mRulerLines.get(i10).intValue()) / (this.mZoomIndexs.get(i11).floatValue() - this.mZoomIndexs.get(i10).floatValue())) / this.mRulerLines.get(i10).intValue()) + fFloatValue2) / this.mUnitCount;
                        f10 = this.mTotalAngle;
                    } else {
                        fFloatValue = (((((fZ - this.mZoomIndexs.get(i10).floatValue()) * (this.mRulerLines.get(i10).intValue() - 1)) / (this.mZoomIndexs.get(i11).floatValue() - this.mZoomIndexs.get(i10).floatValue())) / this.mRulerLines.get(i10).intValue()) + fFloatValue2) / this.mUnitCount;
                        f10 = this.mTotalAngle;
                    }
                    f11 = -(fFloatValue * f10);
                    break;
                }
                fFloatValue2 += this.mUnitRatios.get(i10).floatValue();
                i10 = i11;
            }
        }
        if (fZ > fFloatValue3 && fZ <= this.mZoomRatioMax) {
            f11 = -((X.e(fZ, fFloatValue3, fFloatValue3, fFloatValue2) / this.mUnitCount) * this.mTotalAngle);
        }
        Log.d(TAG, S.e(f11, "mapValueToAngle angle = "), new Object[0]);
        return f11;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public void onPositionSelect(float f10, int i10, int i11) {
        if (f10 == this.mRotateAngle && i10 == 2) {
            Log.v(TAG, "onPositionSelect angle = " + f10 + ", same as mRotateAngle");
            return;
        }
        float fFloatValue = Float.valueOf(mapAngleToValue(f10)).floatValue();
        this.mPreMotionEvent = i10;
        StringBuilder sbJ = j.j(" onPositionSelect : angle = ", f10, " currentValue = ", fFloatValue, " mPreZoomValue = ");
        sbJ.append(this.mPreZoomValue);
        sbJ.append(" motionEvent = ");
        sbJ.append(i10);
        Log.d(TAG, sbJ.toString(), new Object[0]);
        if (fFloatValue == -1.0f) {
            this.mRotateAngle = f10;
            onPositionSelectWithoutSetting(f10, i10, i11);
            this.mPreZoomValue = fFloatValue;
        } else if (this.mPreZoomValue != -1.0f) {
            onPreZoomValueInGap(fFloatValue, f10, i10, i11);
        } else {
            onPreZoomValueNotInGap(fFloatValue, f10, i10, i11);
        }
    }

    public void onPositionSelectOrigin(float f10, int i10, int i11) {
        float fSnapHelperTransform = snapHelperTransform(f10);
        float fSnapHelperTransform2 = snapHelperTransform(-this.mFinalScaleRingStartAngle);
        boolean zIsSupportedZoomItemSlideOn = isSupportedZoomItemSlideOn(this.mRotateAngle, f10, this.mAngleItem);
        boolean z4 = this.mRotateAngle - f10 > 0.0f;
        if ((i10 == 1 || i10 == 3) && isNonSAT()) {
            this.mRotateAngle = fSnapHelperTransform;
        } else {
            this.mRotateAngle = f10;
        }
        String strMapAngleToValue = mapAngleToValue(this.mRotateAngle);
        String strMapAngleToValue2 = mapAngleToValue(fSnapHelperTransform);
        String strMapAngleToValue3 = mapAngleToValue(fSnapHelperTransform2);
        StringBuilder sbG = P.g("onPositionSelect value = ", strMapAngleToValue, ", tempValue = ", strMapAngleToValue2, ", mCurrentValue = ");
        X.o(sbG, this.mCurrentValue, ", scaleRingStartValue = ", strMapAngleToValue3, ", mRotateAngle = ");
        sbG.append(this.mRotateAngle);
        Log.d(TAG, sbG.toString(), new Object[0]);
        if (this.mListener == null || strMapAngleToValue2 == null || strMapAngleToValue == null || strMapAngleToValue3 == null) {
            return;
        }
        if (zIsSupportedZoomItemSlideOn && i10 != 1) {
            this.mCurrentValue = strMapAngleToValue2;
            float f11 = Float.parseFloat(strMapAngleToValue2);
            float f12 = Float.parseFloat(strMapAngleToValue3);
            boolean zContains = this.mIndexs.contains(Float.valueOf(f11));
            if (f11 <= f12) {
                this.mListener.onZoomItemSlideOn(zContains);
            } else if (zIsSupportedZoomItemSlideOn) {
                this.mListener.onZoomItemSlideOn(true);
            }
        }
        if (i10 == 1 && isNonSAT()) {
            this.mListener.onZoomDataChanged(String.valueOf(Math.round(Float.valueOf(strMapAngleToValue2).floatValue() * 100.0f) / 100.0f), i11, z4, zIsSupportedZoomItemSlideOn, true);
        } else {
            this.mListener.onZoomDataChanged(strMapAngleToValue, i11, z4, zIsSupportedZoomItemSlideOn, false);
        }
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
            boolean zContains = this.mIndexs.contains(Float.valueOf(f12));
            if (f12 <= f13) {
                this.mListener.onZoomItemSlideOn(zContains);
            } else {
                this.mListener.onZoomItemSlideOn(true);
            }
        }
        if (i10 != 1) {
            this.mListener.onZoomDataChangedWithoutSetting(strMapAngleToValue, i11, this.mPreZoomValue);
            return;
        }
        float fRound = Math.round(Float.valueOf(strMapAngleToValue2).floatValue() * 100.0f) / 100.0f;
        this.mListener.onZoomDataChanged(String.valueOf(fRound), i11, z4, zIsSupportedZoomItemSlideOn, true);
        this.mPreZoomRatio = fRound;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter
    public void setCurrentZoomRange(Range<Float> range) {
        this.mCurrentZoomRange = range;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float snapHelperTransform(float f10) {
        float fAbs = (Math.abs(f10) / this.mTotalAngle) * this.mUnitCount;
        float fFloatValue = 0.0f;
        int i10 = 0;
        while (i10 < this.mUnitRatios.size()) {
            if (fAbs <= this.mUnitRatios.get(i10).floatValue() + fFloatValue) {
                int iRound = (i10 >= 1 || this.mScaleRingStartPisition == 0) ? Math.round(this.mZoomIndexs.get(i10 + 1).floatValue() - this.mZoomIndexs.get(i10).floatValue()) * 10 : this.mRulerLines.get(i10).intValue();
                float fFloatValue2 = this.mUnitRatios.get(i10).floatValue() / iRound;
                int i11 = 0;
                while (true) {
                    if (i11 >= iRound) {
                        break;
                    }
                    float f11 = (i11 * fFloatValue2) + fFloatValue;
                    if (fAbs >= f11) {
                        float f12 = ((i11 + 1) * fFloatValue2) + fFloatValue;
                        if (fAbs <= f12) {
                            boolean z4 = fAbs <= (fFloatValue2 / 2.0f) + f11;
                            if (!isNonSAT() || i10 >= 1 || this.mZoomRatioMin >= 1.0f) {
                                fAbs = z4 ? f11 : f12;
                            } else {
                                if (i11 == iRound - 1) {
                                    if (z4) {
                                        fAbs = ((i11 - 1) * fFloatValue2) + fFloatValue;
                                    }
                                } else if (i11 != iRound - 2 && !z4) {
                                }
                            }
                        }
                    }
                    i11++;
                }
                return (fAbs / this.mUnitCount) * (-1.0f) * this.mTotalAngle;
            }
            fFloatValue += this.mUnitRatios.get(i10).floatValue();
            i10++;
        }
        return 0.0f;
    }
}
