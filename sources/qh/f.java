package qh;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import bi.o;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static float f27776a;

    public static o a(@NonNull Context context, @NonNull View view, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        o oVar = new o(context);
        oVar.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.layout(0, 0, bitmap.getWidth(), bitmap.getHeight());
        frameLayout.setBackground(new BitmapDrawable(context.getResources(), bitmap));
        oVar.addView(frameLayout);
        return oVar;
    }

    public static Bitmap b(View view) {
        if (view == null || view.getContext() == null) {
            return null;
        }
        Context context = view.getContext();
        if (f27776a == 0.0f) {
            f27776a = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_floating_window_background_radius);
        }
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        Bitmap drawingCache = view.getDrawingCache();
        if (drawingCache == null) {
            return null;
        }
        float f10 = f27776a;
        int i10 = Qh.a.f8103a;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawingCache.getWidth(), drawingCache.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, drawingCache.getWidth(), drawingCache.getHeight());
        RectF rectF = new RectF(rect);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawRoundRect(rectF, f10, f10, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(drawingCache, rect, rectF, paint);
        view.destroyDrawingCache();
        view.setDrawingCacheEnabled(false);
        return bitmapCreateBitmap;
    }
}
