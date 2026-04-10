package com.xiaomi.inceptionmediaprocess;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class VideoThumbnailHelper {
    private static String TAG = "MediaThumbnail";
    private long mNativeThumbnail;
    private VideoThumbnailNotifier mNotifier = null;

    public interface VideoThumbnailNotifier {
        void OnReceiveAllComplete();

        void OnReceivePngFile(String str, long j10);
    }

    public VideoThumbnailHelper() {
        this.mNativeThumbnail = 0L;
        Log.d(TAG, "VideoThumbnailHelper ConstructThumbnail");
        this.mNativeThumbnail = ConstructThumbnailJni();
    }

    private native void CancelThumbnailsJni();

    private native long ConstructThumbnailJni();

    private native void DestructThumbnailJni();

    private native boolean GenerateThumbnailsJni(String str, String str2, int i10, int i11, int i12, boolean z4, long j10);

    private void OnReceiveAllComplete() {
        VideoThumbnailNotifier videoThumbnailNotifier = this.mNotifier;
        if (videoThumbnailNotifier != null) {
            videoThumbnailNotifier.OnReceiveAllComplete();
        }
    }

    private void OnReceivePngFile(String str, long j10) {
        VideoThumbnailNotifier videoThumbnailNotifier = this.mNotifier;
        if (videoThumbnailNotifier != null) {
            videoThumbnailNotifier.OnReceivePngFile(str, j10);
        }
    }

    public void CancelThumbnails() {
        Log.d(TAG, "CancelThumbnails");
        if (this.mNativeThumbnail != 0) {
            CancelThumbnailsJni();
        }
    }

    public boolean GenerateThumbnails(String str, String str2, int i10, int i11, int i12, boolean z4, long j10, VideoThumbnailNotifier videoThumbnailNotifier) {
        Log.d(TAG, "GenerateThumbnails");
        this.mNotifier = videoThumbnailNotifier;
        return GenerateThumbnailsJni(str, str2, i10, i11, i12, z4, j10);
    }

    public void ReleaseThumbnail() {
        Log.d(TAG, "ReleaseThumbnail");
        if (this.mNativeThumbnail != 0) {
            DestructThumbnailJni();
            this.mNotifier = null;
            this.mNativeThumbnail = 0L;
        }
    }
}
