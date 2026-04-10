package com.xiaomi.milab.videosdk.message;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.xiaomi.milab.videosdk.interfaces.AudioExtractCallback;
import com.xiaomi.milab.videosdk.interfaces.ExportCallback;
import com.xiaomi.milab.videosdk.interfaces.PlayCallback;
import com.xiaomi.milab.videosdk.interfaces.TimelineCallback;

/* JADX INFO: loaded from: classes6.dex */
public class LooperHandler implements IHandler {
    public final String TAG = "LooperHandler";
    private DefaultHandler defaultHandler = new DefaultHandler();
    private Handler mInnerHandler;

    public class InnerHandler extends Handler {
        public InnerHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            LooperHandler.this.defaultHandler.handle(message.what, message.arg1, message.arg2, message.obj);
        }
    }

    public LooperHandler(Looper looper) {
        this.mInnerHandler = new InnerHandler(looper);
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void handle(int i10, int i11, int i12, Object obj) {
        Message.obtain(this.mInnerHandler, i10, i11, i12, obj).sendToTarget();
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void onUnregister() {
        this.mInnerHandler.removeCallbacksAndMessages(null);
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
