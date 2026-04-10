package l5;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.VectorDrawable;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.android.camera.jacoco.JacocoIgnore;
import h5.AbstractC2686c;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends AbstractC2686c {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public float f23731I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public RectF f23732J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public Paint f23733K;
    public String L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Rect f23734M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public D f23735N;

    public static Bitmap o(Drawable drawable) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Override // h5.AbstractC2686c
    public final void a(Canvas canvas) {
        D d = this.f23735N;
        if (d != null && d.d()) {
            this.f23735N.c(canvas);
        }
        float f10 = this.f22337A * this.f22354m;
        float f11 = this.f22366y;
        float f12 = this.f22367z;
        this.f23732J.set(f11 - f10, f12 - f10, f11 + f10, f12 + f10);
        if (!this.b) {
            RectF rectF = this.f23732J;
            float f13 = f10 * this.f23731I;
            canvas.drawRoundRect(rectF, f13, f13, this.f22347f);
        }
        if (TextUtils.isEmpty(this.L)) {
            return;
        }
        Paint paint = this.f23733K;
        String str = this.L;
        paint.getTextBounds(str, 0, str.length(), this.f23734M);
        canvas.drawText(this.L, this.f22366y - (paint.measureText(this.L) / 2.0f), this.f22367z + (r3.height() / 2), paint);
    }

    @Override // h5.AbstractC2686c
    public final void c(Context context) {
        Paint paint = this.f22347f;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.f23732J = new RectF();
    }

    @Override // h5.AbstractC2686c
    public final void d() {
        super.d();
        this.L = null;
    }

    @Override // h5.AbstractC2686c
    public final void n(float f10) {
        super.n(f10);
        D d = this.f23735N;
        if (d != null) {
            d.f(f10);
        }
    }

    public final void p(Context context, int i10) {
        Drawable drawable = ContextCompat.getDrawable(context, i10);
        if (drawable instanceof BitmapDrawable) {
            t tVar = new t(this, BitmapFactory.decodeResource(context.getResources(), i10));
            this.f23735N = tVar;
            tVar.e = r3.getWidth() / 5;
            return;
        }
        if ((drawable instanceof VectorDrawable) || (drawable instanceof LayerDrawable)) {
            this.f23735N = new t(this, o(drawable));
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFeatureVlogProMode", type = 0)
    public final void q(float f10) {
        u uVar = (u) this.f23735N;
        float f11 = uVar.f23770f;
        uVar.f23772h = f11;
        uVar.f23771g = f10;
        uVar.f23773i = f11;
    }

    public final boolean r() {
        D d;
        return this.e == 0 && (d = this.f23735N) != null && (d instanceof t);
    }
}
