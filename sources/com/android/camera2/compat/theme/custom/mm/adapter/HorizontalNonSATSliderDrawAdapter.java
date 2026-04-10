package com.android.camera2.compat.theme.custom.mm.adapter;

import A.C0594m2;
import A.C0644w3;
import A.S;
import A.X;
import A3.U;
import O1.i;
import android.content.Context;
import android.util.Range;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.android.camera2.compat.theme.custom.mm.StopPointValueListener;
import com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class HorizontalNonSATSliderDrawAdapter extends HorizontalManuallyDualLensSliderDrawAdapter {
    private static final String TAG = "HorizontalNonSATSliderDrawAdapter";
    private int mCurrentCameraId;

    public HorizontalNonSATSliderDrawAdapter(Context context, int i10, int i11, StopPointValueListener stopPointValueListener, boolean z4) {
        super(context, i10, stopPointValueListener, false, z4, false);
        this.mCurrentCameraId = i11;
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    private void initZoomIndexVerType() {
        this.mIndexs = new ArrayList();
        int i10 = this.mCurrentCameraId;
        if (F3.f.f0(i10)) {
            this.mIndexs.add(Float.valueOf(this.mZoomRatioMin));
            this.mIndexs.add(Float.valueOf(1.0f));
            float f10 = this.mZoomRatioMax;
            if (f10 > 1.0f) {
                this.mIndexs.add(Float.valueOf(f10));
            }
        } else if (F3.f.c0(i10)) {
            this.mIndexs.add(Float.valueOf(this.mZoomRatioMin));
            this.mIndexs.add(Float.valueOf(2.0f));
            this.mIndexs.add(Float.valueOf(3.0f));
            this.mIndexs.add(Float.valueOf(this.mZoomRatioMax));
        } else if (F3.f.Z(i10)) {
            this.mIndexs.add(Float.valueOf(this.mZoomRatioMin));
            this.mIndexs.add(Float.valueOf(6.0f));
            float f11 = this.mZoomRatioMax;
            if (f11 > 6.0f) {
                this.mIndexs.add(Float.valueOf(f11));
            }
        } else if (F3.f.e0(i10)) {
            this.mIndexs.add(Float.valueOf(this.mZoomRatioMin));
            this.mIndexs.add(Float.valueOf(10.0f));
            float f12 = this.mZoomRatioMax;
            if (f12 > 10.0f) {
                this.mIndexs.add(Float.valueOf(f12));
            }
        } else {
            if (!F3.f.d0(i10)) {
                throw new IllegalStateException(C0644w3.i("initZoomIndex(): Unknown camera id: ", i10));
            }
            this.mIndexs.add(Float.valueOf(this.mZoomRatioMin));
            this.mIndexs.add(Float.valueOf(this.mZoomRatioMax));
        }
        for (Float f13 : this.mStopPointEquivalentFocalLengthZooms) {
            int i11 = 0;
            while (true) {
                if (i11 >= this.mIndexs.size()) {
                    break;
                }
                if (f13.floatValue() < this.mIndexs.get(i11).floatValue()) {
                    this.mIndexs.add(i11, f13);
                    break;
                }
                i11++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$initValue$0(Float f10) {
        return f10.floatValue() > this.mZoomRatioMin && f10.floatValue() < this.mZoomRatioMax;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.HorizontalManuallyDualLensSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter
    public void initValue(boolean z4) {
        int i10 = 2;
        boolean z7 = C3593b.f29847h;
        this.mStopPointEquivalentFocalLengthZooms = C3593b.C0436b.f29857a.c();
        Range range = (Range) a4.c.impl().map(new U(8)).orElse(L5.b.f4757a);
        this.mZoomRatioMax = ((Float) range.getUpper()).floatValue();
        this.mZoomRatioMin = ((Float) range.getLower()).floatValue();
        StringBuilder sb2 = new StringBuilder("ZOOM RATIO RANGE [");
        sb2.append(this.mZoomRatioMin);
        sb2.append(", ");
        Log.d(TAG, C0594m2.g(sb2, "]", this.mZoomRatioMax), new Object[0]);
        ArrayList arrayList = new ArrayList(h.R(false, h.y0(this.mCurrentMode), Wb.g.b).stream().filter(new i(this, i10)).toList());
        arrayList.add(0, Float.valueOf(this.mZoomRatioMin));
        arrayList.add(Float.valueOf(this.mZoomRatioMax));
        this.mIndexs = arrayList;
        Log.d(TAG, "mIndexs = " + this.mIndexs, new Object[0]);
        float f10 = this.mZoomRatioMin;
        if (f10 < 1.0f) {
            this.mUnitRatios.add(Float.valueOf(1.0f));
            int iRound = Math.round((1.0f - this.mZoomRatioMin) / 0.1f);
            this.mRulerLines.add(Integer.valueOf(iRound));
            for (int i11 = 0; i11 < iRound; i11++) {
                float f11 = (i11 * 0.1f) + this.mZoomRatioMin;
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
                for (int i12 = 0; i12 < 10; i12++) {
                    float f13 = (i12 * 0.1f) + f10;
                    if (!this.mRulerLineZoom.contains(Float.valueOf(f13))) {
                        this.mRulerLineZoom.add(Float.valueOf(f13));
                    }
                }
            }
            this.mUnitRatios.add(Float.valueOf(1.0f));
            this.mZoomIndexs.add(Float.valueOf(f12));
            f10 = f12;
        }
        for (int i13 = 0; i13 < this.mRulerLines.size(); i13++) {
            this.mScaleRingStartPisition = this.mRulerLines.get(i13).intValue() + this.mScaleRingStartPisition;
        }
        for (int i14 = 0; i14 < this.mIndexs.size(); i14++) {
            if (this.mIndexs.get(i14).floatValue() >= 2.0f) {
                this.mRulerLines.add(1);
                if (!this.mRulerLineZoom.contains(this.mIndexs.get(i14))) {
                    this.mRulerLineZoom.add(this.mIndexs.get(i14));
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
        int i15 = 0;
        for (int i16 = 0; i16 < this.mZoomIndexs.size() - 1; i16++) {
            if (this.mZoomIndexs.get(i16).floatValue() < 2.0f) {
                int i17 = i16 + 1;
                float fFloatValue = (this.mZoomIndexs.get(i17).floatValue() - this.mZoomIndexs.get(i16).floatValue()) / this.mRulerLines.get(i16).intValue();
                while (i15 < this.mIndexs.size() && this.mIndexs.get(i15).floatValue() >= this.mZoomIndexs.get(i16).floatValue() && this.mIndexs.get(i15).floatValue() <= this.mZoomIndexs.get(i17).floatValue()) {
                    StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint zoomStopPoint = new StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint();
                    zoomStopPoint.setZoomIndex(Math.round((this.mIndexs.get(i15).floatValue() - this.mZoomIndexs.get(i16).floatValue()) / fFloatValue) + iIntValue);
                    zoomStopPoint.setZoomRatio(this.mIndexs.get(i15).floatValue());
                    this.mZoomStopPoints.put(Math.round((this.mIndexs.get(i15).floatValue() - this.mZoomIndexs.get(i16).floatValue()) / fFloatValue) + iIntValue, zoomStopPoint);
                    i15++;
                }
                iIntValue += this.mRulerLines.get(i16).intValue();
            }
        }
        if (this.mScaleRingStartPisition == 0) {
            for (int i18 = 0; i18 < this.mRulerLines.size(); i18++) {
                StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint zoomStopPoint2 = new StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint();
                zoomStopPoint2.setZoomIndex((this.mRulerLines.get(i18).intValue() + iIntValue) - 1);
                if (i18 < this.mIndexs.size()) {
                    zoomStopPoint2.setZoomRatio(this.mIndexs.get(i18).floatValue());
                    Iterator<Float> it = this.mStopPointEquivalentFocalLengthZooms.iterator();
                    while (it.hasNext()) {
                        if (this.mIndexs.get(i18).floatValue() == it.next().floatValue()) {
                            zoomStopPoint2.setShowFocalLens(true);
                        }
                    }
                }
                this.mZoomStopPoints.put((this.mRulerLines.get(i18).intValue() + iIntValue) - 1, zoomStopPoint2);
                iIntValue += this.mRulerLines.get(i18).intValue();
            }
        } else if (this.mCurrentMode != 225 || this.mIsVerType) {
            while (i10 < this.mRulerLines.size() && i10 < this.mIndexs.size() && this.mIndexs.get(i10).floatValue() > 2.0f) {
                StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint zoomStopPoint3 = new StopPointScaleZoomSliderDrawAdapter.ZoomStopPoint();
                zoomStopPoint3.setZoomIndex(this.mRulerLines.get(i10).intValue() + iIntValue);
                if (i10 < this.mIndexs.size()) {
                    zoomStopPoint3.setZoomRatio(this.mIndexs.get(i10).floatValue());
                    Iterator<Float> it2 = this.mStopPointEquivalentFocalLengthZooms.iterator();
                    while (it2.hasNext()) {
                        if (this.mIndexs.get(i10).floatValue() == it2.next().floatValue()) {
                            zoomStopPoint3.setShowFocalLens(true);
                        }
                    }
                }
                this.mZoomStopPoints.put(this.mRulerLines.get(i10).intValue() + iIntValue, zoomStopPoint3);
                iIntValue += this.mRulerLines.get(i10).intValue();
                i10++;
            }
        }
        Log.d(TAG, "initValue mRulerLines = " + this.mRulerLines + ", mUnitCount = " + this.mUnitCount, new Object[0]);
        this.mTotalAngle = this.mUnitCount * 36.0f;
        stopPointUnitRatios();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.HorizontalManuallyDualLensSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.adapter.HorizontalStopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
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
        boolean zIsNonSAT = isNonSAT();
        float fZ = Float.parseFloat(str);
        if (zIsNonSAT) {
            fZ = Ag.a.z(fZ);
        }
        if (h.S0(this.mCurrentMode)) {
            f10 = -mapValueToAngleFunction(fZ);
        } else {
            float fFloatValue2 = this.mZoomRatioMin;
            int size = this.mZoomIndexs.size() - 2;
            int i10 = this.mCurrentCameraId;
            if (F3.f.f0(i10) || (j.X() && F3.f.c0(i10))) {
                size = this.mZoomIndexs.size() - 1;
            }
            float fFloatValue3 = 0.0f;
            int i11 = 0;
            while (i11 < size) {
                int i12 = i11 + 1;
                fFloatValue2 = this.mZoomIndexs.get(i12).floatValue();
                if (fZ > 2.0f) {
                    if (fZ >= this.mZoomIndexs.get(i11).floatValue() && fZ <= this.mZoomIndexs.get(i12).floatValue()) {
                        fFloatValue = ((((fZ - this.mZoomIndexs.get(i11).floatValue()) * 10.0f) / (this.mZoomIndexs.get(i12).floatValue() - this.mZoomIndexs.get(i11).floatValue())) / 10.0f) + fFloatValue3;
                        f11 = this.mUnitCount;
                        f12 = -((fFloatValue / f11) * f11 * 36.0f);
                        break;
                    }
                    fFloatValue3 += this.mUnitRatios.get(i11).floatValue();
                    i11 = i12;
                } else {
                    if (fZ >= this.mZoomIndexs.get(i11).floatValue() && fZ <= this.mZoomIndexs.get(i12).floatValue()) {
                        fFloatValue = ((((fZ - this.mZoomIndexs.get(i11).floatValue()) * this.mRulerLines.get(i11).intValue()) / (this.mZoomIndexs.get(i12).floatValue() - this.mZoomIndexs.get(i11).floatValue())) / this.mRulerLines.get(i11).intValue()) + fFloatValue3;
                        f11 = this.mUnitCount;
                        f12 = -((fFloatValue / f11) * f11 * 36.0f);
                        break;
                    }
                    fFloatValue3 += this.mUnitRatios.get(i11).floatValue();
                    i11 = i12;
                }
            }
            if (fZ <= fFloatValue2 || fZ > this.mZoomRatioMax) {
                f10 = f12;
            } else {
                float fE = X.e(fZ, fFloatValue2, fFloatValue2, fFloatValue3);
                float f13 = this.mUnitCount;
                f10 = -((fE / f13) * f13 * 36.0f);
            }
        }
        Log.d(TAG, S.e(f10, "mapValueToAngle angle = "), new Object[0]);
        return f10;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.adapter.HorizontalManuallyDualLensSliderDrawAdapter, com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter
    public void stopPointUnitRatios() {
        int i10 = this.mCurrentCameraId;
        boolean zF0 = F3.f.f0(i10);
        Float fValueOf = Float.valueOf(0.0f);
        int i11 = 0;
        float f10 = 1.0f;
        if (zF0 || F3.f.c0(i10) || F3.f.d0(i10)) {
            float f11 = 0.0f;
            float f12 = 0.0f;
            boolean z4 = false;
            while (i11 < this.mIndexs.size()) {
                if (this.mIndexs.get(i11).floatValue() < 1.0f) {
                    z4 = true;
                    f12 = 1.0f;
                } else if (this.mIndexs.get(i11).floatValue() == 1.0f) {
                    if (z4) {
                        this.mStopPointUnitRatios.add(Float.valueOf(f12));
                    }
                    f11 = f12;
                } else {
                    initStopPointUnitRatios(1.0f, i11, 0.0f, f11);
                }
                i11++;
            }
            return;
        }
        if (F3.f.Z(i10)) {
            while (i11 < this.mIndexs.size()) {
                float fFloatValue = this.mIndexs.get(i11).floatValue();
                float f13 = this.mZoomRatioMin;
                if (fFloatValue == f13) {
                    this.mStopPointUnitRatios.add(fValueOf);
                    f10 = f13;
                } else {
                    initStopPointUnitRatios(f10, i11, 0.0f, 0.0f);
                }
                i11++;
            }
            return;
        }
        if (F3.f.e0(i10)) {
            float f14 = this.mZoomRatioMin;
            while (i11 < this.mIndexs.size()) {
                if (this.mIndexs.get(i11).floatValue() == this.mZoomRatioMin) {
                    this.mStopPointUnitRatios.add(fValueOf);
                } else {
                    initStopPointUnitRatios(f14, i11, 0.0f, 0.0f);
                }
                i11++;
            }
        }
    }
}
