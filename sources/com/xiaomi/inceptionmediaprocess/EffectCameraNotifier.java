package com.xiaomi.inceptionmediaprocess;

/* JADX INFO: loaded from: classes4.dex */
public interface EffectCameraNotifier {
    void OnNeedStopRecording();

    void OnNotifyRender();

    void OnReceiveFirstFrame();

    void OnRecordFailed();

    void OnRecordFinish(String str);

    void OnRecordFinish(String str, long j10, long j11);
}
