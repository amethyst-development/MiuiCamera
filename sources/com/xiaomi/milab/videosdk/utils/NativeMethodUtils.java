package com.xiaomi.milab.videosdk.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Log;
import com.faceunity.core.camera.FUCameraConstants;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.onetrack.util.ab;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class NativeMethodUtils {
    private static final String TAG = "NativeMethodUtils";

    private static void closeSilently(InputStream inputStream) {
        try {
            inputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:27:0x00b6 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x00b9 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:61:0x008a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011f A[Catch: all -> 0x00b2, Exception -> 0x00b6, TryCatch #1 {all -> 0x00b2, blocks: (B:23:0x00a0, B:45:0x00fc, B:47:0x0111, B:49:0x0117, B:51:0x011f, B:52:0x0123, B:55:0x014d, B:41:0x00d8, B:44:0x00ef), top: B:60:0x0005 }] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap decodeBitmap(String str) throws Throwable {
        InputStream inputStreamOpenInputStream;
        ?? StartsWith;
        BitmapFactory.Options options;
        InputStream inputStreamOpenInputStream2;
        Bitmap bitmapDecodeBitmap;
        Bitmap.Config config;
        Bitmap.Config config2;
        InputStream inputStream;
        ?? r22 = 0;
        r22 = 0;
        try {
            try {
                options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                if (str.startsWith("assets:/")) {
                    inputStreamOpenInputStream = XmsContext.getInstance().getContext().getAssets().open(str.substring(8));
                } else if (str.startsWith("content://") || str.startsWith("file://") || str.startsWith("android.resource://")) {
                    inputStreamOpenInputStream = IOUtils.openInputStream(XmsContext.getInstance().getContext(), Uri.parse(str));
                } else {
                    inputStreamOpenInputStream = new FileInputStream(str);
                }
            } catch (Throwable th2) {
                th = th2;
                r22 = "assets:/";
            }
        } catch (Exception e) {
            e = e;
            StartsWith = 0;
            inputStreamOpenInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpenInputStream = null;
        }
        try {
            decodeStream(inputStreamOpenInputStream, options);
            int i10 = options.outWidth;
            int i11 = options.outHeight;
            options.inSampleSize = Integer.highestOneBit(Math.max(Math.max(i11 / ScreenUtils.getScreenHeight(), i10 / ScreenUtils.getScreenWidth()), 1));
            options.inJustDecodeBounds = false;
            StartsWith = str.startsWith("assets:/");
            try {
                if (StartsWith != 0) {
                    String strSubstring = str.substring(8);
                    InputStream inputStreamOpen = XmsContext.getInstance().getContext().getAssets().open(strSubstring);
                    inputStreamOpenInputStream2 = XmsContext.getInstance().getContext().getAssets().open(strSubstring);
                    inputStream = inputStreamOpen;
                } else {
                    if (!str.startsWith("content://") && !str.startsWith("file://") && !str.startsWith("android.resource://")) {
                        FileInputStream fileInputStream = new FileInputStream(str);
                        inputStreamOpenInputStream = new FileInputStream(str);
                        StartsWith = fileInputStream;
                        bitmapDecodeBitmap = decodeBitmap(inputStreamOpenInputStream, options, exifOrientationToDegrees(new ExifInterface((InputStream) StartsWith).getAttributeInt("Orientation", 1)));
                        if (bitmapDecodeBitmap != null && !bitmapDecodeBitmap.isRecycled()) {
                            config = bitmapDecodeBitmap.getConfig();
                            config2 = Bitmap.Config.ARGB_8888;
                            if (config != config2) {
                                bitmapDecodeBitmap = bitmapDecodeBitmap.copy(config2, true);
                            }
                        }
                        Log.d(TAG, "decodeBitmap " + i10 + ab.b + i11 + "inSampleSize" + options.inSampleSize);
                        closeSilently(StartsWith);
                        closeSilently(inputStreamOpenInputStream);
                        return bitmapDecodeBitmap;
                    }
                    Uri uri = Uri.parse(str);
                    InputStream inputStreamOpenInputStream3 = IOUtils.openInputStream(XmsContext.getInstance().getContext(), uri);
                    inputStreamOpenInputStream2 = IOUtils.openInputStream(XmsContext.getInstance().getContext(), uri);
                    inputStream = inputStreamOpenInputStream3;
                }
                inputStreamOpenInputStream = inputStreamOpenInputStream2;
                StartsWith = inputStream;
                bitmapDecodeBitmap = decodeBitmap(inputStreamOpenInputStream, options, exifOrientationToDegrees(new ExifInterface((InputStream) StartsWith).getAttributeInt("Orientation", 1)));
                if (bitmapDecodeBitmap != null) {
                    config = bitmapDecodeBitmap.getConfig();
                    config2 = Bitmap.Config.ARGB_8888;
                    if (config != config2) {
                    }
                }
                Log.d(TAG, "decodeBitmap " + i10 + ab.b + i11 + "inSampleSize" + options.inSampleSize);
                closeSilently(StartsWith);
                closeSilently(inputStreamOpenInputStream);
                return bitmapDecodeBitmap;
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                closeSilently(StartsWith);
                closeSilently(inputStreamOpenInputStream);
                return null;
            }
        } catch (Exception e4) {
            e = e4;
            StartsWith = 0;
        } catch (Throwable th4) {
            th = th4;
            closeSilently(r22);
            closeSilently(inputStreamOpenInputStream);
            throw th;
        }
    }

    private static Bitmap decodeStream(InputStream inputStream, BitmapFactory.Options options) {
        try {
            return BitmapFactory.decodeStream(inputStream, null, options);
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static int exifOrientationToDegrees(int i10) {
        if (i10 == 3) {
            return 180;
        }
        if (i10 == 6) {
            return 90;
        }
        if (i10 != 8) {
            return 0;
        }
        return FUCameraConstants.FRONT_CAMERA_ORIENTATION;
    }

    public static Object getAssets() {
        return XmsContext.getInstance().getContext().getAssets();
    }

    public static void recyleBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    private static Bitmap decodeBitmap(InputStream inputStream, BitmapFactory.Options options, int i10) {
        return Bitmaps.setConfig(Bitmaps.joinExif(decodeStream(inputStream, options), i10, options));
    }
}
