package l5;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends D<q> {
    public final Bitmap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Matrix f23765c;
    public final Paint d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f23766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f23767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f23768h;

    public t(q qVar, Bitmap bitmap) {
        super(qVar);
        Paint paint = new Paint();
        this.d = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        this.b = bitmap;
    }

    @Override // l5.D
    public final void b() {
        this.f23766f = 1.0f;
        this.f23767g = 1.0f;
        this.f23768h = 1.0f;
    }

    @Override // l5.D
    public final void c(Canvas canvas) {
        Matrix matrix = this.f23765c;
        if (matrix == null) {
            this.f23765c = new Matrix();
        } else {
            matrix.reset();
        }
        Bitmap bitmap = this.b;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        Matrix matrix2 = this.f23765c;
        if (matrix2 == null) {
            this.f23765c = new Matrix();
        } else {
            matrix2.reset();
        }
        Paint paint = this.d;
        q qVar = (q) this.f23637a;
        paint.setAlpha(qVar.f22356o);
        if (bitmap.isRecycled()) {
            return;
        }
        Matrix matrix3 = this.f23765c;
        float f10 = this.f23767g;
        matrix3.postScale(f10, f10, bitmap.getWidth() / 2, bitmap.getHeight() / 2);
        this.f23765c.postTranslate((this.e * this.f23767g) + (qVar.f22366y - (bitmap.getWidth() / 2)), (0.0f * this.f23767g) + (qVar.f22367z - (bitmap.getHeight() / 2)));
        canvas.drawBitmap(bitmap, this.f23765c, paint);
    }

    @Override // l5.D
    public final boolean d() {
        return true;
    }

    @Override // l5.D
    public final void e() {
        this.f23766f = 1.0f;
        this.f23767g = 1.0f;
        this.f23768h = 1.0f;
    }

    @Override // l5.D
    public final void f(float f10) {
        float f11 = this.f23766f;
        float f12 = this.f23768h;
        if (f11 != f12) {
            this.f23767g = D.a(f11, f12, f10);
        }
    }
}
