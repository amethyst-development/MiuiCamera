package com.android.camera.fragment.manually.adapter;

import A.C0542c0;
import A3.U;
import Xb.I;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Range;
import android.view.View;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.features.mode.cinematic.FragmentCinematicDollyPanel;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.AbstractC1571c;
import i2.InterfaceC2753i;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14371a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f14372c;
    public final float d;
    public final float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14373f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f14374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f14375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f14376i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f14377j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f14378k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f14379l;

    public n(Context context, int i10, FragmentCinematicDollyPanel fragmentCinematicDollyPanel) {
        ArrayList arrayList = new ArrayList();
        this.f14374g = arrayList;
        this.f14375h = new ArrayList();
        this.f14376i = new ArrayList();
        this.f14377j = new ArrayList();
        this.b = i10;
        this.mZoomValueListener = fragmentCinematicDollyPanel;
        this.mCurrentValue = String.valueOf(com.android.camera.data.data.h.J(i10));
        initStyle(context);
        ArrayList arrayList2 = new ArrayList();
        Range range = (Range) a4.c.impl().map(new U(8)).orElse(L5.b.d);
        float fFloatValue = ((Float) range.getUpper()).floatValue();
        this.d = fFloatValue;
        float fFloatValue2 = ((Float) range.getLower()).floatValue() < 1.0f ? 1.0f : ((Float) range.getLower()).floatValue();
        this.f14372c = fFloatValue2;
        int i11 = 0;
        Log.d("StopsZoomSliderAdapter", "ZOOM RATIO RANGE [" + fFloatValue2 + ", " + fFloatValue + "]", new Object[0]);
        arrayList.add(Float.valueOf(fFloatValue2));
        arrayList2.add(Float.valueOf(fFloatValue2));
        while (true) {
            fFloatValue2 += 1.0f;
            if (fFloatValue2 > this.d) {
                break;
            }
            this.f14377j.add(Float.valueOf(1.0f));
            this.f14376i.add(10);
            this.f14374g.add(Float.valueOf(fFloatValue2));
            arrayList2.add(Float.valueOf(fFloatValue2));
        }
        this.e = this.f14376i.size();
        int i12 = 0;
        int iIntValue = 0;
        while (i11 < this.f14374g.size() - 1) {
            int i13 = i11 + 1;
            float fFloatValue3 = (((Float) this.f14374g.get(i13)).floatValue() - ((Float) this.f14374g.get(i11)).floatValue()) / ((Integer) this.f14376i.get(i11)).intValue();
            while (i12 < arrayList2.size() && ((Float) arrayList2.get(i12)).floatValue() >= ((Float) this.f14374g.get(i11)).floatValue() && ((Float) arrayList2.get(i12)).floatValue() <= ((Float) this.f14374g.get(i13)).floatValue()) {
                this.f14375h.add(Integer.valueOf(Math.round((((Float) arrayList2.get(i12)).floatValue() - ((Float) this.f14374g.get(i11)).floatValue()) / fFloatValue3) + iIntValue));
                i12++;
            }
            iIntValue += ((Integer) this.f14376i.get(i11)).intValue();
            i11 = i13;
        }
    }

    public final void d(int i10, Canvas canvas, boolean z4, int i11, float f10, boolean z7, boolean z10) {
        this.mViewCurrentState = i11;
        float f11 = z4 ? this.mLineSelectWidth : isStopPoint(i10) ? this.mLineStopPointWidth : this.mLineWidth;
        if (z4) {
            int i12 = this.mViewCurrentState;
            if ((i12 == 1 || i12 == 2) && z7) {
                float f12 = this.mLineSelectHalfHeight;
                this.mCurrentLineSelectHalfHeight = C0542c0.d(this.mLineSelectMovingHalfHeight, f12, f10, f12);
            } else {
                this.mCurrentLineSelectHalfHeight = this.mLineSelectHalfHeight;
            }
            if (z10) {
                float f13 = this.mCurrentLineSelectHalfHeight;
                float f14 = this.f14379l / 2.0f;
                float f15 = (-f11) / 2.0f;
                float f16 = f11 / 2.0f;
                canvas.drawRect(((((-f13) * 2.0f) * 5.0f) / 12.0f) - f14, f15 - f14, (((f13 * 2.0f) * 7.0f) / 12.0f) + f14, f14 + f16, this.mStrokePaint);
                float f17 = this.mCurrentLineSelectHalfHeight;
                canvas.drawRect((((-f17) * 2.0f) * 5.0f) / 12.0f, f15, ((f17 * 2.0f) * 7.0f) / 12.0f, f16, this.mSelectPaint);
                return;
            }
            float f18 = (-f11) / 2.0f;
            float f19 = this.f14379l / 2.0f;
            float f20 = this.mCurrentLineSelectHalfHeight;
            float f21 = f11 / 2.0f;
            canvas.drawRect(f18 - f19, ((((-f20) * 2.0f) * 7.0f) / 12.0f) - f19, f19 + f21, (((f20 * 2.0f) * 5.0f) / 12.0f) + f19, this.mStrokePaint);
            float f22 = this.mCurrentLineSelectHalfHeight;
            canvas.drawRect(f18, (((-f22) * 2.0f) * 7.0f) / 12.0f, f21, ((f22 * 2.0f) * 5.0f) / 12.0f, this.mSelectPaint);
            return;
        }
        if (isStopPoint(i10)) {
            if (z10) {
                float f23 = this.mCurrentLineHalfHeight;
                float f24 = this.f14379l / 2.0f;
                float f25 = (-f11) / 2.0f;
                float f26 = f11 / 2.0f;
                canvas.drawRect((-f23) - f24, f25 - f24, f24 + f23, f24 + f26, this.mStrokePaint);
                float f27 = this.mCurrentLineHalfHeight;
                canvas.drawRect(-f27, f25, f27, f26, this.mStopPointPaint);
                return;
            }
            float f28 = (-f11) / 2.0f;
            float f29 = this.f14379l / 2.0f;
            float f30 = this.mCurrentLineHalfHeight;
            float f31 = f11 / 2.0f;
            canvas.drawRect(f28 - f29, (-f30) - f29, f29 + f31, f29 + f30, this.mStrokePaint);
            float f32 = this.mCurrentLineHalfHeight;
            canvas.drawRect(f28, -f32, f31, f32, this.mStopPointPaint);
            return;
        }
        if (z10) {
            float f33 = this.mCurrentLineHalfHeight;
            float f34 = this.f14379l / 2.0f;
            float f35 = (-f11) / 2.0f;
            float f36 = f11 / 2.0f;
            canvas.drawRect((-f33) - f34, f35 - f34, f34 + f33, f34 + f36, this.mStrokePaint);
            float f37 = this.mCurrentLineHalfHeight;
            canvas.drawRect(-f37, f35, f37, f36, this.mNormalPaint);
            return;
        }
        float f38 = (-f11) / 2.0f;
        float f39 = this.f14379l / 2.0f;
        float f40 = this.mCurrentLineHalfHeight;
        float f41 = f11 / 2.0f;
        canvas.drawRect(f38 - f39, (-f40) - f39, f39 + f41, f39 + f40, this.mStrokePaint);
        float f42 = this.mCurrentLineHalfHeight;
        canvas.drawRect(f38, -f42, f41, f42, this.mNormalPaint);
    }

    public final void e(float f10, float f11, float f12, Canvas canvas, int i10, Paint paint, boolean z4) {
        if (i10 == 0) {
            this.mCurrentLineHalfHeight = this.mLineHalfHeight;
        }
        if (z4) {
            float f13 = this.mCurrentLineHalfHeight;
            float f14 = this.f14379l;
            canvas.drawRect(((-f13) + f12) - f14, f10 - f14, f13 + f12 + f14, f11 + f14, paint);
        } else {
            float f15 = this.f14379l;
            float f16 = this.mCurrentLineHalfHeight;
            canvas.drawRect(f10 - f15, ((-f16) + f12) - f15, f11 + f15, f16 + f12 + f15, paint);
        }
    }

    public final void f(int i10, boolean z4, boolean z7) {
        this.f14378k = z7;
        if (z7) {
            if (z4) {
                this.mSelectPaint.setColor(this.mLineColorSelect);
                return;
            } else if (isStopPoint(i10)) {
                this.mStopPointPaint.setColor(this.mLineColorSelect);
                return;
            } else {
                this.mNormalPaint.setColor(this.mLineColorSelect);
                return;
            }
        }
        if (z4) {
            this.mSelectPaint.setColor(this.mLineColorSelect);
        } else if (isStopPoint(i10)) {
            this.mStopPointPaint.setColor(this.mLineColorStop);
        } else {
            this.mNormalPaint.setColor(this.mLineColorNormal);
        }
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public final int getCount() {
        Iterator it = this.f14376i.iterator();
        int iIntValue = 1;
        while (it.hasNext()) {
            iIntValue += ((Integer) it.next()).intValue();
        }
        return iIntValue;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public final void initStyle(Context context) {
        this.mIsRSL = I.b(context) && this.mLayoutType == AbstractC1571c.b.f16843a;
        Resources resources = context.getResources();
        this.mLineSelectMovingHalfHeight = resources.getDimension(R.dimen.e1y) / 2.0f;
        this.mLineSelectHalfHeight = resources.getDimension(R.dimen.e1x) / 2.0f;
        this.mLineMovingHalfHeight = resources.getDimension(R.dimen.e1v) / 2.0f;
        this.mLineHalfHeight = resources.getDimension(R.dimen.e1v) / 2.0f;
        this.mLineWidth = resources.getDimension(R.dimen.e1z);
        this.mLineStopPointWidth = resources.getDimension(R.dimen.e1u);
        this.mLineSelectWidth = resources.getDimension(R.dimen.e1w);
        this.mLineColorSelect = o.x();
        this.mLineColorNormal = Y.d.f10231c.a(R.color.zoom_slider_normal_color, true);
        this.mLineColorStop = Y.d.f10231c.a(R.color.zoom_slider_stop_color, true);
        Paint paint = new Paint(1);
        this.mNormalPaint = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.mStopPointPaint = paint2;
        paint2.setStyle(style);
        this.mNormalPaint.setColor(this.mLineColorNormal);
        this.mStopPointPaint.setColor(this.mLineColorStop);
        Paint paint3 = new Paint(1);
        this.mSelectPaint = paint3;
        paint3.setStyle(style);
        this.mSelectPaint.setColor(this.mLineColorSelect);
        this.f14379l = resources.getDimension(R.dimen.dif);
        Paint paint4 = new Paint(1);
        this.mStrokePaint = paint4;
        paint4.setStyle(Paint.Style.STROKE);
        this.mStrokePaint.setColor(resources.getColor(R.color.alpha24_black));
        this.mStrokePaint.setStrokeWidth(this.f14379l);
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    @JacocoForceIgnore
    public final boolean isSingleValueLine(int i10) {
        int i11 = 0;
        int iIntValue = 0;
        while (true) {
            ArrayList arrayList = this.f14374g;
            if (i11 >= arrayList.size() - 1) {
                return false;
            }
            iIntValue += ((Integer) this.f14376i.get(i11)).intValue();
            if (i10 <= iIntValue) {
                float fFloatValue = (int) (((((Float) arrayList.get(i11 + 1)).floatValue() * 10.0f) - (((Float) arrayList.get(i11)).floatValue() * 10.0f)) / ((Integer) r4.get(i11)).intValue());
                if (fFloatValue == 1.0f || fFloatValue == -1.0f) {
                    break;
                }
            }
            i11++;
        }
        return true;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public final boolean isStopPoint(int i10) {
        if (i10 == 0 || i10 == getCount() - 1) {
            return true;
        }
        return this.f14375h.contains(Integer.valueOf(i10));
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public final float measureGap(int i10) {
        boolean z4 = this.mIsRSL;
        if ((!z4 && i10 == 0) || (z4 && i10 == getCount() - 1)) {
            return 0.0f;
        }
        if (this.mIsRSL) {
            i10++;
        }
        ArrayList arrayList = this.f14377j;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f14376i;
        if (size != arrayList2.size()) {
            return 0.0f;
        }
        float fMeasureWidth = ((this.mTotalWidth - (measureWidth(0) / 2.0f)) - (measureWidth(getCount() - 1) / 2.0f)) / this.e;
        int iIntValue = 0;
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            iIntValue += ((Integer) arrayList2.get(i11)).intValue();
            if (i10 <= iIntValue) {
                return (((Float) arrayList.get(i11)).floatValue() * fMeasureWidth) / ((Integer) arrayList2.get(i11)).intValue();
            }
        }
        return 0.0f;
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    @JacocoForceIgnore
    public final void onChangeValue(String str, int i10) {
        InterfaceC2753i interfaceC2753i;
        if (str.equals(this.mCurrentValue) || (interfaceC2753i = this.mZoomValueListener) == null) {
            return;
        }
        interfaceC2753i.onManuallyDataChanged(str, 3);
        this.mCurrentValue = str;
        this.f14373f = Math.round(mapValueToPosition(str));
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public final void onPositionSelect(View view, float f10, int i10, int i11) {
        if (this.f14371a) {
            String strMapPositionToValue = mapPositionToValue(f10);
            if (strMapPositionToValue.equals(this.mCurrentValue)) {
                return;
            }
            boolean z4 = Math.abs(((float) this.f14373f) - f10) > 0.95f;
            if (this.mZoomValueListener != null && z4) {
                int iRound = Math.round(f10);
                this.f14373f = iRound;
                this.mZoomValueListener.onZoomItemSlideOn(iRound, this.f14378k, i11);
            }
            InterfaceC2753i interfaceC2753i = this.mZoomValueListener;
            if (interfaceC2753i != null) {
                interfaceC2753i.onManuallyDataChanged(strMapPositionToValue, i10);
            }
            this.mCurrentValue = strMapPositionToValue;
        }
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    @JacocoForceIgnore
    public final void setCurrentValue(String str) {
        String strValueOf = String.valueOf(com.android.camera.data.data.h.J(this.b));
        this.mCurrentValue = strValueOf;
        this.f14373f = Math.round(mapValueToPosition(strValueOf));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapPositionToValue(F)Ljava/lang/Object; */
    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    public final String mapPositionToValue(float f10) {
        float fFloatValue = this.f14372c;
        int i10 = 0;
        int iIntValue = 0;
        while (true) {
            ArrayList arrayList = this.f14374g;
            if (i10 >= arrayList.size() - 1) {
                break;
            }
            iIntValue += ((Integer) this.f14376i.get(i10)).intValue();
            float f11 = iIntValue;
            if (f10 <= f11) {
                fFloatValue += ((((Float) arrayList.get(i10 + 1)).floatValue() - ((Float) arrayList.get(i10)).floatValue()) / ((Integer) r4.get(i10)).intValue()) * ((f10 - f11) + ((Integer) r4.get(i10)).intValue());
                break;
            }
            i10++;
            fFloatValue = ((Float) arrayList.get(i10)).floatValue();
        }
        return String.valueOf(fFloatValue);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapValueToPosition(Ljava/lang/Object;)F */
    @Override // com.android.camera.fragment.manually.adapter.b
    @JacocoForceIgnore
    public final float mapValueToPosition(String str) {
        float fZ = Ag.a.z(Float.parseFloat(str));
        float fIntValue = 0.0f;
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f14374g;
            if (i10 >= arrayList.size() - 1) {
                return fIntValue;
            }
            float fFloatValue = ((Float) arrayList.get(i10)).floatValue();
            ArrayList arrayList2 = this.f14376i;
            if (fZ >= fFloatValue) {
                int i11 = i10 + 1;
                if (fZ < ((Float) arrayList.get(i11)).floatValue()) {
                    return ((float) ((int) (((((Float) arrayList.get(i11)).floatValue() * 10.0f) - (((Float) arrayList.get(i10)).floatValue() * 10.0f)) / ((float) ((Integer) arrayList2.get(i10)).intValue())))) == 1.0f ? fIntValue + Math.round(((fZ - ((Float) arrayList.get(i10)).floatValue()) * ((Integer) arrayList2.get(i10)).intValue()) / (((Float) arrayList.get(i11)).floatValue() - ((Float) arrayList.get(i10)).floatValue())) : fIntValue + (((fZ - ((Float) arrayList.get(i10)).floatValue()) * ((Integer) arrayList2.get(i10)).intValue()) / (((Float) arrayList.get(i11)).floatValue() - ((Float) arrayList.get(i10)).floatValue()));
                }
            }
            fIntValue += ((Integer) arrayList2.get(i10)).intValue();
            i10++;
        }
    }
}
