package com.xiaomi.milab.videosdk.message;

import com.xiaomi.milab.videosdk.interfaces.AudioExtractCallback;
import com.xiaomi.milab.videosdk.interfaces.ExportCallback;
import com.xiaomi.milab.videosdk.interfaces.PlayCallback;
import com.xiaomi.milab.videosdk.interfaces.TimelineCallback;

/* JADX INFO: loaded from: classes6.dex */
public interface IHandler {
    void handle(int i10, int i11, int i12, Object obj);

    void onUnregister();

    void setAudioExtractCallback(AudioExtractCallback audioExtractCallback);

    void setExportCallback(ExportCallback exportCallback);

    void setPlayCallback(PlayCallback playCallback);

    void setPreviewExportCallback(ExportCallback exportCallback);

    void setTimelineCallback(TimelineCallback timelineCallback);

    void setTranscodeCallback(TranscodeCallback transcodeCallback);
}
