package t2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.Size;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import f6.AbstractC2339d;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends AbstractC2339d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Size f28474s = new Size(110, 24);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Drawable f28475n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Size f28476o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Size f28477p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f28478q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TextPaint f28479r;

    public c(int i10, int i11, @NonNull Drawable drawable, @NonNull Size size, @NonNull Size size2, @NonNull String str, @NonNull TextPaint textPaint) {
        super(i10, i11);
        this.f28475n = drawable;
        this.f28476o = size;
        this.f28477p = size2;
        this.f28478q = str;
        this.f28479r = textPaint;
    }

    @Override // f6.AbstractC2339d
    public final void n(@NonNull Canvas canvas, @NonNull Bitmap bitmap) {
        Log.d("DeviceNameTexture", "onDraw: bitmap size = " + bitmap.getWidth() + " x " + bitmap.getHeight(), new Object[0]);
        int width = bitmap.getWidth();
        Size size = this.f28476o;
        int width2 = size.getWidth();
        Size size2 = this.f28477p;
        float width3 = width - (size2.getWidth() + width2);
        TextPaint textPaint = this.f28479r;
        float f10 = -textPaint.getFontMetricsInt().ascent;
        int i10 = (int) width3;
        int height = (size2.getHeight() - size.getHeight()) / 2;
        int width4 = size.getWidth() + i10;
        int height2 = size.getHeight() + height;
        Drawable drawable = this.f28475n;
        drawable.setBounds(i10, height, width4, height2);
        drawable.draw(canvas);
        canvas.drawText(this.f28478q, width3 + size.getWidth(), f10, textPaint);
    }
}
