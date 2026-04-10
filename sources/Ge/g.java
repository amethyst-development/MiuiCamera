package Ge;

import A.X;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.android.camera.log.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;

/* JADX INFO: loaded from: classes6.dex */
public final class g {
    public static Bitmap a(String str) {
        Bitmap bitmapDecodeStream = null;
        try {
            InputStream inputStreamNewInputStream = Files.newInputStream(Paths.get(str, new String[0]), new OpenOption[0]);
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamNewInputStream);
                if (inputStreamNewInputStream != null) {
                    inputStreamNewInputStream.close();
                }
            } finally {
            }
        } catch (IOException e) {
            Log.e("GLImageUtil", X.h(e, new StringBuilder("getImageFromPath: ")), new Object[0]);
        }
        return bitmapDecodeStream;
    }

    public static Bitmap b(Context context, String str) {
        int identifier = context.getResources().getIdentifier(str, "raw", context.getPackageName());
        Bitmap bitmapDecodeStream = null;
        if (identifier <= 0) {
            return null;
        }
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(identifier);
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenRawResource);
                if (inputStreamOpenRawResource != null) {
                    inputStreamOpenRawResource.close();
                }
            } finally {
            }
        } catch (Resources.NotFoundException e) {
            Log.e("GLImageUtil", "Resource not found despite valid ID: " + e.getMessage(), new Object[0]);
        } catch (IOException e2) {
            Log.e("GLImageUtil", X.h(e2, new StringBuilder("getImageFromRawFile: ")), new Object[0]);
        }
        return bitmapDecodeStream;
    }
}
