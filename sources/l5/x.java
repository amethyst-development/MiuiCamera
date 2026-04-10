package l5;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends D<w> {
    public Bitmap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Matrix f23803c;
    public Paint d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f23804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f23805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f23806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f23807i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f23808j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f23809k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f23810l;

    @Override // l5.D
    public final void b() {
        this.e = 1.0f;
        this.f23804f = 1.0f;
        this.f23805g = 1.0f;
        this.f23806h = 255;
        this.f23807i = 255;
        this.f23808j = 255;
    }

    @Override // l5.D
    public final void c(Canvas canvas) {
        Matrix matrix = this.f23803c;
        if (matrix == null) {
            this.f23803c = new Matrix();
        } else {
            matrix.reset();
        }
        Bitmap bitmap = this.b;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        Matrix matrix2 = this.f23803c;
        if (matrix2 == null) {
            this.f23803c = new Matrix();
        } else {
            matrix2.reset();
        }
        if (bitmap.isRecycled()) {
            return;
        }
        float f10 = this.f23810l * this.f23804f;
        Paint paint = this.d;
        paint.setAlpha(this.f23807i);
        this.f23803c.postScale(f10, f10, bitmap.getWidth() / 2, bitmap.getHeight() / 2);
        Matrix matrix3 = this.f23803c;
        w wVar = (w) this.f23637a;
        float f11 = 0.0f * f10;
        matrix3.postTranslate((wVar.f22366y - (bitmap.getWidth() / 2)) + f11, (wVar.f22367z - (bitmap.getHeight() / 2)) + f11);
        int i10 = this.f23809k;
        if (i10 == 0) {
            canvas.drawBitmap(bitmap, this.f23803c, paint);
        } else {
            paint.setColor(i10);
            canvas.drawBitmap(bitmap.extractAlpha(), this.f23803c, paint);
        }
    }

    @Override // l5.D
    public final boolean d() {
        return true;
    }

    @Override // l5.D
    public final void e() {
        this.e = 1.0f;
        this.f23804f = 1.0f;
        this.f23805g = 1.0f;
    }

    @Override // l5.D
    public final void f(float f10) {
        float f11 = this.e;
        float f12 = this.f23805g;
        if (f11 != f12) {
            this.f23804f = D.a(f11, f12, f10);
        }
        int i10 = this.f23806h;
        int i11 = this.f23808j;
        if (i10 != i11) {
            this.f23807i = (int) D.a(i10, i11, f10);
        }
    }
}
