package i5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.core.view.ViewCompat;
import h5.AbstractC2686c;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends AbstractC2686c {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public Paint f22628I;

    @Override // h5.AbstractC2686c
    public final void a(Canvas canvas) {
        Paint paint = this.f22347f;
        paint.setAlpha(this.f22356o);
        canvas.drawCircle(this.f22366y, this.f22367z, this.f22337A * this.f22354m, this.f22628I);
        canvas.drawCircle(this.f22366y, this.f22367z, this.f22337A * this.f22354m, paint);
    }

    @Override // h5.AbstractC2686c
    public final void c(Context context) {
        Paint paint = this.f22347f;
        paint.setAntiAlias(true);
        paint.setStrokeWidth(C3294f.b(1.33f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setAlpha(this.f22356o);
        Paint paint2 = new Paint();
        this.f22628I = paint2;
        paint2.setAntiAlias(true);
        this.f22628I.setStrokeWidth(C3294f.b(1.33f) + 4);
        this.f22628I.setStyle(style);
        this.f22628I.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.f22628I.setAlpha(39);
    }
}
