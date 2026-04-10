package f6;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* JADX INFO: renamed from: f6.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2339d extends n {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Bitmap.Config f22007m = Bitmap.Config.ARGB_8888;

    public AbstractC2339d(int i10, int i11) {
        this.f22005c = i10;
        this.d = i11;
        this.f22035h = false;
    }

    @Override // f6.n
    public final void l(Bitmap bitmap) {
        if (AbstractC2337b.f22003f.get() != null) {
            return;
        }
        bitmap.recycle();
    }

    @Override // f6.n
    public final Bitmap m() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f22005c, this.d, this.f22007m);
        n(new Canvas(bitmapCreateBitmap), bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public abstract void n(Canvas canvas, Bitmap bitmap);
}
