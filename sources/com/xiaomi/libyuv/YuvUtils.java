package com.xiaomi.libyuv;

import android.graphics.Bitmap;
import android.media.Image;

/* JADX INFO: loaded from: classes4.dex */
public class YuvUtils {
    static {
        System.loadLibrary("camera_yuv_jni");
    }

    public static native int BitmapToI420(Bitmap bitmap, byte[] bArr);

    public static native int I420Crop(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13, int i14, int i15);

    public static native int I420Mirror(byte[] bArr, int i10, int i11, byte[] bArr2);

    public static native int I420Rotate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12);

    public static native int I420RotateWithSplice(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, byte[] bArr3, int i13, int i14);

    public static native int I420RotateWithSpliceVertical(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, byte[] bArr3, int i13, int i14, byte[] bArr4, int i15, int i16);

    public static native int I420Scale(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13, int i14);

    public static native int I420SpliceHorizontal(byte[] bArr, int i10, int i11, byte[] bArr2, byte[] bArr3, int i12, int i13, byte[] bArr4, int i14, int i15);

    public static native int I420ToBitmap(Bitmap bitmap, byte[] bArr, int i10);

    public static native int I420ToNV21(byte[] bArr, byte[] bArr2, int i10, int i11, boolean z4);

    public static native int ImageToI420(Image image, byte[] bArr, int i10, int i11, boolean z4, boolean z7);

    public static native int NV21Crop(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13, int i14, int i15, int i16);

    public static native void NV21Mirror(byte[] bArr, int i10, int i11, byte[] bArr2);

    public static native int NV21Rotate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12);

    public static native void NV21Scale(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13, int i14);

    public static native int NV21ToI420(byte[] bArr, byte[] bArr2, int i10, int i11);

    public static native int NV21ToRGBA(byte[] bArr, byte[] bArr2, int i10, int i11);

    public static native void NV21YScale(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13, int i14);

    public static native int RGBAToI420(byte[] bArr, byte[] bArr2, int i10, int i11);

    public static native int RGBAToI420Limit(byte[] bArr, byte[] bArr2, int i10, int i11);

    public static native int RGBAToNv21(byte[] bArr, byte[] bArr2, int i10, int i11);

    public static native int RotateBitmap(Bitmap bitmap, Bitmap bitmap2, int i10);
}
