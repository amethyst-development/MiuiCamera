package com.iqiyi.android.qigsaw.core.splitdownload;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface Downloader {
    boolean cancelDownloadSync(int i10);

    void deferredDownload(int i10, List<DownloadRequest> list, DownloadCallback downloadCallback, boolean z4);

    long getDownloadSizeThresholdWhenUsingMobileData();

    boolean isDeferredDownloadOnlyWhenUsingWifiData();

    void startDownload(int i10, List<DownloadRequest> list, DownloadCallback downloadCallback);
}
