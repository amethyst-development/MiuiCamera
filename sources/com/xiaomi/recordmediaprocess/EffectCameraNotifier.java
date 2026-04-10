package com.xiaomi.recordmediaprocess;

/* JADX INFO: loaded from: classes6.dex */
public interface EffectCameraNotifier {
    void OnNeedStopRecording();

    void OnNotifyRender();

    void OnRecordFailed();

    void OnRecordFinish(String str);

    void OnRecordFinish(String str, long j10, long j11);
}
