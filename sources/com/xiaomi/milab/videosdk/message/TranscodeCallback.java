package com.xiaomi.milab.videosdk.message;

/* JADX INFO: loaded from: classes6.dex */
public interface TranscodeCallback {
    void onTranscodeCancel();

    void onTranscodeFail();

    void onTranscodeProgress(int i10);

    void onTranscodeSuccess();
}
