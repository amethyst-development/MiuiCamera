package com.xiaomi.mediaprocess;

import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class VideoThumbnailHelper {
    public VideoThumbnailHelper() {
        Log.d("MediaThumbnail", "VideoThumbnailHelper ConstructThumbnail");
        ConstructThumbnailJni();
    }

    private native void CancelThumbnailsJni();

    private native long ConstructThumbnailJni();

    private native void DestructThumbnailJni();

    private native boolean GenerateThumbnailsJni(String str, String str2, int i10, int i11, int i12, boolean z4, long j10);
}
