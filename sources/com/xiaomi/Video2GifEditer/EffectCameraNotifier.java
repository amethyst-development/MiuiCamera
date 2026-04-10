package com.xiaomi.Video2GifEditer;

/* JADX INFO: loaded from: classes4.dex */
public interface EffectCameraNotifier {
    void OnNeedStopRecording();

    void OnNotifyRender();

    void OnRecordFailed();

    void OnRecordFinish(String str);
}
