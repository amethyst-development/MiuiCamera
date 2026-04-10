package O1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes2.dex */
public final class C extends ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f5932a;

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
        CharSequence charSequenceSubSequence = charSequence.subSequence(i10, i11);
        TextPaint textPaint = new TextPaint(paint);
        textPaint.setTextSize(this.f5932a);
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        canvas.drawText(charSequenceSubSequence.toString(), f10, i13 - (((((fontMetricsInt.descent + i13) + i13) + fontMetricsInt.ascent) / 2.0f) - ((i14 + i12) / 2.0f)), textPaint);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        CharSequence charSequenceSubSequence = charSequence.subSequence(i10, i11);
        TextPaint textPaint = new TextPaint(paint);
        textPaint.setTextSize(this.f5932a);
        return (int) textPaint.measureText(charSequenceSubSequence.toString());
    }
}
