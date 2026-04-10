package com.xiaomi.mediaprocess;

/* JADX INFO: loaded from: classes6.dex */
public class MediaProcess {

    public interface Callback {
    }

    private static native int AddGrayscaleFilterJni();

    private static native int AddMotionFlowFilterJni();

    private static native int AddMp3MixFilterJni(String str, long j10, long j11, float f10, float f11, long j12);

    private static native int AddPhotoFilterJni(String str, float f10);

    private static native int AddPngMixFilterJni(String str, float f10, float f11, float f12, float f13);

    private static native int AddRotateFilterJni(int i10);

    private static native int AddScaleFilterJni(int i10, int i11);

    private static native int AddShakeFilterJni();

    private static native int AddSobelEdgeDetectionFilterJni();

    private static native int AddSoulFilterJni();

    private static native int AddVideoMapFilterJni(String str, String str2, String str3);

    private static native int ConvertJni(String str, long j10, String str2, boolean z4, int i10, int i11, long j11, long j12, float f10, Callback callback);

    private static native int cancelmediaconvertJni(String str);

    private static native int mediaconvertJni(String str, long j10, String str2, String str3, float f10, String str4, float f11, float f12, float f13, float f14, boolean z4, PngShowInfo[] pngShowInfoArr, double d, int i10, long j11, long j12, float f15, String str5, long j13, long j14, float f16, float f17, Callback callback);
}
