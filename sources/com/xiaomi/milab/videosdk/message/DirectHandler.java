package com.xiaomi.milab.videosdk.message;

import A.C0589l2;
import A.W;
import com.xiaomi.milab.videosdk.interfaces.AudioExtractCallback;
import com.xiaomi.milab.videosdk.interfaces.ExportCallback;
import com.xiaomi.milab.videosdk.interfaces.PlayCallback;
import com.xiaomi.milab.videosdk.interfaces.TimelineCallback;

/* JADX INFO: loaded from: classes6.dex */
public class DirectHandler implements IHandler {
    private static final String TAG = "DirectHandler";
    private DefaultHandler defaultHandler = new DefaultHandler();

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void handle(int i10, int i11, int i12, Object obj) {
        W.l(C0589l2.b(i10, i11, "get msgType: ", " msgEvent: ", " msgValue "), TAG, i12);
        this.defaultHandler.handle(i10, i11, i12, obj);
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void onUnregister() {
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void setAudioExtractCallback(AudioExtractCallback audioExtractCallback) {
        this.defaultHandler.setAudioExtractCallback(audioExtractCallback);
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void setExportCallback(ExportCallback exportCallback) {
        this.defaultHandler.setExportCallback(exportCallback);
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void setPlayCallback(PlayCallback playCallback) {
        this.defaultHandler.setPlayCallback(playCallback);
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void setPreviewExportCallback(ExportCallback exportCallback) {
        this.defaultHandler.setPreviewExportCallback(exportCallback);
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void setTimelineCallback(TimelineCallback timelineCallback) {
        this.defaultHandler.setTimelineCallback(timelineCallback);
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void setTranscodeCallback(TranscodeCallback transcodeCallback) {
        this.defaultHandler.setTranscodeCallback(transcodeCallback);
    }
}
