package I5;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes2.dex */
public class b extends a {
    public b(String str, float f10) {
        this.f3698a = str;
        Typeface typefaceD = d();
        float fC = c() * f10;
        int iA = a();
        float fB = b();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(fC);
        textPaint.setColor(iA);
        textPaint.setTypeface(typefaceD);
        textPaint.setShadowLayer(1.0f, 0.0f, 0.0f, Integer.MIN_VALUE);
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setLetterSpacing(fB);
        this.b = textPaint;
        this.e = textPaint.getFontMetricsInt().ascent;
        int i10 = textPaint.getFontMetricsInt().descent;
        this.f3699c = (int) Math.ceil(this.b.measureText(str));
        Paint.FontMetricsInt fontMetricsInt = this.b.getFontMetricsInt();
        this.d = fontMetricsInt.descent - fontMetricsInt.ascent;
    }

    public int a() {
        return -1;
    }

    public float b() {
        return 0.09f;
    }

    public int c() {
        return 50;
    }

    public Typeface d() {
        String str = Ae.c.f920a;
        return Ae.c.a(1, Ae.c.f920a, "'wght' 630", "sans-serif-medium");
    }
}
