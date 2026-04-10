package f6;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import com.android.camera.log.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends n {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Application f22026m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f22027n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f22028o;

    public k(Application application, int i10, int i11) {
        Objects.requireNonNull(application);
        this.f22026m = application;
        this.f22027n = i10;
        this.f22035h = false;
        this.f22028o = i11;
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
        BitmapFactory.Options options = new BitmapFactory.Options();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        options.inPreferredConfig = config;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.f22026m.getResources(), this.f22027n, options);
        int i10 = this.f22028o;
        if (i10 == 0) {
            return bitmapDecodeResource;
        }
        if (bitmapDecodeResource == null) {
            return null;
        }
        try {
            int width = bitmapDecodeResource.getWidth();
            int height = bitmapDecodeResource.getHeight();
            Bitmap.Config config2 = bitmapDecodeResource.getConfig();
            if (config2 != null) {
                config = config2;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
            kotlin.jvm.internal.l.b(bitmapCreateBitmap, "Bitmap.createBitmap(width, height, config)");
            Paint paint = new Paint();
            paint.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN));
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.setDensity(bitmapDecodeResource.getDensity());
            canvas.drawBitmap(bitmapDecodeResource, 0.0f, 0.0f, paint);
            if (!bitmapCreateBitmap.equals(bitmapDecodeResource)) {
                bitmapDecodeResource.recycle();
            }
            return bitmapCreateBitmap;
        } catch (Exception e) {
            Log.e("BitmapUtils", "tintColorBitmap: " + e.getMessage(), e);
            return bitmapDecodeResource;
        } catch (OutOfMemoryError e2) {
            Log.e("BitmapUtils", "tintColorBitmap: OutOfMemoryError", e2);
            return bitmapDecodeResource;
        }
    }
}
