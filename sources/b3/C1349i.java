package b3;

import A.B2;
import Eg.J;
import android.graphics.Bitmap;
import android.net.Uri;
import com.android.camera.log.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: b3.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1349i {
    public static Bitmap a(Bitmap bitmap, int i10, boolean z4) {
        l.f(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i11 = width * height;
        int[] iArr = new int[i11];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = iArr[i12];
            if ((((-16777216) & i13) >> 24) != 0) {
                if (!z4 && i13 == i10) {
                    return null;
                }
                iArr[i12] = i10;
            }
        }
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static Uri b(Bitmap bitmap, String str, String str2, String str3, boolean z4) {
        if (bitmap == null || str.length() == 0) {
            return null;
        }
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.WEBP_LOSSY;
        File file = new File(str, B2.g(z4 ? "temp" : B2.g(str2, "_", str3), ".", "webp"));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(compressFormat2, 100, fileOutputStream);
                fileOutputStream.flush();
                file.getAbsolutePath();
                J.b(fileOutputStream, null);
                return Uri.fromFile(file);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    J.b(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (FileNotFoundException e) {
            Log.e("WmFileUtil", "File not found: " + file.getAbsolutePath(), e);
            return null;
        } catch (Exception e2) {
            Log.e("WmFileUtil", "Failed to save image: " + file.getAbsolutePath(), e2);
            return null;
        }
    }
}
