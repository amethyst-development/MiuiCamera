package com.google.mlkit.vision.common.internal;

import A.C0644w3;
import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.InputImage;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class ImageUtils {
    private static final GmsLogger zza = new GmsLogger("MLKitImageUtils", "");
    private static final ImageUtils zzb = new ImageUtils();

    private ImageUtils() {
    }

    @NonNull
    @KeepForSdk
    public static ImageUtils getInstance() {
        return zzb;
    }

    @NonNull
    @KeepForSdk
    public IObjectWrapper getImageDataWrapper(@NonNull InputImage inputImage) throws MlKitException {
        int format = inputImage.getFormat();
        if (format == -1) {
            return ObjectWrapper.wrap((Bitmap) Preconditions.checkNotNull(inputImage.getBitmapInternal()));
        }
        if (format != 17) {
            if (format == 35) {
                return ObjectWrapper.wrap(inputImage.getMediaImage());
            }
            if (format != 842094169) {
                throw new MlKitException(C0644w3.i("Unsupported image format: ", inputImage.getFormat()), 3);
            }
        }
        return ObjectWrapper.wrap((ByteBuffer) Preconditions.checkNotNull(inputImage.getByteBuffer()));
    }

    @KeepForSdk
    public int getMobileVisionImageFormat(@NonNull InputImage inputImage) {
        return inputImage.getFormat();
    }

    @KeepForSdk
    public int getMobileVisionImageSize(@NonNull InputImage inputImage) {
        if (inputImage.getFormat() == -1) {
            return ((Bitmap) Preconditions.checkNotNull(inputImage.getBitmapInternal())).getAllocationByteCount();
        }
        if (inputImage.getFormat() == 17 || inputImage.getFormat() == 842094169) {
            return ((ByteBuffer) Preconditions.checkNotNull(inputImage.getByteBuffer())).limit();
        }
        if (inputImage.getFormat() != 35) {
            return 0;
        }
        return (((Image.Plane[]) Preconditions.checkNotNull(inputImage.getPlanes()))[0].getBuffer().limit() * 3) / 2;
    }

    @Nullable
    @KeepForSdk
    public Matrix getUprightRotationMatrix(int i10, int i11, int i12) {
        if (i12 == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((-i10) / 2.0f, (-i11) / 2.0f);
        matrix.postRotate(i12 * 90);
        int i13 = i12 % 2;
        int i14 = i13 != 0 ? i11 : i10;
        if (i13 == 0) {
            i10 = i11;
        }
        matrix.postTranslate(i14 / 2.0f, i10 / 2.0f);
        return matrix;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008b A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008f A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0096 A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a1 A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a5 A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ac A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap zza(@NonNull ContentResolver contentResolver, @NonNull Uri uri) throws IOException {
        ExifInterface exifInterface;
        Matrix matrix;
        Bitmap bitmapCreateBitmap;
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri);
            if (bitmap == null) {
                throw new IOException("The image Uri could not be resolved.");
            }
            int attributeInt = 0;
            if ("content".equals(uri.getScheme()) || "file".equals(uri.getScheme())) {
                try {
                    InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            exifInterface = new ExifInterface(inputStreamOpenInputStream);
                        } catch (Throwable th2) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (Throwable th3) {
                                try {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                } catch (Exception unused) {
                                }
                            }
                            throw th2;
                        }
                    } else {
                        exifInterface = null;
                    }
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e) {
                            e = e;
                            zza.e("MLKitImageUtils", "failed to open file to read rotation meta data: ".concat(String.valueOf(uri)), e);
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    exifInterface = null;
                    zza.e("MLKitImageUtils", "failed to open file to read rotation meta data: ".concat(String.valueOf(uri)), e);
                    if (exifInterface == null) {
                    }
                    Matrix matrix2 = new Matrix();
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    switch (attributeInt) {
                    }
                    return matrix == null ? bitmap : bitmap;
                }
                if (exifInterface == null) {
                    attributeInt = exifInterface.getAttributeInt("Orientation", 1);
                }
            }
            Matrix matrix22 = new Matrix();
            int width2 = bitmap.getWidth();
            int height2 = bitmap.getHeight();
            switch (attributeInt) {
                case 2:
                    matrix22 = new Matrix();
                    matrix22.postScale(-1.0f, 1.0f);
                    matrix = matrix22;
                    break;
                case 3:
                    matrix22.postRotate(180.0f);
                    matrix = matrix22;
                    break;
                case 4:
                    matrix22.postScale(1.0f, -1.0f);
                    matrix = matrix22;
                    break;
                case 5:
                    matrix22.postRotate(90.0f);
                    matrix22.postScale(-1.0f, 1.0f);
                    matrix = matrix22;
                    break;
                case 6:
                    matrix22.postRotate(90.0f);
                    matrix = matrix22;
                    break;
                case 7:
                    matrix22.postRotate(-90.0f);
                    matrix22.postScale(-1.0f, 1.0f);
                    matrix = matrix22;
                    break;
                case 8:
                    matrix22.postRotate(-90.0f);
                    matrix = matrix22;
                    break;
                default:
                    matrix = null;
                    break;
            }
            if (matrix == null && bitmap != (bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width2, height2, matrix, true))) {
                bitmap.recycle();
                return bitmapCreateBitmap;
            }
        } catch (FileNotFoundException e4) {
            zza.e("MLKitImageUtils", "Could not open file: ".concat(String.valueOf(uri)), e4);
            throw e4;
        }
    }
}
