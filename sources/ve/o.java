package ve;

import Xe.u;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.util.Size;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import ye.EnumC3723a;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f29422n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f29423o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f29424p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final j f29425q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Size f29426r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, String text, TextPaint textPaint, int i10, int i11, int i12, float[] fArr, float f10, int i13, int i14, EnumC3723a enumC3723a, int i15) {
        float[] fArrQ0;
        super(0);
        int i16 = (i15 & 8) != 0 ? 10 : i10;
        int i17 = (i15 & 16) == 0 ? i11 : 10;
        int i18 = (i15 & 32) != 0 ? 2 : i12;
        int i19 = 0;
        float[] rectRadius = (i15 & 64) != 0 ? new float[]{8.0f, 8.0f, 8.0f, 8.0f, 8.0f, 8.0f, 8.0f, 8.0f} : fArr;
        float[] fArr2 = {6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f};
        int i20 = (i15 & 1024) != 0 ? 0 : i14;
        EnumC3723a deviceNameLengthType = (i15 & 2048) != 0 ? EnumC3723a.f30414a : enumC3723a;
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(text, "text");
        kotlin.jvm.internal.l.f(rectRadius, "rectRadius");
        kotlin.jvm.internal.l.f(deviceNameLengthType, "deviceNameLengthType");
        this.f29422n = i16;
        this.f29423o = i17;
        this.f29424p = f10;
        j jVar = new j(text, textPaint);
        this.f29425q = jVar;
        this.f29426r = jVar.f();
        Drawable drawable = ContextCompat.getDrawable(context, l.rect_text);
        kotlin.jvm.internal.l.c(drawable);
        GradientDrawable gradientDrawable = (GradientDrawable) drawable;
        gradientDrawable.mutate();
        gradientDrawable.setStroke((int) Math.ceil(i18 * f10), i13);
        gradientDrawable.setColor(i20);
        if (deviceNameLengthType == EnumC3723a.b) {
            ArrayList arrayList = new ArrayList(fArr2.length);
            int length = fArr2.length;
            while (i19 < length) {
                arrayList.add(Float.valueOf(fArr2[i19] * this.f29424p));
                i19++;
            }
            fArrQ0 = u.q0(arrayList);
        } else {
            ArrayList arrayList2 = new ArrayList(rectRadius.length);
            int length2 = rectRadius.length;
            while (i19 < length2) {
                arrayList2.add(Float.valueOf(rectRadius[i19] * this.f29424p));
                i19++;
            }
            fArrQ0 = u.q0(arrayList2);
        }
        gradientDrawable.setCornerRadii(fArrQ0);
        o(C3508a.l(new d(gradientDrawable), -2, -2, 48, 0, 0, 24));
        o(C3508a.l(this.f29425q, 0, 0, 48, 0, 0, 27));
    }

    @Override // ve.C3508a
    public final Size f() {
        Size size = this.f29426r;
        int width = size.getWidth();
        float f10 = this.f29422n * 2;
        float f11 = this.f29424p;
        return new Size(width + ((int) (f10 * f11)), size.getHeight() + ((int) (this.f29423o * 2 * f11)));
    }
}
