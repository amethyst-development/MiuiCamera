package k5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import h5.AbstractC2686c;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends AbstractC2686c {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f23275I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f23276J;

    @Override // h5.AbstractC2686c
    public final void a(Canvas canvas) {
        Paint paint = this.f22347f;
        paint.reset();
        paint.setColor(Color.argb(this.f22356o, 0, 0, 0));
        canvas.drawRect(0.0f, 0.0f, this.f23275I, this.f23276J, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawCircle(this.f22366y, this.f22367z, this.f22337A * this.f22354m, paint);
    }

    @Override // h5.AbstractC2686c
    public final void c(Context context) {
        this.f22347f.setAntiAlias(true);
        new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
    }
}
