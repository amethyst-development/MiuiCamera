package f6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends AbstractC2339d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f22029p = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f22030n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TextPaint f22031o;

    public m(String str, TextPaint textPaint, int i10, int i11) {
        super(i10, i11);
        this.f22030n = str;
        this.f22031o = textPaint;
    }

    @Override // f6.AbstractC2339d
    public final void n(Canvas canvas, Bitmap bitmap) {
        TextPaint textPaint = this.f22031o;
        canvas.translate(0.0f, -textPaint.getFontMetricsInt().ascent);
        canvas.drawText(this.f22030n, 0.0f, 0.0f, textPaint);
    }
}
