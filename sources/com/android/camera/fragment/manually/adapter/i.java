package com.android.camera.fragment.manually.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.math.MathUtils;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.ui.AbstractC1571c;
import i2.InterfaceC2752h;

/* JADX INFO: loaded from: classes2.dex */
public class i extends b<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f14355f = {R.drawable.ic_focusmode_flag_near_normal, R.drawable.ic_focusmode_flag_far_normal};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2752h f14356a;
    public final com.android.camera.data.data.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14357c;
    public final Context d;
    public int e = -1;

    public i(Context context, com.android.camera.data.data.c cVar, int i10, InterfaceC2752h interfaceC2752h) {
        this.d = context;
        this.b = cVar;
        this.f14357c = i10;
        this.f14356a = interfaceC2752h;
        this.mCurrentValue = cVar.getComponentValue(i10);
        initStyle(context);
    }

    @JacocoForceIgnore
    public final void d(Canvas canvas, int i10) {
        Drawable drawable;
        byte b = i10 == 0 ? (byte) 0 : i10 == getCount() - 1 ? (byte) 1 : (byte) -1;
        if (b == -1 || (drawable = this.d.getResources().getDrawable(f14355f[b])) == null) {
            return;
        }
        canvas.save();
        if (this.mLayoutType != AbstractC1571c.b.f16843a) {
            drawable.setBounds(Math.round((((this.mLineSelectHalfHeight * 2.0f) * 2.0f) / 3.0f) + this.mSelectLineTextGap), Math.round((-drawable.getIntrinsicHeight()) / 2), Math.round(drawable.getIntrinsicWidth() + r7), Math.round(drawable.getIntrinsicHeight() / 2));
            canvas.rotate(90.0f, drawable.getBounds().centerX(), drawable.getBounds().centerY());
        } else {
            drawable.setBounds(Math.round((-drawable.getIntrinsicWidth()) / 2), Math.round(((-this.mSelectLineTextGap) - (((this.mLineSelectHalfHeight * 2.0f) * 2.0f) / 3.0f)) - drawable.getIntrinsicHeight()), Math.round(drawable.getIntrinsicWidth() / 2), Math.round((-this.mSelectLineTextGap) - (((this.mLineSelectHalfHeight * 2.0f) * 2.0f) / 3.0f)));
            if (this.mDegree == 180) {
                canvas.rotate(180.0f, drawable.getBounds().centerX(), drawable.getBounds().centerY());
            }
        }
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public void draw(AbstractC1571c.a.C0217a c0217a, int i10, Canvas canvas, boolean z4, int i11, float f10, int i12) {
        float f11;
        super.draw(i10, canvas, z4, i11, f10, i12);
        if (z4) {
            drawText(canvas, true, this.d.getString(R.string.gee));
            f11 = this.mLineSelectWidth;
        } else {
            f11 = isStopPoint(i10) ? this.mLineStopPointWidth : this.mLineWidth;
        }
        drawLine(i10, canvas, z4, f11);
        if (c0217a == null) {
            return;
        }
        if (i10 == 0) {
            boolean z7 = this.mIsRSL;
            if (z7 && c0217a.f16839h < c0217a.b) {
                d(canvas, i10);
                c0217a.f16838g = true;
                return;
            } else {
                if (z7 || c0217a.f16839h <= c0217a.f16835a) {
                    return;
                }
                d(canvas, i10);
                c0217a.d = true;
                return;
            }
        }
        if (i10 == getCount() - 1) {
            boolean z10 = this.mIsRSL;
            if (z10 && c0217a.f16839h > c0217a.f16835a) {
                d(canvas, i10);
                c0217a.d = true;
            } else {
                if (z10 || c0217a.f16839h >= c0217a.b) {
                    return;
                }
                d(canvas, i10);
                c0217a.f16838g = true;
            }
        }
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public void drawEdge(AbstractC1571c.a.C0217a c0217a, Canvas canvas) {
        boolean z4 = c0217a.f16838g;
        AbstractC1571c.b bVar = AbstractC1571c.b.f16843a;
        if (!z4) {
            canvas.save();
            if (this.mLayoutType != bVar) {
                canvas.translate(c0217a.f16836c, c0217a.b);
                d(canvas, 0);
            } else if (this.mIsRSL) {
                canvas.translate(c0217a.b, c0217a.f16836c);
                d(canvas, 0);
            } else {
                canvas.translate(c0217a.b, c0217a.f16836c);
                d(canvas, getCount() - 1);
            }
            canvas.restore();
        }
        if (c0217a.d) {
            return;
        }
        canvas.save();
        if (this.mLayoutType != bVar) {
            canvas.translate(c0217a.f16836c, c0217a.f16835a);
            d(canvas, getCount() - 1);
        } else if (this.mIsRSL) {
            canvas.translate(c0217a.f16835a, c0217a.f16836c);
            d(canvas, getCount() - 1);
        } else {
            canvas.translate(c0217a.f16835a, c0217a.f16836c);
            d(canvas, 0);
        }
        canvas.restore();
    }

    public final void e(int i10) {
        if (this.mCurrentValue == null) {
            this.mCurrentValue = String.valueOf(1000);
        }
        com.android.camera.data.data.c cVar = this.b;
        int i11 = this.f14357c;
        String componentValue = cVar.getComponentValue(i11);
        String strValueOf = String.valueOf(i10);
        if (strValueOf.equals(componentValue)) {
            return;
        }
        this.mCurrentValue = strValueOf;
        this.e = (int) mapValueToPosition(strValueOf);
        cVar.setComponentValue(i11, strValueOf);
        InterfaceC2752h interfaceC2752h = this.f14356a;
        if (interfaceC2752h != null) {
            interfaceC2752h.onManuallyDataChanged(this.b, componentValue, strValueOf, false, this.f14357c, 1);
        }
        performValueChangedVibrator((int) mapValueToPosition(componentValue), this.e);
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public int getCount() {
        int realCount = getRealCount();
        return ((realCount + r1) - 1) / this.mSampleInterval;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a, com.android.camera.ui.J
    public int getRealCount() {
        return (this.mSampleInterval * 40) + 1;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public boolean isStopPoint(int i10) {
        return i10 == 0 || i10 == getCount() - 1 || i10 == 16 || i10 == 32;
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    @JacocoForceIgnore
    public final void onChangeValue(String str, int i10) {
    }

    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    public void onCustomWheelScroll(boolean z4) {
        Integer numValueOf = Integer.valueOf(this.b.getComponentValue(this.f14357c));
        if (numValueOf.intValue() == -1) {
            return;
        }
        e(MathUtils.clamp(z4 ? numValueOf.intValue() - 10 : numValueOf.intValue() + 10, 0, 1000));
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public final void onPositionSelect(View view, float f10, int i10, int i11) {
        e(Integer.parseInt(mapPositionToValue(f10)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapPositionToValue(F)Ljava/lang/Object; */
    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    public String mapPositionToValue(float f10) {
        return String.valueOf(MathUtils.clamp((Math.round(1000.0f - (((f10 + 1.0f) / getRealCount()) * 1000.0f)) / 10) * 10, 0, 990));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapValueToPosition(Ljava/lang/Object;)F */
    @Override // com.android.camera.fragment.manually.adapter.b
    public final float mapValueToPosition(String str) {
        return Math.round(MathUtils.clamp((((990 - Integer.valueOf(str).intValue()) * getRealCount()) / 990) - 1.0f, 0.0f, getRealCount() - 1));
    }
}
