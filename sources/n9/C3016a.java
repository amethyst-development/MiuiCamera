package n9;

import android.graphics.Bitmap;
import com.xiaomi.milab.filtersdk.CandySDK;

/* JADX INFO: renamed from: n9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3016a {
    public static Bitmap a(int i10, Bitmap srcImg) {
        kotlin.jvm.internal.l.f(srcImg, "srcImg");
        int iMax = Math.max(srcImg.getWidth(), srcImg.getHeight());
        float f10 = iMax > 100 ? 100 / iMax : 1.0f;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(srcImg, (int) (srcImg.getWidth() * f10), (int) (srcImg.getHeight() * f10), false);
        CandySDK candySDK = new CandySDK(5);
        candySDK.a("TiltBlurEffect;level=3");
        candySDK.i("TiltBlurEffect;;BlurRadius=4.0");
        candySDK.c(bitmapCreateScaledBitmap, null);
        candySDK.e();
        if (i10 == 1) {
            b(bitmapCreateScaledBitmap, 0.5f);
        } else if (i10 == 2) {
            b(bitmapCreateScaledBitmap, 0.0f);
        }
        Ag.a.l("BlurUtil", "processBitmap: cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return bitmapCreateScaledBitmap;
    }

    public static void b(Bitmap bitmap, float f10) {
        CandySDK candySDK = new CandySDK(5);
        candySDK.a("ChangeLuminance");
        long jCurrentTimeMillis = System.currentTimeMillis();
        candySDK.i("ChangeLuminance;ratio=-0.5;offset=" + f10);
        candySDK.c(bitmap, null);
        candySDK.e();
        Ag.a.l("BlurUtil", "processLuminance: cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
