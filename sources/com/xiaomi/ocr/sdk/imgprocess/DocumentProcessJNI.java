package com.xiaomi.ocr.sdk.imgprocess;

import android.graphics.Bitmap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DocumentProcessJNI {
    static {
        System.loadLibrary("DocumentProcess");
        nativeGlobalInit();
    }

    public static native void nativeAlignDocumentBitmap(long j10, byte[] bArr, Bitmap bitmap, int i10, int i11, float[] fArr, float[] fArr2, int i12);

    public static native Bitmap nativeCropAndEnhanceBitmap(long j10, Bitmap bitmap, float[] fArr, int i10, int i11, boolean z4);

    public static native Bitmap nativeCropAndEnhanceYUV(long j10, byte[] bArr, int i10, int i11, float[] fArr, int i12, int i13, boolean z4, int i14);

    public static native Bitmap nativeCropImageBitmap(long j10, Bitmap bitmap, float[] fArr, int i10);

    public static native int nativeDewarpBitmap(long j10, Bitmap bitmap);

    public static native int nativeEnhanceBitmap(long j10, Bitmap bitmap, int i10, boolean z4);

    public static native int nativeFingerRemoveBitmap(long j10, Bitmap bitmap, int i10);

    public static native String nativeGetVersion();

    public static native void nativeGlobalInit();

    public static native int nativeHandwriteRemoveBitmap(long j10, Bitmap bitmap, Bitmap bitmap2);

    public static native long nativeInit(String str, String str2);

    public static native void nativeInitAndRun(String str, String str2);

    public static native boolean nativeIsAvailable();

    public static native int nativeNormalizationPoints(long j10, float[] fArr);

    public static native void nativeRelease(long j10);

    public static native void nativeRotateDocumentYUVScanPoints(float[] fArr, int i10, int i11, int i12, float[] fArr2);

    public static native int nativeScanDocumentBitmap(long j10, Bitmap bitmap, int i10, float[] fArr, int i11);

    public static native int nativeScanDocumentYUV(long j10, byte[] bArr, int i10, int i11, int i12, float[] fArr, int i13);

    public static native void nativeSupportFeatures(List<Integer> list);
}
