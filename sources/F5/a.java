package F5;

import A3.H2;
import Wb.f;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import com.android.camera.log.Log;
import f6.AbstractC2339d;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends AbstractC2339d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final boolean f2742A = H2.l(f.b("ro.miui.ui.font.mi_font_path", "system/fonts/MiLanProVF.ttf"));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f2743n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f2744o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f2745p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TextPaint f2746q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f2747r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Drawable f2748s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f2749t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f2750u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f2751v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextPaint f2752w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f2753x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextPaint f2754y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final float f2755z;

    public a(int i10, int i11, boolean z4, boolean z7, float f10, String str, TextPaint textPaint, int i12, Drawable drawable, int i13, int i14, String str2, TextPaint textPaint2, String str3, TextPaint textPaint3) {
        super(i10, i11);
        this.f2743n = z4;
        this.f2744o = z7;
        this.f2755z = f10;
        this.f2745p = str;
        this.f2746q = textPaint;
        this.f2747r = i12;
        this.f2748s = drawable;
        this.f2749t = i13;
        this.f2750u = i14;
        this.f2751v = str2;
        this.f2752w = textPaint2;
        this.f2753x = str3;
        this.f2754y = textPaint3;
    }

    public static TextPaint o(Typeface typeface, float f10) {
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(f10);
        textPaint.setColor(-1);
        textPaint.setTypeface(typeface);
        textPaint.setShadowLayer(1.0f, 0.0f, 0.0f, Integer.MIN_VALUE);
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setLetterSpacing(0.09f);
        return textPaint;
    }

    @Override // f6.AbstractC2339d
    public final void n(Canvas canvas, Bitmap bitmap) {
        StringBuilder sb2 = new StringBuilder("onDraw: bitmap size = ");
        sb2.append(bitmap.getWidth());
        sb2.append("x");
        sb2.append(bitmap.getHeight());
        sb2.append(", mIsOneLine=");
        boolean z4 = this.f2743n;
        sb2.append(z4);
        sb2.append(", mIsLTR=");
        boolean z7 = this.f2744o;
        sb2.append(z7);
        Log.d("WestCoastDeviceWaterMarkTexture", sb2.toString(), new Object[0]);
        TextPaint textPaint = this.f2746q;
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        int i10 = this.f2749t;
        int i11 = this.f2747r;
        int i12 = this.f2750u;
        Drawable drawable = this.f2748s;
        String str = this.f2751v;
        String str2 = this.f2745p;
        TextPaint textPaint2 = this.f2752w;
        if (z4) {
            int i13 = fontMetricsInt.ascent;
            float f10 = ((this.d - (fontMetricsInt.descent - i13)) / 2.0f) + (-i13);
            canvas.drawText(str2, 0.0f, f10, textPaint);
            float fMeasureText = textPaint.measureText(str2);
            canvas.drawText(str, fMeasureText, f10, textPaint2);
            int iMeasureText = (int) (textPaint2.measureText(str) + fMeasureText + i11);
            drawable.setBounds(iMeasureText, 0, i10 + iMeasureText, i12);
            drawable.draw(canvas);
            return;
        }
        int i14 = f2742A ? 12 : 28;
        int i15 = fontMetricsInt.descent - fontMetricsInt.ascent;
        int iMax = Math.max(i15, i12);
        int iMin = Math.min(i15, i12);
        float f11 = this.f2755z;
        TextPaint textPaint3 = this.f2754y;
        String str3 = this.f2753x;
        if (z7) {
            float f12 = ((iMax - iMin) * 0.5f) - fontMetricsInt.ascent;
            canvas.drawText(str2, 0.0f, f12, textPaint);
            float fMeasureText2 = textPaint.measureText(str2);
            canvas.drawText(str, fMeasureText2, f12, textPaint2);
            int iMeasureText2 = (int) (textPaint2.measureText(str) + fMeasureText2 + i11);
            drawable.setBounds(iMeasureText2, 0, i10 + iMeasureText2, i12);
            drawable.draw(canvas);
            canvas.drawText(str3, 0.0f, ((i14 * f11) + iMax) - textPaint2.getFontMetricsInt().ascent, textPaint3);
            return;
        }
        float f13 = i11;
        int i16 = i14;
        float width = bitmap.getWidth() - (((textPaint2.measureText(str) + textPaint.measureText(str2)) + f13) + i10);
        float f14 = ((iMax - iMin) * 0.5f) - fontMetricsInt.ascent;
        canvas.drawText(str2, width, f14, textPaint);
        float fMeasureText3 = textPaint.measureText(str2) + width;
        canvas.drawText(str, fMeasureText3, f14, textPaint2);
        int iMeasureText3 = (int) (textPaint2.measureText(str) + fMeasureText3 + f13);
        drawable.setBounds(iMeasureText3, 0, i10 + iMeasureText3, i12);
        drawable.draw(canvas);
        canvas.drawText(str3, bitmap.getWidth() - textPaint3.measureText(str3), ((i16 * f11) + iMax) - textPaint2.getFontMetricsInt().ascent, textPaint3);
    }
}
