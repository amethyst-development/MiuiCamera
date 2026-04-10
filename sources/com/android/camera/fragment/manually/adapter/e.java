package com.android.camera.fragment.manually.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.util.Range;
import android.view.View;
import androidx.core.math.MathUtils;
import b0.C1311m0;
import com.android.camera.jacoco.JacocoIgnore;
import i2.InterfaceC2752h;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2752h f14348a;
    public final com.android.camera.data.data.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14349c;
    public final ArrayList d = new ArrayList();
    public final ArrayList e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f14350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f14351g;

    public e(Context context, com.android.camera.data.data.c cVar, int i10, InterfaceC2752h interfaceC2752h) {
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f14350f = arrayList2;
        this.b = cVar;
        this.f14349c = i10;
        this.f14348a = interfaceC2752h;
        this.mCurrentValue = cVar.getComponentValue(i10);
        initStyle(context);
        C1311m0 c1311m0 = (C1311m0) cVar;
        ArrayList arrayList3 = c1311m0.f21882q0;
        if (((Float) arrayList3.get(0)).floatValue() == -1.0f) {
            arrayList3.remove(0);
        }
        Range.create(Float.valueOf(c1311m0.f21855c[0]), Float.valueOf(c1311m0.f21855c[r5.length - 1]));
        this.f14351g = arrayList3;
        arrayList2.clear();
        arrayList.clear();
        for (int i11 = 0; i11 < arrayList3.size(); i11++) {
            arrayList2.add((Float) this.f14351g.get(i11));
            if (i11 == this.f14351g.size() - 2) {
                arrayList.add(6);
            } else if (i11 < this.f14351g.size() - 1) {
                arrayList.add(5);
            }
        }
        ArrayList arrayList4 = this.d;
        arrayList4.clear();
        int iIntValue = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            arrayList4.add(Integer.valueOf(iIntValue));
            iIntValue += ((Integer) arrayList.get(i12)).intValue();
            if (i12 == arrayList.size() - 1) {
                arrayList4.add(Integer.valueOf(iIntValue - 1));
            }
        }
    }

    public final void d(String str) {
        if (str.equals(this.mCurrentValue)) {
            return;
        }
        this.b.setComponentValue(this.f14349c, str);
        InterfaceC2752h interfaceC2752h = this.f14348a;
        if (interfaceC2752h != null) {
            interfaceC2752h.onManuallyDataChanged(this.b, this.mCurrentValue, str, false, this.f14349c, 1);
        }
        performValueChangedVibrator((int) mapValueToPosition(this.mCurrentValue), (int) mapValueToPosition(str));
        this.mCurrentValue = str;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public final void draw(int i10, Canvas canvas, boolean z4, int i11, float f10, int i12) {
        float f11;
        String strValueOf;
        super.draw(i10, canvas, z4, i11, f10, i12);
        if (z4) {
            drawText(canvas, true, this.mCurrentValue);
            f11 = this.mLineSelectWidth;
        } else if (isStopPoint(i10)) {
            int i13 = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i13 >= arrayList.size()) {
                    strValueOf = "";
                    break;
                } else {
                    if (i10 == ((Integer) arrayList.get(i13)).intValue()) {
                        strValueOf = String.valueOf(this.f14350f.get(i13));
                        break;
                    }
                    i13++;
                }
            }
            drawText(canvas, false, strValueOf);
            f11 = this.mLineStopPointWidth;
        } else {
            f11 = this.mLineWidth;
        }
        drawLine(i10, canvas, z4, f11);
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public final int getCount() {
        Iterator it = this.e.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Integer) it.next()).intValue();
        }
        return iIntValue;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public final boolean isStopPoint(int i10) {
        return this.d.contains(Integer.valueOf(i10));
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public final void onChangeValue(String str, int i10) {
    }

    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public final void onCustomWheelScroll(boolean z4) {
        d(this.b.getComponentNextValue(this.f14349c, z4));
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public final void onPositionSelect(View view, float f10, int i10, int i11) {
        String strMapPositionToValue = mapPositionToValue(f10);
        if (this.mCurrentValue == null) {
            this.mCurrentValue = X.a.b;
        }
        d(strMapPositionToValue);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapPositionToValue(F)Ljava/lang/Object; */
    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    public final String mapPositionToValue(float f10) {
        ArrayList arrayList = this.f14350f;
        int i10 = 0;
        float fFloatValue = ((Float) arrayList.get(0)).floatValue();
        int iIntValue = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i10 < arrayList2.size()) {
                int iIntValue2 = i10 == arrayList2.size() + (-1) ? ((Integer) arrayList2.get(i10)).intValue() - 1 : ((Integer) arrayList2.get(i10)).intValue();
                float f11 = iIntValue;
                if (f10 >= f11 && f10 < ((Integer) arrayList2.get(i10)).intValue() + iIntValue) {
                    fFloatValue = (((((Float) arrayList.get(i10 + 1)).floatValue() - ((Float) arrayList.get(i10)).floatValue()) * (f10 - f11)) / iIntValue2) + ((Float) arrayList.get(i10)).floatValue();
                    break;
                }
                iIntValue += ((Integer) arrayList2.get(i10)).intValue();
                i10++;
            } else {
                break;
            }
        }
        return String.valueOf(Math.round(fFloatValue * 100.0f) / 100.0f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapValueToPosition(Ljava/lang/Object;)F */
    @Override // com.android.camera.fragment.manually.adapter.b
    public final float mapValueToPosition(String str) {
        float fFloatValue;
        if (str == null || str.equals(String.valueOf(-1.0f))) {
            return 0.0f;
        }
        Float fValueOf = Float.valueOf(str);
        int i10 = 0;
        int iIntValue = 0;
        while (true) {
            ArrayList arrayList = this.f14350f;
            if (i10 >= arrayList.size()) {
                fFloatValue = 0.0f;
                break;
            }
            float fFloatValue2 = fValueOf.floatValue();
            float fFloatValue3 = ((Float) arrayList.get(i10)).floatValue();
            ArrayList arrayList2 = this.e;
            if (fFloatValue2 >= fFloatValue3) {
                int i11 = i10 + 1;
                if (fValueOf.floatValue() <= ((Float) arrayList.get(i11)).floatValue()) {
                    fFloatValue = (((fValueOf.floatValue() - ((Float) arrayList.get(i10)).floatValue()) / (((Float) arrayList.get(i11)).floatValue() - ((Float) arrayList.get(i10)).floatValue())) * ((Integer) arrayList2.get(i10)).intValue()) + iIntValue;
                    break;
                }
            }
            iIntValue += ((Integer) arrayList2.get(i10)).intValue();
            i10++;
        }
        return MathUtils.clamp(fFloatValue, 0.0f, getCount() - 1);
    }
}
