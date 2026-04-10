package com.faceunity.toolbox.media;

import A.C0542c0;
import A.W;
import A3.H2;
import K2.j;
import We.p;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.media.Image;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import androidx.work.Data;
import com.faceunity.core.camera.FUCameraConstants;
import com.faceunity.toolbox.file.FUFileConstants;
import com.faceunity.toolbox.file.FUFileUtils;
import com.faceunity.toolbox.utils.FUDateUtils;
import com.xiaomi.idm.api.IDMServer;
import com.xiaomi.onetrack.api.al;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ!\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u0019\u0010\u001dJ)\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u0019\u0010 J\u001f\u0010\"\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0006H\u0007¢\u0006\u0004\b'\u0010(J\u001f\u0010-\u001a\u00020,2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u001bH\u0007¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020,2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u001bH\u0007¢\u0006\u0004\b/\u0010.J'\u00103\u001a\u00020\f2\u0006\u00100\u001a\u00020$2\u0006\u00101\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\u001bH\u0007¢\u0006\u0004\b3\u00104J!\u00108\u001a\u00020,2\u0006\u00106\u001a\u0002052\b\u00107\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0004\b8\u00109J/\u0010=\u001a\u00020,2\u0006\u0010:\u001a\u00020$2\u0006\u0010<\u001a\u00020;2\u0006\u00101\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\u001bH\u0007¢\u0006\u0004\b=\u0010>J1\u0010B\u001a\u00020$2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010?\u001a\u00020\u001b2\u0006\u0010@\u001a\u00020\u001b2\b\b\u0002\u0010A\u001a\u00020\u0011H\u0007¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010G¨\u0006K"}, d2 = {"Lcom/faceunity/toolbox/media/FUMediaUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "dirName", "Ljava/io/File;", "getCacheVideoFile", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "getCachePhotoFile", "Landroid/graphics/Bitmap;", "bitmap", "addBitmapToAlbum", "(Landroid/content/Context;Landroid/graphics/Bitmap;)Ljava/lang/String;", "targetFilePath", "", "isJpeg", "addBitmapToExternal", "(Ljava/lang/String;Landroid/graphics/Bitmap;Z)Z", "videoFile", "addVideoToAlbum", "(Landroid/content/Context;Ljava/io/File;)Ljava/lang/String;", al.f19770I, "loadBitmap", "(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Bitmap;", "", "smallestSide", "(Ljava/lang/String;I)Landroid/graphics/Bitmap;", "screenWidth", "screenHeight", "(Ljava/lang/String;II)Landroid/graphics/Bitmap;", "orientation", "rotateBitmap", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "", "readRgbaByteFromBitmap", "(Landroid/graphics/Bitmap;)[B", "getBitmapOrientation", "(Ljava/lang/String;)I", "Landroid/app/Activity;", IDMServer.PERSIST_TYPE_ACTIVITY, "requestCode", "LWe/s;", "pickImageFile", "(Landroid/app/Activity;I)V", "pickVideoFile", "buffer", "width", "height", "changeBytesToBitmap", "([BII)Landroid/graphics/Bitmap;", "Landroid/media/Image;", "image", "byteArray", "changeYUV420ToNV21", "(Landroid/media/Image;[B)V", "yuv420sp", "", "argb", "changeYUV420SPToNV21", "([B[III)V", "inputWidth", "inputHeight", "needRecycle", "readNV21FromBitmap", "(Landroid/graphics/Bitmap;IIZ)[B", "compressBitmap", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "getCurrentVideoFileName", "()Ljava/lang/String;", "currentVideoFileName", "getCurrentPhotoFileName", "currentPhotoFileName", "lib_toolbox_release"}, k = 1, mv = {1, 4, 0})
public final class FUMediaUtils {
    public static final FUMediaUtils INSTANCE = new FUMediaUtils();

    private FUMediaUtils() {
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String addBitmapToAlbum(Context context, Bitmap bitmap) throws Throwable {
        FileOutputStream fileOutputStream;
        l.g(context, "context");
        l.g(bitmap, "bitmap");
        FUFileUtils.createFileDir(FUFileConstants.DCIM_CUSTOM_DIR);
        File file = new File(FUFileConstants.DCIM_CUSTOM_DIR);
        String currentPhotoFileName = INSTANCE.getCurrentPhotoFileName();
        File file2 = file.exists() ? new File(W.h(new StringBuilder(), FUFileConstants.DCIM_CUSTOM_DIR, currentPhotoFileName)) : new File(W.h(new StringBuilder(), FUFileConstants.DCIM_PHOTO_DIR, currentPhotoFileName));
        if (file2.exists()) {
            file2.delete();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file2);
            try {
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    fileOutputStream.flush();
                    try {
                        fileOutputStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file2)));
                    return file2.getAbsolutePath();
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e10) {
            e = e10;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (fileOutputStream2 != null) {
            }
            throw th;
        }
    }

    public static final boolean addBitmapToExternal(String targetFilePath, Bitmap bitmap, boolean isJpeg) throws Throwable {
        FileOutputStream fileOutputStream;
        l.g(targetFilePath, "targetFilePath");
        l.g(bitmap, "bitmap");
        boolean z4 = true;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(FUFileUtils.getExternalFile(targetFilePath, true));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            bitmap.compress(isJpeg ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            try {
                fileOutputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } catch (IOException e4) {
            e = e4;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            z4 = false;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            throw th;
        }
        return z4;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x0078 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.BufferedInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String addVideoToAlbum(Context context, File videoFile) throws Throwable {
        File file;
        ?? bufferedInputStream;
        ?? r82;
        BufferedOutputStream bufferedOutputStream;
        ?? r22;
        l.g(context, "context");
        l.g(videoFile, "videoFile");
        FUFileUtils.createFileDir(FUFileConstants.DCIM_CUSTOM_DIR);
        File file2 = new File(FUFileConstants.DCIM_CUSTOM_DIR);
        String currentPhotoFileName = INSTANCE.getCurrentPhotoFileName();
        if (file2.exists()) {
            StringBuilder sb2 = new StringBuilder();
            file = new File(W.h(sb2, FUFileConstants.DCIM_CUSTOM_DIR, currentPhotoFileName));
            bufferedInputStream = sb2;
        } else {
            StringBuilder sb3 = new StringBuilder();
            file = new File(W.h(sb3, FUFileConstants.DCIM_VIDEO_DIR, currentPhotoFileName));
            bufferedInputStream = sb3;
        }
        if (file.exists()) {
            file.delete();
        }
        ?? r12 = 0;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(videoFile));
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    byte[] bArr = new byte[Data.MAX_DATA_BYTES];
                    A a10 = new A();
                    while (true) {
                        int i10 = bufferedInputStream.read(bArr);
                        a10.f23408a = i10;
                        if (i10 == -1) {
                            break;
                        }
                        bufferedOutputStream.write(bArr, 0, i10);
                    }
                    bufferedOutputStream.flush();
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
                    return file.getAbsolutePath();
                } catch (IOException e4) {
                    e = e4;
                    r22 = bufferedInputStream;
                    e.printStackTrace();
                    if (r22 != 0) {
                        try {
                            r22.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (IOException e11) {
                e = e11;
                bufferedOutputStream = null;
                r22 = bufferedInputStream;
            } catch (Throwable th3) {
                th = th3;
                videoFile = null;
                r12 = bufferedInputStream;
                r82 = videoFile;
                if (r12 != 0) {
                    try {
                        r12.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                }
                if (r82 != 0) {
                    throw th;
                }
                try {
                    r82.close();
                    throw th;
                } catch (IOException e13) {
                    e13.printStackTrace();
                    throw th;
                }
            }
        } catch (IOException e14) {
            e = e14;
            bufferedOutputStream = null;
            r22 = 0;
        } catch (Throwable th4) {
            th = th4;
            r82 = 0;
            if (r12 != 0) {
            }
            if (r82 != 0) {
            }
        }
    }

    public static final Bitmap changeBytesToBitmap(byte[] buffer, int width, int height) {
        l.g(buffer, "buffer");
        YuvImage yuvImage = new YuvImage(buffer, 17, width, height, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, width, height), 80, byteArrayOutputStream);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.toByteArray().length);
        l.b(bitmapDecodeByteArray, "BitmapFactory.decodeByte…teArray(), 0, jdata.size)");
        return bitmapDecodeByteArray;
    }

    public static final void changeYUV420SPToNV21(byte[] yuv420sp, int[] argb, int width, int height) {
        int i10;
        l.g(yuv420sp, "yuv420sp");
        l.g(argb, "argb");
        int i11 = width * height;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < height; i14++) {
            int i15 = 0;
            while (i15 < width) {
                int i16 = argb[i13];
                int i17 = (16711680 & i16) >> 16;
                int i18 = (65280 & i16) >> 8;
                int i19 = i16 & 255;
                int iC = (j.c(i19, 25, (i18 * 129) + (i17 * 66), 128) >> 8) + 16;
                int iC2 = (j.c(i19, 112, (i17 * (-38)) - (i18 * 74), 128) >> 8) + 128;
                int i20 = (((((i17 * 112) - (i18 * 94)) - (i19 * 18)) + 128) >> 8) + 128;
                int i21 = i12 + 1;
                if (iC < 0) {
                    iC = 0;
                } else if (iC > 255) {
                    iC = 255;
                }
                yuv420sp[i12] = (byte) iC;
                if (i14 % 2 == 0 && i13 % 2 == 0) {
                    int i22 = i11 + 1;
                    if (i20 < 0) {
                        i20 = 0;
                        i10 = 255;
                    } else {
                        i10 = 255;
                        if (i20 > 255) {
                            i20 = 255;
                        }
                    }
                    yuv420sp[i11] = (byte) i20;
                    i11 += 2;
                    if (iC2 < 0) {
                        iC2 = 0;
                    } else if (iC2 > i10) {
                        iC2 = i10;
                    }
                    yuv420sp[i22] = (byte) iC2;
                }
                i13++;
                i15++;
                i12 = i21;
            }
        }
    }

    @RequiresApi(21)
    public static final void changeYUV420ToNV21(Image image, byte[] byteArray) {
        byte[] bArr;
        int iE;
        l.g(image, "image");
        Rect cropRect = image.getCropRect();
        int iWidth = cropRect.width();
        int iHeight = cropRect.height();
        Image.Plane[] planes = image.getPlanes();
        int i10 = 0;
        if (byteArray == null) {
            Image.Plane plane = planes[0];
            l.b(plane, "planes[0]");
            bArr = new byte[plane.getRowStride()];
        } else {
            bArr = byteArray;
        }
        l.b(planes, "planes");
        int length = planes.length;
        int i11 = 1;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1;
        while (i12 < length) {
            if (i12 != 0) {
                if (i12 == i11) {
                    i13 = (iWidth * iHeight) + i11;
                } else if (i12 == 2) {
                    i13 = iWidth * iHeight;
                }
                i14 = 2;
            } else {
                i13 = i10;
                i14 = i11;
            }
            Image.Plane plane2 = planes[i12];
            l.b(plane2, "planes[i]");
            ByteBuffer buffer = plane2.getBuffer();
            Image.Plane plane3 = planes[i12];
            l.b(plane3, "planes[i]");
            int rowStride = plane3.getRowStride();
            Image.Plane plane4 = planes[i12];
            l.b(plane4, "planes[i]");
            int pixelStride = plane4.getPixelStride();
            int i15 = i12 == 0 ? i10 : i11;
            int i16 = iWidth >> i15;
            int i17 = iHeight >> i15;
            Image.Plane[] planeArr = planes;
            buffer.position(((cropRect.left >> i15) * pixelStride) + ((cropRect.top >> i15) * rowStride));
            for (int i18 = 0; i18 < i17; i18++) {
                if (pixelStride == 1 && i14 == 1) {
                    buffer.get(bArr, i13, i16);
                    i13 += i16;
                    iE = i16;
                } else {
                    iE = C0542c0.e(i16, 1, pixelStride, 1);
                    buffer.get(bArr, 0, iE);
                    for (int i19 = 0; i19 < i16; i19++) {
                        bArr[i13] = bArr[i19 * pixelStride];
                        i13 += i14;
                    }
                }
                if (i18 < i17 - 1) {
                    buffer.position((buffer.position() + rowStride) - iE);
                }
            }
            i12++;
            planes = planeArr;
            i10 = 0;
            i11 = 1;
        }
    }

    public static final int getBitmapOrientation(String path) {
        int attributeInt;
        l.g(path, "path");
        try {
            attributeInt = new ExifInterface(path).getAttributeInt("Orientation", -1);
        } catch (IOException e) {
            e.printStackTrace();
            attributeInt = 0;
        }
        if (attributeInt == 3) {
            return 180;
        }
        if (attributeInt == 6) {
            return 90;
        }
        if (attributeInt != 8) {
            return 0;
        }
        return FUCameraConstants.FRONT_CAMERA_ORIENTATION;
    }

    public static final File getCachePhotoFile(Context context, String dirName) {
        l.g(context, "context");
        l.g(dirName, "dirName");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(FUFileUtils.getExternalCacheFileDir(context).toString());
        String str = File.separator;
        sb2.append(str);
        sb2.append(dirName);
        String string = sb2.toString();
        FUFileUtils.createFileDir(string);
        StringBuilder sbI = H2.i(string, str);
        sbI.append(INSTANCE.getCurrentPhotoFileName());
        return FUFileUtils.getExternalFile(sbI.toString(), true);
    }

    public static final File getCacheVideoFile(Context context, String dirName) {
        l.g(context, "context");
        l.g(dirName, "dirName");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(FUFileUtils.getExternalCacheFileDir(context).getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append(dirName);
        String string = sb2.toString();
        FUFileUtils.createFileDir(string);
        StringBuilder sbI = H2.i(string, str);
        sbI.append(INSTANCE.getCurrentVideoFileName());
        return FUFileUtils.getExternalFile(sbI.toString(), true);
    }

    private final String getCurrentPhotoFileName() {
        return FUDateUtils.getDateTimeString() + NameUtil.USCORE + System.nanoTime() + FUMediaConstants.IMAGE_FORMAT_JPG;
    }

    private final String getCurrentVideoFileName() {
        return FUDateUtils.getDateTimeString() + NameUtil.USCORE + System.nanoTime() + FUMediaConstants.VIDEO_FORMAT_MP4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Bitmap loadBitmap(Context context, String path) {
        l.g(context, "context");
        l.g(path, "path");
        InputStream inputStreamByPath = FUFileUtils.readInputStreamByPath(context, path);
        Bitmap bitmap = null;
        if (inputStreamByPath != null) {
            Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamByPath, null);
            if (drawableCreateFromStream == null) {
                throw new p("null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            }
            bitmap = ((BitmapDrawable) drawableCreateFromStream).getBitmap();
            try {
                inputStreamByPath.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return bitmap;
    }

    public static final void pickImageFile(Activity activity, int requestCode) {
        l.g(activity, "activity");
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        activity.startActivityForResult(intent, requestCode);
    }

    public static final void pickVideoFile(Activity activity, int requestCode) {
        l.g(activity, "activity");
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("video/*");
        activity.startActivityForResult(intent, requestCode);
    }

    public static /* synthetic */ byte[] readNV21FromBitmap$default(FUMediaUtils fUMediaUtils, Bitmap bitmap, int i10, int i11, boolean z4, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            z4 = true;
        }
        return fUMediaUtils.readNV21FromBitmap(bitmap, i10, i11, z4);
    }

    public static final byte[] readRgbaByteFromBitmap(Bitmap bitmap) {
        l.g(bitmap, "bitmap");
        if (bitmap.getByteCount() == 0) {
            return null;
        }
        byte[] bArr = new byte[bitmap.getByteCount()];
        bitmap.copyPixelsToBuffer(ByteBuffer.wrap(bArr));
        return bArr;
    }

    private static final Bitmap rotateBitmap(Bitmap bitmap, int orientation) {
        if (orientation != 90 && orientation != 180 && orientation != 270) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(orientation);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        l.b(bitmapCreateBitmap, "Bitmap.createBitmap(bitm…map.height, matrix, true)");
        return bitmapCreateBitmap;
    }

    public final Bitmap compressBitmap(String path) {
        l.g(path, "path");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        BitmapFactory.decodeFile(path, options);
        options.inSampleSize = options.outWidth / ((int) ((((int) ((((double) r0) * Math.sqrt(102400.0f / (options.outHeight * r0))) + ((double) 0.5f))) / 4.0f) * 4.0f));
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(path, options);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] readNV21FromBitmap(Bitmap bitmap, int i10, int i11) {
        return readNV21FromBitmap$default(this, bitmap, i10, i11, false, 8, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final byte[] readNV21FromBitmap(Bitmap bitmap, int inputWidth, int inputHeight, boolean needRecycle) {
        l.g(bitmap, "bitmap");
        int i10 = inputWidth * inputHeight;
        int[] iArr = new int[i10];
        bitmap.getPixels(iArr, 0, inputWidth, 0, 0, inputWidth, inputHeight);
        float f10 = 2;
        byte[] bArr = new byte[(((int) Math.ceil(inputHeight / f10)) * 2 * ((int) Math.ceil(inputWidth / f10))) + i10];
        changeYUV420SPToNV21(bArr, iArr, inputWidth, inputHeight);
        if (needRecycle) {
            bitmap.recycle();
        }
        return bArr;
    }

    public static final Bitmap loadBitmap(String path, int smallestSide) {
        l.g(path, "path");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(path, options);
        int i10 = options.outWidth;
        int i11 = options.outHeight;
        options.inSampleSize = 1;
        if (i10 > i11) {
            if (i11 > smallestSide) {
                options.inSampleSize = i11 / smallestSide;
            }
        } else if (i10 > smallestSide) {
            options.inSampleSize = i10 / smallestSide;
        }
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(path, options);
        if (bitmapDecodeFile != null) {
            return rotateBitmap(bitmapDecodeFile, getBitmapOrientation(path));
        }
        return null;
    }

    public static final Bitmap loadBitmap(String path, int screenWidth, int screenHeight) {
        l.g(path, "path");
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i10 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(path, options);
        int i11 = options.outWidth;
        int i12 = options.outHeight;
        if (i12 > screenHeight || i11 > screenWidth) {
            int i13 = i12 / 2;
            int i14 = i11 / 2;
            while (i13 / i10 >= screenHeight && i14 / i10 >= screenWidth) {
                i10 *= 2;
            }
        }
        options.inSampleSize = i10;
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(path, options);
        if (bitmapDecodeFile != null) {
            return rotateBitmap(bitmapDecodeFile, getBitmapOrientation(path));
        }
        return null;
    }
}
