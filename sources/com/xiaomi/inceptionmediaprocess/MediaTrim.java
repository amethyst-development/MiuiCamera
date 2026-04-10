package com.xiaomi.inceptionmediaprocess;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class MediaTrim {
    private static String TAG = "MediaTrim";

    public interface Callback {
        void OnConvertProgress(int i10);
    }

    public static int MediaTrim(String str, String str2, long j10, long j11, int i10, int i11, Callback callback) {
        Log.d(TAG, "MediaTrim");
        return MediaTrimJni(str, str2, j10, j11, i10, i11, callback);
    }

    private static native int MediaTrimJni(String str, String str2, long j10, long j11, int i10, int i11, Callback callback);

    public static int cancelMediaTrim(String str) {
        Log.d(TAG, "cancel MediaTrim ");
        return cancelmediatrimJni(str);
    }

    private static native int cancelmediatrimJni(String str);
}
