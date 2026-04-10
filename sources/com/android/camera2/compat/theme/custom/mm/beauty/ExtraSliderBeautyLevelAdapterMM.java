package com.android.camera2.compat.theme.custom.mm.beauty;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.Range;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.math.MathUtils;
import com.android.camera.R;
import com.android.camera.fragment.manually.adapter.b;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.ui.AbstractC1571c;
import i2.InterfaceC2753i;
import java.util.ArrayList;
import java.util.List;
import s5.d;

/* JADX INFO: loaded from: classes2.dex */
public class ExtraSliderBeautyLevelAdapterMM extends b<String> {
    public static final String NOT_INITIAL = "None";
    private boolean mEnable;
    private int mEntryCountTotal;
    private InterfaceC2753i mManuallyListener;
    private int mRealCountTotal;
    protected List<String> mValidBeautyLevel;

    public ExtraSliderBeautyLevelAdapterMM(Context context, String str, InterfaceC2753i interfaceC2753i) {
        this.mManuallyListener = interfaceC2753i;
        this.mCurrentValue = str;
        initStyle(context);
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public void draw(@Nullable AbstractC1571c.a.C0217a c0217a, int i10, Canvas canvas, boolean z4, int i11, float f10, int i12) {
        float f11;
        super.draw(i10, canvas, z4, i11, f10, i12);
        if (i12 != -1) {
            this.mNormalPaint.setColor(i12);
            this.mStopPointPaint.setColor(i12);
        } else {
            this.mNormalPaint.setColor(this.mLineColorNormal);
            this.mStopPointPaint.setColor(this.mLineColorStop);
            this.mSelectTextPaint.setColor(this.mSelectTextColor);
            this.mPointPaint.setColor(isStopPoint(i10) ? this.mLineColorStop : this.mLineColorNormal);
        }
        if (z4) {
            drawText(canvas, true, this.mCurrentValue);
            f11 = this.mLineSelectWidth;
        } else {
            f11 = isStopPoint(i10) ? this.mLineStopPointWidth : this.mLineWidth;
        }
        if (!z4 && isFlagPosition(i10) && c0217a != null) {
            float f12 = c0217a.f16840i;
            if (f12 < 0.0f || (f12 > 0.0f && Math.abs(f12 - c0217a.f16839h) > f11 / 2.0f)) {
                drawPoint(canvas);
            }
        }
        drawLine(i10, canvas, z4, f11);
    }

    public void drawPoint(Canvas canvas) {
        AbstractC1571c.b bVar = this.mLayoutType;
        if (bVar == AbstractC1571c.b.b) {
            float f10 = this.mCurrentLineHalfHeight + this.mPointLineGap;
            float f11 = this.mPointRadius;
            canvas.drawCircle(f10 + f11, 0.0f, (this.mStrokeWidth / 2.0f) + f11, this.mStrokePaint);
            float f12 = this.mCurrentLineHalfHeight + this.mPointLineGap;
            float f13 = this.mPointRadius;
            canvas.drawCircle(f12 + f13, 0.0f, f13, this.mPointPaint);
            return;
        }
        if (bVar == AbstractC1571c.b.f16844c) {
            float f14 = (-this.mCurrentLineHalfHeight) - this.mPointLineGap;
            float f15 = this.mPointRadius;
            canvas.drawCircle(f14 - f15, 0.0f, (this.mStrokeWidth / 2.0f) + f15, this.mStrokePaint);
            float f16 = (-this.mCurrentLineHalfHeight) - this.mPointLineGap;
            float f17 = this.mPointRadius;
            canvas.drawCircle(f16 - f17, 0.0f, f17, this.mPointPaint);
            return;
        }
        float f18 = (-this.mCurrentLineHalfHeight) - this.mPointLineGap;
        float f19 = this.mPointRadius;
        canvas.drawCircle(0.0f, f18 - f19, (this.mStrokeWidth / 2.0f) + f19, this.mStrokePaint);
        float f20 = (-this.mCurrentLineHalfHeight) - this.mPointLineGap;
        float f21 = this.mPointRadius;
        canvas.drawCircle(0.0f, f20 - f21, f21, this.mPointPaint);
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public int getCount() {
        return this.mEntryCountTotal;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a, com.android.camera.ui.J
    public String getCurrentValue() {
        return this.mCurrentValue;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public Range<Integer> getDefaultPositionRange() {
        int iIndexOf;
        if (TextUtils.isEmpty(this.mDefaultValue) || (iIndexOf = this.mValidBeautyLevel.indexOf(this.mDefaultValue)) < 0 || !needSample()) {
            return null;
        }
        int i10 = this.mSampleInterval / 2;
        return i10 == 0 ? new Range<>(Integer.valueOf(iIndexOf - this.mSampleInterval), Integer.valueOf(iIndexOf + this.mSampleInterval)) : new Range<>(Integer.valueOf(iIndexOf - i10), Integer.valueOf(iIndexOf + i10));
    }

    @Override // com.android.camera.ui.AbstractC1571c.a, com.android.camera.ui.J
    public int getRealCount() {
        return this.mRealCountTotal;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a, com.android.camera.ui.J
    public void initDataList(d dVar, List<String> list, String str) {
        super.initDataList(dVar, list, str);
        ArrayList arrayList = new ArrayList();
        this.mValidBeautyLevel = arrayList;
        arrayList.addAll(list);
        this.mRealCountTotal = list.size();
        if (needVirtual()) {
            this.mEntryCountTotal = ((this.mRealCountTotal - 1) * this.mRealInterval) + 1;
        } else if (needSample()) {
            int i10 = this.mRealCountTotal;
            int i11 = this.mSampleInterval;
            this.mEntryCountTotal = (i10 % i11) + (i10 / i11);
        } else {
            this.mEntryCountTotal = this.mRealCountTotal;
        }
        updateDefaultValue(str);
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public void initStyle(Context context) {
        super.initStyle(context);
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public boolean isFlagPosition(int i10) {
        String str;
        if (this.mValidBeautyLevel == null || (str = this.mDefaultValue) == null || str.isEmpty() || this.mDefaultValue.equals("None") || i10 < 0) {
            return false;
        }
        if (needVirtual()) {
            if (isIndexVirtual(i10)) {
                return false;
            }
            i10 /= this.mRealInterval;
        } else if (needSample()) {
            i10 *= this.mSampleInterval;
        } else if (i10 > this.mValidBeautyLevel.size() - 1) {
            return false;
        }
        return this.mDefaultValue.equals(this.mValidBeautyLevel.get(MathUtils.clamp(i10, 0, this.mValidBeautyLevel.size() - 1)));
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public boolean isIndexSample(float f10) {
        return !needSample() || MathUtils.clamp((float) ((int) f10), 0.0f, (float) (getRealCount() - 1)) % ((float) this.mSampleInterval) == 0.0f;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public boolean isIndexVirtual(int i10) {
        return needVirtual() && MathUtils.clamp(i10, 0, getCount() - 1) % this.mRealInterval != 0;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public boolean isStopPoint(int i10) {
        return needVirtual() && !isIndexVirtual(i10);
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    @JacocoForceIgnore
    public void onChangeValue(String str, int i10) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public void onCustomWheelScroll(boolean z4) {
        onCustomWheelScroll(null, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public void onPositionSelect(View view, float f10, int i10, int i11, int i12) {
        onPositionSelect(view, f10, i10, i11);
    }

    @Override // com.android.camera.ui.AbstractC1571c.a, com.android.camera.ui.J
    public void updateColor(boolean z4) {
        this.mLineColorStop = Y.d.f10231c.a(R.color.zoom_slider_stop_color, z4);
        this.mLineColorNormal = Y.d.f10231c.a(R.color.zoom_slider_normal_color, z4);
        this.mSelectTextColor = Y.d.f10231c.a(R.color.zoom_slide_tip_text_color, z4);
        int color = z4 ? 0 : this.mContext.getColor(R.color.alpha24_black);
        this.mStrokeTextPaint.setColor(color);
        this.mSelectStrokeTextPaint.setColor(color);
        this.mStrokePaint.setColor(color);
    }

    public void updateDefaultValue(String str) {
        this.mDefaultValue = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapPositionToValue(F)Ljava/lang/Object; */
    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    public String mapPositionToValue(float f10) {
        String str;
        int iClamp = MathUtils.clamp(Math.round(f10), 0, getRealCount() - 1);
        List<String> list = this.mValidBeautyLevel;
        return (list == null || (str = list.get(iClamp)) == null) ? "" : str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapValueToPosition(Ljava/lang/Object;)F */
    @Override // com.android.camera.fragment.manually.adapter.b
    public float mapValueToPosition(String str) {
        List<String> list = this.mValidBeautyLevel;
        if (list == null) {
            return -1.0f;
        }
        return list.contains(str) ? this.mValidBeautyLevel.indexOf(str) : this.mValidBeautyLevel.indexOf(this.mDefaultValue);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void onCustomWheelScroll(String str, boolean z4) {
        int i10;
        if (this.mValidBeautyLevel != null) {
            i10 = 0;
            while (i10 < this.mValidBeautyLevel.size()) {
                if (this.mValidBeautyLevel.get(i10).equals(this.mCurrentValue)) {
                    break;
                } else {
                    i10++;
                }
            }
            i10 = 0;
        } else {
            i10 = 0;
        }
        int iClamp = MathUtils.clamp(z4 ? i10 + 1 : i10 - 1, 0, getRealCount() - 1);
        String strMapPositionToValue = mapPositionToValue(iClamp);
        if (strMapPositionToValue.isEmpty() || strMapPositionToValue.equals(this.mCurrentValue)) {
            return;
        }
        InterfaceC2753i interfaceC2753i = this.mManuallyListener;
        if (interfaceC2753i != null) {
            interfaceC2753i.onZoomItemSlideOn(iClamp, false, 2);
            this.mManuallyListener.onManuallyDataChanged(strMapPositionToValue, 3);
        }
        this.mCurrentValue = strMapPositionToValue;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public void onPositionSelect(View view, float f10, int i10, int i11) {
        int iClamp = MathUtils.clamp(Math.round(f10), 0, getRealCount() - 1);
        String strMapPositionToValue = mapPositionToValue(iClamp);
        if (strMapPositionToValue.isEmpty() || strMapPositionToValue.equals(this.mCurrentValue)) {
            return;
        }
        InterfaceC2753i interfaceC2753i = this.mManuallyListener;
        if (interfaceC2753i != null) {
            interfaceC2753i.onZoomItemSlideOn(iClamp, false, i11);
            this.mManuallyListener.onManuallyDataChanged(strMapPositionToValue, 3);
        }
        this.mCurrentValue = strMapPositionToValue;
    }
}
