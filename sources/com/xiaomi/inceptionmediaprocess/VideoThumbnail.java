package com.xiaomi.inceptionmediaprocess;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class VideoThumbnail {
    private static String TAG = "MediaThumbnail";

    public static void CancelThumbnails() {
        Log.d(TAG, "CancelThumbnails");
        CancelThumbnailsJni();
    }

    private static native void CancelThumbnailsJni();

    public static String[] GenerateThumbnails(String str, String str2, int i10, int i11, int i12) {
        Log.d(TAG, "GenerateThumbnails");
        return GenerateThumbnailsJni(str, str2, i10, i11, i12);
    }

    private static native String[] GenerateThumbnailsJni(String str, String str2, int i10, int i11, int i12);
}
