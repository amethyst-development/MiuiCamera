package com.xiaomi.milab.videosdk.interfaces;

/* JADX INFO: loaded from: classes6.dex */
public interface ExportCallback {
    void onExportCancel();

    void onExportFail();

    void onExportProgress(int i10);

    void onExportSuccess();
}
