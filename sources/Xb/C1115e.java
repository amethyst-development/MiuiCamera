package Xb;

import A.N2;
import We.k;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.util.Size;
import com.android.camera.log.Log;
import f8.C2346a;
import f8.C2347b;
import h8.InterfaceC2691b;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import m6.C2960b;

/* JADX INFO: renamed from: Xb.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1115e {
    public static final int a(Size size, int i10) {
        double width = size.getWidth();
        double height = size.getHeight();
        int i11 = 1;
        int iCeil = i10 < 0 ? 1 : (int) Math.ceil(Math.sqrt((width * height) / ((double) i10)));
        if (i10 < 0) {
            iCeil = 1;
        }
        if (iCeil > 8) {
            return ((iCeil + 7) / 8) * 8;
        }
        while (i11 < iCeil) {
            i11 <<= 1;
        }
        return i11;
    }

    public static final Bitmap b(ByteBuffer byteBuffer, int i10, int i11, ColorSpace colorSpace) {
        kotlin.jvm.internal.l.f(colorSpace, "colorSpace");
        if (byteBuffer == null || byteBuffer.remaining() <= 0 || i10 == 0 || i11 == 0) {
            return null;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888, true, colorSpace);
            kotlin.jvm.internal.l.b(bitmapCreateBitmap, "Bitmap.createBitmap(widt…ig, hasAlpha, colorSpace)");
            bitmapCreateBitmap.copyPixelsFromBuffer(byteBuffer);
            return bitmapCreateBitmap;
        } catch (Exception e) {
            Log.e("BitmapUtils", "createFromBytes: " + e.getMessage(), e);
            return null;
        } catch (OutOfMemoryError e2) {
            Log.e("BitmapUtils", "createFromBytes: OutOfMemoryError", e2);
            return null;
        }
    }

    public static final Bitmap c(Context context, String assertPath) {
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(assertPath, "assertPath");
        try {
            byte[] bArrJ = C1113c.j(context, assertPath);
            if (bArrJ != null) {
                return BitmapFactory.decodeByteArray(bArrJ, 0, bArrJ.length);
            }
        } catch (IOException unused) {
            Log.e("BitmapUtils", "get assert failed, path:".concat(assertPath), new Object[0]);
        }
        return null;
    }

    public static final Size d(Context context, int i10) {
        kotlin.jvm.internal.l.f(context, "context");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(context.getResources(), i10, options);
        return new Size(options.outWidth, options.outHeight);
    }

    public static final Size e(byte[] bmpBytes) {
        kotlin.jvm.internal.l.f(bmpBytes, "bmpBytes");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bmpBytes, 0, bmpBytes.length, options);
        return new Size(options.outWidth, options.outHeight);
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final byte[] f(int i10, Bitmap bitmap) {
        kotlin.jvm.internal.l.f(bitmap, "<this>");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, i10, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Eg.J.b(byteArrayOutputStream, null);
                kotlin.jvm.internal.l.c(byteArray);
                return byteArray;
            } finally {
            }
        } catch (IOException e) {
            Log.e("BitmapUtils", N2.g("getBytes: ", e.getMessage()), new Object[0]);
            return new byte[0];
        }
    }

    public static final Bitmap g(String bmpPath) {
        int iR;
        C2960b c2960bD;
        kotlin.jvm.internal.l.f(bmpPath, "bmpPath");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(bmpPath, options);
        Size size = new Size(options.outWidth, options.outHeight);
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = a(size, 640000);
        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(bmpPath, options2);
        C2347b c2347b = null;
        if (bitmapDecodeFile == null) {
            return null;
        }
        Charset charset = C2346a.f22044a;
        try {
            C2347b c2347b2 = new C2347b(bmpPath);
            InterfaceC2691b interfaceC2691b = C2346a.e;
            if (interfaceC2691b != null && (c2960bD = interfaceC2691b.d(c2347b2.d)) != null) {
                c2347b2.f22097i = c2960bD;
                c2960bD.e(bmpPath);
            }
            c2347b = c2347b2;
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (c2347b == null) {
            iR = 0;
            Log.e("BitmapUtils", "getRotateDegree: exif is null", new Object[0]);
        } else {
            iR = c2347b.r();
        }
        return h(iR, bitmapDecodeFile);
    }

    public static Bitmap h(int i10, Bitmap bitmap) {
        return i(bitmap, i10, 1.0f, false);
    }

    public static final Bitmap i(Bitmap bitmap, int i10, float f10, boolean z4) {
        return n(bitmap, i10, f10, false, false, z4, 28);
    }

    public static final void j(Bitmap bitmap, String filePath) {
        kotlin.jvm.internal.l.f(bitmap, "<this>");
        kotlin.jvm.internal.l.f(filePath, "filePath");
        l(bitmap, filePath, 0, null, 6);
    }

    public static final boolean k(Bitmap bitmap, String filePath) {
        kotlin.jvm.internal.l.f(filePath, "filePath");
        return l(bitmap, filePath, 90, null, 4);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static boolean l(Bitmap bitmap, String filePath, int i10, Bitmap.CompressFormat format, int i11) {
        Object objA;
        if ((i11 & 2) != 0) {
            i10 = 100;
        }
        if ((i11 & 4) != 0) {
            format = Bitmap.CompressFormat.JPEG;
        }
        kotlin.jvm.internal.l.f(bitmap, "<this>");
        kotlin.jvm.internal.l.f(filePath, "filePath");
        kotlin.jvm.internal.l.f(format, "format");
        try {
            File file = new File(filePath);
            t.k(file);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                boolean zCompress = bitmap.compress(format, i10, fileOutputStream);
                Eg.J.b(fileOutputStream, null);
                objA = Boolean.valueOf(zCompress);
            } finally {
            }
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        Throwable thA = We.k.a(objA);
        if (thA != null) {
            Log.e("BitmapUtils", N2.g("save: ", thA.getMessage()), new Object[0]);
        }
        Boolean bool = Boolean.FALSE;
        if (objA instanceof k.a) {
            objA = bool;
        }
        return ((Boolean) objA).booleanValue();
    }

    public static final void m(Bitmap bitmap, ColorSpace colorSpace) {
        if (bitmap != null) {
            try {
                if (kotlin.jvm.internal.l.a(bitmap.getColorSpace(), colorSpace)) {
                    return;
                }
                bitmap.setColorSpace(colorSpace);
            } catch (Exception e) {
                Log.w("BitmapUtils", "setColorSpace error: " + e.getMessage(), e);
            }
        }
    }

    public static Bitmap n(Bitmap bitmap, int i10, float f10, boolean z4, boolean z7, boolean z10, int i11) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            f10 = 1.0f;
        }
        if ((i11 & 4) != 0) {
            z4 = false;
        }
        if ((i11 & 8) != 0) {
            z7 = false;
        }
        if ((i11 & 32) != 0) {
            z10 = false;
        }
        if (bitmap == null) {
            return bitmap;
        }
        if (f10 == 1.0f && i10 == 0 && !z4 && !z7) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i10);
        float f11 = z4 ? (-1) * f10 : f10;
        if (z7) {
            f10 *= -1;
        }
        matrix.postScale(f11, f10);
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            kotlin.jvm.internal.l.e(bitmapCreateBitmap, "createBitmap(...)");
            if (!bitmapCreateBitmap.equals(bitmap) && z10) {
                bitmap.recycle();
            }
            return bitmapCreateBitmap;
        } catch (Exception e) {
            Log.e("BitmapUtils", "transform: " + e.getMessage(), e);
            return bitmap;
        } catch (OutOfMemoryError e2) {
            Log.e("BitmapUtils", "transform: OutOfMemoryError", e2);
            return bitmap;
        }
    }
}
