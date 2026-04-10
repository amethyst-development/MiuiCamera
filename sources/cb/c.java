package cb;

import A.C0644w3;
import K2.j;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @ColorInt
    public static final int f11758c = Color.parseColor("#33000000");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f11759a;
    public final Rect b;

    public c() {
        Paint paint = new Paint(1);
        paint.setColor(f11758c);
        String str = Ae.c.f920a;
        paint.setTypeface(Ae.c.a(0, Ae.c.f920a, "'wght' 400", C.SANS_SERIF_NAME));
        this.f11759a = paint;
        this.b = new Rect();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, String str, int i10, int i11, int i12) {
        int i13;
        int i14;
        int iHeight;
        if (canvas == null || TextUtils.isEmpty(str)) {
            return;
        }
        float fMin = Math.min(i10, i11) * 0.02037037f;
        float f10 = 7.0f * fMin;
        Rect rect = this.b;
        rect.setEmpty();
        Paint paint = this.f11759a;
        paint.setTextSize(fMin);
        paint.getTextBounds(str, 0, str.length(), rect);
        double dAbs = (float) (((double) (Math.abs(-30.0f) / 180.0f)) * 3.141592653589793d);
        int iCos = (int) (Math.cos(dAbs) * Math.sin(dAbs) * ((double) ((rect.width() + f10) * 2.0f)));
        int iTan = (int) (Math.tan(dAbs) * ((double) (rect.height() + iCos)));
        float fHeight = (float) (((double) rect.height()) * Math.sin(dAbs));
        float fA = (float) j.a(dAbs, rect.width(), Math.cos(dAbs) * ((double) rect.height()));
        int i15 = i10;
        float f11 = i15;
        float f12 = i11;
        float fMax = (Math.max(f11 / f12, f12 / f11) * ((float) Math.sin(dAbs))) + 1.0f;
        if (i12 != 90) {
            if (i12 == 180) {
                i13 = 0;
                i14 = (int) (fMax * f12);
                canvas.translate(f11 - fHeight, f12 - fA);
            } else if (i12 != 270) {
                if (i12 != 0) {
                    i13 = 0;
                    Log.w("PrivacyWatermarkHelper", C0644w3.i("Not standard orientation degree: ", i12), new Object[0]);
                } else {
                    i13 = 0;
                }
                i14 = (int) (f12 * fMax);
                canvas.translate(fHeight, fA);
            } else {
                i13 = 0;
                i14 = (int) (fMax * f11);
                canvas.translate(f11 - fA, fHeight);
            }
            canvas.rotate((-30.0f) - i12);
            iHeight = i13;
            while (iHeight <= i14) {
                for (int iWidth = i13; iWidth <= i15; iWidth += (int) (rect.width() + f10)) {
                    canvas.drawText(str, iWidth, iHeight, paint);
                }
                iHeight += rect.height() + iCos;
                i13 -= iTan;
            }
        }
        i13 = 0;
        i14 = (int) (f11 * fMax);
        canvas.translate(fA, f12 - fHeight);
        i15 = i11;
        canvas.rotate((-30.0f) - i12);
        iHeight = i13;
        while (iHeight <= i14) {
        }
    }
}
