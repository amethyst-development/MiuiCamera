package com.android.camera.fragment.manually.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.core.math.MathUtils;
import b0.U0;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import i2.InterfaceC2752h;
import java.util.HashMap;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class f extends b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<Integer, Integer> f14352a;
    public final InterfaceC2752h d;
    public final U0 e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f14354f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14353c = -1;
    public final List<Integer> b = U0.f11231g;

    public f(Context context, U0 u02, int i10, InterfaceC2752h interfaceC2752h) {
        this.f14352a = new HashMap<>();
        this.f14352a = U0.f11233i;
        this.e = u02;
        this.f14354f = i10;
        this.d = interfaceC2752h;
        initStyle(context);
        this.mTextPaint.setTextAlign(Paint.Align.CENTER);
        if (C3593b.C0436b.f29857a.e.s0() == 50) {
            s5.d dVar = new s5.d();
            dVar.f28267a = null;
            dVar.b = 0;
            dVar.f28268c = null;
            dVar.d = 2;
            dVar.f28269f = null;
            dVar.e = 2;
            initDataList(dVar, null, null);
        }
    }

    public void d(int i10) {
        int iClamp = MathUtils.clamp(i10, -1, getRealCount() - 1);
        int i11 = this.f14353c;
        if (i11 == iClamp) {
            return;
        }
        performValueChangedVibrator(i11, iClamp);
        this.f14353c = iClamp;
        int i12 = Integer.parseInt(mapPositionToValue(iClamp));
        U0 u02 = this.e;
        int i13 = this.f14354f;
        int iG = u02.g(i13);
        if (i12 != iG) {
            u02.j(i13, i12);
            u02.k(i13, String.valueOf(i12));
            InterfaceC2752h interfaceC2752h = this.d;
            if (interfaceC2752h != null) {
                interfaceC2752h.onManuallyDataChanged(this.e, String.valueOf(iG), String.valueOf(i12), true, this.f14354f, 1);
            }
            this.mCurrentValue = String.valueOf(i12);
        }
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public final void draw(int i10, Canvas canvas, boolean z4, int i11, float f10, int i12) {
        float f11;
        super.draw(i10, canvas, z4, i11, f10, i12);
        if (z4) {
            drawText(canvas, true, e(i10, true));
            f11 = this.mLineSelectWidth;
        } else if (isStopPoint(i10)) {
            drawText(canvas, false, e(i10, false));
            f11 = this.mLineStopPointWidth;
        } else {
            f11 = this.mLineWidth;
        }
        drawLine(i10, canvas, z4, f11);
    }

    public String e(int i10, boolean z4) {
        int iClamp = MathUtils.clamp(needSample() ? this.mSampleInterval * i10 : i10, 0, getRealCount() - 1);
        if (z4) {
            String str = this.mCurrentValue;
            return str == null ? String.valueOf(this.b.get(iClamp)) : str;
        }
        if (z4 || !isStopPoint(i10)) {
            return null;
        }
        return String.valueOf(this.f14352a.get(Integer.valueOf(iClamp)));
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public int getCount() {
        int realCount = getRealCount();
        if (!needSample()) {
            return realCount;
        }
        return ((realCount + r2) - 1) / this.mSampleInterval;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a, com.android.camera.ui.J
    public int getRealCount() {
        return this.b.size();
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public boolean isStopPoint(int i10) {
        if (needSample()) {
            i10 *= this.mSampleInterval;
        }
        HashMap<Integer, Integer> map = this.f14352a;
        return map.containsKey(Integer.valueOf(i10)) && map.get(Integer.valueOf(i10)) != null;
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    @JacocoForceIgnore
    public final void onChangeValue(String str, int i10) {
    }

    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public void onCustomWheelScroll(boolean z4) {
        String str = this.mCurrentValue;
        if (str == null) {
            this.f14353c = -1;
            this.mCurrentValue = String.valueOf(1);
        } else {
            this.f14353c = (int) mapValueToPosition(str);
        }
        d(z4 ? this.f14353c + 1 : this.f14353c - 1);
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public final void onPositionSelect(View view, float f10, int i10, int i11) {
        int iRound = Math.round(f10);
        String str = this.mCurrentValue;
        if (str == null) {
            this.f14353c = -1;
            this.mCurrentValue = String.valueOf(1);
        } else {
            this.f14353c = (int) mapValueToPosition(str);
        }
        d(iRound);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapPositionToValue(F)Ljava/lang/Object; */
    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    public String mapPositionToValue(float f10) {
        int iClamp = MathUtils.clamp(Math.round(f10), -1, getRealCount() - 1);
        return iClamp == -1 ? String.valueOf(1) : String.valueOf(this.b.get(iClamp));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapValueToPosition(Ljava/lang/Object;)F */
    @Override // com.android.camera.fragment.manually.adapter.b
    public float mapValueToPosition(String str) {
        if (String.valueOf(1).equals(str)) {
            return -1.0f;
        }
        return this.b.indexOf(Integer.valueOf(Integer.parseInt(str)));
    }
}
