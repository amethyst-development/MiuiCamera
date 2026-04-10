package ai;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: ai.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1203a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10896a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10897c;
    public final int d;
    public final Paint e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f10898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10899g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f10900h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C1203a(int i10, int i11, int i12) {
        this(i10, i11, i12, 0, 0, 0);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i10 = bounds.right;
        int i11 = bounds.left;
        int i12 = bounds.top;
        int i13 = bounds.bottom;
        int i14 = (i12 + i13) / 2;
        int iMin = Math.min(i10 - i11, i13 - i12) / 2;
        float f10 = (i10 + i11) / 2;
        float f11 = i14;
        float f12 = iMin;
        canvas.drawCircle(f10, f11, (this.f10899g * f12) - 1.0f, this.e);
        if (this.f10900h) {
            canvas.drawCircle(f10, f11, ((f12 * this.f10899g) - 1.0f) - 2.0f, this.f10898f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.e.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.e.setAlpha(i10);
        if (this.f10900h) {
            int i11 = this.f10896a;
            Paint paint = this.f10898f;
            if (i10 == i11) {
                paint.setAlpha(this.f10897c);
            } else if (i10 == this.b) {
                paint.setAlpha(this.d);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.e.setColorFilter(colorFilter);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C1203a(int i10, int i11, int i12, int i13, int i14, int i15) {
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint();
        this.f10898f = paint2;
        this.f10899g = 1.0f;
        paint.setAntiAlias(true);
        paint.setColor(i10);
        this.f10896a = i11;
        this.b = i12;
        boolean z4 = i13 != 0;
        this.f10900h = z4;
        if (z4) {
            paint2.setAntiAlias(true);
            paint2.setColor(i13);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(2.0f);
        }
        this.f10897c = i14;
        this.d = i15;
    }
}
