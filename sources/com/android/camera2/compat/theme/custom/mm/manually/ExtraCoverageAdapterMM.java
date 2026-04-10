package com.android.camera2.compat.theme.custom.mm.manually;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.core.math.MathUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import i2.InterfaceC2753i;
import java.util.ArrayList;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class ExtraCoverageAdapterMM extends com.android.camera.fragment.manually.adapter.b<String> {
    public static final String NOT_INITIAL = "None";
    protected float mDefaultLineRadis;
    private String mDefaultValue;
    private boolean mEnable;
    private int mEntryCountTotal;
    private InterfaceC2753i mManuallyListener;
    private List<String> mValidBeautyLevel;

    public ExtraCoverageAdapterMM(Context context, String str) {
        this.mCurrentValue = str;
        initStyle(context);
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public void draw(int i10, Canvas canvas, boolean z4, int i11, float f10, int i12) {
        super.draw(i10, canvas, z4, i11, f10, i12);
        List<String> list = this.mValidBeautyLevel;
        if (list == null || i10 > list.size() - 1 || i10 < 0) {
            return;
        }
        float f11 = this.mLineWidth;
        float f12 = this.mLineHalfHeight;
        Paint paint = this.mNormalPaint;
        int iIntValue = Integer.valueOf(this.mValidBeautyLevel.get(i10)).intValue();
        int iIntValue2 = Integer.valueOf(this.mCurrentValue).intValue();
        if (iIntValue2 <= 0 ? !(iIntValue2 >= 0 ? iIntValue != 0 : iIntValue > 0 || iIntValue < iIntValue2) : !(iIntValue < 0 || iIntValue > iIntValue2)) {
            paint = this.mSelectPaint;
        }
        Paint paint2 = paint;
        if (i10 == getCount() / 2) {
            drawText(canvas, true, this.mCurrentValue);
        }
        if (C3290b.U()) {
            canvas.drawRect(-f12, (-f11) / 2.0f, f12, f11 / 2.0f, paint2);
        } else {
            canvas.drawRect((-f11) / 2.0f, -f12, f11 / 2.0f, f12, paint2);
        }
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public int getCount() {
        return this.mEntryCountTotal;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a, com.android.camera.ui.J
    public String getCurrentValue() {
        return this.mCurrentValue;
    }

    public void initDataList(List<String> list, String str) {
        ArrayList arrayList = new ArrayList();
        this.mValidBeautyLevel = arrayList;
        arrayList.addAll(list);
        this.mEntryCountTotal = list.size();
        updateDefaultValue(str);
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public boolean isFlagPosition(int i10) {
        if (this.mValidBeautyLevel == null || i10 > r0.size() - 1 || i10 < 0) {
            return false;
        }
        String str = this.mValidBeautyLevel.get(i10);
        String str2 = this.mDefaultValue;
        if (str2 == null || str2.isEmpty() || this.mDefaultValue.equals("None")) {
            return false;
        }
        return this.mDefaultValue.equals(str);
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    @JacocoForceIgnore
    public void onChangeValue(String str, int i10) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public void onPositionSelect(View view, float f10, int i10, int i11) {
        if (this.mEnable) {
            int iClamp = MathUtils.clamp(Math.round(f10), 0, getCount() - 1);
            String strMapPositionToValue = mapPositionToValue(iClamp);
            if (strMapPositionToValue.equals(this.mCurrentValue)) {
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

    public void setColor(int i10, int i11) {
        this.mLineColorStop = i10;
        this.mLineColorNormal = i11;
    }

    public void updateDefaultValue(String str) {
        this.mDefaultValue = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapPositionToValue(F)Ljava/lang/Object; */
    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    public String mapPositionToValue(float f10) {
        int iClamp = MathUtils.clamp(Math.round(f10), 0, getCount() - 1);
        List<String> list = this.mValidBeautyLevel;
        return list == null ? "" : list.get(iClamp);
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

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public void onPositionSelect(View view, float f10, int i10, int i11, int i12) {
        onPositionSelect(view, f10, i10, i11);
    }
}
