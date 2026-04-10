package O1;

import A3.C0713o;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Range;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.math.MathUtils;
import b0.C1289b0;
import com.android.camera.R;
import com.android.camera.ui.AbstractC1571c;
import i2.InterfaceC2753i;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class r extends com.android.camera.fragment.manually.adapter.b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5954a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.android.camera.data.data.c f5955c;
    public final InterfaceC2753i d;
    public Range e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f5956f;

    public r(Context context, com.android.camera.data.data.c cVar, int i10, InterfaceC2753i interfaceC2753i) {
        ArrayList arrayList = new ArrayList();
        this.f5956f = arrayList;
        this.f5954a = context;
        this.b = i10;
        this.d = interfaceC2753i;
        this.f5955c = cVar;
        List<com.android.camera.data.data.d> items = cVar.getItems();
        arrayList.clear();
        items.stream().forEach(new C0713o(this, 6));
        initStyle(context);
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public void draw(AbstractC1571c.a.C0217a c0217a, int i10, Canvas canvas, boolean z4, int i11, float f10, int i12) {
        float f11;
        super.draw(i10, canvas, z4, i11, f10, i12);
        Range range = this.e;
        ArrayList arrayList = this.f5956f;
        if (range == null || !range.contains(Float.valueOf((String) arrayList.get(i10)))) {
            this.mNormalPaint.setColor(this.mLineColorNormal);
            this.mStopPointPaint.setColor(this.mLineColorStop);
        } else {
            this.mNormalPaint.setColor(this.mLineColorSelect);
            this.mStopPointPaint.setColor(this.mLineColorSelect);
        }
        if (z4) {
            drawText(canvas, true, (String) arrayList.get(i10));
            f11 = this.mLineSelectWidth;
        } else if (isStopPoint(i10)) {
            if (i10 == this.f5956f.size() - 1) {
                Drawable drawable = AppCompatResources.getDrawable(this.f5954a, R.drawable.ic_street_slide_infinity);
                if (drawable != null) {
                    canvas.save();
                    drawable.setBounds(Math.round((-drawable.getIntrinsicWidth()) / 2), Math.round(((-this.mLineTextGap) - this.mCurrentLineHalfHeight) - drawable.getIntrinsicHeight()), Math.round(drawable.getIntrinsicWidth() / 2), Math.round((-this.mLineTextGap) - this.mCurrentLineHalfHeight));
                    drawable.draw(canvas);
                    canvas.restore();
                }
            } else {
                drawText(canvas, false, (String) arrayList.get(i10));
            }
            f11 = this.mLineStopPointWidth;
        } else {
            f11 = this.mLineWidth;
        }
        drawLine(i10, canvas, z4, f11);
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public final void drawBefore(AbstractC1571c.a.C0217a c0217a, Canvas canvas) {
        int i10 = c0217a.f16837f;
        if (i10 < 0) {
            this.e = null;
            return;
        }
        ArrayList arrayList = this.f5956f;
        Range<Float> rangeG = C1289b0.g(Float.valueOf((String) arrayList.get(i10)).floatValue());
        Range rangeCreate = Range.create(Float.valueOf(i10 == 0 ? 0.0f : MathUtils.clamp(((Float) rangeG.getLower()).floatValue(), 0.0f, 2.14748365E9f)), Float.valueOf(i10 == this.f5956f.size() - 1 ? Float.valueOf((String) arrayList.get(this.f5956f.size() - 1)).floatValue() : MathUtils.clamp(((Float) rangeG.getUpper()).floatValue(), 0.0f, 2.14748365E9f)));
        BigDecimal bigDecimal = new BigDecimal(((Float) rangeCreate.getLower()).floatValue());
        BigDecimal bigDecimal2 = new BigDecimal(((Float) rangeCreate.getUpper()).floatValue());
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        this.e = Range.create(Float.valueOf(bigDecimal.setScale(1, roundingMode).floatValue()), Float.valueOf(bigDecimal2.setScale(1, roundingMode).floatValue()));
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public final int getCount() {
        return this.f5956f.size();
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public final boolean isStopPoint(int i10) {
        return i10 == 0 || C1289b0.e.contains(this.f5956f.get(i10));
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public final void onChangeValue(String str, int i10) {
    }

    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    public void onCustomWheelScroll(boolean z4) {
        com.android.camera.data.data.c cVar = this.f5955c;
        int i10 = this.b;
        mapValueToPosition(cVar.getComponentValue(i10));
        String componentNextValue = this.f5955c.getComponentNextValue(i10, z4);
        if (componentNextValue.isEmpty() || componentNextValue.equals(this.mCurrentValue)) {
            return;
        }
        mapValueToPosition(componentNextValue);
        InterfaceC2753i interfaceC2753i = this.d;
        if (interfaceC2753i != null) {
            interfaceC2753i.onManuallyDataChanged(componentNextValue, 3);
        }
        this.mCurrentValue = componentNextValue;
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public final void onPositionSelect(View view, float f10, int i10, int i11) {
        String strMapPositionToValue = mapPositionToValue(MathUtils.clamp(Math.round(f10), 0, this.f5956f.size() - 1));
        if (strMapPositionToValue.isEmpty() || strMapPositionToValue.equals(this.mCurrentValue)) {
            return;
        }
        InterfaceC2753i interfaceC2753i = this.d;
        if (interfaceC2753i != null) {
            interfaceC2753i.onManuallyDataChanged(strMapPositionToValue, 3);
        }
        performValueChangedVibrator((int) mapValueToPosition(this.mCurrentValue), (int) mapValueToPosition(strMapPositionToValue));
        this.mCurrentValue = strMapPositionToValue;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapPositionToValue(F)Ljava/lang/Object; */
    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    public final String mapPositionToValue(float f10) {
        String str;
        int iClamp = MathUtils.clamp(Math.round(f10), 0, getRealCount() - 1);
        ArrayList arrayList = this.f5956f;
        return (arrayList == null || (str = (String) arrayList.get(iClamp)) == null) ? "" : str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapValueToPosition(Ljava/lang/Object;)F */
    @Override // com.android.camera.fragment.manually.adapter.b
    public final float mapValueToPosition(String str) {
        ArrayList arrayList = this.f5956f;
        if (arrayList != null && arrayList.contains(str)) {
            return arrayList.indexOf(str);
        }
        return -1.0f;
    }
}
