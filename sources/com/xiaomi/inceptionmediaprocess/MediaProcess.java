package com.xiaomi.inceptionmediaprocess;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class MediaProcess {
    public static final String[] FILTER_SAMPLE_PARAMS = {"com.videofilter.basic", "com.videofilter.sweet", "com.videofilter.crema", "com.videofilter.nashville", "com.videofilter.aden", "com.videofilter.gingham", "com.videofilter.stinson", "com.videofilter.clarendon", "com.videofilter.juno", "com.videofilter.dogpatch", "com.videofilter.gray"};
    private static String TAG = "MediaProcess";

    public interface Callback {
        void OnConvertProgress(int i10);
    }

    public static int AddGrayscaleFilter() {
        Log.d(TAG, "AddGrayscaleFilter");
        return AddGrayscaleFilterJni();
    }

    private static native int AddGrayscaleFilterJni();

    public static int AddMotionFlowFilter() {
        Log.d(TAG, "AddMotionFlowFilter");
        return AddMotionFlowFilterJni();
    }

    private static native int AddMotionFlowFilterJni();

    public static int AddMp3MixFilter(String str, long j10, long j11, float f10, float f11, long j12) {
        Log.d(TAG, "AddMp3MixFilter");
        return AddMp3MixFilterJni(str, j10, j11, f10, f11, j12);
    }

    private static native int AddMp3MixFilterJni(String str, long j10, long j11, float f10, float f11, long j12);

    public static int AddPhotoFilter(String str, float f10) {
        Log.d(TAG, "AddPhotoFilter");
        return AddPhotoFilterJni(str, f10);
    }

    private static native int AddPhotoFilterJni(String str, float f10);

    public static int AddPngMixFilter(String str, float f10, float f11, float f12, float f13) {
        Log.d(TAG, "AddPngMixFilter");
        return AddPngMixFilterJni(str, f10, f11, f12, f13);
    }

    private static native int AddPngMixFilterJni(String str, float f10, float f11, float f12, float f13);

    public static int AddRotateFilter(int i10) {
        Log.d(TAG, "AddRotateFilter");
        return AddRotateFilterJni(i10);
    }

    private static native int AddRotateFilterJni(int i10);

    public static int AddScaleFilter(int i10, int i11) {
        Log.d(TAG, "AddScaleFilter");
        return AddScaleFilterJni(i10, i11);
    }

    private static native int AddScaleFilterJni(int i10, int i11);

    public static int AddShakeFilter() {
        Log.d(TAG, "AddShakeFilter");
        return AddShakeFilterJni();
    }

    private static native int AddShakeFilterJni();

    public static int AddSobelEdgeDetectionFilter() {
        Log.d(TAG, "AddSobeEdgeDetectionFilter");
        return AddSobelEdgeDetectionFilterJni();
    }

    private static native int AddSobelEdgeDetectionFilterJni();

    public static int AddSoulFilter() {
        Log.d(TAG, "AddSoulFilter");
        return AddSoulFilterJni();
    }

    private static native int AddSoulFilterJni();

    public static int AddVideoMapFilter(String str, String str2, String str3) {
        Log.d(TAG, "AddVideoMapFilter");
        return AddVideoMapFilterJni(str, str2, str3);
    }

    private static native int AddVideoMapFilterJni(String str, String str2, String str3);

    public static int Convert(String str, long j10, String str2, boolean z4, int i10, int i11, long j11, long j12, float f10, Callback callback) {
        Log.d(TAG, "Convert");
        return ConvertJni(str, j10, str2, z4, i10, i11, j11, j12, f10, callback);
    }

    private static native int ConvertJni(String str, long j10, String str2, boolean z4, int i10, int i11, long j11, long j12, float f10, Callback callback);

    public static int cancelmediaconvert(String str) {
        Log.d(TAG, "cancel mediaconvert ");
        return cancelmediaconvertJni(str);
    }

    private static native int cancelmediaconvertJni(String str);

    public static int mediaconvert(String str, long j10, String str2, String str3, float f10, String str4, float f11, float f12, float f13, float f14, boolean z4, PngShowInfo[] pngShowInfoArr, double d, int i10, long j11, long j12, float f15, String str5, long j13, long j14, float f16, float f17, Callback callback) {
        Log.d(TAG, "mediaconvert");
        return mediaconvertJni(str, j10, str2, str3, f10, str4, f11, f12, f13, f14, z4, pngShowInfoArr, d, i10, j11, j12, f15, str5, j13, j14, f16, f17, callback);
    }

    private static native int mediaconvertJni(String str, long j10, String str2, String str3, float f10, String str4, float f11, float f12, float f13, float f14, boolean z4, PngShowInfo[] pngShowInfoArr, double d, int i10, long j11, long j12, float f15, String str5, long j13, long j14, float f16, float f17, Callback callback);
}
