package com.xiaomi.Video2GifEditer;

import A.N;
import android.util.Log;
import java.io.FileDescriptor;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MediaProcess {
    public static final String[] FILTER_SAMPLE_PARAMS = {"com.videofilter.basic", "com.videofilter.sweet", "com.videofilter.crema", "com.videofilter.nashville", "com.videofilter.aden", "com.videofilter.gingham", "com.videofilter.stinson", "com.videofilter.clarendon", "com.videofilter.juno", "com.videofilter.dogpatch", "com.videofilter.gray"};
    private static String TAG = "MediaProcess";

    public interface Callback {
        void OnConvertProgress(int i10);
    }

    public static int AddCropFilter(Map<String, String> map) {
        String[] strArr;
        Log.d(TAG, "AddSubtitleFilter");
        int i10 = 0;
        if (map == null || map.size() == 0) {
            Log.d(TAG, "Param Map: <null, null>");
            strArr = new String[0];
        } else {
            strArr = new String[map.size() * 2];
            for (String str : map.keySet()) {
                String str2 = TAG;
                StringBuilder sbI = N.i("Param Map: <", str, ", ");
                sbI.append(map.get(str));
                sbI.append(">");
                Log.d(str2, sbI.toString());
                int i11 = i10 * 2;
                strArr[i11] = str.toLowerCase();
                strArr[i11 + 1] = map.get(str);
                i10++;
            }
        }
        return AddCropFilterJni(strArr);
    }

    private static native int AddCropFilterJni(String[] strArr);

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

    public static int AddReverseFilter() {
        Log.d(TAG, "AddReverseFilter");
        return AddReverseFilterJni();
    }

    private static native int AddReverseFilterJni();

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

    public static int AddSubtitleFilter(Map<String, String> map) {
        String[] strArr;
        Log.d(TAG, "AddSubtitleFilter");
        int i10 = 0;
        if (map == null || map.size() == 0) {
            Log.d(TAG, "Param Map: <null, null>");
            strArr = new String[0];
        } else {
            strArr = new String[map.size() * 2];
            for (String str : map.keySet()) {
                String str2 = TAG;
                StringBuilder sbI = N.i("Param Map: <", str, ", ");
                sbI.append(map.get(str));
                sbI.append(">");
                Log.d(str2, sbI.toString());
                int i11 = i10 * 2;
                strArr[i11] = str.toLowerCase();
                strArr[i11 + 1] = map.get(str);
                i10++;
            }
        }
        return AddSubtitleFilterJni(strArr);
    }

    private static native int AddSubtitleFilterJni(String[] strArr);

    public static int AddVideoMapFilter(String str, String str2, String str3) {
        Log.d(TAG, "AddVideoMapFilter");
        return AddVideoMapFilterJni(str, str2, str3);
    }

    private static native int AddVideoMapFilterJni(String str, String str2, String str3);

    public static int AddVideoSegmentFilter(long j10, Map<String, String> map) {
        String[] strArr;
        Log.d(TAG, "AddVideoSegmentFilter");
        int i10 = 0;
        if (map == null || map.size() == 0) {
            Log.d(TAG, "Param Map: <null, null>");
            strArr = new String[0];
        } else {
            strArr = new String[map.size() * 2];
            for (String str : map.keySet()) {
                String str2 = TAG;
                StringBuilder sbI = N.i("Param Map: <", str, ", ");
                sbI.append(map.get(str));
                sbI.append(">");
                Log.d(str2, sbI.toString());
                int i11 = i10 * 2;
                strArr[i11] = str.toLowerCase();
                strArr[i11 + 1] = map.get(str);
                i10++;
            }
        }
        return AddVideoSegmentFilterJni(j10, strArr);
    }

    private static native int AddVideoSegmentFilterJni(long j10, String[] strArr);

    public static int AddVoiceChangeFilter(Map<String, String> map) {
        String[] strArr;
        Log.d(TAG, "AddVoiceChangeFilter");
        int i10 = 0;
        if (map == null || map.size() == 0) {
            Log.d(TAG, "Param Map: <null, null>");
            strArr = new String[0];
        } else {
            strArr = new String[map.size() * 2];
            for (String str : map.keySet()) {
                String str2 = TAG;
                StringBuilder sbI = N.i("Param Map: <", str, ", ");
                sbI.append(map.get(str));
                sbI.append(">");
                Log.d(str2, sbI.toString());
                int i11 = i10 * 2;
                strArr[i11] = str.toLowerCase();
                strArr[i11 + 1] = map.get(str);
                i10++;
            }
        }
        return AddVoiceChangeFilterJni(strArr);
    }

    private static native int AddVoiceChangeFilterJni(String[] strArr);

    public static int CancelGifConvert(String str) {
        Log.d(TAG, "cancel CancelGifConvert ");
        return CancelGifConvertJni(str);
    }

    private static native int CancelGifConvertJni(String str);

    public static int Convert(String str, long j10, String str2, boolean z4, int i10, int i11, long j11, long j12, float f10, Callback callback) {
        Log.d(TAG, "Convert");
        return ConvertJni(str, j10, str2, z4, i10, i11, j11, j12, f10, callback);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int ConvertGif(String str, String str2, int i10, int i11, long j10, long j11, float f10, Callback callback) {
        Log.d(TAG, "ConvertGif");
        return ConvertGifJni(str, null, str2, i10, i11, j10, j11, f10, callback);
    }

    private static native int ConvertGifJni(String str, FileDescriptor fileDescriptor, String str2, int i10, int i11, long j10, long j11, float f10, Callback callback);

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

    public static int processCommand(String str) {
        return processCommandJni(str);
    }

    private static native int processCommandJni(String str);

    public static int ConvertGif(String str, FileDescriptor fileDescriptor, int i10, int i11, long j10, long j11, float f10, Callback callback) {
        Log.d(TAG, "ConvertGif fd mode!");
        if (fileDescriptor != null) {
            return ConvertGifJni(str, fileDescriptor, "", i10, i11, j10, j11, f10, callback);
        }
        throw new IllegalArgumentException("ConvertGif failed, fd is null fd! ");
    }
}
