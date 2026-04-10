package k5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import h5.AbstractC2686c;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends AbstractC2686c {
    @Override // h5.AbstractC2686c
    public final void a(Canvas canvas) {
        Paint paint = this.f22347f;
        paint.setStrokeWidth(6.0f);
        canvas.drawCircle(this.f22366y, this.f22367z, (this.f22337A * this.f22354m) - 3.0f, paint);
    }

    @Override // h5.AbstractC2686c
    public final void c(Context context) {
        new RectF();
        this.f22355n = -1;
        Paint paint = this.f22347f;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
    }
}
