package com.android.camera.fragment.manually.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.android.camera.jacoco.JacocoIgnore;
import i2.InterfaceC2752h;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2752h f14346a;
    public final com.android.camera.data.data.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14347c;
    public final ArrayList d;

    public d(Context context, com.android.camera.data.data.c cVar, int i10, InterfaceC2752h interfaceC2752h) {
        this.b = cVar;
        this.f14347c = i10;
        this.f14346a = interfaceC2752h;
        this.mCurrentValue = cVar.getComponentValue(i10);
        ArrayList arrayList = new ArrayList(cVar.getItems());
        this.d = arrayList;
        if (arrayList.size() > 0 && X.a.b.equalsIgnoreCase(((com.android.camera.data.data.d) arrayList.get(0)).f12804p)) {
            arrayList.remove(0);
        }
        initStyle(context);
    }

    public final void d(String str) {
        if (str.equals(this.mCurrentValue)) {
            return;
        }
        this.b.setComponentValue(this.f14347c, str);
        InterfaceC2752h interfaceC2752h = this.f14346a;
        if (interfaceC2752h != null) {
            interfaceC2752h.onManuallyDataChanged(this.b, this.mCurrentValue, str, false, this.f14347c, 1);
        }
        performValueChangedVibrator((int) mapValueToPosition(this.mCurrentValue), (int) mapValueToPosition(str));
        this.mCurrentValue = str;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public final void draw(int i10, Canvas canvas, boolean z4, int i11, float f10, int i12) {
        float f11;
        super.draw(i10, canvas, z4, i11, f10, i12);
        if (z4) {
            drawText(canvas, true, this.mCurrentValue);
            f11 = this.mLineSelectWidth;
        } else {
            f11 = this.mLineStopPointWidth;
        }
        drawLine(i10, canvas, z4, f11);
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public final int getCount() {
        return this.d.size();
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public final boolean isStopPoint(int i10) {
        return true;
    }

    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    public final Object mapPositionToValue(float f10) {
        return ((com.android.camera.data.data.d) this.d.get((int) f10)).f12804p;
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public final void onChangeValue(String str, int i10) {
    }

    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public final void onCustomWheelScroll(boolean z4) {
        d(this.b.getComponentNextValue(this.f14347c, z4));
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public final void onPositionSelect(View view, float f10, int i10, int i11) {
        String str = ((com.android.camera.data.data.d) this.d.get((int) f10)).f12804p;
        if (this.mCurrentValue == null) {
            this.mCurrentValue = X.a.b;
        }
        d(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapValueToPosition(Ljava/lang/Object;)F */
    @Override // com.android.camera.fragment.manually.adapter.b
    public final float mapValueToPosition(String str) {
        if (str == null) {
            return 0.0f;
        }
        for (int i10 = 0; i10 < this.d.size(); i10++) {
            if (str.equals(((com.android.camera.data.data.d) this.d.get(i10)).f12804p)) {
                return i10;
            }
        }
        return 0.0f;
    }
}
