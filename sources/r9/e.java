package r9;

import A.C0594m2;
import A.C0644w3;
import A.N;
import A.O;
import A.S;
import A.W;
import P5.C0996g;
import P5.C0998h;
import P9.B;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ImageFormat;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.hardware.HardwareBuffer;
import android.media.Image;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import com.xiaomi.camera.mivi.pool.ImagePool;
import com.xiaomi.gl.texture.CameraNativeTool;
import com.xiaomi.gl.texture.Jpeg;
import com.xiaomi.libyuv.YuvUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.Objects;
import ka.C2844b;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f27879a = MIVISDKConfig.getInstance().getContext().getExternalFilesDir("dump_files").getAbsolutePath();
    public static final boolean b = Wb.f.c("camera_save_early_pic", false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f27880c = Wb.f.c("camera_save_result_image", false);
    public static final boolean d = Wb.f.c("camera_save_algo_done", false);
    public static final boolean e = Wb.f.c("camera_save_filter_done", false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f27881f = Wb.f.c("camera_save_filter_processor_done", false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f27882g = Wb.f.c("camera_save_saliency_check", false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f27883h = Wb.f.c("camera_save_doc_origin_image", false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f27884i = Wb.f.c("camera_save_image_for_gallery", false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Boolean f27885j;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(@NonNull Bitmap bitmap, String str) {
        boolean z4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z7 = true;
        for (int i10 = 0; i10 < 10; i10++) {
            float[] components = bitmap.getColor((int) (Math.random() * ((double) bitmap.getWidth())), (int) (Math.random() * ((double) bitmap.getHeight()))).getComponents();
            if ("black".equals(str)) {
                z4 = components[0] == 0.0f && components[1] == 0.0f && components[2] == 0.0f;
            } else if ("green".equals(str)) {
                if (components[0] != 0.0f || components[1] <= 0.0f || components[2] != 0.0f) {
                }
            }
            z7 &= z4;
        }
        Log.d("ImageUtil", C0594m2.d(jCurrentTimeMillis, N.j("ImageUtil", "checkPureColorImage: pureColorType: " + str + ",isPureColorImage: " + z7, new Object[0], "checkPureColorImage: consumed:")), new Object[0]);
        return z7;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010d A[Catch: Exception | OutOfMemoryError -> 0x00b8, TryCatch #0 {Exception | OutOfMemoryError -> 0x00b8, blocks: (B:35:0x0086, B:40:0x00bd, B:42:0x00eb, B:44:0x00f1, B:46:0x00f5, B:48:0x0102, B:50:0x0117, B:49:0x010d, B:52:0x011e), top: B:58:0x007f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap b(Bitmap bitmap, boolean z4, float f10, boolean z7, boolean z10, boolean z11) {
        int iMin;
        int i10;
        if (!z4 && !z7 && !z10) {
            Log.w("ImageUtil", "cropBitmap: no effect!", new Object[0]);
            return bitmap;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            Log.w("ImageUtil", "cropBitmap: bitmap is invalid!", new Object[0]);
            return null;
        }
        Matrix matrix = new Matrix();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (z4) {
            if (C3294f.f28108n && C3294f.z()) {
                boolean z12 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (!C3593b.T() || z11) {
                }
            } else {
                int i11 = (f10 == 90.0f || f10 == 270.0f) ? 1 : -1;
                matrix.postScale(i11 * 1.0f, (-1) * i11 * 1.0f, width / 2.0f, height / 2.0f);
            }
        }
        if (z7) {
            iMin = Math.min(width, height);
            matrix.postTranslate((iMin - width) / 2.0f, (iMin - height) / 2.0f);
            i10 = iMin;
        } else {
            iMin = width;
            i10 = height;
        }
        try {
            if (z10 && z11) {
                int i12 = (int) (width / 2.39f);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                Paint paint = new Paint();
                paint.setColor(ViewCompat.MEASURED_STATE_MASK);
                paint.setAntiAlias(true);
                paint.setFilterBitmap(true);
                canvas.clipRect(0, (height - i12) / 2, iMin, (height + i12) / 2);
                canvas.drawBitmap(bitmap, matrix, paint);
                bitmap.recycle();
                return bitmapCreateBitmap;
            }
            if (!z10) {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMin, i10, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                canvas2.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                Paint paint2 = new Paint();
                paint2.setAntiAlias(true);
                paint2.setFilterBitmap(true);
                canvas2.drawBitmap(bitmap, matrix, paint2);
                bitmap.recycle();
                return bitmapCreateBitmap2;
            }
            int iMax = (int) (Math.max(iMin, i10) / 2.39f);
            Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas3 = new Canvas(bitmapCreateBitmap3);
            canvas3.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            Paint paint3 = new Paint();
            paint3.setColor(ViewCompat.MEASURED_STATE_MASK);
            paint3.setAntiAlias(true);
            paint3.setFilterBitmap(true);
            if (!C3299k.g() && C3294f.z() && C3294f.f28108n) {
                boolean z13 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.T()) {
                    canvas3.clipRect(0, (height - iMax) / 2, width, (height + iMax) / 2);
                }
            } else {
                canvas3.clipRect((width - iMax) / 2, 0, (width + iMax) / 2, i10);
            }
            canvas3.drawBitmap(bitmap, matrix, paint3);
            bitmap.recycle();
            return bitmapCreateBitmap3;
        } catch (Exception | OutOfMemoryError e2) {
            Log.w("ImageUtil", "Failed to adjust bitmap", e2);
            return bitmap;
        }
    }

    @JacocoForceIgnore
    public static void c(Image image, String str) {
        d(image, image.getTimestamp() + "", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x01e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01f1  */
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(Image image, String str, String str2) {
        Throwable th2;
        ByteBuffer buffer;
        ByteBuffer buffer2;
        int width;
        int rowStride;
        FileOutputStream fileOutputStream;
        int i10;
        int i11;
        boolean z4;
        Throwable th3;
        FileOutputStream fileOutputStream2;
        String str3;
        String str4;
        int width2;
        int height;
        int rowStride2;
        int rowStride3;
        Log.d("ImageUtil", "dumpImage: E", new Object[0]);
        int format = image.getFormat();
        FileOutputStream fileOutputStream3 = null;
        if (format == 17) {
            try {
                try {
                    buffer = image.getPlanes()[0].getBuffer();
                    buffer2 = image.getPlanes()[2].getBuffer();
                    width = image.getWidth();
                    int height2 = image.getHeight();
                    rowStride = image.getPlanes()[0].getRowStride();
                    fileOutputStream = new FileOutputStream(String.format(Locale.ENGLISH, "%s/%s_stride%d_width%d_height%d_f%x%s.yuv", f27879a, str, Integer.valueOf(rowStride), Integer.valueOf(width), Integer.valueOf(height2), Integer.valueOf(image.getFormat()), str2 == null ? "" : "_".concat(str2)), true);
                    i10 = height2 * rowStride;
                    i11 = i10 >> 1;
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                int iLimit = buffer.limit();
                int iLimit2 = buffer2.limit();
                buffer.rewind();
                buffer2.rewind();
                Log.d("ImageUtil", "dumpImage: size=" + image.getWidth() + "x" + image.getHeight() + " stride=" + image.getPlanes()[2].getRowStride(), new Object[0]);
                int i12 = i11 + i10;
                byte[] bArr = new byte[i12];
                buffer.rewind();
                buffer2.rewind();
                buffer.get(bArr, 0, iLimit);
                buffer2.get(bArr, i10, iLimit2);
                int i13 = rowStride - width;
                bArr[(i12 - 1) - i13] = bArr[(i12 - 3) - i13];
                fileOutputStream.write(bArr);
                buffer.rewind();
                buffer2.rewind();
                fileOutputStream.flush();
                try {
                    fileOutputStream.close();
                } catch (IOException e4) {
                    Log.e("ImageUtil", "Failed to flush/close stream", e4);
                }
                z4 = true;
            } catch (Exception e7) {
                e = e7;
                fileOutputStream3 = fileOutputStream;
                Log.e("ImageUtil", "Failed to write image", e);
                if (fileOutputStream3 != null) {
                    try {
                        fileOutputStream3.close();
                    } catch (IOException e10) {
                        Log.e("ImageUtil", "Failed to flush/close stream", e10);
                    }
                }
                z4 = false;
            } catch (Throwable th5) {
                th2 = th5;
                fileOutputStream3 = fileOutputStream;
                if (fileOutputStream3 == null) {
                    throw th2;
                }
                try {
                    fileOutputStream3.close();
                    throw th2;
                } catch (IOException e11) {
                    Log.e("ImageUtil", "Failed to flush/close stream", e11);
                    throw th2;
                }
            }
        } else if (format != 32) {
            if (format != 35) {
                if (format == 842094169) {
                    try {
                        try {
                            width2 = image.getWidth();
                            height = image.getHeight();
                            rowStride2 = image.getPlanes()[0].getRowStride();
                            rowStride3 = image.getPlanes()[1].getRowStride();
                            str4 = "Failed to write image";
                        } catch (Exception e12) {
                            e = e12;
                            str4 = "Failed to write image";
                        }
                        try {
                            int rowStride4 = image.getPlanes()[2].getRowStride();
                            try {
                                Log.d("ImageUtil", "dumpImage: size=" + width2 + "x" + height + " rowStride=[" + rowStride2 + " " + rowStride3 + " " + rowStride4 + "] pixelStride=" + image.getPlanes()[0].getPixelStride() + " " + image.getPlanes()[1].getPixelStride() + " " + image.getPlanes()[2].getPixelStride(), new Object[0]);
                                String str5 = String.format(Locale.ENGLISH, "%s/%s_stride%d_width%d_height%d_f%x%s.yuv", f27879a, str, Integer.valueOf(rowStride2), Integer.valueOf(width2), Integer.valueOf(height), Integer.valueOf(image.getFormat()), str2 == null ? "" : "_".concat(str2));
                                Log.v("ImageUtil", "dumpImage: fileName=".concat(str5));
                                FileOutputStream fileOutputStream4 = new FileOutputStream(str5, true);
                                try {
                                    ByteBuffer buffer3 = image.getPlanes()[0].getBuffer();
                                    ByteBuffer buffer4 = image.getPlanes()[1].getBuffer();
                                    ByteBuffer buffer5 = image.getPlanes()[2].getBuffer();
                                    int i14 = rowStride2 * height;
                                    int i15 = (rowStride3 * height) >> 1;
                                    int i16 = (rowStride4 * height) >> 1;
                                    int iLimit3 = buffer3.limit();
                                    int iLimit4 = buffer4.limit();
                                    int iLimit5 = buffer5.limit();
                                    Log.d("ImageUtil", "dumpImage: ysize=" + i14 + " usize=" + i15 + " vsize=" + i16, new Object[0]);
                                    Log.d("ImageUtil", "dumpImage: yBufferSize=" + iLimit3 + " uBufferSize=" + iLimit4 + " vBufferSize=" + iLimit5, new Object[0]);
                                    int i17 = i15 + i14;
                                    byte[] bArr2 = new byte[i16 + i17];
                                    buffer3.rewind();
                                    buffer4.rewind();
                                    buffer5.rewind();
                                    buffer3.get(bArr2, 0, iLimit3);
                                    buffer4.get(bArr2, i14, iLimit4);
                                    buffer5.get(bArr2, i17, iLimit5);
                                    fileOutputStream4.write(bArr2);
                                    buffer3.rewind();
                                    buffer4.rewind();
                                    buffer5.rewind();
                                    fileOutputStream4.flush();
                                    try {
                                        fileOutputStream4.close();
                                    } catch (IOException e13) {
                                        Log.e("ImageUtil", "Failed to flush/close stream", e13);
                                    }
                                    z4 = true;
                                } catch (Exception e14) {
                                    e = e14;
                                    str3 = "Failed to flush/close stream";
                                    fileOutputStream3 = fileOutputStream4;
                                    try {
                                        Log.e("ImageUtil", str4, e);
                                        if (fileOutputStream3 != null) {
                                        }
                                        z4 = false;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        Throwable th7 = th;
                                        if (fileOutputStream3 != null) {
                                            throw th7;
                                        }
                                        try {
                                            fileOutputStream3.close();
                                            throw th7;
                                        } catch (IOException e15) {
                                            Log.e("ImageUtil", str3, e15);
                                            throw th7;
                                        }
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    str3 = "Failed to flush/close stream";
                                    fileOutputStream3 = fileOutputStream4;
                                    Throwable th72 = th;
                                    if (fileOutputStream3 != null) {
                                    }
                                }
                            } catch (Exception e16) {
                                e = e16;
                                str3 = "Failed to flush/close stream";
                            } catch (Throwable th9) {
                                th = th9;
                                str3 = "Failed to flush/close stream";
                            }
                        } catch (Exception e17) {
                            e = e17;
                            str3 = "Failed to flush/close stream";
                            Log.e("ImageUtil", str4, e);
                            if (fileOutputStream3 != null) {
                                try {
                                    fileOutputStream3.close();
                                } catch (IOException e18) {
                                    Log.e("ImageUtil", str3, e18);
                                }
                            }
                            z4 = false;
                            Log.d("ImageUtil", "dumpImage: X", new Object[0]);
                            return z4;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        str3 = "Failed to flush/close stream";
                    }
                }
            }
            z4 = false;
        } else {
            try {
                try {
                    int width3 = image.getWidth();
                    int height3 = image.getHeight();
                    Log.d("ImageUtil", "dumpImage: size=" + width3 + "x" + height3, new Object[0]);
                    int rowStride5 = image.getPlanes()[0].getRowStride();
                    Image.Plane[] planes = image.getPlanes();
                    for (int i18 = 0; i18 < planes.length; i18++) {
                        Log.d("ImageUtil", "dumpImage: planes[" + i18 + "]=" + planes[i18].getRowStride() + "|" + planes[i18].getPixelStride(), new Object[0]);
                    }
                    String str6 = String.format(Locale.ENGLISH, "%s/%s_stride%d_width%d_height%d_f%x%s.raw", f27879a, str, Integer.valueOf(rowStride5), Integer.valueOf(width3), Integer.valueOf(height3), Integer.valueOf(image.getFormat()), str2 == null ? "" : "_" + str2);
                    Log.v("ImageUtil", "dumpImage: fileName=" + str6);
                    fileOutputStream2 = new FileOutputStream(str6, true);
                } catch (Throwable th11) {
                    th3 = th11;
                }
            } catch (Exception e19) {
                e = e19;
            }
            try {
                ByteBuffer buffer6 = image.getPlanes()[0].getBuffer();
                int iLimit6 = buffer6.limit();
                byte[] bArr3 = new byte[iLimit6];
                buffer6.get(bArr3, 0, iLimit6);
                fileOutputStream2.write(bArr3);
                buffer6.rewind();
                fileOutputStream2.flush();
                try {
                    fileOutputStream2.close();
                } catch (IOException e20) {
                    Log.e("ImageUtil", "Failed to flush/close stream", e20);
                }
                z4 = true;
            } catch (Exception e21) {
                e = e21;
                fileOutputStream3 = fileOutputStream2;
                Log.e("ImageUtil", "Failed to write image", e);
                if (fileOutputStream3 != null) {
                    try {
                        fileOutputStream3.close();
                    } catch (IOException e22) {
                        Log.e("ImageUtil", "Failed to flush/close stream", e22);
                    }
                }
                z4 = false;
            } catch (Throwable th12) {
                th3 = th12;
                fileOutputStream3 = fileOutputStream2;
                if (fileOutputStream3 == null) {
                    throw th3;
                }
                try {
                    fileOutputStream3.close();
                    throw th3;
                } catch (IOException e23) {
                    Log.e("ImageUtil", "Failed to flush/close stream", e23);
                    throw th3;
                }
            }
        }
        Log.d("ImageUtil", "dumpImage: X", new Object[0]);
        return z4;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMIVI2", type = 0)
    public static byte[] e(Image image) {
        byte[] bArr;
        char c6;
        int i10;
        boolean zJ = j();
        Log.d("ImageUtil", O.b("encodeEarlyImageToJpeg: isNV21 = ", zJ), new Object[0]);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.J3()) {
            zJ = false;
        }
        char c10 = zJ ? (char) 2 : (char) 1;
        if (c10 == 1 || c10 == 2) {
            try {
                Image.Plane[] planes = image.getPlanes();
                int width = image.getWidth();
                int height = image.getHeight();
                bArr = new byte[((width * height) * ImageFormat.getBitsPerPixel(35)) / 8];
                try {
                    int i11 = height / 2;
                    int i12 = 0;
                    int i13 = 0;
                    int i14 = 0;
                    while (i12 < planes.length) {
                        int pixelStride = planes[i12].getPixelStride();
                        int rowStride = planes[i12].getRowStride();
                        ByteBuffer buffer = planes[i12].getBuffer();
                        int iCapacity = buffer.capacity();
                        StringBuilder sb2 = new StringBuilder();
                        Image.Plane[] planeArr = planes;
                        sb2.append("===");
                        sb2.append(iCapacity);
                        sb2.append(", pixelsStride: ");
                        sb2.append(pixelStride);
                        sb2.append(", rowStride: ");
                        sb2.append(rowStride);
                        Log.d("malloc_buffer", sb2.toString(), new Object[0]);
                        byte[] bArr2 = new byte[iCapacity];
                        buffer.get(bArr2);
                        if (i12 == 0) {
                            int i15 = 0;
                            for (int i16 = 0; i16 < height; i16++) {
                                System.arraycopy(bArr2, i15, bArr, i13, width);
                                i15 += rowStride;
                                i13 += width;
                            }
                            c6 = 2;
                        } else {
                            if (i12 == 1) {
                                if (c10 == 2) {
                                    int i17 = width - 1;
                                    int i18 = i13 + 1;
                                    int i19 = 0;
                                    for (int i20 = 0; i20 < i11; i20++) {
                                        System.arraycopy(bArr2, i19, bArr, i18, i17);
                                        i19 += rowStride;
                                        i18 += width;
                                    }
                                    i14 = i13;
                                    i13 = i18;
                                    i10 = 1;
                                    c6 = 2;
                                } else {
                                    int i21 = width - 1;
                                    int i22 = i13;
                                    int i23 = 0;
                                    for (int i24 = 0; i24 < i11; i24++) {
                                        System.arraycopy(bArr2, i23, bArr, i22, i21);
                                        i23 += rowStride;
                                        i22 += width;
                                    }
                                    i10 = 1;
                                    c6 = 2;
                                    int i25 = i22;
                                    i14 = i13;
                                    i13 = i25;
                                }
                            } else if (i12 != 2) {
                                c6 = 2;
                            } else if (c10 == 2) {
                                int i26 = i14;
                                int i27 = 0;
                                for (int i28 = 0; i28 < i11; i28++) {
                                    bArr[i26] = bArr2[i27];
                                    i27 += rowStride;
                                    i26 += width;
                                }
                                i10 = 1;
                                c6 = 2;
                            } else {
                                i10 = 1;
                                c6 = 2;
                                int i29 = (width - 1) + i14;
                                int i30 = width - 2;
                                for (int i31 = 0; i31 < i11; i31++) {
                                    bArr[i29] = bArr2[i30];
                                    i30 += rowStride;
                                    i29 += width;
                                }
                            }
                            i12 += i10;
                            planes = planeArr;
                        }
                        i10 = 1;
                        i12 += i10;
                        planes = planeArr;
                    }
                } catch (Exception e2) {
                    e = e2;
                    Log.w("ImageUtil", e);
                }
            } catch (Exception e4) {
                e = e4;
                bArr = null;
            }
        } else {
            Log.w("ImageUtil", "type must be YUV420SPNV12 or YUV420SPNV21", new Object[0]);
            bArr = null;
        }
        StringBuilder sb3 = new StringBuilder("encodeEarlyImageToJpeg: data.length = ");
        sb3.append(bArr != null ? bArr.length : 0);
        Log.d("ImageUtil", sb3.toString(), new Object[0]);
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        return Jpeg.a(bArr, image.getWidth(), image.getHeight(), 80);
    }

    @JacocoForceIgnore
    public static byte[] f(byte[] bArr, int i10, int i11, int i12) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                new YuvImage(bArr, 17, i10, i11, null).compressToJpeg(new Rect(0, 0, i10, i11), i12, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } finally {
            }
        } catch (Exception e2) {
            Log.w("ImageUtil", S.h(e2, new StringBuilder("encodeNv21 error, ")), new Object[0]);
            return null;
        }
    }

    @Nullable
    @JacocoIgnore(ignore = false, key = "isSupportThemeCV", type = 0)
    public static byte[] g(Image image, boolean z4) {
        boolean zIsNv21;
        if (!(image != null)) {
            throw new IllegalArgumentException("image can not be null");
        }
        if (!(35 == image.getFormat())) {
            throw new IllegalArgumentException("image format must be YUV_420_888");
        }
        int width = image.getWidth();
        int height = image.getHeight();
        C2844b c2844b = C2844b.a.f23291a;
        byte[] bArrB = c2844b.b((ImageFormat.getBitsPerPixel(35) * (width * height)) / 8);
        HardwareBuffer hardwareBuffer = image.getHardwareBuffer();
        if (hardwareBuffer != null) {
            zIsNv21 = CameraNativeTool.isNv21(hardwareBuffer);
        } else {
            Log.w("ImageUtil", O.b("HardwareBuffer is null, fallback to isNv21=", z4), new Object[0]);
            zIsNv21 = z4;
        }
        int iImageToI420 = YuvUtils.ImageToI420(image, bArrB, width, height, zIsNv21, zIsNv21 != z4);
        if (iImageToI420 == 0) {
            return bArrB;
        }
        Log.e("ImageUtil", C0644w3.i("ImageToI420 failed, error=", iImageToI420), new Object[0]);
        c2844b.c(bArrB);
        return null;
    }

    public static byte[] h(Image image) {
        Image.Plane[] planes = image.getPlanes();
        if (planes.length <= 0) {
            return null;
        }
        ByteBuffer buffer = planes[0].getBuffer();
        byte[] bArr = new byte[buffer.remaining()];
        buffer.get(bArr);
        return bArr;
    }

    @JacocoForceIgnore
    public static boolean i() {
        try {
            if (f27885j == null) {
                f27885j = Boolean.valueOf(new File(f27879a).exists());
            }
        } catch (Exception e2) {
            Log.w("ImageUtil", e2);
        }
        return f27885j.booleanValue();
    }

    public static boolean j() {
        int iM0;
        if (C3594c.f29863i) {
            return true;
        }
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP != null) {
            iM0 = C0998h.m0(c0996gP);
            Log.d("ImageUtil", C0644w3.i("isFormatNV21 = ", iM0), new Object[0]);
        } else {
            iM0 = -1;
        }
        return 2 == iM0;
    }

    public static Image k(ImagePool imagePool, Image image, int i10, boolean z4) {
        if (i10 < 0) {
            i10 = 0;
        }
        ImagePool.ImageFormat imageQueueKey = ImagePool.toImageQueueKey(image);
        if (z4 && imagePool.isImageQueueFull(imageQueueKey, i10)) {
            Log.w("ImageUtil", "queueImageToPool: wait E", new Object[0]);
            imagePool.waitIfImageQueueFull(imageQueueKey, i10, 0);
            Log.w("ImageUtil", "queueImageToPool: wait X", new Object[0]);
        }
        long timestamp = image.getTimestamp();
        imagePool.queueImage(image);
        Image image2 = B.f() >= 2212130 ? imagePool.getImage(imageQueueKey, timestamp) : imagePool.getImage(timestamp);
        imagePool.holdImage(image2);
        return image2;
    }

    public static Image l(com.xiaomi.camera.mivi.pool.ImagePool imagePool, Image image, int i10, int i11, boolean z4) {
        if (i11 < 0) {
            i11 = 0;
        }
        ImagePool.ImageFormat imageQueueKey = com.xiaomi.camera.mivi.pool.ImagePool.toImageQueueKey(image, i10);
        if (z4 && imagePool.isImageQueueFull(imageQueueKey, i11)) {
            Log.w("ImageUtil", "queueImageToPool: wait E", new Object[0]);
            imagePool.waitIfImageQueueFull(imageQueueKey, i11, 0);
            Log.w("ImageUtil", "queueImageToPool: wait X", new Object[0]);
        }
        long timestamp = image.getTimestamp();
        imagePool.queueImage(image, imageQueueKey);
        Image image2 = imagePool.getImage(imageQueueKey, timestamp);
        imagePool.holdImage(image2, imageQueueKey);
        return image2;
    }

    @JacocoForceIgnore
    public static void m(String str, byte[] bArr) {
        Objects.requireNonNull(str, "The target filepath must not be null");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f27879a);
        String strH = W.h(sb2, File.separator, str);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(strH);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
                Log.d("ImageUtil", "successfully write blob into file: " + strH, new Object[0]);
                fileOutputStream.close();
            } finally {
            }
        } catch (Exception e2) {
            Log.w("ImageUtil", S.h(e2, new StringBuilder("failed to write blob into file: ")), new Object[0]);
        }
    }
}
