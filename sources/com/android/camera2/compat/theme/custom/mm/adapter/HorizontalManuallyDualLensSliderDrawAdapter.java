package com.android.camera2.compat.theme.custom.mm.adapter;

import A.C0594m2;
import A.S;
import A.X;
import A3.H2;
import A3.U;
import android.content.Context;
import android.util.Range;
import android.util.SparseArray;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.android.camera2.compat.theme.custom.mm.StopPointValueListener;
import com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class HorizontalManuallyDualLensSliderDrawAdapter extends HorizontalStopPointScaleZoomSliderDrawAdapter {
    protected static final float EVERY_STOP_POINT_SCALE_VALUE_ANGLE = 36.0f;
    private static final String TAG = "HorizontalManuallyDualLensSliderDrawAdapter";

    public HorizontalManuallyDualLensSliderDrawAdapter(Context context, int i10, StopPointValueListener stopPointValueListener, boolean z4, boolean z7, boolean z10) {
        super(context, false, i10, stopPointValueListener, z4, z7, z10);
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    private void initZoomIndex(int i10) {
        this.mIndexs = new ArrayList();
        String strF = j.f(this.mCurrentMode);
        ArrayList arrayListQ = h.Q(i10, strF);
        if (arrayListQ != null && !arrayListQ.isEmpty()) {
            this.mIndexs.addAll(arrayListQ);
            return;
        }
        if ("ultra".equals(strF)) {
            this.mIndexs.add(Float.valueOf(this.mZoomRatioMin));
            this.mIndexs.add(Float.valueOf(1.0f));
            float f10 = this.mZoomRatioMax;
            if (f10 > 1.0f) {
                this.mIndexs.add(Float.valueOf(f10));
            }
        } else if ("wide".equals(strF)) {
            if (i10 == 167) {
                this.mIndexs.add(Float.valueOf(this.mZoomRatioMin));
                this.mIndexs.add(Float.valueOf(2.0f));
                this.mIndexs.add(Float.valueOf(3.0f));
                this.mIndexs.add(Float.valueOf(5.0f));
                this.mIndexs.add(Float.valueOf(this.mZoomRatioMax));
            } else {
                this.mIndexs.add(Float.valueOf(this.mZoomRatioMin));
                this.mIndexs.add(Float.valueOf(2.0f));
                this.mIndexs.add(Float.valueOf(3.0f));
                if (!this.mIndexs.contains(Float.valueOf(this.mZoomRatioMax))) {
                    this.mIndexs.add(Float.valueOf(this.mZoomRatioMax));
                }
            }
        } else if ("tele".equals(strF)) {
            if (i10 == 167) {
                this.mIndexs.add(Float.valueOf(this.mZoomRatioMin));
                this.mIndexs.add(Float.valueOf(5.0f));
                this.mIndexs.add(Float.valueOf(10.0f));
                float f11 = this.mZoomRatioMax;
                if (f11 > 10.0f) {
                    this.mIndexs.add(Float.valueOf(f11));
                }
            } else {
                this.mIndexs.add(Float.valueOf(this.mZoomRatioMin));
                this.mIndexs.add(Float.valueOf(6.0f));
                float f12 = this.mZoomRatioMax;
                if (f12 > 6.0f) {
                    this.mIndexs.add(Float.valueOf(f12));
                }
            }
        } else if (!"Standalone".equals(strF)) {
            if (!"macro".equals(strF)) {
                throw new IllegalStateException("initZoomIndex(): Unknown camera lens type: ".concat(strF));
            }
            this.mIndexs.add(Float.valueOf(this.mZoomRatioMin));
            this.mIndexs.add(Float.valueOf(this.mZoomRatioMax));
        } else if (i10 == 167) {
            this.mIndexs.add(Float.valueOf(this.mZoomRatioMin));
            this.mIndexs.add(Float.valueOf(10.0f));
            this.mIndexs.add(Float.valueOf(30.0f));
            float f13 = this.mZoomRatioMax;
            if (f13 > 30.0f) {
                this.mIndexs.add(Float.valueOf(f13));
            }
        } else {
            this.mIndexs.add(Float.valueOf(this.mZoomRatioMin));
            this.mIndexs.add(Float.valueOf(10.0f));
            float f14 = this.mZoomRatioMax;
            if (f14 > 10.0f) {
                this.mIndexs.add(Float.valueOf(f14));
            }
        }
        for (Float f15 : this.mStopPointEquivalentFocalLengthZooms) {
            int i11 = 0;
            while (true) {
                if (i11 >= this.mIndexs.size()) {
                    break;
                }
                if (f15.floatValue() < this.mIndexs.get(i11).floatValue()) {
                    this.mIndexs.add(i11, f15);
                    break;
                }
                i11++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$initAngle$0(float f10, Float f11) {
        return f11.floatValue() == f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$initAngle$1(float f10, Float f11) {
        return f11.floatValue() == f10;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e8  */
    @Override // com.android.camera2.compat.theme.custom.mm.adapter.HorizontalStopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float getItemAngle(int i10) {
        float fFloatValue;
        int iIntValue;
        int i11;
        if (i10 == 0) {
            fFloatValue = getRotateAngle();
        } else if (!h.S0(this.mCurrentMode)) {
            List<Integer> list = this.mRulerLines;
            if (list != null && list.size() >= 2) {
                if (i10 > this.mRulerLines.get(0).intValue() || this.mScaleRingStartPisition == 0) {
                    if (this.mRulerLines.get(0).intValue() < i10) {
                        if (i10 <= this.mRulerLines.get(1).intValue() + this.mRulerLines.get(0).intValue() && i10 <= this.mScaleRingStartPisition) {
                            iIntValue = this.mRulerLines.get(1).intValue();
                        }
                    }
                    int i12 = this.mScaleRingStartPisition;
                    if (i10 > i12) {
                        int i13 = i10 - i12;
                        List<Float> list2 = this.mStopPointUnitRatios;
                        if (list2 != null && i13 < list2.size()) {
                            fFloatValue = (this.mStopPointUnitRatios.get(i13).floatValue() - this.mStopPointUnitRatios.get(i13 - 1).floatValue()) * EVERY_STOP_POINT_SCALE_VALUE_ANGLE;
                        }
                    }
                } else {
                    iIntValue = this.mRulerLines.get(0).intValue();
                }
                fFloatValue = EVERY_STOP_POINT_SCALE_VALUE_ANGLE / iIntValue;
            }
        } else if (i10 >= this.mRulerLineZoom.size() || i10 - 1 < 0) {
            fFloatValue = 0.0f;
        } else {
            float fFloatValue2 = this.mRulerLineZoom.get(i10).floatValue();
            float fFloatValue3 = this.mRulerLineZoom.get(i11).floatValue();
            fFloatValue = fFloatValue2 == this.mZoomRatioMax ? this.mTotalAngle - mapValueToAngleFunction(fFloatValue3) : mapValueToAngleFunction(fFloatValue2) - mapValueToAngleFunction(fFloatValue3);
        }
        if (this.mInit && i10 > 0 && i10 <= this.mScaleRingStartPisition) {
            this.mFinalScaleRingStartAngle = Math.abs(fFloatValue) + this.mFinalScaleRingStartAngle;
        }
        return (this.mIsVerType || isRtl()) ? -fFloatValue : fFloatValue;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getMinRotateAngle() {
        return -(this.mUnitCount * EVERY_STOP_POINT_SCALE_VALUE_ANGLE);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public String getScaleTextValue(int i10) {
        StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint zoomStopPoint = this.mZoomStopPoints.get(i10);
        if (zoomStopPoint != null) {
            return (zoomStopPoint.getZoomRatio() * 10.0f) % 10.0f == 0.0f ? String.valueOf((int) zoomStopPoint.getZoomRatio()) : String.valueOf(zoomStopPoint.getZoomRatio());
        }
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.HorizontalStopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter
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
                final float f10 = (this.mIsVerType || isRtl()) ? itemAngle : -itemAngle;
                if (this.mAngleItem.stream().noneMatch(new Predicate() { // from class: com.android.camera2.compat.theme.custom.mm.adapter.a
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return HorizontalManuallyDualLensSliderDrawAdapter.lambda$initAngle$0(f10, (Float) obj);
                    }
                })) {
                    this.mAngleItem.add(Float.valueOf(f10));
                }
                if (this.mZoomStopPoints.contains(i10) && this.mStopPointsAngleItem.stream().noneMatch(new Predicate() { // from class: com.android.camera2.compat.theme.custom.mm.adapter.b
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return HorizontalManuallyDualLensSliderDrawAdapter.lambda$initAngle$1(f10, (Float) obj);
                    }
                })) {
                    this.mStopPointsAngleItem.add(Float.valueOf(f10));
                }
            }
            this.mInit = false;
            this.mAngleItem.sort((this.mIsVerType || isRtl()) ? Comparator.naturalOrder() : Comparator.reverseOrder());
            this.mStopPointsAngleItem.sort((this.mIsVerType || isRtl()) ? Comparator.naturalOrder() : Comparator.reverseOrder());
        }
        Log.d(TAG, "initAngle mStopPointsAngleItem = " + this.mStopPointsAngleItem + " mAngleItem = " + this.mAngleItem, new Object[0]);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter
    public void initValue(boolean z4) {
        Float[] fArr;
        if (this.mCurrentMode == 225) {
            boolean z7 = C3593b.f29847h;
            SparseArray<SparseArray<Float[]>> sparseArrayY0 = C3593b.C0436b.f29857a.e.Y0();
            if (sparseArrayY0 != null && sparseArrayY0.contains(this.mCurrentMode) && (fArr = sparseArrayY0.get(this.mCurrentMode).get(0)) != null) {
                this.mStopPointEquivalentFocalLengthZooms = Arrays.asList(fArr);
            }
        } else {
            boolean z10 = C3593b.f29847h;
            this.mStopPointEquivalentFocalLengthZooms = C3593b.C0436b.f29857a.c();
        }
        Range<Float> range = (Range) a4.c.impl().map(new U(8)).orElse(L5.b.f4757a);
        Range<Float> range2 = this.mCurrentZoomRange;
        if (range2 != null) {
            range = range2;
        }
        this.mZoomRatioMax = ((Float) range.getUpper()).floatValue();
        this.mZoomRatioMin = ((Float) range.getLower()).floatValue();
        if (this.mIsVerType) {
            initZoomIndex(this.mCurrentMode);
        } else {
            ArrayList arrayList = new ArrayList();
            this.mIndexs = arrayList;
            h.a0(arrayList, this.mCurrentMode, this.mZoomRatioMin, this.mZoomRatioMax, this.mStopPointEquivalentFocalLengthZooms);
        }
        StringBuilder sb2 = new StringBuilder("ZOOM RATIO RANGE [");
        sb2.append(this.mZoomRatioMin);
        sb2.append(", ");
        Log.d(TAG, C0594m2.g(sb2, "]", this.mZoomRatioMax), new Object[0]);
        float f10 = this.mZoomRatioMin;
        if (f10 < 1.0f) {
            this.mUnitRatios.add(Float.valueOf(1.0f));
            int iRound = Math.round((1.0f - this.mZoomRatioMin) / 0.1f);
            this.mRulerLines.add(Integer.valueOf(iRound));
            for (int i10 = 0; i10 < iRound; i10++) {
                float f11 = (i10 * 0.1f) + this.mZoomRatioMin;
                if (!this.mRulerLineZoom.contains(Float.valueOf(f11))) {
                    this.mRulerLineZoom.add(Float.valueOf(f11));
                }
            }
            this.mScaleLineUnitOneEnd = Math.round((1.0f - this.mZoomRatioMin) / 0.1f);
            this.mZoomIndexs.add(Float.valueOf(this.mZoomRatioMin));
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
        if (L.m(this.mCurrentMode)) {
            this.mFocusLensOnlyHighLightValue.add(Float.valueOf(28.0f));
        } else {
            this.mFocusLensOnlyHighLightValue.add(Float.valueOf(35.0f));
        }
        int iIntValue = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < this.mZoomIndexs.size() - 1; i15++) {
            if (this.mZoomIndexs.get(i15).floatValue() < 2.0f) {
                int i16 = i15 + 1;
                float fFloatValue = (this.mZoomIndexs.get(i16).floatValue() - this.mZoomIndexs.get(i15).floatValue()) / this.mRulerLines.get(i15).intValue();
                while (i14 < this.mIndexs.size() && this.mIndexs.get(i14).floatValue() >= this.mZoomIndexs.get(i15).floatValue() && this.mIndexs.get(i14).floatValue() <= this.mZoomIndexs.get(i16).floatValue()) {
                    StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint zoomStopPoint = new StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint();
                    zoomStopPoint.setZoomIndex(Math.round((this.mIndexs.get(i14).floatValue() - this.mZoomIndexs.get(i15).floatValue()) / fFloatValue) + iIntValue);
                    zoomStopPoint.setZoomRatio(this.mIndexs.get(i14).floatValue());
                    this.mZoomStopPoints.put(Math.round((this.mIndexs.get(i14).floatValue() - this.mZoomIndexs.get(i15).floatValue()) / fFloatValue) + iIntValue, zoomStopPoint);
                    i14++;
                }
                iIntValue += this.mRulerLines.get(i15).intValue();
            }
        }
        if (this.mScaleRingStartPisition == 0) {
            for (int i17 = 0; i17 < this.mRulerLines.size(); i17++) {
                StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint zoomStopPoint2 = new StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint();
                zoomStopPoint2.setZoomIndex((this.mRulerLines.get(i17).intValue() + iIntValue) - 1);
                if (i17 < this.mIndexs.size()) {
                    zoomStopPoint2.setZoomRatio(this.mIndexs.get(i17).floatValue());
                    Iterator<Float> it = this.mStopPointEquivalentFocalLengthZooms.iterator();
                    while (it.hasNext()) {
                        if (this.mIndexs.get(i17).floatValue() == it.next().floatValue()) {
                            zoomStopPoint2.setShowFocalLens(true);
                        }
                    }
                }
                this.mZoomStopPoints.put((this.mRulerLines.get(i17).intValue() + iIntValue) - 1, zoomStopPoint2);
                iIntValue += this.mRulerLines.get(i17).intValue();
            }
        } else if (this.mCurrentMode != 225 || this.mIsVerType) {
            for (int i18 = 2; i18 < this.mRulerLines.size() && i18 < this.mIndexs.size() && this.mIndexs.get(i18).floatValue() > 2.0f; i18++) {
                StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint zoomStopPoint3 = new StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint();
                zoomStopPoint3.setZoomIndex(this.mRulerLines.get(i18).intValue() + iIntValue);
                if (i18 < this.mIndexs.size()) {
                    zoomStopPoint3.setZoomRatio(this.mIndexs.get(i18).floatValue());
                    Iterator<Float> it2 = this.mStopPointEquivalentFocalLengthZooms.iterator();
                    while (it2.hasNext()) {
                        if (this.mIndexs.get(i18).floatValue() == it2.next().floatValue()) {
                            zoomStopPoint3.setShowFocalLens(true);
                        }
                    }
                }
                this.mZoomStopPoints.put(this.mRulerLines.get(i18).intValue() + iIntValue, zoomStopPoint3);
                iIntValue += this.mRulerLines.get(i18).intValue();
            }
        }
        Log.d(TAG, "initValue mRulerLines = " + this.mRulerLines + ", mUnitCount = " + this.mUnitCount + ", mZoomIndexs = " + this.mZoomIndexs, new Object[0]);
        this.mTotalAngle = this.mUnitCount * EVERY_STOP_POINT_SCALE_VALUE_ANGLE;
        stopPointUnitRatios();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter
    public boolean isSupportedZoomItemSlideOn(float f10, float f11, List<Float> list) {
        float minRotateAngle = getMinRotateAngle();
        if ((f10 == 0.0f && f11 == 0.0f) || (f10 == minRotateAngle && f11 == minRotateAngle)) {
            return false;
        }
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

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public String mapAngleToValue(float f10) {
        float fAbs = Math.abs(f10);
        float f11 = this.mUnitCount;
        float f12 = (fAbs / (EVERY_STOP_POINT_SCALE_VALUE_ANGLE * f11)) * f11;
        if (h.S0(this.mCurrentMode)) {
            return String.valueOf(mapAngleToValueFunction(Math.abs(f10)));
        }
        float fFloatValue = 0.0f;
        for (int i10 = 0; i10 < this.mUnitRatios.size(); i10++) {
            if (f12 <= this.mUnitRatios.get(i10).floatValue() + fFloatValue) {
                float f13 = f12 - fFloatValue;
                float fFloatValue2 = f13 / this.mUnitRatios.get(i10).floatValue();
                float fFloatValue3 = this.mZoomIndexs.get(i10 + 1).floatValue() - this.mZoomIndexs.get(i10).floatValue();
                String strValueOf = String.valueOf((fFloatValue3 * fFloatValue2) + this.mZoomIndexs.get(i10).floatValue());
                StringBuilder sbJ = K2.j.j("mapAngleToValue currentUnit = ", f12, ", currentUnitRatios = ", fFloatValue, ", extraUnit = ");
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

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter
    @JacocoIgnore(ignore = false, key = "isSupportFitZoomPanelCurve", type = 0)
    public float mapAngleToValueFunction(float f10) {
        float fPow = (float) Math.pow(2.0d, (f10 / this.mAngleUnit) - 1.0f);
        if (this.mZoomRatioMin == 1.0f) {
            fPow = (float) Math.pow(2.0d, f10 / this.mAngleUnit);
        }
        double dLog = log(2, this.mZoomRatioMax);
        if (this.mZoomIndexs.size() - 2 >= 0 && dLog % 1.0d > 0.0d) {
            float fFloatValue = ((Float) H2.g(2, this.mZoomIndexs)).floatValue();
            if (fPow > fFloatValue) {
                float fLog = ((float) log(2, (this.mZoomRatioMin < 1.0f ? 2 : 1) * fFloatValue)) * this.mAngleUnit;
                float f11 = this.mTotalAngle;
                float f12 = this.mZoomRatioMax;
                float f13 = (f11 - fLog) / (f12 - fFloatValue);
                return (f10 - (f11 - (f12 * f13))) / f13;
            }
        }
        if (fPow >= 1.0f) {
            return fPow;
        }
        float f14 = this.mZoomRatioMin;
        float f15 = 0.5f / (1.0f - f14);
        return (fPow - (0.5f - (f14 * f15))) / f15;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016d  */
    @Override // com.android.camera2.compat.theme.custom.mm.adapter.HorizontalStopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float mapValueToAngle(String str) {
        int size;
        float fFloatValue;
        int i10;
        float f10;
        float fFloatValue2;
        float f11;
        String str2 = this.mCurrentValue;
        float f12 = 0.0f;
        if (str2 == null) {
            return 0.0f;
        }
        if (!str2.equals(str)) {
            this.mCurrentValue = str;
        }
        boolean zIsNonSAT = isNonSAT();
        float fZ = Float.parseFloat(str);
        if (zIsNonSAT) {
            fZ = Ag.a.z(fZ);
        }
        if (h.S0(this.mCurrentMode)) {
            f10 = -mapValueToAngleFunction(fZ);
        } else {
            int size2 = this.mZoomIndexs.size() - 2;
            String strF = j.f(this.mCurrentMode);
            if ("ultra".equals(strF) || L.m(this.mCurrentMode)) {
                size = this.mZoomIndexs.size();
            } else {
                if (j.X() && "wide".equals(strF)) {
                    if (this.mZoomRatioMax > 2.0f) {
                        size2 = 1;
                    } else {
                        size = this.mZoomIndexs.size();
                    }
                }
                float fFloatValue3 = 0.0f;
                fFloatValue = 0.0f;
                i10 = 0;
                while (i10 < size2) {
                    int i11 = i10 + 1;
                    fFloatValue = this.mZoomIndexs.get(i11).floatValue();
                    if (fZ > 2.0f) {
                        if (fZ >= this.mZoomIndexs.get(i10).floatValue() && fZ <= this.mZoomIndexs.get(i11).floatValue()) {
                            fFloatValue2 = ((((fZ - this.mZoomIndexs.get(i10).floatValue()) * 10.0f) / (this.mZoomIndexs.get(i11).floatValue() - this.mZoomIndexs.get(i10).floatValue())) / 10.0f) + fFloatValue3;
                            f11 = this.mUnitCount;
                            f12 = -((fFloatValue2 / f11) * f11 * EVERY_STOP_POINT_SCALE_VALUE_ANGLE);
                            break;
                        }
                        fFloatValue3 += this.mUnitRatios.get(i10).floatValue();
                        i10 = i11;
                    } else {
                        if (fZ >= this.mZoomIndexs.get(i10).floatValue() && fZ <= this.mZoomIndexs.get(i11).floatValue()) {
                            fFloatValue2 = ((((fZ - this.mZoomIndexs.get(i10).floatValue()) * this.mRulerLines.get(i10).intValue()) / (this.mZoomIndexs.get(i11).floatValue() - this.mZoomIndexs.get(i10).floatValue())) / this.mRulerLines.get(i10).intValue()) + fFloatValue3;
                            f11 = this.mUnitCount;
                            f12 = -((fFloatValue2 / f11) * f11 * EVERY_STOP_POINT_SCALE_VALUE_ANGLE);
                            break;
                        }
                        fFloatValue3 += this.mUnitRatios.get(i10).floatValue();
                        i10 = i11;
                    }
                }
                if (fZ > fFloatValue || fZ > this.mZoomRatioMax) {
                    f10 = f12;
                } else {
                    float fE = X.e(fZ, fFloatValue, fFloatValue, fFloatValue3);
                    float f13 = this.mUnitCount;
                    f10 = -((fE / f13) * f13 * EVERY_STOP_POINT_SCALE_VALUE_ANGLE);
                }
            }
            size2 = size - 1;
            float fFloatValue32 = 0.0f;
            fFloatValue = 0.0f;
            i10 = 0;
            while (i10 < size2) {
            }
            if (fZ > fFloatValue) {
                f10 = f12;
            }
        }
        Log.d(TAG, S.e(f10, "mapValueToAngle angle = "), new Object[0]);
        return f10;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter
    @JacocoIgnore(ignore = false, key = "isSupportFitZoomPanelCurve", type = 0)
    public float mapValueToAngleFunction(float f10) {
        double dLog = log(2, this.mZoomRatioMax);
        float f11 = this.mZoomRatioMin < 1.0f ? 2.0f : 1.0f;
        if (this.mZoomIndexs.size() - 2 >= 0 && dLog % 1.0d > 0.0d) {
            float fFloatValue = ((Float) H2.g(2, this.mZoomIndexs)).floatValue();
            if (f10 > fFloatValue) {
                float fLog = ((float) log(2, f11 * fFloatValue)) * this.mAngleUnit;
                float f12 = this.mTotalAngle;
                float f13 = this.mZoomRatioMax;
                float f14 = (f12 - fLog) / (f13 - fFloatValue);
                return (f10 * f14) + (f12 - (f13 * f14));
            }
        }
        if (f10 < 1.0f) {
            float f15 = this.mZoomRatioMin;
            float f16 = 0.5f / (1.0f - f15);
            f10 = (f10 * f16) + (0.5f - (f15 * f16));
        }
        double d = f11 * f10;
        return this.mZoomRatioMin == 1.0f ? ((float) log(2, d)) * this.mAngleUnit : ((float) log(2, d)) * this.mAngleUnit;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter
    public void stopPointUnitRatios() {
        String strF = j.f(this.mCurrentMode);
        boolean zEquals = "ultra".equals(strF);
        Float fValueOf = Float.valueOf(0.0f);
        int i10 = 0;
        float f10 = 1.0f;
        if (zEquals || "wide".equals(strF) || "macro".equals(strF)) {
            float f11 = 0.0f;
            float f12 = 0.0f;
            boolean z4 = false;
            while (i10 < this.mIndexs.size()) {
                if (this.mIndexs.get(i10).floatValue() < 1.0f) {
                    z4 = true;
                    f12 = 1.0f;
                } else if (this.mIndexs.get(i10).floatValue() == 1.0f) {
                    if (z4) {
                        this.mStopPointUnitRatios.add(Float.valueOf(f12));
                    }
                    f11 = f12;
                } else {
                    initStopPointUnitRatios(1.0f, i10, 0.0f, f11);
                }
                i10++;
            }
            return;
        }
        if ("tele".equals(strF)) {
            while (i10 < this.mIndexs.size()) {
                float fFloatValue = this.mIndexs.get(i10).floatValue();
                float f13 = this.mZoomRatioMin;
                if (fFloatValue == f13) {
                    this.mStopPointUnitRatios.add(fValueOf);
                    f10 = f13;
                } else {
                    initStopPointUnitRatios(f10, i10, 0.0f, 0.0f);
                }
                i10++;
            }
            return;
        }
        if ("Standalone".equals(strF)) {
            float f14 = this.mZoomRatioMin;
            while (i10 < this.mIndexs.size()) {
                if (this.mIndexs.get(i10).floatValue() == this.mZoomRatioMin) {
                    this.mStopPointUnitRatios.add(fValueOf);
                } else {
                    initStopPointUnitRatios(f14, i10, 0.0f, 0.0f);
                }
                i10++;
            }
        }
    }
}
