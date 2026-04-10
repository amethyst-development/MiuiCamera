package com.xiaomi.milab.videosdk.message;

import android.util.Log;
import com.xiaomi.milab.videosdk.interfaces.AudioExtractCallback;
import com.xiaomi.milab.videosdk.interfaces.ExportCallback;
import com.xiaomi.milab.videosdk.interfaces.ExportCallback2;
import com.xiaomi.milab.videosdk.interfaces.PlayCallback;
import com.xiaomi.milab.videosdk.interfaces.TimelineCallback;

/* JADX INFO: loaded from: classes6.dex */
class DefaultHandler implements IHandler {
    private static final String TAG = "DefaultHandler";
    private PlayCallback mPlayCallback = null;
    private ExportCallback mExportCallback = null;
    private ExportCallback mPreviewExportCallback = null;
    private TranscodeCallback mTranscodeCallback = null;
    private AudioExtractCallback mAudioExtractCallback = null;
    private TimelineCallback mTimelineCacllback = null;

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void handle(int i10, int i11, int i12, Object obj) {
        AudioExtractCallback audioExtractCallback;
        TimelineCallback timelineCallback;
        switch (i10) {
            case 10001:
                switch (i11) {
                    case 100:
                        PlayCallback playCallback = this.mPlayCallback;
                        if (playCallback != null) {
                            playCallback.onTimelineStateChanged(i12);
                        }
                        break;
                    case 101:
                        PlayCallback playCallback2 = this.mPlayCallback;
                        if (playCallback2 != null) {
                            playCallback2.onPlayTimelinePosition(i12);
                        }
                        break;
                    case 102:
                        PlayCallback playCallback3 = this.mPlayCallback;
                        if (playCallback3 != null) {
                            playCallback3.onPlayEOF();
                        }
                        break;
                    case 103:
                        PlayCallback playCallback4 = this.mPlayCallback;
                        if (playCallback4 != null) {
                            playCallback4.onTimelineSeekComplete(i12);
                        }
                        break;
                    case 104:
                        PlayCallback playCallback5 = this.mPlayCallback;
                        if (playCallback5 == null) {
                            XmsMessage.OnUserCommand(110, 0, 0, 0);
                        } else {
                            playCallback5.onTimelineSurfaceChange(i12);
                            XmsMessage.OnUserCommand(110, 0, 0, 0);
                        }
                        break;
                }
                break;
            case 10002:
                switch (i11) {
                    case 201:
                        ExportCallback exportCallback = this.mExportCallback;
                        if (exportCallback != null) {
                            exportCallback.onExportProgress(i12);
                        }
                        break;
                    case 202:
                        ExportCallback exportCallback2 = this.mExportCallback;
                        if (exportCallback2 != null) {
                            exportCallback2.onExportSuccess();
                        }
                        break;
                    case 203:
                        ExportCallback exportCallback3 = this.mExportCallback;
                        if (exportCallback3 != null) {
                            exportCallback3.onExportCancel();
                        }
                        break;
                    case 204:
                        ExportCallback exportCallback4 = this.mExportCallback;
                        if (exportCallback4 != null) {
                            exportCallback4.onExportFail();
                        }
                        break;
                }
                break;
            case 10003:
                switch (i11) {
                    case 301:
                        TranscodeCallback transcodeCallback = this.mTranscodeCallback;
                        if (transcodeCallback != null) {
                            transcodeCallback.onTranscodeProgress(i12);
                        }
                        break;
                    case 302:
                        TranscodeCallback transcodeCallback2 = this.mTranscodeCallback;
                        if (transcodeCallback2 != null) {
                            transcodeCallback2.onTranscodeSuccess();
                        }
                        break;
                    case 303:
                        TranscodeCallback transcodeCallback3 = this.mTranscodeCallback;
                        if (transcodeCallback3 != null) {
                            transcodeCallback3.onTranscodeCancel();
                        }
                        break;
                    case 304:
                        TranscodeCallback transcodeCallback4 = this.mTranscodeCallback;
                        if (transcodeCallback4 != null) {
                            transcodeCallback4.onTranscodeFail();
                        }
                        break;
                }
                break;
            case 10004:
                if (i11 == 401) {
                    AudioExtractCallback audioExtractCallback2 = this.mAudioExtractCallback;
                    if (audioExtractCallback2 != null) {
                        audioExtractCallback2.onExtractProgress(i12);
                    }
                } else if (i11 == 402 && (audioExtractCallback = this.mAudioExtractCallback) != null) {
                    audioExtractCallback.onExtractFinished();
                }
                break;
            case 10005:
                if (i11 == 501 && (timelineCallback = this.mTimelineCacllback) != null) {
                    timelineCallback.onTimelineStarted();
                }
                break;
            case 10006:
                switch (i11) {
                    case 601:
                        ExportCallback exportCallback5 = this.mPreviewExportCallback;
                        if (exportCallback5 != null) {
                            exportCallback5.onExportProgress(i12);
                        }
                        break;
                    case 602:
                        ExportCallback exportCallback6 = this.mPreviewExportCallback;
                        if (exportCallback6 != null) {
                            if (!(exportCallback6 instanceof ExportCallback2)) {
                                exportCallback6.onExportSuccess();
                            } else {
                                ((ExportCallback2) exportCallback6).onExportSuccess(i12);
                            }
                        }
                        break;
                    case 603:
                        ExportCallback exportCallback7 = this.mPreviewExportCallback;
                        if (exportCallback7 != null) {
                            exportCallback7.onExportCancel();
                        }
                        break;
                    case 604:
                        ExportCallback exportCallback8 = this.mPreviewExportCallback;
                        if (exportCallback8 != null) {
                            exportCallback8.onExportFail();
                        }
                        break;
                }
                break;
            default:
                Log.e(TAG, "Unknown message type " + i10);
                break;
        }
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void onUnregister() {
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void setAudioExtractCallback(AudioExtractCallback audioExtractCallback) {
        this.mAudioExtractCallback = audioExtractCallback;
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void setExportCallback(ExportCallback exportCallback) {
        this.mExportCallback = exportCallback;
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void setPlayCallback(PlayCallback playCallback) {
        this.mPlayCallback = playCallback;
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void setPreviewExportCallback(ExportCallback exportCallback) {
        this.mPreviewExportCallback = exportCallback;
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void setTimelineCallback(TimelineCallback timelineCallback) {
        this.mTimelineCacllback = timelineCallback;
    }

    @Override // com.xiaomi.milab.videosdk.message.IHandler
    public void setTranscodeCallback(TranscodeCallback transcodeCallback) {
        this.mTranscodeCallback = transcodeCallback;
    }
}
